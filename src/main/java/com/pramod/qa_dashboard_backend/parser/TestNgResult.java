package com.pramod.qa_dashboard_backend.parser;

public class TestNgResult {

    private int total;
    private int passed;
    private int failed;
    private int skipped;

    public TestNgResult(int total, int passed, int failed, int skipped) {
        this.total = total;
        this.passed = passed;
        this.failed = failed;
        this.skipped = skipped;
    }

    public int getTotal() {
        return total;
    }

    public int getPassed() {
        return passed;
    }

    public int getFailed() {
        return failed;
    }

    public int getSkipped() {
        return skipped;
    }
}
