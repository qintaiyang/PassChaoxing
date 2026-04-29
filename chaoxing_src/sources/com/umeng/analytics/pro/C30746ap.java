package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.analytics.pro.ap */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30746ap {

    /* renamed from: a */
    private static HostnameVerifier f117774a;

    /* renamed from: a */
    private static HostnameVerifier m125172a() {
        if (f117774a == null) {
            f117774a = new HostnameVerifier() { // from class: com.umeng.analytics.pro.ap.1
                @Override // javax.net.ssl.HostnameVerifier
                public boolean verify(String str, SSLSession sSLSession) {
                    if (!TextUtils.isEmpty(str)) {
                        if ("pre-ucc.umeng.com".equalsIgnoreCase(str) || "ucc.umeng.com".equalsIgnoreCase(str) || "aspect-upush.umeng.com".equalsIgnoreCase(str) || "pre-msg.umengcloud.com".equalsIgnoreCase(str) || "ulogs.umeng.com".equalsIgnoreCase(str) || "preulogs.umeng.com".equalsIgnoreCase(str) || "cnlogs.umeng.com".equalsIgnoreCase(str)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
            };
        }
        return f117774a;
    }

    /* renamed from: a */
    public static byte[] m125175a(String str, String str2) {
        return m125176a(str, str2.getBytes());
    }

    /* renamed from: a */
    public static byte[] m125176a(String str, byte[] bArr) {
        byte[] bArrM125201a = null;
        try {
            HttpsURLConnection httpsURLConnectionM125173a = m125173a(str, SocializeProtocolConstants.PROTOCOL_KEY_AK, C30754ax.m125201a(bArr, UMConfigure.sAppkey.getBytes()));
            if (httpsURLConnectionM125173a != null && httpsURLConnectionM125173a.getResponseCode() == 200) {
                InputStream inputStream = httpsURLConnectionM125173a.getInputStream();
                try {
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    try {
                        String headerField = httpsURLConnectionM125173a.getHeaderField(SocializeProtocolConstants.PROTOCOL_KEY_AK);
                        if (!TextUtils.isEmpty(headerField)) {
                            bArrM125201a = C30754ax.m125201a(streamToByteArray, headerField.getBytes());
                        } else {
                            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "ccg 应答不包含ak!");
                        }
                        HelperUtils.safeClose(inputStream);
                        return bArrM125201a;
                    } catch (Throwable th2) {
                        th = th2;
                        HelperUtils.safeClose(inputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static void m125174a(String str, byte[] bArr, String str2) {
        byte[] bArrM125201a;
        int responseCode;
        HttpsURLConnection httpsURLConnectionM125173a = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                C30754ax.m125200a(bArr, byteArrayOutputStream);
                bArrM125201a = C30754ax.m125201a(byteArrayOutputStream.toByteArray(), UMConfigure.sAppkey.getBytes());
            } catch (Throwable unused) {
                bArrM125201a = null;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "appkey";
            }
            httpsURLConnectionM125173a = m125173a(str, str2, bArrM125201a);
            if (httpsURLConnectionM125173a != null && (responseCode = httpsURLConnectionM125173a.getResponseCode()) != 200) {
                String str3 = "SC";
                if (RunnableC30747aq.f117776b.equals(str)) {
                    str3 = "UMC";
                } else if (RunnableC30747aq.f117777c.equals(str)) {
                    str3 = "EkvError";
                }
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, str3 + " event report error, http error code: " + responseCode);
            }
            if (httpsURLConnectionM125173a == null) {
                return;
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                if (httpsURLConnectionM125173a == null) {
                    return;
                }
            } catch (Throwable th3) {
                if (httpsURLConnectionM125173a != null) {
                    try {
                        httpsURLConnectionM125173a.disconnect();
                    } catch (Throwable unused2) {
                    }
                }
                throw th3;
            }
        }
        try {
            httpsURLConnectionM125173a.disconnect();
        } catch (Throwable unused3) {
        }
    }

    /* renamed from: a */
    private static HttpsURLConnection m125173a(String str, String str2, byte[] bArr) throws NoSuchAlgorithmException, IOException, KeyManagementException {
        HttpsURLConnection httpsURLConnection;
        HttpsURLConnection httpsURLConnection2 = null;
        try {
            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        } catch (Exception e11) {
            e = e11;
        }
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection.setHostnameVerifier(m125172a());
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setConnectTimeout(15000);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setReadTimeout(15000);
            httpsURLConnection.addRequestProperty("Content-Type", "application/octet-stream");
            httpsURLConnection.addRequestProperty(str2, UMConfigure.sAppkey);
            httpsURLConnection.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
            httpsURLConnection.connect();
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.flush();
            outputStream.close();
            return httpsURLConnection;
        } catch (Exception e12) {
            e = e12;
            httpsURLConnection2 = httpsURLConnection;
            e.printStackTrace();
            return httpsURLConnection2;
        }
    }
}
