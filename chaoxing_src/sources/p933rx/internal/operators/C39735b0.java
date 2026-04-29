package p933rx.internal.operators;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import p933rx.AbstractC39923l;
import p933rx.C39625e;
import p933rx.exceptions.AssemblyStackTraceException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: rx.internal.operators.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39735b0<T> implements C39625e.a<T> {

    /* renamed from: c */
    public static volatile boolean f144416c;

    /* renamed from: a */
    public final C39625e.a<T> f144417a;

    /* renamed from: b */
    public final String f144418b = m161755g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: rx.internal.operators.b0$a */
    public static final class a<T> extends AbstractC39923l<T> {

        /* renamed from: f */
        public final AbstractC39923l<? super T> f144419f;

        /* renamed from: g */
        public final String f144420g;

        @Override // p933rx.InterfaceC39631f
        public void onCompleted() {
            this.f144419f.onCompleted();
        }

        @Override // p933rx.InterfaceC39631f
        public void onError(Throwable th2) {
            new AssemblyStackTraceException(this.f144420g).attachTo(th2);
            this.f144419f.onError(th2);
        }

        @Override // p933rx.InterfaceC39631f
        public void onNext(T t11) {
            this.f144419f.onNext(t11);
        }

        public a(AbstractC39923l<? super T> abstractC39923l, String str) {
            super(abstractC39923l);
            this.f144419f = abstractC39923l;
            this.f144420g = str;
        }
    }

    public C39735b0(C39625e.a<T> aVar) {
        this.f144417a = aVar;
    }

    /* renamed from: g */
    public static String m161755g() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StringBuilder sb2 = new StringBuilder("Assembly trace:");
        for (StackTraceElement stackTraceElement : stackTrace) {
            String string = stackTraceElement.toString();
            if (f144416c || (stackTraceElement.getLineNumber() > 1 && !string.contains("RxJavaHooks.") && !string.contains("OnSubscribeOnAssembly") && !string.contains(".junit.runner") && !string.contains(".junit4.runner") && !string.contains(".junit.internal") && !string.contains("sun.reflect") && !string.contains("java.lang.Thread.") && !string.contains("ThreadPoolExecutor") && !string.contains("org.apache.catalina.") && !string.contains("org.apache.tomcat."))) {
                sb2.append("\n at ");
                sb2.append(string);
            }
        }
        sb2.append("\nOriginal exception:");
        return sb2.toString();
    }

    @Override // p933rx.functions.InterfaceC39646b
    public /* bridge */ /* synthetic */ void call(Object obj) {
        NBSRunnableInstrumentation.preRunMethod(this);
        m161756f((AbstractC39923l) obj);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }

    /* renamed from: f */
    public void m161756f(AbstractC39923l<? super T> abstractC39923l) {
        NBSRunnableInstrumentation.preRunMethod(this);
        this.f144417a.call(new a(abstractC39923l, this.f144418b));
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
