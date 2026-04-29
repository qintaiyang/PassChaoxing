package com.ksyun.media.streamer.demuxer;

import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVDemuxerWrapper {

    /* renamed from: a */
    public static final int f107264a = 1;

    /* renamed from: b */
    public static final int f107265b = 2;

    /* renamed from: c */
    public static final int f107266c = 3;

    /* renamed from: d */
    public static final int f107267d = 4;

    /* renamed from: e */
    public static final int f107268e = 5;

    /* renamed from: f */
    public static final int f107269f = 6;

    /* renamed from: g */
    public static final int f107270g = 7;

    /* renamed from: h */
    public static final int f107271h = 8;

    /* renamed from: i */
    public static final int f107272i = 9;

    /* renamed from: j */
    public static final int f107273j = 10;

    /* renamed from: k */
    public static final int f107274k = 11;

    /* renamed from: l */
    public static final int f107275l = 12;

    /* renamed from: m */
    public static final int f107276m = 13;

    /* renamed from: n */
    public static final int f107277n = 14;

    /* renamed from: o */
    public static final int f107278o = 15;

    /* renamed from: p */
    public static final int f107279p = 16;

    /* renamed from: q */
    public static final int f107280q = 17;

    /* renamed from: r */
    private static final String f107281r = "AVDemuxerWrapper";

    /* renamed from: s */
    private static final boolean f107282s = false;

    /* renamed from: t */
    private long f107283t;

    /* renamed from: u */
    private InterfaceC28347a f107284u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.demuxer.AVDemuxerWrapper$a */
    public interface InterfaceC28347a {
        void onDemuxed(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11, int i12);

        void onPrepared();
    }

    private native int _abort(long j11);

    private native long _get_property_long(long j11, int i11);

    private native String _get_property_string(long j11, int i11);

    private native long _init();

    private native int _read(long j11);

    private native void _release(long j11);

    private native int _seek_to(long j11, long j12);

    private native int _set_data_source(long j11, String str);

    private native int _set_demux_ranges(long j11, long j12, long j13);

    private native int _start(long j11);

    private native int _stop(long j11);

    /* renamed from: a */
    public void m114048a(InterfaceC28347a interfaceC28347a) {
        this.f107284u = interfaceC28347a;
    }

    /* renamed from: b */
    public int m114049b() {
        return _read(this.f107283t);
    }

    /* renamed from: c */
    public int m114051c() {
        return _stop(this.f107283t);
    }

    private void onDemuxed(long j11, ByteBuffer byteBuffer, long j12, long j13, int i11, int i12) {
        InterfaceC28347a interfaceC28347a = this.f107284u;
        if (interfaceC28347a != null) {
            interfaceC28347a.onDemuxed(j11, byteBuffer, j12, j13, i11, i12);
        }
    }

    private void onPrepared() {
        InterfaceC28347a interfaceC28347a = this.f107284u;
        if (interfaceC28347a != null) {
            interfaceC28347a.onPrepared();
        }
    }

    /* renamed from: a */
    public int m114047a(String str) {
        return _set_data_source(this.f107283t, str);
    }

    /* renamed from: b */
    public long m114050b(int i11) {
        return _get_property_long(this.f107283t, i11);
    }

    /* renamed from: c */
    public String m114052c(int i11) {
        return _get_property_string(this.f107283t, i11);
    }

    /* renamed from: d */
    public int m114053d() {
        return _abort(this.f107283t);
    }

    /* renamed from: e */
    public void m114054e() {
        _release(this.f107283t);
    }

    static {
        LibraryLoader.load();
    }

    public AVDemuxerWrapper() {
        this.f107283t = 0L;
        this.f107283t = _init();
    }

    /* renamed from: a */
    public int m114043a() {
        return _start(this.f107283t);
    }

    /* renamed from: a */
    public int m114045a(long j11) {
        return _seek_to(this.f107283t, j11);
    }

    /* renamed from: a */
    public int m114044a(int i11) {
        return (int) _get_property_long(this.f107283t, i11);
    }

    /* renamed from: a */
    public int m114046a(long j11, long j12) {
        return _set_demux_ranges(this.f107283t, j11, j12);
    }
}
