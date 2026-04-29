package com.landicorp.robert.comm.link;

import java.util.LinkedList;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SyncQueue<T> {
    private final int MAX_SIZE;
    private int m_maxSize;
    private Queue<T> queue;

    public SyncQueue() {
        this.queue = new LinkedList();
        this.MAX_SIZE = Integer.MAX_VALUE;
        this.m_maxSize = Integer.MAX_VALUE;
    }

    public synchronized void clear() {
        this.queue.clear();
        notify();
    }

    public synchronized T decrease(long j11) {
        while (this.queue.size() <= 0) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                wait(j11);
                if (j11 != 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j11) {
                    return null;
                }
            } catch (InterruptedException unused) {
                if (this.queue.size() <= 0) {
                    return null;
                }
            }
        }
        T tPoll = this.queue.poll();
        notify();
        return tPoll;
    }

    public synchronized int getCurrentCount() {
        return this.queue.size();
    }

    public synchronized int getMaxCount() {
        return this.m_maxSize;
    }

    public synchronized boolean increase(T t11, long j11) {
        while (this.queue.size() >= this.m_maxSize) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                wait(j11);
                if (j11 != 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j11) {
                    return false;
                }
            } catch (InterruptedException unused) {
                if (this.queue.size() >= this.m_maxSize) {
                    return false;
                }
            }
        }
        if (!this.queue.offer(t11)) {
            return false;
        }
        notify();
        return true;
    }

    public SyncQueue(int i11) {
        this.queue = new LinkedList();
        this.MAX_SIZE = Integer.MAX_VALUE;
        this.m_maxSize = i11;
    }

    public T decrease() {
        return decrease(Long.MAX_VALUE);
    }

    public boolean increase(T t11) {
        return increase(t11, Long.MAX_VALUE);
    }
}
