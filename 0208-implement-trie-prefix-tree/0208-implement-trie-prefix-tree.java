// Recursive Trie Implementation
// Time Complexity:
// insert: O(n)
// search: O(n)
// startsWith: O(n)
// Space Complexity:
// insert: O(n)
// search: O(n)
// startsWith: O(n)

class Trie {

    class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;

        TrieNode() {
            this.children = new HashMap<>();
            this.isEndOfWord = false;
        }
    }

    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }
    
    public void insert(String word) {
        insertHelper(root, word, 0);
    }

    private void insertHelper(TrieNode current, String word, int index) {
        if (index == word.length()) {
            current.isEndOfWord = true;
            return;
        }

        char c = word.charAt(index);
        TrieNode node = current.children.get(c);

        if (node == null) {
            node = new TrieNode();
            current.children.put(c, node);
        }

        insertHelper(node, word, index + 1);
    }
    
    public boolean search(String word) {
        return searchHelper(root, word, 0);
    }

    private boolean searchHelper(TrieNode current, String word, int index) {
        if (index == word.length()) {
            return current.isEndOfWord;
        }

        char c = word.charAt(index);
        TrieNode node = current.children.get(c);

        if (node == null) {
            return false;
        } 
        
        return searchHelper(node, word, index + 1);
    }
    
    public boolean startsWith(String prefix) {
        return startsWithHelper(root, prefix, 0);
    }

    private boolean startsWithHelper(TrieNode current, String prefix, int index) {
        if (index == prefix.length()) {
            return true;
        }

        char c = prefix.charAt(index);
        TrieNode node = current.children.get(c);

        if (node == null) {
            return false;
        }

        return startsWithHelper(node, prefix, index + 1);
    }
}

// Iterative Trie Implementation
// Time Complexity:
// insert: O(n)
// search: O(n)
// startsWith: O(n)
// Space Complexity:
// insert: O(n)
// search: O(1)
// startsWith: O(1)

// class Trie {

//     class TrieNode {
//         Map<Character, TrieNode> children;
//         boolean isEndOfWord;

//         TrieNode() {
//             this.children = new HashMap<>();
//             this.isEndOfWord = false;
//         }
//     }

//     private final TrieNode root;

//     public Trie() {
//         this.root = new TrieNode();
//     }
    
//     public void insert(String word) {
//         TrieNode current = this.root;
        
//         for (int i = 0; i < word.length(); i++) {
//             char c = word.charAt(i);
//             TrieNode node = current.children.get(c);
//             if (node == null) {
//                 node = new TrieNode();
//                 current.children.put(c, node);
//             }
//             current = node;
//         }
//         current.isEndOfWord = true;
//     }
    
//     public boolean search(String word) {
//         TrieNode current = this.root;

//         for (int i = 0; i < word.length(); i++) {
//             char c = word.charAt(i);
//             TrieNode node = current.children.get(c);
//             if (node == null) {
//                 return false;
//             }
//             current = node;
//         }

//         return current.isEndOfWord;
//     }
    
//     public boolean startsWith(String prefix) {
//         TrieNode current = this.root;

//         for (int i = 0; i < prefix.length(); i++) {
//             char c = prefix.charAt(i);
//             TrieNode node = current.children.get(c);
//             if (node == null) {
//                 return false;
//             }
//             current = node;
//         }

//         return true;
//     }
// }

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */