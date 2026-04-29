package com.ksyun.media.streamer.util;

import android.util.Log;
import android.util.SparseIntArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FrameBufferCache {

    /* renamed from: a */
    private static final String f108059a = "FrameBufferCache";

    /* renamed from: b */
    private static final boolean f108060b = false;

    /* renamed from: c */
    private int f108061c;

    /* renamed from: d */
    private int f108062d;

    /* renamed from: e */
    private int f108063e = 0;

    /* renamed from: f */
    private BlockingQueue<ByteBuffer> f108064f;

    /* renamed from: g */
    private final SparseIntArray f108065g;

    public ByteBuffer poll(int i11) {
        return poll(i11, 0L);
    }

    public void add(ByteBuffer byteBuffer) {
        this.f108064f.add(byteBuffer);
        synchronized (this.f108065g) {
            this.f108065g.delete(m114502a(byteBuffer));
        }
    }

    public void clear() {
        this.f108064f.clear();
        synchronized (this.f108065g) {
            this.f108065g.clear();
        }
    }

    public boolean offer(ByteBuffer byteBuffer) {
        boolean zOffer = this.f108064f.offer(byteBuffer);
        synchronized (this.f108065g) {
            this.f108065g.delete(m114502a(byteBuffer));
        }
        if (!zOffer) {
            Log.e(f108059a, "offered extra invalid buffer!");
        }
        return zOffer;
    }

    public ByteBuffer poll(int i11, long j11) {
        ByteBuffer byteBufferTake;
        int i12;
        if (!this.f108064f.isEmpty() || ((i12 = this.f108061c) != 0 && this.f108063e >= i12)) {
            try {
                byteBufferTake = j11 == -1 ? this.f108064f.take() : this.f108064f.poll(j11, TimeUnit.MILLISECONDS);
            } catch (Exception unused) {
                Log.d(f108059a, "get cache buffer interrupted");
                byteBufferTake = null;
            }
        } else {
            int i13 = this.f108062d;
            if (i11 > i13) {
                do {
                    i13 *= 2;
                } while (i13 < i11);
            }
            byteBufferTake = ByteBuffer.allocateDirect(i13);
            byteBufferTake.order(ByteOrder.nativeOrder());
            this.f108063e++;
        }
        if (byteBufferTake != null) {
            if (i11 > byteBufferTake.capacity()) {
                int iCapacity = byteBufferTake.capacity();
                do {
                    iCapacity *= 2;
                } while (iCapacity < i11);
                Log.d(f108059a, "realloc buffer size from " + byteBufferTake.capacity() + " to " + iCapacity);
                byteBufferTake = ByteBuffer.allocateDirect(iCapacity);
                byteBufferTake.order(ByteOrder.nativeOrder());
            }
            byteBufferTake.clear();
        }
        synchronized (this.f108065g) {
            this.f108065g.put(m114502a(byteBufferTake), 1);
        }
        return byteBufferTake;
    }

    public boolean ref(ByteBuffer byteBuffer) {
        synchronized (this.f108065g) {
            try {
                int iM114502a = m114502a(byteBuffer);
                if (this.f108065g.get(iM114502a, -1) != -1) {
                    this.f108065g.put(iM114502a, this.f108065g.get(iM114502a) + 1);
                    return true;
                }
                Log.e(f108059a, "try to ref unknown ByteBuffer " + m114502a(byteBuffer));
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public ByteBuffer take(int i11) {
        return poll(i11, -1L);
    }

    public boolean unref(ByteBuffer byteBuffer) {
        synchronized (this.f108065g) {
            try {
                int iM114502a = m114502a(byteBuffer);
                if (this.f108065g.get(iM114502a, -1) == -1) {
                    Log.e(f108059a, "try to unref unknown ByteBuffer " + m114502a(byteBuffer));
                    return false;
                }
                int i11 = this.f108065g.get(iM114502a) - 1;
                if (i11 == 0) {
                    offer(byteBuffer);
                } else {
                    this.f108065g.put(iM114502a, i11);
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public FrameBufferCache(int i11, int i12) {
        this.f108061c = i11;
        this.f108062d = i12;
        if (i11 == 0) {
            this.f108064f = new LinkedBlockingQueue();
        } else {
            this.f108064f = new ArrayBlockingQueue(i11);
        }
        this.f108065g = new SparseIntArray();
    }

    /* renamed from: a */
    private int m114502a(ByteBuffer byteBuffer) {
        return System.identityHashCode(byteBuffer);
    }
}
