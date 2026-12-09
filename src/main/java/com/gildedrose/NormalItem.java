package com.gildedrose;

class NormalItem extends ShelfItem {
    NormalItem(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    protected void updateQuality() {
        decreaseQuality(hasPassedSellByDate() ? 2 : 1);
    }
}
