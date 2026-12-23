# Assignment-2 Playlist
## What the program does

This program is the sample of the simple music app, written in Java. There can be added musics with its Artist to the playlists. There is 5 classes Artist, Song, Playlist, Main, and Labtest. Artist has a name, a genre, and a debutyear that are permanent. Song has 1 Artist and can be added to playlist and count how many times it was played and liked. Playlist keeps up to 100 songs in a fixed order in a array. And can save copies of the songs in one playlist. Every class checks its own input and replaces invalid values with safe defaults, such as "Unknown artist" or "0" for an unknown year.

### Class diagram
<img width="1123" height="281" alt="classes" src="https://github.com/user-attachments/assets/b3a64c91-a87d-4ac6-ab70-cf4d59de83e6" />


## How to compile and run

You need a Java JDK. Open a terminal in the project folder (the one that contains `src`) and run:

javac -d out src/*.java
java -cp out Main
java -cp out LabTests

- `javac` compiles all `.java` files in `src` and puts the `.class` files in `out`.
- `java -cp out Main` runs the demo; `java -cp out LabTests` runs the tests.

In IntelliJ IDEA you can also open `Main.java` or `LabTests.java` and press the green Run button next to `main`.


### Main output
<img width="1600" height="842" alt="main 1" src="https://github.com/user-attachments/assets/c3a9128f-efb2-402d-8fef-b2e1e42cc7a8" />
<img width="1600" height="827" alt="main 2" src="https://github.com/user-attachments/assets/07b09486-01f9-4d3e-916d-cd6f3d9501cd" />

### Labtest result
<img width="1600" height="830" alt="playlisttest" src="https://github.com/user-attachments/assets/76b4c4fe-efd1-49f8-8545-6de80170cb05" />


## Questions
 
 #### Why may getArtist() return the object itself, while getSongs() must return a new array?

 An Artist can't change after it is created, because its fields are final and have no setters. In case of Song it can be overwritten and changeble cause it is array even if it is final. If it will output real array, another class could replace or delete songs. That is why getSongs() should output new array.

 #### Why is the link between Playlist and Song an aggregation?

Cause Song and Playlists are separate classes and Playlist has Song's objects but not own them. Even if the Playlist is deleted the Song's objects still exist and are not affected.

#### One bug you met and how you fixed it.

for(int i=0; i<count - 1; i++){  
remove() deleted song cause i was equal to 0. Changing 0 to index fixed that bug and make the removing song appropriate.


## AI USE

I used Claude to assist me. Claude explained terminology such as 'ggregation'. It aslo explained assignment rules and helped to fix my bugs. One of the is related with song remove() methode where i wrote 0 instead of index.
 


