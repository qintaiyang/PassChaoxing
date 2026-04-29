package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.text.TextUtils;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver;
import com.baidu.platform.comapi.util.C5237e;
import com.baidu.platform.comjni.map.commonmemcache.NACommonMemCache;
import com.umeng.analytics.pro.C30777bt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SysUpdateUtil implements SysUpdateObserver {

    /* renamed from: a */
    private static NACommonMemCache f13922a = null;

    /* renamed from: b */
    private static boolean f13923b = false;

    /* renamed from: c */
    private static String f13924c = "";

    /* renamed from: d */
    private static int f13925d;

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void init(String str) {
        if (f13922a != null) {
            if (TextUtils.isEmpty(str)) {
                str = SyncSysInfo.getPhoneInfoCache();
            }
            f13922a.m16612b(str);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateCuid(String str) {
        NACommonMemCache nACommonMemCache = f13922a;
        if (nACommonMemCache != null) {
            nACommonMemCache.m16611a("cuid", str);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updatePhoneInfo(String str) {
        NACommonMemCache nACommonMemCache = f13922a;
        if (nACommonMemCache != null) {
            String strM16610a = nACommonMemCache.m16610a("logstatistics");
            f13922a.m16612b(str);
            f13922a.m16613b("logstatistics", strM16610a);
        }
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateZid(String str) {
        NACommonMemCache nACommonMemCache = f13922a;
        if (nACommonMemCache != null) {
            nACommonMemCache.m16611a(C30777bt.f117988al, str);
        }
    }

    public SysUpdateUtil() {
        f13922a = C5237e.m16563b();
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateNetworkInfo(Context context) {
        NetworkUtil.updateNetworkProxy(context);
    }

    @Override // com.baidu.mapsdkplatform.comapi.util.SysUpdateObserver
    public void updateNetworkProxy(Context context) {
        NetworkInfo activeNetworkInfo = NetworkUtil.getActiveNetworkInfo(context);
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            String lowerCase = activeNetworkInfo.getTypeName().toLowerCase();
            if (lowerCase.equals("wifi") && activeNetworkInfo.isConnected()) {
                f13923b = false;
                return;
            }
            if (lowerCase.equals("mobile") || (lowerCase.equals("wifi") && !NetworkUtil.isWifiConnected(activeNetworkInfo))) {
                String extraInfo = activeNetworkInfo.getExtraInfo();
                f13923b = false;
                if (extraInfo != null) {
                    String lowerCase2 = extraInfo.toLowerCase();
                    if (!lowerCase2.startsWith("cmwap") && !lowerCase2.startsWith("uniwap") && !lowerCase2.startsWith("3gwap")) {
                        if (lowerCase2.startsWith("ctwap")) {
                            f13924c = "10.0.0.200";
                            f13925d = 80;
                            f13923b = true;
                            return;
                        } else {
                            if (lowerCase2.startsWith("cmnet") || lowerCase2.startsWith("uninet") || lowerCase2.startsWith("ctnet") || lowerCase2.startsWith("3gnet")) {
                                f13923b = false;
                                return;
                            }
                            return;
                        }
                    }
                    f13924c = "10.0.0.172";
                    f13925d = 80;
                    f13923b = true;
                    return;
                }
                String defaultHost = Proxy.getDefaultHost();
                int defaultPort = Proxy.getDefaultPort();
                if (defaultHost != null && defaultHost.length() > 0) {
                    if ("10.0.0.172".equals(defaultHost.trim())) {
                        f13924c = "10.0.0.172";
                        f13925d = defaultPort;
                        f13923b = true;
                    } else if ("10.0.0.200".equals(defaultHost.trim())) {
                        f13924c = "10.0.0.200";
                        f13925d = 80;
                        f13923b = true;
                    }
                }
            }
        }
    }
}
