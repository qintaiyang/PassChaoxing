package anetwork.channel.unified;

import android.os.Looper;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.C2458b;
import anet.channel.request.C2465b;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.ErrorConstant;
import anetwork.channel.aidl.DefaultFinishEvent;
import anetwork.channel.cache.Cache;
import anetwork.channel.entity.C2564g;
import anetwork.channel.entity.C2568k;
import com.arthenica.ffmpegkit.C4023g;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p281n.C6254a;
import p291o.C6301b;
import p326r.C6727c;
import p326r.InterfaceC6725a;
import p326r.InterfaceC6726b;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anetwork.channel.unified.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2584m {

    /* renamed from: a */
    public C2583l f1977a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anetwork.channel.unified.m$a */
    public class a implements InterfaceC6726b.a {

        /* renamed from: a */
        public int f1978a;

        /* renamed from: b */
        public Request f1979b;

        /* renamed from: c */
        public InterfaceC6725a f1980c;

        public a(int i9, Request request, InterfaceC6725a interfaceC6725a) {
            this.f1978a = i9;
            this.f1979b = request;
            this.f1980c = interfaceC6725a;
        }

        @Override // p326r.InterfaceC6726b.a
        /* renamed from: a */
        public Future mo1918a(Request request, InterfaceC6725a interfaceC6725a) {
            if (C2584m.this.f1977a.f1974d.get()) {
                ALog.m1719i("anet.UnifiedRequestTask", "request canneled or timeout in processing interceptor", request.getSeq(), new Object[0]);
                return null;
            }
            if (this.f1978a < C6727c.m22136d()) {
                return C6727c.m22135c(this.f1978a).m22132a(C2584m.this.new a(this.f1978a + 1, request, interfaceC6725a));
            }
            C2584m.this.f1977a.f1971a.m1872c(request);
            C2584m.this.f1977a.f1972b = interfaceC6725a;
            Cache cacheM20788c = C6301b.m21038n() ? C6254a.m20788c(C2584m.this.f1977a.f1971a.m1881l(), C2584m.this.f1977a.f1971a.m1882m()) : null;
            C2583l c2583l = C2584m.this.f1977a;
            c2583l.f1975e = cacheM20788c != null ? new C2574c(c2583l, cacheM20788c) : new C2578g(c2583l, null, null);
            C2584m.this.f1977a.f1975e.run();
            C2584m.this.m1917d();
            return null;
        }

        @Override // p326r.InterfaceC6726b.a
        public InterfaceC6725a callback() {
            return this.f1980c;
        }

        @Override // p326r.InterfaceC6726b.a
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
                    C2458b.m1529a().m1534a(requestStatistic.sendStart, requestStatistic.rspEnd, requestStatistic.recDataSize);
                }
            }
            this.f1977a.m1913b();
            this.f1977a.m1912a();
            this.f1977a.f1972b.mo1867b(new DefaultFinishEvent(ErrorConstant.ERROR_REQUEST_CANCEL, (String) null, this.f1977a.f1971a.m1870a()));
        }
    }

    /* renamed from: d */
    public final void m1917d() {
        this.f1977a.f1976f = ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2587p(this), this.f1977a.f1971a.m1874e(), TimeUnit.MILLISECONDS);
    }

    public C2584m(C2568k c2568k, C2564g c2564g) {
        c2564g.m1869e(c2568k.f1915i);
        this.f1977a = new C2583l(c2568k, c2564g);
    }

    /* renamed from: a */
    public Future m1915a() {
        boolean z9;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f1977a.f1971a.f1912f.reqServiceTransmissionEnd = jCurrentTimeMillis;
        this.f1977a.f1971a.f1912f.start = jCurrentTimeMillis;
        C2568k c2568k = this.f1977a.f1971a;
        c2568k.f1912f.isReqSync = c2568k.m1877h();
        RequestStatistic requestStatistic = this.f1977a.f1971a.f1912f;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            z9 = true;
        } else {
            z9 = false;
        }
        requestStatistic.isReqMain = z9;
        try {
            C2568k c2568k2 = this.f1977a.f1971a;
            c2568k2.f1912f.netReqStart = Long.valueOf(c2568k2.m1871b(C7227a.f22675o)).longValue();
        } catch (Exception unused) {
        }
        String strM1871b = this.f1977a.f1971a.m1871b(C7227a.f22676p);
        if (!TextUtils.isEmpty(strM1871b)) {
            this.f1977a.f1971a.f1912f.traceId = strM1871b;
        }
        String strM1871b2 = this.f1977a.f1971a.m1871b(C7227a.f22677q);
        C2568k c2568k3 = this.f1977a.f1971a;
        RequestStatistic requestStatistic2 = c2568k3.f1912f;
        requestStatistic2.process = strM1871b2;
        requestStatistic2.pTraceId = c2568k3.m1871b(C7227a.f22678r);
        String str = "[traceId:" + strM1871b + "]" + C4023g.f8162d;
        C2583l c2583l = this.f1977a;
        ALog.m1718e("anet.UnifiedRequestTask", str, c2583l.f1973c, "bizId", c2583l.f1971a.m1870a().getBizId(), "processFrom", strM1871b2, "url", this.f1977a.f1971a.m1881l());
        if (C6301b.m21046v(this.f1977a.f1971a.m1880k())) {
            C2575d c2575d = new C2575d(this.f1977a);
            this.f1977a.f1975e = c2575d;
            c2575d.f1929a = new C2465b(ThreadPoolExecutorFactory.submitBackupTask(new RunnableC2585n(this)), this.f1977a.f1971a.m1870a().getSeq());
            m1917d();
            return new FutureC2577f(this);
        }
        ThreadPoolExecutorFactory.submitPriorityTask(new RunnableC2586o(this), ThreadPoolExecutorFactory.Priority.HIGH);
        return new FutureC2577f(this);
    }
}
