package studyguide.guide;

import java.util.concurrent.RecursiveTask;

/** RecursiveTask is used by ForkJoinPool for divide-and-conquer parallel work. */
class SumTask extends RecursiveTask<Integer> {
    private static final long serialVersionUID = 1L;

    private final int[] values;
    private final int start;
    private final int end;

    SumTask(int[] values, int start, int end) {
        this.values = values;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start <= 2) {
            int sum = 0;
            for (int i = start; i < end; i++) {
                sum += values[i];
            }
            return sum;
        }

        int middle = (start + end) / 2;
        SumTask left = new SumTask(values, start, middle);
        SumTask right = new SumTask(values, middle, end);
        left.fork();
        return right.compute() + left.join();
    }
}

