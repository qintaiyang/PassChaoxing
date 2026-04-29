package kotlinx.coroutines.flow;

import com.fanzhou.document.SpeechInfo;
import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p501d1.InterfaceC32369r;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,113:1\n147#2,13:114\n160#2,6:128\n329#3:127\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n159#1:127\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC36951e f136927a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC39215q f136928b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", m135786f = "Emitters.kt", m135787i = {0, 0, 1, 2}, m135788l = {115, 122, InterfaceC32369r.f125233q0}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$onCompletion_u24lambda_u242", "e", SpeechInfo.SCORE}, m135791s = {"L$0", "L$1", "L$0", "L$0"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1$1 */
    public static final class C368811 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C368811(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1(InterfaceC36951e interfaceC36951e, InterfaceC39215q interfaceC39215q) {
        this.f136927a = interfaceC36951e;
        this.f136928b = interfaceC39215q;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368811 c368811;
        FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1<T> flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1;
        C36994x c36994x;
        InterfaceC39215q interfaceC39215q;
        SafeCollector safeCollector;
        Throwable th2;
        SafeCollector safeCollector2;
        Object objInvoke;
        if (interfaceC35446e instanceof C368811) {
            c368811 = (C368811) interfaceC35446e;
            int i11 = c368811.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368811.label = i11 - Integer.MIN_VALUE;
            } else {
                c368811 = new C368811(interfaceC35446e);
            }
        }
        Object obj = c368811.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368811.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            try {
                InterfaceC36951e interfaceC36951e = this.f136927a;
                c368811.L$0 = this;
                c368811.L$1 = interfaceC36952f;
                c368811.label = 1;
                if (interfaceC36951e.collect(interfaceC36952f, c368811) != objM143544l) {
                    flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                    safeCollector = new SafeCollector(interfaceC36952f, c368811.getContext());
                    InterfaceC39215q interfaceC39215q2 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f136928b;
                    c368811.L$0 = safeCollector;
                    c368811.L$1 = null;
                    c368811.label = 3;
                    C35639c0.m144234e(6);
                    objInvoke = interfaceC39215q2.invoke(safeCollector, null, c368811);
                    C35639c0.m144234e(7);
                    if (objInvoke != objM143544l) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = this;
                c36994x = new C36994x(th);
                interfaceC39215q = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f136928b;
                c368811.L$0 = th;
                c368811.L$1 = null;
                c368811.label = 2;
                if (FlowKt__EmittersKt.m151848c(c36994x, interfaceC39215q, th, c368811) != objM143544l) {
                }
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                Throwable th4 = (Throwable) c368811.L$0;
                C35328a1.m140697n(obj);
                throw th4;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector2 = (SafeCollector) c368811.L$0;
            try {
                C35328a1.m140697n(obj);
                safeCollector2.releaseIntercepted();
                return C35487h2.f133515a;
            } catch (Throwable th5) {
                th2 = th5;
                safeCollector2.releaseIntercepted();
                throw th2;
            }
        }
        interfaceC36952f = (InterfaceC36952f) c368811.L$1;
        flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1) c368811.L$0;
        try {
            C35328a1.m140697n(obj);
            safeCollector = new SafeCollector(interfaceC36952f, c368811.getContext());
            try {
                InterfaceC39215q interfaceC39215q22 = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f136928b;
                c368811.L$0 = safeCollector;
                c368811.L$1 = null;
                c368811.label = 3;
                C35639c0.m144234e(6);
                objInvoke = interfaceC39215q22.invoke(safeCollector, null, c368811);
                C35639c0.m144234e(7);
                if (objInvoke != objM143544l) {
                    safeCollector2 = safeCollector;
                    safeCollector2.releaseIntercepted();
                    return C35487h2.f133515a;
                }
            } catch (Throwable th6) {
                th2 = th6;
                safeCollector2 = safeCollector;
                safeCollector2.releaseIntercepted();
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            c36994x = new C36994x(th);
            interfaceC39215q = flowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1.f136928b;
            c368811.L$0 = th;
            c368811.L$1 = null;
            c368811.label = 2;
            if (FlowKt__EmittersKt.m151848c(c36994x, interfaceC39215q, th, c368811) != objM143544l) {
                return objM143544l;
            }
            throw th;
        }
        return objM143544l;
    }
}
