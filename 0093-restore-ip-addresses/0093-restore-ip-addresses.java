import java.util.*;

class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        dfs(s, 0, new ArrayList<>(), result);
        return result;
    }

    private void dfs(String s, int start, List<String> parts,
                     List<String> result) {
        if (parts.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        for (int end = start; end < s.length() && end < start + 3; end++) {
            if (end > start && s.charAt(start) == '0') break;

            String part = s.substring(start, end + 1);
            if (Integer.parseInt(part) > 255) break;

            parts.add(part);
            dfs(s, end + 1, parts, result);
            parts.remove(parts.size() - 1);
        }
    }
}