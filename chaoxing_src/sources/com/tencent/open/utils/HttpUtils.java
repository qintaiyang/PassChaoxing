package com.tencent.open.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechUtility;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.connect.auth.QQToken;
import com.tencent.connect.p445a.C30318a;
import com.tencent.open.log.C30407d;
import com.tencent.open.log.SLog;
import com.tencent.open.p450a.C30385f;
import com.tencent.open.p450a.InterfaceC30386g;
import com.tencent.open.p451b.C30396h;
import com.tencent.tauth.IRequestListener;
import java.io.CharConversionException;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.NotActiveException;
import java.io.NotSerializableException;
import java.io.OptionalDataException;
import java.io.StreamCorruptedException;
import java.io.SyncFailedException;
import java.io.UTFDataFormatException;
import java.io.UnsupportedEncodingException;
import java.io.WriteAbortedException;
import java.lang.reflect.InvocationTargetException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.FileLockInterruptionException;
import java.nio.charset.MalformedInputException;
import java.nio.charset.UnmappableCharacterException;
import java.util.HashMap;
import java.util.InvalidPropertiesFormatException;
import java.util.Map;
import java.util.zip.ZipException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLKeyException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HttpUtils {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.tencent.open.utils.HttpUtils$a */
    public static class C30412a {

        /* renamed from: a */
        public final String f115784a;

        /* renamed from: b */
        public final int f115785b;

        private C30412a(String str, int i11) {
            this.f115784a = str;
            this.f115785b = i11;
        }
    }

    /* renamed from: a */
    private static void m123175a(Context context, QQToken qQToken, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (str.indexOf("add_share") > -1 || str.indexOf("upload_pic") > -1 || str.indexOf("add_topic") > -1 || str.indexOf("set_user_face") > -1 || str.indexOf("add_t") > -1 || str.indexOf("add_pic_t") > -1 || str.indexOf("add_pic_url") > -1 || str.indexOf("add_video") > -1) {
            C30318a.m122765a(context, qQToken, "requireApi", str);
        }
    }

    /* renamed from: b */
    private static Map<String, byte[]> m123177b(Bundle bundle) {
        HashMap map = new HashMap(0);
        if (bundle != null && bundle.size() != 0) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof byte[]) {
                    map.put(str, (byte[]) obj);
                }
            }
        }
        return map;
    }

    public static String encodeUrl(Bundle bundle) {
        return encodeUrl(m123174a(bundle));
    }

    public static C30412a getProxy(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return null;
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.getType() == 0) {
            String strM123176b = m123176b(context);
            int iM123172a = m123172a(context);
            if (!TextUtils.isEmpty(strM123176b) && iM123172a >= 0) {
                return new C30412a(strM123176b, iM123172a);
            }
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HttpStatusException extends Exception {
        public static final String ERROR_INFO = "http status code error:";
        public final int statusCode;

        public HttpStatusException(String str) {
            super(str);
            this.statusCode = -1;
        }

        public HttpStatusException(int i11) {
            super(ERROR_INFO + i11);
            this.statusCode = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NetworkUnavailableException extends Exception {
        public static final String ERROR_INFO = "network unavailable";

        public NetworkUnavailableException(String str) {
            super(str);
        }
    }

    public static int getErrorCodeFromException(IOException iOException) {
        if (iOException instanceof CharConversionException) {
            return -20;
        }
        if (iOException instanceof MalformedInputException) {
            return -21;
        }
        if (iOException instanceof UnmappableCharacterException) {
            return -22;
        }
        if (iOException instanceof ClosedChannelException) {
            return -24;
        }
        if (iOException instanceof EOFException) {
            return -26;
        }
        if (iOException instanceof FileLockInterruptionException) {
            return -27;
        }
        if (iOException instanceof FileNotFoundException) {
            return -28;
        }
        if (iOException instanceof HttpRetryException) {
            return -29;
        }
        if (iOException instanceof SocketTimeoutException) {
            return -8;
        }
        if (iOException instanceof InvalidPropertiesFormatException) {
            return -30;
        }
        if (iOException instanceof MalformedURLException) {
            return -3;
        }
        if (iOException instanceof InvalidClassException) {
            return -33;
        }
        if (iOException instanceof InvalidObjectException) {
            return -34;
        }
        if (iOException instanceof NotActiveException) {
            return -35;
        }
        if (iOException instanceof NotSerializableException) {
            return -36;
        }
        if (iOException instanceof OptionalDataException) {
            return -37;
        }
        if (iOException instanceof StreamCorruptedException) {
            return -38;
        }
        if (iOException instanceof WriteAbortedException) {
            return -39;
        }
        if (iOException instanceof ProtocolException) {
            return -40;
        }
        if (iOException instanceof SSLHandshakeException) {
            return -41;
        }
        if (iOException instanceof SSLKeyException) {
            return -42;
        }
        if (iOException instanceof SSLPeerUnverifiedException) {
            return -43;
        }
        if (iOException instanceof SSLProtocolException) {
            return -44;
        }
        if (iOException instanceof BindException) {
            return -45;
        }
        if (iOException instanceof ConnectException) {
            return -46;
        }
        if (iOException instanceof NoRouteToHostException) {
            return -47;
        }
        if (iOException instanceof PortUnreachableException) {
            return -48;
        }
        if (iOException instanceof SyncFailedException) {
            return -49;
        }
        if (iOException instanceof UTFDataFormatException) {
            return -50;
        }
        if (iOException instanceof UnknownHostException) {
            return -51;
        }
        if (iOException instanceof UnknownServiceException) {
            return -52;
        }
        if (iOException instanceof UnsupportedEncodingException) {
            return -53;
        }
        return iOException instanceof ZipException ? -54 : -2;
    }

    public static JSONObject request(QQToken qQToken, Context context, String str, Bundle bundle, String str2) throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException, HttpStatusException, NetworkUnavailableException {
        String str3;
        String str4;
        int i11;
        long jMo123032c;
        long jMo123031b;
        int i12;
        SLog.m123118i("openSDK_LOG.HttpUtils", "OpenApi request");
        if (!C30426n.m123297b(context)) {
            throw new NetworkUnavailableException(NetworkUnavailableException.ERROR_INFO);
        }
        if (str.toLowerCase().startsWith("http")) {
            str3 = str;
            str4 = str3;
        } else {
            str3 = C30423k.m123235a().m123236a(context, "https://openmobile.qq.com/") + str;
            str4 = C30423k.m123235a().m123236a(context, "https://openmobile.qq.com/") + str;
        }
        m123175a(context, qQToken, str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iM123233a = C30422j.m123224a(context, qQToken.getAppId()).m123233a("Common_HttpRetryCount");
        SLog.m123122v("OpenConfig_test", "config 1:Common_HttpRetryCount            config_value:" + iM123233a + "   appid:" + qQToken.getAppId() + "     url:" + str4);
        int i13 = iM123233a == 0 ? 3 : iM123233a;
        SLog.m123122v("OpenConfig_test", "config 1:Common_HttpRetryCount            result_value:" + i13 + "   appid:" + qQToken.getAppId() + "     url:" + str4);
        int i14 = 0;
        JSONObject jSONObject = null;
        while (true) {
            int i15 = i14 + 1;
            try {
                try {
                    try {
                        InterfaceC30386g interfaceC30386gM123173a = m123173a(str3, str2, bundle);
                        int iMo123033d = interfaceC30386gM123173a.mo123033d();
                        SLog.m123118i("openSDK_LOG.HttpUtils", "request statusCode " + iMo123033d);
                        if (iMo123033d != 200) {
                            C30396h.m123085a().m123088a(str4, jElapsedRealtime, 0L, 0L, iMo123033d);
                            throw new HttpStatusException(iMo123033d);
                        }
                        JSONObject jSONObjectM123304d = C30426n.m123304d(interfaceC30386gM123173a.mo123030a());
                        try {
                            try {
                                i12 = jSONObjectM123304d.getInt(SpeechUtility.TAG_RESOURCE_RET);
                            } catch (JSONException unused) {
                                i12 = -4;
                            }
                            jSONObject = jSONObjectM123304d;
                            i11 = i12;
                            jMo123032c = interfaceC30386gM123173a.mo123032c();
                            jMo123031b = interfaceC30386gM123173a.mo123031b();
                            break;
                        } catch (SocketTimeoutException e11) {
                            e = e11;
                            jSONObject = jSONObjectM123304d;
                            e.printStackTrace();
                            i11 = -8;
                            jMo123032c = 0;
                            jMo123031b = 0;
                            if (i15 >= i13) {
                                C30396h.m123085a().m123088a(str4, jElapsedRealtime, 0L, 0L, -8);
                                throw e;
                            }
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            if (i15 >= i13) {
                                C30396h.m123085a().m123088a(str4, jElapsedRealtime, jMo123032c, jMo123031b, i11);
                                return jSONObject;
                            }
                            i14 = i15;
                        }
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                        C30396h.m123085a().m123088a(str4, jElapsedRealtime, 0L, 0L, -4);
                        throw e12;
                    }
                } catch (SocketTimeoutException e13) {
                    e = e13;
                }
                i14 = i15;
            } catch (MalformedURLException e14) {
                e14.printStackTrace();
                C30396h.m123085a().m123088a(str4, jElapsedRealtime, 0L, 0L, -3);
                throw e14;
            } catch (IOException e15) {
                e15.printStackTrace();
                C30396h.m123085a().m123088a(str4, jElapsedRealtime, 0L, 0L, getErrorCodeFromException(e15));
                throw e15;
            }
        }
        C30396h.m123085a().m123088a(str4, jElapsedRealtime, jMo123032c, jMo123031b, i11);
        return jSONObject;
    }

    public static void requestAsync(final QQToken qQToken, final Context context, final String str, final Bundle bundle, final String str2, final IRequestListener iRequestListener) {
        SLog.m123118i("openSDK_LOG.HttpUtils", "OpenApi requestAsync");
        C30425m.m123263a(new Runnable() { // from class: com.tencent.open.utils.HttpUtils.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    JSONObject jSONObjectRequest = HttpUtils.request(qQToken, context, str, bundle, str2);
                    IRequestListener iRequestListener2 = iRequestListener;
                    if (iRequestListener2 != null) {
                        iRequestListener2.onComplete(jSONObjectRequest);
                        SLog.m123118i("openSDK_LOG.HttpUtils", "OpenApi onComplete");
                    }
                } catch (HttpStatusException e11) {
                    IRequestListener iRequestListener3 = iRequestListener;
                    if (iRequestListener3 != null) {
                        iRequestListener3.onHttpStatusException(e11);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync onHttpStatusException" + e11.toString());
                    }
                } catch (NetworkUnavailableException e12) {
                    IRequestListener iRequestListener4 = iRequestListener;
                    if (iRequestListener4 != null) {
                        iRequestListener4.onNetworkUnavailableException(e12);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync onNetworkUnavailableException" + e12.toString());
                    }
                } catch (MalformedURLException e13) {
                    IRequestListener iRequestListener5 = iRequestListener;
                    if (iRequestListener5 != null) {
                        iRequestListener5.onMalformedURLException(e13);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync MalformedURLException" + e13.toString());
                    }
                } catch (SocketTimeoutException e14) {
                    IRequestListener iRequestListener6 = iRequestListener;
                    if (iRequestListener6 != null) {
                        iRequestListener6.onSocketTimeoutException(e14);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync onSocketTimeoutException" + e14.toString());
                    }
                } catch (IOException e15) {
                    IRequestListener iRequestListener7 = iRequestListener;
                    if (iRequestListener7 != null) {
                        iRequestListener7.onIOException(e15);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync IOException" + e15.toString());
                    }
                } catch (JSONException e16) {
                    IRequestListener iRequestListener8 = iRequestListener;
                    if (iRequestListener8 != null) {
                        iRequestListener8.onJSONException(e16);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync JSONException" + e16.toString());
                    }
                } catch (Exception e17) {
                    IRequestListener iRequestListener9 = iRequestListener;
                    if (iRequestListener9 != null) {
                        iRequestListener9.onUnknowException(e17);
                        SLog.m123116e("openSDK_LOG.HttpUtils", "OpenApi requestAsync onUnknowException" + e17.toString());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private HttpUtils() {
    }

    public static String encodeUrl(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb2 = new StringBuilder();
            boolean z11 = true;
            for (String str : map.keySet()) {
                if (z11) {
                    z11 = false;
                } else {
                    sb2.append("&");
                }
                sb2.append(URLEncoder.encode(str));
                sb2.append("=");
                sb2.append(URLEncoder.encode(map.get(str)));
            }
            return sb2.toString();
        }
        return "";
    }

    /* renamed from: b */
    private static String m123176b(Context context) {
        return System.getProperty("http.proxyHost");
    }

    /* renamed from: a */
    private static InterfaceC30386g m123173a(String str, String str2, Bundle bundle) throws IOException {
        Bundle bundle2;
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        if (str2.equalsIgnoreCase("GET")) {
            Map<String, String> mapM123174a = m123174a(bundle2);
            Bundle bundleM123163b = C30407d.m123163b(bundle2);
            if (bundleM123163b != bundle2) {
                SLog.m123118i("openSDK_LOG.HttpUtils", "-->openUrl encodedParam =" + bundleM123163b.toString() + " -- url = " + str);
            } else {
                SLog.m123118i("openSDK_LOG.HttpUtils", "-->openUrl encodedParam =" + mapM123174a.toString() + " -- url = " + str);
            }
            return C30385f.m123036a().m123040a(str, mapM123174a);
        }
        if (str2.equalsIgnoreCase("POST")) {
            Map<String, String> mapM123174a2 = m123174a(bundle2);
            Map<String, byte[]> mapM123177b = m123177b(bundle2);
            if (mapM123177b != null && mapM123177b.size() != 0) {
                SLog.m123124w("openSDK_LOG.HttpUtils", "openUrl: has binary " + mapM123177b.size());
                return C30385f.m123036a().m123041a(str, mapM123174a2, mapM123177b);
            }
            return C30385f.m123036a().m123044b(str, mapM123174a2);
        }
        SLog.m123116e("openSDK_LOG.HttpUtils", "openUrl: http method " + str2 + " is not supported.");
        throw new IOException("http method is not supported.");
    }

    /* renamed from: a */
    private static Map<String, String> m123174a(Bundle bundle) {
        HashMap map = new HashMap();
        if (bundle != null && bundle.size() != 0) {
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (!(obj instanceof String) && !(obj instanceof String[])) {
                    SLog.m123124w("openSDK_LOG.HttpUtils", "parseBundleToMap: the type " + obj.getClass() + " is unsupported");
                } else if (obj instanceof String[]) {
                    String[] strArr = (String[]) obj;
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < strArr.length; i11++) {
                        if (i11 != 0) {
                            sb2.append(",");
                        }
                        sb2.append(strArr[i11]);
                    }
                    map.put(str, sb2.toString());
                } else {
                    map.put(str, (String) obj);
                }
            }
        }
        return map;
    }

    /* renamed from: a */
    private static int m123172a(Context context) {
        String property = System.getProperty("http.proxyPort");
        if (TextUtils.isEmpty(property)) {
            return -1;
        }
        try {
            return Integer.parseInt(property);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
