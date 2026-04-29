package o40;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import java.util.concurrent.Callable;
import n40.C37874a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o40.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38092b {

    /* renamed from: a */
    public static final AbstractC34354h0 f140672a = C37874a.m155851f(new a());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: o40.b$a */
    public static class a implements Callable<AbstractC34354h0> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0Call = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0Call;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public AbstractC34354h0 call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC34354h0 abstractC34354h0 = b.f140673a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return abstractC34354h0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o40.b$b */
    public static final class b {

        /* renamed from: a */
        public static final AbstractC34354h0 f140673a = new C38093c(new Handler(Looper.getMainLooper()), false);
    }

    /* renamed from: a */
    public static AbstractC34354h0 m156821a(Looper looper) {
        return m156822b(looper, false);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static AbstractC34354h0 m156822b(Looper looper, boolean z11) {
        if (looper == null) {
            throw new NullPointerException("looper == null");
        }
        int i11 = Build.VERSION.SDK_INT;
        if (z11 && i11 < 22) {
            Message messageObtain = Message.obtain();
            try {
                messageObtain.setAsynchronous(true);
            } catch (NoSuchMethodError unused) {
                z11 = false;
            }
            messageObtain.recycle();
        }
        return new C38093c(new Handler(looper), z11);
    }

    /* renamed from: c */
    public static AbstractC34354h0 m156823c() {
        return C37874a.m155852g(f140672a);
    }

    public C38092b() {
        throw new AssertionError("No instances.");
    }
}
