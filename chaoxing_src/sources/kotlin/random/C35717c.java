package kotlin.random;

import j50.C35071n;
import j50.InterfaceC35063f;
import kotlin.InterfaceC35332b1;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.random.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35717c {
    /* renamed from: d */
    public static final double m144754d(int i11, int i12) {
        return ((i11 << 27) + i12) / 9.007199254740992E15d;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: a */
    public static final java.util.Random m144751a(@NotNull Random random) {
        java.util.Random impl;
        C35645f0.m144276p(random, "<this>");
        AbstractC35715a abstractC35715a = random instanceof AbstractC35715a ? (AbstractC35715a) random : null;
        return (abstractC35715a == null || (impl = abstractC35715a.getImpl()) == null) ? new KotlinRandom(random) : impl;
    }

    @InterfaceC35332b1(version = "1.3")
    @NotNull
    /* renamed from: b */
    public static final Random m144752b(@NotNull java.util.Random random) {
        Random impl;
        C35645f0.m144276p(random, "<this>");
        KotlinRandom kotlinRandom = random instanceof KotlinRandom ? (KotlinRandom) random : null;
        return (kotlinRandom == null || (impl = kotlinRandom.getImpl()) == null) ? new PlatformRandom(random) : impl;
    }

    @InterfaceC35063f
    /* renamed from: c */
    public static final Random m144753c() {
        return C35071n.f132556a.mo139110b();
    }
}
