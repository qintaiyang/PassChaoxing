package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33562c;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35933f extends AbstractC35932e implements InterfaceC33562c {

    /* renamed from: c */
    @NotNull
    public final Annotation f134517c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35933f(@Nullable C36206f c36206f, @NotNull Annotation annotation) {
        super(c36206f, null);
        C35645f0.m144276p(annotation, "annotation");
        this.f134517c = annotation;
    }

    @Override // h60.InterfaceC33562c
    @NotNull
    /* renamed from: a */
    public InterfaceC33558a mo135843a() {
        return new C35931d(this.f134517c);
    }
}
