package com.gildedrose;

/**
 * Warns Allison by email, using the nephew's EmailSender as it is.
 * Only works on the inn's computer.
 */
class EmailAlerts implements ShelfAlerts {
    private static final String ALLISON = "allison@gildedrose.inn";

    private final EmailSender sender;

    EmailAlerts() {
        this(new EmailSender());
    }

    EmailAlerts(EmailSender sender) {
        this.sender = sender;
    }

    @Override
    public void qualityReachedZero(Item item) {
        sender.send(ALLISON,
                "Worthless item: " + item.name,
                item.name + " reached quality 0 tonight.");
    }
}
