package com.efs.sdk.net;

import android.content.Context;
import android.content.SharedPreferences;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.efs.sdk.p290pa.config.ConfigManager;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NetConfigManager {

    /* renamed from: c */
    private EfsReporter f98252c;

    /* renamed from: d */
    private int f98253d;

    /* renamed from: e */
    private int f98254e;

    /* renamed from: f */
    private int f98255f;

    /* renamed from: g */
    private int f98256g;

    /* renamed from: k */
    private boolean f98260k;

    /* renamed from: l */
    private Context f98261l;

    /* renamed from: m */
    private int f98262m;

    /* renamed from: a */
    private final String f98250a = "NetConfigManager";

    /* renamed from: b */
    private final int f98251b = 0;

    /* renamed from: h */
    private int f98257h = 100;

    /* renamed from: i */
    private int f98258i = 10;

    /* renamed from: j */
    private int f98259j = 0;

    /* renamed from: n */
    private boolean f98263n = false;

    /* renamed from: o */
    private boolean f98264o = false;

    /* renamed from: p */
    private boolean f98265p = false;

    /* renamed from: q */
    private boolean f98266q = false;

    /* renamed from: r */
    private boolean f98267r = false;

    public NetConfigManager(Context context, EfsReporter efsReporter) {
        int i11;
        boolean z11;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorEdit3;
        SharedPreferences.Editor editorEdit4;
        SharedPreferences.Editor editorEdit5;
        this.f98253d = 0;
        this.f98254e = 0;
        this.f98260k = false;
        this.f98262m = -1;
        Context applicationContext = context.getApplicationContext();
        this.f98261l = applicationContext;
        this.f98252c = efsReporter;
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("net_launch", 0);
        if (sharedPreferences != null) {
            this.f98255f = sharedPreferences.getInt("apm_netperf_sampling_rate_last", 0);
            this.f98256g = sharedPreferences.getInt("apm_netperf_extra_last", 0);
        }
        SharedPreferences sharedPreferences2 = this.f98261l.getSharedPreferences("net_launch", 0);
        if (sharedPreferences2 != null) {
            i11 = sharedPreferences2.getInt("apm_netperf_sampling_rate", -1);
            this.f98254e = sharedPreferences2.getInt("apm_netperf_extra", -1);
        } else {
            i11 = -1;
        }
        this.f98252c.getAllSdkConfig(new String[]{"apm_netperf_sampling_rate", "apm_netperf_day_limit", "apm_netperf_data_rate", "apm_netperf_dtet", "apm_netperf_extra", "apm_netperf_bd_state", "apm_netperf_res_bd_state", "apm_netperf_req_hd_state", "apm_netperf_res_hd_state"}, new IConfigCallback() { // from class: com.efs.sdk.net.NetConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                SharedPreferences sharedPreferences3;
                final SharedPreferences.Editor editorEdit6;
                SharedPreferences sharedPreferences4;
                final SharedPreferences.Editor editorEdit7;
                try {
                    final Object obj = map.get("apm_netperf_sampling_rate");
                    if (obj != null && (sharedPreferences4 = NetConfigManager.this.f98261l.getSharedPreferences("net_launch", 0)) != null && (editorEdit7 = sharedPreferences4.edit()) != null) {
                        new Thread(new Runnable() { // from class: com.efs.sdk.net.NetConfigManager.1.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public final void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                editorEdit7.putInt("apm_netperf_sampling_rate", Integer.parseInt(obj.toString()));
                                editorEdit7.commit();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }).start();
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    final Object obj2 = map.get("apm_netperf_extra");
                    if (obj2 != null && (sharedPreferences3 = NetConfigManager.this.f98261l.getSharedPreferences("net_launch", 0)) != null && (editorEdit6 = sharedPreferences3.edit()) != null) {
                        new Thread(new Runnable() { // from class: com.efs.sdk.net.NetConfigManager.1.2
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public final void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                editorEdit6.putInt("apm_netperf_extra", Integer.parseInt(obj2.toString()));
                                editorEdit6.commit();
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }).start();
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    NetConfigManager.this.f98257h = Integer.parseInt(map.get("apm_netperf_day_limit").toString());
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    Object obj3 = map.get("apm_netperf_data_rate");
                    if (obj3 != null) {
                        NetConfigManager.this.f98258i = Integer.parseInt(obj3.toString());
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                try {
                    Object obj4 = map.get("apm_netperf_dtet");
                    if (obj4 != null) {
                        NetConfigManager.this.f98259j = Integer.parseInt(obj4.toString());
                    }
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                try {
                    Object obj5 = map.get("apm_netperf_bd_state");
                    if (obj5 != null) {
                        NetConfigManager.this.f98263n = Integer.parseInt(obj5.toString()) == 100;
                    }
                } catch (Throwable th7) {
                    th7.printStackTrace();
                }
                try {
                    Object obj6 = map.get("apm_netperf_res_bd_state");
                    if (obj6 != null) {
                        NetConfigManager.this.f98264o = Integer.parseInt(obj6.toString()) == 100;
                    }
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
                try {
                    Object obj7 = map.get("apm_netperf_req_hd_state");
                    if (obj7 != null) {
                        NetConfigManager.this.f98265p = Integer.parseInt(obj7.toString()) == 100;
                    }
                } catch (Throwable th9) {
                    th9.printStackTrace();
                }
                try {
                    Object obj8 = map.get("apm_netperf_res_hd_state");
                    if (obj8 != null) {
                        NetConfigManager.this.f98266q = Integer.parseInt(obj8.toString()) == 100;
                    }
                } catch (Throwable th10) {
                    th10.printStackTrace();
                }
            }
        });
        if (i11 != -1) {
            this.f98253d = i11;
        }
        if (SamplingWhiteListUtil.isHitWL()) {
            z11 = true;
        } else {
            SharedPreferences sharedPreferences3 = this.f98261l.getSharedPreferences("net_launch", 0);
            long j11 = sharedPreferences3 != null ? sharedPreferences3.getLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L) : 0L;
            boolean z12 = sharedPreferences3 != null ? sharedPreferences3.getBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false) : false;
            int i12 = this.f98253d;
            if (i12 == 0) {
                if (z12 && sharedPreferences3 != null && (editorEdit4 = sharedPreferences3.edit()) != null) {
                    editorEdit4.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, false);
                    editorEdit4.commit();
                }
                if (j11 != 0 && sharedPreferences3 != null && (editorEdit3 = sharedPreferences3.edit()) != null) {
                    editorEdit3.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, 0L);
                    editorEdit3.commit();
                }
            } else {
                boolean z13 = Math.max(i12, this.f98254e) != Math.max(this.f98255f, this.f98256g);
                int iMax = Math.max(this.f98253d, this.f98254e);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j12 = jCurrentTimeMillis - j11;
                if (z12 && j12 < 86400000 && !z13) {
                    Log.m104351d("NetConfigManager", " check in allready");
                    z11 = true;
                } else if (j12 >= 86400000 || z13) {
                    if (m105069a(iMax)) {
                        Log.m104351d("NetConfigManager", "random check in");
                        z11 = true;
                    } else {
                        Log.m104351d("NetConfigManager", "random not check in!");
                        z11 = false;
                    }
                    SharedPreferences sharedPreferences4 = this.f98261l.getSharedPreferences("net_launch", 0);
                    if (sharedPreferences4 != null && (editorEdit2 = sharedPreferences4.edit()) != null) {
                        editorEdit2.putBoolean(ConfigManager.FLAG_PA_CHECK_IN_STATE, z11);
                        editorEdit2.commit();
                    }
                    if (sharedPreferences4 != null && (editorEdit = sharedPreferences4.edit()) != null) {
                        editorEdit.putLong(ConfigManager.FLAG_PA_FORE_CHECK_TIME, jCurrentTimeMillis);
                        editorEdit.commit();
                    }
                } else {
                    Log.m104351d("NetConfigManager", "un repeat check in 24 hour!");
                }
            }
            z11 = false;
        }
        this.f98260k = z11;
        SharedPreferences sharedPreferences5 = this.f98261l.getSharedPreferences("net_launch", 0);
        if (sharedPreferences5 != null && (editorEdit5 = sharedPreferences5.edit()) != null) {
            editorEdit5.putInt("apm_netperf_sampling_rate_last", this.f98253d);
            editorEdit5.putInt("apm_netperf_extra_last", this.f98254e);
            editorEdit5.commit();
        }
        int i13 = this.f98253d;
        int i14 = this.f98254e;
        if (i13 >= i14) {
            this.f98262m = 0;
            return;
        }
        if (i14 == 0) {
            this.f98262m = 0;
        } else if (m105069a((i13 * 100) / i14)) {
            this.f98262m = 0;
        } else {
            this.f98262m = 1;
        }
    }

    public boolean enableTracer() {
        return this.f98260k;
    }

    public int getDataRate() {
        return this.f98258i;
    }

    public int getDayLimit() {
        return this.f98257h;
    }

    public int getExtraDataRate() {
        return this.f98259j;
    }

    public int getExtraRateFlag() {
        return this.f98262m;
    }

    public boolean getNetRequestBodyCollectState() {
        return this.f98263n;
    }

    public boolean getNetRequestHeaderCollectState() {
        return this.f98265p;
    }

    public boolean getNetResponseBodyCollectState() {
        return this.f98264o;
    }

    public boolean getNetResponseHeaderCollectState() {
        return this.f98266q;
    }

    public boolean isStrategyHitCurrentProcess() {
        return this.f98267r;
    }

    public void setStrategyHitCurrentProcess(boolean z11) {
        this.f98267r = z11;
    }

    /* renamed from: a */
    private static boolean m105069a(int i11) {
        if (i11 == 0) {
            return false;
        }
        return i11 == 100 || new Random().nextInt(100) <= i11;
    }
}
