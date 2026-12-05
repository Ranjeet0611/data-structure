class Solution {
    public void addNextNodeToQueue(String word,Queue<String> queue,Map<String,Boolean> visited){
        for(int i=0;i<word.length();i++){
            char[] chars = word.toCharArray();
            for(char ch='a';ch<='z';ch++){
                chars[i] = ch;
                String newWord = new String(chars);
                if(visited.containsKey(newWord) && !visited.get(newWord)){
                    visited.put(newWord,true);
                    queue.add(newWord);
                }
            }
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Map<String,Boolean> visited = new HashMap<>();
        Queue<String> queue = new LinkedList<>();
        int length = 1;
        for(String words:wordList){
            visited.put(words,false);
        }
        queue.add(beginWord);
        visited.put(beginWord,true);
        while(!queue.isEmpty()){
            int size = queue.size();
            for(int i=0;i<size;i++){
                String word = queue.poll();
                if(word.equals(endWord)){
                    return length;
                }
                addNextNodeToQueue(word,queue,visited);
            }
            length++;
        }
        return 0;
    }
}