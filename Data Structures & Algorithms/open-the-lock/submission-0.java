class Solution {
    public int openLock(String[] deadends, String target) {
        HashSet<String> dead = new HashSet<>();
        for (String s : deadends) {
            dead.add(s);
        }

        if (dead.contains("0000")) return -1;
        if (target.equals("0000")) return 0;

        Queue<String> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        q.offer("0000");
        visited.add("0000");

        int steps = 0;

        while (!q.isEmpty()) {
            int size = q.size();

            while (size-- > 0) {
                String curr = q.poll();

                if (curr.equals(target)) {
                    return steps;
                }

                char[] arr = curr.toCharArray();

                for (int i = 0; i < 4; i++) {
                    char original = arr[i];

                    // Rotate forward
                    arr[i] = (original == '9') ? '0' : (char) (original + 1);
                    String next = new String(arr);
                    if (!dead.contains(next) && !visited.contains(next)) {
                        visited.add(next);
                        q.offer(next);
                    }

                    // Rotate backward
                    arr[i] = (original == '0') ? '9' : (char) (original - 1);
                    next = new String(arr);
                    if (!dead.contains(next) && !visited.contains(next)) {
                        visited.add(next);
                        q.offer(next);
                    }

                    // Restore original digit
                    arr[i] = original;
                }
            }

            steps++;
        }

        return -1;
    }
}