package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36375m {

    /* renamed from: a */
    public static final InterfaceC36375m f135913a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.m$a */
    public static class a implements InterfaceC36375m {
        /* renamed from: c */
        public static /* synthetic */ void m148525c(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i11 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m
        /* renamed from: a */
        public void mo132045a(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m148525c(2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.InterfaceC36375m
        /* renamed from: b */
        public void mo132046b(@NotNull InterfaceC35854d interfaceC35854d, @NotNull List<String> list) {
            if (interfaceC35854d == null) {
                m148525c(0);
            }
            if (list == null) {
                m148525c(1);
            }
        }
    }

    /* renamed from: a */
    void mo132045a(@NotNull CallableMemberDescriptor callableMemberDescriptor);

    /* renamed from: b */
    void mo132046b(@NotNull InterfaceC35854d interfaceC35854d, @NotNull List<String> list);
}
