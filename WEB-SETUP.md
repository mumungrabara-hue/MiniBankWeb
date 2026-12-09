# MiniBank web foundation

This is a new scaffold, not a conversion of unseen source. The public repository listing showed only README.md. No ATM.java, Loans.java, Savings.java or Transfers.java has been created or edited. Do not delete the original console project.

## Run in Eclipse
1. Extract the ZIP. Install JDK 21 and select it under Window > Preferences > Java > Installed JREs.
2. File > Import > Maven > Existing Maven Projects. Select the folder containing pom.xml. Finish.
3. If dependencies are missing, right-click the project > Maven > Update Project. Internet access is needed for the initial download.
4. Open src/main/java/app/Main.java, right-click > Run As > Java Application.
5. Open http://localhost:8080/ in a browser. The four dashboard links should open the placeholder pages.

## Preserve existing work
- Make a new Git branch named web-foundation before merging anything. Back up or commit the current console source first.
- Copy the new files into the repository, but review any existing Main.java, pom.xml or .gitignore rather than blindly overwriting them. This scaffold uses Maven's src/main/java/app directory and package app.
- The new Main starts Spring Boot and defines Main.balance. Its starting balance is 0.0 because the original value is unknown. Set it to the value in your existing Main if different.
- Each teammate moves their own Java class to src/main/java/app when ready, retains their logic, and adds package app; if needed (or chooses a consistent package with appropriate imports). Do not keep duplicate copies in Maven's compiled source tree. No team Java classes are in this archive.
- Run app.Main, not the console main methods. Each teammate will later add their own HTTP endpoints and connect their HTML page to them. Until then, the pages are deliberately nonfunctional placeholders.
- Keep one member per Java file and corresponding HTML page. Commit the foundation once, then teammates pull/import the same Maven project; use a separate branch per member and merge reviewed changes.

## Learning boundaries
The shared CSS, navigation and application startup are ready. Each member writes their own banking code and page contents. Start by learning @RestController and @GetMapping; next learn form input and @PostMapping. Do not put banking logic in HTML.

## Local-only simulation
Main.balance is a single shared in-memory double, not a real account system. It resets on restart. Do not deploy publicly or use real money. Server binds to localhost on purpose. Later learning topics include synchronization, decimal money handling, sessions, validation and persistence.

## Verification
The ZIP, POM XML and HTML navigation were checked structurally. Maven is not installed in the generation environment and external downloads are unavailable there, so Java compilation and Spring Boot runtime were not verified. Test startup in Eclipse before merging.
