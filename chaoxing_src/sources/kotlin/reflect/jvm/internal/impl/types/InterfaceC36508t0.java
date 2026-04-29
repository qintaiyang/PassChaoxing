package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35965x0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35967y0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.t0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36508t0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.t0$a */
    public static final class a implements InterfaceC36508t0 {

        /* renamed from: a */
        @NotNull
        public static final a f136138a = new a();

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0
        /* renamed from: a */
        public void mo149001a(@NotNull TypeSubstitutor substitutor, @NotNull AbstractC36466d0 unsubstitutedArgument, @NotNull AbstractC36466d0 argument, @NotNull InterfaceC35967y0 typeParameter) {
            C35645f0.m144276p(substitutor, "substitutor");
            C35645f0.m144276p(unsubstitutedArgument, "unsubstitutedArgument");
            C35645f0.m144276p(argument, "argument");
            C35645f0.m144276p(typeParameter, "typeParameter");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0
        /* renamed from: b */
        public void mo149002b(@NotNull InterfaceC35965x0 typeAlias) {
            C35645f0.m144276p(typeAlias, "typeAlias");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0
        /* renamed from: c */
        public void mo149003c(@NotNull InterfaceC35842c annotation) {
            C35645f0.m144276p(annotation, "annotation");
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.InterfaceC36508t0
        /* renamed from: d */
        public void mo149004d(@NotNull InterfaceC35965x0 typeAlias, @Nullable InterfaceC35967y0 interfaceC35967y0, @NotNull AbstractC36466d0 substitutedArgument) {
            C35645f0.m144276p(typeAlias, "typeAlias");
            C35645f0.m144276p(substitutedArgument, "substitutedArgument");
        }
    }

    /* renamed from: a */
    void mo149001a(@NotNull TypeSubstitutor typeSubstitutor, @NotNull AbstractC36466d0 abstractC36466d0, @NotNull AbstractC36466d0 abstractC36466d02, @NotNull InterfaceC35967y0 interfaceC35967y0);

    /* renamed from: b */
    void mo149002b(@NotNull InterfaceC35965x0 interfaceC35965x0);

    /* renamed from: c */
    void mo149003c(@NotNull InterfaceC35842c interfaceC35842c);

    /* renamed from: d */
    void mo149004d(@NotNull InterfaceC35965x0 interfaceC35965x0, @Nullable InterfaceC35967y0 interfaceC35967y0, @NotNull AbstractC36466d0 abstractC36466d0);
}
