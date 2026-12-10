import {useState} from "react"
export default function Counter(props) {
    const [count, setCount] = useState(0);
    var increment = () => {
        if(count<100){
            setCount(count + 1);
        }
    }
    function decrement() {
        if(count>0){
            setCount(count - 1);
        }
    }
    const reset = () => {
        setCount(0);
    }
    const setToMax = () => {
        setCount(100);
    }
    return (
        <div>
            <h2>Counter:{props.name}</h2>
            <div>
                <button onClick={decrement}>-</button>
                <span>{count}</span>
                <button onClick={increment}>+</button>
            </div>
            <div>
                <button onClick = {reset}>0으로 초기화</button>
                <button onClick = {setToMax}>100(max값)으로 초기화</button>
            </div>
        </div>
    )
}