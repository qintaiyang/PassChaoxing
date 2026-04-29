package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5820g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.C7166d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeJoin<TLeft, TRight, TLeftDuration, TRightDuration, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<TLeft> f20930a;

    /* renamed from: b */
    public final C6842e<TRight> f20931b;

    /* renamed from: c */
    public final InterfaceC6876o<TLeft, C6842e<TLeftDuration>> f20932c;

    /* renamed from: d */
    public final InterfaceC6876o<TRight, C6842e<TRightDuration>> f20933d;

    /* renamed from: e */
    public final InterfaceC6877p<TLeft, TRight, R> f20934e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ResultSink extends HashMap<Integer, TLeft> {
        private static final long serialVersionUID = 3491669543549085380L;
        boolean leftDone;
        int leftId;
        boolean rightDone;
        int rightId;
        final AbstractC7140l<? super R> subscriber;
        final C7164b group = new C7164b();
        final Map<Integer, TRight> rightMap = new HashMap();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$a */
        public final class C6909a extends AbstractC7140l<TLeft> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$a$a */
            public final class a extends AbstractC7140l<TLeftDuration> {

                /* renamed from: f */
                public final int f20936f;

                /* renamed from: g */
                public boolean f20937g = true;

                public a(int i9) {
                    this.f20936f = i9;
                }

                @Override // p336rx.InterfaceC6848f
                public void onCompleted() {
                    if (this.f20937g) {
                        this.f20937g = false;
                        C6909a.this.m23184J(this.f20936f, this);
                    }
                }

                @Override // p336rx.InterfaceC6848f
                public void onError(Throwable th) {
                    C6909a.this.onError(th);
                }

                @Override // p336rx.InterfaceC6848f
                public void onNext(TLeftDuration tleftduration) {
                    onCompleted();
                }
            }

            public C6909a() {
            }

            /* renamed from: J */
            public void m23184J(int i9, InterfaceC7141m interfaceC7141m) {
                boolean z9;
                synchronized (ResultSink.this) {
                    try {
                        z9 = ResultSink.this.leftMap().remove(Integer.valueOf(i9)) != null && ResultSink.this.leftMap().isEmpty() && ResultSink.this.leftDone;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z9) {
                    ResultSink.this.group.m23959e(interfaceC7141m);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                boolean z9;
                synchronized (ResultSink.this) {
                    try {
                        ResultSink resultSink = ResultSink.this;
                        z9 = true;
                        resultSink.leftDone = true;
                        if (!resultSink.rightDone && !resultSink.leftMap().isEmpty()) {
                            z9 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z9) {
                    ResultSink.this.group.m23959e(this);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultSink.this.subscriber.onError(th);
                ResultSink.this.subscriber.unsubscribe();
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(TLeft tleft) {
                int i9;
                ResultSink resultSink;
                int i10;
                synchronized (ResultSink.this) {
                    ResultSink resultSink2 = ResultSink.this;
                    i9 = resultSink2.leftId;
                    resultSink2.leftId = i9 + 1;
                    resultSink2.leftMap().put(Integer.valueOf(i9), tleft);
                    resultSink = ResultSink.this;
                    i10 = resultSink.rightId;
                }
                try {
                    C6842e<TLeftDuration> c6842eCall = OnSubscribeJoin.this.f20932c.call(tleft);
                    a aVar = new a(i9);
                    ResultSink.this.group.m23955a(aVar);
                    c6842eCall.m22711H6(aVar);
                    ArrayList arrayList = new ArrayList();
                    synchronized (ResultSink.this) {
                        try {
                            for (Map.Entry<Integer, TRight> entry : ResultSink.this.rightMap.entrySet()) {
                                if (entry.getKey().intValue() < i10) {
                                    arrayList.add(entry.getValue());
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ResultSink.this.subscriber.onNext(OnSubscribeJoin.this.f20934e.mo19828j(tleft, it.next()));
                    }
                } catch (Throwable th2) {
                    C6847a.m22957f(th2, this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$b */
        public final class C6910b extends AbstractC7140l<TRight> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$b$a */
            public final class a extends AbstractC7140l<TRightDuration> {

                /* renamed from: f */
                public final int f20940f;

                /* renamed from: g */
                public boolean f20941g = true;

                public a(int i9) {
                    this.f20940f = i9;
                }

                @Override // p336rx.InterfaceC6848f
                public void onCompleted() {
                    if (this.f20941g) {
                        this.f20941g = false;
                        C6910b.this.m23185J(this.f20940f, this);
                    }
                }

                @Override // p336rx.InterfaceC6848f
                public void onError(Throwable th) {
                    C6910b.this.onError(th);
                }

                @Override // p336rx.InterfaceC6848f
                public void onNext(TRightDuration trightduration) {
                    onCompleted();
                }
            }

            public C6910b() {
            }

            /* renamed from: J */
            public void m23185J(int i9, InterfaceC7141m interfaceC7141m) {
                boolean z9;
                synchronized (ResultSink.this) {
                    try {
                        z9 = ResultSink.this.rightMap.remove(Integer.valueOf(i9)) != null && ResultSink.this.rightMap.isEmpty() && ResultSink.this.rightDone;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z9) {
                    ResultSink.this.group.m23959e(interfaceC7141m);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                boolean z9;
                synchronized (ResultSink.this) {
                    try {
                        ResultSink resultSink = ResultSink.this;
                        z9 = true;
                        resultSink.rightDone = true;
                        if (!resultSink.leftDone && !resultSink.rightMap.isEmpty()) {
                            z9 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (!z9) {
                    ResultSink.this.group.m23959e(this);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultSink.this.subscriber.onError(th);
                ResultSink.this.subscriber.unsubscribe();
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(TRight tright) {
                int i9;
                int i10;
                synchronized (ResultSink.this) {
                    ResultSink resultSink = ResultSink.this;
                    i9 = resultSink.rightId;
                    resultSink.rightId = i9 + 1;
                    resultSink.rightMap.put(Integer.valueOf(i9), tright);
                    i10 = ResultSink.this.leftId;
                }
                ResultSink.this.group.m23955a(new C7166d());
                try {
                    C6842e<TRightDuration> c6842eCall = OnSubscribeJoin.this.f20933d.call(tright);
                    a aVar = new a(i9);
                    ResultSink.this.group.m23955a(aVar);
                    c6842eCall.m22711H6(aVar);
                    ArrayList arrayList = new ArrayList();
                    synchronized (ResultSink.this) {
                        try {
                            for (Map.Entry<Integer, TLeft> entry : ResultSink.this.leftMap().entrySet()) {
                                if (entry.getKey().intValue() < i10) {
                                    arrayList.add(entry.getValue());
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ResultSink.this.subscriber.onNext(OnSubscribeJoin.this.f20934e.mo19828j(it.next(), tright));
                    }
                } catch (Throwable th2) {
                    C6847a.m22957f(th2, this);
                }
            }
        }

        public ResultSink(AbstractC7140l<? super R> abstractC7140l) {
            this.subscriber = abstractC7140l;
        }

        public void run() {
            this.subscriber.m23799l(this.group);
            C6909a c6909a = new C6909a();
            C6910b c6910b = new C6910b();
            this.group.m23955a(c6909a);
            this.group.m23955a(c6910b);
            OnSubscribeJoin.this.f20930a.m22711H6(c6909a);
            OnSubscribeJoin.this.f20931b.m22711H6(c6910b);
        }

        public HashMap<Integer, TLeft> leftMap() {
            return this;
        }
    }

    public OnSubscribeJoin(C6842e<TLeft> c6842e, C6842e<TRight> c6842e2, InterfaceC6876o<TLeft, C6842e<TLeftDuration>> interfaceC6876o, InterfaceC6876o<TRight, C6842e<TRightDuration>> interfaceC6876o2, InterfaceC6877p<TLeft, TRight, R> interfaceC6877p) {
        this.f20930a = c6842e;
        this.f20931b = c6842e2;
        this.f20932c = interfaceC6876o;
        this.f20933d = interfaceC6876o2;
        this.f20934e = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23183f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23183f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new ResultSink(new C5820g(abstractC7140l)).run();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
