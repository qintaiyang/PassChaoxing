package p058c4;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3106d extends InputStream {

    /* renamed from: c */
    @GuardedBy("POOL")
    public static final Queue<C3106d> f3674c = C3116n.m5089f(0);

    /* renamed from: a */
    public InputStream f3675a;

    /* renamed from: b */
    public IOException f3676b;

    /* renamed from: j */
    public void m5054j() {
        this.f3676b = null;
        this.f3675a = null;
        Queue<C3106d> queue = f3674c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.f3675a.read();
        } catch (IOException e11) {
            this.f3676b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3675a.reset();
    }

    /* renamed from: g */
    public static void m5051g() {
        synchronized (f3674c) {
            while (true) {
                try {
                    Queue<C3106d> queue = f3674c;
                    if (!queue.isEmpty()) {
                        queue.remove();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @NonNull
    /* renamed from: i */
    public static C3106d m5052i(@NonNull InputStream inputStream) {
        C3106d c3106dPoll;
        Queue<C3106d> queue = f3674c;
        synchronized (queue) {
            c3106dPoll = queue.poll();
        }
        if (c3106dPoll == null) {
            c3106dPoll = new C3106d();
        }
        c3106dPoll.m5055p(inputStream);
        return c3106dPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3675a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3675a.close();
    }

    @Nullable
    /* renamed from: h */
    public IOException m5053h() {
        return this.f3676b;
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f3675a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3675a.markSupported();
    }

    /* renamed from: p */
    public void m5055p(@NonNull InputStream inputStream) {
        this.f3675a = inputStream;
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        try {
            return this.f3675a.skip(j11);
        } catch (IOException e11) {
            this.f3676b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.f3675a.read(bArr);
        } catch (IOException e11) {
            this.f3676b = e11;
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        try {
            return this.f3675a.read(bArr, i11, i12);
        } catch (IOException e11) {
            this.f3676b = e11;
            throw e11;
        }
    }
}
