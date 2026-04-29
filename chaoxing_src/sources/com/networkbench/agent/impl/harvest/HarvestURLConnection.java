package com.networkbench.agent.impl.harvest;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.p406a.AbstractC29415h;
import com.networkbench.agent.impl.harvest.p406a.C29404a;
import com.networkbench.agent.impl.harvest.p406a.C29412e;
import com.networkbench.agent.impl.harvest.p406a.C29421n;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p410i.C29440c;
import com.networkbench.agent.impl.p413k.C29472a;
import com.networkbench.agent.impl.util.C29679ad;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p427a.C29673g;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestURLConnection implements HarvestConnectionInterface {
    private static final String X_TINGYUNAPPDATA_SIGN = "X-TingyunAppData-Sign";
    private InitUrlConnection initUrlConnection;
    private C29472a nbsTicToc = new C29472a();

    public static byte[] encryptContent(String str) {
        try {
            if (str == null) {
                return new byte[0];
            }
            if (!C29705p.m119822v().f112239C) {
                return str.getBytes("utf-8");
            }
            C29705p.f112214B.mo117454a("SDKSymmetryKey value is:" + C29412e.f111117c);
            System.currentTimeMillis();
            return C29440c.m118522b(C29682ag.m119643d(C29412e.f111117c), str.getBytes("utf-8"));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    private String calcuByteSHA256(byte[] bArr) {
        return C29679ad.m119544b(new String(bArr));
    }

    private byte[] composeByteData(byte[] bArr) throws Exception {
        byte[] bytes = this.initUrlConnection.composeHeadValue().getBytes("utf-8");
        byte[] bytes2 = new byte[0];
        if (!TextUtils.isEmpty(C29705p.m119822v().m119834L())) {
            C29705p.f112214B.mo117454a("composeByteData token:" + C29705p.m119822v().m119834L());
            bytes2 = C29705p.m119822v().m119834L().getBytes("utf-8");
        }
        byte[] bArr2 = new byte[bArr.length + bytes.length + bytes2.length];
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
        System.arraycopy(bytes2, 0, bArr2, bytes.length + bArr.length, bytes2.length);
        return bArr2;
    }

    private byte[] createIfNull(byte[] bArr) {
        return bArr == null ? new byte[0] : bArr;
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestConnectionInterface
    public AbstractC29433c sendDataOutputStream(byte[] bArr, AbstractC29415h abstractC29415h) throws Exception {
        InputStream inputStream;
        InterfaceC29242e interfaceC29242e = C29705p.f112214B;
        interfaceC29242e.mo117454a("sendDataOutputStream  arraysource length: " + bArr.length);
        AbstractC29433c abstractC29433cMo118420b = abstractC29415h.mo118420b();
        this.nbsTicToc.m118651a();
        OutputStream outputStream = null;
        InputStream errorStream = null;
        try {
            HttpURLConnection httpURLConnectionConfigureUrlConnection = this.initUrlConnection.configureUrlConnection(abstractC29415h.mo118345a(), bArr.length);
            abstractC29415h.mo118347b(httpURLConnectionConfigureUrlConnection);
            if (C29705p.m119822v().f112241E) {
                httpURLConnectionConfigureUrlConnection.setRequestProperty(X_TINGYUNAPPDATA_SIGN, calcuWithRSA(composeByteData(bArr)));
            }
            byte[] bArrM119644d = C29682ag.m119644d(bArr);
            abstractC29415h.mo118346a(httpURLConnectionConfigureUrlConnection);
            OutputStream outputStream2 = httpURLConnectionConfigureUrlConnection.getOutputStream();
            try {
                writeStream(outputStream2, bArrM119644d);
                abstractC29433cMo118420b.m118472a(httpURLConnectionConfigureUrlConnection.getResponseCode());
                interfaceC29242e.mo117454a("responseCode:" + httpURLConnectionConfigureUrlConnection.getResponseCode());
                errorStream = httpURLConnectionConfigureUrlConnection.getResponseCode() == 409 ? httpURLConnectionConfigureUrlConnection.getErrorStream() : httpURLConnectionConfigureUrlConnection.getInputStream();
                abstractC29433cMo118420b = abstractC29415h.mo118344a(C29682ag.m119590a(errorStream), abstractC29433cMo118420b);
                abstractC29415h.mo118427c(httpURLConnectionConfigureUrlConnection);
                abstractC29415h.mo118421a(httpURLConnectionConfigureUrlConnection.getDate());
                httpURLConnectionConfigureUrlConnection.disconnect();
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                if (errorStream != null) {
                    errorStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = errorStream;
                outputStream = outputStream2;
                try {
                    C29705p.f112214B.mo117455a("sendDataStr error ", th);
                    abstractC29433cMo118420b.m118480c("error");
                    abstractC29433cMo118420b.m118477b(1);
                    abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
                    return abstractC29433cMo118420b;
                } finally {
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
        abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
        return abstractC29433cMo118420b;
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestConnectionInterface
    public AbstractC29433c sendDataStr(String str, AbstractC29415h abstractC29415h) throws Exception {
        InputStream inputStream;
        StringBuilder sb2;
        String strM119590a;
        byte[] bArrEncryptContent = encryptContent(str);
        AbstractC29433c abstractC29433cMo118420b = abstractC29415h.mo118420b();
        this.nbsTicToc.m118651a();
        OutputStream outputStream = null;
        InputStream errorStream = null;
        try {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("url:" + abstractC29415h.mo118345a() + ", arraysource.length:" + bArrEncryptContent.length);
            HttpURLConnection httpURLConnectionConfigureUrlConnection = this.initUrlConnection.configureUrlConnection(abstractC29415h.mo118345a(), bArrEncryptContent.length);
            httpURLConnectionConfigureUrlConnection.setRequestProperty("Content-Type", "application/json");
            abstractC29415h.mo118347b(httpURLConnectionConfigureUrlConnection);
            if (C29705p.m119822v().f112241E) {
                httpURLConnectionConfigureUrlConnection.setRequestProperty(X_TINGYUNAPPDATA_SIGN, calcuWithRSA(composeByteData(bArrEncryptContent)));
            }
            if (C29705p.m119822v().f112239C && !(abstractC29415h instanceof C29404a) && !(abstractC29415h instanceof C29421n)) {
                if (TextUtils.isEmpty(str)) {
                    httpURLConnectionConfigureUrlConnection.setRequestProperty(ConfigurationName.BODY_ABSTRACT, "");
                } else {
                    String strM119619b = C29682ag.m119619b(C29673g.m119413a(str.getBytes()));
                    interfaceC29242e.mo117454a("abstruct value:" + strM119619b);
                    httpURLConnectionConfigureUrlConnection.setRequestProperty(ConfigurationName.BODY_ABSTRACT, strM119619b);
                }
            }
            byte[] bArrM119644d = C29682ag.m119644d(bArrEncryptContent);
            abstractC29415h.mo118346a(httpURLConnectionConfigureUrlConnection);
            OutputStream outputStream2 = httpURLConnectionConfigureUrlConnection.getOutputStream();
            try {
                writeStream(outputStream2, bArrM119644d);
                interfaceC29242e.mo117454a("responseCode:" + httpURLConnectionConfigureUrlConnection.getResponseCode());
                abstractC29433cMo118420b.m118472a(httpURLConnectionConfigureUrlConnection.getResponseCode());
                errorStream = httpURLConnectionConfigureUrlConnection.getResponseCode() == 409 ? httpURLConnectionConfigureUrlConnection.getErrorStream() : httpURLConnectionConfigureUrlConnection.getInputStream();
                if (!C29705p.m119822v().f112239C || (abstractC29415h instanceof C29404a) || (abstractC29415h instanceof C29421n)) {
                    strM119590a = C29682ag.m119590a(errorStream);
                } else {
                    try {
                        byte[] bArrM119627b = C29682ag.m119627b(errorStream);
                        interfaceC29242e.mo117454a("sm4 before slurpByte : " + bArrM119627b.length + ", sm4 raw value: " + C29412e.f111117c);
                        System.currentTimeMillis();
                        String str2 = new String(C29440c.m118524d(C29682ag.m119643d(C29412e.f111117c), bArrM119627b));
                        interfaceC29242e.mo117454a("sm4 after slurp : " + str2);
                        strM119590a = str2;
                    } catch (Throwable unused) {
                        strM119590a = C29682ag.m119590a(errorStream);
                    }
                }
                abstractC29433cMo118420b = abstractC29415h.mo118344a(strM119590a, abstractC29433cMo118420b);
                abstractC29415h.mo118427c(httpURLConnectionConfigureUrlConnection);
                abstractC29415h.mo118421a(httpURLConnectionConfigureUrlConnection.getDate());
                httpURLConnectionConfigureUrlConnection.disconnect();
                if (outputStream2 != null) {
                    outputStream2.close();
                }
                if (errorStream != null) {
                    errorStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = errorStream;
                outputStream = outputStream2;
                try {
                    C29705p.f112214B.mo117455a("sendDataStr error ", th);
                    abstractC29433cMo118420b.m118480c("error");
                    abstractC29433cMo118420b.m118477b(1);
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (C29705p.m119822v().m119948k()) {
                        sb2 = new StringBuilder();
                        sb2.append(" sendDataStr :  type  = ");
                        sb2.append(abstractC29415h.m118426c());
                        sb2.append("\n url = ");
                        sb2.append(abstractC29415h.mo118345a());
                        sb2.append("\n request_content = ");
                        sb2.append(str);
                        sb2.append("\n\n response_content = ");
                        sb2.append(abstractC29433cMo118420b.toString());
                        C29245h.m117488o(sb2.toString());
                    }
                    abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
                    return abstractC29433cMo118420b;
                } catch (Throwable th3) {
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (C29705p.m119822v().m119948k()) {
                        C29245h.m117488o(" sendDataStr :  type  = " + abstractC29415h.m118426c() + "\n url = " + abstractC29415h.mo118345a() + "\n request_content = " + str + "\n\n response_content = " + abstractC29433cMo118420b.toString());
                    }
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
        }
        if (C29705p.m119822v().m119948k()) {
            sb2 = new StringBuilder();
            sb2.append(" sendDataStr :  type  = ");
            sb2.append(abstractC29415h.m118426c());
            sb2.append("\n url = ");
            sb2.append(abstractC29415h.mo118345a());
            sb2.append("\n request_content = ");
            sb2.append(str);
            sb2.append("\n\n response_content = ");
            sb2.append(abstractC29433cMo118420b.toString());
            C29245h.m117488o(sb2.toString());
        }
        abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
        return abstractC29433cMo118420b;
    }

    public void setInitUrlConnection(InitUrlConnection initUrlConnection) {
        this.initUrlConnection = initUrlConnection;
    }

    public HarvestURLConnection(String str, String str2, String str3) {
        this.initUrlConnection = new InitUrlConnection(str, str2, str3);
    }

    private String calcuWithRSA(byte[] bArr) throws Exception {
        return C29705p.m119822v().m119941j().m119791c(calcuByteSHA256(bArr));
    }

    private void writeStream(OutputStream outputStream, byte[] bArr) throws Exception {
        outputStream.write(bArr);
        outputStream.flush();
        outputStream.close();
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestConnectionInterface
    public AbstractC29433c sendDataFile(Map<String, String[]> map, AbstractC29415h abstractC29415h) throws Exception {
        AbstractC29433c abstractC29433cMo118420b = abstractC29415h.mo118420b();
        this.nbsTicToc.m118651a();
        abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
        return abstractC29433cMo118420b;
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestConnectionInterface
    public AbstractC29433c sendDataGet(AbstractC29415h abstractC29415h) throws Exception {
        AbstractC29433c abstractC29433cMo118420b = abstractC29415h.mo118420b();
        InputStream inputStream = null;
        try {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(abstractC29415h.mo118345a()).openConnection();
                httpURLConnection.setRequestProperty("X-License-Key", C29705p.m119822v().m119823A());
                abstractC29433cMo118420b.m118472a(httpURLConnection.getResponseCode());
                inputStream = httpURLConnection.getInputStream();
                abstractC29433cMo118420b = abstractC29415h.mo118344a(C29682ag.m119590a(inputStream), abstractC29433cMo118420b);
                httpURLConnection.disconnect();
            } finally {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable unused) {
            abstractC29433cMo118420b.m118480c("error");
            abstractC29433cMo118420b.m118477b(1);
            if (inputStream != null) {
            }
        }
        abstractC29433cMo118420b.m118478b(this.nbsTicToc.m118652b());
        return abstractC29433cMo118420b;
    }
}
