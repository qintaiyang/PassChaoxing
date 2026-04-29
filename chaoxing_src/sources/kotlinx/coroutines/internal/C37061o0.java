package kotlinx.coroutines.internal;

import h50.InterfaceC33545c;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.C35328a1;
import kotlin.C35632j1;
import kotlin.InterfaceC36762y0;
import kotlin.Pair;
import kotlin.Result;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p035b.C2827a;
import p035b.C2828b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nStackTraceRecovery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1735#2,6:217\n12744#2,2:225\n1627#2,6:229\n12744#2,2:235\n1627#2,6:238\n37#3,2:223\n26#4:227\n26#4:228\n1#5:237\n*S KotlinDebug\n*F\n+ 1 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n43#1:217,6\n131#1:225,2\n141#1:229,6\n173#1:235,2\n194#1:238,6\n106#1:223,2\n133#1:227\n135#1:228\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37061o0 {

    /* renamed from: a */
    @NotNull
    public static final String f137216a = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";

    /* renamed from: b */
    @NotNull
    public static final String f137217b = "kotlinx.coroutines.internal.StackTraceRecoveryKt";

    /* renamed from: c */
    @NotNull
    public static final StackTraceElement f137218c = new C2827a().m3046a();

    /* renamed from: d */
    public static final String f137219d;

    /* renamed from: e */
    public static final String f137220e;

    /* renamed from: h */
    public static final int m152532h(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (C35645f0.m144267g(str, stackTraceElementArr[i11].getClassName())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: k */
    public static final void m152535k(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                i11 = -1;
                break;
            } else if (m152534j(stackTraceElementArr[i11])) {
                break;
            } else {
                i11++;
            }
        }
        int i12 = i11 + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i12 > length2) {
            return;
        }
        while (true) {
            if (m152531g(stackTraceElementArr[length2], arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i12) {
                return;
            } else {
                length2--;
            }
        }
    }

    static {
        Object objM170506constructorimpl;
        Object objM170506constructorimpl2;
        try {
            Result.C35324a c35324a = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(BaseContinuationImpl.class.getCanonicalName());
        } catch (Throwable th2) {
            Result.C35324a c35324a2 = Result.Companion;
            objM170506constructorimpl = Result.m170506constructorimpl(C35328a1.m140684a(th2));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl) != null) {
            objM170506constructorimpl = f137216a;
        }
        f137219d = (String) objM170506constructorimpl;
        try {
            Result.C35324a c35324a3 = Result.Companion;
            objM170506constructorimpl2 = Result.m170506constructorimpl(C37061o0.class.getCanonicalName());
        } catch (Throwable th3) {
            Result.C35324a c35324a4 = Result.Companion;
            objM170506constructorimpl2 = Result.m170506constructorimpl(C35328a1.m140684a(th3));
        }
        if (Result.m170509exceptionOrNullimpl(objM170506constructorimpl2) != null) {
            objM170506constructorimpl2 = f137217b;
        }
        f137220e = (String) objM170506constructorimpl2;
    }

    /* renamed from: e */
    public static final <E extends Throwable> E m152529e(E e11, E e12, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(f137218c);
        StackTraceElement[] stackTrace = e11.getStackTrace();
        int iM152532h = m152532h(stackTrace, f137219d);
        int i11 = 0;
        if (iM152532h == -1) {
            e12.setStackTrace((StackTraceElement[]) arrayDeque.toArray(new StackTraceElement[0]));
            return e12;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iM152532h];
        for (int i12 = 0; i12 < iM152532h; i12++) {
            stackTraceElementArr[i12] = stackTrace[i12];
        }
        Iterator<StackTraceElement> it = arrayDeque.iterator();
        while (it.hasNext()) {
            int i13 = i11 + 1;
            stackTraceElementArr[i11 + iM152532h] = it.next();
            i11 = i13;
        }
        e12.setStackTrace(stackTraceElementArr);
        return e12;
    }

    /* renamed from: f */
    public static final ArrayDeque<StackTraceElement> m152530f(InterfaceC33545c interfaceC33545c) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElement = interfaceC33545c.getStackTraceElement();
        if (stackTraceElement != null) {
            arrayDeque.add(stackTraceElement);
        }
        while (true) {
            interfaceC33545c = interfaceC33545c.getCallerFrame();
            if (interfaceC33545c == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElement2 = interfaceC33545c.getStackTraceElement();
            if (stackTraceElement2 != null) {
                arrayDeque.add(stackTraceElement2);
            }
        }
    }

    /* renamed from: d */
    public static final <E extends Throwable> Pair<E, StackTraceElement[]> m152528d(E e11) {
        Throwable cause = e11.getCause();
        if (cause != null && C35645f0.m144267g(cause.getClass(), e11.getClass())) {
            StackTraceElement[] stackTrace = e11.getStackTrace();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (m152534j(stackTraceElement)) {
                    return C35632j1.m144207a(cause, stackTrace);
                }
            }
            return C35632j1.m144207a(e11, new StackTraceElement[0]);
        }
        return C35632j1.m144207a(e11, new StackTraceElement[0]);
    }

    /* renamed from: g */
    public static final boolean m152531g(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        if (stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && C35645f0.m144267g(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && C35645f0.m144267g(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && C35645f0.m144267g(stackTraceElement.getClassName(), stackTraceElement2.getClassName())) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public static final void m152533i(@NotNull Throwable th2, @NotNull Throwable th3) {
        th2.initCause(th3);
    }

    /* renamed from: j */
    public static final boolean m152534j(@NotNull StackTraceElement stackTraceElement) {
        return C36670g0.m149884J2(stackTraceElement.getClassName(), C2828b.m3050c(), false, 2, null);
    }

    /* renamed from: n */
    public static final <E extends Throwable> E m152538n(E e11, InterfaceC33545c interfaceC33545c) {
        Pair pairM152528d = m152528d(e11);
        Throwable th2 = (Throwable) pairM152528d.component1();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) pairM152528d.component2();
        Throwable thM152402g = ExceptionsConstructorKt.m152402g(th2);
        if (thM152402g != null) {
            ArrayDeque<StackTraceElement> arrayDequeM152530f = m152530f(interfaceC33545c);
            if (!arrayDequeM152530f.isEmpty()) {
                if (th2 != e11) {
                    m152535k(stackTraceElementArr, arrayDequeM152530f);
                }
                return (E) m152529e(th2, thM152402g, arrayDequeM152530f);
            }
        }
        return e11;
    }

    /* renamed from: q */
    public static final <E extends Throwable> E m152541q(E e11) {
        int i11;
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = e11.getStackTrace();
        int length = stackTrace.length;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i12 = length2 - 1;
                if (C35645f0.m144267g(f137220e, stackTrace[length2].getClassName())) {
                    break;
                }
                if (i12 < 0) {
                    break;
                }
                length2 = i12;
            }
            length2 = -1;
        } else {
            length2 = -1;
        }
        int i13 = length2 + 1;
        int iM152532h = m152532h(stackTrace, f137219d);
        if (iM152532h == -1) {
            i11 = 0;
        } else {
            i11 = length - iM152532h;
        }
        int i14 = (length - length2) - i11;
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            if (i15 == 0) {
                stackTraceElement = f137218c;
            } else {
                stackTraceElement = stackTrace[(i13 + i15) - 1];
            }
            stackTraceElementArr[i15] = stackTraceElement;
        }
        e11.setStackTrace(stackTraceElementArr);
        return e11;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: s */
    public static final <E extends Throwable> E m152543s(@NotNull E e11) {
        E e12 = (E) e11.getCause();
        if (e12 != null && C35645f0.m144267g(e12.getClass(), e11.getClass())) {
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                if (m152534j(stackTraceElement)) {
                    return e12;
                }
            }
        }
        return e11;
    }

    /* renamed from: a */
    public static /* synthetic */ void m152525a() {
    }

    /* renamed from: b */
    public static /* synthetic */ void m152526b() {
    }

    @NotNull
    /* renamed from: o */
    public static final <E extends Throwable> E m152539o(@NotNull E e11) {
        return e11;
    }

    @InterfaceC36762y0
    @NotNull
    /* renamed from: r */
    public static final <E extends Throwable> E m152542r(@NotNull E e11) {
        return e11;
    }

    @Nullable
    /* renamed from: l */
    public static final Object m152536l(@NotNull Throwable th2, @NotNull InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        throw th2;
    }

    /* renamed from: m */
    public static final Object m152537m(Throwable th2, InterfaceC35446e<?> interfaceC35446e) throws Throwable {
        throw th2;
    }

    @NotNull
    /* renamed from: p */
    public static final <E extends Throwable> E m152540p(@NotNull E e11, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return e11;
    }
}
