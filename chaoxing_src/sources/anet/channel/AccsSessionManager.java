package anet.channel;

import android.content.Intent;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.StrategyCenter;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpConstant;
import anet.channel.util.StringUtils;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class AccsSessionManager {

    /* renamed from: c */
    private static CopyOnWriteArraySet<ISessionListener> f1902c = new CopyOnWriteArraySet<>();

    /* renamed from: a */
    SessionCenter f1903a;

    /* renamed from: b */
    Set<String> f1904b = Collections.EMPTY_SET;

    public synchronized void checkAndStartSession() {
        try {
            Collection<SessionInfo> collectionM2389a = this.f1903a.f1986g.m2389a();
            Set<String> treeSet = Collections.EMPTY_SET;
            if (!collectionM2389a.isEmpty()) {
                treeSet = new TreeSet<>();
            }
            for (SessionInfo sessionInfo : collectionM2389a) {
                if (sessionInfo.isKeepAlive) {
                    treeSet.add(StringUtils.concatString(StrategyCenter.getInstance().getSchemeByHost(sessionInfo.host, sessionInfo.isAccs ? "https" : "http"), HttpConstant.SCHEME_SPLIT, sessionInfo.host));
                }
            }
            for (String str : this.f1904b) {
                if (!treeSet.contains(str)) {
                    m2339a(str);
                }
            }
            if (m2340b()) {
                for (String str2 : treeSet) {
                    try {
                        this.f1903a.get(str2, ConnType.TypeLevel.SPDY, 0L);
                    } catch (Exception unused) {
                        ALog.m2654e("start session failed", null, "host", str2);
                    }
                }
                this.f1904b = treeSet;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void forceCloseSession(boolean z11) {
        try {
            if (ALog.isPrintLog(1)) {
                ALog.m2652d("awcn.AccsSessionManager", "forceCloseSession", this.f1903a.f1982c, "reCreate", Boolean.valueOf(z11));
            }
            Iterator<String> it = this.f1904b.iterator();
            while (it.hasNext()) {
                m2339a(it.next());
            }
            if (z11) {
                checkAndStartSession();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private void m2339a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ALog.m2652d("awcn.AccsSessionManager", "closeSessions", this.f1903a.f1982c, "host", str);
        this.f1903a.m2357a(str).m2378b(false);
    }

    public void notifyListener(Intent intent) {
        ThreadPoolExecutorFactory.submitScheduledTask(new RunnableC2599a(this, intent));
    }

    public void registerListener(ISessionListener iSessionListener) {
        if (iSessionListener != null) {
            f1902c.add(iSessionListener);
        }
    }

    public void unregisterListener(ISessionListener iSessionListener) {
        f1902c.remove(iSessionListener);
    }

    public AccsSessionManager(SessionCenter sessionCenter) {
        this.f1903a = null;
        this.f1903a = sessionCenter;
    }

    /* renamed from: b */
    private boolean m2340b() {
        if ((GlobalAppRuntimeInfo.isAppBackground() && AwcnConfig.isAccsSessionCreateForbiddenInBg()) || !NetworkStatusHelper.isConnected()) {
            return false;
        }
        return true;
    }
}
