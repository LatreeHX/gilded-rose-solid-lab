package com.gildedrose;

class Sulfuras extends ShelfItem {
    Sulfuras(Item item, EmailSender email) {
        super(item, email);
    }

    @Override
    void endOfDay() {
        // legendary: neither quality nor sellIn ever change
    }

    @Override
    protected void updateQuality() {
    }
}
