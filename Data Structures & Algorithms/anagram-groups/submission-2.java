class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> result = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            int[] arr = new int[26];
            StringBuilder sb = new StringBuilder();
            String str = strs[i];
            for(int j=0;j<str.length();j++){
                arr[str.charAt(j) - 'a']++;
            }
            for(int j=0;j<26;j++){
                sb.append(arr[j]);
                sb.append("#");
            }
            String key = sb.toString();
            if(!result.containsKey(key)){
                result.put(key,new ArrayList<>());
            }
            result.get(key).add(strs[i]);
        }
        List<List<String>> list = new ArrayList<>(result.values());
        return list;
    }
}
