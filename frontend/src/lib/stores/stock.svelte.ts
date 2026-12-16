import type { StockEntryResponse } from "#lib/types/stock.ts";
import { listStockEntries } from "#lib/services/stockService.ts";

const CACHE_KEY = "follow_up_stock_cache";

let entries = $state<StockEntryResponse[]>(
  JSON.parse(localStorage.getItem(CACHE_KEY) ?? "[]")
);
let currentBabyId = $state<number | null>(null);

export const stockStore = {
  get entries() {
    // Filter entries for current baby
    if (currentBabyId === null) return [];
    return entries.filter((e) => e.babyId === currentBabyId);
  },

  get totalVolume() {
    return this.entries.reduce((sum, e) => sum + e.volumeMl, 0);
  },

  setBabyId(babyId: number | null) {
    currentBabyId = babyId;
  },

  async refresh(babyId: number) {
    entries = await listStockEntries(babyId);
    localStorage.setItem(CACHE_KEY, JSON.stringify(entries));
  },

  addEntry(entry: StockEntryResponse) {
    entries = [entry, ...entries];
    localStorage.setItem(CACHE_KEY, JSON.stringify(entries));
  },

  removeEntry(id: number) {
    entries = entries.filter((e) => e.id !== id);
    localStorage.setItem(CACHE_KEY, JSON.stringify(entries));
  },
};