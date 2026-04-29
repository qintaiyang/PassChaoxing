package cn.com.chinatelecom.account.api.p071d;

import android.text.TextUtils;
import cn.com.chinatelecom.account.api.p068a.C3229d;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.chaoxing.camera.JCameraView;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.com.chinatelecom.account.api.d.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3255j {

    /* renamed from: a */
    public static final byte[] f4187a = {ISO7816.INS_APPEND_RECORD, -91, InterfaceC3877j.a.f7800H, -20, InterfaceC3877j.a.f7798F, -120, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7799G, -113, -20, -99, InterfaceC3877j.a.f7799G};

    /* renamed from: b */
    public static final byte[] f4188b = {ISO7816.INS_APPEND_RECORD, -91, InterfaceC3877j.a.f7800H, -20, InterfaceC3877j.a.f7798F, -120, -19, InterfaceC3877j.a.f7791B, -101, -19, -79, -106, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: c */
    public static final byte[] f4189c = {InterfaceC3877j.a.f7814V, -103, ISO7816.INS_GENERAL_AUTHENTICATE_87, InterfaceC3877j.a.f7814V, -80, -98, -19, -86, -117, -29, -98, InterfaceC3877j.a.f7825d, ISO7816.INS_APPEND_RECORD, -91, -91};

    /* renamed from: d */
    public static final byte[] f4190d = {-20, -99, -86, -19, InterfaceC3877j.a.f7791B, -101, -19, -79, -106, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7869z, -108, -20, ISO7816.INS_GET_CHALLENGE, InterfaceC3877j.a.f7857t};

    /* renamed from: e */
    public static final byte[] f4191e = {-19, InterfaceC3877j.a.f7853r, -79, InterfaceC3877j.a.f7814V, Byte.MIN_VALUE, ISO7816.INS_SEARCH_RECORD, -19, InterfaceC3877j.a.f7791B, -101, -19, -79, -106, -20, -106, ISO7816.INS_SEARCH_BINARY_A0, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, FileViewProvider.FCP.FCPTAG_LCS, InterfaceC3877j.a.f7814V, -102, -91};

    /* renamed from: f */
    public static final byte[] f4192f = {89, 101, InterfaceC3877j.a.f7856s0, ASN1.TAG_ApplTemplate, 111, InterfaceC3877j.a.f7794C0, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7799G, -113, -20, -99, InterfaceC3877j.a.f7799G, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: g */
    public static final byte[] f4193g = {InterfaceC3877j.a.f7814V, -107, -107, InterfaceC3877j.a.f7814V, -102, ISO7816.INS_GENERAL_AUTHENTICATE_87, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7845n, -20, -108, -102, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: h */
    public static final byte[] f4194h = {67, 69, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: i */
    public static final byte[] f4195i = {-19, InterfaceC3877j.a.f7825d, -79, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7791B, -97, -19, -79, -103, -20, -108, -106, -18, -78, -80, -19, InterfaceC3877j.a.f7833h, -80};

    /* renamed from: j */
    public static final byte[] f4196j = {-19, InterfaceC3877j.a.f7825d, -79, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7791B, -97, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: k */
    public static final byte[] f4197k = {-29, InterfaceC3877j.a.f7843m, -114, -19, InterfaceC3877j.a.f7825d, -79, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7791B, -97, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: l */
    public static final byte[] f4198l = {ISO7816.INS_APPEND_RECORD, -91, InterfaceC3877j.a.f7800H, InterfaceC3877j.a.f7814V, -113, -126, InterfaceC3877j.a.f7814V, -126, -105, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7853r, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, InterfaceC3877j.a.f7814V, ISO7816.INS_GENERAL_AUTHENTICATE_86, -100, 89, 78, 65};

    /* renamed from: m */
    public static final byte[] f4199m = {-19, -98, ISO7816.INS_SEARCH_RECORD, -20, -126, InterfaceC3877j.a.f7800H, InterfaceC3877j.a.f7814V, -113, InterfaceC3877j.a.f7795D, -29, -99, InterfaceC3877j.a.f7841l, -19, -97, ISO7816.INS_GENERAL_AUTHENTICATE_86, -29, -105, InterfaceC3877j.a.f7843m};

    /* renamed from: n */
    public static final byte[] f4200n = {InterfaceC3877j.a.f7814V, -113, InterfaceC3877j.a.f7799G, -18, -79, -100, -19, InterfaceC3877j.a.f7825d, -79, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7791B, -97, -20, -100, -77, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -123};

    /* renamed from: o */
    public static final byte[] f4201o = {93, 67, 76, 67, InterfaceC3877j.a.f7814V, -126, -115, -20, ISO7816.INS_GENERAL_AUTHENTICATE_87, InterfaceC3877j.a.f7843m, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7799G, -113, -20, -99, InterfaceC3877j.a.f7799G};

    /* renamed from: p */
    public static final byte[] f4202p = {93, 67, 76, 67, InterfaceC3877j.a.f7814V, -126, -115, -20, ISO7816.INS_GENERAL_AUTHENTICATE_87, InterfaceC3877j.a.f7843m, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7789A, -120, InterfaceC3877j.a.f7814V, -78, -78};

    /* renamed from: q */
    public static final byte[] f4203q = {InterfaceC3877j.a.f7814V, FileViewProvider.FCP.FCPTAG_FILE_ID, ISO7816.INS_GENERAL_AUTHENTICATE_87, -19, InterfaceC3877j.a.f7791B, -92, InterfaceC3877j.a.f7814V, -107, -107, InterfaceC3877j.a.f7814V, -102, ISO7816.INS_GENERAL_AUTHENTICATE_87, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7845n, -20, -108, -102, InterfaceC3877j.a.f7814V, InterfaceC3877j.a.f7855s, InterfaceC3877j.a.f7798F, ISO7816.INS_APPEND_RECORD, InterfaceC3877j.a.f7801I, InterfaceC3877j.a.f7857t};

    /* renamed from: r */
    public static final byte[] f4204r = {111, 100, InterfaceC3877j.a.f7856s0, InterfaceC3877j.a.f7864w0, 115, InterfaceC3877j.a.f7868y0, InterfaceC3877j.a.f7794C0, 42, 111, 114, InterfaceC3877j.a.f7856s0, 111, InterfaceC3877j.a.f7868y0, InterfaceC3877j.a.f7794C0, ISO7816.SW1_63, 101, 100};

    /* renamed from: a */
    public static String m5857a(int i11, String str) {
        return m5858a(i11, str, null);
    }

    /* renamed from: b */
    public static JSONObject m5860b() {
        return m5862b(80001, C3229d.m5688a(f4188b), null);
    }

    /* renamed from: a */
    public static String m5858a(int i11, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i11);
            jSONObject.put("msg", str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("reqId", str2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: b */
    public static JSONObject m5861b(int i11, String str) {
        return m5862b(i11, str, null);
    }

    /* renamed from: c */
    public static JSONObject m5863c() {
        return m5861b(JCameraView.MEDIA_QUALITY_SORRY, C3229d.m5688a(f4187a));
    }

    /* renamed from: d */
    public static JSONObject m5864d() {
        return m5861b(80004, C3229d.m5688a(f4191e));
    }

    /* renamed from: e */
    public static JSONObject m5865e() {
        return m5861b(80103, C3229d.m5688a(f4198l));
    }

    /* renamed from: f */
    public static String m5866f() {
        return m5857a(80200, C3229d.m5688a(f4199m));
    }

    /* renamed from: g */
    public static String m5867g() {
        return m5857a(80100, C3229d.m5688a(f4195i));
    }

    /* renamed from: h */
    public static String m5868h() {
        return m5857a(80101, C3229d.m5688a(f4196j));
    }

    /* renamed from: i */
    public static JSONObject m5869i() {
        return m5861b(80102, C3229d.m5688a(f4197k));
    }

    /* renamed from: j */
    public static String m5870j() {
        return m5857a(80201, C3229d.m5688a(f4200n));
    }

    /* renamed from: a */
    public static JSONObject m5859a() {
        return m5861b(80003, C3229d.m5688a(f4190d));
    }

    /* renamed from: b */
    public static JSONObject m5862b(int i11, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", i11);
            jSONObject.put("msg", str);
            if (TextUtils.isEmpty(str2)) {
                return jSONObject;
            }
            jSONObject.put("reqId", str2);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }
}
