package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeRange implements C6842e.a<Integer> {

    /* renamed from: a */
    public final int f20944a;

    /* renamed from: b */
    public final int f20945b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class RangeProducer extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = 4114392207069098388L;
        private final AbstractC7140l<? super Integer> childSubscriber;
        private long currentIndex;
        private final int endOfRange;

        public void fastPath() {
            long j9 = this.endOfRange + 1;
            AbstractC7140l<? super Integer> abstractC7140l = this.childSubscriber;
            for (long j10 = this.currentIndex; j10 != j9; j10++) {
                if (abstractC7140l.isUnsubscribed()) {
                    return;
                }
                abstractC7140l.onNext(Integer.valueOf((int) j10));
            }
            if (abstractC7140l.isUnsubscribed()) {
                return;
            }
            abstractC7140l.onCompleted();
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        
            r12.currentIndex = r4;
            r13 = addAndGet(-r9);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j9) {
            long j10 = this.endOfRange + 1;
            long j11 = this.currentIndex;
            AbstractC7140l<? super Integer> abstractC7140l = this.childSubscriber;
            do {
                long j12 = 0;
                while (true) {
                    if (j12 == j9 || j11 == j10) {
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        if (j11 == j10) {
                            abstractC7140l.onCompleted();
                            return;
                        } else {
                            j9 = get();
                            if (j9 == j12) {
                                break;
                            }
                        }
                    } else {
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        abstractC7140l.onNext(Integer.valueOf((int) j11));
                        j11++;
                        j12++;
                    }
                }
            } while (j9 != 0);
        }

        public RangeProducer(AbstractC7140l<? super Integer> abstractC7140l, int i9, int i10) {
            this.childSubscriber = abstractC7140l;
            this.currentIndex = i9;
            this.endOfRange = i10;
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (get() != Long.MAX_VALUE) {
                if (j9 == Long.MAX_VALUE && compareAndSet(0L, Long.MAX_VALUE)) {
                    fastPath();
                } else if (j9 > 0 && C6946a.m23293b(this, j9) == 0) {
                    slowPath(j9);
                }
            }
        }
    }

    public OnSubscribeRange(int i9, int i10) {
        this.f20944a = i9;
        this.f20945b = i10;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23186f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23186f(AbstractC7140l<? super Integer> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC7140l.setProducer(new RangeProducer(abstractC7140l, this.f20944a, this.f20945b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
