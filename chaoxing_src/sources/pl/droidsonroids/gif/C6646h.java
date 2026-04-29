package pl.droidsonroids.gif;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.gif.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6646h {

    /* renamed from: a */
    public char f20058a;

    /* renamed from: b */
    public boolean f20059b;

    /* renamed from: a */
    public final void m21935a() {
        this.f20058a = (char) 1;
        this.f20059b = false;
    }

    /* renamed from: d */
    public void m21938d(@IntRange(from = 1, m34to = 65535) int i9) {
        if (i9 < 1 || i9 > 65535) {
            this.f20058a = (char) 1;
        } else {
            this.f20058a = (char) i9;
        }
    }

    /* renamed from: b */
    public void m21936b(@Nullable C6646h c6646h) {
        if (c6646h == null) {
            m21935a();
        } else {
            this.f20059b = c6646h.f20059b;
            this.f20058a = c6646h.f20058a;
        }
    }

    /* renamed from: c */
    public void m21937c(boolean z9) {
        this.f20059b = z9;
    }

    public C6646h() {
        m21935a();
    }
}
