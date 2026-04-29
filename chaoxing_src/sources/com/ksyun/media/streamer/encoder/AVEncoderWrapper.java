package com.ksyun.media.streamer.encoder;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVEncoderWrapper {

    /* renamed from: a */
    public static final int f107314a = 0;

    /* renamed from: b */
    public static final int f107315b = 1;

    /* renamed from: c */
    public static final int f107316c = 2;

    /* renamed from: d */
    public static final int f107317d = 0;

    /* renamed from: e */
    public static final int f107318e = 1;

    /* renamed from: f */
    public static final int f107319f = 2;

    /* renamed from: g */
    public static final int f107320g = 3;

    /* renamed from: h */
    public static final int f107321h = 4;

    /* renamed from: i */
    private static final String f107322i = "AVEncoderWrapper";

    /* renamed from: j */
    private long f107323j = _init();

    /* renamed from: k */
    private int f107324k;

    /* renamed from: l */
    private InterfaceC28350a f107325l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.encoder.AVEncoderWrapper$a */
    public interface InterfaceC28350a {
        void onEncoded(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11);
    }

    private native int _adjust_bitrate(long j11, int i11);

    private native int _close(long j11);

    private native int _encode(long j11, int i11, ByteBuffer byteBuffer, int i12, long j12, int i13);

    private native long _get_avcodec_par(long j11);

    private native long _init();

    private native int _open_audio(long j11, int i11, int i12, int i13, int i14, int i15, int i16);

    private native int _open_video(long j11, int i11, int i12, int i13, int i14, int i15, float f11, float f12, int i16, int i17, int i18, boolean z11, int i19);

    private native void _release(long j11);

    /* renamed from: a */
    public void m114087a(InterfaceC28350a interfaceC28350a) {
        this.f107325l = interfaceC28350a;
    }

    private void onEncoded(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11) {
        InterfaceC28350a interfaceC28350a = this.f107325l;
        if (interfaceC28350a != null) {
            interfaceC28350a.onEncoded(j11, byteBuffer, j12, j13, i11);
        }
    }

    /* renamed from: a */
    public int m114085a(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f107324k = 1;
        return _open_audio(this.f107323j, i11, i12, i13, i14, i15, i16);
    }

    /* renamed from: b */
    public void m114088b() {
        _release(this.f107323j);
    }

    /* renamed from: c */
    public long m114089c() {
        return _get_avcodec_par(this.f107323j);
    }

    static {
        LibraryLoader.load();
    }

    /* renamed from: a */
    public int m114084a(int i11, int i12, int i13, int i14, int i15, float f11, float f12, int i16, int i17, int i18, boolean z11, int i19) {
        this.f107324k = 2;
        return _open_video(this.f107323j, i11, i12, i13, i14, i15, f11, f12, i16, i17, i18, z11, i19);
    }

    /* renamed from: a */
    public int m114083a(int i11) {
        return _adjust_bitrate(this.f107323j, i11);
    }

    /* renamed from: a */
    public int m114086a(ByteBuffer byteBuffer, long j11, int i11) {
        if (byteBuffer != null) {
            return _encode(this.f107323j, this.f107324k, byteBuffer, byteBuffer.limit(), j11, i11);
        }
        return _encode(this.f107323j, this.f107324k, null, 0, j11, i11);
    }

    /* renamed from: a */
    public int m114082a() {
        return _close(this.f107323j);
    }
}
