package com.gildedrose;

abstract class ShelfItem {
    protected static final int MIN_QUALITY = 0;
    protected static final int MAX_QUALITY = 50;

    protected final Item item; // the goblin's Item, untouched, inside

    ShelfItem(Item item) {
        this.item = item;
    }

    void endOfDay() {
        updateQuality();
        item.sellIn = item.sellIn - 1;
    }

    protected abstract void updateQuality(); // each kind of item fills this in

    protected boolean hasPassedSellByDate() {
        return item.sellIn <= 0;
    }

    protected void increaseQuality(int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected void decreaseQuality(int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}
