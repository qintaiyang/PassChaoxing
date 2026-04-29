package com.baidu.lbsapi.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.request.Request;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4120i {

    /* renamed from: a */
    private Context f8606a;

    /* renamed from: e */
    private String f8610e;

    /* renamed from: g */
    private String f8612g;

    /* renamed from: h */
    private String f8613h;

    /* renamed from: b */
    private String f8607b = null;

    /* renamed from: c */
    private HashMap f8608c = null;

    /* renamed from: d */
    private String f8609d = null;

    /* renamed from: f */
    private int f8611f = -1;

    /* renamed from: a */
    private String m9455a(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return null;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    return networkCapabilities.hasTransport(1) ? "WIFI" : networkCapabilities.hasTransport(0) ? "CELLULAR" : networkCapabilities.hasTransport(3) ? "ETHERNET" : networkCapabilities.hasTransport(6) ? "LoWPAN" : networkCapabilities.hasTransport(4) ? "VPN" : networkCapabilities.hasTransport(5) ? "WifiAware" : "wifi";
                }
                return "wifi";
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                String extraInfo = activeNetworkInfo.getExtraInfo();
                return extraInfo != null ? (extraInfo.trim().toLowerCase().equals("cmwap") || extraInfo.trim().toLowerCase().equals("uniwap") || extraInfo.trim().toLowerCase().equals("3gwap") || extraInfo.trim().toLowerCase().equals("ctwap")) ? extraInfo.trim().toLowerCase().equals("ctwap") ? "ctwap" : "cmwap" : "wifi" : "wifi";
            }
            return null;
        } catch (Exception e10) {
            if (C4113b.f8587a) {
                e10.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    private HashMap m9460b(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    public C4120i(Context context) {
        this.f8606a = context;
    }

    /* renamed from: a */
    private static String m9457a(HashMap map) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder();
        boolean z9 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z9) {
                z9 = false;
            } else {
                sb.append("&");
            }
            sb.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb.append("=");
            sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        return sb.toString();
    }

    /* renamed from: b */
    private HttpsURLConnection m9461b() throws IOException {
        String str;
        URLConnection uRLConnectionOpenConnection;
        URLConnection uRLConnectionOpenConnection2;
        try {
            URL url = new URL(this.f8607b);
            C4113b.m9427a("https URL: " + this.f8607b);
            String strM9455a = m9455a(this.f8606a);
            if (strM9455a != null && !strM9455a.equals("")) {
                if (TextUtils.isEmpty(this.f8610e) || this.f8611f == -1) {
                    C4113b.m9427a("checkNetwork = " + strM9455a);
                    if ("cmwap".equals(strM9455a)) {
                        uRLConnectionOpenConnection2 = url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.172", 80)));
                    } else {
                        if (!"ctwap".equals(strM9455a)) {
                            uRLConnectionOpenConnection = NBSInstrumentation.openConnection(url.openConnection());
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                            httpsURLConnection.setHostnameVerifier(new C4122k(this));
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setRequestMethod(Request.Method.POST);
                            httpsURLConnection.setConnectTimeout(50000);
                            httpsURLConnection.setReadTimeout(50000);
                            return httpsURLConnection;
                        }
                        uRLConnectionOpenConnection2 = url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.200", 80)));
                    }
                } else {
                    C4113b.m9427a("Proxy mProxyHost: = " + this.f8610e + " mProxyPort: " + this.f8611f);
                    Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(this.f8610e, this.f8611f));
                    Authenticator.setDefault(new C4121j(this));
                    uRLConnectionOpenConnection2 = url.openConnection(proxy);
                }
                uRLConnectionOpenConnection = NBSInstrumentation.openConnectionWithProxy(uRLConnectionOpenConnection2);
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection2.setHostnameVerifier(new C4122k(this));
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setDoOutput(true);
                httpsURLConnection2.setRequestMethod(Request.Method.POST);
                httpsURLConnection2.setConnectTimeout(50000);
                httpsURLConnection2.setReadTimeout(50000);
                return httpsURLConnection2;
            }
            C4113b.m9429c("Current network is not available.");
            this.f8609d = ErrorMessage.m9395a(-10, "Current network is not available.");
            return null;
        } catch (MalformedURLException e10) {
            if (C4113b.f8587a) {
                e10.printStackTrace();
                C4113b.m9427a(e10.getMessage());
            }
            str = "Auth server could not be parsed as a URL.";
            this.f8609d = ErrorMessage.m9395a(-11, str);
            return null;
        } catch (Exception e11) {
            if (C4113b.f8587a) {
                e11.printStackTrace();
                C4113b.m9427a(e11.getMessage());
            }
            str = "Init httpsurlconnection failed.";
            this.f8609d = ErrorMessage.m9395a(-11, str);
            return null;
        }
    }

    /* renamed from: a */
    public String m9462a(HashMap map, String str, int i9, String str2, String str3) throws Throwable {
        HashMap mapM9460b = m9460b(map);
        this.f8608c = mapM9460b;
        this.f8607b = (String) mapM9460b.get("url");
        this.f8610e = str;
        this.f8611f = i9;
        this.f8612g = str2;
        this.f8613h = str3;
        HttpsURLConnection httpsURLConnectionM9461b = m9461b();
        if (httpsURLConnectionM9461b == null) {
            C4113b.m9429c("syncConnect failed,httpsURLConnection is null");
        } else {
            m9458a(httpsURLConnectionM9461b);
        }
        return this.f8609d;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0173 A[Catch: all -> 0x0139, TryCatch #20 {all -> 0x0139, blocks: (B:7:0x0032, B:85:0x013e, B:87:0x0142, B:88:0x0145, B:98:0x016f, B:100:0x0173, B:101:0x0176, B:111:0x019d, B:113:0x01a1, B:114:0x01a4), top: B:152:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a1 A[Catch: all -> 0x0139, TryCatch #20 {all -> 0x0139, blocks: (B:7:0x0032, B:85:0x013e, B:87:0x0142, B:88:0x0145, B:98:0x016f, B:100:0x0173, B:101:0x0176, B:111:0x019d, B:113:0x01a1, B:114:0x01a4), top: B:152:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9 A[Catch: all -> 0x00e6, TryCatch #5 {all -> 0x00e6, blocks: (B:50:0x00c5, B:52:0x00c9, B:55:0x00e8), top: B:144:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a A[PHI: r5 r9 r13
  0x011a: PHI (r5v1 boolean) = (r5v0 boolean), (r5v0 boolean), (r5v0 boolean), (r5v3 boolean) binds: [B:94:0x016a, B:107:0x0198, B:120:0x01c9, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r9v6 int) = (r9v1 int), (r9v3 int), (r9v5 int), (r9v16 int) binds: [B:94:0x016a, B:107:0x0198, B:120:0x01c9, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]
  0x011a: PHI (r13v24 'e' java.io.IOException) = 
  (r13v9 'e' java.io.IOException)
  (r13v15 'e' java.io.IOException)
  (r13v21 'e' java.io.IOException)
  (r13v43 'e' java.io.IOException)
 binds: [B:94:0x016a, B:107:0x0198, B:120:0x01c9, B:65:0x0118] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0142 A[Catch: all -> 0x0139, TryCatch #20 {all -> 0x0139, blocks: (B:7:0x0032, B:85:0x013e, B:87:0x0142, B:88:0x0145, B:98:0x016f, B:100:0x0173, B:101:0x0176, B:111:0x019d, B:113:0x01a1, B:114:0x01a4), top: B:152:0x0032 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m9458a(HttpsURLConnection httpsURLConnection) throws Throwable {
        int responseCode;
        OutputStream outputStream;
        BufferedReader bufferedReader;
        C4113b.m9427a("https Post start,url:" + this.f8607b);
        if (this.f8608c == null) {
            this.f8609d = ErrorMessage.m9396a("httpsPost request paramters is null.");
            return;
        }
        OutputStream outputStream2 = null;
        BufferedReader bufferedReader2 = null;
        inputStream = null;
        InputStream inputStream = null;
        OutputStream outputStream3 = null;
        OutputStream outputStream4 = null;
        OutputStream outputStream5 = null;
        boolean z9 = false;
        try {
            try {
                outputStream = httpsURLConnection.getOutputStream();
            } catch (Throwable th) {
                th = th;
            }
        } catch (MalformedURLException e10) {
            e = e10;
        } catch (IOException e11) {
            e = e11;
        } catch (Exception e12) {
            e = e12;
        }
        try {
            try {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                    bufferedWriter.write(m9457a(this.f8608c));
                    C4113b.m9427a(m9457a(this.f8608c));
                    bufferedWriter.flush();
                    bufferedWriter.close();
                    httpsURLConnection.connect();
                    try {
                        InputStream inputStream2 = httpsURLConnection.getInputStream();
                        try {
                            responseCode = httpsURLConnection.getResponseCode();
                            if (200 == responseCode) {
                                try {
                                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                                } catch (IOException e13) {
                                    e = e13;
                                    bufferedReader = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    bufferedReader = null;
                                }
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        int i9 = bufferedReader.read();
                                        if (i9 == -1) {
                                            break;
                                        } else {
                                            stringBuffer.append((char) i9);
                                        }
                                    }
                                    this.f8609d = stringBuffer.toString();
                                    bufferedReader2 = bufferedReader;
                                } catch (IOException e14) {
                                    e = e14;
                                    inputStream = inputStream2;
                                    try {
                                        if (C4113b.f8587a) {
                                        }
                                        this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                        if (inputStream != null) {
                                            bufferedReader.close();
                                            inputStream.close();
                                        }
                                        httpsURLConnection.disconnect();
                                        if (outputStream != null) {
                                        }
                                        if (z9) {
                                        }
                                        if (this.f8609d == null) {
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        if (inputStream != null && bufferedReader != null) {
                                            bufferedReader.close();
                                            inputStream.close();
                                        }
                                        httpsURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = inputStream2;
                                    if (inputStream != null) {
                                    }
                                    httpsURLConnection.disconnect();
                                    throw th;
                                }
                            }
                            if (inputStream2 != null && bufferedReader2 != null) {
                                bufferedReader2.close();
                                inputStream2.close();
                            }
                            httpsURLConnection.disconnect();
                            z9 = true;
                        } catch (IOException e15) {
                            e = e15;
                            bufferedReader = null;
                            inputStream = inputStream2;
                            responseCode = -1;
                            if (C4113b.f8587a) {
                                e.printStackTrace();
                                C4113b.m9427a("httpsPost parse failed;" + e.getMessage());
                            }
                            this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,IOException:" + e.getMessage());
                            if (inputStream != null && bufferedReader != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            httpsURLConnection.disconnect();
                            if (outputStream != null) {
                            }
                            if (z9) {
                            }
                            if (this.f8609d == null) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            bufferedReader = null;
                            inputStream = inputStream2;
                            if (inputStream != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            httpsURLConnection.disconnect();
                            throw th;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        bufferedReader = null;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = null;
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e17) {
                            e = e17;
                            if (C4113b.f8587a) {
                            }
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    outputStream3 = outputStream;
                    if (outputStream3 != null) {
                        try {
                            outputStream3.close();
                        } catch (IOException e18) {
                            if (C4113b.f8587a) {
                                e18.printStackTrace();
                            }
                        }
                    }
                    throw th;
                }
            } catch (MalformedURLException e19) {
                e = e19;
                outputStream4 = outputStream;
                responseCode = -1;
                if (C4113b.f8587a) {
                    e.printStackTrace();
                }
                this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                if (outputStream4 != null) {
                    try {
                        outputStream4.close();
                    } catch (IOException e20) {
                        e = e20;
                        if (C4113b.f8587a) {
                        }
                    }
                }
                if (z9) {
                }
                if (this.f8609d == null) {
                }
            } catch (IOException e21) {
                e = e21;
                outputStream5 = outputStream;
                responseCode = -1;
                if (C4113b.f8587a) {
                    e.printStackTrace();
                }
                this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,IOException:" + e.getMessage());
                if (outputStream5 != null) {
                    try {
                        outputStream5.close();
                    } catch (IOException e22) {
                        e = e22;
                        if (C4113b.f8587a) {
                            e.printStackTrace();
                        }
                    }
                }
                if (z9) {
                }
                if (this.f8609d == null) {
                }
            } catch (Exception e23) {
                e = e23;
                outputStream2 = outputStream;
                responseCode = -1;
                if (C4113b.f8587a) {
                    e.printStackTrace();
                }
                this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,Exception:" + e.getMessage());
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException e24) {
                        e = e24;
                        if (C4113b.f8587a) {
                        }
                    }
                }
                if (z9) {
                }
                if (this.f8609d == null) {
                }
            }
        } catch (MalformedURLException e25) {
            e = e25;
            outputStream4 = outputStream;
            if (C4113b.f8587a) {
            }
            this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
            if (outputStream4 != null) {
            }
            if (z9) {
            }
            if (this.f8609d == null) {
            }
        } catch (IOException e26) {
            e = e26;
            outputStream5 = outputStream;
            if (C4113b.f8587a) {
            }
            this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,IOException:" + e.getMessage());
            if (outputStream5 != null) {
            }
            if (z9) {
            }
            if (this.f8609d == null) {
            }
        } catch (Exception e27) {
            e = e27;
            outputStream2 = outputStream;
            if (C4113b.f8587a) {
            }
            this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,Exception:" + e.getMessage());
            if (outputStream2 != null) {
            }
            if (z9) {
            }
            if (this.f8609d == null) {
            }
        }
        if (z9 || 200 == responseCode) {
            if (this.f8609d == null) {
                C4113b.m9427a("httpsPost failed,mResult is null");
                this.f8609d = ErrorMessage.m9395a(-1, "httpsPost failed,internal error");
                return;
            } else {
                C4113b.m9427a("httpsPost success end,parse result = " + this.f8609d);
                return;
            }
        }
        C4113b.m9427a("httpsPost failed,statusCode:" + responseCode);
        this.f8609d = ErrorMessage.m9395a(-11, "httpsPost failed,statusCode:" + responseCode);
    }

    /* renamed from: a */
    public boolean m9463a() {
        C4113b.m9427a("checkNetwork start");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f8606a.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                return false;
            }
            C4113b.m9427a("checkNetwork end");
            return true;
        } catch (Exception e10) {
            if (C4113b.f8587a) {
                e10.printStackTrace();
            }
            return false;
        }
    }
}
