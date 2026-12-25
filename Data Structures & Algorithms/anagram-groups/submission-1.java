class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, List<String>> map = new HashMap<>();

        for (String word : strs) {

            // Convert string into character array
            char[] chars = word.toCharArray();

            // Sort the characters
            Arrays.sort(chars);

            // Convert sorted characters back to string
            String key = new String(chars);

            // Create a new list if key does not exist
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add the original word to its group
            map.get(key).add(word);
        }

        // Return all the groups
        return new ArrayList<>(map.values());
    }
}