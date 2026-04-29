package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.C2457b;
import anet.channel.request.C2464b;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.C2563g;
import anetwork.channel.entity.C2567k;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p051n.C2893a;
import p052o.C2896b;
import p055r.C2903c;
import p055r.InterfaceC2901a;
import p055r.InterfaceC2902b;
import p057t.C2905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2583m {

    /* renamed from: a */
    public C2582l f1977a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.unified.m$a */
    public class a implements InterfaceC2902b.a {

        /* renamed from: a */
        public int f1978a;

        /* renamed from: b */
        public Request f1979b;

        /* renamed from: c */
        public InterfaceC2901a f1980c;

        public a(int i2, Request request, InterfaceC2901a interfaceC2901a) {
            this.f1978a = i2;
            this.f1979b = request;
            this.f1980c = interfaceC2901a;
        }

        @Override // p055r.InterfaceC2902b.a
        /* renamed from: a */
        public Future mo1918a(Request request, InterfaceC2901a interfaceC2901a) {
            if (C2583m.this.f1977a.f1974d.get()) {
                ALog.m1719i("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", request.getSeq(), new Object[0]);
                return null;
            }
            if (this.f1978a < C2903c.m4221d()) {
                return C2903c.m4220c(this.f1978a).m4217a(C2583m.this.new a(this.f1978a + 1, request, interfaceC2901a));
            }
            C2583m.this.f1977a.f1971a.m1872c(request);
            C2583m.this.f1977a.f1972b = interfaceC2901a;
            Cache cacheM4166c = C2896b.m4204n() ? C2893a.m4166c(C2583m.this.f1977a.f1971a.m1881l(), C2583m.this.f1977a.f1971a.m1882m()) : null;
            C2582l c2582l = C2583m.this.f1977a;
            c2582l.f1975e = cacheM4166c != null ? new C2573c(c2582l, cacheM4166c) : new C2577g(c2582l, null, null);
            C2583m.this.f1977a.f1975e.run();
            C2583m.this.m1917d();
            return null;
        }

        @Override // p055r.InterfaceC2902b.a
        public InterfaceC2901a callback() {
            return this.f1980c;
        }

        @Override // p055r.InterfaceC2902b.a
        public Request request() {
            return this.f1979b;
        }
    }

    /* renamed from: c */
    public void m1916c() {
        if (this.f1977a.f1974d.compareAndSet(false, true)) {
            ALog.m1718e("anet.UnifiedRequestTask", "task cancelled", this.f1977a.f1973c, "URL", this.f1977a.f1971a.m1880k().simpleUrlString());
            RequestStatistic requestStatistic = this.f1977a.f1971a.f1912f;
            if (requestStatistic.isDone.compareAndSet(false, true)) {
                requestStatistic.ret = 2;
                requestStatistic.statusCode = ErrorConstant.ERROR_REQUEST_CANCEL;
                requestStatistic.msg = ErrorConstant.getErrMsg(ErrorConstant.ERROR_REQUEST_CANCEL);
                requestStatistic.rspEnd = System.currentTimeMillis();
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_REQUEST_CANCEL, null, requestStatistic, null));
                if (requestStatistic.recDataSize > 102400) {
                    C2457b.m1529a().m1534a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f1977a.m1913b();
            this.f1977a.m1912a();
            this.f1977a.f1972b.mo1867b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_CANCEL, (String) null, this.f1977a.f1971a.m1870a()));
        }
    }

    /* renamed from: d */
    public final void m1917d() {
        this.f1977a.f1976f = ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2586p(this), this.f1977a.f1971a.m1874e(), TimeUnit.MILLISECONDS);
    }

    public C2583m(C2567k c2567k, C2563g c2563g) {
        c2563g.m1869e(c2567k.f1915i);
        this.f1977a = new C2582l(c2567k, c2563g);
    }

    /* renamed from: a */
    public Future m1915a() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f1977a.f1971a.f1912f.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f1977a.f1971a.f1912f.start = jCurrentTimeMillis;
        C2567k c2567k = this.f1977a.f1971a;
        c2567k.f1912f.isReqSync = c2567k.m1877h();
        RequestStatistic requestStatistic = this.f1977a.f1971a.f1912f;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z = true;
        } else {
            z = false;
        }
        requestStatistic.isReqMain = z;
        try {
            C2567k c2567k2 = this.f1977a.f1971a;
            c2567k2.f1912f.netReqStart = Long.valueOf(c2567k2.m1871b(C2905a.f3886o)).longValue();
        } catch (Exception unused) {
        }
        String strM1871b = this.f1977a.f1971a.m1871b(C2905a.f3887p);
        if (!TextUtils.isEmpty(strM1871b)) {
            this.f1977a.f1971a.f1912f.traceId = strM1871b;
        }
        String strM1871b2 = this.f1977a.f1971a.m1871b(C2905a.f3888q);
        C2567k c2567k3 = this.f1977a.f1971a;
        RequestStatistic requestStatistic2 = c2567k3.f1912f;
        requestStatistic2.process = strM1871b2;
        requestStatistic2.pTraceId = c2567k3.m1871b(C2905a.f3889r);
        C2582l c2582l = this.f1977a;
        ALog.m1718e("anet.UnifiedRequestTask", "[traceId:" + strM1871b + "]start", c2582l.f1973c, "bizId", c2582l.f1971a.m1870a().getBizId(), "processFrom", strM1871b2, "url", this.f1977a.f1971a.m1881l());
        if (C2896b.m4212v(this.f1977a.f1971a.m1880k())) {
            C2574d c2574d = new C2574d(this.f1977a);
            this.f1977a.f1975e = c2574d;
            c2574d.f1929a = new C2464b(ThreadPoolExecutorFactory.submitBackupTask(new RunnableC2584n(this)), this.f1977a.f1971a.m1870a().getSeq());
            m1917d();
            return new FutureC2576f(this);
        }
        ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2585o(this), ThreadPoolExecutorFactory.Priority.HIGH);
        return new FutureC2576f(this);
    }
}
