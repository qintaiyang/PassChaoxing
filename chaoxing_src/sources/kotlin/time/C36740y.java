package kotlin.time;

import kotlin.C35487h2;
import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.time.InterfaceC36717d0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nmeasureTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,139:1\n63#1,3:140\n135#1,3:143\n*S KotlinDebug\n*F\n+ 1 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n24#1:140,3\n95#1:143,3\n*E\n"})
/* renamed from: kotlin.time.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36740y {
    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    /* renamed from: a */
    public static final long m150833a(@NotNull InterfaceC36717d0.b bVar, @NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(bVar, "<this>");
        C35645f0.m144276p(block, "block");
        long jM150604b = bVar.m150604b();
        block.invoke();
        return InterfaceC36717d0.b.a.m150609j(jM150604b);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    /* renamed from: b */
    public static final long m150834b(@NotNull InterfaceC36717d0 interfaceC36717d0, @NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(interfaceC36717d0, "<this>");
        C35645f0.m144276p(block, "block");
        InterfaceC36715c0 interfaceC36715c0Mo150574a = interfaceC36717d0.mo150574a();
        block.invoke();
        return interfaceC36715c0Mo150574a.mo150578a();
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    /* renamed from: c */
    public static final long m150835c(@NotNull InterfaceC39199a<C35487h2> block) {
        C35645f0.m144276p(block, "block");
        long jM150604b = InterfaceC36717d0.b.f136602b.m150604b();
        block.invoke();
        return InterfaceC36717d0.b.a.m150609j(jM150604b);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    @NotNull
    /* renamed from: d */
    public static final <T> C36719e0<T> m150836d(@NotNull InterfaceC36717d0.b bVar, @NotNull InterfaceC39199a<? extends T> block) {
        C35645f0.m144276p(bVar, "<this>");
        C35645f0.m144276p(block, "block");
        return new C36719e0<>(block.invoke(), InterfaceC36717d0.b.a.m150609j(bVar.m150604b()), null);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    @NotNull
    /* renamed from: e */
    public static final <T> C36719e0<T> m150837e(@NotNull InterfaceC36717d0 interfaceC36717d0, @NotNull InterfaceC39199a<? extends T> block) {
        C35645f0.m144276p(interfaceC36717d0, "<this>");
        C35645f0.m144276p(block, "block");
        return new C36719e0<>(block.invoke(), interfaceC36717d0.mo150574a().mo150578a(), null);
    }

    @InterfaceC35332b1(version = "1.9")
    @InterfaceC35689k2(markerClass = {InterfaceC36729n.class})
    @NotNull
    /* renamed from: f */
    public static final <T> C36719e0<T> m150838f(@NotNull InterfaceC39199a<? extends T> block) {
        C35645f0.m144276p(block, "block");
        return new C36719e0<>(block.invoke(), InterfaceC36717d0.b.a.m150609j(InterfaceC36717d0.b.f136602b.m150604b()), null);
    }
}
