package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.C35925r;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.resolve.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36314m {
    @NotNull
    /* renamed from: a */
    public static final CallableMemberDescriptor m148239a(@NotNull Collection<? extends CallableMemberDescriptor> descriptors) {
        Integer numM145773d;
        C35645f0.m144276p(descriptors, "descriptors");
        descriptors.isEmpty();
        CallableMemberDescriptor callableMemberDescriptor = null;
        for (CallableMemberDescriptor callableMemberDescriptor2 : descriptors) {
            if (callableMemberDescriptor == null || ((numM145773d = C35925r.m145773d(callableMemberDescriptor.getVisibility(), callableMemberDescriptor2.getVisibility())) != null && numM145773d.intValue() < 0)) {
                callableMemberDescriptor = callableMemberDescriptor2;
            }
        }
        C35645f0.m144273m(callableMemberDescriptor);
        return callableMemberDescriptor;
    }
}
