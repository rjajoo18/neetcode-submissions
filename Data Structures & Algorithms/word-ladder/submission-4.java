class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord.length() != endWord.length() || !wordList.contains(endWord)) return 0;
        if (beginWord.equals(endWord)) return 1;
        Map<String, List<String>> wordToPattern = new HashMap<>();
        Map<String, List<String>> patternToWord = new HashMap<>();
        populateMaps(wordToPattern, patternToWord, beginWord);
        for (String word : wordList) {
            populateMaps(wordToPattern, patternToWord, word);
        }
        int dist = 1;
        Set<String> vWord = new HashSet<>();
        Set<String> vPat = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        while (!q.isEmpty()) {
            dist++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String curr = q.poll();
                List<String> patterns = wordToPattern.get(curr);
                for (String p : patterns) {
                    if (vPat.contains(p)) continue;
                    List<String> nbrs = patternToWord.get(p);
                    for (String w : nbrs) {
                        if (vWord.contains(w)) continue;
                        if (endWord.equals(w)) return dist;
                        q.offer(w);
                        vWord.add(w);
                    }
                    vPat.add(p);
                }
            }
        }
        return 0;
    }

    private void populateMaps(Map<String, List<String>> wordToPattern, Map<String, List<String>> patternToWord, String word) {
        wordToPattern.put(word, new ArrayList<>());
        for (int i = 0; i < word.length(); i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < i; j++) {
                sb.append(word.charAt(j));
            }
            sb.append("*");
            for (int j = i + 1; j < word.length(); j++) {
                sb.append(word.charAt(j));
            }
            String pattern = sb.toString();
            patternToWord.putIfAbsent(pattern, new ArrayList<>());
            patternToWord.get(pattern).add(word);
            wordToPattern.get(word).add(pattern);
        }
    }
}
