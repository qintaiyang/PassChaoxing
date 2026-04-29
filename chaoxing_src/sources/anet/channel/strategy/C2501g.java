package anet.channel.strategy;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AwcnConfig;
import anet.channel.strategy.C2491c;
import anet.channel.strategy.C2506l;
import anet.channel.strategy.dispatch.AmdcRuntimeInfo;
import anet.channel.strategy.dispatch.DispatchEvent;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.C2510a;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p180d2.C5694c;
import p284n2.C6276i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.strategy.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2501g implements IStrategyInstance, HttpDispatcher.IDispatchEventListener {

    /* renamed from: a */
    boolean f1634a = false;

    /* renamed from: b */
    StrategyInfoHolder f1635b = null;

    /* renamed from: c */
    long f1636c = 0;

    /* renamed from: d */
    CopyOnWriteArraySet<IStrategyListener> f1637d = new CopyOnWriteArraySet<>();

    /* renamed from: e */
    private IStrategyFilter f1638e = new C2502h(this);

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str) {
        return getConnStrategyListByHost(str, this.f1638e);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    @Deprecated
    public String getSchemeByHost(String str) {
        return getSchemeByHost(str, null);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void initialize(Context context) {
        if (this.f1634a || context == null) {
            return;
        }
        try {
            ALog.m1719i("awcn.StrategyCenter", "StrategyCenter initialize started.", null, new Object[0]);
            AmdcRuntimeInfo.setContext(context);
            C2507m.m1696a(context);
            HttpDispatcher.getInstance().addListener(this);
            this.f1635b = StrategyInfoHolder.m1640a();
            this.f1634a = true;
            ALog.m1719i("awcn.StrategyCenter", "StrategyCenter initialize finished.", null, new Object[0]);
        } catch (Exception e10) {
            ALog.m1717e("awcn.StrategyCenter", "StrategyCenter initialize failed.", null, e10, new Object[0]);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void saveData() {
        ALog.m1719i("awcn.StrategyCenter", "saveData", null, new Object[0]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f1636c > 30000) {
            this.f1636c = jCurrentTimeMillis;
            C2510a.m1705a(new RunnableC2503i(this), 500L);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public synchronized void switchEnv() {
        C2507m.m1695a();
        HttpDispatcher.getInstance().switchENV();
        StrategyInfoHolder strategyInfoHolder = this.f1635b;
        if (strategyInfoHolder != null) {
            strategyInfoHolder.m1647b();
            this.f1635b = StrategyInfoHolder.m1640a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m1688a() {
        if (this.f1635b != null) {
            return false;
        }
        ALog.m1721w("awcn.StrategyCenter", "StrategyCenter not initialized", null, "isInitialized", Boolean.valueOf(this.f1634a));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b3  */
    @Override // anet.channel.strategy.IStrategyInstance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<IConnStrategy> getConnStrategyListByHost(String str, IStrategyFilter iStrategyFilter) {
        char c10;
        char c11;
        boolean z9;
        ListIterator<IConnStrategy> listIterator;
        if (TextUtils.isEmpty(str) || m1688a()) {
            return Collections.EMPTY_LIST;
        }
        String cnameByHost = this.f1635b.m1649d().getCnameByHost(str);
        if (TextUtils.isEmpty(cnameByHost)) {
            cnameByHost = str;
        }
        List listQueryByHost = this.f1635b.m1649d().queryByHost(cnameByHost);
        if (listQueryByHost.isEmpty()) {
            listQueryByHost = this.f1635b.f1592c.m1664a(cnameByHost);
        }
        if (listQueryByHost.isEmpty() || iStrategyFilter == null) {
            ALog.m1716d("awcn.StrategyCenter", "getConnStrategyListByHost", null, C5694c.f17705f, cnameByHost, C6276i.f19320c, listQueryByHost);
            return listQueryByHost;
        }
        if (AwcnConfig.isIpv6Enable()) {
            if (AwcnConfig.isIpv6BlackListEnable()) {
                c10 = 3;
                c11 = 2;
                if (this.f1635b.m1649d().m1662a(cnameByHost, AwcnConfig.getIpv6BlackListTtl())) {
                }
                listIterator = listQueryByHost.listIterator();
                while (listIterator.hasNext()) {
                    IConnStrategy next = listIterator.next();
                    if (!iStrategyFilter.accept(next)) {
                        listIterator.remove();
                    } else if (z9 && C2513d.m1711b(next.getIp())) {
                        listIterator.remove();
                    }
                }
                if (ALog.isPrintLog(1)) {
                    Object[] objArr = new Object[4];
                    objArr[0] = C5694c.f17705f;
                    objArr[1] = cnameByHost;
                    objArr[c11] = C6276i.f19320c;
                    objArr[c10] = listQueryByHost;
                    ALog.m1716d("awcn.StrategyCenter", "getConnStrategyListByHost", null, objArr);
                }
                return listQueryByHost;
            }
            c10 = 3;
            c11 = 2;
            z9 = false;
            listIterator = listQueryByHost.listIterator();
            while (listIterator.hasNext()) {
            }
            if (ALog.isPrintLog(1)) {
            }
            return listQueryByHost;
        }
        c10 = 3;
        c11 = 2;
        z9 = true;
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
            ALog.m1718e("awcn.StrategyCenter", "url is invalid.", null, "URL", str);
            return null;
        }
        String strUrlString = httpUrl.urlString();
        try {
            String schemeByHost = getSchemeByHost(httpUrl.host(), httpUrl.scheme());
            if (!schemeByHost.equalsIgnoreCase(httpUrl.scheme())) {
                strUrlString = StringUtils.concatString(schemeByHost, ":", str.substring(str.indexOf("//")));
            }
            if (ALog.isPrintLog(1)) {
                ALog.m1716d("awcn.StrategyCenter", "", null, "raw", StringUtils.simplifyString(str, 128), "ret", StringUtils.simplifyString(strUrlString, 128));
            }
            return strUrlString;
        } catch (Exception e10) {
            ALog.m1717e("awcn.StrategyCenter", "getFormalizeUrl failed", null, e10, "raw", str);
            return strUrlString;
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getSchemeByHost(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (m1688a()) {
            return str2;
        }
        String strM1635a = this.f1635b.f1591b.m1635a(str);
        if (strM1635a != null || TextUtils.isEmpty(str2)) {
            str2 = strM1635a;
        }
        if (str2 == null && (str2 = C2491c.a.f1613a.m1669a(str)) == null) {
            str2 = "http";
        }
        ALog.m1716d("awcn.StrategyCenter", "getSchemeByHost", null, C5694c.f17705f, str, "scheme", str2);
        return str2;
    }

    @Override // anet.channel.strategy.dispatch.HttpDispatcher.IDispatchEventListener
    public void onEvent(DispatchEvent dispatchEvent) {
        if (dispatchEvent.eventType != 1 || this.f1635b == null) {
            return;
        }
        ALog.m1716d("awcn.StrategyCenter", "receive amdc event", null, new Object[0]);
        C2506l.d dVarM1692a = C2506l.m1692a((JSONObject) dispatchEvent.extraObject);
        if (dVarM1692a == null) {
            return;
        }
        this.f1635b.m1645a(dVarM1692a);
        saveData();
        Iterator<IStrategyListener> it = this.f1637d.iterator();
        while (it.hasNext()) {
            try {
                it.next().onStrategyUpdated(dVarM1692a);
            } catch (Exception e10) {
                ALog.m1717e("awcn.StrategyCenter", "onStrategyUpdated failed", null, e10, new Object[0]);
            }
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void registerListener(IStrategyListener iStrategyListener) {
        ALog.m1718e("awcn.StrategyCenter", "registerListener", null, "listener", this.f1637d);
        if (iStrategyListener != null) {
            this.f1637d.add(iStrategyListener);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void unregisterListener(IStrategyListener iStrategyListener) {
        ALog.m1718e("awcn.StrategyCenter", "unregisterListener", null, "listener", this.f1637d);
        this.f1637d.remove(iStrategyListener);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void forceRefreshStrategy(String str) {
        if (!m1688a() && !TextUtils.isEmpty(str)) {
            ALog.m1719i("awcn.StrategyCenter", "force refresh strategy", null, C5694c.f17705f, str);
            this.f1635b.m1649d().m1661a(str, true);
        }
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getCNameByHost(String str) {
        if (!m1688a() && !TextUtils.isEmpty(str)) {
            return this.f1635b.m1649d().getCnameByHost(str);
        }
        return null;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getClientIp() {
        if (m1688a()) {
            return "";
        }
        return this.f1635b.m1649d().f1602b;
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public String getUnitByHost(String str) {
        if (m1688a()) {
            return null;
        }
        return this.f1635b.f1591b.m1638b(str);
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
        if (!m1688a() && iConnStrategy != null && (iConnStrategy instanceof IPConnStrategy)) {
            IPConnStrategy iPConnStrategy = (IPConnStrategy) iConnStrategy;
            if (iPConnStrategy.f1576b == 1) {
                this.f1635b.f1592c.m1666a(str, connEvent);
            } else if (iPConnStrategy.f1576b == 0) {
                this.f1635b.m1649d().m1660a(str, iConnStrategy, connEvent);
            }
        }
    }
}
