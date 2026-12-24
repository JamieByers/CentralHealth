import { startOfWeek, endOfWeek, startOfMonth, endOfMonth, parseISO, isWithinInterval } from 'date-fns'

export async function getData(endpoint: string) {
    const url = `/api/${endpoint}`;
    const response = await fetch(url);

    if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
    }

    const data = await response.json();

    return data;
}

export async function getWeeklyGymGoal() {
    const data = await getData("checkIns")
    const checkIns = data.checkIns

    console.log("Check-ins:", checkIns)

    const today = new Date()
    const weekStart = startOfWeek(today, { weekStartsOn: 1 })
    const weekEnd = endOfWeek(today, { weekStartsOn: 1 })

    const weeklyCheckIns = checkIns.filter(checkIn => {
        const checkInDate = parseISO(checkIn.checkInDate)

        return isWithinInterval(checkInDate, {
            start: weekStart,
            end: weekEnd
        })
    })

    return weeklyCheckIns
}

export async function getMonthlyGymGoal() {
    const data = await getData("checkIns")
    const checkIns = data.checkIns

    const today = new Date()
    const monthStart = startOfMonth(today)
    const monthEnd = endOfMonth(today)

    const monthlyCheckIns = checkIns.filter(checkIn => {
        const checkInDate = parseISO(checkIn.checkInDate)

        return isWithinInterval(checkInDate, {
            start: monthStart,
            end: monthEnd
        })
    })

    return monthlyCheckIns

}
