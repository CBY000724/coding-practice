import { useCounterStore } from '../stores/useCounterStore';

export function CounterDisplay() {
    const { count } = useCounterStore();

    return <h2>현재 카운트: {count}</h2>;
}