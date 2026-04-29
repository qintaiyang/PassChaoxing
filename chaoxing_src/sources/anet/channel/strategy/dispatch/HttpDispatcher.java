package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.util.ALog;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class HttpDispatcher {

    /* renamed from: a */
    private CopyOnWriteArraySet<IDispatchEventListener> f2346a;

    /* renamed from: b */
    private C2689a f2347b;

    /* renamed from: c */
    private volatile boolean f2348c;

    /* renamed from: d */
    private Set<String> f2349d;

    /* renamed from: e */
    private Set<String> f2350e;

    /* renamed from: f */
    private AtomicBoolean f2351f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IDispatchEventListener {
        void onEvent(DispatchEvent dispatchEvent);
    }

    /* renamed from: a */
    public void m2609a(DispatchEvent dispatchEvent) {
        Iterator<IDispatchEventListener> it = this.f2346a.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEvent(dispatchEvent);
            } catch (Exception unused) {
            }
        }
    }

    public synchronized void addHosts(List<String> list) {
        if (list != null) {
            this.f2350e.addAll(list);
            this.f2349d.clear();
        }
    }

    public synchronized Set<String> getInitHosts() {
        m2608a();
        return new HashSet(this.f2350e);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.strategy.dispatch.HttpDispatcher$a */
    public static class C2688a {

        /* renamed from: a */
        static HttpDispatcher f2352a = new HttpDispatcher();

        private C2688a() {
        }
    }

    private HttpDispatcher() {
        this.f2346a = new CopyOnWriteArraySet<>();
        this.f2347b = new C2689a();
        this.f2348c = true;
        this.f2349d = Collections.newSetFromMap(new ConcurrentHashMap());
        this.f2350e = new TreeSet();
        this.f2351f = new AtomicBoolean();
        m2608a();
    }

    public static HttpDispatcher getInstance() {
        return C2688a.f2352a;
    }

    public static void setInitHosts(List<String> list) {
        if (list != null) {
            DispatchConstants.initHostArray = (String[]) list.toArray(new String[0]);
        }
    }

    public void addListener(IDispatchEventListener iDispatchEventListener) {
        this.f2346a.add(iDispatchEventListener);
    }

    public void removeListener(IDispatchEventListener iDispatchEventListener) {
        this.f2346a.remove(iDispatchEventListener);
    }

    public void sendAmdcRequest(Set<String> set, int i11) {
        if (!this.f2348c || set == null || set.isEmpty()) {
            ALog.m2654e("awcn.HttpDispatcher", "invalid parameter", null, new Object[0]);
            return;
        }
        if (ALog.isPrintLog(2)) {
            ALog.m2655i("awcn.HttpDispatcher", "sendAmdcRequest", null, DispatchConstants.HOSTS, set.toString());
        }
        HashMap map = new HashMap();
        map.put(DispatchConstants.HOSTS, set);
        map.put(DispatchConstants.CONFIG_VERSION, String.valueOf(i11));
        this.f2347b.m2612a(map);
    }

    public void setEnable(boolean z11) {
        this.f2348c = z11;
    }

    public void switchENV() {
        this.f2349d.clear();
        this.f2350e.clear();
        this.f2351f.set(false);
    }

    /* renamed from: a */
    private void m2608a() {
        if (this.f2351f.get() || GlobalAppRuntimeInfo.getContext() == null || !this.f2351f.compareAndSet(false, true)) {
            return;
        }
        this.f2350e.add(DispatchConstants.getAmdcServerDomain());
        if (GlobalAppRuntimeInfo.isTargetProcess()) {
            this.f2350e.addAll(Arrays.asList(DispatchConstants.initHostArray));
        }
    }

    public boolean isInitHostsChanged(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean zContains = this.f2349d.contains(str);
        if (!zContains) {
            this.f2349d.add(str);
        }
        return !zContains;
    }
}
