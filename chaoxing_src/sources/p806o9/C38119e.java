package p806o9;

import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o9.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C38119e {

    /* renamed from: a */
    public final boolean f140719a;

    /* renamed from: b */
    public final int f140720b;

    /* renamed from: c */
    public final int f140721c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o9.e$b */
    public static class b {

        /* renamed from: a */
        public boolean f140722a;

        /* renamed from: b */
        public int f140723b;

        /* renamed from: c */
        public int f140724c;

        public b() {
            this.f140722a = true;
        }

        /* renamed from: d */
        public C38119e m156899d() {
            return new C38119e(this);
        }

        /* renamed from: e */
        public b m156900e(boolean decorFitsSystemWindows) {
            this.f140722a = decorFitsSystemWindows;
            return this;
        }

        /* renamed from: f */
        public b m156901f(int navigationBarVisibility) {
            this.f140724c = navigationBarVisibility;
            return this;
        }

        /* renamed from: g */
        public b m156902g(int statusBarVisibility) {
            this.f140723b = statusBarVisibility;
            return this;
        }

        public b(C38119e params) {
            this.f140722a = true;
            this.f140722a = params.f140719a;
            this.f140723b = params.f140720b;
            this.f140724c = params.f140721c;
        }
    }

    public boolean equals(Object o11) {
        if (this == o11) {
            return true;
        }
        if (!(o11 instanceof C38119e)) {
            return false;
        }
        C38119e c38119e = (C38119e) o11;
        return this.f140719a == c38119e.f140719a && this.f140720b == c38119e.f140720b && this.f140721c == c38119e.f140721c;
    }

    public C38119e(b builder) {
        this.f140719a = builder.f140722a;
        this.f140720b = builder.f140723b;
        this.f140721c = builder.f140724c;
    }

    /* renamed from: a */
    public b m156895a() {
        return new b();
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f140719a), Integer.valueOf(this.f140720b), Integer.valueOf(this.f140721c));
    }
}
