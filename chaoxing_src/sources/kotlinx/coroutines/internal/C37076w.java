package kotlinx.coroutines.internal;

import kotlin.InterfaceC36762y0;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.internal.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37076w {

    /* renamed from: a */
    public static final int f137233a = 0;

    /* renamed from: b */
    public static final int f137234b = 1;

    /* renamed from: c */
    public static final int f137235c = 2;

    /* renamed from: d */
    @NotNull
    public static final Object f137236d = new C37063p0("CONDITION_FALSE");

    @NotNull
    /* renamed from: a */
    public static final Object m152588a() {
        return f137236d;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: f */
    public static final LockFreeLinkedListNode m152593f(@NotNull Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        C37051j0 c37051j0 = obj instanceof C37051j0 ? (C37051j0) obj : null;
        if (c37051j0 != null && (lockFreeLinkedListNode = c37051j0.f137207a) != null) {
            return lockFreeLinkedListNode;
        }
        C35645f0.m144274n(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (LockFreeLinkedListNode) obj;
    }

    @InterfaceC36762y0
    /* renamed from: b */
    public static /* synthetic */ void m152589b() {
    }

    @InterfaceC36762y0
    /* renamed from: c */
    public static /* synthetic */ void m152590c() {
    }

    @InterfaceC36762y0
    /* renamed from: d */
    public static /* synthetic */ void m152591d() {
    }

    @InterfaceC36762y0
    /* renamed from: e */
    public static /* synthetic */ void m152592e() {
    }
}
