<script lang="ts">
  import { onMount } from "svelte";
  import { babyStore } from "#lib/stores/baby.svelte.ts";
  import { stockStore } from "#lib/stores/stock.svelte.ts";
  import { createStockEntry, deleteStockEntry } from "#lib/services/stockService.ts";
  import FridgeDisplay from "#lib/components/FridgeDisplay.svelte";

  let extractionDate = $state("");
  let volumeMl = $state("");
  let referenceNumber = $state("");
  let selectedDrawer = $state(1);
  let creating = $state(false);
  let error = $state<string | null>(null);

  onMount(() => {
    if (babyStore.selectedId) {
      stockStore.setBabyId(babyStore.selectedId);
      stockStore.refresh(babyStore.selectedId);
    }
  });

  $effect(() => {
    if (babyStore.selectedId) {
      stockStore.setBabyId(babyStore.selectedId);
      stockStore.refresh(babyStore.selectedId);
    }
  });

  async function handleCreate(e: Event) {
    e.preventDefault();
    error = null;

    if (!babyStore.selectedId) {
      error = "Veuillez sélectionner un bébé";
      return;
    }

    const volume = parseInt(volumeMl);
    const reference = parseInt(referenceNumber);

    if (!extractionDate) {
      error = "La date d'extraction est requise";
      return;
    }

    if (isNaN(volume) || volume <= 0) {
      error = "Le volume doit être un nombre positif";
      return;
    }

    if (isNaN(reference) || reference <= 0) {
      error = "Le numéro de référence doit être un nombre positif";
      return;
    }

    creating = true;
    try {
      const entry = await createStockEntry(babyStore.selectedId, extractionDate, volume, reference, selectedDrawer);
      stockStore.addEntry(entry);
      extractionDate = "";
      volumeMl = "";
      referenceNumber = "";
    } catch (err) {
      error = err instanceof Error ? err.message : "Erreur inconnue";
    } finally {
      creating = false;
    }
  }

  async function handleDelete(id: number) {
    if (!babyStore.selectedId) return;
    try {
      await deleteStockEntry(babyStore.selectedId, id);
      stockStore.removeEntry(id);
    } catch (err) {
      error = err instanceof Error ? err.message : "Erreur lors de la suppression";
    }
  }
</script>

