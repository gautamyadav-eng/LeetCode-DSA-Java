class Solution {

    class Node{
        Node[] children = new Node[26];
        boolean eow =false;
    }
    Node root = new Node();

    public void insert(String word){
        Node curr = root;
    for(int i =0; i< word.length(); i++){
        int idx = word.charAt(i) - 'a';

        if(curr.children[idx] == null){
            curr.children[idx] = new Node();
        }
        curr =curr.children[idx];
    }
    curr.eow = true;
    }
    public String longestCommonPrefix(String[] strs) {
      if(strs.length == 0){
        return "";
      }  

      for(String word : strs){
        insert(word);
      }

      StringBuilder ans = new StringBuilder();
      Node curr = root;

      while(true){
        int count =0;
        int index = -1;

        for(int i=0; i<26; i++){
            if(curr.children[i] != null){
                count++;
                index = i;
            }
        }

        if(count != 1 || curr.eow){
            break;
        }

        ans.append((char)(index + 'a'));
        curr =curr.children[index];
      }

      return ans.toString();
    }
}