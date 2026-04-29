package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.coroutines.AbstractC35442a;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.InterfaceC37090k0;
import kotlinx.coroutines.internal.C37050j;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 2 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,110:1\n75#2:111\n*S KotlinDebug\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n38#1:111\n*E\n"})
/* renamed from: kotlinx.coroutines.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37095l0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n*L\n1#1,110:1\n*E\n"})
    /* renamed from: kotlinx.coroutines.l0$a */
    public static final class a extends AbstractC35442a implements InterfaceC37090k0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC39214p<InterfaceC35450i, Throwable, C35487h2> f137288a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC39214p<? super InterfaceC35450i, ? super Throwable, C35487h2> interfaceC39214p, InterfaceC37090k0.b bVar) {
            super(bVar);
            this.f137288a = interfaceC39214p;
        }

        @Override // kotlinx.coroutines.InterfaceC37090k0
        /* renamed from: v */
        public void mo151102v(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Throwable th2) {
            this.f137288a.invoke(interfaceC35450i, th2);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC37090k0 m152672a(@NotNull InterfaceC39214p<? super InterfaceC35450i, ? super Throwable, C35487h2> interfaceC39214p) {
        return new a(interfaceC39214p, InterfaceC37090k0.f137284x0);
    }

    @InterfaceC37239y1
    /* renamed from: b */
    public static final void m152673b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull Throwable th2) {
        try {
            InterfaceC37090k0 interfaceC37090k0 = (InterfaceC37090k0) interfaceC35450i.get(InterfaceC37090k0.f137284x0);
            if (interfaceC37090k0 != null) {
                interfaceC37090k0.mo151102v(interfaceC35450i, th2);
            } else {
                C37050j.m152493a(interfaceC35450i, th2);
            }
        } catch (Throwable th3) {
            C37050j.m152493a(interfaceC35450i, m152674c(th2, th3));
        }
    }

    @NotNull
    /* renamed from: c */
    public static final Throwable m152674c(@NotNull Throwable th2, @NotNull Throwable th3) {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        C36585s.m149258a(runtimeException, th2);
        return runtimeException;
    }
}
