package com.gildedrose;

class FreshFish extends ShelfItem {
    FreshFish(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? item.quality : 3);
    }
}
