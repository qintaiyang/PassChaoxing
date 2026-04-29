package pl.droidsonroids.gif;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import okhttp3.internal.p819ws.WebSocketProtocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39096h {

    /* renamed from: a */
    public char f142186a;

    /* renamed from: b */
    public boolean f142187b;

    /* renamed from: a */
    public final void m159199a() {
        this.f142186a = (char) 1;
        this.f142187b = false;
    }

    /* renamed from: d */
    public void m159202d(@IntRange(from = 1, m970to = WebSocketProtocol.PAYLOAD_SHORT_MAX) int i11) {
        if (i11 < 1 || i11 > 65535) {
            this.f142186a = (char) 1;
        } else {
            this.f142186a = (char) i11;
        }
    }

    /* renamed from: b */
    public void m159200b(@Nullable C39096h c39096h) {
        if (c39096h == null) {
            m159199a();
        } else {
            this.f142187b = c39096h.f142187b;
            this.f142186a = c39096h.f142186a;
        }
    }

    /* renamed from: c */
    public void m159201c(boolean z11) {
        this.f142187b = z11;
    }

    public C39096h() {
        m159199a();
    }
}
