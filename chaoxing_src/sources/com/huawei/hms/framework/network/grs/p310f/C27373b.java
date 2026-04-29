package com.huawei.hms.framework.network.grs.p310f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.local.model.C27397a;
import com.huawei.hms.framework.network.grs.p309e.C27369a;
import com.huawei.hms.framework.network.grs.p314h.C27392c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27373b {

    /* renamed from: b */
    private static final Map<String, C27373b> f103086b = new ConcurrentHashMap(16);

    /* renamed from: c */
    private static final Object f103087c = new Object();

    /* renamed from: a */
    private AbstractC27372a f103088a;

    /* renamed from: a */
    public static C27373b m109970a(String str) {
        return f103086b.get(str);
    }

    /* renamed from: a */
    public C27397a m109972a() {
        return this.f103088a.m109956a();
    }

    /* renamed from: b */
    public Set<String> m109975b() {
        return this.f103088a.m109963b();
    }

    public C27373b(Context context, boolean z11) throws IOException {
        m109971a(context, z11);
        f103086b.put(context.getPackageName(), this);
    }

    /* renamed from: a */
    public String m109973a(Context context, C27369a c27369a, GrsBaseInfo grsBaseInfo, String str, String str2, boolean z11) {
        String strM109957a;
        synchronized (f103087c) {
            strM109957a = this.f103088a.m109957a(context, c27369a, grsBaseInfo, str, str2, z11);
        }
        return strM109957a;
    }

    /* renamed from: a */
    public Map<String, String> m109974a(Context context, C27369a c27369a, GrsBaseInfo grsBaseInfo, String str, boolean z11) {
        Map<String, String> mapM109960a;
        synchronized (f103087c) {
            mapM109960a = this.f103088a.m109960a(context, c27369a, grsBaseInfo, str, z11);
        }
        return mapM109960a;
    }

    /* renamed from: a */
    private void m109971a(Context context, boolean z11) throws IOException {
        String[] strArrSplit;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM110069a = C27392c.m110069a("grs_route_config_files_list.txt", context);
        Logger.m109879i("LocalManagerProxy", "initLocalManager configFileListContent TimeCost:%d  Content:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), strM110069a);
        if (TextUtils.isEmpty(strM110069a)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            strArrSplit = AssetsUtil.list(context, GrsApp.getInstance().getBrand(""));
            Logger.m109878i("LocalManagerProxy", "list by AssetsManager, timeCost:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
        } else {
            strArrSplit = strM110069a.split("#");
        }
        List<String> arrayList = strArrSplit == null ? new ArrayList<>() : Arrays.asList(strArrSplit);
        String appConfigName = GrsApp.getInstance().getAppConfigName();
        Logger.m109878i("LocalManagerProxy", "appConfigName is: " + appConfigName);
        this.f103088a = new C27375d(false, z11);
        if (arrayList.contains("grs_app_global_route_config.json") || !TextUtils.isEmpty(appConfigName)) {
            this.f103088a = new C27375d(context, appConfigName, z11);
        }
        if (!this.f103088a.m109966c() && arrayList.contains("grs_sdk_global_route_config.json")) {
            this.f103088a = new C27374c(context, z11);
        }
        this.f103088a.m109961a(context, arrayList);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("on initLocalManager finish, check appGrs: ");
        sb2.append(this.f103088a.f103081a == null);
        Logger.m109878i("LocalManagerProxy", sb2.toString());
    }
}
