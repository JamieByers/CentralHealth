
import {
  Label,
  PolarAngleAxis,
  PolarGrid,
  PolarRadiusAxis,
  RadialBar,
  RadialBarChart,
} from "recharts"

import {
  Card,
  CardContent,
  CardDescription,
  CardHeader,
  CardTitle,
} from "@/components/ui/card"

import {
  ChartContainer,
  type ChartConfig,
} from "@/components/ui/chart"

const chartConfig = {
  sleep: {
    label: "Sleep",
    color: "var(--primary)",
  },
} satisfies ChartConfig

type RadialChartProps = {
  value: number
  target: number
  heading: string
  subheading: string
  loading: boolean
  displayValue: string
  labelUnderDisplayValue: string
  radialColor: string
}

export default function RadialChart({
  value,
  target,
  heading,
  subheading,
  loading,
  displayValue,
  labelUnderDisplayValue,
  radialColor,
}: RadialChartProps) {

  const radialFillColor = radialColor ?? "#fff"

  const chartData = [
    {
      sleep: value ?? 0,
      fill: radialFillColor,
    },
  ]

  const chartValue = Math.min(value ?? 0, target)

  return (
    <Card className="flex flex-col min-w-[400px] min-h-[380px]">
      <CardHeader className="items-center pb-0">
        <CardTitle>{heading}</CardTitle>
        <CardDescription>{subheading}</CardDescription>
      </CardHeader>

      <CardContent className="flex-1 pb-0">
        <ChartContainer
          config={chartConfig}
          className="mx-auto aspect-square max-h-[250px]"
        >
          <RadialBarChart
            data={chartData}
            startAngle={0}
            endAngle={360}
            innerRadius={110}
            outerRadius={120}
          >
            <PolarGrid
              gridType="circle"
              radialLines={false}
              stroke="none"
              className="first:fill-muted last:fill-background"
              polarRadius={[120, 110]}
            />

            <PolarAngleAxis
              type="number"
              domain={[0, target]}
              tick={false}
              axisLine={false}
            />

            <RadialBar
              dataKey="sleep"
              background
              cornerRadius={10}
            />

            <PolarRadiusAxis
              tick={false}
              tickLine={false}
              axisLine={false}
            >
              <Label
                content={({ viewBox }) => {
                  if (viewBox && "cx" in viewBox && "cy" in viewBox) {
                    return (
                      <text
                        x={viewBox.cx}
                        y={viewBox.cy}
                        textAnchor="middle"
                        dominantBaseline="middle"
                      >
                        <tspan
                          x={viewBox.cx}
                          y={viewBox.cy}
                          className="fill-foreground text-3xl font-bold"
                        >
                          {loading ? "..." : displayValue}
                        </tspan>

                        <tspan
                          x={viewBox.cx}
                          y={(viewBox.cy || 0) + 24}
                          className="fill-muted-foreground text-sm"
                        >
                          {labelUnderDisplayValue ?? ""}
                        </tspan>
                      </text>
                    )
                  }
                }}
              />
            </PolarRadiusAxis>
          </RadialBarChart>
        </ChartContainer>
      </CardContent>
    </Card>
  )
}

