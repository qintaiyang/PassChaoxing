package com.baidu.location.indoor;

import com.baidu.location.BDLocation;
import com.baidu.location.Jni;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import java.util.Arrays;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.baidu.location.indoor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4282b {

    /* renamed from: A */
    private double f10194A;

    /* renamed from: B */
    private boolean f10195B;

    /* renamed from: C */
    private boolean f10196C;

    /* renamed from: D */
    private int f10197D;

    /* renamed from: E */
    private int f10198E;

    /* renamed from: F */
    private int f10199F;

    /* renamed from: G */
    private int f10200G;

    /* renamed from: H */
    private int f10201H;

    /* renamed from: I */
    private int f10202I;

    /* renamed from: J */
    private int f10203J;

    /* renamed from: K */
    private String f10204K;

    /* renamed from: L */
    private String f10205L;

    /* renamed from: M */
    private int f10206M;

    /* renamed from: N */
    private String f10207N;

    /* renamed from: a */
    public String f10208a;

    /* renamed from: b */
    public String f10209b;

    /* renamed from: c */
    public double f10210c;

    /* renamed from: d */
    public double f10211d;

    /* renamed from: e */
    public double f10212e;

    /* renamed from: f */
    public double f10213f;

    /* renamed from: g */
    public String f10214g;

    /* renamed from: h */
    public String[] f10215h;

    /* renamed from: i */
    public String f10216i;

    /* renamed from: j */
    public String f10217j;

    /* renamed from: k */
    public int f10218k;

    /* renamed from: l */
    public String f10219l;

    /* renamed from: m */
    public String f10220m;

    /* renamed from: n */
    public b f10221n;

    /* renamed from: o */
    private String[] f10222o;

    /* renamed from: p */
    private String[] f10223p;

    /* renamed from: q */
    private double f10224q;

    /* renamed from: r */
    private double f10225r;

    /* renamed from: s */
    private int f10226s;

    /* renamed from: t */
    private int f10227t;

    /* renamed from: u */
    private String f10228u;

    /* renamed from: v */
    private String f10229v;

    /* renamed from: w */
    private String f10230w;

    /* renamed from: x */
    private int f10231x = 8;

    /* renamed from: y */
    private double f10232y;

    /* renamed from: z */
    private boolean f10233z;

    /* renamed from: com.baidu.location.indoor.b$a */
    public enum a {
        UNKNOWN(0),
        NORMAL(1),
        AUTH(2),
        BIG_RECT(4),
        RING_RECT(8),
        AOA_RECT(16);


        /* renamed from: g */
        private int f10241g;

        /* renamed from: a */
        public int m10647a() {
            return this.f10241g;
        }

        a(int i9) {
            this.f10241g = i9;
        }
    }

    /* renamed from: com.baidu.location.indoor.b$b */
    public class b {

        /* renamed from: a */
        public String f10242a;

        /* renamed from: b */
        public String f10243b;

        /* renamed from: c */
        public String f10244c;

        /* renamed from: d */
        public String f10245d;

        /* renamed from: e */
        public String f10246e;

        public b() {
        }

        /* renamed from: a */
        public void m10648a(String str) {
            this.f10242a = str;
        }

        /* renamed from: b */
        public void m10649b(String str) {
            this.f10243b = str;
        }

        /* renamed from: c */
        public void m10650c(String str) {
            this.f10244c = str;
        }

        /* renamed from: d */
        public void m10651d(String str) {
            this.f10245d = str;
        }

        /* renamed from: e */
        public void m10652e(String str) {
            this.f10246e = str;
        }

        public String toString() {
            return "OfflineFileInfo{fileUrl='" + this.f10242a + "', zipMd5='" + this.f10243b + "', modleMd5='" + this.f10244c + "', dataMd5='" + this.f10245d + "', dictMd5='" + this.f10246e + "'}";
        }
    }

    /* renamed from: a */
    public int m10643a() {
        return this.f10226s;
    }

    public C4282b(JSONObject jSONObject) throws JSONException {
        String string;
        String[] strArrSplit;
        JSONObject jSONObjectOptJSONObject;
        this.f10226s = 100;
        this.f10227t = 0;
        this.f10228u = MapController.DEFAULT_LAYER_TAG;
        this.f10229v = MapController.DEFAULT_LAYER_TAG;
        this.f10230w = "0|0";
        this.f10232y = 1.0d;
        this.f10233z = true;
        this.f10194A = 0.0d;
        this.f10195B = false;
        this.f10196C = false;
        this.f10197D = 2;
        this.f10198E = 0;
        this.f10199F = 0;
        this.f10200G = 0;
        this.f10201H = 0;
        this.f10202I = 0;
        this.f10203J = 0;
        this.f10204K = "";
        this.f10205L = "";
        this.f10206M = 0;
        if (jSONObject != null) {
            try {
                if (jSONObject.has("rect_type")) {
                    this.f10199F = jSONObject.optInt("rect_type");
                    if (jSONObject.has("aoa_device_path")) {
                        this.f10207N = jSONObject.getString("aoa_device_path");
                    }
                    int i9 = this.f10199F;
                    a aVar = a.AUTH;
                    if ((i9 & aVar.m10647a()) == aVar.m10647a()) {
                        this.f10200G = 1;
                    } else {
                        this.f10200G = 0;
                    }
                    int i10 = this.f10199F;
                    a aVar2 = a.BIG_RECT;
                    if ((i10 & aVar2.m10647a()) == aVar2.m10647a()) {
                        this.f10201H = 1;
                    } else {
                        this.f10201H = 0;
                    }
                    int i11 = this.f10199F;
                    a aVar3 = a.RING_RECT;
                    if ((i11 & aVar3.m10647a()) == aVar3.m10647a()) {
                        this.f10202I = 1;
                    } else {
                        this.f10202I = 0;
                    }
                    a aVar4 = a.NORMAL;
                    aVar4.m10647a();
                    aVar4.m10647a();
                }
                int i12 = this.f10199F;
                a aVar5 = a.AOA_RECT;
                if ((i12 & aVar5.m10647a()) == aVar5.m10647a()) {
                    this.f10227t = 1;
                } else {
                    this.f10227t = 0;
                }
                if (jSONObject.has("bldg")) {
                    this.f10208a = jSONObject.optString("bldg");
                }
                if (jSONObject.has(MapBundleKey.MapObjKey.OBJ_BID)) {
                    this.f10209b = jSONObject.optString(MapBundleKey.MapObjKey.OBJ_BID);
                }
                if (jSONObject.has("inout_points")) {
                    this.f10219l = jSONObject.optString("inout_points");
                }
                if (jSONObject.has("off_ble_ver")) {
                    this.f10220m = jSONObject.optString("off_ble_ver");
                }
                if (jSONObject.has("max_scan_num")) {
                    this.f10226s = jSONObject.optInt("max_scan_num");
                }
                if (jSONObject.has("scenario_detector")) {
                    this.f10228u = jSONObject.optString("scenario_detector");
                }
                if (jSONObject.has("passageway_info")) {
                    this.f10229v = jSONObject.optString("passageway_info");
                }
                if (jSONObject.has("offloc_parameter")) {
                    this.f10230w = jSONObject.optString("offloc_parameter");
                }
                if (jSONObject.has("uuid")) {
                    this.f10214g = jSONObject.getString("uuid").replace("-", "");
                }
                if (jSONObject.has("uuids")) {
                    String string2 = jSONObject.getString("uuids");
                    if (!"".equals(string2)) {
                        if (string2.contains("|")) {
                            String[] strArrSplit2 = string2.split("\\|");
                            for (int i13 = 0; i13 < strArrSplit2.length; i13++) {
                                strArrSplit2[i13] = strArrSplit2[i13].replace("-", "").toUpperCase();
                            }
                            this.f10215h = strArrSplit2;
                        } else {
                            this.f10215h = new String[]{string2.replace("-", "").toUpperCase()};
                        }
                    }
                }
                if (jSONObject.has("encrypt_uuids")) {
                    String strOptString = jSONObject.optString("encrypt_uuids");
                    if (!"".equals(strOptString)) {
                        if (strOptString.contains("|")) {
                            String[] strArrSplit3 = strOptString.split("\\|");
                            for (int i14 = 0; i14 < strArrSplit3.length; i14++) {
                                strArrSplit3[i14] = strArrSplit3[i14].replace("-", "").toUpperCase();
                            }
                            this.f10222o = strArrSplit3;
                        } else {
                            this.f10222o = new String[]{strOptString.replace("-", "").toUpperCase()};
                        }
                    }
                }
                m10642a(this.f10215h, this.f10222o);
                if (jSONObject.has("support_types")) {
                    this.f10216i = jSONObject.optString("support_types");
                }
                if (jSONObject.has("conf_type")) {
                    this.f10217j = jSONObject.optString("conf_type");
                }
                if (jSONObject.has("offline_data_mode")) {
                    this.f10197D = jSONObject.optInt("offline_data_mode");
                }
                if (jSONObject.has("algo_rects")) {
                    this.f10205L = jSONObject.optString("algo_rects");
                }
                if (jSONObject.has("is_need_walk_navi_link")) {
                    this.f10206M = jSONObject.optInt("is_need_walk_navi_link");
                }
                String str = "indoor_file_info_v2";
                String str2 = "is_support_off_ble_v2";
                int i15 = this.f10197D;
                if (i15 == 2) {
                    str = "indoor_file_info_v2";
                    str2 = "is_support_off_ble_v2";
                } else if (i15 == 3) {
                    str = "indoor_file_info_v3";
                    str2 = "is_support_off_ble_v3";
                }
                if (jSONObject.has(str2)) {
                    this.f10218k = jSONObject.optInt(str2);
                }
                if (!jSONObject.has(str) || (jSONObjectOptJSONObject = jSONObject.optJSONArray(str).optJSONObject(0)) == null) {
                    this.f10196C = false;
                } else {
                    this.f10221n = new b();
                    this.f10196C = true;
                    if (jSONObjectOptJSONObject.has("file_path")) {
                        this.f10221n.m10648a(jSONObjectOptJSONObject.optString("file_path"));
                    } else {
                        this.f10196C = false;
                    }
                    if (jSONObjectOptJSONObject.has("zip_md5")) {
                        this.f10221n.m10649b(jSONObjectOptJSONObject.optString("zip_md5"));
                    } else {
                        this.f10196C = false;
                    }
                    if (jSONObjectOptJSONObject.has("model_md5")) {
                        this.f10221n.m10650c(jSONObjectOptJSONObject.optString("model_md5"));
                    } else {
                        this.f10196C = false;
                    }
                    if (jSONObjectOptJSONObject.has("data_md5")) {
                        this.f10221n.m10651d(jSONObjectOptJSONObject.optString("data_md5"));
                    } else {
                        this.f10196C = false;
                    }
                    if (jSONObjectOptJSONObject.has("dict_md5")) {
                        this.f10221n.m10652e(jSONObjectOptJSONObject.optString("dict_md5"));
                    } else {
                        this.f10196C = false;
                    }
                }
                if (jSONObject.has("rect") && (string = jSONObject.getString("rect")) != null && string.contains(",") && (strArrSplit = string.split(",")) != null && strArrSplit.length >= 4) {
                    this.f10210c = Double.valueOf(strArrSplit[1]).doubleValue();
                    this.f10212e = Double.valueOf(strArrSplit[0]).doubleValue();
                    this.f10211d = Double.valueOf(strArrSplit[3]).doubleValue();
                    double dDoubleValue = Double.valueOf(strArrSplit[2]).doubleValue();
                    this.f10213f = dDoubleValue;
                    double d10 = this.f10210c;
                    this.f10224q = (this.f10212e + d10) / 2.0d;
                    double d11 = this.f10211d;
                    this.f10225r = (dDoubleValue + d11) / 2.0d;
                    double[] dArrCoorEncrypt = Jni.coorEncrypt(d10, d11, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.f10210c = dArrCoorEncrypt[0];
                    this.f10211d = dArrCoorEncrypt[1];
                    double[] dArrCoorEncrypt2 = Jni.coorEncrypt(this.f10212e, this.f10213f, BDLocation.BDLOCATION_WGS84_TO_GCJ02);
                    this.f10212e = dArrCoorEncrypt2[0];
                    this.f10213f = dArrCoorEncrypt2[1];
                }
                if (jSONObject.has("indoor_log_rate")) {
                    this.f10232y = jSONObject.optDouble("indoor_log_rate");
                    if (new Random().nextDouble() <= this.f10232y) {
                        this.f10233z = true;
                    } else {
                        this.f10233z = false;
                    }
                }
                if (jSONObject.has("sensor_log_rate")) {
                    this.f10194A = jSONObject.optDouble("sensor_log_rate");
                    if (new Random().nextDouble() <= this.f10194A) {
                        this.f10195B = true;
                    } else {
                        this.f10195B = false;
                    }
                }
                if (jSONObject.has("is_support_poi_data")) {
                    this.f10198E = jSONObject.optInt("is_support_poi_data");
                }
                if (jSONObject.has("is_use_bms")) {
                    this.f10203J = jSONObject.optInt("is_use_bms");
                }
                if (jSONObject.has("new_indoorloc_param")) {
                    this.f10204K = jSONObject.optString("new_indoorloc_param");
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private void m10642a(String[] strArr, String[] strArr2) {
        int length = (strArr == null || strArr.length <= 0) ? 0 : strArr.length;
        int length2 = (strArr2 == null || strArr2.length <= 0) ? 0 : strArr2.length;
        String[] strArr3 = new String[length + length2];
        this.f10223p = strArr3;
        if (strArr != null) {
            System.arraycopy(strArr, 0, strArr3, 0, length);
        }
        if (strArr2 != null) {
            System.arraycopy(strArr2, 0, this.f10223p, length, length2);
        }
    }

    /* renamed from: b */
    public String[] m10644b() {
        return this.f10222o;
    }

    /* renamed from: c */
    public String[] m10645c() {
        return this.f10223p;
    }

    /* renamed from: d */
    public int m10646d() {
        return this.f10201H;
    }

    public String toString() {
        return "BlePdrEffectArea{bldg='" + this.f10208a + "', bid='" + this.f10209b + "', lon0=" + this.f10210c + ", lat0=" + this.f10211d + ", lon1=" + this.f10212e + ", lat1=" + this.f10213f + ", uuid='" + this.f10214g + "', uuids=" + Arrays.toString(this.f10215h) + ", encryptUuids=" + Arrays.toString(this.f10222o) + ", allUuids=" + Arrays.toString(this.f10223p) + ", supportTypes='" + this.f10216i + "', confType='" + this.f10217j + "', isSupportOffBle=" + this.f10218k + ", inoutPoints='" + this.f10219l + "', offBleVer='" + this.f10220m + "', offline_data_mode=" + this.f10197D + ", offlineFileInfo=" + this.f10221n + ", middlelon=" + this.f10224q + ", middlelat=" + this.f10225r + ", bleNumlimit=" + this.f10226s + ", conf='" + this.f10228u + "', passageWayInfo='" + this.f10229v + "', offLocParameter='" + this.f10230w + "', mThrYaw=" + this.f10231x + ", mIndoorLogRate=" + this.f10232y + ", isIndoorLogReport=" + this.f10233z + ", mIndoorSensorLogRate=" + this.f10194A + ", isIndoorSensorLogReport=" + this.f10195B + ", isOfflineServerDataValid=" + this.f10196C + ", isNeedCompanyAuth=" + this.f10200G + ", rectType=" + this.f10199F + ", isBigRect=" + this.f10201H + ", isRingRect=" + this.f10202I + ", isUseBMS=" + this.f10203J + ", isSupportPoiData=" + this.f10198E + ", algoRects=" + this.f10205L + ", isNeedWalkNaviLink=" + this.f10206M + ", newIndoorLocParams=" + this.f10204K + '}';
    }
}
