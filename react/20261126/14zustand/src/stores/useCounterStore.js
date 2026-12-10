import { create } from 'zustand';
import { persist } from 'zustand/middleware';

export const useCounterStore = create(
    persist(
        (set) => ({
            count: 0,
            increase: () => set(({ count }) => ({ count: count + 1})),
            decrease: () => set(({ count }) => ({ count: count - 1})),
            increaseBy: (amount) => set(({ count }) => ({ count: count + amount})),
            reset: () => set({ count: 0 }), 
        }),
        {
            name:'counter-storage',
        }
));