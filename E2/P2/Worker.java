public class Worker implements Runnable{
    private String input;
    private WorkerCallback callback;
    public Worker(String input, WorkerCallback callback) {
        this.input = input;
        this.callback = callback;
    }

    @Override
    public void run() {
        if (input.contains("aab")) {
            callback.onResult(true);
        } else {
            callback.onResult(false);
        }
    }
}
