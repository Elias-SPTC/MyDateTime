# Implementation Plan - Retro Widget Polish & Icon

Increase the visibility of the clock characters and create a new retro-style launcher icon to match the widget's aesthetic.

## User Review Required

> [!NOTE]
> I will increase the font sizes for better readability. Specifically, the time will be increased to **42sp** and the date/weekday to **20sp**.
> I will also design a new vector icon that resembles a retro flip clock to replace the default Android icon.

## Proposed Changes

### Resources

#### [MODIFY] [retro_clock_layout.xml](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/res/layout/retro_clock_layout.xml)
- Increase Time `textSize` from `32sp` to `42sp`.
- Increase Date/Weekday `textSize` from `14sp` to `20sp`.

#### [MODIFY] [ic_launcher_background.xml](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/res/drawable/ic_launcher_background.xml)
- Update background to a dark grey solid color (`#1A1A1A`) to match the retro theme.

#### [MODIFY] [ic_launcher_foreground.xml](file:///home/elias/AndroidStudioProjects/MyDateTime/app/src/main/res/drawable/ic_launcher_foreground.xml)
- Create a new vector graphic representing a retro flip clock (two cards with a horizontal cut).

---

### Verification Plan

#### Manual Verification
- Deploy the app and check the new launcher icon.
- Add/Resize the widget to verify the larger fonts look good and fit the 4x1 area.
