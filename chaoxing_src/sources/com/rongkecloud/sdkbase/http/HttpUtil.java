package com.rongkecloud.sdkbase.http;

import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.rongkecloud.android.lps.util.RKCloudLog;
import com.rongkecloud.sdkbase.HttpCallback;
import com.rongkecloud.sdkbase.Progress;
import com.rongkecloud.sdkbase.Request;
import com.rongkecloud.sdkbase.Result;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ParseException;
import org.apache.http.client.params.HttpClientParams;
import org.apache.http.conn.ConnectionKeepAliveStrategy;
import org.apache.http.conn.params.ConnManagerParams;
import org.apache.http.conn.params.ConnPerRoute;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.client.DefaultHttpRequestRetryHandler;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.message.BasicHeaderElementIterator;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HttpUtil {
    private static final String ENCODING_GZIP = "gzip";
    public static final int GET_MESSAGE_TIMEOUT_TIME = 15;
    private static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    static final int SEND_REQUEST_TIMEOUT_TIME = 30;
    private static final String TAG = "HttpUtil";
    private static final InitHttpClient initHttpClient = new InitHttpClient();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InflatingEntity extends HttpEntityWrapper {
        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public InputStream getContent() throws IOException {
            return new GZIPInputStream(this.wrappedEntity.getContent());
        }

        @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
        public long getContentLength() {
            return -1L;
        }

        public InflatingEntity(HttpEntity httpEntity) {
            super(httpEntity);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InitHttpClient {
        private DefaultHttpClient client;

        public DefaultHttpClient get() {
            return this.client;
        }

        public InitHttpClient() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            BasicHttpParams basicHttpParams = new BasicHttpParams();
            HttpConnectionParams.setTcpNoDelay(basicHttpParams, true);
            HttpClientParams.setRedirecting(basicHttpParams, true);
            HttpProtocolParams.setVersion(basicHttpParams, HttpVersion.HTTP_1_1);
            HttpProtocolParams.setContentCharset(basicHttpParams, "UTF-8");
            HttpProtocolParams.setUseExpectContinue(basicHttpParams, false);
            HttpConnectionParams.setSocketBufferSize(basicHttpParams, 8192);
            ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRoute() { // from class: com.rongkecloud.sdkbase.http.HttpUtil.InitHttpClient.1
                @Override // org.apache.http.conn.params.ConnPerRoute
                public int getMaxForRoute(HttpRoute httpRoute) {
                    return 15;
                }
            });
            ConnManagerParams.setMaxTotalConnections(basicHttpParams, 30);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.register(new Scheme("http", PlainSocketFactory.getSocketFactory(), 80));
            try {
                KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                keyStore.load(null, null);
                SSLSocketFactoryImp sSLSocketFactoryImp = new SSLSocketFactoryImp(keyStore);
                sSLSocketFactoryImp.setHostnameVerifier(SSLSocketFactory.ALLOW_ALL_HOSTNAME_VERIFIER);
                schemeRegistry.register(new Scheme("https", sSLSocketFactoryImp, 443));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient(new ThreadSafeClientConnManager(basicHttpParams, schemeRegistry), basicHttpParams);
            this.client = defaultHttpClient;
            defaultHttpClient.setHttpRequestRetryHandler(new DefaultHttpRequestRetryHandler(3, true));
            this.client.addRequestInterceptor(new HttpRequestInterceptor() { // from class: com.rongkecloud.sdkbase.http.HttpUtil.InitHttpClient.2
                @Override // org.apache.http.HttpRequestInterceptor
                public void process(HttpRequest httpRequest, HttpContext httpContext) {
                    if (httpRequest.containsHeader("Accept-Encoding")) {
                        return;
                    }
                    httpRequest.addHeader("Accept-Encoding", "gzip");
                }
            });
            this.client.addResponseInterceptor(new HttpResponseInterceptor() { // from class: com.rongkecloud.sdkbase.http.HttpUtil.InitHttpClient.3
                @Override // org.apache.http.HttpResponseInterceptor
                public void process(HttpResponse httpResponse, HttpContext httpContext) throws ParseException {
                    Header contentEncoding;
                    HttpEntity entity = httpResponse.getEntity();
                    if (entity != null && (contentEncoding = entity.getContentEncoding()) != null) {
                        for (HeaderElement headerElement : contentEncoding.getElements()) {
                            if (headerElement.getName().equalsIgnoreCase("gzip")) {
                                httpResponse.setEntity(new InflatingEntity(httpResponse.getEntity()));
                                return;
                            }
                        }
                    }
                }
            });
            this.client.setKeepAliveStrategy(new ConnectionKeepAliveStrategy() { // from class: com.rongkecloud.sdkbase.http.HttpUtil.InitHttpClient.4
                @Override // org.apache.http.conn.ConnectionKeepAliveStrategy
                public long getKeepAliveDuration(HttpResponse httpResponse, HttpContext httpContext) throws NumberFormatException {
                    BasicHeaderElementIterator basicHeaderElementIterator = new BasicHeaderElementIterator(httpResponse.headerIterator(HTTP.CONN_KEEP_ALIVE));
                    while (basicHeaderElementIterator.hasNext()) {
                        HeaderElement headerElementNextElement = basicHeaderElementIterator.nextElement();
                        String name = headerElementNextElement.getName();
                        String value = headerElementNextElement.getValue();
                        RKCloudLog.log(4, HttpUtil.TAG, "keep_alive param = " + name + ",  value = " + value);
                        if (value != null && name.equalsIgnoreCase("timeout")) {
                            try {
                                long j11 = Long.parseLong(value);
                                RKCloudLog.log(4, HttpUtil.TAG, "keep_alive timeout = " + j11);
                                if (j11 - 8 > 0) {
                                    j11 -= 5;
                                }
                                return j11 * 1000;
                            } catch (NumberFormatException unused) {
                                RKCloudLog.log(4, HttpUtil.TAG, "keep_alive defaulttimeout = 10000");
                                return 10000L;
                            }
                        }
                    }
                    return 0L;
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SSLSocketFactoryImp extends SSLSocketFactory {
        final SSLContext sslContext;

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
        public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
            return this.sslContext.getSocketFactory().createSocket(socket, str, i11, z11);
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
        public Socket createSocket() throws IOException {
            return this.sslContext.getSocketFactory().createSocket();
        }

        public SSLSocketFactoryImp(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
            super(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            this.sslContext = sSLContext;
            sSLContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: com.rongkecloud.sdkbase.http.HttpUtil.SSLSocketFactoryImp.1
                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                }
            }}, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.rongkecloud.sdkbase.http.HttpUtil$1 */
    public static /* synthetic */ class C300681 {
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$sdkbase$Request$RequestType;

        static {
            int[] iArr = new int[Request.RequestType.values().length];
            $SwitchMap$com$rongkecloud$sdkbase$Request$RequestType = iArr;
            try {
                iArr[Request.RequestType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static void closeHttpEntity(HttpEntity httpEntity) {
        if (httpEntity != null) {
            if (httpEntity.isStreaming()) {
                try {
                    closeStream(httpEntity.getContent());
                } catch (IOException e11) {
                    RKCloudLog.m121485d(TAG, "closeHttpEntity -- close stream is failed, exception info=" + e11.getMessage());
                }
            }
            try {
                httpEntity.consumeContent();
            } catch (IOException e12) {
                RKCloudLog.m121485d(TAG, "closeHttpEntity -- release link is failed, exception info=" + e12.getMessage());
            }
        }
    }

    private static void closeStream(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    private static String getContentType(HttpResponse httpResponse) {
        HttpEntity entity;
        return (httpResponse == null || (entity = httpResponse.getEntity()) == null || entity.getContentType() == null) ? "" : entity.getContentType().getValue();
    }

    public static DefaultHttpClient getHttpClient(int i11) {
        DefaultHttpClient defaultHttpClient = initHttpClient.get();
        if (defaultHttpClient != null) {
            defaultHttpClient.getParams().setParameter("http.connection.timeout", 10000);
            defaultHttpClient.getParams().setParameter("http.socket.timeout", Integer.valueOf(i11 * 1000));
        }
        return defaultHttpClient;
    }

    public static void parseToMessage(HttpResponse httpResponse, HashMap<String, String> map, List<String> list, BufferedReader bufferedReader) throws IllegalStateException, IOException {
        int iIndexOf;
        String str = TAG;
        RKCloudLog.m121485d(str, String.format("encoding=%s", httpResponse.getEntity().getContentEncoding()));
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"), 8192);
        RKCloudLog.m121485d(str, "parseToMessage begin--------------------------");
        while (true) {
            String line = bufferedReader2.readLine();
            if (line == null) {
                RKCloudLog.m121485d(TAG, "parseToMessage end=========================");
                return;
            }
            RKCloudLog.m121485d(TAG, String.format("line=%s", line));
            String strTrim = line.trim();
            if (!TextUtils.isEmpty(strTrim) && -1 != (iIndexOf = strTrim.indexOf("="))) {
                String strTrim2 = strTrim.substring(0, iIndexOf).trim();
                String strTrim3 = strTrim.substring(iIndexOf + 1, strTrim.length()).trim();
                if ("msg".equals(strTrim2)) {
                    list.add(strTrim3);
                } else if (!TextUtils.isEmpty(strTrim2)) {
                    map.put(strTrim2, strTrim3);
                }
            }
        }
    }

    public static void parseToText(HttpResponse httpResponse, HashMap<String, String> map, BufferedReader bufferedReader) throws IllegalStateException, IOException {
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"), 8192);
        StringBuffer stringBuffer = new StringBuffer();
        RKCloudLog.m121485d(TAG, "parseToText begin--------------------------");
        while (true) {
            String line = bufferedReader2.readLine();
            if (line == null) {
                map.put("text", stringBuffer.toString());
                RKCloudLog.m121485d(TAG, "parseToText end=========================");
                return;
            }
            stringBuffer.append(line);
        }
    }

    public static void parseToValue(HttpResponse httpResponse, HashMap<String, String> map, BufferedReader bufferedReader) throws IllegalStateException, IOException {
        int iIndexOf;
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpResponse.getEntity().getContent(), "UTF-8"), 8192);
        map.put("ret_code", "9998");
        RKCloudLog.m121485d(TAG, "parseToValue begin--------------------------");
        while (true) {
            String line = bufferedReader2.readLine();
            if (line == null) {
                RKCloudLog.m121485d(TAG, "parseToValue end=========================");
                return;
            }
            String strTrim = line.trim();
            if (!TextUtils.isEmpty(strTrim) && -1 != (iIndexOf = strTrim.indexOf("="))) {
                String strTrim2 = strTrim.substring(0, iIndexOf).trim();
                String strTrim3 = strTrim.substring(iIndexOf + 1, strTrim.length()).trim();
                if (!TextUtils.isEmpty(strTrim2)) {
                    RKCloudLog.m121485d(TAG, String.format("%s=%s", strTrim2, strTrim3));
                    map.put(strTrim2, strTrim3);
                }
            }
        }
    }

    public static String parseToFile(HttpResponse httpResponse, int i11, String str, File file, HttpCallback httpCallback) throws IllegalStateException, JSONException, NumberFormatException, IOException {
        int iIntValue;
        File file2;
        int i12;
        Header[] headers;
        String contentType = getContentType(httpResponse);
        RKCloudLog.m121485d(TAG, String.format("parseToFile -- contentType=%s, requesterId=%s", contentType, str));
        if (contentType.contains("json")) {
            return EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
        }
        Header[] allHeaders = httpResponse.getAllHeaders();
        if (allHeaders != null && allHeaders.length > 0) {
            for (Header header : allHeaders) {
                if ("Accept-Length".equals(header.getName())) {
                    iIntValue = Integer.valueOf(header.getValue()).intValue();
                    break;
                }
            }
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0 && (headers = httpResponse.getHeaders("Content-Length")) != null && headers.length > 0) {
            iIntValue = Integer.parseInt(headers[0].getValue());
        }
        RKCloudLog.m121485d(TAG, String.format("parseToFile -- get file Length from header, length=%d", Integer.valueOf(iIntValue)));
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (iIntValue > 0) {
            file2 = new File(file.getAbsolutePath() + System.currentTimeMillis() + ".tmp");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            InputStream content = httpResponse.getEntity().getContent();
            byte[] bArr = new byte[2048];
            i12 = 0;
            while (true) {
                int i13 = content.read(bArr);
                if (i13 < 0) {
                    break;
                }
                i12 += i13;
                fileOutputStream.write(bArr, 0, i13);
                if (httpCallback != null) {
                    httpCallback.onThreadProgress(new Progress(i11, str, (i12 * 100) / iIntValue));
                }
            }
            fileOutputStream.flush();
            closeStream(content);
            closeStream(fileOutputStream);
        } else {
            file2 = null;
            i12 = 0;
        }
        closeHttpEntity(httpResponse.getEntity());
        if (file2 != null && !file2.renameTo(file)) {
            RKCloudLog.m121485d(TAG, "download complete. rename to " + file.getAbsolutePath() + " fail.");
            file2.delete();
        }
        RKCloudLog.m121485d(TAG, String.format("parseToFile -- total=%d, fileLen=%d", Integer.valueOf(i12), Integer.valueOf(iIntValue)));
        if (i12 == iIntValue) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(InterfaceC27329b.f102986h, 0);
            return jSONObject.toString();
        }
        throw new IOException("Download file failed, because file size is error.");
    }

    public static Result process(Request request, HttpResponse httpResponse) throws JSONException, IOException {
        String contentType = getContentType(httpResponse);
        String str = TAG;
        RKCloudLog.m121487i(str, "contentType = " + contentType);
        Result result = new Result(request.type);
        if (C300681.$SwitchMap$com$rongkecloud$sdkbase$Request$RequestType[request.requestType.ordinal()] != 1) {
            result.setJsonResult(EntityUtils.toString(httpResponse.getEntity(), "UTF-8"));
        } else {
            File file = new File(request.filePath);
            result.setJsonResult(parseToFile(httpResponse, request.type, request.requesterId, file, request.mHttpCallback));
            result.file = file;
        }
        RKCloudLog.m121487i(str, request.url + " : " + result.getJsonResult());
        return result;
    }
}
