public class LabTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }
    public static void main(String[] args) {
        Artist aru=new Artist ("Aru Nova", "pop", 1900);
        Artist macan = new Artist("Macan", "rap", 2018);
        Artist zhora= new Artist(" ", null, -100);
        Song a = new Song("Talk", aru, 100);
        Song b = new Song("Talk", aru, 3600);
        Song c = new Song(" ", null, -1);
        Playlist p1 = new Playlist("play",20 );
        Playlist p2 = new Playlist("play",100 );
        Playlist p3 = new Playlist(" ",-1 );

        check("normal: Macan artist had a debut in 2018", macan.getDebutYear()==2018);
        check("normal: Song talk lasts for 100 seconds", a.getSeconds()==100);
        check("normal: playlist p1 has capacity 20", p1.getCapacity()==20);


        check("boudary: Aru had a debut in 1900", aru.getDebutYear()==1900);
        check("boudary: Song b lasts for a 3600 seconds", b.getSeconds()==3600);
        check("boudary: Playlist p2 has capacity 100", p2.getCapacity()==100);

        check("Invalid: zhora had a debut in -100", zhora.getDebutYear()==0);
        check("Invalid: Song c lasts for -1 seconds", c.getSeconds()==0);
        check("Invalid: Playlist p3  has capacity -1", p3.getCapacity()==1);


        p1.add(a);
        p1.add(b);
        Song[] copy = p1.getSongs();
        copy[0] = null;
        check("copy: changing getSongs() does not change the Playlist", p1.get(0)== a);
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
