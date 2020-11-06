public class Worker implements Runnable{
    private String input;
    private WorkerCallback callback;
    public Worker(String input, WorkerCallback callback) {
        this.input = input;
        this.callback = callback;
    }

    @Override
    public void run() {
        int len = input.length();
        int count = 0;
        for (int i = 0; i < len; i++) {
            if (input.charAt(i) == 'b') count++;
        }
        if (count % 2 == 0) {
            callback.onResult(false);
        } else {
            callback.onResult(true);
        }
    }
}
