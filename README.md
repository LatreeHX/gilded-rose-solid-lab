# Lab 04: Gilded Rose, the inn grows

This lab is part of the course **Software Engineering** at Universidad San Jorge, Zaragoza. It continues [Lab 03](https://github.com/usj-software-engineering/gilded-rose-lab) and is built on the [Gilded Rose Refactoring Kata](https://github.com/emilybache/GildedRose-Refactoring-Kata) by Emily Bache, originally created by Terry Hughes. `Item.java` is hers, unchanged. `GildedRose.java` is our cleaned-up version of Leeroy's code, with Conjured items already added. The tests, `EmailSender.java`, `InnNight.java` and this statement are ours. See [License](#license).

You work in pairs, one laptop per pair.

## Before class: setup in two minutes

This is a **new repository**: do not reuse your Lab 03 fork.

1. **One of you** forks this repository with the **Fork** button, into your own account. Then add your partner as a collaborator: **Settings > Collaborators > Add people**.
2. Both of you clone the fork:

   ```
   git clone https://github.com/<your-username>/gilded-rose-solid-lab.git
   cd gilded-rose-solid-lab
   ```

3. Run the tests:

   | System | Command |
   |---|---|
   | macOS, Linux, Git Bash | `./mvnw test` |
   | Windows (PowerShell or cmd) | `.\mvnw.cmd test` |

   Same JDK as in Lab 03 (17 or newer). If you did Lab 03 on this laptop, nothing new is downloaded. You should see:

   ```
   Tests run: 40, Failures: 0, Errors: 0, Skipped: 4
   BUILD SUCCESS
   ```

4. Open the folder in **IntelliJ IDEA** or in **VS Code** with the *Extension Pack for Java*, as in Lab 03.

Switch off AI assistants (chat, agents, code completion that writes whole blocks) for this lab. The point is what **you** notice when the code has to grow, and an assistant would notice it for you. The same files as in Lab 03 help with that: `.vscode/settings.json`, `.noai` and `AGENTS.md`.

## A month later at the inn

Leeroy's code is clean now: names that say what they mean, constants, small methods, and Conjured items working. Allison is happy, and that is exactly why she wants more. Two requests arrived this week.

**Fresh Fish.** A fishmonger from the harbour supplies the inn:

- **"Fresh Fish"** loses `3` quality points a day
- Once its sell-by date has passed, nobody buys it: its `quality` drops to `0`
- Like every item, its `quality` is never negative

**Shelf alerts.** Allison is tired of finding worthless items on the shelves:

- When an item's `quality` drops to `0` during the night, the system emails Allison (`allison@gildedrose.inn`) with the name of the item, so she takes it off the shelf
- Only the night it drops to `0`, not every night after
- Allison's nephew already wrote the class that sends emails: `EmailSender`. Use it, and do not change it

The goblin is still in the corner: do not alter the `Item` class or the `items` field.

## What is in the repository

| File | What it is |
|---|---|
| `src/main/java/com/gildedrose/GildedRose.java` | The clean version of Leeroy's code, with Conjured items. This is what you change |
| `src/main/java/com/gildedrose/Item.java` | The goblin's class. Do not touch it |
| `src/main/java/com/gildedrose/EmailSender.java` | The nephew's class. It only works on the inn's computer: on yours, every call throws an exception. Do not change it |
| `src/main/java/com/gildedrose/InnNight.java` | What the inn's computer runs every night after closing time |
| `src/test/java/com/gildedrose/GildedRoseTest.java` | The 31 tests from Lab 03 |
| `src/test/java/com/gildedrose/ConjuredItemTest.java` | The 5 Conjured tests, switched on |
| `src/test/java/com/gildedrose/FreshFishTest.java` | 4 tests for Fresh Fish, switched off with `@Disabled` |

There are no tests for the shelf alerts. Writing them is part of the lab.

## How the session runs

| Phase | Time | You start from | What you do |
|---|---|---|---|
| 0. The inn grows | 10 min | | Setup and the two requests, together |
| 1. First try | 15 min | The clean code, on `master` | Fresh Fish, then the email. Save on the branch `first-try` |
| 2. One class per kind of item | 35 min | The clean code again, back on `master` | Restructure `GildedRose.java` without changing what it does. No fish, no email |
| 3. Second try | 20 min | Your code from phase 2, on `master` | Fresh Fish and the email again |
| 4. Debrief | 15 min | | Together, with the professor |

### Phase 1: first try

Delete the `@Disabled` line in `FreshFishTest.java` and add Fresh Fish to `GildedRose.java` until all 40 tests pass. Then add the shelf alert with `EmailSender`, and run the tests again. No hints.

When the time is up, save what you have on a branch, finished or not, green or red, and go back to the clean code:

```
git switch -c first-try
git add .
git commit -m "Try to add Fresh Fish and shelf alerts"
git switch master
```

### Phase 2: one class per kind of item

You are back on `master`: your first try is safe on `first-try`. Forget the fish and the email for now. Restructure the code so that **each kind of item has its own class** with its own rules, without changing what the code does. The professor shows the first step on screen. A safe order:

1. An abstract class `ShelfItem` that holds an `Item` and has `endOfDay()`: update the quality, then lower `sellIn`. Move `increaseQuality`, `decreaseQuality` and `hasPassedSellByDate` into it
2. `AgedBrie extends ShelfItem` with the brie rule. In `GildedRose`, the brie branch now creates an `AgedBrie` and calls it. Tests, commit
3. The same for backstage passes, Conjured items and normal items, one at a time. Tests and a commit after each one
4. Sulfuras: a `LegendaryItem` whose `endOfDay()` does nothing
5. Move the chain of `if`s that picks the class to one place, a method `ShelfItems.of(item)`. The loop in `GildedRose` becomes one line

Rules, the same as in Lab 03:

1. Run the tests after every change, however small
2. All green: commit, with a message that says what you did
3. Red, and you do not see why within a minute: `git restore .` and take a smaller step
4. Do not touch `Item.java`, `EmailSender.java` or the tests

You do not have to finish. Three classes extracted with green commits are worth more than five that never compile.

### Phase 3: second try

Stay on `master`, on top of your phase 2 commits.

1. Delete the `@Disabled` line again and add Fresh Fish to your new structure
2. Add the shelf alert again. This time all the tests stay green, and you write at least one test that proves Allison is warned. The professor shows the idea on screen. You may change **how** the tests create the `GildedRose`, never what they check
3. Compare both tries: `git show --stat first-try` and `git diff --stat` (or `git show --stat` after your commit). Which files did you have to open each time?

When you are done, commit and push both branches:

```
git push --all origin
```

## Deliverable

**By Wednesday 09/12 at 23:59**, each of you submits the URL of your pair's fork in the PDU. Both of you submit the same URL.

The lab is graded pass or fail. It passes when the fork has at least one commit on `master` that moves a kind of item to its own class, and `./mvnw test` is green there. The design is not graded: on Friday the theory session starts from what you did today.

## License

The kata (the class `Item` and the requirements text) is copyright (c) 2015 Emily Bache, released under the MIT License: see [`LICENSE`](LICENSE). The rest of the code, the tests and this statement are by the Software Engineering teaching team at Universidad San Jorge, released under the same license. The Maven Wrapper (`mvnw`, `mvnw.cmd`) is from the Apache Software Foundation, under the Apache License 2.0.
