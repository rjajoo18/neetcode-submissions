class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord) || beginWord.equals(endWord)) return 0;
        Map<String, List<String>> wordToPattern = new HashMap<>();
        Map<String, List<String>> patternToWord = new HashMap<>();
        for (String word : wordList) {
           addToGraph(word, wordToPattern, patternToWord); 
        }
        addToGraph(beginWord, wordToPattern, patternToWord);
        Set<String> visitedWords = new HashSet<>();
        Set<String> visitedPatterns = new HashSet<>();
        Queue<String> q = new ArrayDeque<>();
        int dist = 1;
        q.offer(beginWord);
        visitedWords.add(beginWord);
        while (!q.isEmpty()) {
            int size = q.size();
            dist++;
            for (int i = 0; i < size; i++) {
                String curr = q.poll();
                for (String p : wordToPattern.get(curr)) {
                    if (visitedPatterns.contains(p)) continue;
                    visitedPatterns.add(p);
                    for (String word : patternToWord.get(p)) {
                        if (word.equals(endWord)) {
                            return dist;
                        }
                        if (!visitedWords.contains(word)) {
                            visitedWords.add(word);
                            q.offer(word);
                        }
                    }
                }
            }
        }
        return 0;
    }

    private void addToGraph(String word, Map<String, List<String>> wordToPattern, Map<String, List<String>> patternToWord) {
        for (int i = 0; i < word.length(); i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < i; j++) {
                sb.append(word.charAt(j));
            }
            sb.append("*");
            for (int j = i + 1; j < word.length(); j++) {
                sb.append(word.charAt(j));
            }
            String wildCard = sb.toString();
            wordToPattern.putIfAbsent(word, new ArrayList<>());
            wordToPattern.get(word).add(wildCard);
            patternToWord.putIfAbsent(wildCard, new ArrayList<>());
            patternToWord.get(wildCard).add(word);
        }
    }
}
