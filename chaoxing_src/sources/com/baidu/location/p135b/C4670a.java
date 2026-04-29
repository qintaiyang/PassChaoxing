package com.baidu.location.p135b;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.location.LocationClientOption;
import com.baidu.location.p143h.AbstractC4804g;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4806i;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.baidu.location.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4670a {

    /* renamed from: A */
    private static String f10488A = "BDLocConfigManager";

    /* renamed from: B */
    private SharedPreferences f10489B;

    /* renamed from: C */
    private long f10490C;

    /* renamed from: D */
    private String f10491D;

    /* renamed from: E */
    private a f10492E;

    /* renamed from: F */
    private boolean f10493F;

    /* renamed from: G */
    private String f10494G;

    /* renamed from: H */
    private String f10495H;

    /* renamed from: I */
    private String f10496I;

    /* renamed from: J */
    private Context f10497J;

    /* renamed from: a */
    public boolean f10498a;

    /* renamed from: b */
    public int f10499b;

    /* renamed from: c */
    public double f10500c;

    /* renamed from: d */
    public int f10501d;

    /* renamed from: e */
    public int f10502e;

    /* renamed from: f */
    public double f10503f;

    /* renamed from: g */
    public int f10504g;

    /* renamed from: h */
    public int f10505h;

    /* renamed from: i */
    public int f10506i;

    /* renamed from: j */
    public int f10507j;

    /* renamed from: k */
    public int f10508k;

    /* renamed from: l */
    public int f10509l;

    /* renamed from: m */
    public double[] f10510m;

    /* renamed from: n */
    public int f10511n;

    /* renamed from: o */
    public int f10512o;

    /* renamed from: p */
    public int f10513p;

    /* renamed from: q */
    public int f10514q;

    /* renamed from: r */
    public int f10515r;

    /* renamed from: s */
    public float f10516s;

    /* renamed from: t */
    public float f10517t;

    /* renamed from: u */
    public int f10518u;

    /* renamed from: v */
    public int[] f10519v;

    /* renamed from: w */
    public int f10520w;

    /* renamed from: x */
    public int f10521x;

    /* renamed from: y */
    public int f10522y;

    /* renamed from: z */
    public int f10523z;

    /* renamed from: com.baidu.location.b.a$a */
    public class a extends AbstractC4804g {

        /* renamed from: a */
        String f10524a = null;

        /* renamed from: b */
        boolean f10525b = false;

        /* renamed from: a */
        public void m12853a(String str) {
            if (this.f10525b) {
                return;
            }
            this.f10525b = true;
            this.f10524a = str;
            m13863e(C4801d.f11734d);
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: b */
        public void mo12654b() {
            this.f11766dO = 2;
            String strEncode = Jni.encode(this.f10524a);
            this.f10524a = null;
            this.f11769dR.put("qt", "conf");
            this.f11769dR.put(HiAnalyticsConstant.Direction.REQUEST, strEncode);
        }

        public a() {
            this.f11769dR = new HashMap();
        }

        @Override // com.baidu.location.p143h.AbstractC4804g
        /* renamed from: a */
        public void mo12653a(boolean z11) {
            if (z11 && this.f11767dP != null) {
                try {
                    new JSONObject(this.f11767dP);
                    if (C4670a.this.f10489B != null) {
                        SharedPreferences.Editor editorEdit = C4670a.this.f10489B.edit();
                        editorEdit.putString(C4670a.f10488A + "_newConfig", Base64.encodeToString(C4806i.m13881a(this.f11767dP.getBytes()), 0));
                        editorEdit.apply();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            Map<String, Object> map = this.f11769dR;
            if (map != null) {
                map.clear();
            }
            this.f10525b = false;
        }
    }

    /* renamed from: com.baidu.location.b.a$b */
    public static class b {

        /* renamed from: a */
        public static final C4670a f10527a = new C4670a();
    }

    private C4670a() {
        this.f10489B = null;
        this.f10498a = false;
        this.f10499b = 16;
        this.f10490C = 300L;
        this.f10500c = 0.75d;
        this.f10501d = 0;
        this.f10502e = 1;
        this.f10503f = -0.10000000149011612d;
        this.f10504g = 0;
        this.f10505h = 1;
        this.f10506i = 1;
        this.f10507j = 10;
        this.f10508k = 3;
        this.f10509l = 40;
        this.f10511n = 1;
        this.f10512o = 0;
        this.f10513p = 1;
        this.f10514q = 1;
        this.f10515r = 0;
        this.f10516s = 0.2f;
        this.f10517t = 0.8f;
        this.f10518u = 0;
        this.f10519v = null;
        this.f10520w = 8;
        this.f10521x = 4000;
        this.f10522y = 1;
        this.f10523z = 1;
        this.f10491D = null;
        this.f10492E = null;
        this.f10493F = false;
        this.f10494G = null;
        this.f10495H = null;
        this.f10496I = null;
        this.f10497J = null;
    }

    /* renamed from: a */
    public static C4670a m12845a() {
        return b.f10527a;
    }

    /* renamed from: c */
    private String m12849c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("v9.571|");
        sb2.append(this.f10495H);
        sb2.append("|");
        String str = Build.MODEL;
        sb2.append(str);
        sb2.append("&cu=");
        sb2.append(this.f10495H);
        sb2.append("&mb=");
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: a */
    public synchronized void m12850a(double d11, double d12, String str) {
        SharedPreferences sharedPreferences;
        try {
            if (this.f10496I == null && str != null) {
                try {
                    if (str.equals("bd09") || str.equals("wgs84mc")) {
                        double[] dArrCoorEncrypt = Jni.coorEncrypt(d12, d11, BDLocation.BDLOCATION_BD09_TO_GCJ02);
                        double d13 = dArrCoorEncrypt[1];
                        double d14 = dArrCoorEncrypt[0];
                        d11 = d13;
                        d12 = d14;
                    }
                    String str2 = String.format(Locale.US, "%.5f|%.5f", Double.valueOf(d12), Double.valueOf(d11));
                    this.f10496I = str2;
                    String strEncodeToString = Base64.encodeToString(str2.getBytes("UTF-8"), 0);
                    if (strEncodeToString != null && (sharedPreferences = this.f10489B) != null) {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(f10488A + "_loc", strEncodeToString);
                        editorEdit.apply();
                    }
                } catch (Exception unused) {
                    this.f10496I = null;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    public synchronized void m12851a(Context context, LocationClientOption locationClientOption, String str) {
        try {
            if (!this.f10493F && context != null) {
                this.f10493F = true;
                this.f10497J = context;
                if (locationClientOption == null) {
                    locationClientOption = new LocationClientOption();
                }
                this.f10494G = context.getPackageName();
                try {
                    this.f10495H = LBSAuthManager.getInstance(context).getCUID();
                } catch (Throwable unused) {
                    this.f10495H = null;
                }
                if (this.f10489B == null) {
                    this.f10489B = context.getSharedPreferences(f10488A + "BDLocConfig", 0);
                }
                SharedPreferences sharedPreferences = this.f10489B;
                if (sharedPreferences != null) {
                    long j11 = sharedPreferences.getLong(f10488A + "_lastCheckTime", 0L);
                    String string = this.f10489B.getString(f10488A + "_config", "");
                    String string2 = this.f10489B.getString(f10488A + "_newConfig", "");
                    if (!TextUtils.isEmpty(string2)) {
                        m12847a(new String(C4806i.m13887b(Base64.decode(string2, 0))));
                    } else if (!TextUtils.isEmpty(string)) {
                        m12847a(string);
                        SharedPreferences.Editor editorEdit = this.f10489B.edit();
                        editorEdit.remove(f10488A + "_config");
                        editorEdit.apply();
                    }
                    if (Math.abs((System.currentTimeMillis() / 1000) - j11) > this.f10490C) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences.Editor editorEdit2 = this.f10489B.edit();
                        editorEdit2.putLong(f10488A + "_lastCheckTime", jCurrentTimeMillis);
                        editorEdit2.apply();
                        m12846a(locationClientOption);
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: a */
    private void m12846a(LocationClientOption locationClientOption) throws Throwable {
        String str = "&ver=" + C4806i.f11904x + "&usr=" + m12849c() + "&app=" + this.f10494G + "&prod=" + locationClientOption.prodName + "&newwf=1";
        String strSubstring = Build.VERSION.RELEASE;
        if (strSubstring != null && strSubstring.length() > 6) {
            strSubstring = strSubstring.substring(0, 6);
        }
        String str2 = str + "&sv=" + strSubstring;
        String strM13884b = C4806i.m13884b("ro.miui.ui.version.name");
        if (!TextUtils.isEmpty(strM13884b)) {
            str2 = str2 + "&miui=" + strM13884b;
        }
        String strM13905j = C4806i.m13905j();
        if (!TextUtils.isEmpty(strM13905j)) {
            str2 = str2 + "&mtk=" + strM13905j;
        }
        SharedPreferences sharedPreferencesM13121a = C4693r.m13121a(this.f10497J);
        String string = sharedPreferencesM13121a != null ? sharedPreferencesM13121a.getString("mapcity", null) : null;
        if (!TextUtils.isEmpty(string)) {
            str2 = str2 + "&city=" + string;
        }
        String str3 = (str2 + "&sdk=9.571") + "&stp=1";
        String string2 = this.f10489B.getString(f10488A + "_loc", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                str3 = str3 + "&loc=" + new String(Base64.decode(string2, 0), "UTF-8");
            } catch (Exception unused) {
            }
        }
        if (this.f10492E == null) {
            this.f10492E = new a();
        }
        this.f10492E.m12853a(str3);
    }

    /* renamed from: a */
    private void m12847a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("is_check_Per") && jSONObject.getInt("is_check_Per") > 0) {
                this.f10498a = true;
            }
            if (jSONObject.has("wfnum")) {
                this.f10499b = jSONObject.getInt("wfnum");
            }
            if (jSONObject.has("freq")) {
                this.f10490C = jSONObject.getLong("freq");
            }
            if (jSONObject.has("wfsm")) {
                this.f10500c = jSONObject.getDouble("wfsm");
            }
            if (jSONObject.has("idmoc")) {
                this.f10501d = jSONObject.getInt("idmoc");
            }
            if (jSONObject.has("gnmcrm")) {
                this.f10503f = jSONObject.getDouble("gnmcrm");
            }
            if (jSONObject.has("gnmcon")) {
                this.f10504g = jSONObject.getInt("gnmcon");
            }
            if (jSONObject.has("lpcs")) {
                this.f10502e = jSONObject.getInt("lpcs");
            }
            if (jSONObject.has("iupl")) {
                this.f10505h = jSONObject.getInt("iupl");
            }
            if (jSONObject.has("opetco")) {
                this.f10506i = jSONObject.getInt("opetco");
            }
            if (jSONObject.has(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT)) {
                this.f10507j = jSONObject.getInt(SocializeProtocolConstants.PROTOCOL_KEY_COMMENT_TEXT);
            }
            if (jSONObject.has("suci")) {
                this.f10508k = jSONObject.getInt("suci");
            }
            if (jSONObject.has("smn")) {
                this.f10509l = jSONObject.getInt("smn");
            }
            if (jSONObject.has("bcar")) {
                m12852a(jSONObject);
            }
            if (jSONObject.has("ums")) {
                this.f10511n = jSONObject.getInt("ums");
            }
            if (jSONObject.has("hpdts")) {
                this.f10512o = jSONObject.getInt("hpdts");
            }
            if (jSONObject.has("oldts")) {
                this.f10513p = jSONObject.getInt("oldts");
            }
            if (jSONObject.has("nlp_loc_coarse")) {
                this.f10514q = jSONObject.optInt("nlp_loc_coarse");
            }
            if (jSONObject.has("new_loc_cache_switch")) {
                this.f10515r = jSONObject.optInt("new_loc_cache_switch");
            }
            if (jSONObject.has("nc_same_rate")) {
                this.f10516s = (float) jSONObject.optDouble("nc_same_rate", 0.8d);
            }
            if (jSONObject.has("cl_str_change_rate")) {
                this.f10517t = (float) jSONObject.optDouble("cl_str_change_rate", 0.2d);
            }
            if (jSONObject.has("cl_list_switch")) {
                this.f10518u = jSONObject.optInt("cl_list_switch", 0);
            }
            if (jSONObject.has("cl_str_switch")) {
                String[] strArrSplit = jSONObject.optString("cl_str_switch", "").split(",");
                this.f10519v = new int[strArrSplit.length];
                int i11 = 0;
                for (String str2 : strArrSplit) {
                    this.f10519v[i11] = 0;
                    if (str2.length() > 0) {
                        try {
                            this.f10519v[i11] = Integer.parseInt(str2);
                        } catch (Throwable unused) {
                        }
                    }
                    i11++;
                }
            }
            if (jSONObject.has("cell_number")) {
                this.f10520w = jSONObject.optInt("cell_number", 10);
            }
            if (jSONObject.has("loc_str_length")) {
                this.f10521x = jSONObject.optInt("loc_str_length", 4000);
            }
            if (jSONObject.has("loc_to_foreground")) {
                this.f10522y = jSONObject.optInt("loc_to_foreground", 1);
            }
            if (jSONObject.has("hils")) {
                this.f10523z = jSONObject.optInt("hils", 1);
            }
            this.f10491D = str;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m12852a(JSONObject jSONObject) {
        JSONArray jSONArray;
        if (jSONObject != null) {
            double[] dArr = this.f10510m;
            if (dArr != null && dArr.length > 0) {
                this.f10510m = null;
            }
            try {
                if (!jSONObject.has("bcar") || (jSONArray = jSONObject.getJSONArray("bcar")) == null || jSONArray.length() <= 0) {
                    return;
                }
                if (this.f10510m == null) {
                    this.f10510m = new double[jSONArray.length() * 4];
                }
                int i11 = 0;
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    this.f10510m[i11] = jSONArray.getJSONObject(i12).getDouble("x1");
                    this.f10510m[i11 + 1] = jSONArray.getJSONObject(i12).getDouble("y1");
                    int i13 = i11 + 3;
                    this.f10510m[i11 + 2] = jSONArray.getJSONObject(i12).getDouble("x2");
                    i11 += 4;
                    this.f10510m[i13] = jSONArray.getJSONObject(i12).getDouble("y2");
                }
            } catch (Exception unused) {
            }
        }
    }
}
