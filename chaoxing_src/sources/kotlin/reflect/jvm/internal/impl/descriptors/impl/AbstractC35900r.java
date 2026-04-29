package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35860f;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36473f1;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC35900r implements InterfaceC35854d {

    /* renamed from: a */
    @NotNull
    public static final a f134409a = new a(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.r$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        @NotNull
        /* renamed from: a */
        public final MemberScope m145691a(@NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36473f1 typeSubstitution, @NotNull AbstractC36448f kotlinTypeRefiner) {
            MemberScope memberScopeMo145500p;
            C35645f0.m144276p(interfaceC35854d, "<this>");
            C35645f0.m144276p(typeSubstitution, "typeSubstitution");
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            AbstractC35900r abstractC35900r = interfaceC35854d instanceof AbstractC35900r ? (AbstractC35900r) interfaceC35854d : null;
            if (abstractC35900r != null && (memberScopeMo145500p = abstractC35900r.mo145500p(typeSubstitution, kotlinTypeRefiner)) != null) {
                return memberScopeMo145500p;
            }
            MemberScope memberScopeMo145420w0 = interfaceC35854d.mo145420w0(typeSubstitution);
            C35645f0.m144275o(memberScopeMo145420w0, "this.getMemberScope(\n   …ubstitution\n            )");
            return memberScopeMo145420w0;
        }

        @NotNull
        /* renamed from: b */
        public final MemberScope m145692b(@NotNull InterfaceC35854d interfaceC35854d, @NotNull AbstractC36448f kotlinTypeRefiner) {
            MemberScope memberScopeMo476p0;
            C35645f0.m144276p(interfaceC35854d, "<this>");
            C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
            AbstractC35900r abstractC35900r = interfaceC35854d instanceof AbstractC35900r ? (AbstractC35900r) interfaceC35854d : null;
            if (abstractC35900r != null && (memberScopeMo476p0 = abstractC35900r.mo476p0(kotlinTypeRefiner)) != null) {
                return memberScopeMo476p0;
            }
            MemberScope memberScopeMo145417J = interfaceC35854d.mo145417J();
            C35645f0.m144275o(memberScopeMo145417J, "this.unsubstitutedMemberScope");
            return memberScopeMo145417J;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC35860f mo145348a() {
        return mo145348a();
    }

    @NotNull
    /* renamed from: p */
    public abstract MemberScope mo145500p(@NotNull AbstractC36473f1 abstractC36473f1, @NotNull AbstractC36448f abstractC36448f);

    @NotNull
    /* renamed from: p0 */
    public abstract MemberScope mo476p0(@NotNull AbstractC36448f abstractC36448f);

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k
    @NotNull
    /* renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC35911k mo145348a() {
        return mo145348a();
    }
}
