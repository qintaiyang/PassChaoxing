package com.taobao.accs.client;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.common.AgooConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Keep
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class GlobalClientInfo {
    public static final String AGOO_SERVICE_ID = "agooSend";

    /* renamed from: a */
    public static Context f114807a = null;

    /* renamed from: b */
    public static IAgooAppReceiver f114808b = null;

    /* renamed from: c */
    public static String f114809c = null;

    /* renamed from: d */
    public static boolean f114810d = false;

    /* renamed from: e */
    private static final String f114811e = "com.taobao.accs.client.GlobalClientInfo";

    /* renamed from: f */
    private static volatile GlobalClientInfo f114812f;

    /* renamed from: l */
    private static Map<String, String> f114813l = new ConcurrentHashMap();

    /* renamed from: m */
    private static Map<String, Map<String, String>> f114814m = new ConcurrentHashMap();

    /* renamed from: g */
    private ConcurrentHashMap<String, ILoginInfo> f114815g;

    /* renamed from: h */
    private ConcurrentHashMap<String, IAppReceiver> f114816h;

    /* renamed from: i */
    private ActivityManager f114817i;

    /* renamed from: j */
    private ConnectivityManager f114818j;

    /* renamed from: k */
    private PackageInfo f114819k;

    /* renamed from: n */
    private Map<String, AccsDataListener> f114820n = new ConcurrentHashMap();

    public void clearLoginInfoImpl() {
        this.f114815g = null;
    }

    public PackageInfo getPackageInfo() {
        try {
            if (this.f114819k == null) {
                this.f114819k = f114807a.getPackageManager().getPackageInfo(f114807a.getPackageName(), 0);
            }
        } catch (Throwable th2) {
            ALog.m122466e("GlobalClientInfo", "getPackageInfo", th2, new Object[0]);
        }
        return this.f114819k;
    }

    public String getService(String str) {
        return f114813l.get(str);
    }

    public void registerListener(String str, AccsAbstractDataListener accsAbstractDataListener) {
        registerListener(str, (AccsDataListener) accsAbstractDataListener);
    }

    static {
        f114813l.put(AGOO_SERVICE_ID, "org.android.agoo.accs.AgooService");
        f114813l.put(AgooConstants.AGOO_SERVICE_AGOOACK, "org.android.agoo.accs.AgooService");
        f114813l.put("agooTokenReport", "org.android.agoo.accs.AgooService");
    }

    /* renamed from: a */
    private void m122260a(String str, Map<String, String> map) {
        if (map == null) {
            return;
        }
        if (f114814m.get(str) == null) {
            f114814m.put(str, new ConcurrentHashMap());
        }
        f114814m.get(str).putAll(map);
    }

    public static Context getContext() {
        return f114807a;
    }

    @Keep
    public static GlobalClientInfo getInstance(Context context) {
        if (f114812f == null) {
            synchronized (GlobalClientInfo.class) {
                try {
                    if (f114812f == null) {
                        f114812f = new GlobalClientInfo(context);
                    }
                } finally {
                }
            }
        }
        return f114812f;
    }

    public ActivityManager getActivityManager() {
        if (this.f114817i == null) {
            this.f114817i = (ActivityManager) f114807a.getSystemService("activity");
        }
        return this.f114817i;
    }

    public Map<String, String> getAllService(String str) {
        if (f114814m.get(str) == null || f114814m.get(str).isEmpty()) {
            return null;
        }
        return f114814m.get(str);
    }

    public Map<String, IAppReceiver> getAppReceiver() {
        return this.f114816h;
    }

    public ConnectivityManager getConnectivityManager() {
        if (this.f114818j == null) {
            this.f114818j = (ConnectivityManager) f114807a.getSystemService("connectivity");
        }
        return this.f114818j;
    }

    public AccsDataListener getListener(String str) {
        return this.f114820n.get(str);
    }

    public String getNick(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.f114815g;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getNick();
    }

    public String getService(String str, String str2) {
        if (f114814m.get(str) != null) {
            return f114814m.get(str).get(str2);
        }
        return null;
    }

    public String getSid(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.f114815g;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getSid();
    }

    public String getUserId(String str) {
        ILoginInfo iLoginInfo;
        ConcurrentHashMap<String, ILoginInfo> concurrentHashMap = this.f114815g;
        if (concurrentHashMap == null || (iLoginInfo = concurrentHashMap.get(str)) == null) {
            return null;
        }
        return iLoginInfo.getUserId();
    }

    public void registerAllRemoteService(String str, Map<String, String> map) {
        if (f114814m.get(str) == null) {
            f114814m.put(str, new ConcurrentHashMap());
        }
        f114814m.get(str).putAll(map);
    }

    public void registerListener(String str, AccsDataListener accsDataListener) {
        if (TextUtils.isEmpty(str) || accsDataListener == null) {
            return;
        }
        this.f114820n.put(str, accsDataListener);
    }

    @Keep
    public void registerRemoteListener(String str, AccsDataListener accsDataListener) {
        this.f114820n.put(str, accsDataListener);
    }

    public void registerRemoteService(String str, String str2) {
        f114813l.put(str, str2);
    }

    public void setAppReceiver(String str, IAppReceiver iAppReceiver) {
        if (iAppReceiver != null) {
            if (iAppReceiver instanceof IAgooAppReceiver) {
                f114808b = (IAgooAppReceiver) iAppReceiver;
                return;
            }
            if (this.f114816h == null) {
                this.f114816h = new ConcurrentHashMap<>(2);
            }
            this.f114816h.put(str, iAppReceiver);
            m122260a(str, iAppReceiver.getAllServices());
        }
    }

    public void setLoginInfoImpl(String str, ILoginInfo iLoginInfo) {
        if (this.f114815g == null) {
            this.f114815g = new ConcurrentHashMap<>(1);
        }
        if (iLoginInfo != null) {
            this.f114815g.put(str, iLoginInfo);
        }
    }

    @Keep
    public void setRemoteAgooAppReceiver(IAgooAppReceiver iAgooAppReceiver) {
        f114808b = iAgooAppReceiver;
    }

    @Keep
    public void setRemoteAppReceiver(String str, IAppReceiver iAppReceiver) {
        if (this.f114816h == null) {
            this.f114816h = new ConcurrentHashMap<>(2);
        }
        this.f114816h.put(str, iAppReceiver);
        m122260a(str, iAppReceiver.getAllServices());
    }

    public void unregisterListener(String str) {
        this.f114820n.remove(str);
    }

    public void unregisterRemoteListener(String str) {
        this.f114820n.remove(str);
    }

    public void unregisterRemoteService(String str) {
        f114813l.remove(str);
    }

    private GlobalClientInfo(Context context) {
        Context context2 = getContext();
        f114807a = context2;
        if (context2 == null && context != null) {
            f114807a = context.getApplicationContext();
        }
        ThreadPoolExecutorFactory.execute(new RunnableC30193c(this));
    }

    public void registerService(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            f114813l.put(str, str2);
        }
    }

    public void unRegisterService(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f114813l.remove(str);
    }
}
