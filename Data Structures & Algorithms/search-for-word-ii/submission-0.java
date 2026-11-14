class TrieNode{
    Map<Character, TrieNode> children = new HashMap<>();
    boolean isWord = false;
}

class Solution {

    public List<String> findWords(char[][] board, String[] words) {
          TrieNode root = new TrieNode();

        //  insert all the words in to the trie
        for(String word: words){
            TrieNode cur = root;

            for(int i = 0; i < word.length(); i++){
                char c = word.charAt(i);
                cur.children.putIfAbsent(c, new TrieNode());

                cur = cur.children.get(c);
                
            }
            cur.isWord = true;
        }

        Set<String> found = new HashSet<>();

        // loop the board for each cell and check if the word exist in the trienode

        for(int r = 0; r < board.length; r++){
            for(int c = 0; c < board[0].length; c++){
                dfs(board, r, c, root, new StringBuilder(), found);
            }
        }

        return new ArrayList<>(found);
    }


    public void dfs(char[][] board, int r, int c, TrieNode node, StringBuilder path, Set<String> found){

        if(r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] == '#') return;

        char ch = board[r][c];
        TrieNode next = node.children.get(ch);

        if(next == null)  return;

        path.append(ch);
        if(next.isWord) found.add(path.toString());
        board[r][c] = '#';
        dfs(board, r + 1, c, next, path, found);
        dfs(board, r - 1, c, next, path, found);
        dfs(board, r, c + 1, next, path, found);
        dfs(board, r, c - 1, next, path, found);

        board[r][c] = ch;
        path.deleteCharAt(path.length() - 1);
    }
}
