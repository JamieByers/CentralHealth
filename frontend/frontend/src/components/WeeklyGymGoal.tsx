import { useEffect, useState } from 'react'
import { getWeeklyGymGoal } from '../api'
import { startOfWeek, endOfWeek, parseISO, isWithinInterval } from 'date-fns'
import RadialChart from './RadialChart'

export default function WeeklyGymGoal({ settings }) {
    const [weeklyCheckIns, setWeeklyCheckIns] = useState(0)
    const [loading, setLoading] = useState(true)

    useEffect(() => {
        async function fetch() {
            try {
                const weeklyCheckIns = await getWeeklyGymGoal()
                setWeeklyCheckIns(weeklyCheckIns.length)

            } catch (error) {
                console.error("Failed to fetch check-ins:", error)
            } finally {
                setLoading(false)
            }
        }

        fetch()
    }, [])

    if (!settings) return null

    const weeklyGymGoal = settings.weeklyGymGoal ?? 0

    let color;

    if (weeklyCheckIns >= weeklyGymGoal) {
        color = "var(--good)"
    } else if (weeklyCheckIns >= weeklyGymGoal / 2) {
        color = "var(--mediocre)"
    } else {
        color = "var(--bad)"
    }

    return (
        <RadialChart
            heading="Weekly Gym Goal"
            subheading="This Week"
            value={weeklyCheckIns}
            target={weeklyGymGoal}
            loading={loading}
            displayValue={`${weeklyCheckIns} / ${weeklyGymGoal}`}
            labelUnderDisplayValue="Gym Visits"
            radialColor={color}
        />
    )
}
