package p1135yv;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41774a {

    /* renamed from: a */
    public final int f151532a;

    /* renamed from: b */
    public final int f151533b;

    /* renamed from: c */
    public final int f151534c;

    /* renamed from: d */
    public final Drawable f151535d;

    /* renamed from: e */
    public final Drawable f151536e;

    /* renamed from: f */
    public final Drawable f151537f;

    /* renamed from: g */
    public final int f151538g;

    /* renamed from: h */
    public final boolean f151539h;

    /* renamed from: i */
    public final boolean f151540i;

    /* renamed from: j */
    public final BitmapFactory.Options f151541j;

    /* renamed from: k */
    public final InterfaceC41776c f151542k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: yv.a$b */
    public static class b {

        /* renamed from: a */
        public int f151543a = 0;

        /* renamed from: b */
        public int f151544b = 0;

        /* renamed from: c */
        public int f151545c = 0;

        /* renamed from: d */
        public Drawable f151546d = null;

        /* renamed from: e */
        public Drawable f151547e = null;

        /* renamed from: f */
        public Drawable f151548f = null;

        /* renamed from: g */
        public boolean f151549g = false;

        /* renamed from: h */
        public boolean f151550h = false;

        /* renamed from: i */
        public BitmapFactory.Options f151551i = new BitmapFactory.Options();

        /* renamed from: j */
        public int f151552j = 0;

        /* renamed from: k */
        public InterfaceC41776c f151553k = null;

        /* renamed from: l */
        public C41774a m169017l() {
            return new C41774a(this);
        }

        /* renamed from: m */
        public b m169018m(boolean cacheInMemory) {
            this.f151549g = cacheInMemory;
            return this;
        }

        /* renamed from: n */
        public b m169019n(boolean cacheOnDisk) {
            this.f151550h = cacheOnDisk;
            return this;
        }

        /* renamed from: o */
        public b m169020o(BitmapFactory.Options decodingOptions) {
            if (decodingOptions == null) {
                throw new IllegalArgumentException("decodingOptions can't be null");
            }
            this.f151551i = decodingOptions;
            return this;
        }

        /* renamed from: p */
        public b m169021p(int delayInMillis) {
            this.f151552j = delayInMillis;
            return this;
        }

        /* renamed from: q */
        public b m169022q(InterfaceC41776c imageDisplayer) {
            this.f151553k = imageDisplayer;
            return this;
        }

        /* renamed from: r */
        public b m169023r(int imageRes) {
            this.f151544b = imageRes;
            return this;
        }

        /* renamed from: s */
        public b m169024s(Drawable drawable) {
            this.f151547e = drawable;
            return this;
        }

        /* renamed from: t */
        public b m169025t(int imageRes) {
            this.f151545c = imageRes;
            return this;
        }

        /* renamed from: u */
        public b m169026u(Drawable drawable) {
            this.f151548f = drawable;
            return this;
        }

        /* renamed from: v */
        public b m169027v(int imageRes) {
            this.f151543a = imageRes;
            return this;
        }

        /* renamed from: w */
        public b m169028w(Drawable drawable) {
            this.f151546d = drawable;
            return this;
        }
    }

    public C41774a(b builder) {
        this.f151532a = builder.f151543a;
        this.f151533b = builder.f151544b;
        this.f151534c = builder.f151545c;
        this.f151535d = builder.f151546d;
        this.f151536e = builder.f151547e;
        this.f151537f = builder.f151548f;
        this.f151539h = builder.f151549g;
        this.f151540i = builder.f151550h;
        this.f151541j = builder.f151551i;
        this.f151538g = builder.f151552j;
        this.f151542k = builder.f151553k;
    }

    /* renamed from: a */
    public static C41774a m168992a() {
        return new b().m169017l();
    }

    /* renamed from: k */
    public static C41774a m168993k() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return new b().m169020o(options).m169018m(false).m169019n(false).m169017l();
    }

    /* renamed from: l */
    public static C41774a m168994l(boolean cache) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return new b().m169020o(options).m169018m(cache).m169019n(false).m169017l();
    }

    /* renamed from: b */
    public BitmapFactory.Options m168995b() {
        return this.f151541j;
    }

    /* renamed from: c */
    public int m168996c() {
        return this.f151538g;
    }

    /* renamed from: d */
    public InterfaceC41776c m168997d() {
        return this.f151542k;
    }

    /* renamed from: e */
    public Drawable m168998e() {
        return this.f151536e;
    }

    /* renamed from: f */
    public Drawable m168999f() {
        return this.f151537f;
    }

    /* renamed from: g */
    public Drawable m169000g() {
        return this.f151535d;
    }

    /* renamed from: h */
    public int m169001h() {
        return this.f151533b;
    }

    /* renamed from: i */
    public int m169002i() {
        return this.f151534c;
    }

    /* renamed from: j */
    public int m169003j() {
        return this.f151532a;
    }

    /* renamed from: m */
    public boolean m169004m() {
        return this.f151539h;
    }

    /* renamed from: n */
    public boolean m169005n() {
        return this.f151540i;
    }
}
