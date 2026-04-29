package kotlin.reflect;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import junit.framework.C35212b;
import kotlin.InterfaceC36742u;
import kotlin.collections.C35340a0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nTypesJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,230:1\n37#2:231\n36#2,3:232\n*S KotlinDebug\n*F\n+ 1 TypesJVM.kt\nkotlin/reflect/ParameterizedTypeImpl\n*L\n190#1:231\n190#1:232,3\n*E\n"})
@InterfaceC36742u
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ParameterizedTypeImpl implements ParameterizedType, InterfaceC36581u {

    /* renamed from: a */
    @NotNull
    public final Class<?> f133777a;

    /* renamed from: b */
    @Nullable
    public final Type f133778b;

    /* renamed from: c */
    @NotNull
    public final Type[] f133779c;

    public ParameterizedTypeImpl(@NotNull Class<?> rawType, @Nullable Type type, @NotNull List<? extends Type> typeArguments) {
        C35645f0.m144276p(rawType, "rawType");
        C35645f0.m144276p(typeArguments, "typeArguments");
        this.f133777a = rawType;
        this.f133778b = type;
        this.f133779c = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return C35645f0.m144267g(this.f133777a, parameterizedType.getRawType()) && C35645f0.m144267g(this.f133778b, parameterizedType.getOwnerType()) && Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type[] getActualTypeArguments() {
        return this.f133779c;
    }

    @Override // java.lang.reflect.ParameterizedType
    @Nullable
    public Type getOwnerType() {
        return this.f133778b;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NotNull
    public Type getRawType() {
        return this.f133777a;
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.InterfaceC36581u
    @NotNull
    public String getTypeName() throws IOException {
        StringBuilder sb2 = new StringBuilder();
        Type type = this.f133778b;
        if (type != null) {
            sb2.append(TypesJVMKt.m144792j(type));
            sb2.append("$");
            sb2.append(this.f133777a.getSimpleName());
        } else {
            sb2.append(TypesJVMKt.m144792j(this.f133777a));
        }
        Type[] typeArr = this.f133779c;
        if (!(typeArr.length == 0)) {
            C35340a0.m141396Ug(typeArr, sb2, (50 & 2) != 0 ? ", " : null, (50 & 4) != 0 ? "" : "<", (50 & 8) == 0 ? ">" : "", (50 & 16) != 0 ? -1 : 0, (50 & 32) != 0 ? C35212b.f133044f : null, (50 & 64) != 0 ? null : ParameterizedTypeImpl$getTypeName$1$1.INSTANCE);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int iHashCode = this.f133777a.hashCode();
        Type type = this.f133778b;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(getActualTypeArguments());
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
