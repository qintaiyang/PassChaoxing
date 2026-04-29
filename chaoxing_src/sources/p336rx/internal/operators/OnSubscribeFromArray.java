package p336rx.internal.operators;

import android.R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeFromArray<T> implements C6842e.a<T> {

    /* renamed from: a */
    public final T[] f20908a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class FromArrayProducer<T> extends AtomicLong implements InterfaceC6888g {
        private static final long serialVersionUID = 3534218984725836979L;
        final T[] array;
        final AbstractC7140l<? super T> child;
        int index;

        public void fastPath() {
            AbstractC7140l<? super T> abstractC7140l = this.child;
            for (R.bool boolVar : this.array) {
                if (abstractC7140l.isUnsubscribed()) {
                    return;
                }
                abstractC7140l.onNext(boolVar);
            }
            if (abstractC7140l.isUnsubscribed()) {
                return;
            }
            abstractC7140l.onCompleted();
        }

        @Override // p336rx.InterfaceC6888g
        public void request(long j9) {
            if (j9 < 0) {
                throw new IllegalArgumentException("n >= 0 required but it was " + j9);
            }
            if (j9 == Long.MAX_VALUE) {
                if (C6946a.m23293b(this, j9) == 0) {
                    fastPath();
                }
            } else {
                if (j9 == 0 || C6946a.m23293b(this, j9) != 0) {
                    return;
                }
                slowPath(j9);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
        
            r10.index = r3;
            r11 = addAndGet(r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void slowPath(long j9) {
            AbstractC7140l<? super T> abstractC7140l = this.child;
            T[] tArr = this.array;
            int length = tArr.length;
            int i9 = this.index;
            do {
                long j10 = 0;
                while (true) {
                    if (j9 == 0 || i9 == length) {
                        j9 = get() + j10;
                        if (j9 == 0) {
                            break;
                        }
                    } else {
                        if (abstractC7140l.isUnsubscribed()) {
                            return;
                        }
                        abstractC7140l.onNext(tArr[i9]);
                        i9++;
                        if (i9 == length) {
                            if (abstractC7140l.isUnsubscribed()) {
                                return;
                            }
                            abstractC7140l.onCompleted();
                            return;
                        }
                        j9--;
                        j10--;
                    }
                }
            } while (j9 != 0);
        }

        public FromArrayProducer(AbstractC7140l<? super T> abstractC7140l, T[] tArr) {
            this.child = abstractC7140l;
            this.array = tArr;
        }
    }

    public OnSubscribeFromArray(T[] tArr) {
        this.f20908a = tArr;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23179f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23179f(AbstractC7140l<? super T> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        abstractC7140l.setProducer(new FromArrayProducer(abstractC7140l, this.f20908a));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
