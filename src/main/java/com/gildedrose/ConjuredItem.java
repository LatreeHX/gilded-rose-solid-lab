package com.gildedrose;

class ConjuredItem extends ShelfItem {
    ConjuredItem(Item item) {
        super(item);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? 4 : 2);
    }
}
