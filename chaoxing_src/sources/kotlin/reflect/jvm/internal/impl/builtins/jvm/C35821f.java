package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.utils.C36552b;

/* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35821f implements C36552b.d {

    /* renamed from: a */
    public final JvmBuiltInsCustomizer f134165a;

    @Override // kotlin.reflect.jvm.internal.impl.utils.C36552b.d
    /* renamed from: a */
    public Iterable mo144886a(Object obj) {
        return JvmBuiltInsCustomizer.m145285s(this.f134165a, (InterfaceC35854d) obj);
    }

    public C35821f(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f134165a = jvmBuiltInsCustomizer;
    }
}
