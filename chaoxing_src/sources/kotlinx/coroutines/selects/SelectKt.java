package kotlinx.coroutines.selects;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.jvm.internal.C35639c0;
import kotlinx.coroutines.InterfaceC37109o;
import kotlinx.coroutines.InterfaceC37239y1;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39215q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SelectKt {

    /* renamed from: b */
    public static final int f137510b = 0;

    /* renamed from: c */
    public static final int f137511c = 1;

    /* renamed from: d */
    public static final int f137512d = 2;

    /* renamed from: e */
    public static final int f137513e = 3;

    /* renamed from: a */
    @NotNull
    public static final InterfaceC39215q<Object, Object, Object, Object> f137509a = new InterfaceC39215q() { // from class: kotlinx.coroutines.selects.SelectKt$DUMMY_PROCESS_RESULT_FUNCTION$1
        @Override // q50.InterfaceC39215q
        @Nullable
        public final Void invoke(@NotNull Object obj, @Nullable Object obj2, @Nullable Object obj3) {
            return null;
        }
    };

    /* renamed from: f */
    @NotNull
    public static final C37063p0 f137514f = new C37063p0("STATE_REG");

    /* renamed from: g */
    @NotNull
    public static final C37063p0 f137515g = new C37063p0("STATE_COMPLETED");

    /* renamed from: h */
    @NotNull
    public static final C37063p0 f137516h = new C37063p0("STATE_CANCELLED");

    /* renamed from: i */
    @NotNull
    public static final C37063p0 f137517i = new C37063p0("NO_RESULT");

    /* renamed from: j */
    @NotNull
    public static final C37063p0 f137518j = new C37063p0("PARAM_CLAUSE_0");

    /* renamed from: d */
    public static final TrySelectDetailedResult m153059d(int i11) {
        if (i11 == 0) {
            return TrySelectDetailedResult.SUCCESSFUL;
        }
        if (i11 == 1) {
            return TrySelectDetailedResult.REREGISTER;
        }
        if (i11 == 2) {
            return TrySelectDetailedResult.CANCELLED;
        }
        if (i11 == 3) {
            return TrySelectDetailedResult.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i11).toString());
    }

    @NotNull
    /* renamed from: l */
    public static final C37063p0 m153067l() {
        return f137518j;
    }

    @Nullable
    /* renamed from: m */
    public static final <R> Object m153068m(@NotNull InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, @NotNull InterfaceC35446e<? super R> interfaceC35446e) {
        SelectImplementation selectImplementation = new SelectImplementation(interfaceC35446e.getContext());
        interfaceC39210l.invoke(selectImplementation);
        return selectImplementation.mo153050y(interfaceC35446e);
    }

    /* renamed from: n */
    public static final <R> Object m153069n(InterfaceC39210l<? super InterfaceC37196b<? super R>, C35487h2> interfaceC39210l, InterfaceC35446e<? super R> interfaceC35446e) {
        C35639c0.m144234e(3);
        throw null;
    }

    /* renamed from: o */
    public static final boolean m153070o(InterfaceC37109o<? super C35487h2> interfaceC37109o, InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l) {
        Object objTryResume = interfaceC37109o.tryResume(C35487h2.f133515a, null, interfaceC39210l);
        if (objTryResume == null) {
            return false;
        }
        interfaceC37109o.completeResume(objTryResume);
        return true;
    }

    @InterfaceC37239y1
    /* renamed from: a */
    public static /* synthetic */ void m153056a() {
    }

    @InterfaceC37239y1
    /* renamed from: b */
    public static /* synthetic */ void m153057b() {
    }

    @InterfaceC37239y1
    /* renamed from: c */
    public static /* synthetic */ void m153058c() {
    }
}
