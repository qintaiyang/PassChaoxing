package org.android.spdy;

import java.util.Random;
import java.util.TreeSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SpdyBytePool {
    private static volatile SpdyBytePool gInstance;
    private static Object lock = new Object();
    private static Random rand = new Random();
    private TreeSet<SpdyByteArray> pool;
    private SpdyByteArray std = new SpdyByteArray();
    private long reused = 0;

    public static SpdyBytePool getInstance() {
        if (gInstance == null) {
            synchronized (lock) {
                try {
                    if (gInstance == null) {
                        gInstance = new SpdyBytePool();
                    }
                } finally {
                }
            }
        }
        return gInstance;
    }

    public SpdyByteArray getSpdyByteArray(int i11) {
        SpdyByteArray spdyByteArrayCeiling;
        synchronized (lock) {
            try {
                SpdyByteArray spdyByteArray = this.std;
                spdyByteArray.length = i11;
                spdyByteArrayCeiling = this.pool.ceiling(spdyByteArray);
                if (spdyByteArrayCeiling == null) {
                    spdyByteArrayCeiling = new SpdyByteArray(i11);
                } else {
                    this.pool.remove(spdyByteArrayCeiling);
                    this.reused += i11;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        spduLog.Logi("libeasy", "getSpdyByteArray: " + spdyByteArrayCeiling);
        spduLog.Logi("libeasy", "reused: " + this.reused);
        return spdyByteArrayCeiling;
    }

    public void recycle(SpdyByteArray spdyByteArray) {
        synchronized (lock) {
            try {
                this.pool.add(spdyByteArray);
                while (this.pool.size() > 100) {
                    if (rand.nextBoolean()) {
                        this.pool.pollFirst();
                    } else {
                        this.pool.pollLast();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private SpdyBytePool() {
        this.pool = null;
        this.pool = new TreeSet<>();
    }
}
