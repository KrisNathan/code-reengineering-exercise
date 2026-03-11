# FinalDestination
FinalDestination is an admin menu for a PC build store management system. The administrator can create PC builds, add new components to the build, view the components inside a build, and calculate the total price and possible discounts.
Initially developed as a small internal tool, FinalDestination gradually grew as more features were added. However, these additions were implemented without proper design planning, causing responsibilities to mix, logic to be duplicated, and some classes to access data improperly.
As a result, the system now contains several code smells that reduce its maintainability and scalability. As a responsible programmer, you are tasked with refactoring the project to remove these code smells and improve the system’s overall design.

## Guidelines:

- The Java project is provided along with this document.
- You are free to modify any part of the application, such as adding new classes, removing existing classes, introducing inheritance, and other structural changes. However, you may NOT change the workflow (logic) of the application.
- You are expected to find at least 3 code smells (there might be more code smells).
- A list of possible answers is provided for each group.

## Possible Answers:

- Bloaters: Large Class, Primitive Obsession, Long Parameter List.
- Dispensables: Lazy Class, Dead Code, Duplicate Code.
- Couplers: Message Chains, Inappropriate Intimacy, Feature Envy.

