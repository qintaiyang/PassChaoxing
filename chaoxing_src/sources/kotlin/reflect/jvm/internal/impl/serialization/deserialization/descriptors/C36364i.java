package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36364i extends C35881d0 implements InterfaceC36358c {

    /* renamed from: E */
    @NotNull
    public final ProtoBuf.Function f135857E;

    /* renamed from: F */
    @NotNull
    public final InterfaceC35272c f135858F;

    /* renamed from: G */
    @NotNull
    public final C35276g f135859G;

    /* renamed from: H */
    @NotNull
    public final C35277h f135860H;

    /* renamed from: I */
    @Nullable
    public final InterfaceC36360e f135861I;

    public /* synthetic */ C36364i(InterfaceC35911k interfaceC35911k, InterfaceC35955s0 interfaceC35955s0, InterfaceC35844e interfaceC35844e, C36206f c36206f, CallableMemberDescriptor.Kind kind, ProtoBuf.Function function, InterfaceC35272c interfaceC35272c, C35276g c35276g, C35277h c35277h, InterfaceC36360e interfaceC36360e, InterfaceC35957t0 interfaceC35957t0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35911k, interfaceC35955s0, interfaceC35844e, c36206f, kind, function, interfaceC35272c, c35276g, c35277h, interfaceC36360e, (i11 & 1024) != 0 ? null : interfaceC35957t0);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public C36364i(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k r12, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35955s0 r13, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e r14, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.name.C36206f r15, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind r16, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Function r17, @org.jetbrains.annotations.NotNull k60.InterfaceC35272c r18, @org.jetbrains.annotations.NotNull k60.C35276g r19, @org.jetbrains.annotations.NotNull k60.C35277h r20, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e r21, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0 r22) {
        /*
            r11 = this;
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.C35645f0.m144276p(r12, r0)
            java.lang.String r0 = "annotations"
            kotlin.jvm.internal.C35645f0.m144276p(r14, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.C35645f0.m144276p(r15, r0)
            java.lang.String r0 = "kind"
            r5 = r16
            kotlin.jvm.internal.C35645f0.m144276p(r5, r0)
            java.lang.String r0 = "proto"
            kotlin.jvm.internal.C35645f0.m144276p(r7, r0)
            java.lang.String r0 = "nameResolver"
            kotlin.jvm.internal.C35645f0.m144276p(r8, r0)
            java.lang.String r0 = "typeTable"
            kotlin.jvm.internal.C35645f0.m144276p(r9, r0)
            java.lang.String r0 = "versionRequirementTable"
            kotlin.jvm.internal.C35645f0.m144276p(r10, r0)
            if (r22 != 0) goto L45
            kotlin.reflect.jvm.internal.impl.descriptors.t0 r0 = kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0.f134543a
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L4c
        L45:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L4c:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f135857E = r7
            r11.f135858F = r8
            r11.f135859G = r9
            r11.f135860H = r10
            r1 = r21
            r11.f135861I = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36364i.<init>(kotlin.reflect.jvm.internal.impl.descriptors.k, kotlin.reflect.jvm.internal.impl.descriptors.s0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e, kotlin.reflect.jvm.internal.impl.name.f, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind, kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Function, k60.c, k60.g, k60.h, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e, kotlin.reflect.jvm.internal.impl.descriptors.t0):void");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: C */
    public C35276g mo148462C() {
        return this.f135859G;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35881d0, kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o
    @NotNull
    /* renamed from: H0 */
    public AbstractC35897o mo494H0(@NotNull InterfaceC35911k newOwner, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e annotations, @NotNull InterfaceC35957t0 source) {
        C36206f c36206f2;
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(source, "source");
        InterfaceC35955s0 interfaceC35955s0 = (InterfaceC35955s0) interfaceC35962w;
        if (c36206f == null) {
            C36206f name = getName();
            C35645f0.m144275o(name, "name");
            c36206f2 = name;
        } else {
            c36206f2 = c36206f;
        }
        C36364i c36364i = new C36364i(newOwner, interfaceC35955s0, annotations, c36206f2, kind, mo148463M(), mo148464b0(), mo148462C(), m148473m1(), mo148465c0(), source);
        c36364i.mo145621U0(mo145613M0());
        return c36364i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: b0 */
    public InterfaceC35272c mo148464b0() {
        return this.f135858F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @Nullable
    /* renamed from: c0 */
    public InterfaceC36360e mo148465c0() {
        return this.f135861I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: l1, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.Function mo148463M() {
        return this.f135857E;
    }

    @NotNull
    /* renamed from: m1 */
    public C35277h m148473m1() {
        return this.f135860H;
    }
}
