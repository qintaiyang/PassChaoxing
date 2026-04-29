package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import com.networkbench.agent.impl.asyncaction.C29121k;
import com.networkbench.agent.impl.asyncaction.C29127q;
import com.networkbench.agent.impl.asyncaction.p376a.C29111b;
import com.networkbench.agent.impl.data.C29291l;
import com.networkbench.agent.impl.data.p394c.C29270b;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestAdapter;
import com.networkbench.agent.impl.harvest.HarvestData;
import com.networkbench.agent.impl.instrumentation.NBSJavaScriptBridge;
import com.networkbench.agent.impl.instrumentation.NBSTransactionState;
import com.networkbench.agent.impl.p377b.C29141k;
import com.networkbench.agent.impl.p377b.C29143m;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.C29328g;
import com.networkbench.agent.impl.p396e.p398b.C29316a;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.plugin.AbstractC29614h;
import com.networkbench.agent.impl.session.screen.NBSBitmapBean;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.p430b.ThreadFactoryC29689d;
import com.networkbench.agent.impl.webview.AbstractC29736l;
import com.networkbench.agent.impl.webview.C29737m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29680ae extends HarvestAdapter {

    /* renamed from: h */
    private static final String f112137h = "NBSAgent.TasTaskQueuek";

    /* renamed from: i */
    private static final long f112138i = 1000;

    /* renamed from: o */
    private static Future<?> f112144o;

    /* renamed from: j */
    private static ScheduledExecutorService f112139j = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-TaskQueue"));

    /* renamed from: k */
    private static final ConcurrentLinkedQueue<Object> f112140k = new ConcurrentLinkedQueue<>();

    /* renamed from: a */
    public static final ConcurrentHashMap<String, C29291l> f112130a = new ConcurrentHashMap<>();

    /* renamed from: b */
    public static final ConcurrentHashMap<List<String>, String> f112131b = new ConcurrentHashMap<>();

    /* renamed from: c */
    public static Set<NBSTransactionState> f112132c = Collections.synchronizedSet(new HashSet());

    /* renamed from: d */
    public static final ConcurrentHashMap<String, Integer> f112133d = new ConcurrentHashMap<>();

    /* renamed from: e */
    public static final List<String> f112134e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    public static Set<NBSTransactionState> f112135f = Collections.synchronizedSet(new HashSet());

    /* renamed from: l */
    private static ConcurrentLinkedQueue<ActionData> f112141l = new ConcurrentLinkedQueue<>();

    /* renamed from: m */
    private static InterfaceC29242e f112142m = C29243f.m117462a();

    /* renamed from: n */
    private static final Runnable f112143n = new Runnable() { // from class: com.networkbench.agent.impl.util.ae.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                C29680ae.m119570p();
                C29680ae.m119569o();
                C29680ae.m119571q();
                C29680ae.m119566l();
                C29680ae.m119567m();
            } catch (Throwable th2) {
                C29245h.m117490q("TaskQueue  dequeueTask has an error : " + th2.getMessage());
            }
        }
    };

    /* renamed from: g */
    public static int f112136g = 0;

    /* renamed from: a */
    public static void m119551a(Object obj) {
        f112140k.add(obj);
    }

    /* renamed from: b */
    public static int m119552b(String str) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap<String, C29291l> concurrentHashMap = f112130a;
            if (concurrentHashMap.get(str) == null || concurrentHashMap.get(str) == null || concurrentHashMap.get(str).m117871g() == -1) {
                return 0;
            }
            return concurrentHashMap.get(str).m117871g();
        }
        return 0;
    }

    /* renamed from: c */
    public static String m119554c(String str) {
        if (!C29682ag.m119682r(str)) {
            ConcurrentHashMap<String, C29291l> concurrentHashMap = f112130a;
            return (concurrentHashMap.get(str) == null || concurrentHashMap.get(str) == null) ? "" : concurrentHashMap.get(str).m117869e();
        }
        return "";
    }

    /* renamed from: d */
    public static int m119556d(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        for (Map.Entry<String, C29291l> entry : f112130a.entrySet()) {
            if (!entry.getValue().m119209l() && str.contains(entry.getKey().toString())) {
                entry.getValue().m119202d(true);
                return entry.getValue().m117871g();
            }
        }
        return -1;
    }

    /* renamed from: e */
    public static String m119559e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        for (Map.Entry<String, C29291l> entry : f112130a.entrySet()) {
            if (str.contains(entry.getKey().toString())) {
                return entry.getValue().m117869e();
            }
        }
        return "";
    }

    /* renamed from: a */
    public static void m119550a(C29291l c29291l) {
        f112130a.put(c29291l.m117868d(), c29291l);
    }

    /* renamed from: f */
    public static void m119560f() {
        f112140k.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public static void m119566l() {
        C29111b.f109797a.m116827b();
    }

    /* renamed from: n */
    private static void m119568n() {
        f112139j = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC29689d("Tingyun-TaskQueue"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static void m119569o() {
        ArrayList arrayList = new ArrayList();
        for (NBSTransactionState nBSTransactionState : f112135f) {
            if (nBSTransactionState instanceof NBSTransactionState) {
                NBSTransactionState nBSTransactionState2 = nBSTransactionState;
                if (System.currentTimeMillis() - nBSTransactionState2.getEndTime() > 10000) {
                    arrayList.add(nBSTransactionState);
                    nBSTransactionState2.end().m116772a(nBSTransactionState2);
                    m119551a(new C29318c(nBSTransactionState2));
                }
            } else {
                f112142m.mo117460d("error queueOkNetwork object is not NBSTransactionState");
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f112135f.removeAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static void m119570p() {
        if (f112140k.size() == 0) {
            return;
        }
        C29328g.m118045a(false);
        while (true) {
            ConcurrentLinkedQueue<Object> concurrentLinkedQueue = f112140k;
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
            try {
                Object objRemove = concurrentLinkedQueue.remove();
                if (objRemove instanceof C29316a) {
                    C29328g.m118043a((C29316a) objRemove);
                } else if (objRemove instanceof C29318c) {
                    C29328g.m118044a((C29318c) objRemove);
                } else if (objRemove instanceof NBSJavaScriptBridge.NBSWebViewResult) {
                    NBSJavaScriptBridge.NBSWebViewResult nBSWebViewResult = (NBSJavaScriptBridge.NBSWebViewResult) objRemove;
                    if (nBSWebViewResult.resultType.equals("ajax_metric")) {
                        C29737m.m120319a(nBSWebViewResult.resultData);
                    } else if (nBSWebViewResult.resultType.equals("pageInfo")) {
                        C29737m.m120328d(nBSWebViewResult.resultData);
                    } else if (nBSWebViewResult.resultType.equals("browserData")) {
                        C29737m.m120331g(nBSWebViewResult.resultData);
                    }
                } else if (objRemove instanceof AbstractC29736l) {
                    ((AbstractC29736l) objRemove).m120314c();
                } else if (objRemove instanceof C29141k) {
                    if (C29705p.m119822v().m119866aC() == -1) {
                        ((C29141k) objRemove).m117011g();
                    }
                    C29143m.m117015a().m117022a((C29141k) objRemove);
                } else if (objRemove instanceof AbstractC29614h) {
                    C29270b c29270b = new C29270b((AbstractC29614h) objRemove);
                    Harvest.getInstance().getHarvestData();
                    HarvestData.getPluginData().m117725a(c29270b);
                } else if (objRemove instanceof ActionData) {
                    f112141l.add((ActionData) objRemove);
                } else if ((objRemove instanceof NBSBitmapBean) && C29705p.m119822v().m119954m()) {
                    NBSBitmapBeansControl.getInstance().addBitmapBean((NBSBitmapBean) objRemove);
                    f112142m.mo117460d("add bitmapBean to NBSBitmapBeansControl bitmapBeans");
                }
            } catch (Throwable th2) {
                f112142m.mo117455a("error happened in TaskQueue dequeue e:", th2);
            }
        }
        C29328g.m118047c();
        C29328g.m118045a(true);
        while (!f112141l.isEmpty()) {
            Harvest.addHttpTransactionForScene(f112141l.remove());
        }
        C29121k.m116853a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static void m119571q() {
        if (f112136g == 5) {
            ArrayList arrayList = new ArrayList();
            for (NBSTransactionState nBSTransactionState : f112132c) {
                if (nBSTransactionState instanceof NBSTransactionState) {
                    NBSTransactionState nBSTransactionState2 = nBSTransactionState;
                    if (nBSTransactionState2.isComplete()) {
                        arrayList.add(nBSTransactionState);
                    } else if (nBSTransactionState2.isError()) {
                        nBSTransactionState2.newend().m116783c(true);
                        if (nBSTransactionState2.isError()) {
                            nBSTransactionState2.setErrorDataInfo("", new HashMap(), "");
                        }
                        m119551a(new C29318c(nBSTransactionState2));
                    } else if (System.currentTimeMillis() - nBSTransactionState2.getStartTime() >= 10000) {
                        nBSTransactionState2.newend().m116783c(true);
                        if (nBSTransactionState2.isError()) {
                            nBSTransactionState2.setErrorDataInfo("", new HashMap(), "");
                        }
                        m119551a(new C29318c(nBSTransactionState2));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                f112132c.removeAll(arrayList);
            }
            f112136g = 0;
        }
        f112136g++;
    }

    /* renamed from: a */
    public static void m119549a() {
        C29291l value;
        for (Map.Entry<String, C29291l> entry : f112130a.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && !value.m117864b() && !value.m117867c()) {
                Harvest.addSocketDatasInfo(value);
            }
        }
    }

    /* renamed from: c */
    public static void m119555c() {
        if (f112144o != null) {
            return;
        }
        ScheduledExecutorService scheduledExecutorService = f112139j;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            m119568n();
        }
        f112144o = f112139j.scheduleAtFixedRate(f112143n, 0L, 1000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static void m119567m() {
        C29127q.m116895d();
    }

    /* renamed from: b */
    public static void m119553b() throws ExecutionException, InterruptedException {
        ScheduledExecutorService scheduledExecutorService = f112139j;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        try {
            f112139j.submit(f112143n).get();
        } catch (InterruptedException e11) {
            e11.printStackTrace();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: e */
    public static int m119558e() {
        return f112140k.size();
    }

    /* renamed from: a */
    public static int m119548a(String str) {
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap<String, C29291l> concurrentHashMap = f112130a;
            if (concurrentHashMap.get(str) != null && !concurrentHashMap.get(str).m119209l()) {
                concurrentHashMap.get(str).m119202d(true);
                if (concurrentHashMap.get(str) == null) {
                    return -1;
                }
                return concurrentHashMap.get(str).m117871g();
            }
        }
        return -1;
    }

    /* renamed from: d */
    public static void m119557d() {
        Future<?> future = f112144o;
        if (future != null) {
            future.cancel(true);
            f112144o = null;
        }
        ScheduledExecutorService scheduledExecutorService = f112139j;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            return;
        }
        f112139j.shutdown();
    }
}
