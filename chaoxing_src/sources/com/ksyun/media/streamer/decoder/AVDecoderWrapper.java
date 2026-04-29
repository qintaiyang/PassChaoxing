package com.ksyun.media.streamer.decoder;

import android.util.Log;
import com.ksyun.media.streamer.util.LibraryLoader;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AVDecoderWrapper {

    /* renamed from: a */
    private static final String f107111a = "AVDecoderWrapper";

    /* renamed from: b */
    private static final int f107112b = 0;

    /* renamed from: c */
    private static final int f107113c = 1;

    /* renamed from: g */
    private static boolean f107114g;

    /* renamed from: d */
    private long f107115d = _init();

    /* renamed from: e */
    private int f107116e;

    /* renamed from: f */
    private InterfaceC28338a f107117f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.decoder.AVDecoderWrapper$a */
    public interface InterfaceC28338a {
        void onDecoded(ByteBuffer byteBuffer, long j11, long j12, int i11);
    }

    private native void _close(long j11);

    private native int _decode(long j11, int i11, ByteBuffer byteBuffer, int i12, long j12, int i13, long j13);

    private native long _init();

    private native int _open_audio(long j11, long j12);

    private native int _open_video(long j11, long j12);

    private native void _release(long j11);

    /* renamed from: a */
    public void m113976a(InterfaceC28338a interfaceC28338a) {
        this.f107117f = interfaceC28338a;
    }

    /* renamed from: b */
    public int m113977b(long j11) {
        this.f107116e = 0;
        return _open_video(this.f107115d, j11);
    }

    private void onDecoded(ByteBuffer byteBuffer, long j11, long j12, int i11) {
        if (f107114g) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onDecoded: ");
            sb2.append(byteBuffer != null ? Integer.valueOf(byteBuffer.limit()) : "0");
            sb2.append(" pts=");
            sb2.append(j12);
            sb2.append(" dts=");
            sb2.append(j11);
            sb2.append(" ");
            sb2.append(i11);
            sb2.append("  type = ");
            sb2.append(this.f107116e);
            Log.d(f107111a, sb2.toString());
        }
        InterfaceC28338a interfaceC28338a = this.f107117f;
        if (interfaceC28338a != null) {
            interfaceC28338a.onDecoded(byteBuffer, j11, j12, i11);
        }
    }

    /* renamed from: a */
    public int m113973a(long j11) {
        this.f107116e = 1;
        return _open_audio(this.f107115d, j11);
    }

    static {
        LibraryLoader.load();
    }

    /* renamed from: b */
    public void m113978b() {
        _release(this.f107115d);
    }

    /* renamed from: a */
    public int m113974a(ByteBuffer byteBuffer, long j11, int i11, long j12) {
        if (byteBuffer != null) {
            return _decode(this.f107115d, this.f107116e, byteBuffer, byteBuffer.limit(), j11, i11, j12);
        }
        return _decode(this.f107115d, this.f107116e, null, 0, j11, i11, j12);
    }

    /* renamed from: a */
    public void m113975a() {
        _close(this.f107115d);
    }
}
