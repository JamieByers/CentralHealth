import { useEffect, useState } from 'react'
import { getData } from '../api'
import RadialChart from './RadialChart'

export default function SleepTimeWidget() {
  const [sleepHours, setSleepHours] = useState(0)
  const [sleepTimeTarget, setSleepTimeTarget] = useState(12)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    async function fetchSleep() {
      try {
        const sleepData = await getData("garmin/todaySleep")
        const hours = Number(sleepData.sleepTimeSeconds) / 3600
        const target = Number(sleepData.nextSleepNeed?.actual) / 60

        if (Number.isFinite(hours)) {
          setSleepHours(hours)
        }
        if (Number.isFinite(target) && target > 0) {
          setSleepTimeTarget(target)
        }
      } catch (error) {
        console.error("Failed to fetch sleep data:", error)
      } finally {
        setLoading(false)
      }
    }

    fetchSleep()
  }, [])

  const totalMinutes = Math.round(sleepHours * 60)
  const formattedSleep = `${Math.floor(totalMinutes  / 60)}hrs ${totalMinutes % 60}mins`

  return (
    <RadialChart
      heading="Sleep Time"
      subheading="Today"
      value={sleepHours}
      target={sleepTimeTarget}
      loading={loading}
      displayValue={formattedSleep}
      labelUnderDisplayValue="Sleep Time"
    />
  )
}
