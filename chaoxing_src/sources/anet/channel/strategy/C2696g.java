package anet.channel.strategy;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.strategy.C2686c;
import anet.channel.strategy.C2701l;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchEvent;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2705a;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.iflytek.cloud.SpeechUtility;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p064cb.C3171b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2696g implements IStrategyInstance, HttpDispatcher.IDispatchEventListener {

    /* renamed from: a */
    boolean f2364a = false;

    /* renamed from: b */
    StrategyInfoHolder f2365b = null;

    /* renamed from: c */
    long f2366c = 0;

    /* renamed from: d */
    CopyOnWriteArraySet<IStrategyListener> f2367d = new CopyOnWriteArraySet<>();

    /* renamed from: e */
    private IStrategyFilter f2368e = new C2697h(this);

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str) {
        return getConnStrategyListByHost(str, this.f2368e);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    @Deprecated
    public String getSchemeByHost(String str) {
        return getSchemeByHost(str, null);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void initialize(Context context) {
        if (this.f2364a || context == null) {
            return;
        }
        try {
            ALog.m2655i("awcn.StrategyCenter", "StrategyCenter initialize started.", null, new Object[0]);
            AmdcRuntimeInfo.setContext(context);
            C2702m.m2632a(context);
            HttpDispatcher.getInstance().addListener(this);
            this.f2365b = StrategyInfoHolder.m2576a();
            this.f2364a = true;
            ALog.m2655i("awcn.StrategyCenter", "StrategyCenter initialize finished.", null, new Object[0]);
        } catch (Exception e11) {
            ALog.m2653e("awcn.StrategyCenter", "StrategyCenter initialize failed.", null, e11, new Object[0]);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void saveData() {
        ALog.m2655i("awcn.StrategyCenter", "saveData", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f2366c > 30000) {
            this.f2366c = jCurrentTimeMillis;
            C2705a.m2641a(new RunnableC2698i(this), 500L);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void switchEnv() {
        C2702m.m2631a();
        HttpDispatcher.getInstance().switchENV();
        StrategyInfoHolder strategyInfoHolder = this.f2365b;
        if (strategyInfoHolder != null) {
            strategyInfoHolder.m2583b();
            this.f2365b = StrategyInfoHolder.m2576a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m2624a() {
        if (this.f2365b != null) {
            return false;
        }
        ALog.m2657w("awcn.StrategyCenter", "StrategyCenter not initialized", null, "isInitialized", Boolean.valueOf(this.f2364a));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    @Override // anet.channel.strategy.IStrategyInstance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<IConnStrategy> getConnStrategyListByHost(String str, IStrategyFilter iStrategyFilter) {
        char c11;
        char c12;
        boolean z11;
        ListIterator<IConnStrategy> listIterator;
        if (TextUtils.isEmpty(str) || m2624a()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f2365b.m2585d().getCnameByHost(str);
        if (TextUtils.isEmpty(cnameByHost)) {
            cnameByHost = str;
        }
        List listQueryByHost = this.f2365b.m2585d().queryByHost(cnameByHost);
        if (listQueryByHost.isEmpty()) {
            listQueryByHost = this.f2365b.f2322c.m2600a(cnameByHost);
        }
        if (listQueryByHost.isEmpty() || iStrategyFilter == null) {
            ALog.m2652d("awcn.StrategyCenter", "getConnStrategyListByHost", null, "host", cnameByHost, "result", listQueryByHost);
            return listQueryByHost;
        }
        if (AwcnConfig.isIpv6Enable()) {
            if (AwcnConfig.isIpv6BlackListEnable()) {
                c11 = 3;
                c12 = 2;
                if (this.f2365b.m2585d().m2598a(cnameByHost, AwcnConfig.getIpv6BlackListTtl())) {
                }
                listIterator = listQueryByHost.listIterator();
                while (listIterator.hasNext()) {
                    IConnStrategy next = listIterator.next();
                    if (!iStrategyFilter.accept(next)) {
                        listIterator.remove();
                    } else if (z11 && C2708d.m2647b(next.getIp())) {
                        listIterator.remove();
                    }
                }
                if (ALog.isPrintLog(1)) {
                    Object[] objArr = new Object[4];
                    objArr[0] = "host";
                    objArr[1] = cnameByHost;
                    objArr[c12] = "result";
                    objArr[c11] = listQueryByHost;
                    ALog.m2652d("awcn.StrategyCenter", "getConnStrategyListByHost", null, objArr);
                }
                return listQueryByHost;
            }
            c11 = 3;
            c12 = 2;
            z11 = false;
            listIterator = listQueryByHost.listIterator();
            while (listIterator.hasNext()) {
            }
            if (ALog.isPrintLog(1)) {
            }
            return listQueryByHost;
        }
        c11 = 3;
        c12 = 2;
        z11 = true;
        listIterator = listQueryByHost.listIterator();
        while (listIterator.hasNext()) {
        }
        if (ALog.isPrintLog(1)) {
        }
        return listQueryByHost;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getFormalizeUrl(String str) {
        HttpUrl httpUrl = HttpUrl.parse(str);
        if (httpUrl == null) {
            ALog.m2654e("awcn.StrategyCenter", "url is invalid.", null, "URL", str);
            return null;
        }
        String strUrlString = httpUrl.urlString();
        try {
            String schemeByHost = getSchemeByHost(httpUrl.host(), httpUrl.scheme());
            if (!schemeByHost.equalsIgnoreCase(httpUrl.scheme())) {
                strUrlString = StringUtils.concatString(schemeByHost, Constants.COLON_SEPARATOR, str.substring(str.indexOf("//")));
            }
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.StrategyCenter", "", null, "raw", StringUtils.simplifyString(str, 128), SpeechUtility.TAG_RESOURCE_RET, StringUtils.simplifyString(strUrlString, 128));
            }
            return strUrlString;
        } catch (Exception e11) {
            ALog.m2653e("awcn.StrategyCenter", "getFormalizeUrl failed", null, e11, "raw", str);
            return strUrlString;
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getSchemeByHost(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m2624a()) {
            return str2;
        }
        String strM2571a = this.f2365b.f2321b.m2571a(str);
        if (strM2571a != null || TextUtils.isEmpty(str2)) {
            str2 = strM2571a;
        }
        if (str2 == null && (str2 = C2686c.a.f2343a.m2605a(str)) == null) {
            str2 = "http";
        }
        ALog.m2652d("awcn.StrategyCenter", "getSchemeByHost", null, "host", str, "scheme", str2);
        return str2;
    }

    @Override // anet.channel.strategy.dispatch.HttpDispatcher.IDispatchEventListener
    public void onEvent(DispatchEvent dispatchEvent) {
        if (dispatchEvent.eventType != 1 || this.f2365b == null) {
            return;
        }
        ALog.m2652d("awcn.StrategyCenter", "receive amdc event", null, new Object[0]);
        C2701l.d dVarM2628a = C2701l.m2628a((JSONObject) dispatchEvent.extraObject);
        if (dVarM2628a == null) {
            return;
        }
        this.f2365b.m2581a(dVarM2628a);
        saveData();
        Iterator<IStrategyListener> it = this.f2367d.iterator();
        while (it.hasNext()) {
            try {
                it.next().onStrategyUpdated(dVarM2628a);
            } catch (Exception e11) {
                ALog.m2653e("awcn.StrategyCenter", "onStrategyUpdated failed", null, e11, new Object[0]);
            }
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void registerListener(IStrategyListener iStrategyListener) {
        ALog.m2654e("awcn.StrategyCenter", "registerListener", null, C3171b.f3830i, this.f2367d);
        if (iStrategyListener != null) {
            this.f2367d.add(iStrategyListener);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void unregisterListener(IStrategyListener iStrategyListener) {
        ALog.m2654e("awcn.StrategyCenter", "unregisterListener", null, C3171b.f3830i, this.f2367d);
        this.f2367d.remove(iStrategyListener);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void forceRefreshStrategy(String str) {
        if (!m2624a() && !TextUtils.isEmpty(str)) {
            ALog.m2655i("awcn.StrategyCenter", "force refresh strategy", null, "host", str);
            this.f2365b.m2585d().m2597a(str, true);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getCNameByHost(String str) {
        if (!m2624a() && !TextUtils.isEmpty(str)) {
            return this.f2365b.m2585d().getCnameByHost(str);
        }
        return null;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getClientIp() {
        if (m2624a()) {
            return "";
        }
        return this.f2365b.m2585d().f2332b;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getUnitByHost(String str) {
        if (m2624a()) {
            return null;
        }
        return this.f2365b.f2321b.m2574b(str);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        if (!m2624a() && iConnStrategy != null && (iConnStrategy instanceof IPConnStrategy)) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) iConnStrategy;
            if (iPConnStrategy.f2306b == 1) {
                this.f2365b.f2322c.m2602a(str, connEvent);
            } else if (iPConnStrategy.f2306b == 0) {
                this.f2365b.m2585d().m2596a(str, iConnStrategy, connEvent);
            }
        }
    }
}
