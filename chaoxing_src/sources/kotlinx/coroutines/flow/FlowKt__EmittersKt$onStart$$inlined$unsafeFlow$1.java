package kotlinx.coroutines.flow;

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
import q50.InterfaceC39214p;

/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,113:1\n77#2:114\n78#2,7:116\n329#3:115\n*S KotlinDebug\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n77#1:115\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC39214p f136931a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36951e f136932b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", m135786f = "Emitters.kt", m135787i = {0, 0, 0}, m135788l = {117, 121}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$onStart_u24lambda_u241", "safeCollector"}, m135791s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 */
    public static final class C368831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C368831(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1(InterfaceC39214p interfaceC39214p, InterfaceC36951e interfaceC36951e) {
        this.f136931a = interfaceC39214p;
        this.f136932b = interfaceC36951e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r7.collect(r2, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368831 c368831;
        Throwable th2;
        SafeCollector safeCollector;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1<T> flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        InterfaceC36952f<? super T> interfaceC36952f2;
        if (interfaceC35446e instanceof C368831) {
            c368831 = (C368831) interfaceC35446e;
            int i11 = c368831.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368831.label = i11 - Integer.MIN_VALUE;
            } else {
                c368831 = new C368831(interfaceC35446e);
            }
        }
        Object obj = c368831.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368831.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            SafeCollector safeCollector2 = new SafeCollector(interfaceC36952f, c368831.getContext());
            try {
                InterfaceC39214p interfaceC39214p = this.f136931a;
                c368831.L$0 = this;
                c368831.L$1 = interfaceC36952f;
                c368831.L$2 = safeCollector2;
                c368831.label = 1;
                C35639c0.m144234e(6);
                Object objInvoke = interfaceC39214p.invoke(safeCollector2, c368831);
                C35639c0.m144234e(7);
                if (objInvoke != objM143544l) {
                    flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = this;
                    interfaceC36952f2 = interfaceC36952f;
                    safeCollector = safeCollector2;
                    safeCollector.releaseIntercepted();
                    InterfaceC36951e interfaceC36951e = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.f136932b;
                    c368831.L$0 = null;
                    c368831.L$1 = null;
                    c368831.L$2 = null;
                    c368831.label = 2;
                }
                return objM143544l;
            } catch (Throwable th3) {
                th2 = th3;
                safeCollector = safeCollector2;
                safeCollector.releaseIntercepted();
                throw th2;
            }
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return C35487h2.f133515a;
        }
        safeCollector = (SafeCollector) c368831.L$2;
        interfaceC36952f2 = (InterfaceC36952f) c368831.L$1;
        flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = (FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1) c368831.L$0;
        try {
            C35328a1.m140697n(obj);
            safeCollector.releaseIntercepted();
            InterfaceC36951e interfaceC36951e2 = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.f136932b;
            c368831.L$0 = null;
            c368831.L$1 = null;
            c368831.L$2 = null;
            c368831.label = 2;
        } catch (Throwable th4) {
            th2 = th4;
            safeCollector.releaseIntercepted();
            throw th2;
        }
    }
}
