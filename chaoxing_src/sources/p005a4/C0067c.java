package p005a4;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0067c implements InterfaceC0071g<Drawable> {

    /* renamed from: a */
    public final int f223a;

    /* renamed from: b */
    public final boolean f224b;

    /* renamed from: c */
    public C0068d f225c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.c$a */
    public static class a {

        /* renamed from: c */
        public static final int f226c = 300;

        /* renamed from: a */
        public final int f227a;

        /* renamed from: b */
        public boolean f228b;

        public a() {
            this(300);
        }

        public a(int i11) {
            this.f227a = i11;
        }

        /* renamed from: a */
        public C0067c m260a() {
            return new C0067c(this.f227a, this.f228b);
        }

        /* renamed from: b */
        public a m261b(boolean z11) {
            this.f228b = z11;
            return this;
        }
    }

    @Override // p005a4.InterfaceC0071g
    /* renamed from: a */
    public InterfaceC0070f<Drawable> mo255a(DataSource dataSource, boolean z11) {
        return dataSource == DataSource.MEMORY_CACHE ? C0069e.m263b() : m259b();
    }

    /* renamed from: b */
    public final InterfaceC0070f<Drawable> m259b() {
        if (this.f225c == null) {
            this.f225c = new C0068d(this.f223a, this.f224b);
        }
        return this.f225c;
    }

    public C0067c(int i11, boolean z11) {
        this.f223a = i11;
        this.f224b = z11;
    }
}
