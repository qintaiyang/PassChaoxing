package kotlinx.coroutines;

import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.j2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37087j2 {

    /* renamed from: e */
    public static final int f137273e = -1;

    /* renamed from: f */
    public static final int f137274f = 0;

    /* renamed from: g */
    public static final int f137275g = 1;

    /* renamed from: a */
    @NotNull
    public static final C37063p0 f137269a = new C37063p0("COMPLETING_ALREADY");

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137270b = new C37063p0("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c */
    @NotNull
    public static final C37063p0 f137271c = new C37063p0("COMPLETING_RETRY");

    /* renamed from: d */
    @NotNull
    public static final C37063p0 f137272d = new C37063p0("TOO_LATE_TO_CANCEL");

    /* renamed from: h */
    @NotNull
    public static final C37063p0 f137276h = new C37063p0("SEALED");

    /* renamed from: i */
    @NotNull
    public static final C37086j1 f137277i = new C37086j1(false);

    /* renamed from: j */
    @NotNull
    public static final C37086j1 f137278j = new C37086j1(true);

    @Nullable
    /* renamed from: g */
    public static final Object m152660g(@Nullable Object obj) {
        return obj instanceof InterfaceC37231w1 ? new C37235x1((InterfaceC37231w1) obj) : obj;
    }

    @Nullable
    /* renamed from: h */
    public static final Object m152661h(@Nullable Object obj) {
        InterfaceC37231w1 interfaceC37231w1;
        C37235x1 c37235x1 = obj instanceof C37235x1 ? (C37235x1) obj : null;
        return (c37235x1 == null || (interfaceC37231w1 = c37235x1.f137573a) == null) ? obj : interfaceC37231w1;
    }
}
