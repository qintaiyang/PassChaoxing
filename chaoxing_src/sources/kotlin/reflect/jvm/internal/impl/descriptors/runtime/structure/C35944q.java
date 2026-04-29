package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33576o;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35944q extends AbstractC35932e implements InterfaceC33576o {

    /* renamed from: c */
    @NotNull
    public final Object f134529c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35944q(@Nullable C36206f c36206f, @NotNull Object value) {
        super(c36206f, null);
        C35645f0.m144276p(value, "value");
        this.f134529c = value;
    }

    @Override // h60.InterfaceC33576o
    @NotNull
    public Object getValue() {
        return this.f134529c;
    }
}
