package com.ksyun.media.streamer.publisher;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PublisherWrapper {

    /* renamed from: A */
    public static final int f107987A = -3118;

    /* renamed from: B */
    public static final int f107988B = 100;

    /* renamed from: C */
    public static final int f107989C = 101;

    /* renamed from: D */
    public static final int f107990D = 102;

    /* renamed from: E */
    public static final int f107991E = 103;

    /* renamed from: F */
    public static final int f107992F = 1;

    /* renamed from: G */
    public static final int f107993G = 2;

    /* renamed from: H */
    public static final int f107994H = 3;

    /* renamed from: I */
    public static final int f107995I = 4;

    /* renamed from: J */
    public static final int f107996J = 5;

    /* renamed from: K */
    public static final int f107997K = 6;

    /* renamed from: L */
    public static final int f107998L = 7;

    /* renamed from: M */
    public static final int f107999M = 8;

    /* renamed from: N */
    public static final int f108000N = 9;

    /* renamed from: O */
    public static final int f108001O = 10;

    /* renamed from: P */
    private static final String f108002P = "PublisherWrapper";

    /* renamed from: a */
    public static final int f108003a = 1;

    /* renamed from: b */
    public static final int f108004b = 2;

    /* renamed from: c */
    public static final int f108005c = 0;

    /* renamed from: d */
    public static final int f108006d = 1;

    /* renamed from: e */
    public static final int f108007e = -3000;

    /* renamed from: f */
    public static final int f108008f = -3010;

    /* renamed from: g */
    public static final int f108009g = -3011;

    /* renamed from: h */
    public static final int f108010h = -3012;

    /* renamed from: i */
    public static final int f108011i = -3020;

    /* renamed from: j */
    public static final int f108012j = -3101;

    /* renamed from: k */
    public static final int f108013k = -3102;

    /* renamed from: l */
    public static final int f108014l = -3103;

    /* renamed from: m */
    public static final int f108015m = -3104;

    /* renamed from: n */
    public static final int f108016n = -3105;

    /* renamed from: o */
    public static final int f108017o = -3106;

    /* renamed from: p */
    public static final int f108018p = -3107;

    /* renamed from: q */
    public static final int f108019q = -3108;

    /* renamed from: r */
    public static final int f108020r = -3109;

    /* renamed from: s */
    public static final int f108021s = -3110;

    /* renamed from: t */
    public static final int f108022t = -3111;

    /* renamed from: u */
    public static final int f108023u = -3112;

    /* renamed from: v */
    public static final int f108024v = -3113;

    /* renamed from: w */
    public static final int f108025w = -3114;

    /* renamed from: x */
    public static final int f108026x = -3115;

    /* renamed from: y */
    public static final int f108027y = -3116;

    /* renamed from: z */
    public static final int f108028z = -3117;

    /* renamed from: Q */
    private long f108029Q;

    /* renamed from: R */
    private InterfaceC28415a f108030R;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.publisher.PublisherWrapper$a */
    public interface InterfaceC28415a {
        /* renamed from: a */
        void mo114477a(int i11, long j11);
    }

    private native void _abort(long j11);

    private native int _add_audio_track(long j11, int i11, int i12, int i13, int i14, int i15, ByteBuffer byteBuffer, int i16, long j12);

    private native void _add_meta_option(long j11, String str, String str2);

    private native int _add_video_track(long j11, int i11, int i12, int i13, float f11, int i14, ByteBuffer byteBuffer, int i15, long j12);

    private native long _get_property_long(long j11, int i11);

    private native String _get_property_string(long j11, int i11);

    private native long _init();

    private native void _release(long j11);

    private native void _set_audio_only(long j11, boolean z11);

    private native void _set_bw_est_config(long j11, int i11, int i12, int i13, int i14, int i15);

    private native void _set_enable_mp4_fast_start(long j11, boolean z11);

    private native void _set_video_only(long j11, boolean z11);

    private native int _start(long j11, String str);

    private native int _stop(long j11);

    private native int _write_frame(long j11, int i11, long j12, ByteBuffer byteBuffer, int i12, long j13, long j14, int i13);

    /* renamed from: a */
    public void m114487a(InterfaceC28415a interfaceC28415a) {
        this.f108030R = interfaceC28415a;
    }

    /* renamed from: b */
    public void m114492b(boolean z11) {
        _set_video_only(this.f108029Q, z11);
    }

    /* renamed from: c */
    public void m114495c(boolean z11) {
        _set_enable_mp4_fast_start(this.f108029Q, z11);
    }

    private void onEvent(int i11, long j11) {
        InterfaceC28415a interfaceC28415a = this.f108030R;
        if (interfaceC28415a != null) {
            interfaceC28415a.mo114477a(i11, j11);
        }
    }

    /* renamed from: a */
    public void m114486a(int i11, int i12, int i13, int i14, int i15) {
        _set_bw_est_config(this.f108029Q, i11, i12, i13, i14, i15);
    }

    /* renamed from: b */
    public long m114490b(int i11) {
        return _get_property_long(this.f108029Q, i11);
    }

    /* renamed from: c */
    public String m114494c(int i11) {
        return _get_property_string(this.f108029Q, i11);
    }

    static {
        LibraryLoader.load();
    }

    public PublisherWrapper() {
        this.f108029Q = 0L;
        this.f108029Q = _init();
    }

    /* renamed from: a */
    public void m114489a(boolean z11) {
        _set_audio_only(this.f108029Q, z11);
    }

    /* renamed from: b */
    public synchronized void m114491b() {
        long j11 = this.f108029Q;
        if (j11 != 0) {
            _release(j11);
            this.f108029Q = 0L;
        }
    }

    /* renamed from: c */
    public int m114493c() {
        return _stop(this.f108029Q);
    }

    /* renamed from: a */
    public void m114488a(String str, String str2) {
        _add_meta_option(this.f108029Q, str, str2);
    }

    /* renamed from: a */
    public int m114481a(int i11, int i12, int i13, float f11, int i14, ByteBuffer byteBuffer, long j11) {
        int iLimit;
        int i15;
        int i16;
        int i17;
        float f12;
        int i18;
        ByteBuffer byteBuffer2;
        long j12;
        PublisherWrapper publisherWrapper;
        long j13 = this.f108029Q;
        if (byteBuffer == null) {
            iLimit = 0;
            publisherWrapper = this;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            f12 = f11;
            i18 = i14;
            byteBuffer2 = byteBuffer;
            j12 = j11;
        } else {
            iLimit = byteBuffer.limit();
            i15 = i11;
            i16 = i12;
            i17 = i13;
            f12 = f11;
            i18 = i14;
            byteBuffer2 = byteBuffer;
            j12 = j11;
            publisherWrapper = this;
        }
        return publisherWrapper._add_video_track(j13, i15, i16, i17, f12, i18, byteBuffer2, iLimit, j12);
    }

    /* renamed from: a */
    public int m114482a(int i11, int i12, int i13, int i14, int i15, ByteBuffer byteBuffer, long j11) {
        int iLimit;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21;
        ByteBuffer byteBuffer2;
        long j12;
        PublisherWrapper publisherWrapper;
        long j13 = this.f108029Q;
        if (byteBuffer == null) {
            iLimit = 0;
            publisherWrapper = this;
            i16 = i11;
            i17 = i12;
            i18 = i13;
            i19 = i14;
            i21 = i15;
            byteBuffer2 = byteBuffer;
            j12 = j11;
        } else {
            iLimit = byteBuffer.limit();
            i16 = i11;
            i17 = i12;
            i18 = i13;
            i19 = i14;
            i21 = i15;
            byteBuffer2 = byteBuffer;
            j12 = j11;
            publisherWrapper = this;
        }
        return publisherWrapper._add_audio_track(j13, i16, i17, i18, i19, i21, byteBuffer2, iLimit, j12);
    }

    /* renamed from: a */
    public int m114480a(int i11) {
        return (int) _get_property_long(this.f108029Q, i11);
    }

    /* renamed from: a */
    public void m114485a() {
        _abort(this.f108029Q);
    }

    /* renamed from: a */
    public int m114484a(String str) {
        return _start(this.f108029Q, str);
    }

    /* renamed from: a */
    public int m114483a(int i11, long j11, ByteBuffer byteBuffer, long j12, long j13, int i12) {
        return _write_frame(this.f108029Q, i11, j11, byteBuffer, byteBuffer.limit(), j12, j13, i12);
    }
}
