package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32791g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.C39949d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeJoin<TLeft, TRight, TLeftDuration, TRightDuration, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<TLeft> f144154a;

    /* renamed from: b */
    public final C39625e<TRight> f144155b;

    /* renamed from: c */
    public final InterfaceC39659o<TLeft, C39625e<TLeftDuration>> f144156c;

    /* renamed from: d */
    public final InterfaceC39659o<TRight, C39625e<TRightDuration>> f144157d;

    /* renamed from: e */
    public final InterfaceC39660p<TLeft, TRight, R> f144158e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ResultSink extends HashMap<Integer, TLeft> {
        private static final long serialVersionUID = 3491669543549085380L;
        boolean leftDone;
        int leftId;
        boolean rightDone;
        int rightId;
        final AbstractC39923l<? super R> subscriber;
        final C39947b group = new C39947b();
        final Map<Integer, TRight> rightMap = new HashMap();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$a */
        public final class C39692a extends AbstractC39923l<TLeft> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$a$a */
            public final class a extends AbstractC39923l<TLeftDuration> {

                /* renamed from: f */
                public final int f144160f;

                /* renamed from: g */
                public boolean f144161g = true;

                public a(int i11) {
                    this.f144160f = i11;
                }

                @Override // p933rx.InterfaceC39631f
                public void onCompleted() {
                    if (this.f144161g) {
                        this.f144161g = false;
                        C39692a.this.m161630J(this.f144160f, this);
                    }
                }

                @Override // p933rx.InterfaceC39631f
                public void onError(Throwable th2) {
                    C39692a.this.onError(th2);
                }

                @Override // p933rx.InterfaceC39631f
                public void onNext(TLeftDuration tleftduration) {
                    onCompleted();
                }
            }

            public C39692a() {
            }

            /* renamed from: J */
            public void m161630J(int i11, InterfaceC39924m interfaceC39924m) {
                boolean z11;
                synchronized (ResultSink.this) {
                    try {
                        z11 = ResultSink.this.leftMap().remove(Integer.valueOf(i11)) != null && ResultSink.this.leftMap().isEmpty() && ResultSink.this.leftDone;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z11) {
                    ResultSink.this.group.m162405e(interfaceC39924m);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                boolean z11;
                synchronized (ResultSink.this) {
                    try {
                        ResultSink resultSink = ResultSink.this;
                        z11 = true;
                        resultSink.leftDone = true;
                        if (!resultSink.rightDone && !resultSink.leftMap().isEmpty()) {
                            z11 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z11) {
                    ResultSink.this.group.m162405e(this);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultSink.this.subscriber.onError(th2);
                ResultSink.this.subscriber.unsubscribe();
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(TLeft tleft) {
                int i11;
                ResultSink resultSink;
                int i12;
                synchronized (ResultSink.this) {
                    ResultSink resultSink2 = ResultSink.this;
                    i11 = resultSink2.leftId;
                    resultSink2.leftId = i11 + 1;
                    resultSink2.leftMap().put(Integer.valueOf(i11), tleft);
                    resultSink = ResultSink.this;
                    i12 = resultSink.rightId;
                }
                try {
                    C39625e<TLeftDuration> c39625eCall = OnSubscribeJoin.this.f144156c.call(tleft);
                    a aVar = new a(i11);
                    ResultSink.this.group.m162401a(aVar);
                    c39625eCall.m161157H6(aVar);
                    ArrayList arrayList = new ArrayList();
                    synchronized (ResultSink.this) {
                        try {
                            for (Map.Entry<Integer, TRight> entry : ResultSink.this.rightMap.entrySet()) {
                                if (entry.getKey().intValue() < i12) {
                                    arrayList.add(entry.getValue());
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ResultSink.this.subscriber.onNext(OnSubscribeJoin.this.f144158e.mo134209j(tleft, it.next()));
                    }
                } catch (Throwable th3) {
                    C39630a.m161403f(th3, this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$b */
        public final class C39693b extends AbstractC39923l<TRight> {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: rx.internal.operators.OnSubscribeJoin$ResultSink$b$a */
            public final class a extends AbstractC39923l<TRightDuration> {

                /* renamed from: f */
                public final int f144164f;

                /* renamed from: g */
                public boolean f144165g = true;

                public a(int i11) {
                    this.f144164f = i11;
                }

                @Override // p933rx.InterfaceC39631f
                public void onCompleted() {
                    if (this.f144165g) {
                        this.f144165g = false;
                        C39693b.this.m161631J(this.f144164f, this);
                    }
                }

                @Override // p933rx.InterfaceC39631f
                public void onError(Throwable th2) {
                    C39693b.this.onError(th2);
                }

                @Override // p933rx.InterfaceC39631f
                public void onNext(TRightDuration trightduration) {
                    onCompleted();
                }
            }

            public C39693b() {
            }

            /* renamed from: J */
            public void m161631J(int i11, InterfaceC39924m interfaceC39924m) {
                boolean z11;
                synchronized (ResultSink.this) {
                    try {
                        z11 = ResultSink.this.rightMap.remove(Integer.valueOf(i11)) != null && ResultSink.this.rightMap.isEmpty() && ResultSink.this.rightDone;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z11) {
                    ResultSink.this.group.m162405e(interfaceC39924m);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                boolean z11;
                synchronized (ResultSink.this) {
                    try {
                        ResultSink resultSink = ResultSink.this;
                        z11 = true;
                        resultSink.rightDone = true;
                        if (!resultSink.leftDone && !resultSink.rightMap.isEmpty()) {
                            z11 = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z11) {
                    ResultSink.this.group.m162405e(this);
                } else {
                    ResultSink.this.subscriber.onCompleted();
                    ResultSink.this.subscriber.unsubscribe();
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultSink.this.subscriber.onError(th2);
                ResultSink.this.subscriber.unsubscribe();
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(TRight tright) {
                int i11;
                int i12;
                synchronized (ResultSink.this) {
                    ResultSink resultSink = ResultSink.this;
                    i11 = resultSink.rightId;
                    resultSink.rightId = i11 + 1;
                    resultSink.rightMap.put(Integer.valueOf(i11), tright);
                    i12 = ResultSink.this.leftId;
                }
                ResultSink.this.group.m162401a(new C39949d());
                try {
                    C39625e<TRightDuration> c39625eCall = OnSubscribeJoin.this.f144157d.call(tright);
                    a aVar = new a(i11);
                    ResultSink.this.group.m162401a(aVar);
                    c39625eCall.m161157H6(aVar);
                    ArrayList arrayList = new ArrayList();
                    synchronized (ResultSink.this) {
                        try {
                            for (Map.Entry<Integer, TLeft> entry : ResultSink.this.leftMap().entrySet()) {
                                if (entry.getKey().intValue() < i12) {
                                    arrayList.add(entry.getValue());
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ResultSink.this.subscriber.onNext(OnSubscribeJoin.this.f144158e.mo134209j(it.next(), tright));
                    }
                } catch (Throwable th3) {
                    C39630a.m161403f(th3, this);
                }
            }
        }

        public ResultSink(AbstractC39923l<? super R> abstractC39923l) {
            this.subscriber = abstractC39923l;
        }

        public void run() {
            this.subscriber.m162245l(this.group);
            C39692a c39692a = new C39692a();
            C39693b c39693b = new C39693b();
            this.group.m162401a(c39692a);
            this.group.m162401a(c39693b);
            OnSubscribeJoin.this.f144154a.m161157H6(c39692a);
            OnSubscribeJoin.this.f144155b.m161157H6(c39693b);
        }

        public HashMap<Integer, TLeft> leftMap() {
            return this;
        }
    }

    public OnSubscribeJoin(C39625e<TLeft> c39625e, C39625e<TRight> c39625e2, InterfaceC39659o<TLeft, C39625e<TLeftDuration>> interfaceC39659o, InterfaceC39659o<TRight, C39625e<TRightDuration>> interfaceC39659o2, InterfaceC39660p<TLeft, TRight, R> interfaceC39660p) {
        this.f144154a = c39625e;
        this.f144155b = c39625e2;
        this.f144156c = interfaceC39659o;
        this.f144157d = interfaceC39659o2;
        this.f144158e = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161629f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161629f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        new ResultSink(new C32791g(abstractC39923l)).run();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
