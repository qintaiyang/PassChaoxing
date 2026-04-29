package com.baidu.location.indoor;

import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4808b {

    /* renamed from: A */
    private double f11921A;

    /* renamed from: B */
    private boolean f11922B;

    /* renamed from: C */
    private boolean f11923C;

    /* renamed from: D */
    private int f11924D;

    /* renamed from: E */
    private int f11925E;

    /* renamed from: F */
    private int f11926F;

    /* renamed from: G */
    private int f11927G;

    /* renamed from: H */
    private int f11928H;

    /* renamed from: I */
    private int f11929I;

    /* renamed from: J */
    private int f11930J;

    /* renamed from: K */
    private String f11931K;

    /* renamed from: L */
    private String f11932L;

    /* renamed from: M */
    private int f11933M;

    /* renamed from: N */
    private String f11934N;

    /* renamed from: a */
    public String f11935a;

    /* renamed from: b */
    public String f11936b;

    /* renamed from: c */
    public double f11937c;

    /* renamed from: d */
    public double f11938d;

    /* renamed from: e */
    public double f11939e;

    /* renamed from: f */
    public double f11940f;

    /* renamed from: g */
    public String f11941g;

    /* renamed from: h */
    public String[] f11942h;

    /* renamed from: i */
    public String f11943i;

    /* renamed from: j */
    public String f11944j;

    /* renamed from: k */
    public int f11945k;

    /* renamed from: l */
    public String f11946l;

    /* renamed from: m */
    public String f11947m;

    /* renamed from: n */
    public b f11948n;

    /* renamed from: o */
    private String[] f11949o;

    /* renamed from: p */
    private String[] f11950p;

    /* renamed from: q */
    private double f11951q;

    /* renamed from: r */
    private double f11952r;

    /* renamed from: s */
    private int f11953s;

    /* renamed from: t */
    private int f11954t;

    /* renamed from: u */
    private String f11955u;

    /* renamed from: v */
    private String f11956v;

    /* renamed from: w */
    private String f11957w;

    /* renamed from: x */
    private int f11958x = 8;

    /* renamed from: y */
    private double f11959y;

    /* renamed from: z */
    private boolean f11960z;

    /* renamed from: com.baidu.location.indoor.b$a */
    public enum a {
        UNKNOWN(0),
        NORMAL(1),
        AUTH(2),
        BIG_RECT(4),
        RING_RECT(8),
        AOA_RECT(16);


        /* renamed from: g */
        private int f11968g;

        /* renamed from: a */
        public int m13928a() {
            return this.f11968g;
        }

        a(int i11) {
            this.f11968g = i11;
        }
    }

    /* renamed from: com.baidu.location.indoor.b$b */
    public class b {

        /* renamed from: a */
        public String f11969a;

        /* renamed from: b */
        public String f11970b;

        /* renamed from: c */
        public String f11971c;

        /* renamed from: d */
        public String f11972d;

        /* renamed from: e */
        public String f11973e;

        public b() {
        }

        /* renamed from: a */
        public void m13929a(String str) {
            this.f11969a = str;
        }

        /* renamed from: b */
        public void m13930b(String str) {
            this.f11970b = str;
        }

        /* renamed from: c */
        public void m13931c(String str) {
            this.f11971c = str;
        }

        /* renamed from: d */
        public void m13932d(String str) {
            this.f11972d = str;
        }

        /* renamed from: e */
        public void m13933e(String str) {
            this.f11973e = str;
        }

        public String toString() {
            return "OfflineFileInfo{fileUrl='" + this.f11969a + "', zipMd5='" + this.f11970b + "', modleMd5='" + this.f11971c + "', dataMd5='" + this.f11972d + "', dictMd5='" + this.f11973e + "'}";
        }
    }

    /* renamed from: a */
    public int m13924a() {
        return this.f11953s;
    }

    public C4808b(JSONObject jSONObject) {
        String string;
        String[] strArrSplit;
        JSONObject jSONObjectOptJSONObject;
        this.f11953s = 100;
        this.f11954t = 0;
        this.f11955u = "default";
        this.f11956v = "default";
        this.f11957w = "0|0";
        this.f11959y = 1.0d;
        this.f11960z = true;
        this.f11921A = 0.0d;
        this.f11922B = false;
        this.f11923C = false;
        this.f11924D = 2;
        this.f11925E = 0;
        this.f11926F = 0;
        this.f11927G = 0;
        this.f11928H = 0;
        this.f11929I = 0;
        this.f11930J = 0;
        this.f11931K = "";
        this.f11932L = "";
        this.f11933M = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("rect_type")) {
                    this.f11926F = jSONObject.optInt("rect_type");
                    if (jSONObject.has("aoa_device_path")) {
                        this.f11934N = jSONObject.getString("aoa_device_path");
                    }
                    int i11 = this.f11926F;
                    a aVar = a.AUTH;
                    if ((i11 & aVar.m13928a()) == aVar.m13928a()) {
                        this.f11927G = 1;
                    } else {
                        this.f11927G = 0;
                    }
                    int i12 = this.f11926F;
                    a aVar2 = a.BIG_RECT;
                    if ((i12 & aVar2.m13928a()) == aVar2.m13928a()) {
                        this.f11928H = 1;
                    } else {
                        this.f11928H = 0;
                    }
                    int i13 = this.f11926F;
                    a aVar3 = a.RING_RECT;
                    if ((i13 & aVar3.m13928a()) == aVar3.m13928a()) {
                        this.f11929I = 1;
                    } else {
                        this.f11929I = 0;
                    }
                    a aVar4 = a.NORMAL;
                    aVar4.m13928a();
                    aVar4.m13928a();
                }
                int i14 = this.f11926F;
                a aVar5 = a.AOA_RECT;
                if ((i14 & aVar5.m13928a()) == aVar5.m13928a()) {
                    this.f11954t = 1;
                } else {
                    this.f11954t = 0;
                }
                if (jSONObject.has("bldg")) {
                    this.f11935a = jSONObject.optString("bldg");
                }
                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                    this.f11936b = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_BID);
                }
                if (jSONObject.has("inout_points")) {
                    this.f11946l = jSONObject.optString("inout_points");
                }
                if (jSONObject.has("off_ble_ver")) {
                    this.f11947m = jSONObject.optString("off_ble_ver");
                }
                if (jSONObject.has("max_scan_num")) {
                    this.f11953s = jSONObject.optInt("max_scan_num");
                }
                if (jSONObject.has("scenario_detector")) {
                    this.f11955u = jSONObject.optString("scenario_detector");
                }
                if (jSONObject.has("passageway_info")) {
                    this.f11956v = jSONObject.optString("passageway_info");
                }
                if (jSONObject.has("offloc_parameter")) {
                    this.f11957w = jSONObject.optString("offloc_parameter");
                }
                if (jSONObject.has("uuid")) {
                    this.f11941g = jSONObject.getString("uuid").replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
                }
                if (jSONObject.has("uuids")) {
                    String string2 = jSONObject.getString("uuids");
                    if (!"".equals(string2)) {
                        if (string2.contains("|")) {
                            String[] strArrSplit2 = string2.split("\\|");
                            for (int i15 = 0; i15 < strArrSplit2.length; i15++) {
                                strArrSplit2[i15] = strArrSplit2[i15].replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toUpperCase();
                            }
                            this.f11942h = strArrSplit2;
                        } else {
                            this.f11942h = new String[]{string2.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toUpperCase()};
                        }
                    }
                }
                if (jSONObject.has("encrypt_uuids")) {
                    String strOptString = jSONObject.optString("encrypt_uuids");
                    if (!"".equals(strOptString)) {
                        if (strOptString.contains("|")) {
                            String[] strArrSplit3 = strOptString.split("\\|");
                            for (int i16 = 0; i16 < strArrSplit3.length; i16++) {
                                strArrSplit3[i16] = strArrSplit3[i16].replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toUpperCase();
                            }
                            this.f11949o = strArrSplit3;
                        } else {
                            this.f11949o = new String[]{strOptString.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toUpperCase()};
                        }
                    }
                }
                m13923a(this.f11942h, this.f11949o);
                if (jSONObject.has("support_types")) {
                    this.f11943i = jSONObject.optString("support_types");
                }
                if (jSONObject.has("conf_type")) {
                    this.f11944j = jSONObject.optString("conf_type");
                }
                if (jSONObject.has("offline_data_mode")) {
                    this.f11924D = jSONObject.optInt("offline_data_mode");
                }
                if (jSONObject.has("algo_rects")) {
                    this.f11932L = jSONObject.optString("algo_rects");
                }
                if (jSONObject.has("is_need_walk_navi_link")) {
                    this.f11933M = jSONObject.optInt("is_need_walk_navi_link");
                }
                String str = "indoor_file_info_v2";
                String str2 = "is_support_off_ble_v2";
                int i17 = this.f11924D;
                if (i17 == 2) {
                    str = "indoor_file_info_v2";
                    str2 = "is_support_off_ble_v2";
                } else if (i17 == 3) {
                    str = "indoor_file_info_v3";
                    str2 = "is_support_off_ble_v3";
                }
                if (jSONObject.has(str2)) {
                    this.f11945k = jSONObject.optInt(str2);
                }
                if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONArray(str).optJSONObject(0)) == null) {
                    this.f11923C = false;
                } else {
                    this.f11948n = new b();
                    this.f11923C = true;
                    if (jSONObjectOptJSONObject.has("file_path")) {
                        this.f11948n.m13929a(jSONObjectOptJSONObject.optString("file_path"));
                    } else {
                        this.f11923C = false;
                    }
                    if (jSONObjectOptJSONObject.has("zip_md5")) {
                        this.f11948n.m13930b(jSONObjectOptJSONObject.optString("zip_md5"));
                    } else {
                        this.f11923C = false;
                    }
                    if (jSONObjectOptJSONObject.has("model_md5")) {
                        this.f11948n.m13931c(jSONObjectOptJSONObject.optString("model_md5"));
                    } else {
                        this.f11923C = false;
                    }
                    if (jSONObjectOptJSONObject.has("data_md5")) {
                        this.f11948n.m13932d(jSONObjectOptJSONObject.optString("data_md5"));
                    } else {
                        this.f11923C = false;
                    }
                    if (jSONObjectOptJSONObject.has("dict_md5")) {
                        this.f11948n.m13933e(jSONObjectOptJSONObject.optString("dict_md5"));
                    } else {
                        this.f11923C = false;
                    }
                }
                if (jSONObject.has("rect") && (string = jSONObject.getString("rect")) != null && string.contains(",") && (strArrSplit = string.split(",")) != null && strArrSplit.length >= 4) {
                    this.f11937c = Double.valueOf(strArrSplit[1]).doubleValue();
                    this.f11939e = Double.valueOf(strArrSplit[0]).doubleValue();
                    this.f11938d = Double.valueOf(strArrSplit[3]).doubleValue();
                    double dDoubleValue = Double.valueOf(strArrSplit[2]).doubleValue();
                    this.f11940f = dDoubleValue;
                    double d11 = this.f11937c;
                    this.f11951q = (this.f11939e + d11) / 2.0d;
                    double d12 = this.f11938d;
                    this.f11952r = (dDoubleValue + d12) / 2.0d;
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(d11, d12, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.f11937c = dArrCoorEncrypt[0];
                    this.f11938d = dArrCoorEncrypt[1];
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(this.f11939e, this.f11940f, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.f11939e = dArrCoorEncrypt2[0];
                    this.f11940f = dArrCoorEncrypt2[1];
                }
                if (jSONObject.has("indoor_log_rate")) {
                    this.f11959y = jSONObject.optDouble("indoor_log_rate");
                    if (new Random().nextDouble() <= this.f11959y) {
                        this.f11960z = true;
                    } else {
                        this.f11960z = false;
                    }
                }
                if (jSONObject.has("sensor_log_rate")) {
                    this.f11921A = jSONObject.optDouble("sensor_log_rate");
                    if (new Random().nextDouble() <= this.f11921A) {
                        this.f11922B = true;
                    } else {
                        this.f11922B = false;
                    }
                }
                if (jSONObject.has("is_support_poi_data")) {
                    this.f11925E = jSONObject.optInt("is_support_poi_data");
                }
                if (jSONObject.has("is_use_bms")) {
                    this.f11930J = jSONObject.optInt("is_use_bms");
                }
                if (jSONObject.has("new_indoorloc_param")) {
                    this.f11931K = jSONObject.optString("new_indoorloc_param");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m13923a(String[] strArr, String[] strArr2) {
        int length = (strArr == null || strArr.length <= 0) ? 0 : strArr.length;
        int length2 = (strArr2 == null || strArr2.length <= 0) ? 0 : strArr2.length;
        String[] strArr3 = new String[length + length2];
        this.f11950p = strArr3;
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr3, 0, length);
        }
        if (strArr2 != null) {
            System.arraycopy(strArr2, 0, this.f11950p, length, length2);
        }
    }

    /* renamed from: b */
    public String[] m13925b() {
        return this.f11949o;
    }

    /* renamed from: c */
    public String[] m13926c() {
        return this.f11950p;
    }

    /* renamed from: d */
    public int m13927d() {
        return this.f11928H;
    }

    public String toString() {
        return "BlePdrEffectArea{bldg='" + this.f11935a + "', bid='" + this.f11936b + "', lon0=" + this.f11937c + ", lat0=" + this.f11938d + ", lon1=" + this.f11939e + ", lat1=" + this.f11940f + ", uuid='" + this.f11941g + "', uuids=" + Arrays.toString(this.f11942h) + ", encryptUuids=" + Arrays.toString(this.f11949o) + ", allUuids=" + Arrays.toString(this.f11950p) + ", supportTypes='" + this.f11943i + "', confType='" + this.f11944j + "', isSupportOffBle=" + this.f11945k + ", inoutPoints='" + this.f11946l + "', offBleVer='" + this.f11947m + "', offline_data_mode=" + this.f11924D + ", offlineFileInfo=" + this.f11948n + ", middlelon=" + this.f11951q + ", middlelat=" + this.f11952r + ", bleNumlimit=" + this.f11953s + ", conf='" + this.f11955u + "', passageWayInfo='" + this.f11956v + "', offLocParameter='" + this.f11957w + "', mThrYaw=" + this.f11958x + ", mIndoorLogRate=" + this.f11959y + ", isIndoorLogReport=" + this.f11960z + ", mIndoorSensorLogRate=" + this.f11921A + ", isIndoorSensorLogReport=" + this.f11922B + ", isOfflineServerDataValid=" + this.f11923C + ", isNeedCompanyAuth=" + this.f11927G + ", rectType=" + this.f11926F + ", isBigRect=" + this.f11928H + ", isRingRect=" + this.f11929I + ", isUseBMS=" + this.f11930J + ", isSupportPoiData=" + this.f11925E + ", algoRects=" + this.f11932L + ", isNeedWalkNaviLink=" + this.f11933M + ", newIndoorLocParams=" + this.f11931K + '}';
    }
}
