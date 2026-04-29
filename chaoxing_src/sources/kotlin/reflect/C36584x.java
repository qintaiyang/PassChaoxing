package kotlin.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36742u
/* renamed from: kotlin.reflect.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36584x implements WildcardType, InterfaceC36581u {

    /* renamed from: c */
    @NotNull
    public static final a f136305c = new a(null);

    /* renamed from: d */
    @NotNull
    public static final C36584x f136306d = new C36584x(null, null);

    /* renamed from: a */
    @Nullable
    public final Type f136307a;

    /* renamed from: b */
    @Nullable
    public final Type f136308b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final C36584x m149257a() {
            return C36584x.f136306d;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof WildcardType)) {
            return false;
        }
        WildcardType wildcardType = (WildcardType) obj;
        return Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds());
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public Type[] getLowerBounds() {
        Type type = this.f136308b;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.InterfaceC36581u
    @NotNull
    public String getTypeName() {
        if (this.f136308b != null) {
            return "? super " + TypesJVMKt.m144792j(this.f136308b);
        }
        Type type = this.f136307a;
        if (type == null || C35645f0.m144267g(type, Object.class)) {
            return "?";
        }
        return "? extends " + TypesJVMKt.m144792j(this.f136307a);
    }

    @Override // java.lang.reflect.WildcardType
    @NotNull
    public Type[] getUpperBounds() {
        Type type = this.f136307a;
        if (type == null) {
            type = Object.class;
        }
        return new Type[]{type};
    }

    public C36584x(@Nullable Type type, @Nullable Type type2) {
        this.f136307a = type;
        this.f136308b = type2;
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
