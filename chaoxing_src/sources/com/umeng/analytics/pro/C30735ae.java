package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ae */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30735ae extends C30732ab {

    /* renamed from: a */
    private int f117725a;

    /* renamed from: b */
    private int f117726b;

    /* renamed from: c */
    private int f117727c;

    /* renamed from: d */
    private int f117728d;

    /* renamed from: e */
    private int f117729e;

    /* renamed from: f */
    private ArrayList<Pair<String, Integer>> f117730f;

    /* renamed from: g */
    private int f117731g;

    /* renamed from: a */
    public void m125124a(int i11) {
        this.f117725a = i11;
    }

    /* renamed from: b */
    public void m125125b(int i11) {
        this.f117726b = i11;
    }

    /* renamed from: c */
    public void m125126c(int i11) {
        this.f117727c = i11;
    }

    /* renamed from: d */
    public int m125128d() {
        return this.f117729e;
    }

    @Override // com.umeng.analytics.pro.C30732ab
    /* renamed from: a */
    public String mo125109a() {
        return super.mo125109a();
    }

    @Override // com.umeng.analytics.pro.C30732ab
    /* renamed from: b */
    public String mo125112b() {
        return super.mo125112b();
    }

    /* renamed from: c */
    public void m125127c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new String(C30754ax.m125201a(Base64.decode(str, 0), UMUtils.genSin())));
            int length = jSONArray.length();
            if (length > 0) {
                this.f117730f = new ArrayList<>();
            }
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i11);
                String strOptString = jSONObject.has("type") ? jSONObject.optString("type") : "";
                int iValueOf = jSONObject.has(C30869a.f118748D) ? Integer.valueOf(jSONObject.optInt(C30869a.f118748D)) : 1;
                if (!TextUtils.isEmpty(strOptString)) {
                    this.f117730f.add(new Pair<>(strOptString, iValueOf));
                }
            }
            this.f117729e = this.f117730f.size();
            this.f117731g = 0;
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    public void m125130d(int i11) {
        this.f117728d = i11;
    }

    /* renamed from: e */
    public int m125131e() {
        return this.f117725a;
    }

    /* renamed from: f */
    public int m125132f() {
        return this.f117726b;
    }

    /* renamed from: g */
    public int m125133g() {
        return this.f117727c;
    }

    /* renamed from: h */
    public int m125134h() {
        return this.f117728d;
    }

    /* renamed from: i */
    public int m125135i() {
        return C30749as.m125177a(this.f117727c, this.f117728d);
    }

    /* renamed from: j */
    public ArrayList<Pair<String, Integer>> m125136j() {
        return this.f117730f;
    }

    public C30735ae(String str, ArrayList<InterfaceC30733ac> arrayList) {
        super(str, arrayList);
        this.f117727c = 60;
        this.f117728d = 180;
    }

    @Override // com.umeng.analytics.pro.C30732ab
    /* renamed from: a */
    public void mo125111a(String str) {
        super.mo125111a(str);
    }

    @Override // com.umeng.analytics.pro.C30732ab
    /* renamed from: b */
    public void mo125113b(String str) {
        super.mo125113b(str);
    }

    /* renamed from: d */
    public JSONObject m125129d(String str) {
        JSONObject jSONObject = null;
        try {
            if (this.f117731g < this.f117729e) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    String str2 = (String) this.f117730f.get(this.f117731g).first;
                    int iIntValue = ((Integer) this.f117730f.get(this.f117731g).second).intValue();
                    jSONObject2.put("target", str2);
                    jSONObject2.put(C30869a.f118748D, iIntValue);
                    jSONObject2.put("index", this.f117731g);
                    jSONObject2.put("actionName", str);
                    jSONObject2.put(C30869a.f118770u, mo125115c());
                    jSONObject2.put(C30869a.f118767r, "uapp");
                    jSONObject2.put(C30869a.f118768s, "");
                    jSONObject2.put(C30869a.f118769t, "");
                    jSONObject2.put(C30869a.f118775z, this.f117726b);
                    jSONObject2.put(C30869a.f118774y, this.f117725a);
                    int iM125135i = m125135i();
                    jSONObject2.put("delay", iM125135i);
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "getNextTypeArg():: currIndex: " + this.f117731g + "; delay: " + iM125135i);
                    this.f117731g = this.f117731g + 1;
                    return jSONObject2;
                } catch (Throwable unused) {
                    jSONObject = jSONObject2;
                }
            } else {
                this.f117731g = 0;
            }
        } catch (Throwable unused2) {
        }
        return jSONObject;
    }

    /* renamed from: a */
    private void m125123a(JSONObject jSONObject) {
        int i11;
        if (jSONObject != null) {
            try {
                int i12 = this.f117725a;
                int i13 = 0;
                if (i12 == 0) {
                    SharedPreferences sharedPreferencesM125189a = C30751au.m125189a(UMGlobalContext.getAppContext());
                    if (sharedPreferencesM125189a != null) {
                        int i14 = sharedPreferencesM125189a.getInt(C30751au.f117803h, 0);
                        if (i14 < this.f117729e) {
                            String str = (String) this.f117730f.get(i14).first;
                            int iIntValue = ((Integer) this.f117730f.get(i14).second).intValue();
                            jSONObject.put("target", str);
                            jSONObject.put(C30869a.f118748D, iIntValue);
                            jSONObject.put("index", i14);
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "selPoclicy: 0, currIndex: " + i14);
                            if (i14 < this.f117729e - 1) {
                                i13 = i14 + 1;
                            }
                        } else {
                            String str2 = (String) this.f117730f.get(0).first;
                            int iIntValue2 = ((Integer) this.f117730f.get(0).second).intValue();
                            jSONObject.put("target", str2);
                            jSONObject.put(C30869a.f118748D, iIntValue2);
                            jSONObject.put("index", 0);
                        }
                        sharedPreferencesM125189a.edit().putInt(C30751au.f117803h, i13).commit();
                        return;
                    }
                    return;
                }
                if (i12 == 1) {
                    int randNumber = DeviceConfig.getRandNumber(0, this.f117729e - 1);
                    String str3 = (String) this.f117730f.get(randNumber).first;
                    int iIntValue3 = ((Integer) this.f117730f.get(randNumber).second).intValue();
                    jSONObject.put("target", str3);
                    jSONObject.put(C30869a.f118748D, iIntValue3);
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "selPoclicy: 1, currIndex: " + randNumber);
                    return;
                }
                if (i12 != 2 || (i11 = this.f117731g) >= this.f117729e) {
                    return;
                }
                String str4 = (String) this.f117730f.get(i11).first;
                int iIntValue4 = ((Integer) this.f117730f.get(this.f117731g).second).intValue();
                jSONObject.put("target", str4);
                jSONObject.put(C30869a.f118748D, iIntValue4);
                jSONObject.put("index", this.f117731g);
                UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "processInternal():: selPoclicy: 2, currIndex: " + this.f117731g);
                this.f117731g = this.f117731g + 1;
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.umeng.analytics.pro.C30732ab, com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: b */
    public void mo125114b(String str, JSONObject jSONObject) {
        super.mo125114b(str, jSONObject);
        if (jSONObject.has(C30869a.f118774y)) {
            m125124a(jSONObject.optInt(C30869a.f118774y));
        }
        if (jSONObject.has(C30869a.f118775z)) {
            m125125b(jSONObject.optInt(C30869a.f118775z));
        }
        if (jSONObject.has("signature")) {
            m125127c(jSONObject.optString("signature"));
        }
        if (jSONObject.has(C30869a.f118745A)) {
            m125126c(jSONObject.optInt(C30869a.f118745A));
        }
        if (jSONObject.has(C30869a.f118746B)) {
            m125130d(jSONObject.optInt(C30869a.f118746B));
        }
    }

    @Override // com.umeng.analytics.pro.C30732ab
    /* renamed from: c */
    public String mo125115c() {
        return super.mo125115c();
    }

    @Override // com.umeng.analytics.pro.C30732ab, com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: a */
    public JSONObject mo125110a(String str, JSONObject jSONObject) {
        JSONObject jSONObjectMo125110a = super.mo125110a(str, jSONObject);
        if (this.f117729e == 0) {
            return null;
        }
        if (jSONObject != null) {
            try {
                jSONObjectMo125110a.put(C30869a.f118775z, this.f117726b);
                jSONObjectMo125110a.put(C30869a.f118774y, this.f117725a);
                int iOptInt = jSONObject.optInt("scene");
                if (this.f117726b == 0 && iOptInt == 202) {
                    m125123a(jSONObjectMo125110a);
                }
                if (this.f117726b == 1 && iOptInt == 304) {
                    m125123a(jSONObjectMo125110a);
                }
            } catch (Throwable unused) {
            }
        }
        return jSONObjectMo125110a;
    }
}
