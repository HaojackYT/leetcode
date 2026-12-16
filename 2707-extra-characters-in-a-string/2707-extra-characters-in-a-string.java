class Solution {

    private class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;

        public TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false; 
        }
    }

    private TrieNode root;

    private void insert(String word) {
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

        current.isEndOfWord = true;
    }

    public int minExtraChar(String s, String[] dictionary) {
        this.root = new TrieNode();

        int n_dictionary = dictionary.length;
        for (int i = 0; i < n_dictionary; i++) {
            insert(dictionary[i]);
        }

        int n_s = s.length();
        int[] dp = new int[n_s + 1];
        Arrays.fill(dp, n_s + 1);
        dp[0] = 0;
        for (int i = 0; i < n_s; i++) {

            dp[i + 1] = Math.min(
                dp[i + 1],
                dp[i] + 1
            );

            TrieNode current = this.root;
            for (int j = i; j < n_s; j++) {
                char c = s.charAt(j);
                TrieNode node = current.children.get(c);

                if (node == null) {
                    break;
                }

                current = node;

                if (current.isEndOfWord) {
                    dp[j + 1] = Math.min(
                        dp[j + 1],
                        dp[i]
                    );
                }
            }
        }

        return dp[n_s];
    }
}