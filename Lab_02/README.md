# Lab 02: Project Structure and Campus Event Card

An Android app (continuing `MyFirstApp` from Lab 01) that shows a reusable **Campus Event Card** built with Jetpack Compose, plus the report on inspecting the project structure and Gradle setup.

## What it shows

- `EventSummary`: title and venue in a `Column`; takes the data as parameters, with a default `Modifier`.
- `CampusEventCard`: rounded `Surface` containing a `Row` with a cropped, clipped square image and a details `Column` (title, date, venue). The details column uses `weight(1f)`, so long text wraps instead of running under the image.
- Styling comes from `MaterialTheme`, so the card follows light and dark theme.
- Previews at 360 dp, at 280 dp with long text, in dark theme, and a modifier-order comparison (`background` before or after `padding`).
- The app label is a string resource (`app_name` = "Campus Events").

## Structure

```
app/src/main/java/com/example/myfirstapp/
├── MainActivity.kt           # Hosts the card
├── CampusEventCard.kt        # Card + previews (normal, narrow, dark)
├── EventSummary.kt           # Title/venue composable + two previews
├── ModifierOrderPreview.kt   # background/padding order comparison
└── ui/theme/                 # Material 3 theme
app/src/main/res/
├── drawable/campus_event.xml # Placeholder image (see below)
└── values/strings.xml        # Event text and app name
```

## Run it

Open this folder in Android Studio, let Gradle sync, and run the `app` configuration (minSdk 24). The previews appear in the editor's Split/Design view of each `.kt` file.

## Using your own photo

`campus_event.xml` is a simple placeholder illustration. To use a real photo, add `campus_event.jpg` to `app/src/main/res/drawable/` and delete `campus_event.xml`. The code refers to `R.drawable.campus_event`, so nothing else changes.

## Report

[2023-SE-01_Lab_Task_02_Campus_Event_Card.docx](2023-SE-01_Lab_Task_02_Campus_Event_Card.docx)

> The source code in this folder was written to match the report and has not been run on a device by the author of this commit; open it in Android Studio and confirm that it builds before submitting.
