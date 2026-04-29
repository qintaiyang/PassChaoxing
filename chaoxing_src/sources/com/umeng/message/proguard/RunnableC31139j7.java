package com.umeng.message.proguard;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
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
import com.umeng.message.common.UPLog;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.umeng.socialize.p459a.C31334a;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.p721io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;
import p1096xr.C41468i;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31139j7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120009a;

    /* renamed from: b */
    public final /* synthetic */ int f120010b;

    /* renamed from: c */
    public final /* synthetic */ int f120011c;

    /* renamed from: d */
    public final /* synthetic */ String f120012d;

    /* renamed from: e */
    public final /* synthetic */ long f120013e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31139j7(Application application, int i11, int i12, String str, long j11) {
        this.f120009a = application;
        this.f120010b = i11;
        this.f120011c = i12;
        this.f120012d = str;
        this.f120013e = j11;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d7 A[Catch: all -> 0x0115, TryCatch #10 {all -> 0x0115, blocks: (B:14:0x007f, B:22:0x00b0, B:24:0x00d7, B:25:0x00fb, B:27:0x0101, B:29:0x010f, B:47:0x016c, B:54:0x0182, B:55:0x0191, B:57:0x0197, B:63:0x01af, B:65:0x01df, B:66:0x01e8, B:68:0x01ee, B:69:0x01f1, B:73:0x01fe, B:76:0x0225, B:78:0x0254, B:79:0x0258, B:82:0x0292, B:84:0x02c1, B:85:0x02c5, B:89:0x02dc, B:91:0x0313, B:93:0x031b, B:94:0x0333, B:97:0x033d, B:98:0x0340, B:20:0x0092, B:39:0x0125, B:41:0x0144, B:42:0x0156, B:44:0x015c, B:46:0x0166, B:17:0x0088), top: B:136:0x0067, inners: #6, #9 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ByteArrayOutputStream byteArrayOutputStream;
        TreeSet treeSet;
        ByteArrayOutputStream byteArrayOutputStream2;
        ByteArrayOutputStream byteArrayOutputStream3;
        JSONObject jSONObject;
        Object objM126803a;
        int i11;
        Class cls;
        Class<?>[] clsArr;
        Object objNewInstance;
        Object objM126803a2;
        PackageInfo packageInfo;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            treeSet = new TreeSet();
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byte[] bArr = {18, -119, 31, 22, 8, 45, 8, 26, 5, 10, 98, 78, -51, InterfaceC3877j.a.f7824c0, FileViewProvider.FCP.FCPTAG_FILE_ID, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 17, 108, InterfaceC3877j.a.f7819a, -104, 95, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7864w0, Base64.f133528k, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, InterfaceC3877j.a.f7821b, -20, 110, -108, SecureStorageProvider.INS_CREATE_SS_ENTRY, SecureStorageProvider.INS_DELETE_SS_ENTRY, 88, -5, 69, -26, InterfaceC3877j.a.f7864w0, ISO7816.INS_UPDATE_RECORD_DC, 5, -77, ISO7816.INS_WRITE_RECORD, 29, 24, -115, FileViewProvider.FCP.FCPTAG_LCS, -9, -108, -86, InterfaceC3877j.a.f7814V, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 115, -123, 93, 53, 118, InterfaceC3877j.a.f7832g0, 48, -101, InterfaceC3877j.a.f7853r, -59, -99, ISO7816.INS_CHANGE_REF_DATA, 69, -104, 51, -126, 8, -18, ASN1.TAG_ApplIdentifier, -115, InterfaceC3877j.a.f7822b0, 84, -49, InterfaceC3877j.a.f7838j0, 66, 49, 93, -22, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, ISO7816.INS_WRITE_BINARY_D1, -59, -86, 14, -12, -100, -12, 53, 85, 37, InterfaceC3877j.a.f7869z, ISO7816.INS_APPEND_RECORD, 31, ISO7816.INS_RESET_RETRY_CTR, InterfaceC3877j.a.f7853r, ISO7816.SW1_63, -108, -92, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, SecureStorageProvider.INS_CREATE_SS_ENTRY, 87, ISO7816.INS_ENVELOPE_C3, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7870z0, -98, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7808P, 77, 113, InterfaceC3877j.a.f7808P, 101, ASN1.TAG_ApplPath, 57, InterfaceC3877j.a.f7793C, -86, 28, InterfaceC3877j.a.f7789A, 88, 35, FileViewProvider.FCP.FCPTAG_LCS, -22, InterfaceC3877j.a.f7789A, -29, -103, -86, -25, 19, -78, 62, 28, -100, InterfaceC3877j.a.f7799G, 1, 35, InterfaceC3877j.a.f7799G, 58, -100, 29, 5, -10, ISO7816.INS_SEARCH_BINARY_A1, 20, 98, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7813U, ISO7816.SW1_63, -100, 8, -126, -10, ASN1.TAG_ApplIdentifier, -31, ISO7816.INS_UPDATE_BINARY_D6, -114, 12, 27, -102, 114, -107, ISO7816.INS_UPDATE_RECORD_DD, 82, 21, ASN1.TAG_ApplTemplate, -9, 39, -20, InterfaceC3877j.a.f7870z0, ISO7816.INS_PUT_DATA_DB, InterfaceC3877j.a.f7799G, -78, InterfaceC3877j.a.f7841l, 13, 3, 21, 21, 12, 40, 14, 29};
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, InterfaceC32369r.f125201f1, InterfaceC32369r.f125222m1);
                byte[] bArrCopyOf = Arrays.copyOf(bArr, InterfaceC32369r.f125201f1);
                AbstractC31156l2.m126769a(bArrCopyOf, bArrCopyOfRange);
                AbstractC31258u5.m126840b(bArrCopyOf, byteArrayOutputStream2);
                jSONObject = new JSONObject(byteArrayOutputStream2.toString());
                objM126803a = AbstractC31218q9.m126803a(jSONObject.optString("c"), jSONObject.optString("p"), null, this.f120009a, null);
                i11 = this.f120010b;
                cls = Integer.TYPE;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream3 = byteArrayOutputStream2;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = byteArrayOutputStream3;
            try {
                UPLog.m126626e("App", th.getMessage());
                AbstractC31273v9.m126865a(byteArrayOutputStream);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th5) {
                AbstractC31273v9.m126865a(byteArrayOutputStream);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th5;
            }
        }
        if (1 == i11) {
            try {
                String strOptString = jSONObject.optString("i");
                try {
                    clsArr = new Class[]{String.class};
                    byteArrayOutputStream3 = byteArrayOutputStream2;
                } catch (Throwable th6) {
                    th = th6;
                    byteArrayOutputStream3 = byteArrayOutputStream2;
                }
                try {
                    Object[] objArr = {jSONObject.optString("a")};
                    Class clsM126802a = AbstractC31218q9.m126802a(strOptString);
                    if (clsM126802a != null) {
                        try {
                            objNewInstance = clsM126802a.getConstructor(clsArr).newInstance(objArr);
                        } catch (Throwable th7) {
                            UPLog.m126629w("Reflect", "newInstance failed, cls:", strOptString, "msg:", th7.getMessage());
                        }
                        objM126803a2 = AbstractC31218q9.m126803a(jSONObject.optString(NBSSpanMetricUnit.Minute), jSONObject.optString("q"), new Class[]{AbstractC31218q9.m126802a(jSONObject.optString("i")), cls}, objM126803a, new Object[]{objNewInstance, 0});
                        if (objM126803a2 instanceof List) {
                            Field fieldM126805a = AbstractC31218q9.m126805a(jSONObject.optString("r"), jSONObject.optString("s"));
                            Field fieldM126805a2 = AbstractC31218q9.m126805a(jSONObject.optString("t"), jSONObject.optString(C16774n.f59671j));
                            Iterator it = ((List) objM126803a2).iterator();
                            while (it.hasNext()) {
                                Object objM126804a = AbstractC31218q9.m126804a(fieldM126805a2, AbstractC31218q9.m126804a(fieldM126805a, it.next()));
                                if (objM126804a != null) {
                                    treeSet.add((String) objM126804a);
                                }
                            }
                        }
                    } else {
                        objNewInstance = null;
                        objM126803a2 = AbstractC31218q9.m126803a(jSONObject.optString(NBSSpanMetricUnit.Minute), jSONObject.optString("q"), new Class[]{AbstractC31218q9.m126802a(jSONObject.optString("i")), cls}, objM126803a, new Object[]{objNewInstance, 0});
                        if (objM126803a2 instanceof List) {
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    byteArrayOutputStream = byteArrayOutputStream3;
                    UPLog.m126626e("App", th.getMessage());
                    AbstractC31273v9.m126865a(byteArrayOutputStream);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            } catch (Throwable th9) {
                th = th9;
                byteArrayOutputStream3 = byteArrayOutputStream2;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
        byteArrayOutputStream3 = byteArrayOutputStream2;
        Object objM126803a3 = AbstractC31218q9.m126803a(jSONObject.optString(NBSSpanMetricUnit.Minute), jSONObject.optString(C30777bt.f117964aN), new Class[]{cls}, objM126803a, new Object[]{0});
        if (objM126803a3 instanceof List) {
            Field fieldM126805a3 = AbstractC31218q9.m126805a(jSONObject.optString("v"), jSONObject.optString(C16774n.f59671j));
            Iterator it2 = ((List) objM126803a3).iterator();
            while (it2.hasNext()) {
                Object objM126804a2 = AbstractC31218q9.m126804a(fieldM126805a3, it2.next());
                if (objM126804a2 != null) {
                    treeSet.add((String) objM126804a2);
                }
            }
        }
        if (treeSet.isEmpty()) {
            AbstractC31273v9.m126865a(byteArrayOutputStream3);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (objM126803a == null) {
            AbstractC31273v9.m126865a(byteArrayOutputStream3);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        Iterator it3 = treeSet.iterator();
        int i12 = 0;
        while (it3.hasNext()) {
            String str = (String) it3.next();
            AtomicInteger atomicInteger = AbstractC31273v9.f120306a;
            try {
                packageInfo = ((PackageManager) objM126803a).getPackageInfo(str, 0);
            } catch (Throwable unused) {
                packageInfo = null;
            }
            if (packageInfo != null) {
                C31138j6 c31138j6 = new C31138j6(objM126803a, packageInfo);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("a", c31138j6.f120005b);
                jSONObject2.put("p", c31138j6.f120004a);
                jSONObject2.put("v", c31138j6.f120006c);
                jSONObject2.put("t", c31138j6.f120008e);
                jSONObject2.put(C30777bt.f117964aN, c31138j6.f120007d);
                jSONArray.put(jSONObject2);
                i12++;
                if (jSONArray.length() == this.f120011c) {
                    arrayList.add(jSONArray);
                    jSONArray = new JSONArray();
                }
            }
        }
        if (jSONArray.length() > 0) {
            arrayList.add(jSONArray);
        }
        if (arrayList.isEmpty()) {
            AbstractC31273v9.m126865a(byteArrayOutputStream3);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(C30777bt.f117988al, UMUtils.getZid(this.f120009a));
        jSONObject3.put("appkey", this.f120012d);
        String uMId = UMUtils.getUMId(this.f120009a);
        if (uMId == null) {
            uMId = "";
        }
        jSONObject3.put("umid", uMId);
        jSONObject3.put("v", "2.1");
        jSONObject3.put("sdk_v", "6.7.5");
        jSONObject3.put("os_v", Build.VERSION.RELEASE);
        jSONObject3.put("brand", AbstractC31268v4.m126847a());
        if (TextUtils.isEmpty(AbstractC31268v4.f120300b)) {
            AbstractC31268v4.f120300b = Build.MODEL;
        }
        jSONObject3.put(Constants.KEY_MODEL, AbstractC31268v4.f120300b);
        jSONObject3.put("smart_id", this.f120013e);
        jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SRC, "push");
        jSONObject3.put("imei", DeviceConfig.getImeiNew(this.f120009a));
        try {
            jSONObject3.put(C41468i.f150785a, DeviceConfig.getOaid(this.f120009a));
        } catch (Throwable unused2) {
        }
        try {
            jSONObject3.put("idfa", DeviceConfig.getIdfa(this.f120009a));
        } catch (Throwable unused3) {
        }
        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(this.f120009a));
        jSONObject3.put("pkg", this.f120009a.getPackageName());
        jSONObject3.put("app_v", UMUtils.getAppVersionName(this.f120009a));
        if (TextUtils.isEmpty(AbstractC31268v4.f120302d)) {
            AbstractC31268v4.f120302d = Build.BOARD;
        }
        jSONObject3.put("board", AbstractC31268v4.f120302d);
        try {
            Locale locale = UMUtils.getLocale(this.f120009a);
            if (locale != null) {
                jSONObject3.put("os_lang", locale.getLanguage());
            }
        } catch (Throwable unused4) {
        }
        jSONObject3.put("c_ts", System.currentTimeMillis());
        jSONObject3.put("total", i12);
        try {
            jSONObject3.put("os_i", Build.VERSION.SDK_INT);
            jSONObject3.put("os_t", this.f120009a.getApplicationInfo().targetSdkVersion);
            Context context = this.f120009a;
            AtomicInteger atomicInteger2 = AbstractC31273v9.f120306a;
            jSONObject3.put("grant", UMUtils.checkPermission(context, "android.permission.QUERY_ALL_PACKAGES") ? 1 : 0);
        } catch (Throwable unused5) {
        }
        int size = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            i13++;
            jSONObject3.put(C30869a.f118771v, i13);
            jSONObject3.put("data", (JSONArray) obj);
            try {
                AbstractC31298y1.m126897b(jSONObject3, C31334a.f120529b, this.f120012d);
            } catch (Exception e11) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e11;
            }
        }
        AbstractC31273v9.m126865a(byteArrayOutputStream3);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
