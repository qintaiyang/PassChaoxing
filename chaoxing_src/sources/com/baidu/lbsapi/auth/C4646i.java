package com.baidu.lbsapi.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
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
import p584ft.C33144d;

@NBSInstrumented
/* renamed from: com.baidu.lbsapi.auth.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4646i {

    /* renamed from: a */
    private Context f10333a;

    /* renamed from: e */
    private String f10337e;

    /* renamed from: g */
    private String f10339g;

    /* renamed from: h */
    private String f10340h;

    /* renamed from: b */
    private String f10334b = null;

    /* renamed from: c */
    private HashMap f10335c = null;

    /* renamed from: d */
    private String f10336d = null;

    /* renamed from: f */
    private int f10338f = -1;

    /* renamed from: a */
    private String m12736a(Context context) {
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
        } catch (Exception e11) {
            if (C4639b.f10314a) {
                e11.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: b */
    private HashMap m12741b(HashMap map) {
        HashMap map2 = new HashMap();
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            String string = ((String) it.next()).toString();
            map2.put(string, map.get(string));
        }
        return map2;
    }

    public C4646i(Context context) {
        this.f10333a = context;
    }

    /* renamed from: a */
    private static String m12738a(HashMap map) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = true;
        for (Map.Entry entry : map.entrySet()) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append("&");
            }
            sb2.append(URLEncoder.encode((String) entry.getKey(), "UTF-8"));
            sb2.append("=");
            sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private HttpsURLConnection m12742b() throws IOException {
        String str;
        URLConnection uRLConnectionOpenConnection;
        URLConnection uRLConnectionOpenConnection2;
        try {
            URL url = new URL(this.f10334b);
            C4639b.m12708a("https URL: " + this.f10334b);
            String strM12736a = m12736a(this.f10333a);
            if (strM12736a != null && !strM12736a.equals("")) {
                if (TextUtils.isEmpty(this.f10337e) || this.f10338f == -1) {
                    C4639b.m12708a("checkNetwork = " + strM12736a);
                    if ("cmwap".equals(strM12736a)) {
                        uRLConnectionOpenConnection2 = url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.172", 80)));
                    } else {
                        if (!"ctwap".equals(strM12736a)) {
                            uRLConnectionOpenConnection = NBSInstrumentation.openConnection(url.openConnection());
                            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
                            httpsURLConnection.setHostnameVerifier(new C4648k(this));
                            httpsURLConnection.setDoInput(true);
                            httpsURLConnection.setDoOutput(true);
                            httpsURLConnection.setRequestMethod("POST");
                            httpsURLConnection.setConnectTimeout(C33144d.f127404d);
                            httpsURLConnection.setReadTimeout(C33144d.f127404d);
                            return httpsURLConnection;
                        }
                        uRLConnectionOpenConnection2 = url.openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("10.0.0.200", 80)));
                    }
                } else {
                    C4639b.m12708a("Proxy mProxyHost: = " + this.f10337e + " mProxyPort: " + this.f10338f);
                    Proxy proxy = new Proxy(Proxy.Type.SOCKS, new InetSocketAddress(this.f10337e, this.f10338f));
                    Authenticator.setDefault(new C4647j(this));
                    uRLConnectionOpenConnection2 = url.openConnection(proxy);
                }
                uRLConnectionOpenConnection = NBSInstrumentation.openConnectionWithProxy(uRLConnectionOpenConnection2);
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) uRLConnectionOpenConnection;
                httpsURLConnection2.setHostnameVerifier(new C4648k(this));
                httpsURLConnection2.setDoInput(true);
                httpsURLConnection2.setDoOutput(true);
                httpsURLConnection2.setRequestMethod("POST");
                httpsURLConnection2.setConnectTimeout(C33144d.f127404d);
                httpsURLConnection2.setReadTimeout(C33144d.f127404d);
                return httpsURLConnection2;
            }
            C4639b.m12710c("Current network is not available.");
            this.f10336d = ErrorMessage.m12676a(-10, "Current network is not available.");
            return null;
        } catch (MalformedURLException e11) {
            if (C4639b.f10314a) {
                e11.printStackTrace();
                C4639b.m12708a(e11.getMessage());
            }
            str = "Auth server could not be parsed as a URL.";
            this.f10336d = ErrorMessage.m12676a(-11, str);
            return null;
        } catch (Exception e12) {
            if (C4639b.f10314a) {
                e12.printStackTrace();
                C4639b.m12708a(e12.getMessage());
            }
            str = "Init httpsurlconnection failed.";
            this.f10336d = ErrorMessage.m12676a(-11, str);
            return null;
        }
    }

    /* renamed from: a */
    public String m12743a(HashMap map, String str, int i11, String str2, String str3) throws Throwable {
        HashMap mapM12741b = m12741b(map);
        this.f10335c = mapM12741b;
        this.f10334b = (String) mapM12741b.get("url");
        this.f10337e = str;
        this.f10338f = i11;
        this.f10339g = str2;
        this.f10340h = str3;
        HttpsURLConnection httpsURLConnectionM12742b = m12742b();
        if (httpsURLConnectionM12742b == null) {
            C4639b.m12710c("syncConnect failed,httpsURLConnection is null");
        } else {
            m12739a(httpsURLConnectionM12742b);
        }
        return this.f10336d;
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
    private void m12739a(HttpsURLConnection httpsURLConnection) throws Throwable {
        int responseCode;
        OutputStream outputStream;
        BufferedReader bufferedReader;
        C4639b.m12708a("https Post start,url:" + this.f10334b);
        if (this.f10335c == null) {
            this.f10336d = ErrorMessage.m12677a("httpsPost request paramters is null.");
            return;
        }
        OutputStream outputStream2 = null;
        BufferedReader bufferedReader2 = null;
        inputStream = null;
        InputStream inputStream = null;
        OutputStream outputStream3 = null;
        OutputStream outputStream4 = null;
        OutputStream outputStream5 = null;
        boolean z11 = false;
        try {
            try {
                outputStream = httpsURLConnection.getOutputStream();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MalformedURLException e11) {
            e = e11;
        } catch (IOException e12) {
            e = e12;
        } catch (Exception e13) {
            e = e13;
        }
        try {
            try {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                    bufferedWriter.write(m12738a(this.f10335c));
                    C4639b.m12708a(m12738a(this.f10335c));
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
                                } catch (IOException e14) {
                                    e = e14;
                                    bufferedReader = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    bufferedReader = null;
                                }
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        int i11 = bufferedReader.read();
                                        if (i11 == -1) {
                                            break;
                                        } else {
                                            stringBuffer.append((char) i11);
                                        }
                                    }
                                    this.f10336d = stringBuffer.toString();
                                    bufferedReader2 = bufferedReader;
                                } catch (IOException e15) {
                                    e = e15;
                                    inputStream = inputStream2;
                                    try {
                                        if (C4639b.f10314a) {
                                        }
                                        this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,IOException:" + e.getMessage());
                                        if (inputStream != null) {
                                            bufferedReader.close();
                                            inputStream.close();
                                        }
                                        httpsURLConnection.disconnect();
                                        if (outputStream != null) {
                                        }
                                        if (z11) {
                                        }
                                        if (this.f10336d == null) {
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        if (inputStream != null && bufferedReader != null) {
                                            bufferedReader.close();
                                            inputStream.close();
                                        }
                                        httpsURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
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
                            z11 = true;
                        } catch (IOException e16) {
                            e = e16;
                            bufferedReader = null;
                            inputStream = inputStream2;
                            responseCode = -1;
                            if (C4639b.f10314a) {
                                e.printStackTrace();
                                C4639b.m12708a("httpsPost parse failed;" + e.getMessage());
                            }
                            this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,IOException:" + e.getMessage());
                            if (inputStream != null && bufferedReader != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            httpsURLConnection.disconnect();
                            if (outputStream != null) {
                            }
                            if (z11) {
                            }
                            if (this.f10336d == null) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            bufferedReader = null;
                            inputStream = inputStream2;
                            if (inputStream != null) {
                                bufferedReader.close();
                                inputStream.close();
                            }
                            httpsURLConnection.disconnect();
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        bufferedReader = null;
                    } catch (Throwable th7) {
                        th = th7;
                        bufferedReader = null;
                    }
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e18) {
                            e = e18;
                            if (C4639b.f10314a) {
                            }
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    outputStream3 = outputStream;
                    if (outputStream3 != null) {
                        try {
                            outputStream3.close();
                        } catch (IOException e19) {
                            if (C4639b.f10314a) {
                                e19.printStackTrace();
                            }
                        }
                    }
                    throw th;
                }
            } catch (MalformedURLException e21) {
                e = e21;
                outputStream4 = outputStream;
                responseCode = -1;
                if (C4639b.f10314a) {
                    e.printStackTrace();
                }
                this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
                if (outputStream4 != null) {
                    try {
                        outputStream4.close();
                    } catch (IOException e22) {
                        e = e22;
                        if (C4639b.f10314a) {
                        }
                    }
                }
                if (z11) {
                }
                if (this.f10336d == null) {
                }
            } catch (IOException e23) {
                e = e23;
                outputStream5 = outputStream;
                responseCode = -1;
                if (C4639b.f10314a) {
                    e.printStackTrace();
                }
                this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,IOException:" + e.getMessage());
                if (outputStream5 != null) {
                    try {
                        outputStream5.close();
                    } catch (IOException e24) {
                        e = e24;
                        if (C4639b.f10314a) {
                            e.printStackTrace();
                        }
                    }
                }
                if (z11) {
                }
                if (this.f10336d == null) {
                }
            } catch (Exception e25) {
                e = e25;
                outputStream2 = outputStream;
                responseCode = -1;
                if (C4639b.f10314a) {
                    e.printStackTrace();
                }
                this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,Exception:" + e.getMessage());
                if (outputStream2 != null) {
                    try {
                        outputStream2.close();
                    } catch (IOException e26) {
                        e = e26;
                        if (C4639b.f10314a) {
                        }
                    }
                }
                if (z11) {
                }
                if (this.f10336d == null) {
                }
            }
        } catch (MalformedURLException e27) {
            e = e27;
            outputStream4 = outputStream;
            if (C4639b.f10314a) {
            }
            this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,MalformedURLException:" + e.getMessage());
            if (outputStream4 != null) {
            }
            if (z11) {
            }
            if (this.f10336d == null) {
            }
        } catch (IOException e28) {
            e = e28;
            outputStream5 = outputStream;
            if (C4639b.f10314a) {
            }
            this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,IOException:" + e.getMessage());
            if (outputStream5 != null) {
            }
            if (z11) {
            }
            if (this.f10336d == null) {
            }
        } catch (Exception e29) {
            e = e29;
            outputStream2 = outputStream;
            if (C4639b.f10314a) {
            }
            this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,Exception:" + e.getMessage());
            if (outputStream2 != null) {
            }
            if (z11) {
            }
            if (this.f10336d == null) {
            }
        }
        if (z11 || 200 == responseCode) {
            if (this.f10336d == null) {
                C4639b.m12708a("httpsPost failed,mResult is null");
                this.f10336d = ErrorMessage.m12676a(-1, "httpsPost failed,internal error");
                return;
            } else {
                C4639b.m12708a("httpsPost success end,parse result = " + this.f10336d);
                return;
            }
        }
        C4639b.m12708a("httpsPost failed,statusCode:" + responseCode);
        this.f10336d = ErrorMessage.m12676a(-11, "httpsPost failed,statusCode:" + responseCode);
    }

    /* renamed from: a */
    public boolean m12744a() {
        C4639b.m12708a("checkNetwork start");
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f10333a.getSystemService("connectivity");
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
            C4639b.m12708a("checkNetwork end");
            return true;
        } catch (Exception e11) {
            if (C4639b.f10314a) {
                e11.printStackTrace();
            }
            return false;
        }
    }
}
