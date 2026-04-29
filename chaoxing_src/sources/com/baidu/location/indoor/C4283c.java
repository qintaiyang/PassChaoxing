package com.baidu.location.indoor;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.p102b.C4167r;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4280i;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;

/* renamed from: com.baidu.location.indoor.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4283c {

    /* renamed from: a */
    public CopyOnWriteArrayList<C4282b> f10248a;

    /* renamed from: b */
    public CopyOnWriteArrayList<C4292l> f10249b;

    /* renamed from: c */
    private SharedPreferences f10250c;

    /* renamed from: d */
    private a f10251d;

    /* renamed from: e */
    private boolean f10252e;

    /* renamed from: f */
    private C4282b f10253f;

    /* renamed from: g */
    private long f10254g;

    /* renamed from: h */
    private String f10255h;

    /* renamed from: i */
    private C4292l f10256i;

    /* renamed from: com.baidu.location.indoor.c$1, reason: invalid class name */
    public class AnonymousClass1 {
    }

    /* renamed from: com.baidu.location.indoor.c$a */
    public class a extends AbstractC4278g {

        /* renamed from: a */
        public boolean f10257a;

        /* renamed from: b */
        final /* synthetic */ C4283c f10258b;

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10039dO = 2;
            this.f10258b.f10250c.getString("Indoor-> BleWalkNavConfig_ver", "0");
            this.f10042dR.put("ver", "0");
            this.f10042dR.put("newIn", "newIn");
            this.f10042dR.put("sdk", Float.valueOf(9.571f));
            this.f10042dR.put("stp", 1);
            this.f10042dR.put("city_code", this.f10258b.f10255h);
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) throws Throwable {
            if (z9 && !TextUtils.isEmpty(this.f10040dP)) {
                try {
                    byte[] bArrM10606b = C4280i.m10606b(Base64.decode(new JSONObject(this.f10040dP).optString(AbstractC6021e.f18737m).getBytes(), 0));
                    String str = bArrM10606b != null ? new String(bArrM10606b, "UTF-8") : "";
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.f10258b.f10250c != null) {
                        this.f10258b.f10250c.getString("Indoor-> BleWalkNavConfig_ver", "0");
                        String string = jSONObject.has("ver") ? jSONObject.getString("ver") : null;
                        SharedPreferences.Editor editorEdit = this.f10258b.f10250c.edit();
                        editorEdit.putString("Indoor-> BleWalkNavConfig_data", str);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_ver", string);
                        editorEdit.apply();
                        this.f10258b.m10657a(str);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        this.f10258b.f10254g = jCurrentTimeMillis;
                        editorEdit.putLong("Indoor-> BleWalkNavConfig_lastCheckTime", jCurrentTimeMillis);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_cityCode", this.f10258b.f10255h);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f10257a = false;
        }
    }

    /* renamed from: com.baidu.location.indoor.c$b */
    public static class b {

        /* renamed from: a */
        public static final C4283c f10259a = new C4283c(null);
    }

    private C4283c() {
        this.f10250c = null;
        this.f10251d = null;
        this.f10252e = false;
        this.f10253f = null;
        this.f10254g = 0L;
        this.f10255h = "";
        this.f10256i = null;
        this.f10255h = C4167r.m9841a().m9843a("mapcity", "");
    }

    /* renamed from: b */
    public synchronized C4282b m10663b() {
        return this.f10253f;
    }

    public /* synthetic */ C4283c(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: a */
    public static C4283c m10655a() {
        return b.f10259a;
    }

    /* renamed from: b */
    private void m10661b(ArrayList<C4292l> arrayList) {
        CopyOnWriteArrayList<C4292l> copyOnWriteArrayList = this.f10249b;
        if (copyOnWriteArrayList == null) {
            this.f10249b = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f10249b.clear();
        }
        if (arrayList.size() > 0) {
            this.f10249b.addAll(arrayList);
        }
    }

    /* renamed from: b */
    private void m10662b(JSONObject jSONObject, ArrayList<C4292l> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("outdoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("outdoor_loc_rect_info")) == null) {
            return;
        }
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            arrayList.add(new C4292l(jSONArrayOptJSONArray.optJSONObject(i9)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10657a(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("city_indoor_loc_rects")) {
                JSONArray jSONArray = jSONObject.getJSONArray("city_indoor_loc_rects");
                if (jSONArray.length() > 0) {
                    ArrayList<C4282b> arrayList = new ArrayList<>();
                    ArrayList<C4292l> arrayList2 = new ArrayList<>();
                    for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i9);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.has("city_code")) {
                                jSONObjectOptJSONObject.optString("city_code");
                            }
                            m10659a(jSONObjectOptJSONObject, arrayList);
                            m10662b(jSONObjectOptJSONObject, arrayList2);
                        }
                    }
                    m10658a(arrayList);
                    m10661b(arrayList2);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m10658a(ArrayList<C4282b> arrayList) {
        CopyOnWriteArrayList<C4282b> copyOnWriteArrayList = this.f10248a;
        if (copyOnWriteArrayList == null) {
            this.f10248a = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f10248a.clear();
        }
        if (arrayList.size() > 0) {
            this.f10248a.addAll(arrayList);
        }
    }

    /* renamed from: a */
    private void m10659a(JSONObject jSONObject, ArrayList<C4282b> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("indoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indoor_loc_rect_info")) == null) {
            return;
        }
        for (int i9 = 0; i9 < jSONArrayOptJSONArray.length(); i9++) {
            arrayList.add(new C4282b(jSONArrayOptJSONArray.optJSONObject(i9)));
        }
    }
}
