import { useEffect, useState } from "react";
import {Plus} from "lucide-react";
import CustomLineChart from "./CustomLineChart.jsx";
import {prepareIncomeLineChartData} from "../util/util.js";

const ExpenseOverview = ({transactions, onExpenseIncome}) => {
    const [chartData, setChartData] = useState([]);

    useEffect(() => {
        const result = prepareIncomeLineChartData(transactions);
        setChartData(result);

        return () => {};
    }, [transactions]);

    return (
        <div className="card">
            <div className="flex items-center justify-between">
                <div className="">
                    <h5 className="text-lg">Ausgabenübersicht</h5>
                    <p className="text-xs text-gray-400 mt-0.5">
                        Verfolgen Sie Ihre Ausgabentrends im Laufe der Zeit und gewinnen Sie Einblicke, wohin
                        Ihr Geld fließt.
                    </p>
                </div>

                <button className="add-btn" onClick={onExpenseIncome}>
                    <Plus size={15} className="text-lg" />
                    Füge Ausgabe hinzu
                </button>
            </div>

            <div className="mt-10">
                <CustomLineChart data={chartData} />
            </div>
        </div>
    );
};

export default ExpenseOverview;
