package p336rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import f90.C5874c;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import p336rx.AbstractC7139k;
import p336rx.C6890i;
import p336rx.exceptions.C6847a;
import p336rx.functions.InterfaceC6885x;
import p336rx.subscriptions.C7164b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rx.internal.operators.t3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C7045t3 {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: rx.internal.operators.t3$a */
    public static class a<R> implements C6890i.t<R> {

        /* renamed from: a */
        public final /* synthetic */ C6890i[] f21863a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC6885x f21864b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: rx.internal.operators.t3$a$a, reason: collision with other inner class name */
        public class C8016a<T> extends AbstractC7139k<T> {

            /* renamed from: b */
            public final /* synthetic */ Object[] f21865b;

            /* renamed from: c */
            public final /* synthetic */ int f21866c;

            /* renamed from: d */
            public final /* synthetic */ AtomicInteger f21867d;

            /* renamed from: e */
            public final /* synthetic */ AbstractC7139k f21868e;

            /* renamed from: f */
            public final /* synthetic */ AtomicBoolean f21869f;

            public C8016a(Object[] objArr, int i9, AtomicInteger atomicInteger, AbstractC7139k abstractC7139k, AtomicBoolean atomicBoolean) {
                this.f21865b = objArr;
                this.f21866c = i9;
                this.f21867d = atomicInteger;
                this.f21868e = abstractC7139k;
                this.f21869f = atomicBoolean;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p336rx.AbstractC7139k
            /* renamed from: g */
            public void mo20180g(T t9) {
                this.f21865b[this.f21866c] = t9;
                if (this.f21867d.decrementAndGet() == 0) {
                    try {
                        this.f21868e.mo20180g(a.this.f21864b.call(this.f21865b));
                    } catch (Throwable th) {
                        C6847a.m22956e(th);
                        onError(th);
                    }
                }
            }

            @Override // p336rx.AbstractC7139k
            public void onError(Throwable th) {
                if (this.f21869f.compareAndSet(false, true)) {
                    this.f21868e.onError(th);
                } else {
                    C5874c.m19755I(th);
                }
            }
        }

        public a(C6890i[] c6890iArr, InterfaceC6885x interfaceC6885x) {
            this.f21863a = c6890iArr;
            this.f21864b = interfaceC6885x;
        }

        @Override // p336rx.functions.InterfaceC6863b
        public /* bridge */ /* synthetic */ void call(Object obj) {
            NBSRunnableInstrumentation.preRunMethod(this);
            m23530f((AbstractC7139k) obj);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        /* renamed from: f */
        public void m23530f(AbstractC7139k<? super R> abstractC7139k) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f21863a.length == 0) {
                abstractC7139k.onError(new NoSuchElementException("Can't zip 0 Singles."));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            AtomicInteger atomicInteger = new AtomicInteger(this.f21863a.length);
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            Object[] objArr = new Object[this.f21863a.length];
            C7164b c7164b = new C7164b();
            abstractC7139k.m23796f(c7164b);
            int i9 = 0;
            while (i9 < this.f21863a.length && !c7164b.isUnsubscribed() && !atomicBoolean.get()) {
                AbstractC7139k<? super R> abstractC7139k2 = abstractC7139k;
                C8016a c8016a = new C8016a(objArr, i9, atomicInteger, abstractC7139k2, atomicBoolean);
                c7164b.m23955a(c8016a);
                if (c7164b.isUnsubscribed() || atomicBoolean.get()) {
                    break;
                }
                this.f21863a[i9].m23085j0(c8016a);
                i9++;
                abstractC7139k = abstractC7139k2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static <T, R> C6890i<R> m23529a(C6890i<? extends T>[] c6890iArr, InterfaceC6885x<? extends R> interfaceC6885x) {
        return C6890i.m23060n(new a(c6890iArr, interfaceC6885x));
    }

    public C7045t3() {
        throw new IllegalStateException("No instances!");
    }
}
