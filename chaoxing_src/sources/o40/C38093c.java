package o40;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.reactivex.AbstractC34354h0;
import io.reactivex.disposables.C34341c;
import io.reactivex.disposables.InterfaceC34340b;
import java.util.concurrent.TimeUnit;
import w40.C41128a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o40.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38093c extends AbstractC34354h0 {

    /* renamed from: c */
    public final Handler f140674c;

    /* renamed from: d */
    public final boolean f140675d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o40.c$a */
    public static final class a extends AbstractC34354h0.c {

        /* renamed from: a */
        public final Handler f140676a;

        /* renamed from: b */
        public final boolean f140677b;

        /* renamed from: c */
        public volatile boolean f140678c;

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.f140678c = true;
            this.f140676a.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.f140678c;
        }

        @Override // io.reactivex.AbstractC34354h0.c
        @SuppressLint({"NewApi"})
        public InterfaceC34340b schedule(Runnable runnable, long j11, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f140678c) {
                return C34341c.m137945a();
            }
            b bVar = new b(this.f140676a, C41128a.m166355b0(runnable));
            Message messageObtain = Message.obtain(this.f140676a, bVar);
            messageObtain.obj = this;
            if (this.f140677b) {
                messageObtain.setAsynchronous(true);
            }
            this.f140676a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j11));
            if (!this.f140678c) {
                return bVar;
            }
            this.f140676a.removeCallbacks(bVar);
            return C34341c.m137945a();
        }

        public a(Handler handler, boolean z11) {
            this.f140676a = handler;
            this.f140677b = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: o40.c$b */
    public static final class b implements Runnable, InterfaceC34340b {
        private final Runnable delegate;
        private volatile boolean disposed;
        private final Handler handler;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Handler handler, Runnable runnable) {
            this.handler = handler;
            this.delegate = runnable;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public void dispose() {
            this.handler.removeCallbacks(this);
            this.disposed = true;
        }

        @Override // io.reactivex.disposables.InterfaceC34340b
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                this.delegate.run();
            } catch (Throwable th2) {
                C41128a.m166350Y(th2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // io.reactivex.AbstractC34354h0
    /* renamed from: d */
    public AbstractC34354h0.c mo137964d() {
        return new a(this.f140674c, this.f140675d);
    }

    @Override // io.reactivex.AbstractC34354h0
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public InterfaceC34340b mo137967g(Runnable runnable, long j11, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.f140674c, C41128a.m166355b0(runnable));
        Message messageObtain = Message.obtain(this.f140674c, bVar);
        if (this.f140675d) {
            messageObtain.setAsynchronous(true);
        }
        this.f140674c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j11));
        return bVar;
    }

    public C38093c(Handler handler, boolean z11) {
        this.f140674c = handler;
        this.f140675d = z11;
    }
}
