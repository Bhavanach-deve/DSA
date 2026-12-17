//Given two distinct words s and e, and a list of unique words words[], where all words have the same length, find the length of the shortest transformation sequences from start to end.
//A valid transformation sequence must satisfy the following conditions:
//Only one character can be changed in each transformation.
//Every transformed word must exist in words[], including e.
//All words consist only of lowercase English letters.
//s may or may not be present in words[].
//Return the length of the shortest transformation sequence from s to e. If no such sequence exists, return 0.

package Graphs;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

class couple{
    String node;
    int weight;
    public couple(String node, int weight){
        this.node = node;
        this.weight = weight;
    }
}
public class ShortestTransformationLengthInWordList
{
    public static int wordLadder(String[] words, String s, String e)
    {
        Queue<couple> q = new LinkedList<couple>();
        q.add(new couple(s,1));
        Set<String> visited = new HashSet<String>();
        int len=words.length;
        for(int i=0;i<len;i++){
            visited.add(words[i]);
        }
        visited.remove(s);
        while(!q.isEmpty()){
            String word=q.peek().node;
            int steps=q.peek().weight;
            q.remove();

            if(word.equals(e)==true){
                return steps;
            }
            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char replacedCharArray[]=word.toCharArray();
                    replacedCharArray[i]=ch;
                    String replacedWord=new String(replacedCharArray);

                    if(visited.contains(replacedWord)==true){
                        visited.remove(replacedWord);
                        q.add(new couple(replacedWord,steps+1));
                    }
                }
            }
        }
        return 0;
    }

    public static void main(String[] args)
    {
        String words[]={"hot","dot","dog","lot","log","cog"};
        String s="hit";
        String e="cog";
        System.out.println(wordLadder(words,s,e));

    }
}
