import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;

        while (i < words.length) {
            int j = i + 1;
            int lineChars = words[i].length();

            // 1. Greedily pack as many words as possible onto the current line
            while (j < words.length && lineChars + words[j].length() + (j - i) <= maxWidth) {
                lineChars += words[j].length();
                j++;
            }

            int numWords = j - i;
            int gaps = numWords - 1;
            StringBuilder line = new StringBuilder();

            // 2. Last line or single-word line -> left-justify
            if (j == words.length || numWords == 1) {
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        line.append(' ');
                    }
                }
                while (line.length() < maxWidth) {
                    line.append(' ');
                }
            } 
            // 3. Middle line with multiple words -> fully justify
            else {
                int totalSpaces = maxWidth - lineChars;
                int spaceBetween = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        int spacesToAdd = spaceBetween + (extraSpaces > 0 ? 1 : 0);
                        for (int s = 0; s < spacesToAdd; s++) {
                            line.append(' ');
                        }
                        if (extraSpaces > 0) {
                            extraSpaces--;
                        }
                    }
                }
            }

            result.add(line.toString());
            i = j;
        }

        return result;
    }
}