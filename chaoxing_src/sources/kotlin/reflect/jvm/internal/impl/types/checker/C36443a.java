package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.types.checker.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36443a {
    @NotNull
    /* renamed from: a */
    public static final TypeCheckerState m148764a(boolean z11, boolean z12, @NotNull InterfaceC36444b typeSystemContext, @NotNull KotlinTypePreparator kotlinTypePreparator, @NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(typeSystemContext, "typeSystemContext");
        C35645f0.m144276p(kotlinTypePreparator, "kotlinTypePreparator");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new TypeCheckerState(z11, z12, true, typeSystemContext, kotlinTypePreparator, kotlinTypeRefiner);
    }

    /* renamed from: b */
    public static /* synthetic */ TypeCheckerState m148765b(boolean z11, boolean z12, InterfaceC36444b interfaceC36444b, KotlinTypePreparator kotlinTypePreparator, AbstractC36448f abstractC36448f, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        if ((i11 & 4) != 0) {
            interfaceC36444b = C36457o.f136075a;
        }
        if ((i11 & 8) != 0) {
            kotlinTypePreparator = KotlinTypePreparator.C36438a.f136049a;
        }
        if ((i11 & 16) != 0) {
            abstractC36448f = AbstractC36448f.a.f136059a;
        }
        return m148764a(z11, z12, interfaceC36444b, kotlinTypePreparator, abstractC36448f);
    }
}
