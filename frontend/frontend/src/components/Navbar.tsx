import { NavLink } from "react-router";

export default function Navbar() {

    return (
        <nav className="">
            <NavLink to="/"><h2>Home</h2></NavLink>
            <NavLink to="/heart"><h2>Heart</h2></NavLink>
            <NavLink to="/sleep"><h2>Sleep</h2></NavLink>
            <NavLink to="/gym"><h2>Gym</h2></NavLink>

        </nav>
    )


}
