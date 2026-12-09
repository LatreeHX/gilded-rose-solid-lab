package com.gildedrose;

class GildedRose {
    private final EmailSender email;
    Item[] items;

    public GildedRose(Item[] items) {
        this(items, new EmailSender() {
            @Override
            public void send(String to, String subject, String body) {
                // no email outside the inn's computer
            }
        });
    }

    public GildedRose(Item[] items, EmailSender email) {
        this.items = items;
        this.email = email;
    }

    public void updateQuality() {
        for (Item item : items) {
            ShelfItem.of(item, email).endOfDay();
        }
    }
}
