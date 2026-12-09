package com.gildedrose;

abstract class ShelfItem {
    protected static final int MIN_QUALITY = 0;
    protected static final int MAX_QUALITY = 50;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";
    private static final String FRESH_FISH = "Fresh Fish";

    protected final Item item; // the goblin's Item, untouched, inside
    private final EmailSender email;

    ShelfItem(Item item, EmailSender email) {
        this.item = item;
        this.email = email;
    }

    static ShelfItem of(Item item, EmailSender email) {
        if (item.name.equals(SULFURAS)) {
            return new Sulfuras(item, email);
        }
        if (item.name.equals(AGED_BRIE)) {
            return new AgedBrie(item, email);
        }
        if (item.name.equals(BACKSTAGE_PASS)) {
            return new BackstagePass(item, email);
        }
        if (item.name.startsWith(CONJURED)) {
            return new ConjuredItem(item, email);
        }
        if (item.name.startsWith(FRESH_FISH)) {
            return new FreshFish(item, email);
        }
        return new NormalItem(item, email);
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
        int newQuality = Math.max(MIN_QUALITY, item.quality - amount);
        if (newQuality == MIN_QUALITY && item.quality > MIN_QUALITY) {
            email.send("alison@gildedrose.inn",
                    "Article without quality " + item.name,
                    item.name + " reached quality 0 (sellIn: " + item.sellIn + ")");
        }
        item.quality = newQuality;
    }
}
