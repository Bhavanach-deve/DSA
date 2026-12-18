

package Graphs;

import java.util.*;

public class ShortestTransformationSequencesWordList {

    public static ArrayList<ArrayList<String>> findSequences(
            String[] words, String s, String e) {

        Set<String> set = new HashSet<>();

        for (int i = 0; i < words.length; i++) {
            set.add(words[i]);
        }

        ArrayList<ArrayList<String>> res = new ArrayList<>();

        // End word must exist in dictionary
        if (!set.contains(e)) {
            return res;
        }

        Queue<ArrayList<String>> queue = new LinkedList<>();

        ArrayList<String> ls = new ArrayList<>();
        ls.add(s);

        queue.add(ls);

        ArrayList<String> usedOnlevel = new ArrayList<>();
        usedOnlevel.add(s);

        int level = 0;

        while (!queue.isEmpty()) {

            ArrayList<String> temp = queue.poll();

            // Stop when paths become longer than shortest answer
            if (!res.isEmpty() &&
                    temp.size() > res.get(0).size()) {
                break;
            }

            // Level management
            if (temp.size() > level) {

                level++;

                for (String it : usedOnlevel) {
                    set.remove(it);
                }

                usedOnlevel.clear();
            }

            String word = temp.get(temp.size() - 1);

            // Destination reached
            if (word.equals(e)) {

                res.add(temp);

                continue;
            }

            for (int i = 0; i < word.length(); i++) {

                char replacedCharArr[] = word.toCharArray();

                char original = replacedCharArr[i];

                for (char c = 'a'; c <= 'z'; c++) {

                    if (c == original) {
                        continue;
                    }

                    replacedCharArr[i] = c;

                    String replacedWord =
                            new String(replacedCharArr);

                    if (set.contains(replacedWord)) {

                        temp.add(replacedWord);

                        ArrayList<String> t =
                                new ArrayList<>(temp);

                        queue.add(t);

                        usedOnlevel.add(replacedWord);

                        temp.remove(temp.size() - 1);
                    }
                }

                replacedCharArr[i] = original;
            }
        }

        return res;
    }

    public static void main(String[] args) {

        String[] words = {
                "des", "der", "dfr", "dgt", "dfs"
        };

        String start = "der";
        String end = "dfs";

        ArrayList<ArrayList<String>> ans =
                findSequences(words, start, end);

        for (ArrayList<String> path : ans) {
            System.out.println(path);
        }
    }
}
