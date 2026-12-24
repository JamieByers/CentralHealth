import { ChartBarLabelCustom } from "./ChartBarLabelCustom"
import { getData } from "../api"
import { useState, useEffect } from "react"
import type { ChartConfig } from "@/components/ui/chart"


export default function HeartRateVariability() {
    const [chartData, setChartData] = useState([])
    const chartConfig: ChartConfig = {
        heartRate: {
            label: "Heart Rate",
            color: "var(--primary)",
        },
    }

    useEffect(() => {
        async function fetchHeartRateData() {
            try {
                const data = await getData("garmin/heartRateZones")
                // const data = await getData("garmin/hrv")

                const rows: HeartRateChartDatum[] = [
                    { zone: "Zone 5", hrv: data.zone5Floor , fill: "#65010c" },
                    { zone: "Zone 4", hrv: data.zone4Floor , fill: "#cb1b16" },
                    { zone: "Zone 3", hrv: data.zone3Floor , fill: "#ef3c2d" },
                    { zone: "Zone 2", hrv: data.zone2Floor , fill: "#f26a4f" },
                    { zone: "Zone 1", hrv: data.zone1Floor , fill: "#f29479" },
                ]

                setChartData(rows)

            } catch (error) {
                console.error("Failed to fetch heart rate data:", error)
            }
        }

        fetchHeartRateData()

    }, [])


    return (
        <ChartBarLabelCustom
            heading="Heart Rate Variability Data"
            subheading="Today / Week"
            chartData={chartData}
            chartConfig={chartConfig}
            xaxisKey="stat"
            yaxisKey="hrv"
        />
    )
}


