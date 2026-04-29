package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.ssl.hostname.StrictHostnameVerifier;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.huawei.hms.hatool.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27462w {
    /* renamed from: a */
    public static C27442n0 m110481a(String str, byte[] bArr, Map<String, String> map) {
        return m110482a(str, bArr, map, "POST");
    }

    /* renamed from: b */
    private static String m110485b(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                return C27434k1.m110290a(inputStream);
            } catch (IOException unused) {
                C27460v.m110479f("hmsSdk", "When Response Content From Connection inputStream operation exception! " + httpURLConnection.getResponseCode());
                C27434k1.m110291a((Closeable) inputStream);
                return "";
            }
        } finally {
            C27434k1.m110291a((Closeable) inputStream);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hatool.w$a */
    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015a  */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.io.BufferedOutputStream, java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.Closeable] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27442n0 m110482a(String str, byte[] bArr, Map<String, String> map, String str2) throws Throwable {
        HttpURLConnection httpURLConnectionM110483a;
        ?? bufferedOutputStream;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        HttpURLConnection httpURLConnection3;
        HttpURLConnection httpURLConnection4;
        HttpURLConnection httpURLConnection5;
        HttpURLConnection httpURLConnection6;
        HttpURLConnection httpURLConnection7;
        if (TextUtils.isEmpty(str)) {
            return new C27442n0(-100, "");
        }
        String str3 = null;
        int responseCode = -102;
        try {
            try {
                httpURLConnectionM110483a = m110483a(str, bArr.length, (Map<String, String>) map, str2);
                try {
                    if (httpURLConnectionM110483a == null) {
                        C27442n0 c27442n0 = new C27442n0(-101, "");
                        C27434k1.m110291a((Closeable) null);
                        C27434k1.m110291a((Closeable) null);
                        if (httpURLConnectionM110483a != null) {
                            C27434k1.m110294a(httpURLConnectionM110483a);
                        }
                        return c27442n0;
                    }
                    map = httpURLConnectionM110483a.getOutputStream();
                    try {
                        bufferedOutputStream = new BufferedOutputStream(map);
                    } catch (a unused) {
                        bufferedOutputStream = 0;
                        httpURLConnection7 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                        C27442n0 c27442n02 = new C27442n0(-101, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection7 != null) {
                            C27434k1.m110294a(httpURLConnection7);
                        }
                        return c27442n02;
                    } catch (SecurityException unused2) {
                        bufferedOutputStream = 0;
                        httpURLConnection6 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                        C27442n0 c27442n03 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection6 != null) {
                            C27434k1.m110294a(httpURLConnection6);
                        }
                        return c27442n03;
                    } catch (ConnectException unused3) {
                        bufferedOutputStream = 0;
                        httpURLConnection5 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Network is unreachable or Connection refused");
                        C27442n0 c27442n04 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection5 != null) {
                            C27434k1.m110294a(httpURLConnection5);
                        }
                        return c27442n04;
                    } catch (UnknownHostException unused4) {
                        bufferedOutputStream = 0;
                        httpURLConnection4 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "No address associated with hostname or No network");
                        C27442n0 c27442n05 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection4 != null) {
                            C27434k1.m110294a(httpURLConnection4);
                        }
                        return c27442n05;
                    } catch (SSLHandshakeException unused5) {
                        bufferedOutputStream = 0;
                        httpURLConnection3 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Chain validation failed,Certificate expired");
                        C27442n0 c27442n06 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection3 != null) {
                            C27434k1.m110294a(httpURLConnection3);
                        }
                        return c27442n06;
                    } catch (SSLPeerUnverifiedException unused6) {
                        bufferedOutputStream = 0;
                        httpURLConnection2 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                        C27442n0 c27442n07 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection2 != null) {
                            C27434k1.m110294a(httpURLConnection2);
                        }
                        return c27442n07;
                    } catch (IOException unused7) {
                        bufferedOutputStream = 0;
                        httpURLConnection = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                        C27442n0 c27442n08 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection != null) {
                            C27434k1.m110294a(httpURLConnection);
                        }
                        return c27442n08;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedOutputStream = str3;
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnectionM110483a != null) {
                            C27434k1.m110294a(httpURLConnectionM110483a);
                        }
                        throw th;
                    }
                    try {
                        bufferedOutputStream.write(bArr);
                        bufferedOutputStream.flush();
                        responseCode = httpURLConnectionM110483a.getResponseCode();
                        C27442n0 c27442n09 = new C27442n0(responseCode, m110485b(httpURLConnectionM110483a));
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        C27434k1.m110294a(httpURLConnectionM110483a);
                        return c27442n09;
                    } catch (a unused8) {
                        httpURLConnection7 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                        C27442n0 c27442n022 = new C27442n0(-101, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection7 != null) {
                        }
                        return c27442n022;
                    } catch (SecurityException unused9) {
                        httpURLConnection6 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                        C27442n0 c27442n032 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection6 != null) {
                        }
                        return c27442n032;
                    } catch (ConnectException unused10) {
                        httpURLConnection5 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Network is unreachable or Connection refused");
                        C27442n0 c27442n042 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection5 != null) {
                        }
                        return c27442n042;
                    } catch (UnknownHostException unused11) {
                        httpURLConnection4 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "No address associated with hostname or No network");
                        C27442n0 c27442n052 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection4 != null) {
                        }
                        return c27442n052;
                    } catch (SSLHandshakeException unused12) {
                        httpURLConnection3 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Chain validation failed,Certificate expired");
                        C27442n0 c27442n062 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection3 != null) {
                        }
                        return c27442n062;
                    } catch (SSLPeerUnverifiedException unused13) {
                        httpURLConnection2 = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                        C27442n0 c27442n072 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection2 != null) {
                        }
                        return c27442n072;
                    } catch (IOException unused14) {
                        httpURLConnection = httpURLConnectionM110483a;
                        C27460v.m110479f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                        C27442n0 c27442n082 = new C27442n0(responseCode, "");
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnection != null) {
                        }
                        return c27442n082;
                    } catch (Throwable th3) {
                        th = th3;
                        C27434k1.m110291a((Closeable) bufferedOutputStream);
                        C27434k1.m110291a((Closeable) map);
                        if (httpURLConnectionM110483a != null) {
                        }
                        throw th;
                    }
                } catch (a unused15) {
                    map = 0;
                } catch (ConnectException unused16) {
                    map = 0;
                } catch (UnknownHostException unused17) {
                    map = 0;
                } catch (SSLHandshakeException unused18) {
                    map = 0;
                } catch (SSLPeerUnverifiedException unused19) {
                    map = 0;
                } catch (IOException unused20) {
                    map = 0;
                } catch (SecurityException unused21) {
                    map = 0;
                } catch (Throwable th4) {
                    th = th4;
                    map = 0;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnectionM110483a = null;
                str3 = str2;
            }
        } catch (a unused22) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (SecurityException unused23) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (ConnectException unused24) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (UnknownHostException unused25) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (SSLHandshakeException unused26) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (SSLPeerUnverifiedException unused27) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (IOException unused28) {
            httpURLConnectionM110483a = null;
            map = 0;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnectionM110483a = null;
            map = 0;
        }
    }

    /* renamed from: a */
    private static HttpURLConnection m110483a(String str, int i11, Map<String, String> map, String str2) throws ProtocolException, a, IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            C27460v.m110471b("hmsSdk", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
        m110484a(httpURLConnection);
        httpURLConnection.setRequestMethod(str2);
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(i11));
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map != null && map.size() >= 1) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && !TextUtils.isEmpty(key)) {
                    httpURLConnection.setRequestProperty(key, entry.getValue());
                }
            }
        }
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m110484a(HttpURLConnection httpURLConnection) throws a, IllegalArgumentException {
        String str;
        SecureSSLSocketFactory secureSSLSocketFactory;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                secureSSLSocketFactory = SecureSSLSocketFactory.getInstance(AbstractC27451q0.m110400i());
            } catch (IOException unused) {
                str = "getSocketFactory(): IO Exception!";
                C27460v.m110479f("hmsSdk", str);
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (IllegalAccessException unused2) {
                str = "getSocketFactory(): Illegal Access Exception ";
                C27460v.m110479f("hmsSdk", str);
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (KeyStoreException unused3) {
                str = "getSocketFactory(): Key Store exception";
                C27460v.m110479f("hmsSdk", str);
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (NoSuchAlgorithmException unused4) {
                str = "getSocketFactory(): Algorithm Exception!";
                C27460v.m110479f("hmsSdk", str);
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            } catch (GeneralSecurityException unused5) {
                str = "getSocketFactory(): General Security Exception";
                C27460v.m110479f("hmsSdk", str);
                secureSSLSocketFactory = null;
                if (secureSSLSocketFactory != null) {
                }
            }
            if (secureSSLSocketFactory != null) {
                throw new a("No ssl socket factory set");
            }
            httpsURLConnection.setSSLSocketFactory(secureSSLSocketFactory);
            httpsURLConnection.setHostnameVerifier(new StrictHostnameVerifier());
        }
    }
}
