package com.umeng.socialize.p459a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.mobile.login.C16774n;
import com.landicorp.android.band.openmobileapi.FileViewProvider;
import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.service.security.arf.ASN1;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.ccg.C30869a;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.UMShareAPI;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.utils.ContextUtil;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.p721io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;
import p1096xr.C41468i;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.socialize.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class RunnableC31342i implements Runnable {

    /* renamed from: a */
    private static final int f120566a = 1;

    /* renamed from: b */
    private static final int f120567b = 2;

    /* renamed from: c */
    private static final String f120568c = "AZX";

    /* renamed from: d */
    private final JSONObject f120569d;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31342i(JSONObject jSONObject) {
        this.f120569d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        final Context context;
        final String appkey;
        final int iMax;
        final int iOptInt;
        NBSRunnableInstrumentation.preRunMethod(this);
        if (!UMShareAPI.getSmartEnableFlag()) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (this.f120569d == null) {
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        try {
            context = ContextUtil.getContext();
            appkey = UMUtils.getAppkey(context);
            iMax = Math.max(this.f120569d.optInt(C30869a.f118771v, 300), 100);
            iOptInt = this.f120569d.optInt("action", 1);
        } catch (Throwable unused) {
        }
        if (iOptInt != 1 && iOptInt != 2) {
            NBSRunnableInstrumentation.sufRunMethod(this);
        } else {
            C31345l.m127014a(new Runnable() { // from class: com.umeng.socialize.a.i.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    TreeSet treeSet;
                    ByteArrayOutputStream byteArrayOutputStream;
                    JSONObject jSONObject;
                    Object objM127021a;
                    int i11;
                    Class cls;
                    String str;
                    String str2;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    ByteArrayOutputStream byteArrayOutputStream2 = null;
                    try {
                        treeSet = new TreeSet();
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = {18, -119, 31, 22, 8, 45, 8, 26, 5, 10, 98, 78, -51, InterfaceC3877j.a.f7824c0, FileViewProvider.FCP.FCPTAG_FILE_ID, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 17, 108, InterfaceC3877j.a.f7819a, -104, 95, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7864w0, Base64.f133528k, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, InterfaceC3877j.a.f7821b, -20, 110, -108, SecureStorageProvider.INS_CREATE_SS_ENTRY, SecureStorageProvider.INS_DELETE_SS_ENTRY, 88, -5, 69, -26, InterfaceC3877j.a.f7864w0, ISO7816.INS_UPDATE_RECORD_DC, 5, -77, ISO7816.INS_WRITE_RECORD, 29, 24, -115, FileViewProvider.FCP.FCPTAG_LCS, -9, -108, -86, InterfaceC3877j.a.f7814V, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 115, -123, 93, 53, 118, InterfaceC3877j.a.f7832g0, 48, -101, InterfaceC3877j.a.f7853r, -59, -99, ISO7816.INS_CHANGE_REF_DATA, 69, -104, 51, -126, 8, -18, ASN1.TAG_ApplIdentifier, -115, InterfaceC3877j.a.f7822b0, 84, -49, InterfaceC3877j.a.f7838j0, 66, 49, 93, -22, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, ISO7816.INS_WRITE_BINARY_D1, -59, -86, 14, -12, -100, -12, 53, 85, 37, InterfaceC3877j.a.f7869z, ISO7816.INS_APPEND_RECORD, 31, ISO7816.INS_RESET_RETRY_CTR, InterfaceC3877j.a.f7853r, ISO7816.SW1_63, -108, -92, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, SecureStorageProvider.INS_CREATE_SS_ENTRY, 87, ISO7816.INS_ENVELOPE_C3, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7870z0, -98, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7808P, 77, 113, InterfaceC3877j.a.f7808P, 101, ASN1.TAG_ApplPath, 57, InterfaceC3877j.a.f7793C, -86, 28, InterfaceC3877j.a.f7789A, 88, 35, FileViewProvider.FCP.FCPTAG_LCS, -22, InterfaceC3877j.a.f7789A, -29, -103, -86, -25, 19, -78, 62, 28, -100, InterfaceC3877j.a.f7799G, 1, 35, InterfaceC3877j.a.f7799G, 58, -100, 29, 5, -10, ISO7816.INS_SEARCH_BINARY_A1, 20, 98, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7813U, ISO7816.SW1_63, -100, 8, -126, -10, ASN1.TAG_ApplIdentifier, -31, ISO7816.INS_UPDATE_BINARY_D6, -114, 12, 27, -102, 114, -107, ISO7816.INS_UPDATE_RECORD_DD, 82, 21, ASN1.TAG_ApplTemplate, -9, 39, -20, InterfaceC3877j.a.f7870z0, ISO7816.INS_PUT_DATA_DB, InterfaceC3877j.a.f7799G, -78, InterfaceC3877j.a.f7841l, 13, 3, 21, 21, 12, 40, 14, 29};
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, InterfaceC32369r.f125201f1, InterfaceC32369r.f125222m1);
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, InterfaceC32369r.f125201f1);
                            C31344k.m127010a(bArrCopyOf, bArrCopyOfRange);
                            C31347n.m127028b(bArrCopyOf, byteArrayOutputStream3);
                            jSONObject = new JSONObject(byteArrayOutputStream3.toString());
                            objM127021a = C31346m.m127021a(jSONObject.optString("c"), jSONObject.optString("p"), null, context, null);
                            i11 = iOptInt;
                            cls = Integer.TYPE;
                            byteArrayOutputStream = byteArrayOutputStream3;
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream3;
                        }
                        try {
                            if (1 == i11) {
                                String strOptString = jSONObject.optString("i");
                                str = C30869a.f118770u;
                                str2 = "2G/3G";
                                Object objM127021a2 = C31346m.m127021a(jSONObject.optString(NBSSpanMetricUnit.Minute), jSONObject.optString("q"), new Class[]{C31346m.m127019a(jSONObject.optString("i")), cls}, objM127021a, new Object[]{C31346m.m127022a(strOptString, (Class<?>[]) new Class[]{String.class}, new Object[]{jSONObject.optString("a")}), 0});
                                if (objM127021a2 instanceof List) {
                                    Field fieldM127025a = C31346m.m127025a(jSONObject.optString("r"), jSONObject.optString("s"));
                                    Field fieldM127025a2 = C31346m.m127025a(jSONObject.optString("t"), jSONObject.optString(C16774n.f59671j));
                                    Iterator it = ((List) objM127021a2).iterator();
                                    while (it.hasNext()) {
                                        Object objM127023a = C31346m.m127023a(fieldM127025a2, C31346m.m127023a(fieldM127025a, it.next()));
                                        if (objM127023a != null) {
                                            treeSet.add((String) objM127023a);
                                        }
                                    }
                                }
                            } else {
                                str = C30869a.f118770u;
                                str2 = "2G/3G";
                                Object objM127021a3 = C31346m.m127021a(jSONObject.optString(NBSSpanMetricUnit.Minute), jSONObject.optString(C30777bt.f117964aN), new Class[]{cls}, objM127021a, new Object[]{0});
                                if (objM127021a3 instanceof List) {
                                    Field fieldM127025a3 = C31346m.m127025a(jSONObject.optString("v"), jSONObject.optString(C16774n.f59671j));
                                    Iterator it2 = ((List) objM127021a3).iterator();
                                    while (it2.hasNext()) {
                                        Object objM127023a2 = C31346m.m127023a(fieldM127025a3, it2.next());
                                        if (objM127023a2 != null) {
                                            treeSet.add((String) objM127023a2);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream2 = byteArrayOutputStream;
                            try {
                                C31348o.m127039d(RunnableC31342i.f120568c, th.getMessage());
                                C31336c.m126972a(byteArrayOutputStream2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th4) {
                                C31336c.m126972a(byteArrayOutputStream2);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th4;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    if (treeSet.isEmpty()) {
                        C31336c.m126972a(byteArrayOutputStream);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    if (objM127021a == null) {
                        C31336c.m126972a(byteArrayOutputStream);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it3 = treeSet.iterator();
                    int i12 = 0;
                    while (it3.hasNext()) {
                        Object objM126970a = C31336c.m126970a(objM127021a, (String) it3.next(), 0);
                        if (objM126970a != null) {
                            C31340g c31340g = new C31340g(objM127021a, objM126970a);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("a", c31340g.f120553b);
                            jSONObject2.put("p", c31340g.f120552a);
                            jSONObject2.put("v", c31340g.f120554c);
                            jSONObject2.put("t", c31340g.f120556e);
                            jSONObject2.put(C30777bt.f117964aN, c31340g.f120555d);
                            jSONArray.put(jSONObject2);
                            i12++;
                            if (jSONArray.length() == iMax) {
                                arrayList.add(jSONArray);
                                jSONArray = new JSONArray();
                            }
                        }
                    }
                    if (jSONArray.length() > 0) {
                        arrayList.add(jSONArray);
                    }
                    if (arrayList.isEmpty()) {
                        C31336c.m126972a(byteArrayOutputStream);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(C30777bt.f117988al, UMUtils.getZid(context));
                    jSONObject3.put("appkey", appkey);
                    jSONObject3.put("umid", UMUtils.getUMId(context));
                    jSONObject3.put("v", "3.1");
                    jSONObject3.put("sdk_v", "7.3.7");
                    jSONObject3.put("os_v", Build.VERSION.RELEASE);
                    jSONObject3.put("brand", C31336c.m126971a());
                    jSONObject3.put(Constants.KEY_MODEL, C31336c.m126974b());
                    Object string = UUID.randomUUID().toString();
                    jSONObject3.put("uuid", string);
                    jSONObject3.put("smart_id", string);
                    jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SRC, "risk");
                    jSONObject3.put("imei", DeviceConfig.getImeiNew(context));
                    try {
                        jSONObject3.put(C41468i.f150785a, DeviceConfig.getOaid(context));
                    } catch (Throwable unused2) {
                    }
                    try {
                        jSONObject3.put("idfa", DeviceConfig.getIdfa(context));
                    } catch (Throwable unused3) {
                    }
                    jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(context));
                    jSONObject3.put("pkg", context.getPackageName());
                    jSONObject3.put("app_v", UMUtils.getAppVersionName(context));
                    jSONObject3.put("board", C31336c.m126976c());
                    try {
                        Locale locale = UMUtils.getLocale(context);
                        if (locale != null) {
                            jSONObject3.put("os_lang", locale.getLanguage());
                        }
                    } catch (Throwable unused4) {
                    }
                    jSONObject3.put("c_ts", System.currentTimeMillis());
                    jSONObject3.put("total", i12);
                    try {
                        jSONObject3.put("os_i", Build.VERSION.SDK_INT);
                        jSONObject3.put("os_t", context.getApplicationInfo().targetSdkVersion);
                        jSONObject3.put("grant", C31336c.m126975b(context) ? 1 : 0);
                    } catch (Throwable unused5) {
                    }
                    try {
                        jSONObject3.put("os", "Android");
                        Object[] networkAccessMode = DeviceConfig.getNetworkAccessMode(context);
                        if ("Wi-Fi".equals(networkAccessMode[0])) {
                            jSONObject3.put(C30777bt.f117940Q, "wifi");
                        } else {
                            String str3 = str2;
                            if (str3.equals(networkAccessMode[0])) {
                                jSONObject3.put(C30777bt.f117940Q, str3);
                            } else {
                                jSONObject3.put(C30777bt.f117940Q, "unknown");
                            }
                        }
                        if (!"".equals(networkAccessMode[1])) {
                            jSONObject3.put("sub_access", networkAccessMode[1]);
                        }
                        jSONObject3.put("display_name", DeviceConfig.getAppName(context));
                    } catch (Throwable unused6) {
                    }
                    try {
                        String str4 = str;
                        String[] strArrSplit = RunnableC31342i.this.f120569d.optString(str4).split(",");
                        JSONArray jSONArray2 = new JSONArray();
                        for (String str5 : strArrSplit) {
                            jSONArray2.put(str5);
                        }
                        jSONObject3.put(str4, jSONArray2);
                        jSONObject3.put(C30869a.f118767r, RunnableC31342i.this.f120569d.optString(C30869a.f118767r));
                        jSONObject3.put(C30869a.f118768s, RunnableC31342i.this.f120569d.optString(C30869a.f118768s));
                        String strOptString2 = RunnableC31342i.this.f120569d.optString("actionName");
                        String strOptString3 = RunnableC31342i.this.f120569d.optString(C30869a.f118769t);
                        if (!TextUtils.isEmpty(strOptString3)) {
                            JSONArray jSONArray3 = new JSONArray(strOptString3);
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(strOptString2, jSONArray3);
                            jSONObject3.put(C30869a.f118769t, jSONObject4);
                        }
                    } catch (Throwable unused7) {
                    }
                    int size = arrayList.size();
                    Iterator it4 = arrayList.iterator();
                    int i13 = 0;
                    while (it4.hasNext()) {
                        JSONArray jSONArray4 = (JSONArray) it4.next();
                        i13++;
                        jSONObject3.put(C30869a.f118771v, i13);
                        jSONObject3.put("batch_num", size);
                        jSONObject3.put("batch_pkg_num", jSONArray4.length());
                        jSONObject3.put("apl", jSONArray4);
                        try {
                            C31337d.m126979a(jSONObject3, C31334a.f120530c, appkey);
                        } catch (Exception e11) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw e11;
                        }
                    }
                    C31336c.m126972a(byteArrayOutputStream);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }, 0L, TimeUnit.SECONDS);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }
}
