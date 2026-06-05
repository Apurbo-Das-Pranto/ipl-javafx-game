IPL Java project

Runtime data

- The application reads/writes runtime files from the `data/` folder at the project root:
  - `data/players.txt` (player list)
  - `data/PlayerMarket.txt` (market list)
  - `data/PASSWORD.txt` (club passwords)

Why data/?

- Keeping writable files outside `src/` prevents accidental commits and makes development safer.

How to build and run

- Build (from project root):
  - `./mvnw -DskipTests package`
- Run the server (from your IDE or `java`): run `Server.main` with working directory set to the project root so `data/` is found.

Resetting data

- To reset runtime data, edit or replace files in `data/`.

If you want, I can:

- Add a small script to reset data from a backup file.
- Move data files elsewhere and make the paths configurable.
