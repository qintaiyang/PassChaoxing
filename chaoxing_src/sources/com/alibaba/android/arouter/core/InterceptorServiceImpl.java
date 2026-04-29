package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3736d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p729l0.C37286a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Route(path = "/arouter/service/interceptor")
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class InterceptorServiceImpl implements InterceptorService {

    /* renamed from: a */
    public static boolean f7350a;

    /* renamed from: b */
    public static final Object f7351b = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.android.arouter.core.InterceptorServiceImpl$a */
    public class RunnableC3724a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterceptorCallback val$callback;
        final /* synthetic */ Postcard val$postcard;

        public RunnableC3724a(Postcard postcard, InterceptorCallback interceptorCallback) {
            this.val$postcard = postcard;
            this.val$callback = interceptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C37286a c37286a = new C37286a(C3730d.f7364f.size());
            try {
                InterceptorServiceImpl.m9654o(0, c37286a, this.val$postcard);
                c37286a.await(this.val$postcard.getTimeout(), TimeUnit.SECONDS);
                if (c37286a.getCount() > 0) {
                    this.val$callback.onInterrupt(new HandlerException("The interceptor processing timed out."));
                } else if (this.val$postcard.getTag() != null) {
                    this.val$callback.onInterrupt((Throwable) this.val$postcard.getTag());
                } else {
                    this.val$callback.onContinue(this.val$postcard);
                }
            } catch (Exception e11) {
                this.val$callback.onInterrupt(e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.android.arouter.core.InterceptorServiceImpl$b */
    public class C3725b implements InterceptorCallback {

        /* renamed from: a */
        public final /* synthetic */ C37286a f7352a;

        /* renamed from: b */
        public final /* synthetic */ int f7353b;

        /* renamed from: c */
        public final /* synthetic */ Postcard f7354c;

        public C3725b(C37286a c37286a, int i11, Postcard postcard) {
            this.f7352a = c37286a;
            this.f7353b = i11;
            this.f7354c = postcard;
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onContinue(Postcard postcard) {
            this.f7352a.countDown();
            InterceptorServiceImpl.m9654o(this.f7353b + 1, this.f7352a, postcard);
        }

        @Override // com.alibaba.android.arouter.facade.callback.InterceptorCallback
        public void onInterrupt(Throwable th2) {
            Postcard postcard = this.f7354c;
            if (th2 == null) {
                th2 = new HandlerException("No message.");
            }
            postcard.setTag(th2);
            this.f7352a.m153250a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.android.arouter.core.InterceptorServiceImpl$c */
    public class RunnableC3726c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$context;

        public RunnableC3726c(Context context) {
            this.val$context = context;
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C3736d.m9731b(C3730d.f7363e)) {
                Iterator<Map.Entry<Integer, Class<? extends IInterceptor>>> it = C3730d.f7363e.entrySet().iterator();
                while (it.hasNext()) {
                    Class<? extends IInterceptor> value = it.next().getValue();
                    try {
                        IInterceptor iInterceptorNewInstance = value.getConstructor(null).newInstance(null);
                        iInterceptorNewInstance.init(this.val$context);
                        C3730d.f7364f.add(iInterceptorNewInstance);
                    } catch (Exception e11) {
                        HandlerException handlerException = new HandlerException("ARouter::ARouter init interceptor error! name = [" + value.getName() + "], reason = [" + e11.getMessage() + "]");
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw handlerException;
                    }
                }
                boolean unused = InterceptorServiceImpl.f7350a = true;
                C3731a.f7370e.info("ARouter::", "ARouter interceptors init over.");
                synchronized (InterceptorServiceImpl.f7351b) {
                    try {
                        InterceptorServiceImpl.f7351b.notifyAll();
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }
        }
    }

    /* renamed from: o */
    public static void m9654o(int i11, C37286a c37286a, Postcard postcard) {
        if (i11 < C3730d.f7364f.size()) {
            C3730d.f7364f.get(i11).process(postcard, new C3725b(c37286a, i11, postcard));
        }
    }

    /* renamed from: s */
    public static void m9658s() {
        synchronized (f7351b) {
            while (!f7350a) {
                try {
                    f7351b.wait(10000L);
                } catch (InterruptedException e11) {
                    throw new HandlerException("ARouter::Interceptor init cost too much time error! reason = [" + e11.getMessage() + "]");
                }
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.service.InterceptorService
    public void doInterceptions(Postcard postcard, InterceptorCallback interceptorCallback) {
        if (!C3736d.m9731b(C3730d.f7363e)) {
            interceptorCallback.onContinue(postcard);
            return;
        }
        m9658s();
        if (f7350a) {
            C3729c.f7356b.execute(new RunnableC3724a(postcard, interceptorCallback));
        } else {
            interceptorCallback.onInterrupt(new HandlerException("Interceptors initialization takes too much time."));
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        C3729c.f7356b.execute(new RunnableC3726c(context));
    }
}
