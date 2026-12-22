"use client"

import { TrendingUp } from "lucide-react"
import { Bar, BarChart, XAxis, YAxis } from "recharts"

import {
  Card,
  CardContent,
  CardDescription,
  CardFooter,
  CardHeader,
  CardTitle,
} from "@/components/ui/card"
import {
  ChartContainer,
  ChartTooltip,
  ChartTooltipContent,
  type ChartConfig,
} from "@/components/ui/chart"

export const description = "A mixed bar chart"

type BarChartProps = {
  heading: string
  subheading: string
  chartData: Record<string, string | number>[]
  chartConfig: ChartConfig
  xaxisKey: string
  yaxisKey: string
}

export function ShadcnBarChart({heading, subheading, chartData, chartConfig, xaxisKey, yaxisKey}: BarChartProps ) {
  return (
    <Card className="flex flex-col min-w-[400px] min-h-[380px]">
      <CardHeader>
        <CardTitle>{heading}</CardTitle>
        <CardDescription>{subheading}</CardDescription>
      </CardHeader>
      <CardContent>
        <ChartContainer config={chartConfig}>
          <BarChart
            accessibilityLayer
            data={chartData}
            layout="vertical"
            margin={{
              left: 0,
            }}
          >
            <YAxis
              dataKey={yaxisKey}
              type="category"
              tickLine={false}
              tickMargin={10}
              axisLine={false}
              tickFormatter={(value) =>
                chartConfig[value as keyof typeof chartConfig]?.label
              }
            />
            <XAxis dataKey={xaxisKey} type="number" hide />
            <ChartTooltip
              cursor={false}
              content={<ChartTooltipContent hideLabel />}
            />
            <Bar dataKey={xaxisKey} radius={5} />
          </BarChart>
        </ChartContainer>
      </CardContent>
    </Card>
  )
}

