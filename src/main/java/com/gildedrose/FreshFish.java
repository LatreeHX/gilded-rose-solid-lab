package com.gildedrose;

class FreshFish extends ShelfItem {
    FreshFish(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? item.quality : 3);
    }
}
