import { ChartBarLabelCustom } from "./ChartBarLabelCustom"
import { getData } from "../api"
import { useState, useEffect } from "react"
import type { ChartConfig } from "@/components/ui/chart"

type HeartRateChartDatum = {
    stats: string
    heartRate: number
    fill: string
}

export default function HeartRateToday() {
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
                const data = await getData("garmin/heartRate")
                console.log("Heart Rate Data:", data)

                const minHeartRate = data.minHeartRate
                const maxHeartRate = data.maxHeartRate
                const restingHeartRate = data.restingHeartRate

                let totalHeartRate = 0
                for (const heartRateValue of data.heartRateValues) {
                    totalHeartRate += heartRateValue[1]
                }

                const avgHeartRate = totalHeartRate / data.heartRateValues.length

                const rows: HeartRateChartDatum[] = [
                    { stats: "Max", heartRate: maxHeartRate, fill: "#660708" },
                    { stats: "Min", heartRate: minHeartRate, fill: "#a4161a" },
                    { stats: "Resting", heartRate: restingHeartRate, fill: "#ba181b" },
                    { stats: "Avg", heartRate: Math.floor(avgHeartRate), fill: "#e5383b" }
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
            heading="Heart Rate Data"
            subheading="Today"
            chartData={chartData}
            chartConfig={chartConfig}
            xaxisKey="stats"
            yaxisKey="heartRate"
        />
    )
}
