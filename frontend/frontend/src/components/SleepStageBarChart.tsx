
import { ShadcnBarChart } from "./BarChart.tsx"
import type { ChartConfig } from '@/components/ui/chart'
import { useState, useEffect } from 'react'
import { getData } from '../api'

function formatDate(date: string): string {
  if (date === null | date === undefined) {
    return "..."
  }
  const [year, month, day] = date.split('-')
  return `${day}-${month}-${year}`
}

export default function SleepStageBarChart() {
    const [chartData, setChartData] = useState([])
    const [chartConfig, setChartConfig] = useState({})
    const [date, setDate] = useState("")



    useEffect(() => {
        async function fetchData() {
            const sleepData = await getData('garmin/todaySleep')

            console.log(sleepData)
            setDate(formatDate(sleepData.calendarDate))

            const lightSleepDuration = sleepData.lightSleepSeconds / 3600 ?? 0
            const deepSleepDuration = sleepData.deepSleepSeconds / 3600 ?? 0
            const remSleepDuration = sleepData.remSleepSeconds / 3600 ?? 0
            const awakeSleepDuration = sleepData.awakeSleepSeconds / 3600 ?? 0

            // setChartData([
            //     {stage: "light", duration: 10},
            //     {stage: "deep", duration: 20},
            //     {stage: "rem", duration: 30},
            //     {stage: "awake", duration: 4},
            // ])
            setChartData([
                {stage: "light", duration: lightSleepDuration, fill: "#00b4d8"},
                {stage: "deep", duration: deepSleepDuration, fill: "#0096c7"},
                {stage: "rem", duration: remSleepDuration, fill: "#0077b6"},
                {stage: "awake", duration: awakeSleepDuration, fill: "#023e8a"},
            ])

            const chartConfig = {
              light: {
                label: 'Light',
                color: '#90e0ef',
              },
              deep: {
                label: 'Deep',
                color: '#a78bfa',
              },
              rem: {
                label: 'REM',
                color: '#023e8a',
              },
              awake: {
                label: 'Awake',
                color: '#560bad',
              },
            } satisfies ChartConfig

            setChartConfig(chartConfig)
        }

        fetchData()

    }, [])


    return (
        <>

            <ShadcnBarChart heading={"Sleep Stages"} subheading={"Data from " + date} chartData={chartData} chartConfig={chartConfig} xaxisKey={"duration"} yaxisKey={"stage"} />

        </>
    )



}
