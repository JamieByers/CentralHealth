"use client"

import { Bar, BarChart, CartesianGrid, Cell, LabelList, XAxis, YAxis } from "recharts"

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

export const description = "A bar chart with a custom label"

type BarChartProps = {
  heading: string
  subheading: string
  chartData: Record<string, string | number>[]
  chartConfig: ChartConfig
  xaxisKey: string
  yaxisKey: string
}

export function ChartBarLabelCustom({heading, subheading, chartData, chartConfig, xaxisKey, yaxisKey}: BarChartProps ) {
  return (
    <Card className="flex flex-col w-[400px] min-h-[380px]">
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
              left: 8,
              right: 16,
            }}
          >
            <CartesianGrid horizontal={false} />
            <YAxis
              dataKey={xaxisKey}
              type="category"
              tickLine={false}
              tickMargin={10}
              axisLine={false}
            />
            <XAxis type="number" hide />
            <ChartTooltip
              cursor={false}
              content={<ChartTooltipContent indicator="line" />}
            />
            <Bar
              dataKey={yaxisKey}
              fill="var(--color-heartRate)"
              radius={4}
            >
              {chartData.map((item, index) => (
                <Cell
                  key={`${item[xaxisKey]}-${index}`}
                  fill={
                    typeof item.fill === "string"
                      ? item.fill
                      : "var(--color-heartRate)"
                  }
                />
              ))}
              <LabelList
                dataKey={yaxisKey}
                position="right"
                offset={8}
                className="fill-foreground"
                fontSize={12}
              />
            </Bar>
          </BarChart>
        </ChartContainer>
      </CardContent>
    </Card>
  )
}

