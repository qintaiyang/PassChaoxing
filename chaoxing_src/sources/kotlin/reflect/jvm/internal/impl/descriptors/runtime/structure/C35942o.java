package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33574m;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35942o extends AbstractC35932e implements InterfaceC33574m {

    /* renamed from: c */
    @NotNull
    public final Enum<?> f134527c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35942o(@Nullable C36206f c36206f, @NotNull Enum<?> value) {
        super(c36206f, null);
        C35645f0.m144276p(value, "value");
        this.f134527c = value;
    }

    @Override // h60.InterfaceC33574m
    @Nullable
    /* renamed from: c */
    public C36202b mo135872c() {
        Class<?> enumClass = this.f134527c.getClass();
        if (!enumClass.isEnum()) {
            enumClass = enumClass.getEnclosingClass();
        }
        C35645f0.m144275o(enumClass, "enumClass");
        return ReflectClassUtilKt.m145792a(enumClass);
    }

    @Override // h60.InterfaceC33574m
    @Nullable
    /* renamed from: d */
    public C36206f mo135873d() {
        return C36206f.m147335h(this.f134527c.name());
    }
}
