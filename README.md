Smart Task Manager

Console app in Java (com.First) storing tasks in RAM with no database.

Actions

• Create Personal or Professional entries
• List one group or everything
• Edit text, remove, look up, or finish an item by number

Layout

• src/com/First/ — 5 Java files (entry, contract, service, item, group)
• src/module-info.java — Eclipse module file
• docs/ — Word write-up (download to read)

Build & Run

bash
javac -d bin src/module-info.java src/com/First/*.java
java -cp bin com.First.SmartExecution
Use code with caution.

Limits

• Closing clears all entries.
• Listing order is not fixed.
• Empty text is allowed.
