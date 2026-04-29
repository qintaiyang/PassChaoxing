package com.umeng.message.proguard;

import android.app.Application;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import org.apache.http.HttpHeaders;
import org.json.JSONArray;
import org.json.JSONObject;
import p1096xr.C41468i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31132j0 {

    /* renamed from: a */
    public static volatile C31132j0 f119988a;

    /* renamed from: a */
    public static C31132j0 m126755a() {
        if (f119988a == null) {
            synchronized (C31132j0.class) {
                try {
                    if (f119988a == null) {
                        f119988a = new C31132j0();
                    }
                } finally {
                }
            }
        }
        return f119988a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x029a A[LOOP:0: B:8:0x0028->B:101:0x029a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a4 A[EDGE_INSN: B:135:0x02a4->B:102:0x02a4 BREAK  A[LOOP:0: B:8:0x0028->B:101:0x029a], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m126756a(C31119h9 c31119h9) {
        String str;
        String str2;
        char c11;
        boolean zOptBoolean;
        HttpURLConnection httpURLConnection;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        JSONArray jSONArray;
        String str3 = " consume:";
        String str4 = "Net";
        JSONArray jSONArrayOptJSONArray = c31119h9.f119945b.optJSONArray("pck");
        boolean z11 = true;
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return true;
        }
        int length = jSONArrayOptJSONArray.length();
        int i11 = 0;
        boolean z12 = true;
        int i12 = 0;
        while (i12 < length) {
            String strOptString = jSONArrayOptJSONArray.optString(i12);
            if (strOptString == null || strOptString.length() <= 0) {
                str = str3;
                str2 = str4;
            } else if (TextUtils.isEmpty(strOptString)) {
                str = str3;
                str2 = str4;
                z12 = true;
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String host = "unknown";
                try {
                    URL url = new URL(strOptString);
                    host = url.getHost();
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                    httpURLConnection2.setRequestMethod("POST");
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(10000);
                    httpURLConnection2.setRequestProperty("Content-Type", "application/json; utf-8");
                    httpURLConnection2.setRequestProperty(HttpHeaders.ACCEPT, "application/json");
                    httpURLConnection2.setDoOutput(z11);
                    JSONObject jSONObject = new JSONObject();
                    Application applicationM126817a = AbstractC31236s5.m126817a();
                    try {
                        jSONObject.put(C41468i.f150785a, DeviceConfig.getOaid(applicationM126817a));
                        jSONObject.put("idfa", DeviceConfig.getIdfa(applicationM126817a));
                    } catch (Throwable unused) {
                    }
                    String imeiNew = DeviceConfig.getImeiNew(applicationM126817a);
                    jSONObject.put(Constants.EXTRA_KEY_IMEI_MD5, TextUtils.isEmpty(imeiNew) ? null : UMUtils.MD5(imeiNew));
                    jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_ANDROID_ID, DeviceConfig.getAndroidId(applicationM126817a));
                    jSONObject.put(RemoteMessageConst.DEVICE_TOKEN, UMUtils.getDeviceToken(applicationM126817a));
                    jSONObject.put(C30777bt.f117988al, UMUtils.getZid(applicationM126817a));
                    String string = jSONObject.toString();
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    try {
                        outputStream.write(string.getBytes("utf-8"));
                        AbstractC31194o7.m126793a(outputStream);
                        int responseCode = httpURLConnection2.getResponseCode();
                        if (responseCode == 200) {
                            InputStream inputStream = httpURLConnection2.getInputStream();
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                bArr = new byte[512];
                            } catch (Throwable th2) {
                                th = th2;
                                str = str3;
                                str2 = str4;
                                c11 = 0;
                                zOptBoolean = true;
                            }
                            while (true) {
                                int i13 = inputStream.read(bArr);
                                httpURLConnection = httpURLConnection2;
                                if (i13 == -1) {
                                    break;
                                }
                                try {
                                    byteArrayOutputStream.write(bArr, i11, i13);
                                    httpURLConnection2 = httpURLConnection;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str = str3;
                                    str2 = str4;
                                    zOptBoolean = true;
                                }
                                c11 = 0;
                                AbstractC31194o7.m126793a(inputStream);
                                throw th;
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            AbstractC31194o7.m126793a(byteArrayOutputStream);
                            String str5 = new String(byteArray);
                            Object[] objArr = new Object[4];
                            objArr[i11] = "pre check host:";
                            objArr[1] = host;
                            objArr[2] = " resp:\n";
                            objArr[3] = str5;
                            C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a(str4), AbstractC31242t0.m126822a(objArr));
                            JSONObject jSONObjectOptJSONObject = new JSONObject(str5).optJSONObject("data");
                            if (jSONObjectOptJSONObject != null) {
                                zOptBoolean = jSONObjectOptJSONObject.optBoolean("allow", true);
                                try {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("activity_deny");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        int length2 = jSONArrayOptJSONArray2.length();
                                        ArrayList arrayList = new ArrayList(length2);
                                        c11 = 0;
                                        while (i11 < length2) {
                                            try {
                                                String strOptString2 = jSONArrayOptJSONArray2.optString(i11);
                                                if (TextUtils.isEmpty(strOptString2)) {
                                                    jSONArray = jSONArrayOptJSONArray2;
                                                } else {
                                                    jSONArray = jSONArrayOptJSONArray2;
                                                    try {
                                                        arrayList.add(Class.forName(strOptString2));
                                                    } catch (Throwable unused2) {
                                                        str = str3;
                                                        try {
                                                            str2 = str4;
                                                            try {
                                                                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a(str4), AbstractC31242t0.m126822a("pre check activity not found: ", strOptString2));
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            str2 = str4;
                                                            AbstractC31194o7.m126793a(inputStream);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                str = str3;
                                                str2 = str4;
                                                i11++;
                                                jSONArrayOptJSONArray2 = jSONArray;
                                                str3 = str;
                                                str4 = str2;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                str = str3;
                                            }
                                        }
                                        str = str3;
                                        str2 = str4;
                                        AbstractC31244t2.m126824a(arrayList);
                                    } else {
                                        str = str3;
                                        str2 = str4;
                                        c11 = 0;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    str = str3;
                                    str2 = str4;
                                }
                            } else {
                                str = str3;
                                str2 = str4;
                                c11 = 0;
                                zOptBoolean = true;
                            }
                            try {
                                AbstractC31194o7.m126793a(inputStream);
                            } catch (Throwable th8) {
                                th = th8;
                                String message = th.getMessage();
                                Long lValueOf = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                                Object[] objArr2 = new Object[5];
                                objArr2[c11] = "pre check host:" + host;
                                objArr2[1] = " error:";
                                objArr2[2] = message;
                                objArr2[3] = str;
                                objArr2[4] = lValueOf;
                                C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr2));
                                z12 = zOptBoolean;
                                if (z12) {
                                }
                            }
                        } else {
                            httpURLConnection = httpURLConnection2;
                            str = str3;
                            str2 = str4;
                            c11 = 0;
                            zOptBoolean = true;
                        }
                        try {
                            httpURLConnection.disconnect();
                        } catch (Throwable unused3) {
                        }
                        Integer numValueOf = Integer.valueOf(responseCode);
                        Long lValueOf2 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        Object[] objArr3 = new Object[5];
                        objArr3[c11] = "pre check host:" + host;
                        objArr3[1] = " code:";
                        objArr3[2] = numValueOf;
                        objArr3[3] = str;
                        objArr3[4] = lValueOf2;
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr3));
                    } catch (Throwable th9) {
                        str = str3;
                        str2 = str4;
                        c11 = 0;
                        try {
                            AbstractC31194o7.m126793a(outputStream);
                            throw th9;
                        } catch (Throwable th10) {
                            th = th10;
                            zOptBoolean = true;
                            String message2 = th.getMessage();
                            Long lValueOf3 = Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime);
                            Object[] objArr22 = new Object[5];
                            objArr22[c11] = "pre check host:" + host;
                            objArr22[1] = " error:";
                            objArr22[2] = message2;
                            objArr22[3] = str;
                            objArr22[4] = lValueOf3;
                            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a(str2), AbstractC31242t0.m126822a(objArr22));
                            z12 = zOptBoolean;
                            if (z12) {
                            }
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                    str = str3;
                    str2 = str4;
                    c11 = 0;
                }
                z12 = zOptBoolean;
                if (z12) {
                    break;
                }
                i12++;
                str3 = str;
                str4 = str2;
                z11 = true;
                i11 = 0;
            }
            if (z12) {
            }
        }
        return z12;
    }
}
