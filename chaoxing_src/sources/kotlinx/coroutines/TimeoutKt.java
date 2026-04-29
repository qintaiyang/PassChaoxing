package kotlinx.coroutines;

import f70.C32988b;
import h50.C33548f;
import kotlin.C35328a1;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import kotlin.time.C36723h;
import kotlin.time.C36725j;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class TimeoutKt {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final TimeoutCancellationException m151078a(long j11, @NotNull InterfaceC37230w0 interfaceC37230w0, @NotNull InterfaceC36798c2 interfaceC36798c2) {
        String strM153185g;
        InterfaceC37234x0 interfaceC37234x0 = interfaceC37230w0 instanceof InterfaceC37234x0 ? (InterfaceC37234x0) interfaceC37230w0 : null;
        if (interfaceC37234x0 != null) {
            C36723h.a aVar = C36723h.f136619b;
            strM153185g = interfaceC37234x0.m153185g(C36725j.m150778x(j11, DurationUnit.MILLISECONDS));
            if (strM153185g == null) {
                strM153185g = "Timed out waiting for " + j11 + " ms";
            }
        }
        return new TimeoutCancellationException(strM153185g, interfaceC36798c2);
    }

    /* renamed from: b */
    public static final <U, T extends U> Object m151079b(RunnableC37093k3<U, ? super T> runnableC37093k3, InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p) {
        C36859f2.m151784y(runnableC37093k3, DelayKt.m151020d(runnableC37093k3.uCont.getContext()).invokeOnTimeout(runnableC37093k3.time, runnableC37093k3, runnableC37093k3.getContext()));
        return C32988b.m134066f(runnableC37093k3, runnableC37093k3, interfaceC39214p);
    }

    @Nullable
    /* renamed from: c */
    public static final <T> Object m151080c(long j11, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        if (j11 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objM151079b = m151079b(new RunnableC37093k3(j11, interfaceC35446e), interfaceC39214p);
        if (objM151079b == C35460b.m143544l()) {
            C33548f.m135800c(interfaceC35446e);
        }
        return objM151079b;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.k3] */
    @Nullable
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m151082e(long j11, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) throws Throwable {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) interfaceC35446e;
            int i11 = timeoutKt$withTimeoutOrNull$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i11 - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(interfaceC35446e);
            }
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = timeoutKt$withTimeoutOrNull$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            if (j11 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.L$0 = interfaceC39214p;
                timeoutKt$withTimeoutOrNull$1.L$1 = objectRef2;
                timeoutKt$withTimeoutOrNull$1.J$0 = j11;
                timeoutKt$withTimeoutOrNull$1.label = 1;
                ?? r22 = (T) new RunnableC37093k3(j11, timeoutKt$withTimeoutOrNull$1);
                objectRef2.element = r22;
                Object objM151079b = m151079b(r22, interfaceC39214p);
                if (objM151079b == C35460b.m143544l()) {
                    C33548f.m135800c(timeoutKt$withTimeoutOrNull$1);
                }
                return objM151079b == objM143544l ? objM143544l : objM151079b;
            } catch (TimeoutCancellationException e11) {
                e = e11;
                objectRef = objectRef2;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
            try {
                C35328a1.m140697n(obj);
                return obj;
            } catch (TimeoutCancellationException e12) {
                e = e12;
            }
        }
        if (e.coroutine == objectRef.element) {
            return null;
        }
        throw e;
    }

    @Nullable
    /* renamed from: d */
    public static final <T> Object m151081d(long j11, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m151080c(DelayKt.m151021e(j11), interfaceC39214p, interfaceC35446e);
    }

    @Nullable
    /* renamed from: f */
    public static final <T> Object m151083f(long j11, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super T>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return m151082e(DelayKt.m151021e(j11), interfaceC39214p, interfaceC35446e);
    }
}
