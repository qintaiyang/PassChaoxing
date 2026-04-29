package kotlinx.coroutines.internal;

import kotlin.C35328a1;
import kotlin.Result;
import kotlin.jvm.internal.InterfaceC35673t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFastServiceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoaderKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37060o {

    /* renamed from: a */
    public static final boolean f137215a = false;

    /* renamed from: a */
    public static final boolean m152524a() {
        return true;
    }

    static {
        Object objM170506constructorimpl;
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(Class.forName("android.os.Build"));
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        Result.m170513isSuccessimpl(objM170506constructorimpl);
    }
}
