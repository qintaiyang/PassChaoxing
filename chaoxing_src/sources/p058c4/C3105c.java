package p058c4;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: c4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3105c extends InputStream {

    /* renamed from: c */
    public static final Queue<C3105c> f3671c = C3116n.m5089f(0);

    /* renamed from: a */
    public InputStream f3672a;

    /* renamed from: b */
    public IOException f3673b;

    /* renamed from: j */
    public void m5049j() {
        this.f3673b = null;
        this.f3672a = null;
        Queue<C3105c> queue = f3671c;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        try {
            return this.f3672a.read(bArr);
        } catch (IOException e11) {
            this.f3673b = e11;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f3672a.reset();
    }

    /* renamed from: g */
    public static void m5046g() {
        while (true) {
            Queue<C3105c> queue = f3671c;
            if (queue.isEmpty()) {
                return;
            } else {
                queue.remove();
            }
        }
    }

    @NonNull
    /* renamed from: i */
    public static C3105c m5047i(@NonNull InputStream inputStream) {
        C3105c c3105cPoll;
        Queue<C3105c> queue = f3671c;
        synchronized (queue) {
            c3105cPoll = queue.poll();
        }
        if (c3105cPoll == null) {
            c3105cPoll = new C3105c();
        }
        c3105cPoll.m5050p(inputStream);
        return c3105cPoll;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.f3672a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3672a.close();
    }

    @Nullable
    /* renamed from: h */
    public IOException m5048h() {
        return this.f3673b;
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        this.f3672a.mark(i11);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f3672a.markSupported();
    }

    /* renamed from: p */
    public void m5050p(@NonNull InputStream inputStream) {
        this.f3672a = inputStream;
    }

    @Override // java.io.InputStream
    public long skip(long j11) {
        try {
            return this.f3672a.skip(j11);
        } catch (IOException e11) {
            this.f3673b = e11;
            return 0L;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) {
        try {
            return this.f3672a.read(bArr, i11, i12);
        } catch (IOException e11) {
            this.f3673b = e11;
            return -1;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            return this.f3672a.read();
        } catch (IOException e11) {
            this.f3673b = e11;
            return -1;
        }
    }
}
