package com.hkmx.test;

import java.util.ArrayList;
import java.util.List;

public class GcTest {
    private byte[] bytes;

    public GcTest(byte[] bytes) {
        this.bytes = bytes;
    }

    public static void main(String[] args) throws InterruptedException {
        List<GcTest> gcTests = new ArrayList<>();
        while (true) {
            gcTests.add(new GcTest(new byte[1 * 1000 * 1024]));
        }

    }
}
