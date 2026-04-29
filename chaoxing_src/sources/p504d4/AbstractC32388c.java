package p504d4;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC32388c {

    /* renamed from: a */
    public static final boolean f125392a = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.c$b */
    public static class b extends AbstractC32388c {

        /* renamed from: b */
        public volatile RuntimeException f125393b;

        public b() {
            super();
        }

        @Override // p504d4.AbstractC32388c
        /* renamed from: b */
        public void mo131958b(boolean z11) {
            if (z11) {
                this.f125393b = new RuntimeException("Released");
            } else {
                this.f125393b = null;
            }
        }

        @Override // p504d4.AbstractC32388c
        /* renamed from: c */
        public void mo131959c() {
            if (this.f125393b != null) {
                throw new IllegalStateException("Already released", this.f125393b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.c$c */
    public static class c extends AbstractC32388c {

        /* renamed from: b */
        public volatile boolean f125394b;

        public c() {
            super();
        }

        @Override // p504d4.AbstractC32388c
        /* renamed from: b */
        public void mo131958b(boolean z11) {
            this.f125394b = z11;
        }

        @Override // p504d4.AbstractC32388c
        /* renamed from: c */
        public void mo131959c() {
            if (this.f125394b) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    /* renamed from: b */
    public abstract void mo131958b(boolean z11);

    /* renamed from: c */
    public abstract void mo131959c();

    public AbstractC32388c() {
    }

    @NonNull
    /* renamed from: a */
    public static AbstractC32388c m131957a() {
        return new c();
    }
}
