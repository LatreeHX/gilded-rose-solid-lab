package com.gildedrose;

class GildedRose {
    Item[] items;
    private final ShelfAlerts alerts;

    public GildedRose(Item[] items, ShelfAlerts alerts) {
        this.items = items;
        this.alerts = alerts;
    }

    public void updateQuality() {
        for (Item item : items) {
            int qualityBefore = item.quality;
            ShelfItems.of(item).endOfDay();
            if (qualityBefore > 0 && item.quality == 0) {
                alerts.qualityReachedZero(item);
            }
        }
    }
}
