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
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.p721io.encoding.Base64;
import org.json.JSONArray;
import org.json.JSONObject;
import p1096xr.C41468i;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC31141j9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Context f120014a;

    /* renamed from: b */
    public final /* synthetic */ int f120015b;

    /* renamed from: c */
    public final /* synthetic */ int f120016c;

    /* renamed from: d */
    public final /* synthetic */ String f120017d;

    /* renamed from: e */
    public final /* synthetic */ RunnableC31143k0 f120018e;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC31141j9(RunnableC31143k0 runnableC31143k0, Application application, int i11, int i12, String str) {
        this.f120018e = runnableC31143k0;
        this.f120014a = application;
        this.f120015b = i11;
        this.f120016c = i12;
        this.f120017d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00f0 A[Catch: all -> 0x012e, TryCatch #12 {all -> 0x012e, blocks: (B:8:0x0080, B:16:0x00c7, B:18:0x00f0, B:19:0x0114, B:21:0x011a, B:23:0x0128, B:34:0x0176, B:41:0x018c, B:42:0x019b, B:44:0x01a1, B:50:0x01b9, B:52:0x01e9, B:53:0x01f2, B:55:0x01f8, B:56:0x01fb, B:60:0x0208, B:62:0x0259, B:63:0x025d, B:66:0x02a3, B:68:0x02d2, B:69:0x02d6, B:73:0x02ed, B:94:0x03eb, B:96:0x03f3, B:97:0x040b, B:100:0x0415, B:101:0x0418, B:14:0x00a7, B:26:0x0131, B:28:0x014e, B:29:0x0160, B:31:0x0166, B:33:0x0170, B:11:0x009d), top: B:145:0x007e, inners: #5, #8 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ByteArrayOutputStream byteArrayOutputStream;
        TreeSet treeSet;
        ByteArrayOutputStream byteArrayOutputStream2;
        JSONObject jSONObject;
        Object objM126803a;
        int i11;
        Class cls;
        String str;
        String str2;
        PackageInfo packageInfo;
        Object objNewInstance;
        Object objM126803a2;
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            treeSet = new TreeSet();
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            try {
                byte[] bArr = {18, -119, 31, 22, 8, 45, 8, 26, 5, 10, 98, 78, -51, InterfaceC3877j.a.f7824c0, FileViewProvider.FCP.FCPTAG_FILE_ID, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 17, 108, InterfaceC3877j.a.f7819a, -104, 95, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, InterfaceC3877j.a.f7864w0, Base64.f133528k, -52, -77, 8, 107, -4, 56, 82, -49, -119, -18, InterfaceC3877j.a.f7821b, -20, 110, -108, SecureStorageProvider.INS_CREATE_SS_ENTRY, SecureStorageProvider.INS_DELETE_SS_ENTRY, 88, -5, 69, -26, InterfaceC3877j.a.f7864w0, ISO7816.INS_UPDATE_RECORD_DC, 5, -77, ISO7816.INS_WRITE_RECORD, 29, 24, -115, FileViewProvider.FCP.FCPTAG_LCS, -9, -108, -86, InterfaceC3877j.a.f7814V, ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT, 115, -123, 93, 53, 118, InterfaceC3877j.a.f7832g0, 48, -101, InterfaceC3877j.a.f7853r, -59, -99, ISO7816.INS_CHANGE_REF_DATA, 69, -104, 51, -126, 8, -18, ASN1.TAG_ApplIdentifier, -115, InterfaceC3877j.a.f7822b0, 84, -49, InterfaceC3877j.a.f7838j0, 66, 49, 93, -22, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, ISO7816.INS_WRITE_BINARY_D1, -59, -86, 14, -12, -100, -12, 53, 85, 37, InterfaceC3877j.a.f7869z, ISO7816.INS_APPEND_RECORD, 31, ISO7816.INS_RESET_RETRY_CTR, InterfaceC3877j.a.f7853r, ISO7816.SW1_63, -108, -92, FileViewProvider.FCP.FCPTAG_TOTAL_FILE_SIZE, SecureStorageProvider.INS_CREATE_SS_ENTRY, 87, ISO7816.INS_ENVELOPE_C3, InterfaceC3877j.a.f7853r, InterfaceC3877j.a.f7839k, InterfaceC3877j.a.f7870z0, -98, SecureStorageProvider.INS_CREATE_SS_ENTRY, InterfaceC3877j.a.f7808P, 77, 113, InterfaceC3877j.a.f7808P, 101, ASN1.TAG_ApplPath, 57, InterfaceC3877j.a.f7793C, -86, 28, InterfaceC3877j.a.f7789A, 88, 35, FileViewProvider.FCP.FCPTAG_LCS, -22, InterfaceC3877j.a.f7789A, -29, -103, -86, -25, 19, -78, 62, 28, -100, InterfaceC3877j.a.f7799G, 1, 35, InterfaceC3877j.a.f7799G, 58, -100, 29, 5, -10, ISO7816.INS_SEARCH_BINARY_A1, 20, 98, InterfaceC3877j.a.f7790A0, InterfaceC3877j.a.f7813U, ISO7816.SW1_63, -100, 8, -126, -10, ASN1.TAG_ApplIdentifier, -31, ISO7816.INS_UPDATE_BINARY_D6, -114, 12, 27, -102, 114, -107, ISO7816.INS_UPDATE_RECORD_DD, 82, 21, ASN1.TAG_ApplTemplate, -9, 39, -20, InterfaceC3877j.a.f7870z0, ISO7816.INS_PUT_DATA_DB, InterfaceC3877j.a.f7799G, -78, InterfaceC3877j.a.f7841l, 13, 3, 21, 21, 12, 40, 14, 29};
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, InterfaceC32369r.f125201f1, InterfaceC32369r.f125222m1);
                byte[] bArrCopyOf = Arrays.copyOf(bArr, InterfaceC32369r.f125201f1);
                AbstractC31156l2.m126769a(bArrCopyOf, bArrCopyOfRange);
                AbstractC31258u5.m126840b(bArrCopyOf, byteArrayOutputStream3);
                jSONObject = new JSONObject(byteArrayOutputStream3.toString());
                objM126803a = AbstractC31218q9.m126803a(jSONObject.optString("c"), jSONObject.optString("p"), null, this.f120014a, null);
                i11 = this.f120015b;
                cls = Integer.TYPE;
                byteArrayOutputStream2 = byteArrayOutputStream3;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream3;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = byteArrayOutputStream2;
            try {
                UPLog.m126626e("App2", th.getMessage());
                AbstractC31273v9.m126865a(byteArrayOutputStream);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th5) {
                AbstractC31273v9.m126865a(byteArrayOutputStream);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th5;
            }
        }
        if (1 == i11) {
            String strOptString = jSONObject.optString("i");
            Class<?>[] clsArr = {String.class};
            String strOptString2 = jSONObject.optString("a");
            str = C30869a.f118770u;
            Object[] objArr = {strOptString2};
            Class clsM126802a = AbstractC31218q9.m126802a(strOptString);
            str2 = "2G/3G";
            if (clsM126802a != null) {
                try {
                    objNewInstance = clsM126802a.getConstructor(clsArr).newInstance(objArr);
                } catch (Throwable th6) {
                    UPLog.m126629w("Reflect", "newInstance failed, cls:", strOptString, "msg:", th6.getMessage());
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
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
        str = C30869a.f118770u;
        str2 = "2G/3G";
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
            AbstractC31273v9.m126865a(byteArrayOutputStream2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        if (objM126803a == null) {
            AbstractC31273v9.m126865a(byteArrayOutputStream2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        Iterator it3 = treeSet.iterator();
        int i12 = 0;
        while (it3.hasNext()) {
            String str3 = (String) it3.next();
            AtomicInteger atomicInteger = AbstractC31273v9.f120306a;
            try {
                packageInfo = ((PackageManager) objM126803a).getPackageInfo(str3, 0);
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
                if (jSONArray.length() == this.f120016c) {
                    arrayList.add(jSONArray);
                    jSONArray = new JSONArray();
                }
            }
        }
        if (jSONArray.length() > 0) {
            arrayList.add(jSONArray);
        }
        if (arrayList.isEmpty()) {
            AbstractC31273v9.m126865a(byteArrayOutputStream2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put(C30777bt.f117988al, UMUtils.getZid(this.f120014a));
        jSONObject3.put("appkey", this.f120017d);
        jSONObject3.put("umid", UMUtils.getUMId(this.f120014a));
        jSONObject3.put("v", "3.1");
        jSONObject3.put("sdk_v", "6.7.5");
        jSONObject3.put("os_v", Build.VERSION.RELEASE);
        jSONObject3.put("brand", AbstractC31268v4.m126847a());
        if (TextUtils.isEmpty(AbstractC31268v4.f120300b)) {
            AbstractC31268v4.f120300b = Build.MODEL;
        }
        jSONObject3.put(Constants.KEY_MODEL, AbstractC31268v4.f120300b);
        Object string = UUID.randomUUID().toString();
        jSONObject3.put("uuid", string);
        jSONObject3.put("smart_id", string);
        jSONObject3.put(MapBundleKey.MapObjKey.OBJ_SRC, "push");
        jSONObject3.put("imei", DeviceConfig.getImeiNew(this.f120014a));
        try {
            jSONObject3.put(C41468i.f150785a, DeviceConfig.getOaid(this.f120014a));
        } catch (Throwable unused2) {
        }
        try {
            jSONObject3.put("idfa", DeviceConfig.getIdfa(this.f120014a));
        } catch (Throwable unused3) {
        }
        jSONObject3.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(this.f120014a));
        jSONObject3.put("pkg", this.f120014a.getPackageName());
        jSONObject3.put("app_v", UMUtils.getAppVersionName(this.f120014a));
        if (TextUtils.isEmpty(AbstractC31268v4.f120302d)) {
            AbstractC31268v4.f120302d = Build.BOARD;
        }
        jSONObject3.put("board", AbstractC31268v4.f120302d);
        try {
            Locale locale = UMUtils.getLocale(this.f120014a);
            if (locale != null) {
                jSONObject3.put("os_lang", locale.getLanguage());
            }
        } catch (Throwable unused4) {
        }
        jSONObject3.put("c_ts", System.currentTimeMillis());
        jSONObject3.put("total", i12);
        try {
            jSONObject3.put("os_i", Build.VERSION.SDK_INT);
            jSONObject3.put("os_t", this.f120014a.getApplicationInfo().targetSdkVersion);
            Context context = this.f120014a;
            AtomicInteger atomicInteger2 = AbstractC31273v9.f120306a;
            jSONObject3.put("grant", UMUtils.checkPermission(context, "android.permission.QUERY_ALL_PACKAGES") ? 1 : 0);
        } catch (Throwable unused5) {
        }
        try {
            jSONObject3.put("os", "Android");
            Object[] networkAccessMode = DeviceConfig.getNetworkAccessMode(this.f120014a);
            if ("Wi-Fi".equals(networkAccessMode[0])) {
                jSONObject3.put(C30777bt.f117940Q, "wifi");
            } else {
                String str4 = str2;
                if (str4.equals(networkAccessMode[0])) {
                    jSONObject3.put(C30777bt.f117940Q, str4);
                } else {
                    jSONObject3.put(C30777bt.f117940Q, "unknown");
                }
            }
            if (!"".equals(networkAccessMode[1])) {
                jSONObject3.put("sub_access", networkAccessMode[1]);
            }
            jSONObject3.put("display_name", DeviceConfig.getAppName(this.f120014a));
        } catch (Throwable unused6) {
        }
        try {
            String str5 = str;
            String[] strArrSplit = this.f120018e.f120020a.optString(str5).split(",");
            JSONArray jSONArray2 = new JSONArray();
            for (String str6 : strArrSplit) {
                jSONArray2.put(str6);
            }
            jSONObject3.put(str5, jSONArray2);
            jSONObject3.put(C30869a.f118767r, this.f120018e.f120020a.optString(C30869a.f118767r));
            jSONObject3.put(C30869a.f118768s, this.f120018e.f120020a.optString(C30869a.f118768s));
            String strOptString3 = this.f120018e.f120020a.optString("actionName");
            String strOptString4 = this.f120018e.f120020a.optString(C30869a.f118769t);
            if (!TextUtils.isEmpty(strOptString4)) {
                JSONArray jSONArray3 = new JSONArray(strOptString4);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(strOptString3, jSONArray3);
                jSONObject3.put(C30869a.f118769t, jSONObject4);
            }
        } catch (Throwable unused7) {
        }
        int size = arrayList.size();
        int i13 = 0;
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            i13++;
            jSONObject3.put(C30869a.f118771v, i13);
            jSONObject3.put("apl", (JSONArray) obj);
            try {
                AbstractC31298y1.m126897b(jSONObject3, C31334a.f120530c, this.f120017d);
            } catch (Exception e11) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw e11;
            }
        }
        AbstractC31273v9.m126865a(byteArrayOutputStream2);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
