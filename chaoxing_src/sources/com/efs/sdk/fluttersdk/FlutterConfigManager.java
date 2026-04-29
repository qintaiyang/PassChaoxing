package com.efs.sdk.fluttersdk;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Environment;
import android.os.StatFs;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.base.samplingwhitelist.SamplingWhiteListUtil;
import com.umeng.analytics.pro.C30777bt;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FlutterConfigManager {

    /* renamed from: c */
    private EfsReporter f97288c;

    /* renamed from: k */
    private Context f97296k;

    /* renamed from: a */
    private final String f97286a = "FlutterConfigManager";

    /* renamed from: b */
    private final int f97287b = 0;

    /* renamed from: d */
    private int f97289d = 0;

    /* renamed from: e */
    private int f97290e = 0;

    /* renamed from: f */
    private int f97291f = 0;

    /* renamed from: g */
    private int f97292g = 0;

    /* renamed from: h */
    private boolean f97293h = false;

    /* renamed from: i */
    private boolean f97294i = false;

    /* renamed from: j */
    private boolean f97295j = false;

    /* renamed from: l */
    private boolean f97297l = false;

    /* renamed from: b */
    public static /* synthetic */ boolean m104410b(FlutterConfigManager flutterConfigManager) {
        flutterConfigManager.f97297l = true;
        return true;
    }

    public Map<String, Object> getCloudConfig() {
        if (!this.f97297l) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("flutter_pv_max_count", Integer.valueOf(this.f97290e));
        map.put("flutter_dart_exception_state", Integer.valueOf(this.f97291f));
        map.put("flutter_dart_exception_max_count", Integer.valueOf(this.f97292g));
        map.put("flutter_pv_sampling_hit", Boolean.valueOf(this.f97293h));
        map.put("flutter_pv_detail_sampling_hit", Boolean.valueOf(this.f97294i));
        map.put("flutter_http_sampling_hit", Boolean.valueOf(this.f97295j));
        return map;
    }

    public Map<String, Object> getNativeParams() {
        if (!this.f97297l) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            try {
                Intent intentRegisterReceiver = this.f97296k.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                map.put(C30777bt.f117949Z, Integer.valueOf(intentRegisterReceiver.getIntExtra("level", 0)));
                map.put("temperature", Integer.valueOf(intentRegisterReceiver.getIntExtra("temperature", 0)));
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                map.put("disk_ratio", String.format(Locale.getDefault(), "%.2f", Double.valueOf(((statFs.getAvailableBlocksLong() * r3) / (statFs.getBlockCountLong() * statFs.getBlockSizeLong())) * 100.0d)));
                map.putAll(GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap());
                map.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
                return map;
            } catch (Throwable unused) {
                return map;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public boolean isFlutterEnable() {
        return this.f97293h;
    }

    public FlutterConfigManager(Context context, EfsReporter efsReporter) {
        this.f97296k = context;
        this.f97288c = efsReporter;
        efsReporter.getAllSdkConfig(new String[]{"flutter_pv_sampling_rate", "flutter_pv_max_count", "flutter_dart_exception_state", "flutter_dart_exception_max_count", "flutter_http_state", "flutter_http_rate", "flutter_page_state", "flutter_page_rate"}, new IConfigCallback() { // from class: com.efs.sdk.fluttersdk.FlutterConfigManager.1
            @Override // com.efs.sdk.base.observer.IConfigCallback
            public final void onChange(Map<String, Object> map) {
                try {
                    Object obj = map.get("flutter_pv_sampling_rate");
                    if (obj != null) {
                        FlutterConfigManager.this.f97289d = Integer.parseInt(obj.toString());
                        FlutterConfigManager flutterConfigManager = FlutterConfigManager.this;
                        flutterConfigManager.f97293h = FlutterConfigManager.m104407a(flutterConfigManager.f97289d);
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    Object obj2 = map.get("flutter_pv_max_count");
                    if (obj2 != null) {
                        FlutterConfigManager.this.f97290e = Integer.parseInt(obj2.toString());
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    Object obj3 = map.get("flutter_dart_exception_state");
                    if (obj3 != null) {
                        FlutterConfigManager.this.f97291f = Integer.parseInt(obj3.toString());
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    Object obj4 = map.get("flutter_dart_exception_max_count");
                    if (obj4 != null) {
                        FlutterConfigManager.this.f97292g = Integer.parseInt(obj4.toString());
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                boolean z11 = false;
                try {
                    Object obj5 = map.get("flutter_page_state");
                    Object obj6 = map.get("flutter_page_rate");
                    if (obj5 != null && obj6 != null) {
                        int i11 = Integer.parseInt(obj5.toString());
                        int i12 = Integer.parseInt(obj6.toString());
                        FlutterConfigManager.this.f97294i = i11 == 100 && FlutterConfigManager.m104407a(i12);
                    }
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                try {
                    Object obj7 = map.get("flutter_http_state");
                    Object obj8 = map.get("flutter_http_rate");
                    if (obj7 != null && obj8 != null) {
                        int i13 = Integer.parseInt(obj7.toString());
                        int i14 = Integer.parseInt(obj8.toString());
                        FlutterConfigManager flutterConfigManager2 = FlutterConfigManager.this;
                        if (i13 == 100 && FlutterConfigManager.m104407a(i14)) {
                            z11 = true;
                        }
                        flutterConfigManager2.f97295j = z11;
                    }
                } catch (Throwable th7) {
                    th7.printStackTrace();
                }
                FlutterConfigManager.m104410b(FlutterConfigManager.this);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m104407a(int i11) {
        if (SamplingWhiteListUtil.isHitWL()) {
            return true;
        }
        if (i11 != 0) {
            return i11 == 100 || new Random().nextInt(100) <= i11;
        }
        return false;
    }
}
