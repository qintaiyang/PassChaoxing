package com.taobao.agoo.p442a;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.client.C30192b;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.android.agoo.common.Config;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30270a {
    public static final String SP_AGOO_BIND_FILE_NAME = "AGOO_BIND";

    /* renamed from: a */
    private ConcurrentMap<String, Integer> f115192a = new ConcurrentHashMap();

    /* renamed from: b */
    private String f115193b;

    /* renamed from: c */
    private long f115194c;

    /* renamed from: d */
    private Context f115195d;

    /* renamed from: a */
    public void m122580a(String str) {
        Integer num = this.f115192a.get(str);
        if (num == null || num.intValue() != 2) {
            this.f115192a.put(str, 2);
            C30192b.m122266a(this.f115195d, "AGOO_BIND", this.f115194c, this.f115192a);
        }
    }

    /* renamed from: b */
    public boolean m122581b(String str) {
        if (this.f115192a.isEmpty()) {
            m122578b();
        }
        Integer num = this.f115192a.get(str);
        ALog.m122468i("AgooBindCache", "isAgooRegistered", "packageName", str, "appStatus", num, "agooBindStatus", this.f115192a);
        return (UtilityImpl.m122491a(Config.PREFERENCES, this.f115195d) || num == null || num.intValue() != 2) ? false : true;
    }

    /* renamed from: d */
    public boolean m122583d(String str) {
        String str2 = this.f115193b;
        return str2 != null && str2.equals(str);
    }

    public C30270a(Context context) {
        if (context != null) {
            this.f115195d = context.getApplicationContext();
            return;
        }
        throw new RuntimeException("Context is null!!");
    }

    /* renamed from: c */
    public void m122582c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f115193b = str;
    }

    /* renamed from: a */
    public void m122579a() {
        this.f115193b = null;
    }

    /* renamed from: b */
    private void m122578b() {
        try {
            String string = this.f115195d.getSharedPreferences("AGOO_BIND", 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.m122471w("AgooBindCache", "restoreAgooClients packs null return", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.f115194c = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.f115194c;
            if (jCurrentTimeMillis < 86400000 + j11) {
                for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    this.f115192a.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
                }
                ALog.m122468i("AgooBindCache", "restoreAgooClients", "mAgooBindStatus", this.f115192a);
                return;
            }
            ALog.m122468i("AgooBindCache", "restoreAgooClients expired", "agooLastFlushTime", Long.valueOf(j11));
            this.f115194c = 0L;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
