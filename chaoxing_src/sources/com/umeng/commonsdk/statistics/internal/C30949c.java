package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.C30782by;
import com.umeng.analytics.pro.C30787cc;
import com.umeng.analytics.pro.C30844n;
import com.umeng.analytics.pro.C30847q;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.C30901a;
import com.umeng.commonsdk.internal.C30902b;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.C30927b;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.UMServerURL;
import com.umeng.commonsdk.statistics.common.DataHelper;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.C30965d;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLHandshakeException;
import org.apache.http.conn.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.commonsdk.statistics.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30949c {

    /* renamed from: e */
    private static boolean f119261e;

    /* renamed from: f */
    private static boolean f119262f;

    /* renamed from: g */
    private static boolean f119263g;

    /* renamed from: a */
    private String f119264a = "10.0.0.172";

    /* renamed from: b */
    private int f119265b = 80;

    /* renamed from: c */
    private Context f119266c;

    /* renamed from: d */
    private InterfaceC30948b f119267d;

    /* renamed from: b */
    private void m126288b() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f119266c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f119266c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        String strImprintProperty3 = UMEnvelopeBuild.imprintProperty(this.f119266c, "oversea_domain_p", "");
        String strImprintProperty4 = UMEnvelopeBuild.imprintProperty(this.f119266c, "oversea_domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty3)) {
            UMServerURL.OVERSEA_DEFAULT_URL = DataHelper.assembleURL(strImprintProperty3);
        }
        if (!TextUtils.isEmpty(strImprintProperty4)) {
            UMServerURL.OVERSEA_SECONDARY_URL = DataHelper.assembleURL(strImprintProperty4);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.OVERSEA_DEFAULT_URL, UMServerURL.OVERSEA_SECONDARY_URL};
        if (TextUtils.isEmpty(C30927b.f119160b)) {
            return;
        }
        if (C30927b.f119160b.startsWith("460") || C30927b.f119160b.startsWith("461")) {
            AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
        }
    }

    /* renamed from: c */
    private void m126290c() {
        if (f119263g) {
            return;
        }
        ImprintHandler.getImprintService(this.f119266c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.1
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                if (FieldManager.m125927b()) {
                    FieldManager.m125926a().m125929a(C30949c.this.f119266c, str2);
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> apply imprint change and exit: key=" + str + "; value= " + str2);
                    UMWorkDispatch.sendEvent(C30949c.this.f119266c, C30901a.f119054w, C30902b.m125986a(C30949c.this.f119266c).m125987a(), null);
                }
            }
        });
        f119263g = true;
    }

    /* renamed from: d */
    private void m126292d() {
        if (f119262f) {
            return;
        }
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> 注册零号报文 imprint 应答处理回调。");
        ImprintHandler.getImprintService(this.f119266c).registPreProcessCallback(AnalyticsConstants.ZERO_RESPONSE_FLAG, new UMImprintPreProcessCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.2
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
            public boolean onPreProcessImprintKey(String str, String str2) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.m125926a().m125928a(C30949c.this.f119266c);
                UMWorkDispatch.sendEvent(C30949c.this.f119266c, C30901a.f119050s, C30902b.m125986a(C30949c.this.f119266c).m125987a(), null);
                ImprintHandler.getImprintService(C30949c.this.f119266c).m126232a(AnalyticsConstants.ZERO_RESPONSE_FLAG);
                return true;
            }
        });
        ImprintHandler.getImprintService(this.f119266c).registImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, new UMImprintChangeCallback() { // from class: com.umeng.commonsdk.statistics.internal.c.3
            @Override // com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
            public void onImprintValueChanged(String str, String str2) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> first onImprintValueChanged: key=" + str + "; value= " + str2);
                FieldManager.m125926a().m125929a(C30949c.this.f119266c, str2);
                UMWorkDispatch.sendEvent(C30949c.this.f119266c, C30901a.f119050s, C30902b.m125986a(C30949c.this.f119266c).m125987a(), null);
                if (FieldManager.allow(C30965d.f119405E)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: foregound count timer enabled.");
                    if (!UMWorkDispatch.eventHasExist()) {
                        UMWorkDispatch.sendEventEx(C30949c.this.f119266c, C30847q.a.f118622E, CoreProtocol.getInstance(C30949c.this.f119266c), null, 0L);
                    }
                }
                if (FieldManager.allow(C30965d.f119406F)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> recv zcfg response: FirstResumeTrigger enabled.");
                    C30844n.m125683a(C30949c.this.f119266c).m125703b(C30949c.this.f119266c);
                }
                ImprintHandler.getImprintService(C30949c.this.f119266c).unregistImprintCallback(AnalyticsConstants.CFG_FIELD_KEY, this);
            }
        });
        f119262f = true;
    }

    /* renamed from: a */
    public void m126293a(InterfaceC30948b interfaceC30948b) {
        this.f119267d = interfaceC30948b;
    }

    public C30949c(Context context) {
        this.f119266c = context;
    }

    /* renamed from: a */
    private void m126287a() {
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f119266c, "domain_p", "");
        String strImprintProperty2 = UMEnvelopeBuild.imprintProperty(this.f119266c, "domain_s", "");
        if (!TextUtils.isEmpty(strImprintProperty)) {
            UMServerURL.DEFAULT_URL = DataHelper.assembleURL(strImprintProperty);
        }
        if (!TextUtils.isEmpty(strImprintProperty2)) {
            UMServerURL.SECONDARY_URL = DataHelper.assembleURL(strImprintProperty2);
        }
        AnalyticsConstants.APPLOG_URL_LIST = new String[]{UMServerURL.DEFAULT_URL, UMServerURL.SECONDARY_URL};
    }

    /* renamed from: c */
    private byte[] m126291c(byte[] bArr, String str) {
        if (C30782by.m125381a().m125387b()) {
            return m126294a(bArr, str.replace("ulogs", "cnlogs"));
        }
        return m126294a(bArr, str);
    }

    /* renamed from: a */
    public byte[] m126295a(byte[] bArr, boolean z11, boolean z12, String str) throws IOException {
        if (SdkVersion.SDK_TYPE == 0) {
            m126287a();
        } else {
            UMServerURL.DEFAULT_URL = UMServerURL.OVERSEA_DEFAULT_URL;
            UMServerURL.SECONDARY_URL = UMServerURL.OVERSEA_SECONDARY_URL;
            m126288b();
        }
        byte[] bArrM126294a = null;
        int i11 = 0;
        while (true) {
            String[] strArr = AnalyticsConstants.APPLOG_URL_LIST;
            if (i11 >= strArr.length) {
                return bArrM126294a;
            }
            String str2 = strArr[i11];
            if (z12) {
                m126292d();
            } else {
                m126290c();
            }
            String str3 = str2 + File.separator + str;
            if (SdkVersion.SDK_TYPE != 0) {
                bArrM126294a = m126294a(bArr, str3);
            } else if (i11 == 0) {
                bArrM126294a = m126289b(bArr, str3);
            } else {
                bArrM126294a = m126291c(bArr, str3);
            }
            if (bArrM126294a != null) {
                InterfaceC30948b interfaceC30948b = this.f119267d;
                if (interfaceC30948b != null) {
                    interfaceC30948b.onRequestSucceed(z11);
                }
                return bArrM126294a;
            }
            InterfaceC30948b interfaceC30948b2 = this.f119267d;
            if (interfaceC30948b2 != null) {
                interfaceC30948b2.onRequestFailed();
            }
            i11++;
        }
    }

    /* renamed from: b */
    private byte[] m126289b(byte[] bArr, String str) throws IOException {
        if (C30782by.m125381a().m125387b()) {
            if (!str.contains("preulogs")) {
                str = str.replace("ulogs", "cnlogs");
            }
            String strM125383b = C30782by.m125383b(str);
            String strM125405c = C30787cc.m125402b().m125405c();
            if (!TextUtils.isEmpty(strM125405c)) {
                str = C30782by.m125382a(strM125405c, strM125383b);
            }
            byte[] bArrM126294a = m126294a(bArr, str);
            if (bArrM126294a == null) {
                String strM125386a = C30782by.m125381a().m125386a(strM125383b);
                if (!TextUtils.isEmpty(strM125386a) && !str.equalsIgnoreCase(strM125386a)) {
                    return m126294a(bArr, strM125386a);
                }
            }
            return bArrM126294a;
        }
        return m126294a(bArr, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x01a4: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:86:0x01b0, block:B:81:0x01a4 */
    /* renamed from: a */
    public byte[] m126294a(byte[] bArr, String str) throws IOException {
        HttpsURLConnection httpsURLConnection;
        OutputStream outputStream;
        OutputStream outputStream2;
        boolean z11;
        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "[有状态] 上报url: " + str);
        try {
            try {
                InterfaceC30948b interfaceC30948b = this.f119267d;
                if (interfaceC30948b != null) {
                    interfaceC30948b.onRequestStart();
                }
                httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
                try {
                    z11 = true;
                    if (!f119261e) {
                        httpsURLConnection.setHostnameVerifier(SSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
                        SSLContext sSLContext = SSLContext.getInstance("TLS");
                        sSLContext.init(null, null, new SecureRandom());
                        httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                        f119261e = true;
                    }
                    httpsURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpsURLConnection.setRequestProperty("X-Umeng-Sdk", C30947a.m126275a(this.f119266c).m126280b());
                    httpsURLConnection.setRequestProperty("Content-Type", C30947a.m126275a(this.f119266c).m126278a());
                    httpsURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpsURLConnection.setRequestProperty("X-Umeng-Pro-Ver", "1.0.0");
                    httpsURLConnection.setRequestProperty("SM-IMP", "1");
                    httpsURLConnection.setRequestProperty("User-Agent", DeviceConfig.getCustomAgt());
                    httpsURLConnection.setConnectTimeout(30000);
                    httpsURLConnection.setReadTimeout(30000);
                    httpsURLConnection.setRequestMethod("POST");
                    httpsURLConnection.setDoOutput(true);
                    httpsURLConnection.setDoInput(true);
                    httpsURLConnection.setUseCaches(false);
                    outputStream = httpsURLConnection.getOutputStream();
                } catch (UnknownHostException unused) {
                    outputStream = null;
                } catch (SSLHandshakeException unused2) {
                    outputStream = null;
                } catch (Throwable unused3) {
                    outputStream = null;
                }
            } catch (Throwable th2) {
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (Exception e11) {
                        UMCrashManager.reportCrash(this.f119266c, e11);
                    }
                }
                if (str != 0) {
                    try {
                        str.getInputStream().close();
                    } catch (IOException unused4) {
                    }
                    str.disconnect();
                    throw th2;
                }
                throw th2;
            }
        } catch (UnknownHostException unused5) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (SSLHandshakeException unused6) {
            httpsURLConnection = null;
            outputStream = null;
        } catch (Throwable unused7) {
            httpsURLConnection = null;
            outputStream = null;
        }
        try {
            outputStream.write(bArr);
            outputStream.flush();
            httpsURLConnection.connect();
            InterfaceC30948b interfaceC30948b2 = this.f119267d;
            if (interfaceC30948b2 != null) {
                interfaceC30948b2.onRequestEnd();
            }
            int responseCode = httpsURLConnection.getResponseCode();
            String headerField = httpsURLConnection.getHeaderField("Content-Type");
            if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("application/thrift")) {
                z11 = false;
            }
            boolean z12 = AnalyticsConstants.UM_DEBUG;
            if (responseCode == 200 && z11) {
                InputStream inputStream = httpsURLConnection.getInputStream();
                try {
                    byte[] streamToByteArray = HelperUtils.readStreamToByteArray(inputStream);
                    try {
                        outputStream.close();
                    } catch (Exception e12) {
                        UMCrashManager.reportCrash(this.f119266c, e12);
                    }
                    try {
                        httpsURLConnection.getInputStream().close();
                    } catch (IOException unused8) {
                    }
                    httpsURLConnection.disconnect();
                    return streamToByteArray;
                } finally {
                    HelperUtils.safeClose(inputStream);
                }
            }
            try {
                outputStream.close();
            } catch (Exception e13) {
                UMCrashManager.reportCrash(this.f119266c, e13);
            }
            try {
                httpsURLConnection.getInputStream().close();
            } catch (IOException unused9) {
            }
            httpsURLConnection.disconnect();
            return null;
        } catch (UnknownHostException unused10) {
            UMLog.m125946aq("A_10200", 2, "\\|");
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e14) {
                    UMCrashManager.reportCrash(this.f119266c, e14);
                }
            }
            if (httpsURLConnection != null) {
                try {
                    httpsURLConnection.getInputStream().close();
                } catch (IOException unused11) {
                }
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (SSLHandshakeException unused12) {
            UMLog.m125946aq("A_10201", 2, "\\|");
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e15) {
                    UMCrashManager.reportCrash(this.f119266c, e15);
                }
            }
            if (httpsURLConnection != null) {
                try {
                    httpsURLConnection.getInputStream().close();
                } catch (IOException unused13) {
                }
                httpsURLConnection.disconnect();
            }
            return null;
        } catch (Throwable unused14) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Exception e16) {
                    UMCrashManager.reportCrash(this.f119266c, e16);
                }
            }
            if (httpsURLConnection != null) {
                try {
                    httpsURLConnection.getInputStream().close();
                } catch (IOException unused15) {
                }
                httpsURLConnection.disconnect();
            }
            return null;
        }
    }
}
