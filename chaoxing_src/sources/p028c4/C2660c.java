package p028c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: c4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2660c extends InputStream {

    /* renamed from: c */
    public static final Queue<C2660c> f2180c = C2671n.m2158f(0);

    /* renamed from: a */
    public InputStream f2181a;

    /* renamed from: b */
    public IOException f2182b;

    /* renamed from: j */
    public void m2118j() {
        this.f2182b = null;
        this.f2181a = null;
        Queue<C2660c> queue = f2180c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f2181a.read(bArr);
        } catch (IOException e10) {
            this.f2182b = e10;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f2181a.reset();
    }

    /* renamed from: g */
    public static void m2115g() {
        while (true) {
            Queue<C2660c> queue = f2180c;
            if (queue.isEmpty()) {
                return;
            } else {
                queue.remove();
            }
        }
    }

    @NonNull
    /* renamed from: i */
    public static C2660c m2116i(@NonNull InputStream inputStream) {
        C2660c c2660cPoll;
        Queue<C2660c> queue = f2180c;
        synchronized (queue) {
            c2660cPoll = queue.poll();
        }
        if (c2660cPoll == null) {
            c2660cPoll = new C2660c();
        }
        c2660cPoll.m2119p(inputStream);
        return c2660cPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f2181a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f2181a.close();
    }

    @Nullable
    /* renamed from: h */
    public IOException m2117h() {
        return this.f2182b;
    }

    @Override // java.io.InputStream
    public void mark(int i9) {
        this.f2181a.mark(i9);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f2181a.markSupported();
    }

    /* renamed from: p */
    public void m2119p(@NonNull InputStream inputStream) {
        this.f2181a = inputStream;
    }

    @Override // java.io.InputStream
    public long skip(long j9) {
        try {
            return this.f2181a.skip(j9);
        } catch (IOException e10) {
            this.f2182b = e10;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i9, int i10) {
        try {
            return this.f2181a.read(bArr, i9, i10);
        } catch (IOException e10) {
            this.f2182b = e10;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f2181a.read();
        } catch (IOException e10) {
            this.f2182b = e10;
            return -1;
        }
    }
}
