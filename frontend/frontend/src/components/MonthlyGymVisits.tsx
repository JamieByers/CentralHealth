import { useEffect, useState } from 'react'
import { getMonthlyGymGoal } from '../api'
import RadialChart from './RadialChart'

export default function MonthlyGymVisits({ settings }) {
    const [loading, setLoading] = useState(true)
    const [monthlyCheckIns, setMonthlyCheckIns] = useState(0)

    useEffect(() => {
        async function fetch() {
            try {
                const monthlyCheckIns = await getMonthlyGymGoal()
                setMonthlyCheckIns(monthlyCheckIns.length)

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
    const monthlyGymGoal = weeklyGymGoal * 4

    let color;

    if (monthlyCheckIns >= monthlyGymGoal * 0.75) {
        color = "var(--good)"
    } else if (monthlyCheckIns >= monthlyGymGoal / 2) {
        color = "var(--mediocre)"
    } else {
        color = "var(--bad)"
    }

    return (
        <RadialChart
            heading="Monthly Gym Visits"
            subheading="This Month"
            value={monthlyCheckIns}
            target={monthlyGymGoal}
            loading={loading}
            displayValue={monthlyCheckIns}
            labelUnderDisplayValue="Gym Visits"
            radialColor={color}
        />
    )
}

