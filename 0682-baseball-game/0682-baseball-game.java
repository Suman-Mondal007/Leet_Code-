class Solution {
    public int calPoints(String[] operations) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals("C")) {

                list.remove(list.size() - 1);

            }
            else if (operations[i].equals("D")) {

                int last = list.get(list.size() - 1);

                list.add(last * 2);

            }
            else if (operations[i].equals("+")) {

                int n = list.size();

                int last = list.get(n - 1);
                int secondLast = list.get(n - 2);

                list.add(last + secondLast);

            }
            else {

                list.add(Integer.parseInt(operations[i]));

            }
        }

        int sum = 0;

        for (int score : list) {
            sum += score;
        }

        return sum;
    }
}