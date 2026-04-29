package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.C6839b;
import p336rx.InterfaceC6841d;
import p336rx.InterfaceC7141m;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6991j implements C6839b.j0 {

    /* renamed from: a */
    public final C6839b[] f21498a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.j$a */
    public class a implements InterfaceC6841d {

        /* renamed from: a */
        public final /* synthetic */ C7164b f21499a;

        /* renamed from: b */
        public final /* synthetic */ Queue f21500b;

        /* renamed from: c */
        public final /* synthetic */ AtomicInteger f21501c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6841d f21502d;

        public a(C7164b c7164b, Queue queue, AtomicInteger atomicInteger, InterfaceC6841d interfaceC6841d) {
            this.f21499a = c7164b;
            this.f21500b = queue;
            this.f21501c = atomicInteger;
            this.f21502d = interfaceC6841d;
        }

        /* renamed from: a */
        public void m23424a() {
            if (this.f21501c.decrementAndGet() == 0) {
                if (this.f21500b.isEmpty()) {
                    this.f21502d.onCompleted();
                } else {
                    this.f21502d.onError(C6981h.m23383g(this.f21500b));
                }
            }
        }

        @Override // p336rx.InterfaceC6841d
        public void onError(Throwable th) {
            this.f21500b.offer(th);
            m23424a();
        }

        @Override // p336rx.InterfaceC6841d
        public void onSubscribe(InterfaceC7141m interfaceC7141m) {
            this.f21499a.m23955a(interfaceC7141m);
        }

        @Override // p336rx.InterfaceC6841d
        public void onCompleted() {
            m23424a();
        }
    }

    public C6991j(C6839b[] c6839bArr) {
        this.f21498a = c6839bArr;
    }

    @Override // p336rx.functions.InterfaceC6863b
    public /* bridge */ /* synthetic */ void call(InterfaceC6841d interfaceC6841d) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m23423f(interfaceC6841d);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m23423f(InterfaceC6841d interfaceC6841d) {
        InterfaceC6841d interfaceC6841d2;
        NBSRunnableInstrumentation.preRunMethod(this);
        C7164b c7164b = new C7164b();
        AtomicInteger atomicInteger = new AtomicInteger(this.f21498a.length + 1);
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        interfaceC6841d.onSubscribe(c7164b);
        C6839b[] c6839bArr = this.f21498a;
        int length = c6839bArr.length;
        int i9 = 0;
        while (i9 < length) {
            C6839b c6839b = c6839bArr[i9];
            if (c7164b.isUnsubscribed()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (c6839b == null) {
                concurrentLinkedQueue.offer(new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
                interfaceC6841d2 = interfaceC6841d;
            } else {
                interfaceC6841d2 = interfaceC6841d;
                c6839b.m22465G0(new a(c7164b, concurrentLinkedQueue, atomicInteger, interfaceC6841d2));
            }
            i9++;
            interfaceC6841d = interfaceC6841d2;
        }
        InterfaceC6841d interfaceC6841d3 = interfaceC6841d;
        if (atomicInteger.decrementAndGet() == 0) {
            if (concurrentLinkedQueue.isEmpty()) {
                interfaceC6841d3.onCompleted();
            } else {
                interfaceC6841d3.onError(C6981h.m23383g(concurrentLinkedQueue));
            }
        }
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
