package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p933rx.C39622b;
import p933rx.InterfaceC39624d;
import p933rx.InterfaceC39924m;
import p933rx.subscriptions.C39947b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39774j implements C39622b.j0 {

    /* renamed from: a */
    public final C39622b[] f144722a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j$a */
    public class a implements InterfaceC39624d {

        /* renamed from: a */
        public final /* synthetic */ C39947b f144723a;

        /* renamed from: b */
        public final /* synthetic */ Queue f144724b;

        /* renamed from: c */
        public final /* synthetic */ AtomicInteger f144725c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC39624d f144726d;

        public a(C39947b c39947b, Queue queue, AtomicInteger atomicInteger, InterfaceC39624d interfaceC39624d) {
            this.f144723a = c39947b;
            this.f144724b = queue;
            this.f144725c = atomicInteger;
            this.f144726d = interfaceC39624d;
        }

        /* renamed from: a */
        public void m161870a() {
            if (this.f144725c.decrementAndGet() == 0) {
                if (this.f144724b.isEmpty()) {
                    this.f144726d.onCompleted();
                } else {
                    this.f144726d.onError(C39764h.m161829g(this.f144724b));
                }
            }
        }

        @Override // p933rx.InterfaceC39624d
        public void onError(Throwable th2) {
            this.f144724b.offer(th2);
            m161870a();
        }

        @Override // p933rx.InterfaceC39624d
        public void onSubscribe(InterfaceC39924m interfaceC39924m) {
            this.f144723a.m162401a(interfaceC39924m);
        }

        @Override // p933rx.InterfaceC39624d
        public void onCompleted() {
            m161870a();
        }
    }

    public C39774j(C39622b[] c39622bArr) {
        this.f144722a = c39622bArr;
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(InterfaceC39624d interfaceC39624d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161869f(interfaceC39624d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161869f(InterfaceC39624d interfaceC39624d) {
        InterfaceC39624d interfaceC39624d2;
        NBSRunnableInstrumentation.preRunMethod(this);
        C39947b c39947b = new C39947b();
        AtomicInteger atomicInteger = new AtomicInteger(this.f144722a.length + 1);
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        interfaceC39624d.onSubscribe(c39947b);
        C39622b[] c39622bArr = this.f144722a;
        int length = c39622bArr.length;
        int i11 = 0;
        while (i11 < length) {
            C39622b c39622b = c39622bArr[i11];
            if (c39947b.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (c39622b == null) {
                concurrentLinkedQueue.offer(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
                interfaceC39624d2 = interfaceC39624d;
            } else {
                interfaceC39624d2 = interfaceC39624d;
                c39622b.m160911G0(new a(c39947b, concurrentLinkedQueue, atomicInteger, interfaceC39624d2));
            }
            i11++;
            interfaceC39624d = interfaceC39624d2;
        }
        InterfaceC39624d interfaceC39624d3 = interfaceC39624d;
        if (atomicInteger.decrementAndGet() == 0) {
            if (concurrentLinkedQueue.isEmpty()) {
                interfaceC39624d3.onCompleted();
            } else {
                interfaceC39624d3.onError(C39764h.m161829g(concurrentLinkedQueue));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
