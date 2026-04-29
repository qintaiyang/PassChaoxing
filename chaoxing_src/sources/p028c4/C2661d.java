package p028c4;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2661d extends InputStream {

    /* renamed from: c */
    @GuardedBy("POOL")
    public static final Queue<C2661d> f2183c = C2671n.m2158f(0);

    /* renamed from: a */
    public InputStream f2184a;

    /* renamed from: b */
    public IOException f2185b;

    /* renamed from: j */
    public void m2123j() {
        this.f2185b = null;
        this.f2184a = null;
        Queue<C2661d> queue = f2183c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f2184a.read();
        } catch (IOException e10) {
            this.f2185b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f2184a.reset();
    }

    /* renamed from: g */
    public static void m2120g() {
        synchronized (f2183c) {
            while (true) {
                try {
                    Queue<C2661d> queue = f2183c;
                    if (!queue.isEmpty()) {
                        queue.remove();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @NonNull
    /* renamed from: i */
    public static C2661d m2121i(@NonNull InputStream inputStream) {
        C2661d c2661dPoll;
        Queue<C2661d> queue = f2183c;
        synchronized (queue) {
            c2661dPoll = queue.poll();
        }
        if (c2661dPoll == null) {
            c2661dPoll = new C2661d();
        }
        c2661dPoll.m2124p(inputStream);
        return c2661dPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f2184a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2184a.close();
    }

    @Nullable
    /* renamed from: h */
    public IOException m2122h() {
        return this.f2185b;
    }

    @Override // java.io.InputStream
    public void mark(int i9) {
        this.f2184a.mark(i9);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f2184a.markSupported();
    }

    /* renamed from: p */
    public void m2124p(@NonNull InputStream inputStream) {
        this.f2184a = inputStream;
    }

    @Override // java.io.InputStream
    public long skip(long j9) throws IOException {
        try {
            return this.f2184a.skip(j9);
        } catch (IOException e10) {
            this.f2185b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f2184a.read(bArr);
        } catch (IOException e10) {
            this.f2185b = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) throws IOException {
        try {
            return this.f2184a.read(bArr, i9, i10);
        } catch (IOException e10) {
            this.f2185b = e10;
            throw e10;
        }
    }
}
