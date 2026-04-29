package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import e90.C32790f;
import e90.C32791g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.InterfaceC39631f;
import p933rx.InterfaceC39924m;
import p933rx.exceptions.C39630a;
import p933rx.functions.InterfaceC39659o;
import p933rx.functions.InterfaceC39660p;
import p933rx.subjects.PublishSubject;
import p933rx.subscriptions.C39947b;
import p933rx.subscriptions.RefCountSubscription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class OnSubscribeGroupJoin<T1, T2, D1, D2, R> implements C39625e.a<R> {

    /* renamed from: a */
    public final C39625e<T1> f144136a;

    /* renamed from: b */
    public final C39625e<T2> f144137b;

    /* renamed from: c */
    public final InterfaceC39659o<? super T1, ? extends C39625e<D1>> f144138c;

    /* renamed from: d */
    public final InterfaceC39659o<? super T2, ? extends C39625e<D2>> f144139d;

    /* renamed from: e */
    public final InterfaceC39660p<? super T1, ? super C39625e<T2>, ? extends R> f144140e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class ResultManager extends HashMap<Integer, InterfaceC39631f<T2>> implements InterfaceC39924m {
        private static final long serialVersionUID = -3035156013812425335L;
        final RefCountSubscription cancel;
        final C39947b group;
        boolean leftDone;
        int leftIds;
        boolean rightDone;
        int rightIds;
        final Map<Integer, T2> rightMap = new HashMap();
        final AbstractC39923l<? super R> subscriber;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$a */
        public final class C39687a extends AbstractC39923l<D1> {

            /* renamed from: f */
            public final int f144141f;

            /* renamed from: g */
            public boolean f144142g = true;

            public C39687a(int i11) {
                this.f144141f = i11;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                InterfaceC39631f<T2> interfaceC39631fRemove;
                if (this.f144142g) {
                    this.f144142g = false;
                    synchronized (ResultManager.this) {
                        interfaceC39631fRemove = ResultManager.this.leftMap().remove(Integer.valueOf(this.f144141f));
                    }
                    if (interfaceC39631fRemove != null) {
                        interfaceC39631fRemove.onCompleted();
                    }
                    ResultManager.this.group.m162405e(this);
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultManager.this.errorMain(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(D1 d12) {
                onCompleted();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$b */
        public final class C39688b extends AbstractC39923l<T1> {
            public C39688b() {
            }

            @Override // p933rx.InterfaceC39631f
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
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ResultManager.this.complete(arrayList);
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultManager.this.errorAll(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T1 t12) {
                int i11;
                ArrayList arrayList;
                try {
                    PublishSubject publishSubjectM162325w7 = PublishSubject.m162325w7();
                    C32790f c32790f = new C32790f(publishSubjectM162325w7);
                    synchronized (ResultManager.this) {
                        ResultManager resultManager = ResultManager.this;
                        i11 = resultManager.leftIds;
                        resultManager.leftIds = i11 + 1;
                        resultManager.leftMap().put(Integer.valueOf(i11), c32790f);
                    }
                    C39625e c39625eM161002G6 = C39625e.m161002G6(new C39691a(publishSubjectM162325w7, ResultManager.this.cancel));
                    C39625e<D1> c39625eCall = OnSubscribeGroupJoin.this.f144138c.call(t12);
                    C39687a c39687a = ResultManager.this.new C39687a(i11);
                    ResultManager.this.group.m162401a(c39687a);
                    c39625eCall.m161157H6(c39687a);
                    R rMo134209j = OnSubscribeGroupJoin.this.f144140e.mo134209j(t12, c39625eM161002G6);
                    synchronized (ResultManager.this) {
                        arrayList = new ArrayList(ResultManager.this.rightMap.values());
                    }
                    ResultManager.this.subscriber.onNext(rMo134209j);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        c32790f.onNext(it.next());
                    }
                } catch (Throwable th2) {
                    C39630a.m161403f(th2, this);
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$c */
        public final class C39689c extends AbstractC39923l<D2> {

            /* renamed from: f */
            public final int f144145f;

            /* renamed from: g */
            public boolean f144146g = true;

            public C39689c(int i11) {
                this.f144145f = i11;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                if (this.f144146g) {
                    this.f144146g = false;
                    synchronized (ResultManager.this) {
                        ResultManager.this.rightMap.remove(Integer.valueOf(this.f144145f));
                    }
                    ResultManager.this.group.m162405e(this);
                }
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultManager.this.errorMain(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(D2 d22) {
                onCompleted();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$ResultManager$d */
        public final class C39690d extends AbstractC39923l<T2> {
            public C39690d() {
            }

            @Override // p933rx.InterfaceC39631f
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
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ResultManager.this.complete(arrayList);
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                ResultManager.this.errorAll(th2);
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T2 t22) {
                int i11;
                ArrayList arrayList;
                try {
                    synchronized (ResultManager.this) {
                        ResultManager resultManager = ResultManager.this;
                        i11 = resultManager.rightIds;
                        resultManager.rightIds = i11 + 1;
                        resultManager.rightMap.put(Integer.valueOf(i11), t22);
                    }
                    C39625e<D2> c39625eCall = OnSubscribeGroupJoin.this.f144139d.call(t22);
                    C39689c c39689c = ResultManager.this.new C39689c(i11);
                    ResultManager.this.group.m162401a(c39689c);
                    c39625eCall.m161157H6(c39689c);
                    synchronized (ResultManager.this) {
                        arrayList = new ArrayList(ResultManager.this.leftMap().values());
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC39631f) it.next()).onNext(t22);
                    }
                } catch (Throwable th2) {
                    C39630a.m161403f(th2, this);
                }
            }
        }

        public void errorAll(Throwable th2) {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(leftMap().values());
                leftMap().clear();
                this.rightMap.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC39631f) it.next()).onError(th2);
            }
            this.subscriber.onError(th2);
            this.cancel.unsubscribe();
        }

        public void errorMain(Throwable th2) {
            synchronized (this) {
                leftMap().clear();
                this.rightMap.clear();
            }
            this.subscriber.onError(th2);
            this.cancel.unsubscribe();
        }

        public ResultManager(AbstractC39923l<? super R> abstractC39923l) {
            this.subscriber = abstractC39923l;
            C39947b c39947b = new C39947b();
            this.group = c39947b;
            this.cancel = new RefCountSubscription(c39947b);
        }

        public void complete(List<InterfaceC39631f<T2>> list) {
            if (list != null) {
                Iterator<InterfaceC39631f<T2>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onCompleted();
                }
                this.subscriber.onCompleted();
                this.cancel.unsubscribe();
            }
        }

        public void init() {
            C39688b c39688b = new C39688b();
            C39690d c39690d = new C39690d();
            this.group.m162401a(c39688b);
            this.group.m162401a(c39690d);
            OnSubscribeGroupJoin.this.f144136a.m161157H6(c39688b);
            OnSubscribeGroupJoin.this.f144137b.m161157H6(c39690d);
        }

        @Override // p933rx.InterfaceC39924m
        public boolean isUnsubscribed() {
            return this.cancel.isUnsubscribed();
        }

        @Override // p933rx.InterfaceC39924m
        public void unsubscribe() {
            this.cancel.unsubscribe();
        }

        public Map<Integer, InterfaceC39631f<T2>> leftMap() {
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$a */
    public static final class C39691a<T> implements C39625e.a<T> {

        /* renamed from: a */
        public final RefCountSubscription f144149a;

        /* renamed from: b */
        public final C39625e<T> f144150b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.OnSubscribeGroupJoin$a$a */
        public final class a extends AbstractC39923l<T> {

            /* renamed from: f */
            public final AbstractC39923l<? super T> f144151f;

            /* renamed from: g */
            public final InterfaceC39924m f144152g;

            public a(AbstractC39923l<? super T> abstractC39923l, InterfaceC39924m interfaceC39924m) {
                super(abstractC39923l);
                this.f144151f = abstractC39923l;
                this.f144152g = interfaceC39924m;
            }

            @Override // p933rx.InterfaceC39631f
            public void onCompleted() {
                this.f144151f.onCompleted();
                this.f144152g.unsubscribe();
            }

            @Override // p933rx.InterfaceC39631f
            public void onError(Throwable th2) {
                this.f144151f.onError(th2);
                this.f144152g.unsubscribe();
            }

            @Override // p933rx.InterfaceC39631f
            public void onNext(T t11) {
                this.f144151f.onNext(t11);
            }
        }

        public C39691a(C39625e<T> c39625e, RefCountSubscription refCountSubscription) {
            this.f144149a = refCountSubscription;
            this.f144150b = c39625e;
        }

        @Override // p933rx.functions.InterfaceC39646b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m161628f((AbstractC39923l) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m161628f(AbstractC39923l<? super T> abstractC39923l) {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC39924m interfaceC39924mM162392a = this.f144149a.m162392a();
            a aVar = new a(abstractC39923l, interfaceC39924mM162392a);
            aVar.m162245l(interfaceC39924mM162392a);
            this.f144150b.m161157H6(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public OnSubscribeGroupJoin(C39625e<T1> c39625e, C39625e<T2> c39625e2, InterfaceC39659o<? super T1, ? extends C39625e<D1>> interfaceC39659o, InterfaceC39659o<? super T2, ? extends C39625e<D2>> interfaceC39659o2, InterfaceC39660p<? super T1, ? super C39625e<T2>, ? extends R> interfaceC39660p) {
        this.f144136a = c39625e;
        this.f144137b = c39625e2;
        this.f144138c = interfaceC39659o;
        this.f144139d = interfaceC39659o2;
        this.f144140e = interfaceC39660p;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161627f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161627f(AbstractC39923l<? super R> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        ResultManager resultManager = new ResultManager(new C32791g(abstractC39923l));
        abstractC39923l.m162245l(resultManager);
        resultManager.init();
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
