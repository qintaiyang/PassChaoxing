package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39671g;
import p933rx.exceptions.MissingBackpressureException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorBufferWithSize<T> implements C39625e.b<List<T>, T> {

    /* renamed from: a */
    public final int f144174a;

    /* renamed from: b */
    public final int f144175b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferOverlap<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f144176f;

        /* renamed from: g */
        public final int f144177g;

        /* renamed from: h */
        public final int f144178h;

        /* renamed from: i */
        public long f144179i;

        /* renamed from: j */
        public final ArrayDeque<List<T>> f144180j = new ArrayDeque<>();

        /* renamed from: k */
        public final AtomicLong f144181k = new AtomicLong();

        /* renamed from: l */
        public long f144182l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class BufferOverlapProducer extends AtomicBoolean implements InterfaceC39671g {
            private static final long serialVersionUID = -4015894850868853147L;

            public BufferOverlapProducer() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                BufferOverlap bufferOverlap = BufferOverlap.this;
                if (!C39729a.m161744g(bufferOverlap.f144181k, j11, bufferOverlap.f144180j, bufferOverlap.f144176f) || j11 == 0) {
                    return;
                }
                if (get() || !compareAndSet(false, true)) {
                    bufferOverlap.m162244E(C39729a.m161740c(bufferOverlap.f144178h, j11));
                } else {
                    bufferOverlap.m162244E(C39729a.m161738a(C39729a.m161740c(bufferOverlap.f144178h, j11 - 1), bufferOverlap.f144177g));
                }
            }
        }

        /* renamed from: Q */
        public InterfaceC39671g m161638Q() {
            return new BufferOverlapProducer();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            long j11 = this.f144182l;
            if (j11 != 0) {
                if (j11 > this.f144181k.get()) {
                    this.f144176f.onError(new MissingBackpressureException("More produced than requested? " + j11));
                    return;
                }
                this.f144181k.addAndGet(-j11);
            }
            C39729a.m161741d(this.f144181k, this.f144180j, this.f144176f);
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144180j.clear();
            this.f144176f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11 = this.f144179i;
            if (j11 == 0) {
                this.f144180j.offer(new ArrayList(this.f144177g));
            }
            long j12 = j11 + 1;
            if (j12 == this.f144178h) {
                this.f144179i = 0L;
            } else {
                this.f144179i = j12;
            }
            Iterator<List<T>> it = this.f144180j.iterator();
            while (it.hasNext()) {
                it.next().add(t11);
            }
            List<T> listPeek = this.f144180j.peek();
            if (listPeek == null || listPeek.size() != this.f144177g) {
                return;
            }
            this.f144180j.poll();
            this.f144182l++;
            this.f144176f.onNext(listPeek);
        }

        public BufferOverlap(AbstractC39923l<? super List<T>> abstractC39923l, int i11, int i12) {
            this.f144176f = abstractC39923l;
            this.f144177g = i11;
            this.f144178h = i12;
            m162244E(0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferSkip<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f144183f;

        /* renamed from: g */
        public final int f144184g;

        /* renamed from: h */
        public final int f144185h;

        /* renamed from: i */
        public long f144186i;

        /* renamed from: j */
        public List<T> f144187j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class BufferSkipProducer extends AtomicBoolean implements InterfaceC39671g {
            private static final long serialVersionUID = 3428177408082367154L;

            public BufferSkipProducer() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j11);
                }
                if (j11 != 0) {
                    BufferSkip bufferSkip = BufferSkip.this;
                    if (get() || !compareAndSet(false, true)) {
                        bufferSkip.m162244E(C39729a.m161740c(j11, bufferSkip.f144185h));
                    } else {
                        bufferSkip.m162244E(C39729a.m161738a(C39729a.m161740c(j11, bufferSkip.f144184g), C39729a.m161740c(bufferSkip.f144185h - bufferSkip.f144184g, j11 - 1)));
                    }
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144187j = null;
            this.f144183f.onError(th2);
        }

        /* renamed from: Q */
        public InterfaceC39671g m161641Q() {
            return new BufferSkipProducer();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            List<T> list = this.f144187j;
            if (list != null) {
                this.f144187j = null;
                this.f144183f.onNext(list);
            }
            this.f144183f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            long j11 = this.f144186i;
            List arrayList = this.f144187j;
            if (j11 == 0) {
                arrayList = new ArrayList(this.f144184g);
                this.f144187j = arrayList;
            }
            long j12 = j11 + 1;
            if (j12 == this.f144185h) {
                this.f144186i = 0L;
            } else {
                this.f144186i = j12;
            }
            if (arrayList != null) {
                arrayList.add(t11);
                if (arrayList.size() == this.f144184g) {
                    this.f144187j = null;
                    this.f144183f.onNext(arrayList);
                }
            }
        }

        public BufferSkip(AbstractC39923l<? super List<T>> abstractC39923l, int i11, int i12) {
            this.f144183f = abstractC39923l;
            this.f144184g = i11;
            this.f144185h = i12;
            m162244E(0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorBufferWithSize$a */
    public static final class C39695a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super List<T>> f144188f;

        /* renamed from: g */
        public final int f144189g;

        /* renamed from: h */
        public List<T> f144190h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorBufferWithSize$a$a */
        public class a implements InterfaceC39671g {
            public a() {
            }

            @Override // p933rx.InterfaceC39671g
            public void request(long j11) {
                if (j11 < 0) {
                    throw new IllegalArgumentException("n >= required but it was " + j11);
                }
                if (j11 != 0) {
                    C39695a.this.m162244E(C39729a.m161740c(j11, C39695a.this.f144189g));
                }
            }
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            this.f144190h = null;
            this.f144188f.onError(th2);
        }

        /* renamed from: K */
        public InterfaceC39671g m161643K() {
            return new a();
        }

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            List<T> list = this.f144190h;
            if (list != null) {
                this.f144188f.onNext(list);
            }
            this.f144188f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            List arrayList = this.f144190h;
            if (arrayList == null) {
                arrayList = new ArrayList(this.f144189g);
                this.f144190h = arrayList;
            }
            arrayList.add(t11);
            if (arrayList.size() == this.f144189g) {
                this.f144190h = null;
                this.f144188f.onNext(arrayList);
            }
        }

        public C39695a(AbstractC39923l<? super List<T>> abstractC39923l, int i11) {
            this.f144188f = abstractC39923l;
            this.f144189g = i11;
            m162244E(0L);
        }
    }

    public OperatorBufferWithSize(int i11, int i12) {
        if (i11 > 0) {
            if (i12 > 0) {
                this.f144174a = i11;
                this.f144175b = i12;
                return;
            }
            throw new IllegalArgumentException("skip must be greater than 0");
        }
        throw new IllegalArgumentException("count must be greater than 0");
    }

    @Override // p933rx.functions.InterfaceC39659o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC39923l<? super T> abstractC39923lM161635f = m161635f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC39923lM161635f;
    }

    /* renamed from: f */
    public AbstractC39923l<? super T> m161635f(AbstractC39923l<? super List<T>> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = this.f144175b;
        int i12 = this.f144174a;
        if (i11 == i12) {
            C39695a c39695a = new C39695a(abstractC39923l, i12);
            abstractC39923l.m162245l(c39695a);
            abstractC39923l.setProducer(c39695a.m161643K());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c39695a;
        }
        if (i11 > i12) {
            BufferSkip bufferSkip = new BufferSkip(abstractC39923l, i12, i11);
            abstractC39923l.m162245l(bufferSkip);
            abstractC39923l.setProducer(bufferSkip.m161641Q());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bufferSkip;
        }
        BufferOverlap bufferOverlap = new BufferOverlap(abstractC39923l, i12, i11);
        abstractC39923l.m162245l(bufferOverlap);
        abstractC39923l.setProducer(bufferOverlap.m161638Q());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bufferOverlap;
    }
}
