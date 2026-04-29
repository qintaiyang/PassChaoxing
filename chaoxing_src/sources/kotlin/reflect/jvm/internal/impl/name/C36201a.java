package kotlin.reflect.jvm.internal.impl.name;

import com.alibaba.android.arouter.utils.C3734b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.name.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36201a {

    /* renamed from: e */
    @NotNull
    public static final a f135280e = new a(null);

    /* renamed from: f */
    @NotNull
    public static final C36206f f135281f;

    /* renamed from: g */
    @NotNull
    public static final C36203c f135282g;

    /* renamed from: a */
    @NotNull
    public final C36203c f135283a;

    /* renamed from: b */
    @Nullable
    public final C36203c f135284b;

    /* renamed from: c */
    @NotNull
    public final C36206f f135285c;

    /* renamed from: d */
    @Nullable
    public final C36203c f135286d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.name.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C36201a(@NotNull C36203c packageName, @Nullable C36203c c36203c, @NotNull C36206f callableName, @Nullable C36203c c36203c2) {
        C35645f0.m144276p(packageName, "packageName");
        C35645f0.m144276p(callableName, "callableName");
        this.f135283a = packageName;
        this.f135284b = c36203c;
        this.f135285c = callableName;
        this.f135286d = c36203c2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C36201a)) {
            return false;
        }
        C36201a c36201a = (C36201a) obj;
        return C35645f0.m144267g(this.f135283a, c36201a.f135283a) && C35645f0.m144267g(this.f135284b, c36201a.f135284b) && C35645f0.m144267g(this.f135285c, c36201a.f135285c) && C35645f0.m144267g(this.f135286d, c36201a.f135286d);
    }

    static {
        C36206f c36206f = C36208h.f135318m;
        f135281f = c36206f;
        C36203c c36203cM147302k = C36203c.m147302k(c36206f);
        C35645f0.m144275o(c36203cM147302k, "topLevel(LOCAL_NAME)");
        f135282g = c36203cM147302k;
    }

    public int hashCode() {
        int iHashCode = this.f135283a.hashCode() * 31;
        C36203c c36203c = this.f135284b;
        int iHashCode2 = (((iHashCode + (c36203c == null ? 0 : c36203c.hashCode())) * 31) + this.f135285c.hashCode()) * 31;
        C36203c c36203c2 = this.f135286d;
        return iHashCode2 + (c36203c2 != null ? c36203c2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        String strM147303b = this.f135283a.m147303b();
        C35645f0.m144275o(strM147303b, "packageName.asString()");
        sb2.append(C36670g0.m149946y2(strM147303b, '.', '/', false, 4, null));
        sb2.append("/");
        C36203c c36203c = this.f135284b;
        if (c36203c != null) {
            sb2.append(c36203c);
            sb2.append(C3734b.f7400h);
        }
        sb2.append(this.f135285c);
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ C36201a(C36203c c36203c, C36203c c36203c2, C36206f c36206f, C36203c c36203c3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(c36203c, c36203c2, c36206f, (i11 & 8) != 0 ? null : c36203c3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C36201a(@NotNull C36203c packageName, @NotNull C36206f callableName) {
        this(packageName, null, callableName, null, 8, null);
        C35645f0.m144276p(packageName, "packageName");
        C35645f0.m144276p(callableName, "callableName");
    }
}
