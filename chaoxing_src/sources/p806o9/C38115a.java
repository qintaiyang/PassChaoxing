package p806o9;

import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38115a {

    /* renamed from: a */
    public final int f140708a;

    /* renamed from: b */
    public final int f140709b;

    /* renamed from: c */
    public final boolean f140710c;

    /* renamed from: d */
    public final boolean f140711d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o9.a$b */
    public static class b {

        /* renamed from: a */
        public int f140712a;

        /* renamed from: b */
        public int f140713b;

        /* renamed from: c */
        public boolean f140714c;

        /* renamed from: d */
        public boolean f140715d;

        public b() {
        }

        /* renamed from: e */
        public C38115a m156874e() {
            return new C38115a(this);
        }

        /* renamed from: f */
        public b m156875f(boolean lightNavigationBar) {
            this.f140715d = lightNavigationBar;
            return this;
        }

        /* renamed from: g */
        public b m156876g(boolean lightStatusBar) {
            this.f140714c = lightStatusBar;
            return this;
        }

        /* renamed from: h */
        public b m156877h(int navigationBarColor) {
            this.f140713b = navigationBarColor;
            return this;
        }

        /* renamed from: i */
        public b m156878i(int statusBarColor) {
            this.f140712a = statusBarColor;
            return this;
        }

        public b(C38115a appearance) {
            this.f140712a = appearance.f140708a;
            this.f140713b = appearance.f140709b;
            this.f140714c = appearance.f140710c;
            this.f140715d = appearance.f140711d;
        }
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof C38115a)) {
            return false;
        }
        C38115a c38115a = (C38115a) o11;
        return this.f140708a == c38115a.f140708a && this.f140709b == c38115a.f140709b && this.f140710c == c38115a.f140710c && this.f140711d == c38115a.f140711d;
    }

    public C38115a(b builder) {
        this.f140708a = builder.f140712a;
        this.f140709b = builder.f140713b;
        this.f140710c = builder.f140714c;
        this.f140711d = builder.f140715d;
    }

    /* renamed from: a */
    public b m156869a() {
        return new b();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f140708a), Integer.valueOf(this.f140709b), Boolean.valueOf(this.f140710c), Boolean.valueOf(this.f140711d));
    }
}
