package com.taobao.accs.client;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.client.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30192b {

    /* renamed from: a */
    private Context f114830a;

    /* renamed from: d */
    private long f114833d;

    /* renamed from: f */
    private String f114835f;

    /* renamed from: b */
    private ConcurrentMap<String, Integer> f114831b = new ConcurrentHashMap();

    /* renamed from: c */
    private ConcurrentMap<String, Set<String>> f114832c = new ConcurrentHashMap();

    /* renamed from: e */
    private String f114834e = "ClientManager_";

    /* renamed from: a */
    public void m122267a(String str) {
        Integer num = this.f114831b.get(str);
        if (num == null || num.intValue() != 2) {
            this.f114831b.put(str, 2);
            m122266a(this.f114830a, this.f114835f, this.f114833d, this.f114831b);
        }
    }

    /* renamed from: b */
    public void m122269b(String str) {
        Integer num = this.f114831b.get(str);
        if (num == null || num.intValue() != 4) {
            this.f114831b.put(str, 4);
            m122266a(this.f114830a, this.f114835f, this.f114833d, this.f114831b);
        }
    }

    /* renamed from: c */
    public boolean m122271c(String str) {
        if (this.f114831b.isEmpty()) {
            m122265a();
        }
        Integer num = this.f114831b.get(str);
        ALog.m122468i(this.f114834e, "isAppBinded", "appStatus", num, "mBindStatus", this.f114831b);
        return num != null && num.intValue() == 2;
    }

    /* renamed from: d */
    public boolean m122272d(String str) {
        Integer num = this.f114831b.get(str);
        return num != null && num.intValue() == 4;
    }

    public C30192b(Context context, String str) {
        this.f114835f = "ACCS_BIND";
        if (context != null) {
            this.f114834e += str;
            this.f114830a = context.getApplicationContext();
            this.f114835f = "ACCS_BIND" + str;
            m122265a();
            return;
        }
        throw new RuntimeException("Context is null!!");
    }

    /* renamed from: e */
    public void m122273e(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f114832c.remove(str);
        } catch (Exception e11) {
            ALog.m122467e(this.f114834e, this.f114834e + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m122268a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Set<String> hashSet = this.f114832c.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
                hashSet.add(str2);
                this.f114832c.put(str, hashSet);
            }
        } catch (Exception e11) {
            ALog.m122467e(this.f114834e, this.f114834e + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public boolean m122270b(String str, String str2) {
        Set<String> set;
        try {
            if (!TextUtils.isEmpty(str) && (set = this.f114832c.get(str)) != null) {
                if (set.contains(str2)) {
                    return true;
                }
            }
        } catch (Exception e11) {
            ALog.m122467e(this.f114834e, this.f114834e + e11.toString(), new Object[0]);
            e11.printStackTrace();
        }
        return false;
    }

    /* renamed from: a */
    private void m122265a() {
        try {
            String string = this.f114830a.getSharedPreferences(this.f114835f, 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.m122471w(this.f114834e, "restoreClients break as packages null", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.f114833d = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.f114833d;
            if (jCurrentTimeMillis < 86400000 + j11) {
                for (int i11 = 1; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    this.f114831b.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
                }
                ALog.m122468i(this.f114834e, "restoreClients success", "mBindStatus", this.f114831b);
                return;
            }
            ALog.m122468i(this.f114834e, "restoreClients expired", "lastFlushTime", Long.valueOf(j11));
            this.f114833d = 0L;
        } catch (Exception e11) {
            ALog.m122470w(this.f114834e, "restoreClients", e11, new Object[0]);
        }
    }

    /* renamed from: a */
    public static void m122266a(Context context, String str, long j11, Map<String, Integer> map) {
        try {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            JSONArray jSONArray = new JSONArray();
            if (j11 > 0 && j11 < System.currentTimeMillis()) {
                jSONArray.put(j11);
            } else {
                jSONArray.put(System.currentTimeMillis() - (Math.random() * 8.64E7d));
            }
            for (String str2 : strArr) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("p", str2);
                jSONObject.put("s", map.get(str2).intValue());
                jSONArray.put(jSONObject);
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString("bind_status", jSONArray.toString());
            editorEdit.apply();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
