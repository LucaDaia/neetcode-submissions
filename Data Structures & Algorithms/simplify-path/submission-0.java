
class Solution {
    public String simplifyPath(String path) {
        Stack<String> stk = new Stack<>();
        StringBuilder curr = new StringBuilder("");

        String tempPath = path + "/"; // Process the last directory too

        for (int i = 0; i < tempPath.length(); i++) {
            if (tempPath.charAt(i) == '/') {
                String dir = curr.toString();

                if (dir.equals("..")) {
                    if (!stk.isEmpty()) stk.pop();
                } else if (dir.equals(".") || dir.equals("")) {
                    // Ignore current directory and empty components
                } else {
                    stk.push(dir);
                }

                curr.delete(0, curr.length());
            } else {
                curr.append(tempPath.charAt(i));
            }
        }

        List<String> stackRes = new ArrayList<>();

        while (!stk.isEmpty()) {
            stackRes.add(stk.pop());
        }

        Collections.reverse(stackRes);

        StringBuilder res = new StringBuilder("/");

        for (int i = 0; i < stackRes.size(); i++) {
            res.append(stackRes.get(i));

            if (i < stackRes.size() - 1) {
                res.append("/");
            }
        }

        return res.toString();
    }
}
