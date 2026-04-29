package r60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r60.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C39469c extends AbstractC39467a implements InterfaceC39472f {

    /* renamed from: c */
    @NotNull
    public final InterfaceC35834a f143211c;

    /* renamed from: d */
    @Nullable
    public final C36206f f143212d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39469c(@NotNull InterfaceC35834a declarationDescriptor, @NotNull AbstractC36466d0 receiverType, @Nullable C36206f c36206f, @Nullable InterfaceC39474h interfaceC39474h) {
        super(receiverType, interfaceC39474h);
        C35645f0.m144276p(declarationDescriptor, "declarationDescriptor");
        C35645f0.m144276p(receiverType, "receiverType");
        this.f143211c = declarationDescriptor;
        this.f143212d = c36206f;
    }

    @Override // r60.InterfaceC39472f
    @Nullable
    /* renamed from: a */
    public C36206f mo160260a() {
        return this.f143212d;
    }

    @NotNull
    /* renamed from: d */
    public InterfaceC35834a m160261d() {
        return this.f143211c;
    }

    @NotNull
    public String toString() {
        return "Cxt { " + m160261d() + " }";
    }
}
