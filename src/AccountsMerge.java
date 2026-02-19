import java.util.*;

public class AccountsMerge {

    // DSU Class
    static class DSU {
        private Map<String, String> parent = new HashMap<>();
        private Map<String, Integer> rank = new HashMap<>();

        // Initialize email in DSU
        public void add(String email) {
            parent.putIfAbsent(email, email);
            rank.putIfAbsent(email, 0);
        }

        // Find with Path Compression
        public String find(String email) {
            if (!parent.get(email).equals(email)) {
                parent.put(email, find(parent.get(email)));
            }
            return parent.get(email);
        }

        // Union by Rank
        public void union(String email1, String email2) {
            String root1 = find(email1);
            String root2 = find(email2);

            if (root1.equals(root2)) return;

            int rank1 = rank.get(root1);
            int rank2 = rank.get(root2);

            if (rank1 > rank2) {
                parent.put(root2, root1);
            } else if (rank1 < rank2) {
                parent.put(root1, root2);
            } else {
                parent.put(root2, root1);
                rank.put(root1, rank1 + 1);
            }
        }
    }

    public static List<List<String>> mergeAccounts(List<List<String>> accounts) {

        DSU dsu = new DSU();
        Map<String, String> emailToName = new HashMap<>();

        // Step 1: Initialize DSU and union emails within same account
        for (List<String> account : accounts) {
            String name = account.get(0);

            for (int i = 1; i < account.size(); i++) {
                String email = account.get(i);

                dsu.add(email);
                emailToName.put(email, name);

                if (i > 1) {
                    dsu.union(account.get(1), email);
                }
            }
        }

        // Step 2: Group emails by root parent
        Map<String, List<String>> grouped = new HashMap<>();

        for (String email : emailToName.keySet()) {
            String root = dsu.find(email);
            grouped.computeIfAbsent(root, k -> new ArrayList<>()).add(email);
        }

        // Step 3: Build result
        List<List<String>> result = new ArrayList<>();

        for (Map.Entry<String, List<String>> entry : grouped.entrySet()) {
            List<String> emails = entry.getValue();
            Collections.sort(emails);

            List<String> merged = new ArrayList<>();
            merged.add(emailToName.get(entry.getKey())); // add name
            merged.addAll(emails);

            result.add(merged);
        }

        return result;
    }

    // Main Method with Example Input
    public static void main(String[] args) {

        List<List<String>> accounts = new ArrayList<>();

        accounts.add(Arrays.asList("John", "john@gmail.com", "john@yahoo.com"));
        accounts.add(Arrays.asList("John", "john@yahoo.com", "john123@gmail.com"));
        accounts.add(Arrays.asList("Mary", "mary@gmail.com"));

        List<List<String>> merged = mergeAccounts(accounts);

        for (List<String> account : merged) {
            System.out.println(account);
        }
    }
}

