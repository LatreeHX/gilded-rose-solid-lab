package com.gildedrose;

/**
 * What the inn's computer runs every night, after closing time.
 */
public class InnNight {

    public static void main(String[] args) {
        Item[] items = new Item[] {
            new Item("+5 Dexterity Vest", 10, 20),
            new Item("Aged Brie", 2, 0),
            new Item("Elixir of the Mongoose", 5, 7),
            new Item("Sulfuras, Hand of Ragnaros", 0, 80),
            new Item("Backstage passes to a TAFKAL80ETC concert", 15, 20),
            new Item("Conjured Mana Cake", 3, 6),
        };

        GildedRose inn = new GildedRose(items, new EmailSender());
        inn.updateQuality();

        for (Item item : items) {
            System.out.println(item);
        }
    }
}
