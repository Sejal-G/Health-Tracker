# Health-Tracker

I am building this android java application for my loved ones.
I want this app to be very easy to navigate with just enough interaction.

ABout the application:
Flow:
Open the application -> landing page will show random dynamic quotes of love to cheer them up. (30 random ones.) -> reach to a page directly, which has a profile section on top, a side drawer with 2 things: daily tracker, weekly tracker, the view of the page will have what are you eating today box? (where a person can add a description so it gives AI context of what exactly the food is), and a small plus button in the bottom, where they have to click a pictue and upload it. another button at the bottom, saying get the logs, this will then get redirected to another page -> this page will have the exact fat, carbs, protein, fiber and a button at the bottom saying, add it for today.

What the interface will look like?
1. landing page
2. Main front page: 
    profile on top right, 
    on the left a hamburger icon drawer with 3 options: daily tracker, wee1kly tracker, monthly stats
    on the front view: a description textbox (hint: what are you eating today?), and a plus sign which reads: Add image.
    a button at the bottom saying show stats.->leads to another page
3. the redirected page displays the nutrition stats of the food. and a button at bottom saying: add it to my today tracker.

How will the users interact?
the user can use it in guest mode. Guest mode only displays the stats, to log your progress, login is needed.
User when logged in, will see profile. THe profile will have age, gender, BMI.
the daily tracker will show, nutrition intake logged for today: important nutrients
Specs | Intake | Expected
---------------------------
Fats | xx      | yy
Carbs ...
Protein ...
Expected will be based on the BMI. save it for each logged in user. 

Weekly tracker will show, nutrition intake logged for the week(starting from monday): important nutrients
Specs | Intake | Expected
---------------------------
Fats | xx      | yy
Carbs ...
Protein ...
Expected will be based on the BMI. save it for each logged in user. 

Renew daily based on the time. At 00:00 make it zero. add sunday night (00:00, monday 12:00 am)make weekly tracker as zero.


monthly stats is a graph of expected and intake over one day for one month. if data not available, mark it zero.

## Build Instructions

1. Ensure you have Android Studio installed.
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Build and run on an emulator or device.

Note: This is a basic implementation. For production, add proper authentication, real nutrition calculation API, and data persistence.