Hey, thanks for checking out my project. It's a prototype for a marketplace app using some of the latest Android stuff. Here's a quick breakdown of how I put it together.
How it's structured
I went with a Clean Architecture approach but kept it simple enough for a prototype. I'm using MVVM for the UI logic.
•
data: This is where the heavy lifting happens. It's got the Retrofit API stuff (remote) and the Room database (local). I also put the repository implementation here.
•
domain: The "brains" of the app. It holds the Product model and the repository interface. This part doesn't know about Retrofit or Room, it just knows what the app should do.
•
presentation: All the UI stuff. I used Jetpack Compose for everything because it's way faster than XML.
•
worker: Just a small background task using WorkManager to "upload" analytics events.
Why Room for Caching?
I decided to use Room to store the product data locally so the app still works when you're offline.
My strategy was pretty simple:
1.
The app always shows what's in the local database first.
2.
It then triggers a network call in the background.
3.
Once the API returns the latest products, I update the database.
4.
Since I'm using Flow, the UI just automatically updates whenever the DB changes. It makes the app feel really snappy because the user doesn't have to wait for a loading spinner every time.
How to get it running
It should be pretty straightforward to build.
1.
Clone the project to your local machine.
2.
Open Android Studio (I'm using Hedgehog/Iguana version, so make sure yours is up to date).
3.
Let Gradle Sync finish. It might take a minute to download all the dependencies like Hilt and Compose.
4.
Pick an Emulator (Pixel 6 or 7 with API 36+ works best).
5.
Hit the big green Run button.
Note: If it fails to build, try doing a Clean Project and Rebuild. Sometimes Hilt gets a bit cranky with the code generation.
Hope this helps you get through the code! Let me know if anything looks weird.