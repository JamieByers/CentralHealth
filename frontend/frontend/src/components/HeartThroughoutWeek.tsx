"use client"

import { CartesianGrid, Line, LineChart, XAxis } from "recharts"
import { useEffect, useState } from "react"
import { getData } from "../api.ts"

import {
Card,
CardContent,
CardDescription,
CardHeader,
CardTitle,
} from "@/components/ui/card"
import {
ChartContainer,
ChartTooltip,
ChartTooltipContent,
type ChartConfig,
} from "@/components/ui/chart"

export const description = "A multiple line chart"

export default function HeartThroughoutWeek() {
const [chartData, setChartData] = useState<Record<string, string | number>[]>([])
const [chartConfig, setChartConfig] = useState<ChartConfig>({})

useEffect(() => {
    async function fetchHeartRateData() {
        try {
            const data = await getData("garmin/heartRate")

            const chartData = data.heartRateValues.map(
                (heartRateValue: [number, number]) => ({
                    timestamp: heartRateValue[0],
                    heartRate: heartRateValue[1],
                })
            )

            const chartConfig: ChartConfig = {
                heartRate: {
                    label: "Heart Rate",
                    color: "var(--primary)",
                },
            }

            setChartData(chartData)
            setChartConfig(chartConfig)

        } catch (error) {
            console.error("Failed to fetch heart rate data:", error)
        }
    }

    fetchHeartRateData()
}, [])

return (
    <Card>
        <CardHeader>
            <CardTitle>Heart Rate Throughout The Week</CardTitle>
            <CardDescription>This week</CardDescription>
        </CardHeader>
        <CardContent>
            <ChartContainer config={chartConfig} className="h-[70vh] w-full">
                <LineChart
                    accessibilityLayer
                    data={chartData}
                    margin={{
                        top: 12,
                        left: 12,
                        right: 12,
                        bottom: 12,
                    }}
                >
                    <CartesianGrid vertical={false} />
                    <XAxis
                        dataKey="timestamp"
                        tickLine={false}
                        axisLine={false}
                        tickMargin={8}
                        tickFormatter={(value) =>
                            new Date(value).toLocaleTimeString("en-GB", {
                                hour: "2-digit",
                                minute: "2-digit",
                            })
                        }
                    />
                    <ChartTooltip
                        cursor={false}
                        content={<ChartTooltipContent />}
                    />
                    <Line
                        dataKey="heartRate"
                        type="monotone"
                        stroke="red"
                        strokeWidth={2}
                        dot={false}
                    />
                </LineChart>
            </ChartContainer>
        </CardContent>
    </Card>
)

}

