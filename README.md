# Stack'd Sliders

An application that allows the user to order custom burgers, drinks, and sides.

## Description of the Project

<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->
The project allows the user to customize items and add them to an order. Then, when they're finished, they're able to checkout and receive an itemized receipt for everything they ordered. Throughout the process, they're able to order custom burgers, or signature burgers. These signature burgers can also be customized. The user is also able to add drinks and sides, and they're able to add or remove items, or cancel the order entirely, at any time throughout the process.

## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->

![Class Diagram](images/class-diagram.png)

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- Custom Burgers with...
- Proteins
- Cheeses
- Toppings
- Sauces
- Signature Burgers
- Drinks
- Sides
- Remove item functionality
- Checkout Functionality
- Receipt creation

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a user, I want to be able to start a new order in order to add all of the items I want
- As a user, I want to be shown an order screen that allows me to add a drink, a side, a burger, or to checkout in order to select the things I want and eventually buy them
- As a user, I want to be able to create my burger from scratch in order to get exactly what I want
- As a user, I want to be able to order a drink so that I have something to sip alongside my burger
- As a user, I want to be able to add a side so that I have something to munch on alongside my burger
- As a user, I want to be able to checkout and view my itemized receipt so that I can confirm everything is correct and I'm being charged the right amount

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/Main.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'Main.main()'.



## Technologies Used

- Java 17
- JavaFX
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/menu.png)

![One feature in action](images/feature.png)

## A piece of code I am proud of


```java
if (!(newBurger instanceof SignatureBurger)) {

            next.disableProperty().bind(
                    beef.selectedProperty()
                            .or(turkey.selectedProperty())
                            .or(chicken.selectedProperty())
                            .or(impossible.selectedProperty())
                            .or(veggie.selectedProperty())
                            .not()
            );
        }
```

## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- I'd probably just continue to test/debug things, and also continue to improve upon the GUI using JavaFX. I had a lot of fun using it for this project.

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- https://openjfx.io/javadoc/17/index.html
- https://openjfx.io/javadoc/17/javafx.graphics/javafx/scene/doc-files/cssref.html?utm_source=chatgpt.com
- https://www.youtube.com/playlist?list=PLX5hCViO2ncTCdMt5ozw3UjjfxPqIxdOq
- https://www.tutorialspoint.com/javafx/index.htm

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Brendan West**
