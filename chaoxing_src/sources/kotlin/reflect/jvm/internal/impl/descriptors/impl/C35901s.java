package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35901s {
    @NotNull
    /* renamed from: a */
    public static final MemberScope m145693a(@NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36473f1 typeSubstitution, @NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        C35645f0.m144276p(typeSubstitution, "typeSubstitution");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return AbstractC35900r.f134409a.m145691a(interfaceC35854d, typeSubstitution, kotlinTypeRefiner);
    }

    @NotNull
    /* renamed from: b */
    public static final MemberScope m145694b(@NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(interfaceC35854d, "<this>");
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return AbstractC35900r.f134409a.m145692b(interfaceC35854d, kotlinTypeRefiner);
    }
}
