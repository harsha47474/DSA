// Last updated: 12/18/2026, 3:47:30 PM
class IdleTask {
    Task task;
    int cd;

    public IdleTask(Task task, int cd) {
        this.task = task;
        this.cd = cd;
    }
}

class Task {
    char task;
    int freq;

    public Task(char task, int freq) {
        this.task = task;
        this.freq = freq;
    }
}

class Solution {
    public int leastInterval(char[] tasks, int n) {
        // hash map that stores the frequency of each tasks
        HashMap<Character, Integer> map = new HashMap<>();

        // now insert each tasks from char array of tasks
        for (char task : tasks) {
            map.put(task, map.getOrDefault(task, 0) + 1);
        }

        // now create a priority queue (max heap) based on the frequency of each characters in map
        PriorityQueue<Task> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.freq, a.freq)
        );

        for (char task : map.keySet()) {
            pq.offer(new Task(task, map.get(task)));
        }

        Queue<IdleTask> cdq = new ArrayDeque<>();

        int time = 0;
        while (!pq.isEmpty() || !cdq.isEmpty()) {

            while (!cdq.isEmpty() && cdq.peek().cd <= time) {
                IdleTask idT = cdq.poll();
                pq.offer(idT.task);
            }

            if (!pq.isEmpty()) {
                Task task = pq.poll();

                task.freq--;

                if(task.freq > 0){
                    cdq.offer(new IdleTask(task, time + n + 1));
                }
            }

            time++;
        }

        return time;
    }
}