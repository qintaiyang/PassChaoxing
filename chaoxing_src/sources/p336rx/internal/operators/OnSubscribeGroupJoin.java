package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C5819f;
import e90.C5820g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p336rx.AbstractC7140l;
import p336rx.C6842e;
import p336rx.InterfaceC6848f;
import p336rx.InterfaceC7141m;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6876o;
import p336rx.functions.InterfaceC6877p;
import p336rx.subjects.PublishSubject;
import p336rx.subscriptions.C7164b;
import p336rx.subscriptions.RefCountSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeGroupJoin<T1, T2, D1, D2, R> implements C6842e.a<R> {

    /* renamed from: a */
    public final C6842e<T1> f20912a;

    /* renamed from: b */
    public final C6842e<T2> f20913b;

    /* renamed from: c */
    public final InterfaceC6876o<? super T1, ? extends C6842e<D1>> f20914c;

    /* renamed from: d */
    public final InterfaceC6876o<? super T2, ? extends C6842e<D2>> f20915d;

    /* renamed from: e */
    public final InterfaceC6877p<? super T1, ? super C6842e<T2>, ? extends R> f20916e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ResultManager extends HashMap<Integer, InterfaceC6848f<T2>> implements InterfaceC7141m {
        private static final long serialVersionUID = -3035156013812425335L;
        final RefCountSubscription cancel;
        final C7164b group;
        boolean leftDone;
        int leftIds;
        boolean rightDone;
        int rightIds;
        final Map<Integer, T2> rightMap = new HashMap();
        final AbstractC7140l<? super R> subscriber;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$a */
        public final class C6904a extends AbstractC7140l<D1> {

            /* renamed from: f */
            public final int f20917f;

            /* renamed from: g */
            public boolean f20918g = true;

            public C6904a(int i9) {
                this.f20917f = i9;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                InterfaceC6848f<T2> interfaceC6848fRemove;
                if (this.f20918g) {
                    this.f20918g = false;
                    synchronized (ResultManager.this) {
                        interfaceC6848fRemove = ResultManager.this.leftMap().remove(Integer.valueOf(this.f20917f));
                    }
                    if (interfaceC6848fRemove != null) {
                        interfaceC6848fRemove.onCompleted();
                    }
                    ResultManager.this.group.m23959e(this);
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultManager.this.errorMain(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(D1 d12) {
                onCompleted();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$b */
        public final class C6905b extends AbstractC7140l<T1> {
            public C6905b() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                ArrayList arrayList;
                synchronized (ResultManager.this) {
                    try {
                        ResultManager resultManager = ResultManager.this;
                        resultManager.leftDone = true;
                        if (resultManager.rightDone) {
                            arrayList = new ArrayList(ResultManager.this.leftMap().values());
                            ResultManager.this.leftMap().clear();
                            ResultManager.this.rightMap.clear();
                        } else {
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ResultManager.this.complete(arrayList);
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultManager.this.errorAll(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T1 t12) {
                int i9;
                ArrayList arrayList;
                try {
                    PublishSubject publishSubjectM23879w7 = PublishSubject.m23879w7();
                    C5819f c5819f = new C5819f(publishSubjectM23879w7);
                    synchronized (ResultManager.this) {
                        ResultManager resultManager = ResultManager.this;
                        i9 = resultManager.leftIds;
                        resultManager.leftIds = i9 + 1;
                        resultManager.leftMap().put(Integer.valueOf(i9), c5819f);
                    }
                    C6842e c6842eM22556G6 = C6842e.m22556G6(new C6908a(publishSubjectM23879w7, ResultManager.this.cancel));
                    C6842e<D1> c6842eCall = OnSubscribeGroupJoin.this.f20914c.call(t12);
                    C6904a c6904a = ResultManager.this.new C6904a(i9);
                    ResultManager.this.group.m23955a(c6904a);
                    c6842eCall.m22711H6(c6904a);
                    R rMo19828j = OnSubscribeGroupJoin.this.f20916e.mo19828j(t12, c6842eM22556G6);
                    synchronized (ResultManager.this) {
                        arrayList = new ArrayList(ResultManager.this.rightMap.values());
                    }
                    ResultManager.this.subscriber.onNext(rMo19828j);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        c5819f.onNext(it.next());
                    }
                } catch (Throwable th) {
                    C6847a.m22957f(th, this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$c */
        public final class C6906c extends AbstractC7140l<D2> {

            /* renamed from: f */
            public final int f20921f;

            /* renamed from: g */
            public boolean f20922g = true;

            public C6906c(int i9) {
                this.f20921f = i9;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                if (this.f20922g) {
                    this.f20922g = false;
                    synchronized (ResultManager.this) {
                        ResultManager.this.rightMap.remove(Integer.valueOf(this.f20921f));
                    }
                    ResultManager.this.group.m23959e(this);
                }
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultManager.this.errorMain(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(D2 d22) {
                onCompleted();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$d */
        public final class C6907d extends AbstractC7140l<T2> {
            public C6907d() {
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                ArrayList arrayList;
                synchronized (ResultManager.this) {
                    try {
                        ResultManager resultManager = ResultManager.this;
                        resultManager.rightDone = true;
                        if (resultManager.leftDone) {
                            arrayList = new ArrayList(ResultManager.this.leftMap().values());
                            ResultManager.this.leftMap().clear();
                            ResultManager.this.rightMap.clear();
                        } else {
                            arrayList = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ResultManager.this.complete(arrayList);
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                ResultManager.this.errorAll(th);
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T2 t22) {
                int i9;
                ArrayList arrayList;
                try {
                    synchronized (ResultManager.this) {
                        ResultManager resultManager = ResultManager.this;
                        i9 = resultManager.rightIds;
                        resultManager.rightIds = i9 + 1;
                        resultManager.rightMap.put(Integer.valueOf(i9), t22);
                    }
                    C6842e<D2> c6842eCall = OnSubscribeGroupJoin.this.f20915d.call(t22);
                    C6906c c6906c = ResultManager.this.new C6906c(i9);
                    ResultManager.this.group.m23955a(c6906c);
                    c6842eCall.m22711H6(c6906c);
                    synchronized (ResultManager.this) {
                        arrayList = new ArrayList(ResultManager.this.leftMap().values());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC6848f) it.next()).onNext(t22);
                    }
                } catch (Throwable th) {
                    C6847a.m22957f(th, this);
                }
            }
        }

        public void errorAll(Throwable th) {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(leftMap().values());
                leftMap().clear();
                this.rightMap.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC6848f) it.next()).onError(th);
            }
            this.subscriber.onError(th);
            this.cancel.unsubscribe();
        }

        public void errorMain(Throwable th) {
            synchronized (this) {
                leftMap().clear();
                this.rightMap.clear();
            }
            this.subscriber.onError(th);
            this.cancel.unsubscribe();
        }

        public ResultManager(AbstractC7140l<? super R> abstractC7140l) {
            this.subscriber = abstractC7140l;
            C7164b c7164b = new C7164b();
            this.group = c7164b;
            this.cancel = new RefCountSubscription(c7164b);
        }

        public void complete(List<InterfaceC6848f<T2>> list) {
            if (list != null) {
                Iterator<InterfaceC6848f<T2>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onCompleted();
                }
                this.subscriber.onCompleted();
                this.cancel.unsubscribe();
            }
        }

        public void init() {
            C6905b c6905b = new C6905b();
            C6907d c6907d = new C6907d();
            this.group.m23955a(c6905b);
            this.group.m23955a(c6907d);
            OnSubscribeGroupJoin.this.f20912a.m22711H6(c6905b);
            OnSubscribeGroupJoin.this.f20913b.m22711H6(c6907d);
        }

        @Override // p336rx.InterfaceC7141m
        public boolean isUnsubscribed() {
            return this.cancel.isUnsubscribed();
        }

        @Override // p336rx.InterfaceC7141m
        public void unsubscribe() {
            this.cancel.unsubscribe();
        }

        public Map<Integer, InterfaceC6848f<T2>> leftMap() {
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$a */
    public static final class C6908a<T> implements C6842e.a<T> {

        /* renamed from: a */
        public final RefCountSubscription f20925a;

        /* renamed from: b */
        public final C6842e<T> f20926b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$a$a */
        public final class a extends AbstractC7140l<T> {

            /* renamed from: f */
            public final AbstractC7140l<? super T> f20927f;

            /* renamed from: g */
            public final InterfaceC7141m f20928g;

            public a(AbstractC7140l<? super T> abstractC7140l, InterfaceC7141m interfaceC7141m) {
                super(abstractC7140l);
                this.f20927f = abstractC7140l;
                this.f20928g = interfaceC7141m;
            }

            @Override // p336rx.InterfaceC6848f
            public void onCompleted() {
                this.f20927f.onCompleted();
                this.f20928g.unsubscribe();
            }

            @Override // p336rx.InterfaceC6848f
            public void onError(Throwable th) {
                this.f20927f.onError(th);
                this.f20928g.unsubscribe();
            }

            @Override // p336rx.InterfaceC6848f
            public void onNext(T t9) {
                this.f20927f.onNext(t9);
            }
        }

        public C6908a(C6842e<T> c6842e, RefCountSubscription refCountSubscription) {
            this.f20925a = refCountSubscription;
            this.f20926b = c6842e;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23182f((AbstractC7140l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23182f(AbstractC7140l<? super T> abstractC7140l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7141m interfaceC7141mM23946a = this.f20925a.m23946a();
            a aVar = new a(abstractC7140l, interfaceC7141mM23946a);
            aVar.m23799l(interfaceC7141mM23946a);
            this.f20926b.m22711H6(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OnSubscribeGroupJoin(C6842e<T1> c6842e, C6842e<T2> c6842e2, InterfaceC6876o<? super T1, ? extends C6842e<D1>> interfaceC6876o, InterfaceC6876o<? super T2, ? extends C6842e<D2>> interfaceC6876o2, InterfaceC6877p<? super T1, ? super C6842e<T2>, ? extends R> interfaceC6877p) {
        this.f20912a = c6842e;
        this.f20913b = c6842e2;
        this.f20914c = interfaceC6876o;
        this.f20915d = interfaceC6876o2;
        this.f20916e = interfaceC6877p;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23181f((AbstractC7140l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23181f(AbstractC7140l<? super R> abstractC7140l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ResultManager resultManager = new ResultManager(new C5820g(abstractC7140l));
        abstractC7140l.m23799l(resultManager);
        resultManager.init();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