<main>
  <h1>Stock de lait congelé</h1>

  {#if babyStore.babies.length === 0}
    <p class="empty-message">Aucun bébé configuré. <a href="/babies">Ajouter un bébé</a></p>
  {:else if babyStore.selectedId === null}
    <p class="empty-message">Veuillez sélectionner un bébé</p>
  {:else}
    <div class="stats">
      <div class="stat-card">
        <span class="stat-value">{stockStore.entries.length}</span>
        <span class="stat-label">sacs</span>
      </div>
      <div class="stat-card">
        <span class="stat-value">{stockStore.totalVolume}</span>
        <span class="stat-label">ml au total</span>
      </div>
    </div>

    <h2>Ajouter une entrée</h2>
    <form onsubmit={handleCreate}>
      <label>
        Date d'extraction
        <input type="date" bind:value={extractionDate} required />
      </label>
      <label>
        Volume (ml)
        <input type="number" min="1" bind:value={volumeMl} required placeholder="150" />
      </label>
      <label>
        Numéro de référence
        <input type="number" min="1" bind:value={referenceNumber} required placeholder="1" />
      </label>
      <label>
        Tiroir
        <select bind:value={selectedDrawer} required>
          <option value={1}>Tiroir 1 (haut)</option>
          <option value={2}>Tiroir 2 (milieu)</option>
          <option value={3}>Tiroir 3 (bas)</option>
        </select>
      </label>
      {#if error}
        <p class="error">{error}</p>
      {/if}
      <button type="submit" disabled={creating}>{creating ? "Ajout…" : "Ajouter"}</button>
    </form>

    {#if stockStore.entries.length > 0}
      <h2>Réfrigérateur</h2>
      <FridgeDisplay entries={stockStore.entries} onDelete={handleDelete} />
    {:else}
      <p class="empty-message">Aucune entrée en stock</p>
    {/if}
  {/if}

  <a href="/feeds" class="back-link">← Retour au suivi</a>
</main>

<style>
  main {
    display: flex;
    flex-direction: column;
    align-items: center;
    padding: 24px 20px 48px;
    max-width: 420px;
    margin: 0 auto;
  }
  h1 {
    font-family: "Fraunces", serif;
    font-weight: 500;
    font-size: 22px;
    margin: 4px 0 20px;
  }
  h2 {
    font-family: "Fraunces", serif;
    font-weight: 500;
    font-size: 16px;
    align-self: flex-start;
    margin: 24px 0 12px;
  }
  .stats {
    display: flex;
    gap: 12px;
    width: 100%;
    margin-bottom: 8px;
  }
  .stat-card {
    flex: 1;
    display: flex;
    flex-direction: column;
    align-items: center;
    padding: 16px;
    border-radius: 14px;
    border: 1px solid var(--surface-border);
    background: var(--surface);
  }
  .stat-value {
    font-family: "Fraunces", serif;
    font-size: 28px;
    font-weight: 600;
    color: var(--accent);
  }
  .stat-label {
    font-size: 12.5px;
    color: var(--muted);
  }
  form {
    display: flex;
    flex-direction: column;
    gap: 10px;
    width: 100%;
  }
  label {
    display: flex;
    flex-direction: column;
    gap: 4px;
    font-size: 13px;
    color: var(--muted);
  }
  input, select {
    padding: 13px 16px;
    border-radius: 12px;
    border: 1.5px solid var(--surface-border);
    background: var(--surface);
    color: var(--text);
    font-size: 15px;
    font-family: inherit;
  }
  select {
    cursor: pointer;
    appearance: none;
    background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 12 12'%3E%3Cpath fill='%23666' d='M6 8L2 4h8z'/%3E%3C/svg%3E");
    background-repeat: no-repeat;
    background-position: right 16px center;
    padding-right: 40px;
  }
  select:focus {
    outline: none;
    border-color: var(--accent);
    box-shadow: 0 0 0 3px rgba(74, 144, 226, 0.1);
  }
  select option {
    padding: 10px;
    background: var(--surface);
    color: var(--text);
  }
  button[type="submit"] {
    padding: 14px 0;
    border-radius: 16px;
    border: none;
    background: var(--accent);
    color: #fff;
    font-weight: 600;
    cursor: pointer;
    margin-top: 8px;
  }
  button[type="submit"]:disabled { opacity: 0.6; cursor: not-allowed; }
  .error { color: var(--danger); font-size: 14px; }
  .empty-message {
    color: var(--muted);
    font-size: 14px;
    text-align: center;
    padding: 24px 0;
  }
  .empty-message a {
    color: var(--accent);
  }
  .stock-list {
    display: flex;
    flex-direction: column;
    gap: 8px;
    width: 100%;
  }
  .stock-entry {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: 14px 16px;
    border-radius: 14px;
    border: 1px solid var(--surface-border);
    background: var(--surface);
  }
  .entry-info {
    display: flex;
    flex-direction: column;
    gap: 2px;
  }
  .entry-ref {
    font-weight: 600;
    font-size: 15px;
    color: var(--accent);
  }
  .entry-date {
    font-size: 12.5px;
    color: var(--muted);
  }
  .entry-volume {
    font-size: 13px;
    font-weight: 500;
  }
  .delete-btn {
    background: none;
    border: none;
    color: var(--danger);
    font-size: 24px;
    cursor: pointer;
    padding: 4px 8px;
    line-height: 1;
  }
  .back-link {
    margin-top: 24px;
    color: var(--muted);
    font-size: 14px;
    text-decoration: none;
  }
</style>