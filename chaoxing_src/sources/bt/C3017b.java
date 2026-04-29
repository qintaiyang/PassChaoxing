package bt;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3017b {

    /* renamed from: b */
    public static C3017b f3268b;

    /* renamed from: a */
    public InterfaceC3016a f3269a;

    /* renamed from: a */
    public static C3017b m4592a() {
        if (f3268b == null) {
            synchronized (C3017b.class) {
                try {
                    if (f3268b == null) {
                        f3268b = new C3017b();
                    }
                } finally {
                }
            }
        }
        return f3268b;
    }

    /* renamed from: b */
    public InterfaceC3016a m4593b() {
        return this.f3269a;
    }

    /* renamed from: c */
    public void m4594c(@NonNull InterfaceC3016a interfaceC3016a) {
        this.f3269a = interfaceC3016a;
    }
}
