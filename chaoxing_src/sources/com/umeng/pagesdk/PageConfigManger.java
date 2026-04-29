package com.umeng.pagesdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p290pa.config.ConfigManager;
import java.util.Map;
import java.util.Random;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PageConfigManger {
    public static final String APM_FPSPERF_COLLECT_INTERVAL = "apm_pageperf_collect_interval";
    public static final String APM_FPSPERF_COLLECT_INTERVAL_TOGETHER = "apm_pageperf_collect_interval_together";
    public static final String APM_FPSPERF_COLLECT_MAX_PERIOD_SEC = "apm_pageperf_collect_max_period_sec";

    /* renamed from: b */
    private Context f120406b;

    /* renamed from: c */
    private EfsReporter f120407c;

    /* renamed from: d */
    private int f120408d;

    /* renamed from: f */
    private int f120410f;

    /* renamed from: g */
    private boolean f120411g;

    /* renamed from: a */
    private final String f120405a = "PageConfigManager";

    /* renamed from: e */
    private final int f120409e = 0;

    public PageConfigManger(Context context, EfsReporter efsReporter) {
        boolean z11;
        boolean z12;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f120408d = 100;
        this.f120411g = false;
        Context applicationContext = context.getApplicationContext();
        this.f120406b = applicationContext;
        this.f120407c = efsReporter;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("efs_page", 0);
        if (sharedPreferences != null) {
            this.f120410f = sharedPreferences.getInt("apm_pageperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.f120406b.getSharedPreferences("efs_page", 0);
        int i11 = sharedPreferences2 != null ? sharedPreferences2.getInt("apm_pageperf_sampling_rate", -1) : -1;
        this.f120407c.getAllSdkConfig(new String[]{"apm_pageperf_sampling_rate", APM_FPSPERF_COLLECT_INTERVAL, APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, APM_FPSPERF_COLLECT_MAX_PERIOD_SEC}, new IConfigCallback() { // from class: com.umeng.pagesdk.PageConfigManger.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit6;
                try {
                    SharedPreferences sharedPreferences3 = PageConfigManger.this.f120406b.getSharedPreferences("efs_page", 0);
                    if (sharedPreferences3 == null || (editorEdit6 = sharedPreferences3.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_pageperf_sampling_rate");
                    if (obj != null) {
                        editorEdit6.putInt("apm_pageperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    Object obj2 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL);
                    if (obj2 != null) {
                        editorEdit6.putFloat(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL, Float.parseFloat(obj2.toString()) * 1000.0f);
                    }
                    Object obj3 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER);
                    if (obj3 != null) {
                        editorEdit6.putInt(PageConfigManger.APM_FPSPERF_COLLECT_INTERVAL_TOGETHER, Integer.parseInt(obj3.toString()));
                    }
                    Object obj4 = map.get(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC);
                    if (obj4 != null) {
                        editorEdit6.putLong(PageConfigManger.APM_FPSPERF_COLLECT_MAX_PERIOD_SEC, Long.parseLong(obj4.toString()) * 1000);
                    }
                    editorEdit6.commit();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i11 != -1) {
            this.f120408d = i11;
        }
        if (SamplingWhiteListUtil.isHitWL()) {
            z12 = true;
        } else {
            SharedPreferences sharedPreferences3 = this.f120406b.getSharedPreferences("efs_page", 0);
            long j11 = sharedPreferences3 != null ? sharedPreferences3.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z13 = sharedPreferences3 != null ? sharedPreferences3.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i12 = this.f120408d;
            if (i12 == 0) {
                if (z13 && sharedPreferences3 != null && (editorEdit4 = sharedPreferences3.edit()) != null) {
                    editorEdit4.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
                    editorEdit4.commit();
                }
                if (j11 != 0 && sharedPreferences3 != null && (editorEdit3 = sharedPreferences3.edit()) != null) {
                    editorEdit3.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
                    editorEdit3.commit();
                }
            } else {
                boolean z14 = i12 != this.f120410f;
                int i13 = this.f120408d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j12 = jCurrentTimeMillis - j11;
                if (z13 && j12 < 86400000 && !z14) {
                    if (PageManger.isDebug) {
                        Log.d("PageConfigManager", "check in page rate. check in allready.");
                    }
                    z12 = true;
                } else if (j12 >= 86400000 || z14) {
                    if (i13 == 0 || (i13 != 100 && new Random().nextInt(100) > i13)) {
                        if (PageManger.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random not check in!");
                        }
                        z11 = false;
                    } else {
                        if (PageManger.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random check in");
                        }
                        z11 = true;
                    }
                    SharedPreferences sharedPreferences4 = this.f120406b.getSharedPreferences("efs_page", 0);
                    if (sharedPreferences4 != null && (editorEdit2 = sharedPreferences4.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z11);
                        editorEdit2.commit();
                    }
                    if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.commit();
                    }
                    z12 = z11;
                } else if (PageManger.isDebug) {
                    Log.d("PageConfigManager", "check in page rate. un repeat check in 24 hour!");
                }
            }
            z12 = false;
        }
        this.f120411g = z12;
        SharedPreferences sharedPreferences5 = this.f120406b.getSharedPreferences("efs_page", 0);
        if (sharedPreferences5 == null || (editorEdit5 = sharedPreferences5.edit()) == null) {
            return;
        }
        editorEdit5.putInt("apm_pageperf_sampling_rate_last", this.f120408d);
        editorEdit5.commit();
    }

    public boolean enableTracer() {
        return this.f120411g;
    }
}
