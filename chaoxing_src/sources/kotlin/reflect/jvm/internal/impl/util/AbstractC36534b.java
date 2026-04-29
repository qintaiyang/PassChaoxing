package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.util.AbstractC36539g;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC36534b {
    @NotNull
    /* renamed from: b */
    public abstract List<Checks> mo149076b();

    @NotNull
    /* renamed from: a */
    public final AbstractC36539g m149087a(@NotNull InterfaceC35962w functionDescriptor) {
        C35645f0.m144276p(functionDescriptor, "functionDescriptor");
        for (Checks checks : mo149076b()) {
            if (checks.m149074b(functionDescriptor)) {
                return checks.m149073a(functionDescriptor);
            }
        }
        return AbstractC36539g.a.f136179b;
    }
}
