class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { 
        super(item); 
    }
    protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
}