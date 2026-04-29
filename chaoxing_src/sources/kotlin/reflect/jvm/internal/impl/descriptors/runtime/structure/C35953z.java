package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33561b0;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaValueParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaValueParameter.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaValueParameter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n1#2:47\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35953z extends AbstractC35941n implements InterfaceC33561b0 {

    /* renamed from: a */
    @NotNull
    public final AbstractC35951x f134538a;

    /* renamed from: b */
    @NotNull
    public final Annotation[] f134539b;

    /* renamed from: c */
    @Nullable
    public final String f134540c;

    /* renamed from: d */
    public final boolean f134541d;

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return false;
    }

    public C35953z(@NotNull AbstractC35951x type, @NotNull Annotation[] reflectAnnotations, @Nullable String str, boolean z11) {
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(reflectAnnotations, "reflectAnnotations");
        this.f134538a = type;
        this.f134539b = reflectAnnotations;
        this.f134540c = str;
        this.f134541d = z11;
    }

    @Override // h60.InterfaceC33561b0
    @NotNull
    /* renamed from: O, reason: merged with bridge method [inline-methods] */
    public AbstractC35951x getType() {
        return this.f134538a;
    }

    @Override // h60.InterfaceC33561b0
    /* renamed from: a */
    public boolean mo135842a() {
        return this.f134541d;
    }

    @Override // h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public C35931d mo135846b(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return C35935h.m145835a(this.f134539b, fqName);
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public List<C35931d> getAnnotations() {
        return C35935h.m145836b(this.f134539b);
    }

    @Override // h60.InterfaceC33561b0
    @Nullable
    public C36206f getName() {
        String str = this.f134540c;
        if (str != null) {
            return C36206f.m147334e(str);
        }
        return null;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C35953z.class.getName());
        sb2.append(": ");
        sb2.append(mo135842a() ? "vararg " : "");
        sb2.append(getName());
        sb2.append(": ");
        sb2.append(getType());
        return sb2.toString();
    }
}
