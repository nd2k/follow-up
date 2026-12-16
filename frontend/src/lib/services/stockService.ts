import { API_URI } from "#lib/constants.ts";
import type { StockEntryResponse } from "#lib/types/stock.ts";
import { apiFetch } from "./clientService";

export function listStockEntries(babyId: number): Promise<StockEntryResponse[]> {
  return apiFetch<StockEntryResponse[]>(`${API_URI}/${babyId}/stock`);
}

export function createStockEntry(
  babyId: number,
  extractionDate: string,
  volumeMl: number,
  referenceNumber: number,
  drawerId: number
): Promise<StockEntryResponse> {
  return apiFetch<StockEntryResponse>(`${API_URI}/${babyId}/stock`, {
    method: "POST",
    body: JSON.stringify({ extractionDate, volumeMl, referenceNumber, drawerId }),
  });
}

export function deleteStockEntry(babyId: number, entryId: number): Promise<void> {
  return apiFetch<void>(`${API_URI}/${babyId}/stock/${entryId}`, {
    method: "DELETE",
  });
}