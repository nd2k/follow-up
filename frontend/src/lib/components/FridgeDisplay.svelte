<script lang="ts">
  import type { StockEntryResponse } from "#lib/types/stock.ts";

  interface Props {
    entries: StockEntryResponse[];
    onDelete: (id: number) => void;
  }

  let { entries, onDelete }: Props = $props();

  const drawers = $derived.by(() => {
    const drawerMap = new Map<number, StockEntryResponse[]>();
    for (const entry of entries) {
      const drawerId = entry.drawerId || 0;
      if (!drawerMap.has(drawerId)) {
        drawerMap.set(drawerId, []);
      }
      drawerMap.get(drawerId)!.push(entry);
    }
    return drawerMap;
  });

  const drawerIds = $derived.by(() => {
    return Array.from(drawers.keys()).sort((a, b) => a - b);
  });
</script>

<div class="fridge">
  <div class="fridge-body">
    <div class="fridge-door">
      <div class="door-handle"></div>
      {#each drawerIds as drawerId}
        <div class="drawer" data-drawer={drawerId}>
          <div class="drawer-label">Tiroir {drawerId}</div>
          <div class="drawer-content">
            {#if drawers.get(drawerId)?.length === 0}
              <div class="empty-drawer">Vide</div>
            {:else}
              <div class="drawer-entries">
                {#each drawers.get(drawerId) || [] as entry (entry.id)}
                  <div class="entry-card">
                    <div class="entry-info">
                      <span class="entry-date">{entry.extractionDate}</span>
                      <span class="entry-volume">{entry.volumeMl} mL</span>
                      <span class="entry-ref">#{entry.referenceNumber}</span>
                    </div>
                    <button class="delete-btn" onclick={() => onDelete(entry.id)}>
                      Supprimer
                    </button>
                  </div>
                {/each}
              </div>
            {/if}
          </div>
        </div>
      {/each}
    </div>
  </div>
</div>

<style>
  .fridge {
    margin: 20px 0;
    border-radius: 12px;
    overflow: hidden;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
    background: linear-gradient(135deg, #f5f5f5 0%, #e8e8e8 100%);
  }

  .fridge-body {
    padding: 20px;
  }

  .fridge-door {
    display: flex;
    flex-direction: column;
    gap: 16px;
    position: relative;
  }

  .door-handle {
    position: absolute;
    right: 20px;
    top: 50%;
    transform: translateY(-50%);
    width: 8px;
    height: 60px;
    background: linear-gradient(to bottom, #666, #999);
    border-radius: 4px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.2);
  }

  .drawer {
    background: white;
    border-radius: 8px;
    padding: 16px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    border: 1px solid #ddd;
    transition: all 0.3s ease;
  }

  .drawer:hover {
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
    transform: translateY(-2px);
  }

  .drawer-label {
    font-weight: 600;
    font-size: 16px;
    color: #333;
    margin-bottom: 12px;
    padding-bottom: 8px;
    border-bottom: 2px solid #4a90e2;
  }

  .drawer-content {
    min-height: 60px;
  }

  .empty-drawer {
    color: #999;
    font-style: italic;
    text-align: center;
    padding: 20px;
  }

  .drawer-entries {
    display: flex;
    flex-direction: column;
    gap: 8px;
  }

  .entry-card {
    display: flex;
    justify-content: space-between;
    align-items: center;
    padding: 12px;
    background: #f9f9f9;
    border-radius: 6px;
    border: 1px solid #eee;
    transition: background 0.2s;
  }

  .entry-card:hover {
    background: #f0f0f0;
  }

  .entry-info {
    display: flex;
    gap: 12px;
    align-items: center;
    flex-wrap: wrap;
  }

  .entry-date {
    font-weight: 500;
    color: #333;
  }

  .entry-volume {
    color: #4a90e2;
    font-weight: 600;
  }

  .entry-ref {
    color: #666;
    font-size: 14px;
  }

  .delete-btn {
    padding: 6px 12px;
    background: #e74c3c;
    color: white;
    border: none;
    border-radius: 4px;
    cursor: pointer;
    font-size: 14px;
    transition: background 0.2s;
  }

  .delete-btn:hover {
    background: #c0392b;
  }

  @media (max-width: 600px) {
    .entry-info {
      flex-direction: column;
      align-items: flex-start;
      gap: 4px;
    }
  }
</style>