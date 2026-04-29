package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import k60.C35276g;
import k60.C35277h;
import k60.InterfaceC35272c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35911k;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36359d extends C35882e implements InterfaceC36358c {

    /* renamed from: G */
    @NotNull
    public final ProtoBuf.Constructor f135844G;

    /* renamed from: H */
    @NotNull
    public final InterfaceC35272c f135845H;

    /* renamed from: I */
    @NotNull
    public final C35276g f135846I;

    /* renamed from: J */
    @NotNull
    public final C35277h f135847J;

    /* renamed from: K */
    @Nullable
    public final InterfaceC36360e f135848K;

    public /* synthetic */ C36359d(InterfaceC35854d interfaceC35854d, InterfaceC35909j interfaceC35909j, InterfaceC35844e interfaceC35844e, boolean z11, CallableMemberDescriptor.Kind kind, ProtoBuf.Constructor constructor, InterfaceC35272c interfaceC35272c, C35276g c35276g, C35277h c35277h, InterfaceC36360e interfaceC36360e, InterfaceC35957t0 interfaceC35957t0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC35854d, interfaceC35909j, interfaceC35844e, z11, kind, constructor, interfaceC35272c, c35276g, c35277h, interfaceC36360e, (i11 & 1024) != 0 ? null : interfaceC35957t0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    /* renamed from: A */
    public boolean mo493A() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35835a0
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractC35897o, kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35962w
    public boolean isSuspend() {
        return false;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public C36359d(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d r12, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35909j r13, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e r14, boolean r15, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind r16, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Constructor r17, @org.jetbrains.annotations.NotNull k60.InterfaceC35272c r18, @org.jetbrains.annotations.NotNull k60.C35276g r19, @org.jetbrains.annotations.NotNull k60.C35277h r20, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36360e r21, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0 r22) {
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
            if (r22 != 0) goto L3f
            kotlin.reflect.jvm.internal.impl.descriptors.t0 r0 = kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35957t0.f134543a
            r6 = r0
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0 = r11
            goto L46
        L3f:
            r6 = r22
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
        L46:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.f135844G = r7
            r11.f135845H = r8
            r11.f135846I = r9
            r11.f135847J = r10
            r1 = r21
            r11.f135848K = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36359d.<init>(kotlin.reflect.jvm.internal.impl.descriptors.d, kotlin.reflect.jvm.internal.impl.descriptors.j, kotlin.reflect.jvm.internal.impl.descriptors.annotations.e, boolean, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind, kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Constructor, k60.c, k60.g, k60.h, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.e, kotlin.reflect.jvm.internal.impl.descriptors.t0):void");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: C */
    public C35276g mo148462C() {
        return this.f135846I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: b0 */
    public InterfaceC35272c mo148464b0() {
        return this.f135845H;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @Nullable
    /* renamed from: c0 */
    public InterfaceC36360e mo148465c0() {
        return this.f135848K;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.C35882e
    @NotNull
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public C36359d mo494H0(@NotNull InterfaceC35911k newOwner, @Nullable InterfaceC35962w interfaceC35962w, @NotNull CallableMemberDescriptor.Kind kind, @Nullable C36206f c36206f, @NotNull InterfaceC35844e annotations, @NotNull InterfaceC35957t0 source) {
        C35645f0.m144276p(newOwner, "newOwner");
        C35645f0.m144276p(kind, "kind");
        C35645f0.m144276p(annotations, "annotations");
        C35645f0.m144276p(source, "source");
        C36359d c36359d = new C36359d((InterfaceC35854d) newOwner, (InterfaceC35909j) interfaceC35962w, annotations, this.f134299E, kind, mo148463M(), mo148464b0(), mo148462C(), m148468q1(), mo148465c0(), source);
        c36359d.mo145621U0(mo145613M0());
        return c36359d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.InterfaceC36361f
    @NotNull
    /* renamed from: p1, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.Constructor mo148463M() {
        return this.f135844G;
    }

    @NotNull
    /* renamed from: q1 */
    public C35277h m148468q1() {
        return this.f135847J;
    }
}
