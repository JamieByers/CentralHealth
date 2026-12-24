import { ChartBarLabelCustom } from "./ChartBarLabelCustom"
import { getData } from "../api"
import { useState, useEffect } from "react"
import type { ChartConfig } from "@/components/ui/chart"


export default function HeartRateZones() {
    const [chartData, setChartData] = useState<HeartRateChartDatum[]>([])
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

                const rows: HeartRateChartDatum[] = [
                    { zone: "Zone 5", heartRate: data.zone5Floor , fill: "#65010c" },
                    { zone: "Zone 4", heartRate: data.zone4Floor , fill: "#cb1b16" },
                    { zone: "Zone 3", heartRate: data.zone3Floor , fill: "#ef3c2d" },
                    { zone: "Zone 2", heartRate: data.zone2Floor , fill: "#f26a4f" },
                    { zone: "Zone 1", heartRate: data.zone1Floor , fill: "#f29479" },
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
            heading="Heart Rate Zone Data"
            subheading="All time"
            chartData={chartData}
            chartConfig={chartConfig}
            xaxisKey="zone"
            yaxisKey="heartRate"
        />
    )
}

