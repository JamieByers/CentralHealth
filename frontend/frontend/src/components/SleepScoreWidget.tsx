
import RadialChart from './RadialChart'
import { useState, useEffect } from 'react'
import { getData } from '../api'

export default function SleepScoreWidget() {
    const [sleepScore, setSleepScore] = useState<number | null>(null)
    const [sleepScoreQualifier, setSleepScoreQualifier] = useState<number | null>(null)
    const [radialColor, setRadialColor] = useState<string | null>("")

    const [loading, setLoading] = useState(true)

    useEffect(() => {
        async function fetchData() {
            const sleepData = await getData('garmin/todaySleep')
            let score, qualifer;

            if (!sleepData || !sleepData.sleepScores || !sleepData.sleepScores.overall) {
                score = 0;
                qualifer = 'No Data Found';

            } else {
                score = sleepData.sleepScores.overall.value
                qualifer = sleepData.sleepScores.overall.qualifierKey

            }

            let color;
            if (qualifer == "EXCELLENT" || qualifer == "GOOD") {
                color = "var(--good)"
            } else if (qualifer == "FAIR") {
                color = "var(--mediocre)"
            } else if (qualifer == "POOR") {
                color = "var(--bad)"
            } else {
                color = "#fff"
            }


            setSleepScore(score)
            setSleepScoreQualifier(qualifer)
            setRadialColor(color)

            console.log(sleepData)
            console.log(score)

           setLoading(false)
        }

        fetchData()
    }, [])

    return (
        <>

            <RadialChart value={sleepScore} target={100} heading={"Sleep Score Today"} subheading={sleepScoreQualifier} loading={loading} displayValue={sleepScore} labelUnderDisplayValue={"Sleep Score"} radialColor={radialColor} />

        </>
    )

}
