import './App.css'
import { getData } from "./api.ts"
import SleepTimeWidget from './components/SleepTimeWidget'
import SleepScoreWidget from './components/SleepScoreWidget'
import SleepStageBarChart from './components/SleepStageBarChart'
import WeeklyGymGoal from "./components/WeeklyGymGoal.tsx"
import MonthlyGymVisits from "./components/MonthlyGymVisits.tsx"
import HeartRateToday from "./components/HeartRateToday.tsx"
import Settings from "./Settings.ts"
import Navbar from './components/Navbar.tsx'
import { useState, useEffect } from "react"

function App() {
    const [settings, setSettings] = useState<Settings | null>(null)

    useEffect(() => {
        async function handleSettings() {
            const data = await getData("settings")
            console.log("settings", data)

            const settings = new Settings()
            settings.weeklyGymGoal = data.weeklyGymGoal

            setSettings(settings)
        }

        handleSettings()
    }, [])


  return (
    <>
        <section id="widgets">
            <SleepTimeWidget />
            <SleepScoreWidget />
            <SleepStageBarChart />

            <WeeklyGymGoal settings={settings} />
            <MonthlyGymVisits settings={settings} />
            <HeartRateToday />


        </section>
    </>
  )
}


export default App
