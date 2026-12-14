class Solution {
    class Node{
        Node[] Children = new Node[26];
       int freq =0;
    }
    Node root = new Node();

    public void insert(String word){
        Node curr = root;
        for(int i=0; i<word.length();i++){
            int idx = word.charAt(i) -'a';

            if(curr.Children[idx] == null){
                curr.Children[idx] = new Node();
            }

            curr.Children[idx].freq++;
        }
       
    }

    public boolean search(String word){
        int temp[] =new int[26];

      for(int i=0; i<26; i++){
        if(root.Children[i] != null){
            temp[i] = root.Children[i].freq;
        }
      }

      for(int i=0; i< word.length() ;i++){
        int idx = word.charAt(i)-'a';

        if(temp[idx] == 0){
            return false;
        }
        temp[idx]--;
      }

      return true;
    
    }
    public int countCharacters(String[] words, String chars) {
        insert(chars);

        int ans=0;

        for(String word :words){
            if(search(word)){
                ans+= word.length();
            }
        }
        return ans;
    }
}