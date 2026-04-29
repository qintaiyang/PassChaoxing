package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6888g;
import p336rx.exceptions.MissingBackpressureException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OperatorBufferWithSize<T> implements C6842e.b<List<T>, T> {

    /* renamed from: a */
    public final int f20950a;

    /* renamed from: b */
    public final int f20951b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferOverlap<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f20952f;

        /* renamed from: g */
        public final int f20953g;

        /* renamed from: h */
        public final int f20954h;

        /* renamed from: i */
        public long f20955i;

        /* renamed from: j */
        public final ArrayDeque<List<T>> f20956j = new ArrayDeque<>();

        /* renamed from: k */
        public final AtomicLong f20957k = new AtomicLong();

        /* renamed from: l */
        public long f20958l;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class BufferOverlapProducer extends AtomicBoolean implements InterfaceC6888g {
            private static final long serialVersionUID = -4015894850868853147L;

            public BufferOverlapProducer() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                BufferOverlap bufferOverlap = BufferOverlap.this;
                if (!C6946a.m23298g(bufferOverlap.f20957k, j9, bufferOverlap.f20956j, bufferOverlap.f20952f) || j9 == 0) {
                    return;
                }
                if (get() || !compareAndSet(false, true)) {
                    bufferOverlap.m23798E(C6946a.m23294c(bufferOverlap.f20954h, j9));
                } else {
                    bufferOverlap.m23798E(C6946a.m23292a(C6946a.m23294c(bufferOverlap.f20954h, j9 - 1), bufferOverlap.f20953g));
                }
            }
        }

        /* renamed from: Q */
        public InterfaceC6888g m23192Q() {
            return new BufferOverlapProducer();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            long j9 = this.f20958l;
            if (j9 != 0) {
                if (j9 > this.f20957k.get()) {
                    this.f20952f.onError(new MissingBackpressureException("More produced than requested? " + j9));
                    return;
                }
                this.f20957k.addAndGet(-j9);
            }
            C6946a.m23295d(this.f20957k, this.f20956j, this.f20952f);
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20956j.clear();
            this.f20952f.onError(th);
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9 = this.f20955i;
            if (j9 == 0) {
                this.f20956j.offer(new ArrayList(this.f20953g));
            }
            long j10 = j9 + 1;
            if (j10 == this.f20954h) {
                this.f20955i = 0L;
            } else {
                this.f20955i = j10;
            }
            Iterator<List<T>> it = this.f20956j.iterator();
            while (it.hasNext()) {
                it.next().add(t9);
            }
            List<T> listPeek = this.f20956j.peek();
            if (listPeek == null || listPeek.size() != this.f20953g) {
                return;
            }
            this.f20956j.poll();
            this.f20958l++;
            this.f20952f.onNext(listPeek);
        }

        public BufferOverlap(AbstractC7140l<? super List<T>> abstractC7140l, int i9, int i10) {
            this.f20952f = abstractC7140l;
            this.f20953g = i9;
            this.f20954h = i10;
            m23798E(0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class BufferSkip<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f20959f;

        /* renamed from: g */
        public final int f20960g;

        /* renamed from: h */
        public final int f20961h;

        /* renamed from: i */
        public long f20962i;

        /* renamed from: j */
        public List<T> f20963j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public final class BufferSkipProducer extends AtomicBoolean implements InterfaceC6888g {
            private static final long serialVersionUID = 3428177408082367154L;

            public BufferSkipProducer() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= 0 required but it was " + j9);
                }
                if (j9 != 0) {
                    BufferSkip bufferSkip = BufferSkip.this;
                    if (get() || !compareAndSet(false, true)) {
                        bufferSkip.m23798E(C6946a.m23294c(j9, bufferSkip.f20961h));
                    } else {
                        bufferSkip.m23798E(C6946a.m23292a(C6946a.m23294c(j9, bufferSkip.f20960g), C6946a.m23294c(bufferSkip.f20961h - bufferSkip.f20960g, j9 - 1)));
                    }
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20963j = null;
            this.f20959f.onError(th);
        }

        /* renamed from: Q */
        public InterfaceC6888g m23195Q() {
            return new BufferSkipProducer();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            List<T> list = this.f20963j;
            if (list != null) {
                this.f20963j = null;
                this.f20959f.onNext(list);
            }
            this.f20959f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            long j9 = this.f20962i;
            List arrayList = this.f20963j;
            if (j9 == 0) {
                arrayList = new ArrayList(this.f20960g);
                this.f20963j = arrayList;
            }
            long j10 = j9 + 1;
            if (j10 == this.f20961h) {
                this.f20962i = 0L;
            } else {
                this.f20962i = j10;
            }
            if (arrayList != null) {
                arrayList.add(t9);
                if (arrayList.size() == this.f20960g) {
                    this.f20963j = null;
                    this.f20959f.onNext(arrayList);
                }
            }
        }

        public BufferSkip(AbstractC7140l<? super List<T>> abstractC7140l, int i9, int i10) {
            this.f20959f = abstractC7140l;
            this.f20960g = i9;
            this.f20961h = i10;
            m23798E(0L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.OperatorBufferWithSize$a */
    public static final class C6912a<T> extends AbstractC7140l<T> {

        /* renamed from: f */
        public final AbstractC7140l<? super List<T>> f20964f;

        /* renamed from: g */
        public final int f20965g;

        /* renamed from: h */
        public List<T> f20966h;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OperatorBufferWithSize$a$a */
        public class a implements InterfaceC6888g {
            public a() {
            }

            @Override // p336rx.InterfaceC6888g
            public void request(long j9) {
                if (j9 < 0) {
                    throw new IllegalArgumentException("n >= required but it was " + j9);
                }
                if (j9 != 0) {
                    C6912a.this.m23798E(C6946a.m23294c(j9, C6912a.this.f20965g));
                }
            }
        }

        @Override // p336rx.InterfaceC6848f
        public void onError(Throwable th) {
            this.f20966h = null;
            this.f20964f.onError(th);
        }

        /* renamed from: K */
        public InterfaceC6888g m23197K() {
            return new a();
        }

        @Override // p336rx.InterfaceC6848f
        public void onCompleted() {
            List<T> list = this.f20966h;
            if (list != null) {
                this.f20964f.onNext(list);
            }
            this.f20964f.onCompleted();
        }

        @Override // p336rx.InterfaceC6848f
        public void onNext(T t9) {
            List arrayList = this.f20966h;
            if (arrayList == null) {
                arrayList = new ArrayList(this.f20965g);
                this.f20966h = arrayList;
            }
            arrayList.add(t9);
            if (arrayList.size() == this.f20965g) {
                this.f20966h = null;
                this.f20964f.onNext(arrayList);
            }
        }

        public C6912a(AbstractC7140l<? super List<T>> abstractC7140l, int i9) {
            this.f20964f = abstractC7140l;
            this.f20965g = i9;
            m23798E(0L);
        }
    }

    public OperatorBufferWithSize(int i9, int i10) {
        if (i9 > 0) {
            if (i10 > 0) {
                this.f20950a = i9;
                this.f20951b = i10;
                return;
            }
            throw new IllegalArgumentException("skip must be greater than 0");
        }
        throw new IllegalArgumentException("count must be greater than 0");
    }

    @Override // p336rx.functions.InterfaceC6876o
    public /* bridge */ /* synthetic */ Object call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        AbstractC7140l<? super T> abstractC7140lM23189f = m23189f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return abstractC7140lM23189f;
    }

    /* renamed from: f */
    public AbstractC7140l<? super T> m23189f(AbstractC7140l<? super List<T>> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        int i9 = this.f20951b;
        int i10 = this.f20950a;
        if (i9 == i10) {
            C6912a c6912a = new C6912a(abstractC7140l, i10);
            abstractC7140l.m23799l(c6912a);
            abstractC7140l.setProducer(c6912a.m23197K());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c6912a;
        }
        if (i9 > i10) {
            BufferSkip bufferSkip = new BufferSkip(abstractC7140l, i10, i9);
            abstractC7140l.m23799l(bufferSkip);
            abstractC7140l.setProducer(bufferSkip.m23195Q());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bufferSkip;
        }
        BufferOverlap bufferOverlap = new BufferOverlap(abstractC7140l, i10, i9);
        abstractC7140l.m23799l(bufferOverlap);
        abstractC7140l.setProducer(bufferOverlap.m23192Q());
        NBSRunnableInstrumentation.sufRunMethod(this);
        return bufferOverlap;
    }
}
