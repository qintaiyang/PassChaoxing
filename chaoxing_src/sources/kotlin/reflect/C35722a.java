package kotlin.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import kotlin.InterfaceC36742u;
import kotlin.jvm.internal.C35645f0;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC36742u
/* renamed from: kotlin.reflect.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35722a implements GenericArrayType, InterfaceC36581u {

    /* renamed from: a */
    @NotNull
    public final Type f133781a;

    public C35722a(@NotNull Type elementType) {
        C35645f0.m144276p(elementType, "elementType");
        this.f133781a = elementType;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof GenericArrayType) && C35645f0.m144267g(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
    }

    @Override // java.lang.reflect.GenericArrayType
    @NotNull
    public Type getGenericComponentType() {
        return this.f133781a;
    }

    @Override // java.lang.reflect.Type, kotlin.reflect.InterfaceC36581u
    @NotNull
    public String getTypeName() {
        return TypesJVMKt.m144792j(this.f133781a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public int hashCode() {
        return getGenericComponentType().hashCode();
    }

    @NotNull
    public String toString() {
        return getTypeName();
    }
}
