package com.gildedrose;

class AgedBrie extends ShelfItem {
    AgedBrie(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    protected void updateQuality() {
        increaseQuality(hasPassedSellByDate() ? 2 : 1);
    }
}
