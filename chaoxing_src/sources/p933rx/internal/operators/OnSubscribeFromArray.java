package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p001a0.AbstractC0000a;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFromArray<T> implements C39625e.a<T> {

    /* renamed from: a */
    public final T[] f144132a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FromArrayProducer<T> extends AtomicLong implements InterfaceC39671g {
        private static final long serialVersionUID = 3534218984725836979L;
        final T[] array;
        final AbstractC39923l<? super T> child;
        int index;

        public void fastPath() {
            AbstractC39923l<? super T> abstractC39923l = this.child;
            for (AbstractC0000a.b bVar : this.array) {
                if (abstractC39923l.isUnsubscribed()) {
                    return;
                }
                abstractC39923l.onNext(bVar);
            }
            if (abstractC39923l.isUnsubscribed()) {
                return;
            }
            abstractC39923l.onCompleted();
        }

        @Override // p933rx.InterfaceC39671g
        public void request(long j11) {
            if (j11 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j11);
            }
            if (j11 == Long.MAX_VALUE) {
                if (C39729a.m161739b(this, j11) == 0) {
                    fastPath();
                }
            } else {
                if (j11 == 0 || C39729a.m161739b(this, j11) != 0) {
                    return;
                }
                slowPath(j11);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        
            r10.index = r3;
            r11 = addAndGet(r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j11) {
            AbstractC39923l<? super T> abstractC39923l = this.child;
            T[] tArr = this.array;
            int length = tArr.length;
            int i11 = this.index;
            do {
                long j12 = 0;
                while (true) {
                    if (j11 == 0 || i11 == length) {
                        j11 = get() + j12;
                        if (j11 == 0) {
                            break;
                        }
                    } else {
                        if (abstractC39923l.isUnsubscribed()) {
                            return;
                        }
                        abstractC39923l.onNext(tArr[i11]);
                        i11++;
                        if (i11 == length) {
                            if (abstractC39923l.isUnsubscribed()) {
                                return;
                            }
                            abstractC39923l.onCompleted();
                            return;
                        }
                        j11--;
                        j12--;
                    }
                }
            } while (j11 != 0);
        }

        public FromArrayProducer(AbstractC39923l<? super T> abstractC39923l, T[] tArr) {
            this.child = abstractC39923l;
            this.array = tArr;
        }
    }

    public OnSubscribeFromArray(T[] tArr) {
        this.f144132a = tArr;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161625f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161625f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC39923l.setProducer(new FromArrayProducer(abstractC39923l, this.f144132a));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
