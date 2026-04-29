package com.baidu.location.indoor;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.location.p135b.C4693r;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4806i;
import com.umeng.ccg.C30869a;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4809c {

    /* renamed from: a */
    public CopyOnWriteArrayList<C4808b> f11975a;

    /* renamed from: b */
    public CopyOnWriteArrayList<C4818l> f11976b;

    /* renamed from: c */
    private SharedPreferences f11977c;

    /* renamed from: d */
    private a f11978d;

    /* renamed from: e */
    private boolean f11979e;

    /* renamed from: f */
    private C4808b f11980f;

    /* renamed from: g */
    private long f11981g;

    /* renamed from: h */
    private String f11982h;

    /* renamed from: i */
    private C4818l f11983i;

    /* renamed from: com.baidu.location.indoor.c$1, reason: invalid class name */
    public class AnonymousClass1 {
    }

    /* renamed from: com.baidu.location.indoor.c$a */
    public class a extends AbstractC4804g {

        /* renamed from: a */
        public boolean f11984a;

        /* renamed from: b */
        final /* synthetic */ C4809c f11985b;

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11766dO = 2;
            this.f11985b.f11977c.getString("Indoor-> BleWalkNavConfig_ver", "0");
            this.f11769dR.put("ver", "0");
            this.f11769dR.put("newIn", "newIn");
            this.f11769dR.put(C30869a.f118770u, Float.valueOf(9.571f));
            this.f11769dR.put("stp", 1);
            this.f11769dR.put("city_code", this.f11985b.f11982h);
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) throws Throwable {
            if (z11 && !TextUtils.isEmpty(this.f11767dP)) {
                try {
                    byte[] bArrM13887b = C4806i.m13887b(Base64.decode(new JSONObject(this.f11767dP).optString("data").getBytes(), 0));
                    String str = bArrM13887b != null ? new String(bArrM13887b, "UTF-8") : "";
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.f11985b.f11977c != null) {
                        this.f11985b.f11977c.getString("Indoor-> BleWalkNavConfig_ver", "0");
                        String string = jSONObject.has("ver") ? jSONObject.getString("ver") : null;
                        SharedPreferences.Editor editorEdit = this.f11985b.f11977c.edit();
                        editorEdit.putString("Indoor-> BleWalkNavConfig_data", str);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_ver", string);
                        editorEdit.apply();
                        this.f11985b.m13938a(str);
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        this.f11985b.f11981g = jCurrentTimeMillis;
                        editorEdit.putLong("Indoor-> BleWalkNavConfig_lastCheckTime", jCurrentTimeMillis);
                        editorEdit.putString("Indoor-> BleWalkNavConfig_cityCode", this.f11985b.f11982h);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f11984a = false;
        }
    }

    /* renamed from: com.baidu.location.indoor.c$b */
    public static class b {

        /* renamed from: a */
        public static final C4809c f11986a = new C4809c(null);
    }

    private C4809c() {
        this.f11977c = null;
        this.f11978d = null;
        this.f11979e = false;
        this.f11980f = null;
        this.f11981g = 0L;
        this.f11982h = "";
        this.f11983i = null;
        this.f11982h = C4693r.m13122a().m13124a("mapcity", "");
    }

    /* renamed from: b */
    public synchronized C4808b m13944b() {
        return this.f11980f;
    }

    public /* synthetic */ C4809c(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* renamed from: a */
    public static C4809c m13936a() {
        return b.f11986a;
    }

    /* renamed from: b */
    private void m13942b(ArrayList<C4818l> arrayList) {
        CopyOnWriteArrayList<C4818l> copyOnWriteArrayList = this.f11976b;
        if (copyOnWriteArrayList == null) {
            this.f11976b = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f11976b.clear();
        }
        if (arrayList.size() > 0) {
            this.f11976b.addAll(arrayList);
        }
    }

    /* renamed from: b */
    private void m13943b(JSONObject jSONObject, ArrayList<C4818l> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("outdoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("outdoor_loc_rect_info")) == null) {
            return;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            arrayList.add(new C4818l(jSONArrayOptJSONArray.optJSONObject(i11)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13938a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("city_indoor_loc_rects")) {
                JSONArray jSONArray = jSONObject.getJSONArray("city_indoor_loc_rects");
                if (jSONArray.length() > 0) {
                    ArrayList<C4808b> arrayList = new ArrayList<>();
                    ArrayList<C4818l> arrayList2 = new ArrayList<>();
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.has("city_code")) {
                                jSONObjectOptJSONObject.optString("city_code");
                            }
                            m13940a(jSONObjectOptJSONObject, arrayList);
                            m13943b(jSONObjectOptJSONObject, arrayList2);
                        }
                    }
                    m13939a(arrayList);
                    m13942b(arrayList2);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m13939a(ArrayList<C4808b> arrayList) {
        CopyOnWriteArrayList<C4808b> copyOnWriteArrayList = this.f11975a;
        if (copyOnWriteArrayList == null) {
            this.f11975a = new CopyOnWriteArrayList<>();
        } else if (copyOnWriteArrayList.size() > 0) {
            this.f11975a.clear();
        }
        if (arrayList.size() > 0) {
            this.f11975a.addAll(arrayList);
        }
    }

    /* renamed from: a */
    private void m13940a(JSONObject jSONObject, ArrayList<C4808b> arrayList) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("indoor_loc_rect_info") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("indoor_loc_rect_info")) == null) {
            return;
        }
        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
            arrayList.add(new C4808b(jSONArrayOptJSONArray.optJSONObject(i11)));
        }
    }
}
