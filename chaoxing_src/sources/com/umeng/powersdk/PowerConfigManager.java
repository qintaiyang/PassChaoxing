package com.umeng.powersdk;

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
public class PowerConfigManager {

    /* renamed from: b */
    private Context f120448b;

    /* renamed from: c */
    private EfsReporter f120449c;

    /* renamed from: d */
    private int f120450d;

    /* renamed from: f */
    private int f120452f;

    /* renamed from: g */
    private boolean f120453g;

    /* renamed from: a */
    private final String f120447a = "PageConfigManager";

    /* renamed from: e */
    private final int f120451e = 0;

    public PowerConfigManager(Context context, EfsReporter efsReporter) {
        boolean z11;
        boolean z12;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f120450d = 100;
        this.f120453g = false;
        Context applicationContext = context.getApplicationContext();
        this.f120448b = applicationContext;
        this.f120449c = efsReporter;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("efs_power", 0);
        if (sharedPreferences != null) {
            this.f120452f = sharedPreferences.getInt("apm_powerperf_sampling_rate_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.f120448b.getSharedPreferences("efs_power", 0);
        int i11 = sharedPreferences2 != null ? sharedPreferences2.getInt("apm_powerperf_sampling_rate", -1) : -1;
        this.f120449c.getAllSdkConfig(new String[]{"apm_powerperf_sampling_rate", "apm_powerperf_collect_interval", "apm_powerperf_collect_max_period_sec"}, new IConfigCallback() { // from class: com.umeng.powersdk.PowerConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit6;
                try {
                    SharedPreferences sharedPreferences3 = PowerConfigManager.this.f120448b.getSharedPreferences("efs_power", 0);
                    if (sharedPreferences3 == null || (editorEdit6 = sharedPreferences3.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_powerperf_sampling_rate");
                    if (obj != null) {
                        editorEdit6.putInt("apm_powerperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    Object obj2 = map.get("apm_powerperf_collect_interval");
                    if (obj2 != null) {
                        editorEdit6.putInt("apm_powerperf_collect_interval", Integer.parseInt(obj2.toString()));
                    }
                    Object obj3 = map.get("apm_powerperf_collect_max_period_sec");
                    if (obj3 != null) {
                        editorEdit6.putInt("apm_powerperf_collect_max_period_sec", Integer.parseInt(obj3.toString()));
                    }
                    editorEdit6.apply();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        if (i11 != -1) {
            this.f120450d = i11;
        }
        if (SamplingWhiteListUtil.isHitWL()) {
            z12 = true;
        } else {
            SharedPreferences sharedPreferences3 = this.f120448b.getSharedPreferences("efs_power", 0);
            long j11 = sharedPreferences3 != null ? sharedPreferences3.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z13 = sharedPreferences3 != null ? sharedPreferences3.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i12 = this.f120450d;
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
                boolean z14 = i12 != this.f120452f;
                int i13 = this.f120450d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j12 = jCurrentTimeMillis - j11;
                if (z13 && j12 < 86400000 && !z14) {
                    if (PowerManager.isDebug) {
                        Log.d("PageConfigManager", "check in page rate. check in allready.");
                    }
                    z12 = true;
                } else if (j12 >= 86400000 || z14) {
                    if (i13 == 0 || (i13 != 100 && new Random().nextInt(100) > i13)) {
                        if (PowerManager.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random not check in!");
                        }
                        z11 = false;
                    } else {
                        if (PowerManager.isDebug) {
                            Log.d("PageConfigManager", "check in page rate. random check in");
                        }
                        z11 = true;
                    }
                    SharedPreferences sharedPreferences4 = this.f120448b.getSharedPreferences("efs_power", 0);
                    if (sharedPreferences4 != null && (editorEdit2 = sharedPreferences4.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z11);
                        editorEdit2.apply();
                    }
                    if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.apply();
                    }
                    z12 = z11;
                } else if (PowerManager.isDebug) {
                    Log.d("PageConfigManager", "check in page rate. un repeat check in 24 hour!");
                }
            }
            z12 = false;
        }
        this.f120453g = z12;
        SharedPreferences sharedPreferences5 = this.f120448b.getSharedPreferences("efs_power", 0);
        if (sharedPreferences5 == null || (editorEdit5 = sharedPreferences5.edit()) == null) {
            return;
        }
        editorEdit5.putInt("apm_powerperf_sampling_rate_last", this.f120450d);
        editorEdit5.apply();
    }

    public boolean enableTracer() {
        return this.f120453g;
    }
}
