package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39215q;

/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,113:1\n106#2,7:114\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1<R> implements InterfaceC36951e<R> {

    /* renamed from: a */
    public final /* synthetic */ Object f137026a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36951e f137027b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC39215q f137028c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1$collect$1\n*L\n1#1,113:1\n*E\n"})
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", m135786f = "Transform.kt", m135787i = {0, 0, 0}, m135788l = {115, 116}, m135789m = C33666o.f128687U, m135790n = {"this", "$this$runningFold_u24lambda_u249", "accumulator"}, m135791s = {"L$0", "L$1", "L$2"})
    /* renamed from: kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1$1 */
    public static final class C369211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C369211(InterfaceC35446e interfaceC35446e) {
            super(interfaceC35446e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    public FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1(Object obj, InterfaceC36951e interfaceC36951e, InterfaceC39215q interfaceC39215q) {
        this.f137026a = obj;
        this.f137027b = interfaceC36951e;
        this.f137028c = interfaceC39215q;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r8.collect(r5, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@NotNull InterfaceC36952f<? super R> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C369211 c369211;
        FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1<R> flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1;
        InterfaceC36952f<? super R> interfaceC36952f2;
        Ref.ObjectRef objectRef;
        if (interfaceC35446e instanceof C369211) {
            c369211 = (C369211) interfaceC35446e;
            int i11 = c369211.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c369211.label = i11 - Integer.MIN_VALUE;
            } else {
                c369211 = new C369211(interfaceC35446e);
            }
        }
        Object obj = c369211.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c369211.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            ?? r22 = this.f137026a;
            objectRef2.element = r22;
            c369211.L$0 = this;
            c369211.L$1 = interfaceC36952f;
            c369211.L$2 = objectRef2;
            c369211.label = 1;
            if (interfaceC36952f.emit(r22, c369211) != objM143544l) {
                flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = this;
                interfaceC36952f2 = interfaceC36952f;
                objectRef = objectRef2;
            }
            return objM143544l;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C35328a1.m140697n(obj);
            return C35487h2.f133515a;
        }
        objectRef = (Ref.ObjectRef) c369211.L$2;
        interfaceC36952f2 = (InterfaceC36952f) c369211.L$1;
        flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1 = (FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1) c369211.L$0;
        C35328a1.m140697n(obj);
        InterfaceC36951e interfaceC36951e = flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f137027b;
        FlowKt__TransformKt$runningFold$1$1 flowKt__TransformKt$runningFold$1$1 = new FlowKt__TransformKt$runningFold$1$1(objectRef, flowKt__TransformKt$runningFold$$inlined$unsafeFlow$1.f137028c, interfaceC36952f2);
        c369211.L$0 = null;
        c369211.L$1 = null;
        c369211.L$2 = null;
        c369211.label = 2;
    }
}
