package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.C2653b;
import anet.channel.request.C2660b;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.C2759g;
import anetwork.channel.entity.C2763k;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p771n.C37824a;
import p796o.C38032b;
import p904r.C39360c;
import p904r.InterfaceC39358a;
import p904r.InterfaceC39359b;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2779m {

    /* renamed from: a */
    public C2778l f2707a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.unified.m$a */
    public class a implements InterfaceC39359b.a {

        /* renamed from: a */
        public int f2708a;

        /* renamed from: b */
        public Request f2709b;

        /* renamed from: c */
        public InterfaceC39358a f2710c;

        public a(int i11, Request request, InterfaceC39358a interfaceC39358a) {
            this.f2708a = i11;
            this.f2709b = request;
            this.f2710c = interfaceC39358a;
        }

        @Override // p904r.InterfaceC39359b.a
        /* renamed from: a */
        public Future mo2854a(Request request, InterfaceC39358a interfaceC39358a) {
            if (C2779m.this.f2707a.f2704d.get()) {
                ALog.m2655i("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", request.getSeq(), new Object[0]);
                return null;
            }
            if (this.f2708a < C39360c.m160111d()) {
                return C39360c.m160110c(this.f2708a).m160107a(C2779m.this.new a(this.f2708a + 1, request, interfaceC39358a));
            }
            C2779m.this.f2707a.f2701a.m2808c(request);
            C2779m.this.f2707a.f2702b = interfaceC39358a;
            Cache cacheM155587c = C38032b.m156687n() ? C37824a.m155587c(C2779m.this.f2707a.f2701a.m2817l(), C2779m.this.f2707a.f2701a.m2818m()) : null;
            C2778l c2778l = C2779m.this.f2707a;
            c2778l.f2705e = cacheM155587c != null ? new C2769c(c2778l, cacheM155587c) : new C2773g(c2778l, null, null);
            C2779m.this.f2707a.f2705e.run();
            C2779m.this.m2853d();
            return null;
        }

        @Override // p904r.InterfaceC39359b.a
        public InterfaceC39358a callback() {
            return this.f2710c;
        }

        @Override // p904r.InterfaceC39359b.a
        public Request request() {
            return this.f2709b;
        }
    }

    /* renamed from: c */
    public void m2852c() {
        if (this.f2707a.f2704d.compareAndSet(false, true)) {
            ALog.m2654e("anet.UnifiedRequestTask", "task cancelled", this.f2707a.f2703c, "URL", this.f2707a.f2701a.m2816k().simpleUrlString());
            RequestStatistic requestStatistic = this.f2707a.f2701a.f2642f;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = ErrorConstant.ERROR_REQUEST_CANCEL;
                requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_REQUEST_CANCEL);
                requestStatistic.rspEnd = System.currentTimeMillis();
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_REQUEST_CANCEL, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    C2653b.m2465a().m2470a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f2707a.m2849b();
            this.f2707a.m2848a();
            this.f2707a.f2702b.mo2803b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_CANCEL, (String) null, this.f2707a.f2701a.m2806a()));
        }
    }

    /* renamed from: d */
    public final void m2853d() {
        this.f2707a.f2706f = ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2782p(this), this.f2707a.f2701a.m2810e(), TimeUnit.MILLISECONDS);
    }

    public C2779m(C2763k c2763k, C2759g c2759g) {
        c2759g.m2805e(c2763k.f2645i);
        this.f2707a = new C2778l(c2763k, c2759g);
    }

    /* renamed from: a */
    public Future m2851a() {
        boolean z11;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f2707a.f2701a.f2642f.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f2707a.f2701a.f2642f.start = jCurrentTimeMillis;
        C2763k c2763k = this.f2707a.f2701a;
        c2763k.f2642f.isReqSync = c2763k.m2813h();
        RequestStatistic requestStatistic = this.f2707a.f2701a.f2642f;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z11 = true;
        } else {
            z11 = false;
        }
        requestStatistic.isReqMain = z11;
        try {
            C2763k c2763k2 = this.f2707a.f2701a;
            c2763k2.f2642f.netReqStart = Long.valueOf(c2763k2.m2807b(C40111a.f146205o)).longValue();
        } catch (Exception unused) {
        }
        String strM2807b = this.f2707a.f2701a.m2807b(C40111a.f146206p);
        if (!TextUtils.isEmpty(strM2807b)) {
            this.f2707a.f2701a.f2642f.traceId = strM2807b;
        }
        String strM2807b2 = this.f2707a.f2701a.m2807b(C40111a.f146207q);
        C2763k c2763k3 = this.f2707a.f2701a;
        RequestStatistic requestStatistic2 = c2763k3.f2642f;
        requestStatistic2.process = strM2807b2;
        requestStatistic2.pTraceId = c2763k3.m2807b(C40111a.f146208r);
        C2778l c2778l = this.f2707a;
        ALog.m2654e("anet.UnifiedRequestTask", "[traceId:" + strM2807b + "]start", c2778l.f2703c, "bizId", c2778l.f2701a.m2806a().getBizId(), "processFrom", strM2807b2, "url", this.f2707a.f2701a.m2817l());
        if (C38032b.m156695v(this.f2707a.f2701a.m2816k())) {
            C2770d c2770d = new C2770d(this.f2707a);
            this.f2707a.f2705e = c2770d;
            c2770d.f2659a = new C2660b(ThreadPoolExecutorFactory.submitBackupTask(new RunnableC2780n(this)), this.f2707a.f2701a.m2806a().getSeq());
            m2853d();
            return new FutureC2772f(this);
        }
        ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2781o(this), ThreadPoolExecutorFactory.Priority.HIGH);
        return new FutureC2772f(this);
    }
}
