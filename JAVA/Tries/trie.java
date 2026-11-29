package JAVA.Tries;

class TrieNode{
    Integer value;
    TrieNode[] children ;

    TrieNode(){
        children = new TrieNode[26]; 
        value = null;
    }
}

public class trie {

    TrieNode root;
    trie(){
        root = new TrieNode();
    }

    void insert(String st,int val){
        TrieNode tri = root;
        for(char ch:st.toCharArray()){
            int index = ch-'a';
            if(tri.children[index]==null) tri.children[index]=new TrieNode();
            tri = tri.children[index];
        }
        tri.value = val;
    }

    TrieNode searchNode(String word){
        TrieNode tri = root;
        for(char ch:word.toCharArray()){
            int index = ch-'a';
            if(tri.children[index]==null) return null;
            tri = tri.children[index];
        }
        return tri;
    }

    // for exact words or search we need to check the exact value

    public int search(String word){
        TrieNode t = searchNode(word);
        if(t == null) return -1;
        return t.value == null ? -1 : t.value;
    }

    // but for starts with we just need to check if there are slots made 

    public boolean startsWith(String w) {
        TrieNode t = searchNode(w);
        return t != null;
    }

    public  boolean hasChild(TrieNode n) {
        for (TrieNode t : n.children) {
            if (t != null) return true;
        }
        return false;
    } 


    public void del (String word){
        del(root,word,0);
    }

    private boolean del(TrieNode node, String s, int depth) {
    if (node == null) return false;

    // Reached the end of the word
    if (depth == s.length()) {
        if (node.value == null) return false;   // word not present
        node.value = null;                      // unmark the word
        return !hasChild(node);                 // prune if no children
    }

    int index = s.charAt(depth);                // or s.charAt(depth) - 'a' for size 26
    if (del(node.children[index], s, depth + 1)) {
        node.children[index] = null;
        // prune this node too if it's not a word end and has no other children
        return node.value == null && !hasChild(node);
    }
    return false;
}


public static void main(String[] args) {
    System.out.println("ss");
}
   
}
