package com.efs.sdk.launch;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p290pa.config.ConfigManager;
import java.util.Map;
import java.util.Random;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class LaunchConfigManager {

    /* renamed from: a */
    private final String f97314a = "LaunchConfigManager";

    /* renamed from: b */
    private final int f97315b = 0;

    /* renamed from: c */
    private EfsReporter f97316c;

    /* renamed from: d */
    private int f97317d;

    /* renamed from: e */
    private int f97318e;

    /* renamed from: f */
    private boolean f97319f;

    /* renamed from: g */
    private Context f97320g;

    public LaunchConfigManager(Context context, EfsReporter efsReporter) {
        boolean z11;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f97317d = 100;
        this.f97319f = false;
        Context applicationContext = context.getApplicationContext();
        this.f97320g = applicationContext;
        this.f97316c = efsReporter;
        SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("efs_launch", 0);
        if (sharedPreferences2 != null) {
            this.f97318e = sharedPreferences2.getInt("apm_startperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences3 = this.f97320g.getSharedPreferences("efs_launch", 0);
        int i11 = sharedPreferences3 != null ? sharedPreferences3.getInt("apm_startperf_sampling_rate", -1) : -1;
        this.f97316c.getAllSdkConfig(new String[]{"apm_startperf_sampling_rate"}, new IConfigCallback() { // from class: com.efs.sdk.launch.LaunchConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences sharedPreferences4;
                SharedPreferences.Editor editorEdit6;
                try {
                    Object obj = map.get("apm_startperf_sampling_rate");
                    if (obj == null || (sharedPreferences4 = LaunchConfigManager.this.f97320g.getSharedPreferences("efs_launch", 0)) == null || (editorEdit6 = sharedPreferences4.edit()) == null) {
                        return;
                    }
                    editorEdit6.putInt("apm_startperf_sampling_rate", Integer.parseInt(obj.toString()));
                    editorEdit6.commit();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i11 != -1) {
            this.f97317d = i11;
        }
        SharedPreferences sharedPreferences4 = this.f97320g.getSharedPreferences("efs_launch", 0);
        long j11 = sharedPreferences4 != null ? sharedPreferences4.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
        boolean z12 = sharedPreferences4 != null ? sharedPreferences4.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
        if (this.f97317d != 0) {
            z11 = true;
            if (!SamplingWhiteListUtil.isHitWL()) {
                boolean z13 = this.f97317d != this.f97318e;
                int i12 = this.f97317d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j12 = jCurrentTimeMillis - j11;
                if (!z12 || j12 >= 86400000 || z13) {
                    if (j12 >= 86400000 || z13) {
                        if (i12 == 0 || (i12 != 100 && new Random().nextInt(100) > i12)) {
                            if (LaunchManager.isDebug) {
                                Log.d("LaunchConfigManager", "random not check in!");
                            }
                            z11 = false;
                        } else if (LaunchManager.isDebug) {
                            Log.d("LaunchConfigManager", "random check in");
                        }
                        SharedPreferences sharedPreferences5 = this.f97320g.getSharedPreferences("efs_launch", 0);
                        if (sharedPreferences5 != null && (editorEdit2 = sharedPreferences5.edit()) != null) {
                            editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z11);
                            editorEdit2.commit();
                        }
                        if (sharedPreferences5 != null && (editorEdit = sharedPreferences5.edit()) != null) {
                            editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                            editorEdit.commit();
                        }
                    } else if (LaunchManager.isDebug) {
                        Log.d("LaunchConfigManager", "un repeat check in 24 hour!");
                    }
                } else if (LaunchManager.isDebug) {
                    Log.d("LaunchConfigManager", " check in allready");
                }
            }
            this.f97319f = z11;
            sharedPreferences = this.f97320g.getSharedPreferences("efs_launch", 0);
            if (sharedPreferences != null || (editorEdit3 = sharedPreferences.edit()) == null) {
            }
            editorEdit3.putInt("apm_startperf_sampling_rate_last", this.f97317d);
            editorEdit3.commit();
            return;
        }
        if (z12 && sharedPreferences4 != null && (editorEdit5 = sharedPreferences4.edit()) != null) {
            editorEdit5.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
            editorEdit5.commit();
        }
        if (j11 != 0 && sharedPreferences4 != null && (editorEdit4 = sharedPreferences4.edit()) != null) {
            editorEdit4.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
            editorEdit4.commit();
        }
        z11 = false;
        this.f97319f = z11;
        sharedPreferences = this.f97320g.getSharedPreferences("efs_launch", 0);
        if (sharedPreferences != null) {
        }
    }

    public boolean enableTracer() {
        return this.f97319f;
    }
}
