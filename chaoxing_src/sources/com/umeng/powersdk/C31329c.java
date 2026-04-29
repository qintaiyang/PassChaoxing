package com.umeng.powersdk;

import android.app.Activity;
import android.os.BatteryManager;
import com.efs.sdk.base.core.config.GlobalInfoManager;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* renamed from: com.umeng.powersdk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31329c {

    /* renamed from: a */
    int f120467a;

    /* renamed from: b */
    int f120468b;

    /* renamed from: c */
    int f120469c;

    /* renamed from: d */
    WeakReference<Activity> f120470d;

    /* renamed from: e */
    boolean f120471e;

    /* renamed from: f */
    int f120472f;

    /* renamed from: g */
    boolean f120473g;

    /* renamed from: com.umeng.powersdk.c$a */
    public static class a {

        /* renamed from: a */
        private static final C31329c f120483a = new C31329c(0);
    }

    private C31329c() {
        this.f120467a = 1;
        this.f120468b = 0;
        this.f120469c = 0;
        this.f120471e = true;
    }

    public /* synthetic */ C31329c(byte b11) {
        this();
    }

    /* renamed from: a */
    public final JSONObject m126946a() {
        JSONObject jSONObject = new JSONObject();
        try {
            BatteryManager batteryManager = (BatteryManager) PowerManager.getApplicationContext().getSystemService("batterymanager");
            if (batteryManager != null) {
                float longProperty = batteryManager.getLongProperty(2);
                if (longProperty >= 10000.0f || longProperty <= -10000.0f) {
                    longProperty /= 1000.0f;
                }
                jSONObject.put("ci", Math.abs(longProperty));
            }
        } catch (Throwable unused) {
        }
        try {
            C31327a c31327aM126944a = C31328b.m126943a(PowerManager.getApplicationContext()).m126944a();
            jSONObject.put("le", c31327aM126944a.f120459a);
            jSONObject.put("vo", c31327aM126944a.f120460b);
            jSONObject.put("te", c31327aM126944a.f120461c);
            jSONObject.put("st", c31327aM126944a.f120462d);
            jSONObject.put("ch", c31327aM126944a.f120463e);
            jSONObject.put("ts", c31327aM126944a.f120464f);
            try {
                long jLongValue = ((Long) GlobalInfoManager.getInstance().getGlobalInfo().getGlobalInfoMap().get("stime")).longValue();
                if (jLongValue > 0) {
                    jSONObject.put("ptime", System.currentTimeMillis() - jLongValue);
                }
            } catch (Throwable unused2) {
            }
            WeakReference<Activity> weakReference = this.f120470d;
            if (weakReference != null) {
                jSONObject.put("c_act", weakReference.get().getClass().getName());
            }
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }
}
