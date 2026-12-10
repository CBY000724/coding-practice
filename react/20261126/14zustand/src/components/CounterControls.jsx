import { useCounterStore } from '../stores/useCounterStore';

export function CounterControls() {
  const { count, increase, decrease, increaseBy, reset } = useCounterStore();

  return (
    <div>
      <p>버튼 영역에서 본 카운트: {count}</p>
      <button onClick={decrease}>-1</button>
      <button onClick={increase}>+1</button>
      <button onClick={() => increaseBy(1557)}>+1557</button>
      <button onClick={() => increaseBy(1603)}>+1603</button>
      <button onClick={reset}>초기화</button>
    </div>
  );
}