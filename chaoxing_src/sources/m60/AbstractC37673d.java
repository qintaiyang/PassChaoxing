package m60;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m60.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC37673d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m60.d$a */
    public static final class a extends AbstractC37673d {

        /* renamed from: a */
        @NotNull
        public final String f138751a;

        /* renamed from: b */
        @NotNull
        public final String f138752b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C35645f0.m144267g(this.f138751a, aVar.f138751a) && C35645f0.m144267g(this.f138752b, aVar.f138752b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull String name, @NotNull String desc) {
            super(null);
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            this.f138751a = name;
            this.f138752b = desc;
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: a */
        public String mo154762a() {
            return mo154764c() + ':' + mo154763b();
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: b */
        public String mo154763b() {
            return this.f138752b;
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: c */
        public String mo154764c() {
            return this.f138751a;
        }

        @NotNull
        /* renamed from: d */
        public final String m154765d() {
            return this.f138751a;
        }

        @NotNull
        /* renamed from: e */
        public final String m154766e() {
            return this.f138752b;
        }

        public int hashCode() {
            return (this.f138751a.hashCode() * 31) + this.f138752b.hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m60.d$b */
    public static final class b extends AbstractC37673d {

        /* renamed from: a */
        @NotNull
        public final String f138753a;

        /* renamed from: b */
        @NotNull
        public final String f138754b;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C35645f0.m144267g(this.f138753a, bVar.f138753a) && C35645f0.m144267g(this.f138754b, bVar.f138754b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull String name, @NotNull String desc) {
            super(null);
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(desc, "desc");
            this.f138753a = name;
            this.f138754b = desc;
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: a */
        public String mo154762a() {
            return mo154764c() + mo154763b();
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: b */
        public String mo154763b() {
            return this.f138754b;
        }

        @Override // m60.AbstractC37673d
        @NotNull
        /* renamed from: c */
        public String mo154764c() {
            return this.f138753a;
        }

        public int hashCode() {
            return (this.f138753a.hashCode() * 31) + this.f138754b.hashCode();
        }
    }

    public /* synthetic */ AbstractC37673d(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* renamed from: a */
    public abstract String mo154762a();

    @NotNull
    /* renamed from: b */
    public abstract String mo154763b();

    @NotNull
    /* renamed from: c */
    public abstract String mo154764c();

    public AbstractC37673d() {
    }

    @NotNull
    public final String toString() {
        return mo154762a();
    }
}
