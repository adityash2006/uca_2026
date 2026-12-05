// package JAVA.Tries;`

import java.util.ArrayList;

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

 public ArrayList<String> collectAllKeys(String word){
        TrieNode node = searchNode(word);
        ArrayList<String> ans = new ArrayList<>();
        collectAllKeys(node,word,ans);

        return ans;
    }

    public void collectAllKeys(TrieNode node,String word,ArrayList<String> res){
        if(node == null) return ;
        if(node.value!=null){
            res.add(word);
        }

        for(int i=0;i<26;i++){
            if(node.children[i]!=null){
                char ch = (char)('a'+i);
                collectAllKeys(node.children[i],word+ch,res);
            }
        }
    }

    public ArrayList<String> collectKeysWithLength(String word,int length){
        TrieNode node = searchNode(word);
        ArrayList<String> ans = new ArrayList<>();
        collectKeysWithLength(node,word,ans,length);
        return ans;
    }
    public void collectKeysWithLength(TrieNode node,String word,ArrayList<String> res,int length){
         if(node == null) return ;
         
        if(node.value!=null && word.length()==length){
            res.add(word);
            return;
        }
        if(word.length()==length) return ;

        for(int i=0;i<26;i++){
            if(node.children[i]!=null){
                char ch = (char)('a'+i);
                collectKeysWithLength(node.children[i],word+ch,res,length);
            }
        }
    }

    public ArrayList<String> collectKeysWithLengthSuff(String word,int length){
        TrieNode node = root;
        ArrayList<String> ans = new ArrayList<>();
        collectKeysWithLengthSuff(node,"",ans,length,word);
        return ans;
    }

    public void collectKeysWithLengthSuff(TrieNode node,String word,ArrayList<String> res,int length,String suff){
        if(node == null) return ;
         
        if(word.length()==length-1 && node.children[suff.charAt(0)-'a']!=null && node.children[suff.charAt(0)-'a'].value!=null){
            res.add(word+suff);
            return;
        }
        if(word.length()==length-1) return ;

        for(int i=0;i<26;i++){
            if(node.children[i]!=null){
                char ch = (char)('a'+i);
                collectKeysWithLengthSuff(node.children[i],word+ch,res,length,suff);
            }
        }
    }
   
    public ArrayList<String> collectKeysWithWildCard(String word){
        TrieNode node = root;
        ArrayList<String> ans = new ArrayList<>();
        collectKeysWithWildCard(node,"",ans,0,word);
        return ans;
    }

    public void collectKeysWithWildCard(TrieNode node,String word,ArrayList<String> res,int position,String query){
        if(node==null) return ;

        if(query.length() == word.length() ){
            if(node.value!=null) res.add(word);
            return ;
        }

        if(query.charAt(position)=='*'){
            for(int i=0;i<26;i++){
            if(node.children[i]!=null){
                char ch = (char)('a'+i);
                collectKeysWithWildCard(node.children[i],word+ch,res,position+1,query);
            }
            }
        }else{

            char ch = query.charAt(position);
            if(node.children[ch-'a']!=null){
                collectKeysWithWildCard(node.children[ch-'a'],word+ch,res,position+1,query);
            }

        }
    }
}
