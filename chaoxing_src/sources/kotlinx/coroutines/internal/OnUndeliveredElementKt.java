package kotlinx.coroutines.internal;

import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.C37095l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nOnUndeliveredElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnUndeliveredElement.kt\nkotlinx/coroutines/internal/OnUndeliveredElementKt\n+ 2 Exceptions.kt\nkotlinx/coroutines/ExceptionsKt\n*L\n1#1,44:1\n75#2:45\n*S KotlinDebug\n*F\n+ 1 OnUndeliveredElement.kt\nkotlinx/coroutines/internal/OnUndeliveredElementKt\n*L\n22#1:45\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class OnUndeliveredElementKt {
    /* renamed from: b */
    public static final <E> void m152428b(@NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, E e11, @NotNull InterfaceC35450i interfaceC35450i) {
        UndeliveredElementException undeliveredElementExceptionM152429c = m152429c(interfaceC39210l, e11, null);
        if (undeliveredElementExceptionM152429c != null) {
            C37095l0.m152673b(interfaceC35450i, undeliveredElementExceptionM152429c);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final <E> InterfaceC39210l<Throwable, C35487h2> m152427a(@NotNull final InterfaceC39210l<? super E, C35487h2> interfaceC39210l, final E e11, @NotNull final InterfaceC35450i interfaceC35450i) {
        return new InterfaceC39210l<Throwable, C35487h2>() { // from class: kotlinx.coroutines.internal.OnUndeliveredElementKt$bindCancellationFun$1
            @Override // q50.InterfaceC39210l
            public /* bridge */ /* synthetic */ C35487h2 invoke(Throwable th2) {
                invoke2(th2);
                return C35487h2.f133515a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable th2) {
                OnUndeliveredElementKt.m152428b(interfaceC39210l, e11, interfaceC35450i);
            }
        };
    }

    /* renamed from: d */
    public static /* synthetic */ UndeliveredElementException m152430d(InterfaceC39210l interfaceC39210l, Object obj, UndeliveredElementException undeliveredElementException, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            undeliveredElementException = null;
        }
        return m152429c(interfaceC39210l, obj, undeliveredElementException);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    /* renamed from: c */
    public static final <E> UndeliveredElementException m152429c(@NotNull InterfaceC39210l<? super E, C35487h2> interfaceC39210l, E e11, @Nullable UndeliveredElementException undeliveredElementException) {
        try {
            interfaceC39210l.invoke(e11);
            return undeliveredElementException;
        } catch (Throwable th2) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th2) {
                C36585s.m149258a(undeliveredElementException, th2);
                return undeliveredElementException;
            }
            return new UndeliveredElementException("Exception in undelivered element handler for " + e11, th2);
        }
    }
}
