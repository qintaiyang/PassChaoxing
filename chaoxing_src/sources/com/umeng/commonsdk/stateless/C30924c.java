package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30782by;
import com.umeng.analytics.pro.C30787cc;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.C30927b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.OutputStream;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.commonsdk.stateless.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30924c {

    /* renamed from: a */
    private String f119149a = "10.0.0.172";

    /* renamed from: b */
    private int f119150b = 80;

    /* renamed from: c */
    private Context f119151c;

    /* renamed from: a */
    public void m126094a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f119151c, "sl_domain_p", "");
        if (TextUtils.isEmpty(strImprintProperty)) {
            return;
        }
        C30922a.f119133h = DataHelper.assembleStatelessURL(strImprintProperty);
    }

    /* renamed from: b */
    public void m126096b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f119151c, "sl_domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f119151c, "oversea_sl_domain_p", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            C30922a.f119132g = DataHelper.assembleStatelessURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            C30922a.f119135j = DataHelper.assembleStatelessURL(strImprintProperty2);
        }
        C30922a.f119133h = C30922a.f119135j;
        if (TextUtils.isEmpty(C30927b.f119160b)) {
            return;
        }
        if (C30927b.f119160b.startsWith("460") || C30927b.f119160b.startsWith("461")) {
            C30922a.f119133h = C30922a.f119132g;
        }
    }

    public C30924c(Context context) {
        this.f119151c = context;
    }

    /* renamed from: a */
    public boolean m126095a(byte[] bArr, String str, String str2, String str3) throws Throwable {
        String str4 = str2 + "/" + str;
        if (SdkVersion.SDK_TYPE == 1) {
            return m126093a(bArr, str4, str3);
        }
        if (C30782by.m125381a().m125387b()) {
            String strReplace = str4.replace("ulogs", "cnlogs");
            String strM125405c = C30787cc.m125402b().m125405c();
            if (!TextUtils.isEmpty(strM125405c)) {
                strReplace = C30782by.m125382a(strM125405c, str);
            }
            boolean zM126093a = m126093a(bArr, strReplace, str3);
            if (!zM126093a) {
                String strM125386a = C30782by.m125381a().m125386a(str);
                if (!TextUtils.isEmpty(strM125386a) && !strReplace.equalsIgnoreCase(strM125386a)) {
                    return m126093a(bArr, strM125386a, str3);
                }
            }
            return zM126093a;
        }
        return m126093a(bArr, str4, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m126093a(byte[] bArr, String str, String str2) throws Throwable {
        OutputStream outputStream;
        HttpsURLConnection httpsURLConnection;
        boolean z11 = true;
        if (bArr != null && !TextUtils.isEmpty(str)) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[无状态] 上报url：" + str);
            HttpsURLConnection httpsURLConnection2 = null;
            outputStream = null;
            outputStream = null;
            OutputStream outputStream2 = null;
            try {
                try {
                    httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                } catch (Throwable unused) {
                    return false;
                }
            } catch (SSLHandshakeException e11) {
                e = e11;
                httpsURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
            }
            try {
                httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                httpsURLConnection.setRequestProperty("Content-Type", C30777bt.f117973aW + str2);
                httpsURLConnection.setRequestProperty("SM-IMP", "1");
                httpsURLConnection.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
                httpsURLConnection.setConnectTimeout(30000);
                httpsURLConnection.setReadTimeout(30000);
                httpsURLConnection.setRequestMethod("POST");
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setDoInput(true);
                httpsURLConnection.setUseCaches(false);
                outputStream2 = httpsURLConnection.getOutputStream();
                outputStream2.write(bArr);
                outputStream2.flush();
                httpsURLConnection.connect();
                if (httpsURLConnection.getResponseCode() == 200) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> send stateless message success : " + str);
                } else {
                    z11 = false;
                }
                try {
                    outputStream2.close();
                } catch (Exception unused2) {
                }
                try {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                    httpsURLConnection.disconnect();
                } catch (Throwable unused3) {
                }
                return z11;
            } catch (SSLHandshakeException e12) {
                e = e12;
                try {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "SSLHandshakeException, Failed to send message.\n" + e);
                    if (outputStream2 != null) {
                        try {
                            outputStream2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (httpsURLConnection == null) {
                        return false;
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                    httpsURLConnection.disconnect();
                    return false;
                } catch (Throwable th3) {
                    th = th3;
                    outputStream = outputStream2;
                    httpsURLConnection2 = httpsURLConnection;
                    if (outputStream != null) {
                    }
                    if (httpsURLConnection2 == null) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                outputStream = outputStream2;
                httpsURLConnection2 = httpsURLConnection;
                try {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "Exception,Failed to send message.\n" + th);
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    if (httpsURLConnection2 == null) {
                        return false;
                    }
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                    httpsURLConnection2.disconnect();
                    return false;
                } catch (Throwable th5) {
                    th = th5;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Exception unused6) {
                        }
                    }
                    if (httpsURLConnection2 == null) {
                        try {
                            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> stateless: disconnect connection.");
                            httpsURLConnection2.disconnect();
                            throw th;
                        } catch (Throwable unused7) {
                            throw th;
                        }
                    }
                    throw th;
                }
            }
        } else {
            ULog.m126181i("walle", "[stateless] sendMessage, envelopeByte == null || url is empty ");
            return false;
        }
    }
}
