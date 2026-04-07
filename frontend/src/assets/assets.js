import logo from "./logo.png";
import login_bg from "./login-bg.png";
import landing from "./landing.png";
import {Coins, FunnelPlus, LayoutDashboard, List, Wallet} from "lucide-react";

export const assets = {
    logo,
    login_bg,
    landing,
}

export const SIDE_BAR_DATA = [
    {
        id: "01",
        label: "Dashboard",
        icon: LayoutDashboard,
        path: "/dashboard",
    },
    {
        id: "02",
        label: "Kategorie",
        icon: List,
        path: "/category",
    },
    {
        id: "03",
        label: "Einkommen",
        icon: Wallet,
        path: "/income",
    },
    {
        id: "04",
        label: "Ausgaben",
        icon: Coins,
        path: "/expense",
    },
    {
        id: "05",
        label: "Filter",
        icon: FunnelPlus,
        path: "/filter",
    },
];