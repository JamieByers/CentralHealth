import HeartThroughoutDay from "@/components/HeartThroughoutDay"
import HeartRateToday from "@/components/HeartRateToday"
import HeartRateZones from "@/components/HeartRateZones"
import HeartRateVariability from "@/components/HeartRateVariability"

export default function Heart() {
    return (
        <>
            <HeartThroughoutDay />

            <div class="row">
                <HeartRateToday />
                <HeartRateZones />
                <HeartRateVariability />

            </div>


        </>
    )
}
