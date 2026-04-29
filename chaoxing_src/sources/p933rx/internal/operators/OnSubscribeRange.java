package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeRange implements C39625e.a<Integer> {

    /* renamed from: a */
    public final int f144168a;

    /* renamed from: b */
    public final int f144169b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeProducer extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = 4114392207069098388L;
        private final AbstractC39923l<? super Integer> childSubscriber;
        private long currentIndex;
        private final int endOfRange;

        public void fastPath() {
            long j11 = this.endOfRange + 1;
            AbstractC39923l<? super Integer> abstractC39923l = this.childSubscriber;
            for (long j12 = this.currentIndex; j12 != j11; j12++) {
                if (abstractC39923l.isUnsubscribed()) {
                    return;
                }
                abstractC39923l.onNext(Integer.valueOf((int) j12));
            }
            if (abstractC39923l.isUnsubscribed()) {
                return;
            }
            abstractC39923l.onCompleted();
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        
            r12.currentIndex = r4;
            r13 = addAndGet(-r9);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            long j12 = this.endOfRange + 1;
            long j13 = this.currentIndex;
            AbstractC39923l<? super Integer> abstractC39923l = this.childSubscriber;
            do {
                long j14 = 0;
                while (true) {
                    if (j14 == j11 || j13 == j12) {
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        if (j13 == j12) {
                            abstractC39923l.onCompleted();
                            return;
                        } else {
                            j11 = get();
                            if (j11 == j14) {
                                break;
                            }
                        }
                    } else {
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        abstractC39923l.onNext(Integer.valueOf((int) j13));
                        j13++;
                        j14++;
                    }
                }
            } while (j11 != 0);
        }

        public RangeProducer(AbstractC39923l<? super Integer> abstractC39923l, int i11, int i12) {
            this.childSubscriber = abstractC39923l;
            this.currentIndex = i11;
            this.endOfRange = i12;
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (get() != Long.MAX_VALUE) {
                if (j11 == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                    fastPath();
                } else if (j11 > 0 && C39729a.m161739b(this, j11) == 0) {
                    slowPath(j11);
                }
            }
        }
    }

    public OnSubscribeRange(int i11, int i12) {
        this.f144168a = i11;
        this.f144169b = i12;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161632f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161632f(AbstractC39923l<? super Integer> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC39923l.setProducer(new RangeProducer(abstractC39923l, this.f144168a, this.f144169b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
