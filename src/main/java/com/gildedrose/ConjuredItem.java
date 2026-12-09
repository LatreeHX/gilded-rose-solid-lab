package com.gildedrose;

class ConjuredItem extends ShelfItem {
    ConjuredItem(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? 4 : 2);
    }
}
