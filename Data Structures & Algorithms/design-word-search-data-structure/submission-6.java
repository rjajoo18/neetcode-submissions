class WordDictionary {

    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfWord = false;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.endOfWord = true;
    }

    public boolean search(String word) {
        return searchH(word.toCharArray(), root, 0);
    }

    public boolean searchH(char[] word, TrieNode node, int idx) {
        TrieNode curr = node;
        if (curr == null) return false;
        if (idx == word.length) return curr.endOfWord;
        char c = word[idx];
        if (c == '.') {
            for (TrieNode t : curr.children) {
                if (t != null && searchH(word, t, idx + 1)) return true;
            }
            return false;
        } else {
            int cIdx = c - 'a';
            if (curr.children[cIdx] == null) return false;
            return searchH(word, curr.children[cIdx], idx + 1);
        }
    }
}
