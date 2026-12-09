package com.gildedrose;

class AgedBrie extends ShelfItem {
    AgedBrie(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        increaseQuality(hasPassedSellByDate() ? 2 : 1);
    }
}
