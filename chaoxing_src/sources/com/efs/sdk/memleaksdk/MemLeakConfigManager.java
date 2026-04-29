package com.efs.sdk.memleaksdk;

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
public class MemLeakConfigManager {
    private static final int A_DAY = 86400000;
    private static final int MAX_MEMLEAK_TRACE_RATE = 100;
    private boolean mCheckIn;
    private Context mContext;
    private EfsReporter mEfsReporter;
    private int mLastRate;
    private final String TAG = "MemLeakConfigManager";
    private int mCurrentRate = 100;
    private final int DEF_CLOSE_RATE = 0;

    private boolean random(int i11) {
        if (i11 == 0) {
            return false;
        }
        return i11 == 100 || new Random().nextInt(100) <= i11;
    }

    private int getCurrentConfigRate() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        int i11 = sharedPreferences != null ? sharedPreferences.getInt("apm_memleakperf_sampling_rate", -1) : -1;
        this.mEfsReporter.getAllSdkConfig(new String[]{"apm_memleakperf_sampling_rate"}, new IConfigCallback() { // from class: com.efs.sdk.memleaksdk.MemLeakConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public void onChange(Map<String, Object> map) {
                SharedPreferences.Editor editorEdit;
                try {
                    SharedPreferences sharedPreferences2 = MemLeakConfigManager.this.mContext.getSharedPreferences("efs_memleak", 0);
                    if (sharedPreferences2 == null || (editorEdit = sharedPreferences2.edit()) == null || map == null) {
                        return;
                    }
                    Object obj = map.get("apm_memleakperf_sampling_rate");
                    if (obj != null) {
                        editorEdit.putInt("apm_memleakperf_sampling_rate", Integer.parseInt(obj.toString()));
                    }
                    editorEdit.apply();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        });
        return i11;
    }

    private void initRate() {
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences != null) {
            this.mLastRate = sharedPreferences.getInt("apm_memleakperf_sampling_rate_last", 0);
        }
        int currentConfigRate = getCurrentConfigRate();
        if (currentConfigRate != -1) {
            this.mCurrentRate = currentConfigRate;
        }
    }

    private void resetRate() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences == null || (editorEdit = sharedPreferences.edit()) == null) {
            return;
        }
        editorEdit.putInt("apm_memleakperf_sampling_rate_last", this.mCurrentRate);
        editorEdit.apply();
    }

    public boolean enableTracer() {
        return this.mCheckIn;
    }

    public MemLeakConfigManager(Context context, EfsReporter efsReporter) {
        this.mCheckIn = false;
        this.mContext = context.getApplicationContext();
        this.mEfsReporter = efsReporter;
        initRate();
        this.mCheckIn = enableMemleakTracer();
        resetRate();
    }

    private boolean checkIn(boolean z11, Long l11, boolean z12, int i11) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLongValue = jCurrentTimeMillis - l11.longValue();
        boolean z13 = true;
        if (z12 && jLongValue < 86400000 && !z11) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. check in allready.");
            }
            return true;
        }
        if (jLongValue < 86400000 && !z11) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. un repeat check in 24 hour!");
            }
            return false;
        }
        if (random(i11)) {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. random check in");
            }
        } else {
            if (MemLeakManager.isDebug) {
                Log.d("MemLeakConfigManager", "check in page rate. random not check in!");
            }
            z13 = false;
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
            editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z13);
            editorEdit2.apply();
        }
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
            editorEdit.apply();
        }
        return z13;
    }

    private boolean enableMemleakTracer() {
        long j11;
        boolean z11;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        boolean z12 = true;
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        SharedPreferences sharedPreferences = this.mContext.getSharedPreferences("efs_memleak", 0);
        if (sharedPreferences != null) {
            j11 = sharedPreferences.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
        } else {
            j11 = 0;
        }
        if (sharedPreferences != null) {
            z11 = sharedPreferences.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
        } else {
            z11 = false;
        }
        int i11 = this.mCurrentRate;
        if (i11 == 0) {
            if (z11 && sharedPreferences != null && (editorEdit2 = sharedPreferences.edit()) != null) {
                editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
                editorEdit2.commit();
            }
            if (j11 != 0 && sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
                editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
                editorEdit.commit();
            }
            return false;
        }
        if (i11 == this.mLastRate) {
            z12 = false;
        }
        return checkIn(z12, Long.valueOf(j11), z11, this.mCurrentRate);
    }
}
