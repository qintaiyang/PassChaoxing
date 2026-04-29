package com.baidu.mapapi.http;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.JNIInitializer;
import com.baidu.mapapi.common.Logger;
import com.baidu.mapsdkplatform.comapi.util.C5021f;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpClient {
    public static boolean isHttpsEnable = true;

    /* renamed from: a */
    private String f12357a = null;

    /* renamed from: b */
    private String f12358b = null;

    /* renamed from: c */
    HttpURLConnection f12359c;

    /* renamed from: d */
    private int f12360d;

    /* renamed from: e */
    private int f12361e;

    /* renamed from: f */
    private String f12362f;

    /* renamed from: g */
    private ProtoResultCallback f12363g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum HttpStateError {
        NO_ERROR,
        NETWORK_ERROR,
        INNER_ERROR,
        REQUEST_ERROR,
        SERVER_ERROR
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class ProtoResultCallback {
        public abstract void onFailed(HttpStateError httpStateError);

        public abstract void onSuccess(String str);
    }

    public boolean checkNetwork() {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) JNIInitializer.getCachedContext().getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                return networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isAvailable();
        } catch (Exception e11) {
            if (Logger.debugEnable()) {
                e11.printStackTrace();
            } else {
                Logger.logW("HttpClient", e11.getMessage());
            }
            e11.printStackTrace();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.http.HttpClient$a */
    public static class C4833a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession);
        }
    }

    /* renamed from: a */
    private HttpURLConnection m14223a() throws ProtocolException {
        HttpURLConnection httpURLConnection;
        try {
            URL url = new URL(this.f12357a);
            if (isHttpsEnable) {
                HttpsURLConnection httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                httpsURLConnection.setHostnameVerifier(new C4833a());
                httpURLConnection = httpsURLConnection;
            } else {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            }
            httpURLConnection.setRequestMethod(this.f12362f);
            httpURLConnection.setDoOutput(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setConnectTimeout(this.f12360d);
            httpURLConnection.setReadTimeout(this.f12361e);
            return httpURLConnection;
        } catch (Exception e11) {
            Log.e("HttpClient", "url connect failed");
            if (Logger.debugEnable()) {
                e11.printStackTrace();
                return null;
            }
            Logger.logW("HttpClient", e11.getMessage());
            return null;
        }
    }

    public static String getAuthToken() {
        return C5021f.f14236F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0118 A[Catch: all -> 0x006d, TryCatch #5 {all -> 0x006d, blocks: (B:20:0x005c, B:21:0x0061, B:23:0x0068, B:28:0x0073, B:66:0x0112, B:68:0x0118, B:70:0x0123, B:69:0x011c), top: B:91:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011c A[Catch: all -> 0x006d, TryCatch #5 {all -> 0x006d, blocks: (B:20:0x005c, B:21:0x0061, B:23:0x0068, B:28:0x0073, B:66:0x0112, B:68:0x0118, B:70:0x0123, B:69:0x011c), top: B:91:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013e A[Catch: Exception -> 0x0082, TryCatch #6 {Exception -> 0x0082, blocks: (B:14:0x0039, B:30:0x007b, B:33:0x0085, B:35:0x0089, B:80:0x0146, B:81:0x014c, B:83:0x0150, B:84:0x0153, B:73:0x0134, B:74:0x013a, B:76:0x013e, B:61:0x0106, B:63:0x010a), top: B:94:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0150 A[Catch: Exception -> 0x0082, TryCatch #6 {Exception -> 0x0082, blocks: (B:14:0x0039, B:30:0x007b, B:33:0x0085, B:35:0x0089, B:80:0x0146, B:81:0x014c, B:83:0x0150, B:84:0x0153, B:73:0x0134, B:74:0x013a, B:76:0x013e, B:61:0x0106, B:63:0x010a), top: B:94:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void request(String str) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        InputStream inputStream;
        InputStream inputStream2;
        Exception e11;
        InputStream inputStream3;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        ?? responseCode;
        this.f12357a = str;
        if (!checkNetwork()) {
            this.f12363g.onFailed(HttpStateError.NETWORK_ERROR);
            return;
        }
        HttpURLConnection httpURLConnectionM14223a = m14223a();
        this.f12359c = httpURLConnectionM14223a;
        if (httpURLConnectionM14223a == null) {
            Log.e("HttpClient", "url connection failed");
            this.f12363g.onFailed(HttpStateError.INNER_ERROR);
            return;
        }
        if (TextUtils.isEmpty(this.f12357a)) {
            this.f12363g.onFailed(HttpStateError.REQUEST_ERROR);
            return;
        }
        try {
            this.f12359c.connect();
            try {
                responseCode = this.f12359c.getResponseCode();
            } catch (Exception e12) {
                e = e12;
                inputStream2 = null;
            } catch (Throwable th3) {
                bufferedReader = null;
                th2 = th3;
                inputStream = null;
            }
            try {
                if (200 != responseCode) {
                    Log.e("HttpClient", "responseCode is: " + ((int) responseCode));
                    HttpStateError httpStateError = responseCode >= 500 ? HttpStateError.SERVER_ERROR : responseCode >= 400 ? HttpStateError.REQUEST_ERROR : HttpStateError.INNER_ERROR;
                    if (Logger.debugEnable()) {
                        Logger.logW("HttpClient", this.f12359c.getErrorStream().toString());
                    } else {
                        Logger.logW("HttpClient", "Get response from server failed, http response code=" + ((int) responseCode) + ", error=" + httpStateError);
                    }
                    this.f12363g.onFailed(httpStateError);
                    HttpURLConnection httpURLConnection3 = this.f12359c;
                    if (httpURLConnection3 != null) {
                        httpURLConnection3.disconnect();
                        return;
                    }
                    return;
                }
                inputStream3 = this.f12359c.getInputStream();
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream3, "UTF-8"));
                try {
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
                        this.f12358b = stringBuffer.toString();
                        if (inputStream3 != null) {
                            bufferedReader.close();
                            inputStream3.close();
                        }
                        HttpURLConnection httpURLConnection4 = this.f12359c;
                        if (httpURLConnection4 != null) {
                            httpURLConnection4.disconnect();
                        }
                        this.f12363g.onSuccess(this.f12358b);
                    } catch (Exception e13) {
                        e11 = e13;
                        inputStream3 = inputStream3;
                        if (Logger.debugEnable()) {
                            Logger.logW("HttpClient", e11.getMessage());
                        } else {
                            e11.printStackTrace();
                        }
                        Log.e("HttpClient", "Catch exception. INNER_ERROR", e11);
                        this.f12363g.onFailed(HttpStateError.INNER_ERROR);
                        if (inputStream3 != null && bufferedReader != null) {
                            bufferedReader.close();
                            inputStream3.close();
                        }
                        httpURLConnection2 = this.f12359c;
                        if (httpURLConnection2 == null) {
                            httpURLConnection2.disconnect();
                        }
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    inputStream = inputStream3;
                    if (inputStream != null && bufferedReader != null) {
                        bufferedReader.close();
                        inputStream.close();
                    }
                    httpURLConnection = this.f12359c;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th2;
                }
            } catch (Exception e14) {
                inputStream2 = responseCode;
                e = e14;
                InputStream inputStream4 = inputStream2;
                bufferedReader = null;
                e11 = e;
                inputStream3 = inputStream4;
                if (Logger.debugEnable()) {
                }
                Log.e("HttpClient", "Catch exception. INNER_ERROR", e11);
                this.f12363g.onFailed(HttpStateError.INNER_ERROR);
                if (inputStream3 != null) {
                    bufferedReader.close();
                    inputStream3.close();
                }
                httpURLConnection2 = this.f12359c;
                if (httpURLConnection2 == null) {
                }
            } catch (Throwable th5) {
                bufferedReader = null;
                th2 = th5;
                inputStream = responseCode;
                if (inputStream != null) {
                    bufferedReader.close();
                    inputStream.close();
                }
                httpURLConnection = this.f12359c;
                if (httpURLConnection != null) {
                }
                throw th2;
            }
        } catch (Exception e15) {
            if (Logger.debugEnable()) {
                e15.printStackTrace();
            } else {
                Logger.logW("HttpClient", e15.getMessage());
            }
            Log.e("HttpClient", "Catch connection exception, INNER_ERROR", e15);
            this.f12363g.onFailed(HttpStateError.INNER_ERROR);
        }
    }

    public void setMaxTimeOut(int i11) {
        this.f12360d = i11;
    }

    public void setReadTimeOut(int i11) {
        this.f12361e = i11;
    }

    public HttpClient(String str, ProtoResultCallback protoResultCallback) {
        this.f12362f = str;
        this.f12363g = protoResultCallback;
    }

    public static String getPhoneInfo() {
        return C5021f.m15219h();
    }
}
