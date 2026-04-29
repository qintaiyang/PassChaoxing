package com.coralline.sea01;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Socket;
import java.net.URL;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Random;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.coralline.sea01.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25328k0 {

    /* renamed from: f */
    public static volatile C25328k0 f96413f;

    /* renamed from: a */
    public Context f96414a;

    /* renamed from: b */
    public int f96415b;

    /* renamed from: c */
    public boolean f96416c = false;

    /* renamed from: d */
    public boolean f96417d = false;

    /* renamed from: e */
    public TrustManager[] f96418e = {new a(this)};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.k0$b */
    public class b extends SSLSocketFactory {

        /* renamed from: a */
        public SSLSocketFactory f96419a;

        /* renamed from: a */
        public final Socket m103561a(Socket socket) {
            ((SSLSocket) socket).setEnabledProtocols(new String[]{"TLSv1.2", "TLSv1.1"});
            return socket;
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket() {
            return m103561a(this.f96419a.createSocket());
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i11) {
            return m103561a(this.f96419a.createSocket(str, i11));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.f96419a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.f96419a.getSupportedCipherSuites();
        }

        public b(C25328k0 c25328k0, TrustManager[] trustManagerArr) throws NoSuchAlgorithmException, KeyManagementException {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, null);
            this.f96419a = sSLContext.getSocketFactory();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
            return m103561a(this.f96419a.createSocket(str, i11, inetAddress, i12));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i11) {
            return m103561a(this.f96419a.createSocket(inetAddress, i11));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
            return m103561a(this.f96419a.createSocket(inetAddress, i11, inetAddress2, i12));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i11, boolean z11) {
            return m103561a(this.f96419a.createSocket(socket, str, i11, z11));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m103559a() {
        int i11;
        if (this.f96417d) {
            C25291a.m103473a(" field isFlowcontrol:").append(this.f96417d);
            return true;
        }
        if (!C25354t.m103647c()) {
            String string = null;
            JSONObject jSONObjectM103571a = C25337n0.m103571a("K_FLOW_CONTROL_V1", (JSONObject) null);
            if (jSONObjectM103571a == null || TextUtils.isEmpty(jSONObjectM103571a.optString(MapBundleKey.OfflineMapKey.OFFLINE_RATION, ""))) {
                return false;
            }
            try {
                jSONObjectM103571a.toString();
                string = jSONObjectM103571a.getString(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
                i11 = jSONObjectM103571a.getInt("count");
                if (i11 == 0) {
                    return false;
                }
            } catch (JSONException unused) {
                i11 = 0;
            }
            float f11 = !TextUtils.isEmpty(string) ? Float.parseFloat(string) : 0.0f;
            float fNextFloat = new Random().nextFloat();
            if (f11 != 0.0f) {
                boolean z11 = fNextFloat >= f11;
                this.f96417d = z11;
                if (z11 && i11 > 0) {
                    int i12 = i11 - 1;
                    try {
                        jSONObjectM103571a.remove("count");
                        jSONObjectM103571a.put("count", i12);
                        C25337n0.m103575a("K_FLOW_CONTROL_V1", jSONObjectM103571a.toString(), true);
                    } catch (JSONException unused2) {
                    }
                }
            }
        } else if (!this.f96416c) {
            this.f96416c = true;
            if (C25354t.m103631a() > 0) {
                this.f96417d = true;
            } else {
                this.f96417d = false;
            }
        }
        return this.f96417d;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.k0$a */
    public class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return null;
        }

        public a(C25328k0 c25328k0) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        }
    }

    /* renamed from: b */
    public static C25328k0 m103558b() {
        if (f96413f == null) {
            synchronized (C25328k0.class) {
                try {
                    if (f96413f == null) {
                        f96413f = new C25328k0(5, C25348r.f96470g.f96472a);
                    }
                } finally {
                }
            }
        }
        return f96413f;
    }

    public C25328k0(int i11, Context context) {
        this.f96415b = i11 * 1000;
        this.f96414a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143 A[Catch: IOException -> 0x0146, TRY_LEAVE, TryCatch #1 {IOException -> 0x0146, blocks: (B:71:0x013e, B:73:0x0143), top: B:96:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014b A[Catch: IOException -> 0x00ff, TRY_ENTER, TryCatch #6 {IOException -> 0x00ff, blocks: (B:43:0x00fb, B:77:0x014b, B:79:0x0150), top: B:98:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0150 A[Catch: IOException -> 0x00ff, TRY_LEAVE, TryCatch #6 {IOException -> 0x00ff, blocks: (B:43:0x00fb, B:77:0x014b, B:79:0x0150), top: B:98:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] m103560a(String str, byte[] bArr) throws Throwable {
        InputStream inputStream;
        OutputStream outputStream;
        byte[] byteArray;
        boolean zM103642a;
        String strM103595b;
        URL url;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream2 = null;
        if (this.f96417d) {
            C25291a.m103473a(" field isFlowcontrol:").append(this.f96417d);
            return null;
        }
        if (C25354t.m103647c()) {
            if (this.f96416c) {
                this.f96417d = true;
                return null;
            }
            this.f96416c = true;
            if (C25354t.m103631a() > 0) {
                this.f96417d = true;
                return null;
            }
            this.f96417d = false;
        }
        boolean z11 = bArr != null;
        try {
            try {
                try {
                    System.setProperty("sun.net.client.defaultConnectTimeout", String.valueOf(this.f96415b));
                    System.setProperty("sun.net.client.defaultReadTimeout", String.valueOf(this.f96415b));
                    try {
                        url = new URL(str);
                        httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                        if (httpURLConnection instanceof HttpsURLConnection) {
                            SSLContext sSLContext = SSLContext.getInstance("SSL");
                            sSLContext.init(null, this.f96418e, new SecureRandom());
                            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(new C25331l0(this, str));
                        }
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setUseCaches(false);
                        httpURLConnection.setConnectTimeout(this.f96415b);
                        httpURLConnection.setReadTimeout(this.f96415b);
                        httpURLConnection.setRequestProperty("Connection", "close");
                        if (z11) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Length", "" + bArr.length);
                            httpURLConnection.setRequestProperty("Content-Type", "application/text");
                            httpURLConnection.setRequestProperty("Charset", "UTF-8");
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(bArr);
                            } catch (Exception unused) {
                                inputStream = null;
                                if (outputStream != null) {
                                    outputStream.close();
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                byteArray = null;
                                if (byteArray != null) {
                                }
                                return byteArray;
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = null;
                                outputStream2 = outputStream;
                                th = th;
                                if (outputStream2 != null) {
                                    try {
                                        outputStream2.close();
                                    } catch (IOException unused2) {
                                        throw th;
                                    }
                                }
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } else {
                            httpURLConnection.setRequestMethod("GET");
                            outputStream = null;
                        }
                    } catch (Exception e11) {
                        e11.getMessage();
                    }
                } catch (Exception unused3) {
                    outputStream = null;
                    inputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
            }
        } catch (IOException unused4) {
        }
        if (200 != httpURLConnection.getResponseCode()) {
            url.toString();
            httpURLConnection.getResponseCode();
            if (outputStream != null) {
                outputStream.close();
            }
            byteArray = null;
            if (byteArray != null) {
                try {
                    try {
                        strM103595b = C25343p0.m103595b(C25325j0.m103543a(new String(byteArray)));
                    } catch (Exception unused5) {
                        strM103595b = null;
                    }
                    zM103642a = C25354t.m103642a(new JSONObject(strM103595b));
                } catch (JSONException e12) {
                    e12.printStackTrace();
                    zM103642a = true;
                }
                if (!zM103642a) {
                    this.f96417d = true;
                    return null;
                }
                this.f96417d = false;
            }
            return byteArray;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        inputStream = httpURLConnection.getInputStream();
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i11 = inputStream.read(bArr2, 0, 1024);
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr2, 0, i11);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException unused6) {
                }
            }
            inputStream.close();
        } catch (Exception unused7) {
            if (outputStream != null) {
            }
            if (inputStream != null) {
            }
            byteArray = null;
            if (byteArray != null) {
            }
            return byteArray;
        } catch (Throwable th4) {
            th = th4;
            outputStream2 = outputStream;
            th = th;
            if (outputStream2 != null) {
            }
            if (inputStream != null) {
            }
            throw th;
        }
        if (byteArray != null) {
        }
        return byteArray;
    }
}
