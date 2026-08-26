class Solution {
    public String foreignDictionary(String[] words) {
        // create graph

        Map<Character, Set<Character>> graph = new HashMap<>();

        for (String word : words) {
            for (char c : word.toCharArray()) {
                graph.putIfAbsent(c, new HashSet<>());
            }
        }

        // build graph
        for (int i = 0; i < words.length - 1; i++) {
            String word1 = words[i];
            String word2 = words[i + 1];

            if (word1.length() > word2.length() && word1.startsWith(word2)) {
                return "";
            }

            int minLength = Math.min(word1.length(), word2.length());

            for (int j = 0; j < minLength; j++) {
                char c1 = word1.charAt(j);
                char c2 = word2.charAt(j);

                if (c1 != c2) {
                    graph.get(c1).add(c2);
                    break;
                }
            }
        }
        // calculate indegree
        Map<Character, Integer> indegree = new HashMap<>();

        for (char c : graph.keySet()) {
            indegree.put(c, 0);
        }

        for (char c : graph.keySet()) {
            for (char neighbor : graph.get(c)) {
                indegree.put(neighbor, indegree.get(neighbor) + 1);
            }
        }

        // Add all character with indegree zero
        Queue<Character> q = new LinkedList<>();
         
        for(char c : indegree.keySet()){
            if(indegree.get(c)==0){
                q.offer(c);
            }
        }

        // Topological Set
        StringBuilder res = new StringBuilder();

        while(!q.isEmpty()){
            char curr = q.poll();

            res.append(curr);

            for(char neighbor : graph.get(curr)){
                indegree.put(neighbor , indegree.get(neighbor) - 1);

                if(indegree.get(neighbor) == 0){
                    q.offer(neighbor);
                }
            }
        }

        //cycle exist
        if(res.length()!=graph.size()){
            return"";
        }
        return res.toString();
    }
}