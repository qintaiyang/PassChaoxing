package io.agora.utils;

import android.text.TextUtils;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import io.agora.base.internal.CalledByNative;
import io.agora.base.internal.Logging;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NetUtil {
    private static final String TAG = "NetUtil";

    public static boolean checkUrlEncoded(String urlStr) {
        try {
            return !TextUtils.equals(urlStr, URLDecoder.decode(urlStr, "UTF-8"));
        } catch (Exception e11) {
            Log.e(TAG, "checkUrlEncoded failed: ", e11);
            return false;
        }
    }

    public static String encodeUrl(String urlStr) {
        Logging.m137316d(TAG, "encodedUrl()");
        try {
            URL url = new URL(urlStr);
            return new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()).toASCIIString();
        } catch (Exception e11) {
            Log.e(TAG, "encodeUrl failed: ", e11);
            return urlStr;
        }
    }

    @CalledByNative
    public static String getDecodedUrl(String urlStr) {
        try {
            return URLDecoder.decode(urlStr, "UTF-8");
        } catch (Exception e11) {
            Log.e(TAG, "getDecodedUrl failed: ", e11);
            return urlStr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean testNetworkUrlAvailable(String encodedUrl) throws Throwable {
        Throwable th2;
        Exception e11;
        HttpURLConnection httpURLConnection;
        Logging.m137316d(TAG, "testNetworkUrlAvailable encodedUrl");
        try {
            try {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(encodedUrl).openConnection());
                try {
                    httpURLConnection.setConnectTimeout(1000);
                    httpURLConnection.setReadTimeout(1000);
                    z = httpURLConnection.getResponseCode() != 404;
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    httpURLConnection.disconnect();
                    return z;
                } catch (Exception e12) {
                    e11 = e12;
                    Log.e(TAG, "testNetworkUrlAvailable failed: ", e11);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return z;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (encodedUrl != 0) {
                    encodedUrl.disconnect();
                }
                throw th2;
            }
        } catch (Exception e13) {
            e11 = e13;
            httpURLConnection = null;
        } catch (Throwable th4) {
            th2 = th4;
            encodedUrl = 0;
            if (encodedUrl != 0) {
            }
            throw th2;
        }
    }

    @CalledByNative
    public static String getEncodedUrl(String urlStr) {
        if (checkUrlEncoded(urlStr)) {
            return urlStr;
        }
        return encodeUrl(urlStr);
    }
}
