package anet.channel;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.C2638a;
import anet.channel.entity.C2640c;
import anet.channel.entity.ConnType;
import anet.channel.entity.EventType;
import anet.channel.session.C2670d;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.AlarmObject;
import anet.channel.statist.SessionConnStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2708d;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.C2717c;
import anet.channel.util.C2720f;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpUrl;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.C30255j;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30836f;
import io.socket.engineio.client.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class SessionRequest {

    /* renamed from: a */
    SessionCenter f1991a;

    /* renamed from: b */
    C2630e f1992b;

    /* renamed from: c */
    SessionInfo f1993c;

    /* renamed from: e */
    volatile Session f1995e;

    /* renamed from: i */
    private String f1999i;

    /* renamed from: j */
    private String f2000j;

    /* renamed from: k */
    private volatile Future f2001k;

    /* renamed from: d */
    volatile boolean f1994d = false;

    /* renamed from: f */
    volatile boolean f1996f = false;

    /* renamed from: g */
    HashMap<SessionGetCallback, RunnableC2598c> f1997g = new HashMap<>();

    /* renamed from: h */
    SessionConnStat f1998h = null;

    /* renamed from: l */
    private Object f2002l = new Object();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IConnCb {
        void onDisConnect(Session session, long j11, int i11);

        void onFailed(Session session, long j11, int i11, int i12);

        void onSuccess(Session session, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.SessionRequest$a */
    public class C2596a implements IConnCb {

        /* renamed from: a */
        boolean f2003a = false;

        /* renamed from: c */
        private Context f2005c;

        /* renamed from: d */
        private List<C2638a> f2006d;

        /* renamed from: e */
        private C2638a f2007e;

        @Override // anet.channel.SessionRequest.IConnCb
        public void onFailed(Session session, long j11, int i11, int i12) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.SessionRequest", "Connect failed", this.f2007e.m2454h(), C30836f.f118337aC, session, "host", SessionRequest.this.m2368a(), "isHandleFinish", Boolean.valueOf(this.f2003a));
            }
            if (SessionRequest.this.f1996f) {
                SessionRequest.this.f1996f = false;
                return;
            }
            if (this.f2003a) {
                return;
            }
            this.f2003a = true;
            SessionRequest sessionRequest = SessionRequest.this;
            sessionRequest.f1992b.m2427b(sessionRequest, session);
            if (!session.f1973u || !NetworkStatusHelper.isConnected() || this.f2006d.isEmpty()) {
                SessionRequest.this.m2379c();
                SessionRequest.this.m2372a(session, i11, i12);
                synchronized (SessionRequest.this.f1997g) {
                    try {
                        for (Map.Entry<SessionGetCallback, RunnableC2598c> entry : SessionRequest.this.f1997g.entrySet()) {
                            RunnableC2598c value = entry.getValue();
                            if (value.f2011b.compareAndSet(false, true)) {
                                ThreadPoolExecutorFactory.removeScheduleTask(value);
                                entry.getKey().onSessionGetFail();
                            }
                        }
                        SessionRequest.this.f1997g.clear();
                    } finally {
                    }
                }
                return;
            }
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.SessionRequest", "use next connInfo to create session", this.f2007e.m2454h(), "host", SessionRequest.this.m2368a());
            }
            C2638a c2638a = this.f2007e;
            if (c2638a.f2106b == c2638a.f2107c && (i12 == -2003 || i12 == -2410)) {
                ListIterator<C2638a> listIterator = this.f2006d.listIterator();
                while (listIterator.hasNext()) {
                    if (session.getIp().equals(listIterator.next().f2105a.getIp())) {
                        listIterator.remove();
                    }
                }
            }
            if (C2708d.m2647b(session.getIp())) {
                ListIterator<C2638a> listIterator2 = this.f2006d.listIterator();
                while (listIterator2.hasNext()) {
                    if (C2708d.m2647b(listIterator2.next().f2105a.getIp())) {
                        listIterator2.remove();
                    }
                }
            }
            if (!this.f2006d.isEmpty()) {
                C2638a c2638aRemove = this.f2006d.remove(0);
                SessionRequest sessionRequest2 = SessionRequest.this;
                Context context = this.f2005c;
                sessionRequest2.m2363a(context, c2638aRemove, sessionRequest2.new C2596a(context, this.f2006d, c2638aRemove), c2638aRemove.m2454h());
                return;
            }
            SessionRequest.this.m2379c();
            SessionRequest.this.m2372a(session, i11, i12);
            synchronized (SessionRequest.this.f1997g) {
                try {
                    for (Map.Entry<SessionGetCallback, RunnableC2598c> entry2 : SessionRequest.this.f1997g.entrySet()) {
                        RunnableC2598c value2 = entry2.getValue();
                        if (value2.f2011b.compareAndSet(false, true)) {
                            ThreadPoolExecutorFactory.removeScheduleTask(value2);
                            entry2.getKey().onSessionGetFail();
                        }
                    }
                    SessionRequest.this.f1997g.clear();
                } finally {
                }
            }
        }

        public C2596a(Context context, List<C2638a> list, C2638a c2638a) {
            this.f2005c = context;
            this.f2006d = list;
            this.f2007e = c2638a;
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onSuccess(Session session, long j11) {
            ALog.m2652d("awcn.SessionRequest", "Connect Success", this.f2007e.m2454h(), C30836f.f118337aC, session, "host", SessionRequest.this.m2368a());
            try {
                if (SessionRequest.this.f1996f) {
                    SessionRequest.this.f1996f = false;
                    session.close(false);
                    return;
                }
                SessionRequest sessionRequest = SessionRequest.this;
                sessionRequest.f1992b.m2426a(sessionRequest, session);
                SessionRequest.this.m2371a(session);
                synchronized (SessionRequest.this.f1997g) {
                    try {
                        for (Map.Entry<SessionGetCallback, RunnableC2598c> entry : SessionRequest.this.f1997g.entrySet()) {
                            RunnableC2598c value = entry.getValue();
                            if (value.f2011b.compareAndSet(false, true)) {
                                ThreadPoolExecutorFactory.removeScheduleTask(value);
                                entry.getKey().onSessionGetSuccess(session);
                            }
                        }
                        SessionRequest.this.f1997g.clear();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                ALog.m2653e("awcn.SessionRequest", "[onSuccess]:", this.f2007e.m2454h(), e11, new Object[0]);
            } finally {
                SessionRequest.this.m2379c();
            }
        }

        @Override // anet.channel.SessionRequest.IConnCb
        public void onDisConnect(Session session, long j11, int i11) {
            int accsReconnectionDelayPeriod;
            SessionInfo sessionInfo;
            boolean zIsAppBackground = GlobalAppRuntimeInfo.isAppBackground();
            ALog.m2652d("awcn.SessionRequest", "Connect Disconnect", this.f2007e.m2454h(), C30836f.f118337aC, session, "host", SessionRequest.this.m2368a(), "appIsBg", Boolean.valueOf(zIsAppBackground), "isHandleFinish", Boolean.valueOf(this.f2003a));
            SessionRequest sessionRequest = SessionRequest.this;
            sessionRequest.f1992b.m2427b(sessionRequest, session);
            if (!this.f2003a) {
                this.f2003a = true;
                if (session.f1972t) {
                    if (zIsAppBackground && ((sessionInfo = SessionRequest.this.f1993c) == null || !sessionInfo.isAccs || AwcnConfig.isAccsSessionCreateForbiddenInBg())) {
                        ALog.m2654e("awcn.SessionRequest", "[onDisConnect]app background, don't Recreate", this.f2007e.m2454h(), C30836f.f118337aC, session);
                        return;
                    }
                    if (!NetworkStatusHelper.isConnected()) {
                        ALog.m2654e("awcn.SessionRequest", "[onDisConnect]no network, don't Recreate", this.f2007e.m2454h(), C30836f.f118337aC, session);
                        return;
                    }
                    try {
                        ALog.m2652d("awcn.SessionRequest", "session disconnected, try to recreate session", this.f2007e.m2454h(), new Object[0]);
                        SessionInfo sessionInfo2 = SessionRequest.this.f1993c;
                        if (sessionInfo2 != null && sessionInfo2.isAccs) {
                            accsReconnectionDelayPeriod = AwcnConfig.getAccsReconnectionDelayPeriod();
                        } else {
                            accsReconnectionDelayPeriod = 10000;
                        }
                        ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2649i(this, session), (long) (Math.random() * accsReconnectionDelayPeriod), TimeUnit.MILLISECONDS);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anet.channel.SessionRequest$b */
    public class RunnableC2597b implements Runnable {

        /* renamed from: a */
        String f2008a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC2597b(String str) {
            this.f2008a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (SessionRequest.this.f1994d) {
                ALog.m2654e("awcn.SessionRequest", "Connecting timeout!!! reset status!", this.f2008a, new Object[0]);
                SessionConnStat sessionConnStat = SessionRequest.this.f1998h;
                sessionConnStat.ret = 2;
                sessionConnStat.totalTime = System.currentTimeMillis() - SessionRequest.this.f1998h.start;
                if (SessionRequest.this.f1995e != null) {
                    SessionRequest.this.f1995e.f1973u = false;
                    SessionRequest.this.f1995e.close();
                    SessionRequest sessionRequest = SessionRequest.this;
                    sessionRequest.f1998h.syncValueFromSession(sessionRequest.f1995e);
                }
                AppMonitor.getInstance().commitStat(SessionRequest.this.f1998h);
                SessionRequest.this.m2375a(false);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: anet.channel.SessionRequest$c */
    public class RunnableC2598c implements Runnable {

        /* renamed from: a */
        SessionGetCallback f2010a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: b */
        AtomicBoolean f2011b = new AtomicBoolean(false);

        public RunnableC2598c(SessionGetCallback sessionGetCallback) {
            this.f2010a = null;
            this.f2010a = sessionGetCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f2011b.compareAndSet(false, true)) {
                ALog.m2654e("awcn.SessionRequest", "get session timeout", null, new Object[0]);
                synchronized (SessionRequest.this.f1997g) {
                    try {
                        SessionRequest.this.f1997g.remove(this.f2010a);
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
                this.f2010a.onSessionGetFail();
            }
        }
    }

    /* renamed from: b */
    public synchronized void m2377b(Context context, int i11, String str, SessionGetCallback sessionGetCallback, long j11) {
        Session sessionM2423a = this.f1992b.m2423a(this, i11);
        if (sessionM2423a != null) {
            ALog.m2652d("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            sessionGetCallback.onSessionGetSuccess(sessionM2423a);
            return;
        }
        String strM2666a = TextUtils.isEmpty(str) ? C2720f.m2666a(null) : str;
        ALog.m2652d("awcn.SessionRequest", "SessionRequest start", strM2666a, "host", this.f1999i, "type", Integer.valueOf(i11));
        if (this.f1994d) {
            ALog.m2652d("awcn.SessionRequest", "session connecting", strM2666a, "host", m2368a());
            if (m2376b() == i11) {
                RunnableC2598c runnableC2598c = new RunnableC2598c(sessionGetCallback);
                synchronized (this.f1997g) {
                    this.f1997g.put(sessionGetCallback, runnableC2598c);
                }
                ThreadPoolExecutorFactory.submitScheduledTask(runnableC2598c, j11, TimeUnit.MILLISECONDS);
            } else {
                sessionGetCallback.onSessionGetFail();
            }
            return;
        }
        m2375a(true);
        this.f2001k = ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2597b(strM2666a), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.f1998h = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.isConnected()) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.SessionRequest", "network is not available, can't create session", strM2666a, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()));
            }
            m2379c();
            throw new RuntimeException("no network");
        }
        List<IConnStrategy> listM2361a = m2361a(i11, strM2666a);
        if (listM2361a.isEmpty()) {
            ALog.m2655i("awcn.SessionRequest", "no avalible strategy, can't create session", strM2666a, "host", this.f1999i, "type", Integer.valueOf(i11));
            m2379c();
            throw new NoAvailStrategyException("no avalible strategy");
        }
        List<C2638a> listM2362a = m2362a(listM2361a, strM2666a);
        try {
            C2638a c2638aRemove = listM2362a.remove(0);
            m2363a(context, c2638aRemove, new C2596a(context, listM2362a, c2638aRemove), c2638aRemove.m2454h());
            RunnableC2598c runnableC2598c2 = new RunnableC2598c(sessionGetCallback);
            synchronized (this.f1997g) {
                this.f1997g.put(sessionGetCallback, runnableC2598c2);
            }
            ThreadPoolExecutorFactory.submitScheduledTask(runnableC2598c2, j11, TimeUnit.MILLISECONDS);
        } catch (Throwable unused) {
            m2379c();
        }
        return;
    }

    /* renamed from: c */
    public void m2379c() {
        m2375a(false);
        synchronized (this.f2002l) {
            this.f2002l.notifyAll();
        }
    }

    /* renamed from: a */
    public String m2368a() {
        return this.f1999i;
    }

    public SessionRequest(String str, SessionCenter sessionCenter) {
        this.f1999i = str;
        String strSubstring = str.substring(str.indexOf(HttpConstant.SCHEME_SPLIT) + 3);
        this.f2000j = strSubstring;
        this.f1991a = sessionCenter;
        this.f1993c = sessionCenter.f1986g.m2392b(strSubstring);
        this.f1992b = sessionCenter.f1984e;
    }

    /* renamed from: a */
    public void m2375a(boolean z11) {
        this.f1994d = z11;
        if (z11) {
            return;
        }
        if (this.f2001k != null) {
            this.f2001k.cancel(true);
            this.f2001k = null;
        }
        this.f1995e = null;
    }

    /* renamed from: c */
    private void m2367c(Session session, int i11, String str) {
        SessionInfo sessionInfo = this.f1993c;
        if (sessionInfo == null || !sessionInfo.isAccs) {
            return;
        }
        ALog.m2654e("awcn.SessionRequest", "sendConnectInfoToAccsByCallBack", null, new Object[0]);
        Intent intent = new Intent(Constants.ACTION_ACCS_CONNECT_INFO);
        intent.putExtra("command", 103);
        intent.putExtra("host", session.getHost());
        intent.putExtra(Constants.KEY_CENTER_HOST, true);
        boolean zIsAvailable = session.isAvailable();
        if (!zIsAvailable) {
            intent.putExtra(Constants.KEY_ERROR_CODE, i11);
            intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
        }
        intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
        intent.putExtra(Constants.KEY_TYPE_INAPP, true);
        this.f1991a.f1987h.notifyListener(intent);
    }

    /* renamed from: a */
    public synchronized void m2370a(Context context, int i11, String str, SessionGetCallback sessionGetCallback, long j11) {
        Session sessionM2423a = this.f1992b.m2423a(this, i11);
        if (sessionM2423a != null) {
            ALog.m2652d("awcn.SessionRequest", "Available Session exist!!!", str, new Object[0]);
            if (sessionGetCallback != null) {
                sessionGetCallback.onSessionGetSuccess(sessionM2423a);
            }
            return;
        }
        String strM2666a = TextUtils.isEmpty(str) ? C2720f.m2666a(null) : str;
        ALog.m2652d("awcn.SessionRequest", "SessionRequest start", strM2666a, "host", this.f1999i, "type", Integer.valueOf(i11));
        if (this.f1994d) {
            ALog.m2652d("awcn.SessionRequest", "session connecting", strM2666a, "host", m2368a());
            if (sessionGetCallback != null) {
                if (m2376b() == i11) {
                    RunnableC2598c runnableC2598c = new RunnableC2598c(sessionGetCallback);
                    synchronized (this.f1997g) {
                        this.f1997g.put(sessionGetCallback, runnableC2598c);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(runnableC2598c, j11, TimeUnit.MILLISECONDS);
                } else {
                    sessionGetCallback.onSessionGetFail();
                }
            }
            return;
        }
        m2375a(true);
        this.f2001k = ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2597b(strM2666a), 45L, TimeUnit.SECONDS);
        SessionConnStat sessionConnStat = new SessionConnStat();
        this.f1998h = sessionConnStat;
        sessionConnStat.start = System.currentTimeMillis();
        if (!NetworkStatusHelper.isConnected()) {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.SessionRequest", "network is not available, can't create session", strM2666a, "isConnected", Boolean.valueOf(NetworkStatusHelper.isConnected()));
            }
            m2379c();
            throw new RuntimeException("no network");
        }
        List<IConnStrategy> listM2361a = m2361a(i11, strM2666a);
        if (!listM2361a.isEmpty()) {
            List<C2638a> listM2362a = m2362a(listM2361a, strM2666a);
            try {
                C2638a c2638aRemove = listM2362a.remove(0);
                m2363a(context, c2638aRemove, new C2596a(context, listM2362a, c2638aRemove), c2638aRemove.m2454h());
                if (sessionGetCallback != null) {
                    RunnableC2598c runnableC2598c2 = new RunnableC2598c(sessionGetCallback);
                    synchronized (this.f1997g) {
                        this.f1997g.put(sessionGetCallback, runnableC2598c2);
                    }
                    ThreadPoolExecutorFactory.submitScheduledTask(runnableC2598c2, j11, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable unused) {
                m2379c();
            }
            return;
        }
        ALog.m2655i("awcn.SessionRequest", "no avalible strategy, can't create session", strM2666a, "host", this.f1999i, "type", Integer.valueOf(i11));
        m2379c();
        throw new NoAvailStrategyException("no avalible strategy");
    }

    /* renamed from: b */
    public void m2378b(boolean z11) {
        ALog.m2652d("awcn.SessionRequest", "closeSessions", this.f1991a.f1982c, "host", this.f1999i, "autoCreate", Boolean.valueOf(z11));
        if (!z11 && this.f1995e != null) {
            this.f1995e.f1973u = false;
            this.f1995e.close(false);
        }
        List<Session> listM2425a = this.f1992b.m2425a(this);
        if (listM2425a != null) {
            for (Session session : listM2425a) {
                if (session != null) {
                    session.close(z11);
                }
            }
        }
    }

    /* renamed from: a */
    public void m2371a(Session session) {
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = C30777bt.f118028by;
        alarmObject.arg = this.f1999i;
        alarmObject.isSuccess = true;
        AppMonitor.getInstance().commitAlarm(alarmObject);
        this.f1998h.syncValueFromSession(session);
        SessionConnStat sessionConnStat = this.f1998h;
        sessionConnStat.ret = 1;
        sessionConnStat.totalTime = System.currentTimeMillis() - this.f1998h.start;
        AppMonitor.getInstance().commitStat(this.f1998h);
    }

    /* renamed from: b */
    public int m2376b() {
        Session session = this.f1995e;
        if (session != null) {
            return session.f1962j.getType();
        }
        return -1;
    }

    /* renamed from: b */
    private void m2366b(Session session, int i11, String str) {
        SessionInfo sessionInfo;
        Context context = GlobalAppRuntimeInfo.getContext();
        if (context == null || (sessionInfo = this.f1993c) == null || !sessionInfo.isAccs) {
            return;
        }
        ALog.m2654e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, new Object[0]);
        try {
            Intent intent = new Intent(Constants.ACTION_RECEIVE);
            intent.setPackage(context.getPackageName());
            intent.setClassName(context, C30255j.msgService);
            intent.putExtra("command", 103);
            intent.putExtra("host", session.getHost());
            intent.putExtra(Constants.KEY_CENTER_HOST, true);
            boolean zIsAvailable = session.isAvailable();
            if (!zIsAvailable) {
                intent.putExtra(Constants.KEY_ERROR_CODE, i11);
                intent.putExtra(Constants.KEY_ERROR_DETAIL, str);
            }
            intent.putExtra(Constants.KEY_CONNECT_AVAILABLE, zIsAvailable);
            intent.putExtra(Constants.KEY_TYPE_INAPP, true);
            if (Build.VERSION.SDK_INT >= 26) {
                context.bindService(intent, new ServiceConnectionC2645h(this, intent, context), 1);
            } else {
                context.startService(intent);
            }
        } catch (Throwable th2) {
            ALog.m2653e("awcn.SessionRequest", "sendConnectInfoToAccsByService", null, th2, new Object[0]);
        }
    }

    /* renamed from: a */
    public void m2372a(Session session, int i11, int i12) {
        if (256 != i11 || i12 == -2613 || i12 == -2601) {
            return;
        }
        AlarmObject alarmObject = new AlarmObject();
        alarmObject.module = "networkPrefer";
        alarmObject.modulePoint = C30777bt.f118028by;
        alarmObject.arg = this.f1999i;
        alarmObject.errorCode = String.valueOf(i12);
        alarmObject.isSuccess = false;
        AppMonitor.getInstance().commitAlarm(alarmObject);
        SessionConnStat sessionConnStat = this.f1998h;
        sessionConnStat.ret = 0;
        sessionConnStat.appendErrorTrace(i12);
        this.f1998h.errorCode = String.valueOf(i12);
        this.f1998h.totalTime = System.currentTimeMillis() - this.f1998h.start;
        this.f1998h.syncValueFromSession(session);
        AppMonitor.getInstance().commitStat(this.f1998h);
    }

    /* renamed from: a */
    private List<IConnStrategy> m2361a(int i11, String str) {
        List<IConnStrategy> connStrategyListByHost = Collections.EMPTY_LIST;
        try {
            HttpUrl httpUrl = HttpUrl.parse(m2368a());
            if (httpUrl == null) {
                return connStrategyListByHost;
            }
            connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(httpUrl.host());
            if (!connStrategyListByHost.isEmpty()) {
                boolean zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUrl.scheme());
                boolean zM2660a = C2717c.m2660a();
                ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
                while (listIterator.hasNext()) {
                    IConnStrategy next = listIterator.next();
                    ConnType connTypeValueOf = ConnType.valueOf(next.getProtocol());
                    if (connTypeValueOf != null) {
                        if (connTypeValueOf.isSSL() == zEqualsIgnoreCase && (i11 == C2640c.f2115c || connTypeValueOf.getType() == i11)) {
                            if (zM2660a && C2708d.m2647b(next.getIp())) {
                                listIterator.remove();
                            }
                        }
                        listIterator.remove();
                    }
                }
            }
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.SessionRequest", "[getAvailStrategy]", str, "strategies", connStrategyListByHost);
            }
            return connStrategyListByHost;
        } catch (Throwable th2) {
            ALog.m2653e("awcn.SessionRequest", "", str, th2, new Object[0]);
            return connStrategyListByHost;
        }
    }

    /* renamed from: a */
    private List<C2638a> m2362a(List<IConnStrategy> list, String str) {
        if (list.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            IConnStrategy iConnStrategy = list.get(i12);
            int retryTimes = iConnStrategy.getRetryTimes();
            for (int i13 = 0; i13 <= retryTimes; i13++) {
                i11++;
                C2638a c2638a = new C2638a(m2368a(), str + "_" + i11, iConnStrategy);
                c2638a.f2106b = i13;
                c2638a.f2107c = retryTimes;
                arrayList.add(c2638a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m2363a(Context context, C2638a c2638a, IConnCb iConnCb, String str) {
        ConnType connTypeM2449c = c2638a.m2449c();
        if (context != null && !connTypeM2449c.isHttpType()) {
            TnetSpdySession tnetSpdySession = new TnetSpdySession(context, c2638a);
            tnetSpdySession.initConfig(this.f1991a.f1983d);
            tnetSpdySession.initSessionInfo(this.f1993c);
            tnetSpdySession.setTnetPublicKey(this.f1991a.f1986g.m2393c(this.f2000j));
            this.f1995e = tnetSpdySession;
        } else {
            this.f1995e = new C2670d(context, c2638a);
        }
        ALog.m2655i("awcn.SessionRequest", "create connection...", str, "Host", m2368a(), "Type", c2638a.m2449c(), "IP", c2638a.m2447a(), "Port", Integer.valueOf(c2638a.m2448b()), Socket.EVENT_HEARTBEAT, Integer.valueOf(c2638a.m2453g()), C30836f.f118337aC, this.f1995e);
        m2364a(this.f1995e, iConnCb, System.currentTimeMillis());
        this.f1995e.connect();
        SessionConnStat sessionConnStat = this.f1998h;
        sessionConnStat.retryTimes++;
        sessionConnStat.startConnect = System.currentTimeMillis();
        SessionConnStat sessionConnStat2 = this.f1998h;
        if (sessionConnStat2.retryTimes == 0) {
            sessionConnStat2.putExtra("firstIp", c2638a.m2447a());
        }
    }

    /* renamed from: a */
    private void m2364a(Session session, IConnCb iConnCb, long j11) {
        if (iConnCb == null) {
            return;
        }
        session.registerEventcb(EventType.ALL, new C2641f(this, iConnCb, j11));
        session.registerEventcb(1792, new C2644g(this, session));
    }

    /* renamed from: a */
    public void m2374a(String str) {
        ALog.m2652d("awcn.SessionRequest", "reCreateSession", str, "host", this.f1999i);
        m2378b(true);
    }

    /* renamed from: a */
    public void m2369a(long j11) throws InterruptedException, TimeoutException {
        ALog.m2652d("awcn.SessionRequest", "[await]", null, "timeoutMs", Long.valueOf(j11));
        if (j11 <= 0) {
            return;
        }
        synchronized (this.f2002l) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis() + j11;
                while (this.f1994d) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (jCurrentTimeMillis2 >= jCurrentTimeMillis) {
                        break;
                    } else {
                        this.f2002l.wait(jCurrentTimeMillis - jCurrentTimeMillis2);
                    }
                }
                if (this.f1994d) {
                    throw new TimeoutException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public void m2373a(Session session, int i11, String str) {
        if (AwcnConfig.isSendConnectInfoByService()) {
            m2366b(session, i11, str);
        }
        m2367c(session, i11, str);
    }
}
