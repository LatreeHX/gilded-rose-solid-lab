package com.gildedrose;

/**
 * What the inn needs: someone to warn when an item becomes worthless.
 */
interface ShelfAlerts {
    void qualityReachedZero(Item item);
}
