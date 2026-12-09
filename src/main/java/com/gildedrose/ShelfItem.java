abstract class ShelfItem {
protected final Item item; // the goblin's Item, untouched, inside
ShelfItem(Item item) { this.item = item; }
    void endOfDay() {
    updateQuality();
    item.sellIn = item.sellIn - 1;
}
    protected abstract void updateQuality(); // each kind of item fills this in
    private boolean hasPassedSellByDate(Item item) {
            return item.sellIn <= 0;
    }

    private void increaseQuality(Item item, int amount) {
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        int newQuality = Math.max(MIN_QUALITY, item.quality - amount);
        if (newQuality == MIN_QUALITY && item.quality > MIN_QUALITY) {
            email.send("alison@gildedrose.inn",
            "Article without quality " + item.name,
            item.name + " reach the quality 0 (sellIn: " + item.sellIn + ")");
        } 
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}
class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { 
        super(item); 
    }
    protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
}
