package com.baidu.location.p102b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.p110h.AbstractC4278g;
import com.baidu.location.p110h.C4275d;
import com.baidu.location.p110h.C4280i;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xcrash.C7790k;

/* renamed from: com.baidu.location.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4144a {

    /* renamed from: A */
    private static String f8761A = "BDLocConfigManager";

    /* renamed from: B */
    private SharedPreferences f8762B;

    /* renamed from: C */
    private long f8763C;

    /* renamed from: D */
    private String f8764D;

    /* renamed from: E */
    private a f8765E;

    /* renamed from: F */
    private boolean f8766F;

    /* renamed from: G */
    private String f8767G;

    /* renamed from: H */
    private String f8768H;

    /* renamed from: I */
    private String f8769I;

    /* renamed from: J */
    private Context f8770J;

    /* renamed from: a */
    public boolean f8771a;

    /* renamed from: b */
    public int f8772b;

    /* renamed from: c */
    public double f8773c;

    /* renamed from: d */
    public int f8774d;

    /* renamed from: e */
    public int f8775e;

    /* renamed from: f */
    public double f8776f;

    /* renamed from: g */
    public int f8777g;

    /* renamed from: h */
    public int f8778h;

    /* renamed from: i */
    public int f8779i;

    /* renamed from: j */
    public int f8780j;

    /* renamed from: k */
    public int f8781k;

    /* renamed from: l */
    public int f8782l;

    /* renamed from: m */
    public double[] f8783m;

    /* renamed from: n */
    public int f8784n;

    /* renamed from: o */
    public int f8785o;

    /* renamed from: p */
    public int f8786p;

    /* renamed from: q */
    public int f8787q;

    /* renamed from: r */
    public int f8788r;

    /* renamed from: s */
    public float f8789s;

    /* renamed from: t */
    public float f8790t;

    /* renamed from: u */
    public int f8791u;

    /* renamed from: v */
    public int[] f8792v;

    /* renamed from: w */
    public int f8793w;

    /* renamed from: x */
    public int f8794x;

    /* renamed from: y */
    public int f8795y;

    /* renamed from: z */
    public int f8796z;

    /* renamed from: com.baidu.location.b.a$a */
    public class a extends AbstractC4278g {

        /* renamed from: a */
        String f8797a = null;

        /* renamed from: b */
        boolean f8798b = false;

        /* renamed from: a */
        public void m9572a(String str) {
            if (this.f8798b) {
                return;
            }
            this.f8798b = true;
            this.f8797a = str;
            m10582e(C4275d.f10007d);
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: b */
        public void mo9373b() {
            this.f10039dO = 2;
            String strEncode = Jni.encode(this.f8797a);
            this.f8797a = null;
            this.f10042dR.put("qt", "conf");
            this.f10042dR.put("req", strEncode);
        }

        public a() {
            this.f10042dR = new HashMap();
        }

        @Override // com.baidu.location.p110h.AbstractC4278g
        /* renamed from: a */
        public void mo9372a(boolean z9) {
            if (z9 && this.f10040dP != null) {
                try {
                    new JSONObject(this.f10040dP);
                    if (C4144a.this.f8762B != null) {
                        SharedPreferences.Editor editorEdit = C4144a.this.f8762B.edit();
                        editorEdit.putString(C4144a.f8761A + "_newConfig", Base64.encodeToString(C4280i.m10600a(this.f10040dP.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
            }
            Map<String, Object> map = this.f10042dR;
            if (map != null) {
                map.clear();
            }
            this.f8798b = false;
        }
    }

    /* renamed from: com.baidu.location.b.a$b */
    public static class b {

        /* renamed from: a */
        public static final C4144a f8800a = new C4144a();
    }

    private C4144a() {
        this.f8762B = null;
        this.f8771a = false;
        this.f8772b = 16;
        this.f8763C = 300L;
        this.f8773c = 0.75d;
        this.f8774d = 0;
        this.f8775e = 1;
        this.f8776f = -0.10000000149011612d;
        this.f8777g = 0;
        this.f8778h = 1;
        this.f8779i = 1;
        this.f8780j = 10;
        this.f8781k = 3;
        this.f8782l = 40;
        this.f8784n = 1;
        this.f8785o = 0;
        this.f8786p = 1;
        this.f8787q = 1;
        this.f8788r = 0;
        this.f8789s = 0.2f;
        this.f8790t = 0.8f;
        this.f8791u = 0;
        this.f8792v = null;
        this.f8793w = 8;
        this.f8794x = 4000;
        this.f8795y = 1;
        this.f8796z = 1;
        this.f8764D = null;
        this.f8765E = null;
        this.f8766F = false;
        this.f8767G = null;
        this.f8768H = null;
        this.f8769I = null;
        this.f8770J = null;
    }

    /* renamed from: a */
    public static C4144a m9564a() {
        return b.f8800a;
    }

    /* renamed from: c */
    private String m9568c() {
        StringBuilder sb = new StringBuilder();
        sb.append("v9.571|");
        sb.append(this.f8768H);
        sb.append("|");
        String str = Build.MODEL;
        sb.append(str);
        sb.append("&cu=");
        sb.append(this.f8768H);
        sb.append("&mb=");
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: a */
    public synchronized void m9569a(double d10, double d11, String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.f8769I == null && str != null) {
                try {
                    if (str.equals("bd09") || str.equals("wgs84mc")) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(d11, d10, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double d12 = dArrCoorEncrypt[1];
                        double d13 = dArrCoorEncrypt[0];
                        d10 = d12;
                        d11 = d13;
                    }
                    String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d11), Double.valueOf(d10));
                    this.f8769I = str2;
                    String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                    if (strEncodeToString != null && (sharedPreferences = this.f8762B) != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(f8761A + "_loc", strEncodeToString);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                    this.f8769I = null;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    public synchronized void m9570a(Context context, LocationClientOption locationClientOption, String str) {
        try {
            if (!this.f8766F && context != null) {
                this.f8766F = true;
                this.f8770J = context;
                if (locationClientOption == null) {
                    locationClientOption = new LocationClientOption();
                }
                this.f8767G = context.getPackageName();
                try {
                    this.f8768H = LBSAuthManager.getInstance(context).getCUID();
                } catch (Throwable unused) {
                    this.f8768H = null;
                }
                if (this.f8762B == null) {
                    this.f8762B = context.getSharedPreferences(f8761A + "BDLocConfig", 0);
                }
                SharedPreferences sharedPreferences = this.f8762B;
                if (sharedPreferences != null) {
                    long j9 = sharedPreferences.getLong(f8761A + "_lastCheckTime", 0L);
                    String string = this.f8762B.getString(f8761A + "_config", "");
                    String string2 = this.f8762B.getString(f8761A + "_newConfig", "");
                    if (!TextUtils.isEmpty(string2)) {
                        m9566a(new String(C4280i.m10606b(Base64.decode(string2, 0))));
                    } else if (!TextUtils.isEmpty(string)) {
                        m9566a(string);
                        SharedPreferences.Editor editorEdit = this.f8762B.edit();
                        editorEdit.remove(f8761A + "_config");
                        editorEdit.apply();
                    }
                    if (Math.abs((System.currentTimeMillis() / 1000) - j9) > this.f8763C) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences.Editor editorEdit2 = this.f8762B.edit();
                        editorEdit2.putLong(f8761A + "_lastCheckTime", jCurrentTimeMillis);
                        editorEdit2.apply();
                        m9565a(locationClientOption);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: a */
    private void m9565a(LocationClientOption locationClientOption) throws Throwable {
        String str = "&ver=" + C4280i.f10177x + "&usr=" + m9568c() + "&app=" + this.f8767G + "&prod=" + locationClientOption.prodName + "&newwf=1";
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String str2 = str + "&sv=" + strSubstring;
        String strM10603b = C4280i.m10603b(C7790k.b.f24155i);
        if (!TextUtils.isEmpty(strM10603b)) {
            str2 = str2 + "&miui=" + strM10603b;
        }
        String strM10624j = C4280i.m10624j();
        if (!TextUtils.isEmpty(strM10624j)) {
            str2 = str2 + "&mtk=" + strM10624j;
        }
        SharedPreferences sharedPreferencesM9840a = C4167r.m9840a(this.f8770J);
        String string = sharedPreferencesM9840a != null ? sharedPreferencesM9840a.getString("mapcity", null) : null;
        if (!TextUtils.isEmpty(string)) {
            str2 = str2 + "&city=" + string;
        }
        String str3 = (str2 + "&sdk=9.571") + "&stp=1";
        String string2 = this.f8762B.getString(f8761A + "_loc", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                str3 = str3 + "&loc=" + new String(Base64.decode(string2, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        if (this.f8765E == null) {
            this.f8765E = new a();
        }
        this.f8765E.m9572a(str3);
    }

    /* renamed from: a */
    private void m9566a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f8771a = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f8772b = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.f8763C = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.f8773c = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.f8774d = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f8776f = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.f8777g = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.f8775e = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.f8778h = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.f8779i = jSONObject.getInt("opetco");
            }
            if (jSONObject.has("ct")) {
                this.f8780j = jSONObject.getInt("ct");
            }
            if (jSONObject.has("suci")) {
                this.f8781k = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.f8782l = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                m9571a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.f8784n = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.f8785o = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.f8786p = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f8787q = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f8788r = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f8789s = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f8790t = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("cl_list_switch")) {
                this.f8791u = jSONObject.optInt("cl_list_switch", 0);
            }
            if (jSONObject.has("cl_str_switch")) {
                String[] strArrSplit = jSONObject.optString("cl_str_switch", "").split(",");
                this.f8792v = new int[strArrSplit.length];
                int i9 = 0;
                for (String str2 : strArrSplit) {
                    this.f8792v[i9] = 0;
                    if (str2.length() > 0) {
                        try {
                            this.f8792v[i9] = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                        }
                    }
                    i9++;
                }
            }
            if (jSONObject.has("cell_number")) {
                this.f8793w = jSONObject.optInt("cell_number", 10);
            }
            if (jSONObject.has("loc_str_length")) {
                this.f8794x = jSONObject.optInt("loc_str_length", 4000);
            }
            if (jSONObject.has("loc_to_foreground")) {
                this.f8795y = jSONObject.optInt("loc_to_foreground", 1);
            }
            if (jSONObject.has("hils")) {
                this.f8796z = jSONObject.optInt("hils", 1);
            }
            this.f8764D = str;
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m9571a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.f8783m;
            if (dArr != null && dArr.length > 0) {
                this.f8783m = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.f8783m == null) {
                    this.f8783m = new double[jSONArray.length() * 4];
                }
                int i9 = 0;
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    this.f8783m[i9] = jSONArray.getJSONObject(i10).getDouble("x1");
                    this.f8783m[i9 + 1] = jSONArray.getJSONObject(i10).getDouble("y1");
                    int i11 = i9 + 3;
                    this.f8783m[i9 + 2] = jSONArray.getJSONObject(i10).getDouble("x2");
                    i9 += 4;
                    this.f8783m[i11] = jSONArray.getJSONObject(i10).getDouble("y2");
                }
            } catch (Exception unused) {
            }
        }
    }
}
