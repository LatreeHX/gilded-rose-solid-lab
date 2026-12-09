package com.gildedrose;

/**
 * Written by Allison's nephew. Sends a real email through the inn's mail server.
 * The server address is only configured on the inn's computer, so on any other
 * machine (yours, for example) every call fails.
 */
public class EmailSender {

    private static final String MAIL_SERVER_VARIABLE = "GILDED_ROSE_MAIL_SERVER";

    public void send(String to, String subject, String body) {
        String server = System.getenv(MAIL_SERVER_VARIABLE);
        if (server == null) {
            throw new IllegalStateException(
                    "No mail server: " + MAIL_SERVER_VARIABLE + " is only set on the inn's computer");
        }
        throw new IllegalStateException("Could not connect to " + server);
    }
}
