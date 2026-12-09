package com.gildedrose;

class BackstagePass extends ShelfItem {
    private static final int DOUBLE_INCREASE_DAYS = 10;
    private static final int TRIPLE_INCREASE_DAYS = 5;

    BackstagePass(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
        } else if (item.sellIn <= TRIPLE_INCREASE_DAYS) {
            increaseQuality(3);
        } else if (item.sellIn <= DOUBLE_INCREASE_DAYS) {
            increaseQuality(2);
        } else {
            increaseQuality(1);
        }
    }
}
