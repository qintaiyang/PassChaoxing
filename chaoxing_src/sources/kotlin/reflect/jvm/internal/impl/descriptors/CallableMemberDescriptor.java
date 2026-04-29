package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface CallableMemberDescriptor extends InterfaceC35834a, InterfaceC35835a0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public enum Kind {
        DECLARATION,
        FAKE_OVERRIDE,
        DELEGATION,
        SYNTHESIZED;

        public boolean isReal() {
            return this != FAKE_OVERRIDE;
        }
    }

    /* renamed from: T */
    void mo145347T(@NotNull Collection<? extends CallableMemberDescriptor> collection);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    CallableMemberDescriptor mo145348a();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35834a
    @NotNull
    /* renamed from: e */
    Collection<? extends CallableMemberDescriptor> mo145349e();

    @NotNull
    /* renamed from: f0 */
    CallableMemberDescriptor mo145350f0(InterfaceC35911k interfaceC35911k, Modality modality, AbstractC35954s abstractC35954s, Kind kind, boolean z11);

    @NotNull
    /* renamed from: h */
    Kind mo145351h();
}
