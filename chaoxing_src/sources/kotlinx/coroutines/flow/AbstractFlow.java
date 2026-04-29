package kotlinx.coroutines.flow;

import h50.InterfaceC33546d;
import hk.C33666o;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.InterfaceC37170s1;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC37170s1
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractFlow<T> implements InterfaceC36951e<T>, InterfaceC36947a<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC33546d(m135785c = "kotlinx.coroutines.flow.AbstractFlow", m135786f = "Flow.kt", m135787i = {0}, m135788l = {230}, m135789m = C33666o.f128687U, m135790n = {"safeCollector"}, m135791s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.AbstractFlow$collect$1 */
    public static final class C368611 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ AbstractFlow<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C368611(AbstractFlow<T> abstractFlow, InterfaceC35446e<? super C368611> interfaceC35446e) {
            super(interfaceC35446e);
            this.this$0 = abstractFlow;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.collect(null, this);
        }
    }

    @Nullable
    /* renamed from: d */
    public abstract Object mo151788d(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        C368611 c368611;
        Throwable th2;
        SafeCollector safeCollector;
        if (interfaceC35446e instanceof C368611) {
            c368611 = (C368611) interfaceC35446e;
            int i11 = c368611.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c368611.label = i11 - Integer.MIN_VALUE;
            } else {
                c368611 = new C368611(this, interfaceC35446e);
            }
        }
        Object obj = c368611.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = c368611.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            safeCollector = (SafeCollector) c368611.L$0;
            try {
                C35328a1.m140697n(obj);
                safeCollector.releaseIntercepted();
                return C35487h2.f133515a;
            } catch (Throwable th3) {
                th2 = th3;
                safeCollector.releaseIntercepted();
                throw th2;
            }
        }
        C35328a1.m140697n(obj);
        SafeCollector safeCollector2 = new SafeCollector(interfaceC36952f, c368611.getContext());
        try {
            c368611.L$0 = safeCollector2;
            c368611.label = 1;
            if (mo151788d(safeCollector2, c368611) == objM143544l) {
                return objM143544l;
            }
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            return C35487h2.f133515a;
        } catch (Throwable th4) {
            th2 = th4;
            safeCollector = safeCollector2;
            safeCollector.releaseIntercepted();
            throw th2;
        }
    }
}
