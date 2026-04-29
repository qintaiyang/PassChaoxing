package kotlinx.coroutines.flow;

import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.C36976l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class DistinctFlowImpl<T> implements InterfaceC36951e<T> {

    /* renamed from: a */
    @NotNull
    public final InterfaceC36951e<T> f136897a;

    /* renamed from: b */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC39210l<T, Object> f136898b;

    /* renamed from: c */
    @InterfaceC38922g
    @NotNull
    public final InterfaceC39214p<Object, Object, Boolean> f136899c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2 */
    public static final class C368632<T> implements InterfaceC36952f {

        /* renamed from: a */
        public final /* synthetic */ DistinctFlowImpl<T> f136900a;

        /* renamed from: b */
        public final /* synthetic */ Ref.ObjectRef<Object> f136901b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC36952f<T> f136902c;

        /* JADX WARN: Multi-variable type inference failed */
        public C368632(DistinctFlowImpl<T> distinctFlowImpl, Ref.ObjectRef<Object> objectRef, InterfaceC36952f<? super T> interfaceC36952f) {
            this.f136900a = distinctFlowImpl;
            this.f136901b = objectRef;
            this.f136902c = interfaceC36952f;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.InterfaceC36952f
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t11, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
            DistinctFlowImpl$collect$2$emit$1 distinctFlowImpl$collect$2$emit$1;
            if (interfaceC35446e instanceof DistinctFlowImpl$collect$2$emit$1) {
                distinctFlowImpl$collect$2$emit$1 = (DistinctFlowImpl$collect$2$emit$1) interfaceC35446e;
                int i11 = distinctFlowImpl$collect$2$emit$1.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    distinctFlowImpl$collect$2$emit$1.label = i11 - Integer.MIN_VALUE;
                } else {
                    distinctFlowImpl$collect$2$emit$1 = new DistinctFlowImpl$collect$2$emit$1(this, interfaceC35446e);
                }
            }
            Object obj = distinctFlowImpl$collect$2$emit$1.result;
            Object objM143544l = C35460b.m143544l();
            int i12 = distinctFlowImpl$collect$2$emit$1.label;
            if (i12 == 0) {
                C35328a1.m140697n(obj);
                T t12 = (T) this.f136900a.f136898b.invoke(t11);
                Object obj2 = this.f136901b.element;
                if (obj2 != C36976l.f137128a && this.f136900a.f136899c.invoke(obj2, t12).booleanValue()) {
                    return C35487h2.f133515a;
                }
                this.f136901b.element = t12;
                InterfaceC36952f<T> interfaceC36952f = this.f136902c;
                distinctFlowImpl$collect$2$emit$1.label = 1;
                if (interfaceC36952f.emit(t11, distinctFlowImpl$collect$2$emit$1) == objM143544l) {
                    return objM143544l;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
            }
            return C35487h2.f133515a;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (T) C36976l.f137128a;
        Object objCollect = this.f136897a.collect(new C368632(this, objectRef, interfaceC36952f), interfaceC35446e);
        return objCollect == C35460b.m143544l() ? objCollect : C35487h2.f133515a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DistinctFlowImpl(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC39210l<? super T, ? extends Object> interfaceC39210l, @NotNull InterfaceC39214p<Object, Object, Boolean> interfaceC39214p) {
        this.f136897a = interfaceC36951e;
        this.f136898b = interfaceC39210l;
        this.f136899c = interfaceC39214p;
    }
}
