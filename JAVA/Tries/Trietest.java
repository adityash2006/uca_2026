public class Trietest {
    public static void main(String[] args) {
        trie t1 = new trie();
        t1.insert("cats", 0);
        t1.insert("dat", 0);

        t1.insert("dogs", 0);
        t1.insert("buffalo", 0);
        t1.insert("tom", 0);
        t1.insert("to", 0);
        t1.insert("t", 0);


        t1.insert("tommy", 0);
        t1.insert("tomms", 0);
        t1.insert("tomas", 0);
        t1.insert("thmas", 0);
        // System.out.println(t1.startsWith("g"));
        // System.out.println(t1.collectAllKeys("to"));

        // System.out.println(t1.collectKeysWithLength("th",5)); // prefix
        // System.out.println(t1.collectKeysWithLengthSuff("s",4)); //suffix

         System.out.println(t1.collectKeysWithWildCard("****s")); // this is of fixed length only 

    }
}
