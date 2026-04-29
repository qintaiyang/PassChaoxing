package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30801cq;
import com.umeng.analytics.pro.C30836f;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.C30903c;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.stateless.C30922a;
import com.umeng.commonsdk.stateless.C30923b;
import com.umeng.commonsdk.stateless.C30925d;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.statistics.idtracking.C30939f;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C30964c;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.commonsdk.statistics.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30927b {

    /* renamed from: a */
    public static String f119159a = null;

    /* renamed from: b */
    public static String f119160b = "";

    /* renamed from: c */
    private static final String f119161c = "EnvelopeManager";

    /* renamed from: d */
    private static final String f119162d = "debug.umeng.umTaskId";

    /* renamed from: e */
    private static final String f119163e = "debug.umeng.umCaseId";

    /* renamed from: f */
    private static final String f119164f = "empty";

    /* renamed from: g */
    private static String f119165g = "";

    /* renamed from: h */
    private static String f119166h = "";

    /* renamed from: i */
    private static String f119167i;

    /* renamed from: j */
    private static Map<String, String> f119168j;

    /* renamed from: l */
    private static boolean f119169l;

    /* renamed from: k */
    private int f119170k = 0;

    /* renamed from: a */
    public static String m126121a(String str) {
        return f119168j.containsKey(str) ? f119168j.get(str) : str;
    }

    /* renamed from: b */
    private static boolean m126127b() {
        f119165g = UMUtils.getSystemProperty(f119162d, "");
        f119166h = UMUtils.getSystemProperty(f119163e, "");
        return (!TextUtils.isEmpty(f119165g) && !f119164f.equals(f119165g)) && (!TextUtils.isEmpty(f119166h) && !f119164f.equals(f119166h));
    }

    static {
        HashMap map = new HashMap();
        f119168j = map;
        map.put("header", "#h");
        f119168j.put("sdk_type", "#sdt");
        f119168j.put(C30777bt.f117940Q, "#ac");
        f119168j.put("device_model", "#dm");
        f119168j.put("umid", "#umid");
        f119168j.put("os", "os");
        f119168j.put("language", "#lang");
        f119168j.put(C30777bt.f117985ai, "#dt");
        f119168j.put("resolution", "#rl");
        f119168j.put(C30777bt.f117931H, "#dmf");
        f119168j.put(C30777bt.f117933J, "#dn");
        f119168j.put("platform_version", "#pv");
        f119168j.put("font_size_setting", "#fss");
        f119168j.put("os_version", "#ov");
        f119168j.put(C30777bt.f117932I, "#did");
        f119168j.put("platform_sdk_version", "#psv");
        f119168j.put(C30777bt.f117929F, "#db");
        f119168j.put("appkey", "#ak");
        f119168j.put(C30777bt.f117948Y, "#itr");
        f119168j.put("id_type", "#it");
        f119168j.put("uuid", "#ud");
        f119168j.put("device_id", "#dd");
        f119168j.put(C30777bt.f117947X, "#imp");
        f119168j.put("sdk_version", "#sv");
        f119168j.put("st", "#st");
        f119168j.put("analytics", "#a");
        f119168j.put("package_name", "#pkg");
        f119168j.put(C30777bt.f118042p, "#sig");
        f119168j.put(C30777bt.f118043q, "#sis1");
        f119168j.put(C30777bt.f118044r, "#sis");
        f119168j.put("app_version", "#av");
        f119168j.put("version_code", "#vc");
        f119168j.put(C30777bt.f118048v, "#imd");
        f119168j.put(C30777bt.f117925B, "#mnc");
        f119168j.put(C30777bt.f117928E, "#boa");
        f119168j.put(C30777bt.f117930G, "#mant");
        f119168j.put(C30777bt.f117936M, "#tz");
        f119168j.put(C30777bt.f117938O, "#ct");
        f119168j.put("carrier", "#car");
        f119168j.put("display_name", "#disn");
        f119168j.put(C30777bt.f117943T, "#nt");
        f119168j.put(C30777bt.f118003b, "#cv");
        f119168j.put(C30777bt.f118030d, "#mv");
        f119168j.put(C30777bt.f118029c, "#cot");
        f119168j.put("module", "#mod");
        f119168j.put(C30777bt.f117986aj, "#al");
        f119168j.put("session_id", "#sid");
        f119168j.put(C30777bt.f117942S, "#ip");
        f119168j.put(C30777bt.f117944U, "#sre");
        f119168j.put(C30777bt.f117945V, "#fre");
        f119168j.put(C30777bt.f117946W, "#ret");
        f119168j.put("channel", "#chn");
        f119168j.put("wrapper_type", "#wt");
        f119168j.put("wrapper_version", "#wv");
        f119168j.put(C30777bt.f118005bb, "#tsv");
        f119168j.put(C30777bt.f118006bc, "#rps");
        f119168j.put(C30777bt.f118011bh, "#mov");
        f119168j.put(C30836f.f118382i, "#vt");
        f119168j.put("secret", "#sec");
        f119168j.put(C30836f.f118362an, "#prv");
        f119168j.put(C30836f.f118385l, "#$prv");
        f119168j.put(C30836f.f118386m, "#uda");
        f119168j.put(C30777bt.f117950a, "#tok");
        f119168j.put(C30777bt.f117970aT, "#iv");
        f119168j.put(C30777bt.f117941R, "#ast");
        f119168j.put("backstate", "#bst");
        f119168j.put("zdata_ver", "#zv");
        f119168j.put("zdata_req_ts", "#zrt");
        f119168j.put("app_b_v", "#bv");
        f119168j.put("zdata", "#zta");
        f119168j.put(C30777bt.f117992ap, "#mt");
        f119168j.put(C30777bt.f117989am, "#zsv");
        f119168j.put("others_OS", "#oos");
    }

    /* renamed from: a */
    public static void m126125a() {
        if (f119167i != null) {
            f119167i = null;
            C30939f.m126255a();
        }
    }

    /* renamed from: b */
    public JSONObject m126131b(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Context context2;
        Throwable th2;
        Envelope envelopeM126120a;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m126121a("header"), new JSONObject());
            try {
                if (m126127b()) {
                    jSONObject.put("umTaskId", f119165g);
                    jSONObject.put("umCaseId", f119166h);
                }
            } catch (Throwable unused) {
            }
            if (jSONObject != null) {
                try {
                    jSONObject3 = m126124a(jSONObject3, jSONObject);
                } catch (Throwable th3) {
                    th2 = th3;
                    context2 = context;
                    UMCrashManager.reportCrash(context2, th2);
                    return m126122a(110, new JSONObject());
                }
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    Object next = itKeys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = (String) next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused2) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m126122a(113, jSONObject3);
            }
            if (jSONObject3 != null) {
                envelopeM126120a = m126120a(context, jSONObject3.toString().getBytes());
                if (envelopeM126120a == null) {
                    return m126122a(111, jSONObject3);
                }
            } else {
                envelopeM126120a = null;
            }
            Envelope envelope = envelopeM126120a;
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m126122a(114, jSONObject3);
            }
            context2 = context;
            try {
                int iM126118a = m126118a(context2, envelope, "z==1.2.0", DeviceConfig.getAppVersionName(context), str);
                if (iM126118a != 0) {
                    return m126122a(iM126118a, jSONObject3);
                }
                if (ULog.DEBUG) {
                    Log.i(f119161c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
                }
                return jSONObject3;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                UMCrashManager.reportCrash(context2, th2);
                return m126122a(110, new JSONObject());
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
        }
    }

    /* renamed from: a */
    public static long m126119a(Context context) {
        long j11 = DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX - DataHelper.ENVELOPE_EXTRA_LENGTH;
        if (ULog.DEBUG) {
            Log.i(f119161c, "free size is " + j11);
        }
        return j11;
    }

    /* renamed from: a */
    private JSONObject m126122a(int i11, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i11);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i11);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public JSONObject m126130a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, String str2, String str3) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String strSubstring;
        Envelope envelope;
        JSONObject jSONObjectOptJSONObject;
        if (ULog.DEBUG && jSONObject != null && jSONObject2 != null) {
            Log.i(f119161c, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f119161c, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context != null && jSONObject2 != null) {
            try {
                boolean z11 = jSONObject2.has("analytics") && (jSONObjectOptJSONObject = jSONObject2.optJSONObject("analytics")) != null && jSONObjectOptJSONObject.has(C30836f.f118387n);
                String str4 = str2;
                JSONObject jSONObjectM126123a = m126123a(context, str4, z11);
                if (jSONObjectM126123a != null && jSONObject != null) {
                    jSONObjectM126123a = m126124a(jSONObjectM126123a, jSONObject);
                }
                JSONObject jSONObject5 = jSONObjectM126123a;
                if (jSONObject5 != null) {
                    Iterator itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        Object next = itKeys.next();
                        if (next != null && (next instanceof String)) {
                            String str5 = (String) next;
                            if (jSONObject2.opt(str5) != null) {
                                try {
                                    jSONObject5.put(m126121a(str5), jSONObject2.opt(str5));
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(str4)) {
                    str4 = C30777bt.f117964aN;
                }
                String str6 = TextUtils.isEmpty(str3) ? "1.0.0" : str3;
                if (jSONObject5 != null) {
                    strSubstring = str4 + "==" + str6 + "&=";
                    if (TextUtils.isEmpty(strSubstring)) {
                        return m126122a(101, jSONObject5);
                    }
                    if (strSubstring.endsWith("&=")) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                    }
                } else {
                    strSubstring = null;
                }
                if (jSONObject5 != null) {
                    try {
                        C30939f c30939fM126254a = C30939f.m126254a(context);
                        if (c30939fM126254a != null) {
                            c30939fM126254a.m126262b();
                            String strEncodeToString = Base64.encodeToString(new C30801cq().m125480a(c30939fM126254a.m126263c()), 0);
                            if (!TextUtils.isEmpty(strEncodeToString)) {
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(m126121a("header"));
                                jSONObject6.put(m126121a(C30777bt.f117948Y), strEncodeToString);
                                jSONObject5.put(m126121a("header"), jSONObject6);
                            }
                        }
                    } catch (Exception unused2) {
                    }
                }
                if (jSONObject5 != null && DataHelper.largeThanMaxSize(jSONObject5.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                    SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                    }
                    return m126122a(113, jSONObject5);
                }
                if (jSONObject5 != null) {
                    Envelope envelopeM126120a = m126120a(context, jSONObject5.toString().getBytes());
                    if (envelopeM126120a == null) {
                        return m126122a(111, jSONObject5);
                    }
                    envelope = envelopeM126120a;
                } else {
                    envelope = null;
                }
                if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                    return m126122a(114, jSONObject5);
                }
                int iM126118a = m126118a(context, envelope, strSubstring, jSONObject5 != null ? jSONObject5.optJSONObject(m126121a("header")).optString(m126121a("app_version")) : null, str);
                if (iM126118a != 0) {
                    return m126122a(iM126118a, jSONObject5);
                }
                if (ULog.DEBUG) {
                    Log.i(f119161c, "constructHeader size is " + jSONObject5.toString().getBytes().length);
                }
                if (!strSubstring.startsWith("z") && !strSubstring.startsWith("i") && !strSubstring.startsWith("t") && !strSubstring.startsWith("a") && !C30923b.m126075a()) {
                    new C30923b(context);
                    C30923b.m126076b();
                }
                return jSONObject5;
            } catch (Throwable th2) {
                UMCrashManager.reportCrash(context, th2);
                if (jSONObject != null) {
                    try {
                        jSONObject4 = new JSONObject();
                    } catch (Exception e11) {
                        e = e11;
                        jSONObject3 = null;
                    }
                    try {
                        jSONObject4.put("header", jSONObject);
                    } catch (JSONException unused3) {
                    } catch (Exception e12) {
                        e = e12;
                        jSONObject3 = jSONObject4;
                        UMCrashManager.reportCrash(context, e);
                        return m126122a(110, jSONObject3);
                    }
                    jSONObject3 = jSONObject4;
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 == null) {
                    try {
                        jSONObject3 = new JSONObject();
                    } catch (Exception e13) {
                        e = e13;
                        UMCrashManager.reportCrash(context, e);
                        return m126122a(110, jSONObject3);
                    }
                }
                Iterator itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    Object next2 = itKeys2.next();
                    if (next2 != null && (next2 instanceof String)) {
                        String str7 = (String) next2;
                        if (jSONObject2.opt(str7) != null) {
                            try {
                                jSONObject3.put(str7, jSONObject2.opt(str7));
                            } catch (Exception unused4) {
                            }
                        }
                    }
                }
                return m126122a(110, jSONObject3);
            }
        }
        return m126122a(110, (JSONObject) null);
    }

    /* renamed from: b */
    private static int[] m126128b(Context context) {
        int[] iArr = new int[3];
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(C30903c.f119061a, 0);
            if (sharedPreferences != null) {
                iArr[0] = sharedPreferences.getInt(C30903c.f119062b, 0);
                iArr[1] = sharedPreferences.getInt(C30903c.f119063c, 0);
                iArr[2] = sharedPreferences.getInt("policyGrantResult", 0);
            }
        } catch (Throwable unused) {
        }
        return iArr;
    }

    /* renamed from: a */
    public JSONObject m126129a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        Context context2;
        Throwable th2;
        Envelope envelopeM126120a;
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(m126121a("header"), new JSONObject());
            if (jSONObject != null) {
                try {
                    jSONObject3 = m126124a(jSONObject3, jSONObject);
                } catch (Throwable th3) {
                    th2 = th3;
                    context2 = context;
                    UMCrashManager.reportCrash(context2, th2);
                    return m126122a(110, new JSONObject());
                }
            }
            if (jSONObject3 != null && jSONObject2 != null) {
                Iterator itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    Object next = itKeys.next();
                    if (next != null && (next instanceof String)) {
                        String str2 = (String) next;
                        if (jSONObject2.opt(str2) != null) {
                            try {
                                jSONObject3.put(str2, jSONObject2.opt(str2));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            if (jSONObject3 != null && DataHelper.largeThanMaxSize(jSONObject3.toString().getBytes().length, DataHelper.ENVELOPE_ENTITY_RAW_LENGTH_MAX)) {
                SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putInt("serial", sharedPreferences.getInt("serial", 1) + 1).commit();
                }
                return m126122a(113, jSONObject3);
            }
            if (jSONObject3 != null) {
                envelopeM126120a = m126120a(context, jSONObject3.toString().getBytes());
                if (envelopeM126120a == null) {
                    return m126122a(111, jSONObject3);
                }
            } else {
                envelopeM126120a = null;
            }
            Envelope envelope = envelopeM126120a;
            if (envelope != null && DataHelper.largeThanMaxSize(envelope.toBinary().length, DataHelper.ENVELOPE_LENGTH_MAX)) {
                return m126122a(114, jSONObject3);
            }
            context2 = context;
            try {
                int iM126118a = m126118a(context2, envelope, "h==1.2.0", "", str);
                if (iM126118a != 0) {
                    return m126122a(iM126118a, jSONObject3);
                }
                if (ULog.DEBUG) {
                    Log.i(f119161c, "constructHeader size is " + jSONObject3.toString().getBytes().length);
                }
                return jSONObject3;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                UMCrashManager.reportCrash(context2, th2);
                return m126122a(110, new JSONObject());
            }
        } catch (Throwable th5) {
            th = th5;
            context2 = context;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:153:0x047d
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String, org.json.JSONObject] */
    /* renamed from: a */
    private static org.json.JSONObject m126123a(android.content.Context r18, java.lang.String r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.C30927b.m126123a(android.content.Context, java.lang.String, boolean):org.json.JSONObject");
    }

    /* renamed from: a */
    private JSONObject m126124a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null && jSONObject.opt(m126121a("header")) != null && (jSONObject.opt(m126121a("header")) instanceof JSONObject)) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt(m126121a("header"));
            Iterator itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                Object next = itKeys.next();
                if (next != null && (next instanceof String)) {
                    String str = (String) next;
                    if (jSONObject2.opt(str) != null) {
                        try {
                            jSONObject3.put(str, jSONObject2.opt(str));
                            if (str.equals(m126121a(C30836f.f118382i)) && (jSONObject2.opt(str) instanceof Integer)) {
                                this.f119170k = ((Integer) jSONObject2.opt(str)).intValue();
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    private Envelope m126120a(Context context, byte[] bArr) {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "codex", null);
        int iIntValue = -1;
        try {
            if (!TextUtils.isEmpty(strImprintProperty)) {
                iIntValue = Integer.valueOf(strImprintProperty).intValue();
            }
        } catch (NumberFormatException e11) {
            UMCrashManager.reportCrash(context, e11);
        }
        if (iIntValue == 0) {
            return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (iIntValue == 1) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        if (f119169l) {
            return Envelope.genEncryptEnvelope(context, UMUtils.getAppkey(context), bArr);
        }
        return Envelope.genEnvelope(context, UMUtils.getAppkey(context), bArr);
    }

    /* renamed from: a */
    private int m126118a(Context context, Envelope envelope, String str, String str2, String str3) {
        if (context == null || envelope == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = DeviceConfig.getAppVersionName(context);
        }
        String strM126107b = C30925d.m126107b(str3);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("&&");
        sb2.append(str2);
        sb2.append("_");
        sb2.append(System.currentTimeMillis());
        sb2.append("_");
        sb2.append(strM126107b);
        sb2.append(".log");
        byte[] binary = envelope.toBinary();
        if (C30964c.m126499a()) {
            if (str.startsWith("h")) {
                return UMFrUtils.saveEnvelopeFile(context, sb2.toString(), binary);
            }
            return 122;
        }
        if (str.startsWith("h")) {
            return 122;
        }
        if (!str.startsWith("z") && !str.startsWith("i") && !str.startsWith("a") && !str.startsWith("t")) {
            return C30925d.m126097a(context, C30922a.f119131f, sb2.toString(), binary);
        }
        return UMFrUtils.saveEnvelopeFile(context, sb2.toString(), binary);
    }

    /* renamed from: a */
    public static void m126126a(boolean z11) {
        f119169l = z11;
    }
}
