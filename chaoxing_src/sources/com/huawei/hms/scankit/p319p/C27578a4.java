package com.huawei.hms.scankit.p319p;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.hatool.HmsHiAnalyticsUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.slf4j.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.a4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27578a4 {

    /* renamed from: h */
    private static volatile C27578a4 f103869h = new C27578a4();

    /* renamed from: i */
    private static String[] f103870i = {"AD", "AL", "AN", "AT", "AU", "AX", "BA", "BE", "BG", "BQ", "CA", "CH", "CW", "CY", "CZ", "DE", "DK", "EE", "ES", "FI", "FO", "FR", "GB", "GG", "GI", "GL", "GR", "HR", "HU", "IE", "IL", "IM", "IS", "IT", "JE", "LI", "LT", "LU", "LV", "MC", ClarityItem.f95264MD, "ME", "MF", "MK", "MT", "NL", "NO", "NZ", "PL", "PM", "PT", "RO", "RS", "SE", "SI", "SJ", "SK", "SM", "SX", "TR", "UA", "UM", "US", "VA", "VC", "XK", "YK"};

    /* renamed from: c */
    private volatile boolean f103873c;

    /* renamed from: d */
    private volatile long f103874d;

    /* renamed from: a */
    private Timer f103871a = new Timer();

    /* renamed from: b */
    private volatile boolean f103872b = true;

    /* renamed from: e */
    private volatile boolean f103875e = false;

    /* renamed from: f */
    private final Lock f103876f = new ReentrantLock();

    /* renamed from: g */
    private List<b> f103877g = new ArrayList(5);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.a4$a */
    public class a extends Thread {
        public a(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            C27578a4.this.m111026d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.a4$b */
    public class b {

        /* renamed from: a */
        private String f103879a;

        /* renamed from: b */
        private LinkedHashMap<String, String> f103880b;

        public /* synthetic */ b(C27578a4 c27578a4, String str, LinkedHashMap linkedHashMap, a aVar) {
            this(str, linkedHashMap);
        }

        private b(String str, LinkedHashMap<String, String> linkedHashMap) {
            this.f103879a = str;
            this.f103880b = linkedHashMap;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.a4$c */
    public class c extends TimerTask {
        private c() {
        }

        public /* synthetic */ c(C27578a4 c27578a4, a aVar) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                C27578a4.this.f103872b = true;
                HmsHiAnalyticsUtils.onReport();
            } catch (Exception e11) {
                C27718o4.m111792b("ScanHiAnalytics", e11.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static C27578a4 m111023b() {
        return f103869h;
    }

    /* renamed from: c */
    private void m111025c(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (!this.f103875e) {
            HmsHiAnalyticsUtils.onEvent(0, str, linkedHashMap);
            HmsHiAnalyticsUtils.onEvent(1, str, linkedHashMap);
        }
        if (this.f103872b) {
            this.f103872b = false;
            this.f103871a.schedule(new c(this, null), 3000L);
        }
        C27718o4.m111794d("ScanHiAnalytics", str + " " + linkedHashMap.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m111026d() {
        if (!this.f103876f.tryLock() || this.f103873c) {
            return;
        }
        try {
            Context context = DynamicModuleInitializer.getContext();
            if (context == null) {
                return;
            }
            String strM111018a = m111018a(context);
            if (strM111018a != null && !strM111018a.isEmpty()) {
                HmsHiAnalyticsUtils.init(context, false, false, false, strM111018a, context.getPackageName());
                HmsHiAnalyticsUtils.enableLog();
                m111019a();
            }
        } finally {
            this.f103876f.unlock();
        }
    }

    /* renamed from: b */
    public void m111027b(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (this.f103873c) {
            m111025c(str, linkedHashMap);
        } else {
            m111021a(str, linkedHashMap);
            m111024c();
        }
    }

    private C27578a4() {
    }

    /* renamed from: a */
    private synchronized void m111021a(String str, LinkedHashMap<String, String> linkedHashMap) {
        if (this.f103873c) {
            m111025c(str, linkedHashMap);
        } else {
            if (this.f103877g.size() >= 100) {
                return;
            }
            this.f103877g.add(new b(this, str, linkedHashMap, null));
        }
    }

    /* renamed from: a */
    private synchronized void m111019a() {
        try {
            this.f103873c = true;
            for (b bVar : this.f103877g) {
                m111025c(bVar.f103879a, bVar.f103880b);
            }
            this.f103877g = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    private void m111024c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f103874d > 6000) {
            this.f103874d = jCurrentTimeMillis;
            new a("ScanHiAnalytics").start();
        }
    }

    /* renamed from: a */
    private String m111018a(Context context) {
        try {
            GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
            String strM111007a = new C27575a1(context, false).m111007a();
            Log.i("ScanHiAnalytics", "getCollectURL:localCountryCode " + strM111007a);
            if (strM111007a != null && !strM111007a.isEmpty() && !"UNKNOWN".equals(strM111007a)) {
                grsBaseInfo.setSerCountry(strM111007a.toUpperCase(Locale.ENGLISH));
            }
            if (Arrays.asList(f103870i).contains(strM111007a)) {
                this.f103875e = true;
            }
            GrsClient grsClient = new GrsClient(context, grsBaseInfo);
            String strSynGetGrsUrl = grsClient.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", "ROOTNEW");
            if (TextUtils.isEmpty(strSynGetGrsUrl)) {
                strSynGetGrsUrl = grsClient.synGetGrsUrl("com.huawei.cloud.mlkithianalytics", Logger.ROOT_LOGGER_NAME);
            }
            Log.i("ScanHiAnalytics", "grs get url success: " + strSynGetGrsUrl + "  countryCode = " + grsBaseInfo.getSerCountry());
            return strSynGetGrsUrl;
        } catch (RuntimeException | Exception unused) {
            return null;
        }
    }
}
