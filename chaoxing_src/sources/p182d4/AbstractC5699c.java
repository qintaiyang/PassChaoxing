package p182d4;

import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC5699c {

    /* renamed from: a */
    public static final boolean f17726a = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.c$b */
    public static class b extends AbstractC5699c {

        /* renamed from: b */
        public volatile RuntimeException f17727b;

        public b() {
            super();
        }

        @Override // p182d4.AbstractC5699c
        /* renamed from: b */
        public void mo19203b(boolean z9) {
            if (z9) {
                this.f17727b = new RuntimeException("Released");
            } else {
                this.f17727b = null;
            }
        }

        @Override // p182d4.AbstractC5699c
        /* renamed from: c */
        public void mo19204c() {
            if (this.f17727b != null) {
                throw new IllegalStateException("Already released", this.f17727b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: d4.c$c */
    public static class c extends AbstractC5699c {

        /* renamed from: b */
        public volatile boolean f17728b;

        public c() {
            super();
        }

        @Override // p182d4.AbstractC5699c
        /* renamed from: b */
        public void mo19203b(boolean z9) {
            this.f17728b = z9;
        }

        @Override // p182d4.AbstractC5699c
        /* renamed from: c */
        public void mo19204c() {
            if (this.f17728b) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    /* renamed from: b */
    public abstract void mo19203b(boolean z9);

    /* renamed from: c */
    public abstract void mo19204c();

    public AbstractC5699c() {
    }

    @NonNull
    /* renamed from: a */
    public static AbstractC5699c m19202a() {
        return new c();
    }
}
