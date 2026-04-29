package com.ksyun.media.streamer.filter.audio;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioReverbWrap {

    /* renamed from: a */
    private long f107561a = create();

    private native void attachTo(long j11, int i11, long j12, boolean z11);

    private native void config(long j11, int i11, int i12);

    private native long create();

    private native boolean delete(long j11);

    private native int process(long j11, ByteBuffer byteBuffer, int i11);

    private native int read(long j11, ByteBuffer byteBuffer, int i11);

    private native boolean setLevel(long j11, int i11);

    /* renamed from: a */
    public long m114205a() {
        return this.f107561a;
    }

    /* renamed from: a */
    public void m114207a(int i11, int i12) {
        config(this.f107561a, i11, i12);
    }

    /* renamed from: b */
    public void m114209b() {
        delete(this.f107561a);
    }

    static {
        LibraryLoader.load();
    }

    /* renamed from: a */
    public void m114208a(int i11, long j11, boolean z11) {
        attachTo(this.f107561a, i11, j11, z11);
    }

    /* renamed from: a */
    public void m114206a(int i11) {
        setLevel(this.f107561a, i11);
    }

    /* renamed from: a */
    public int m114204a(ByteBuffer byteBuffer, int i11) {
        return read(this.f107561a, byteBuffer, i11);
    }

    /* renamed from: a */
    public int m114203a(ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.limit() <= 0) {
            return 0;
        }
        return process(this.f107561a, byteBuffer, byteBuffer.limit());
    }
}
