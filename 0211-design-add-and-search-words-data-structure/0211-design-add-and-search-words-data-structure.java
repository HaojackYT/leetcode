class WordDictionary {

    class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;

        public TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false;
        }
    }

    private final TrieNode root;

    public WordDictionary() {
        this.root = new TrieNode();
    }
    
    public void addWord(String word) {
        TrieNode current = this.root;

        int n_word = word.length();
        for (int i = 0; i < n_word; i++) {
            char c = word.charAt(i);
            TrieNode node = current.children.get(c);

            if (node == null) {
                node = new TrieNode();
                current.children.put(c, node);
            }

            current = node;
        }

        // Mark the end of the inserted word
        current.isEndOfWord = true;
    }
    
    public boolean search(String word) {
        return searchHelper(this.root, word, 0);
    }

    private boolean searchHelper(TrieNode current, String word, int index) {
        
        if (index == word.length()) {
            return current.isEndOfWord;
        }

        char c = word.charAt(index);

        // Case 1: Wildcard character
        if (c == '.') {

            // Every child node of the current node
            for (Map.Entry<Character, TrieNode> entry : current.children.entrySet()) {

                TrieNode node = entry.getValue();

                if (searchHelper(node, word, index + 1)) {
                    return true;
                }
            }
        }

        // Case 2: Normal character
        TrieNode node = current.children.get(c);

        if (node == null) {
            return false;
        }
        
        return searchHelper(node, word, index + 1);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */