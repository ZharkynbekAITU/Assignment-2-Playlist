public class Main{
    public static void main(String[] args){
        Artist aru=new Artist ("Aru Nova", "pop", 2018);
        Artist macan = new Artist("Macan", "rap", 2018);
        Song s1 = new Song("Korabli", macan, 120);
        Song s2 = new Song("OKEOKEOKE", aru, 150);
        Song s3 = new Song("Zharkynnek", macan, 200);
        Song s4 = new Song("Monica", aru, 100);

        System.out.println("ARTISTS");
        System.out.println(aru);
        System.out.println(macan);

        System.out.println("SONGS");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        Artist art= new Artist(" ", null, -2000);
        Song s5= new Song(" ", null, -22);
        System.out.println("INVALID ARTIST");
        System.out.println(art);

        System.out.println("INVALID SONG");
        System.out.println(s5);

        Playlist p1 = new Playlist("p1", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        Playlist p2 = new Playlist("p2", 4);
        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s2.like();
        s4.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Korabli was played in " + p1.get(0).getPlays());
        System.out.println("Korabli was played in " + p2.get(0).getPlays());
        System.out.println("Same object: " + (p1.get(0) == p2.get(0)));

        System.out.println("Move Up by 2: " + p1.moveUp(2));
        System.out.println("Remove Song: " + p1.remove(1));
        System.out.println("Most played song: " + p1.mostPlayed());
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("Copy length: " + copy.length + ", p1 count: " + p1.getCount());
        System.out.println("p1 first song after changing: " + p1.get(0));
    }
}