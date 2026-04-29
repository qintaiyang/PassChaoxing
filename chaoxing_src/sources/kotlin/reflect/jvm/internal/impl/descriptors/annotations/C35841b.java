package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.annotations.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C35841b implements InterfaceC35840a {

    /* renamed from: a */
    public final InterfaceC35844e f134200a;

    /* renamed from: p */
    private static /* synthetic */ void m145392p(int i11) {
        String str = i11 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 1 ? 3 : 2];
        if (i11 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i11 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i11 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    public C35841b(@NotNull InterfaceC35844e interfaceC35844e) {
        if (interfaceC35844e == null) {
            m145392p(0);
        }
        this.f134200a = interfaceC35844e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35840a
    @NotNull
    public InterfaceC35844e getAnnotations() {
        InterfaceC35844e interfaceC35844e = this.f134200a;
        if (interfaceC35844e == null) {
            m145392p(1);
        }
        return interfaceC35844e;
    }
}
