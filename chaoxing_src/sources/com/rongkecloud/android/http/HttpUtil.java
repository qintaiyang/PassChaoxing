package com.rongkecloud.android.http;

import androidx.activity.C0264s;
import com.huawei.hms.feature.dynamic.InterfaceC27329b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p457uc.crashsdk.export.LogType;
import com.rongkecloud.android.http.BaseCustomMultipartEntity;
import com.rongkecloud.android.http.Request;
import com.rongkecloud.android.http.listener.HttpCallback;
import com.rongkecloud.android.http.mime.content.FileBody;
import com.rongkecloud.android.http.mime.content.StringBody;
import com.rongkecloud.android.lps.util.RKCloudLog;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.apache.http.Header;
import org.apache.http.HeaderElement;
import org.apache.http.HttpEntity;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ParseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpRequestBase;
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
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.protocol.HTTP;
import org.apache.http.protocol.HttpContext;
import org.apache.http.util.EntityUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HttpUtil {
    private static final String ENCODING_GZIP = "gzip";
    static final int GET_MESSAGE_TIMEOUT_TIME = 16;
    private static final String HEADER_ACCEPT_ENCODING = "Accept-Encoding";
    static final int SEND_REQUEST_TIMEOUT_TIME = 32;
    private static final String TAG = "HttpUtil";
    private static final InitHttpClient initHttpClient = new InitHttpClient();
    private static final ConcurrentHashMap<String, HttpRequestBase> RUN_REQUEST = new ConcurrentHashMap<>();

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
            ConnManagerParams.setMaxConnectionsPerRoute(basicHttpParams, new ConnPerRoute() { // from class: com.rongkecloud.android.http.HttpUtil.InitHttpClient.1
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
            this.client.addRequestInterceptor(new HttpRequestInterceptor() { // from class: com.rongkecloud.android.http.HttpUtil.InitHttpClient.2
                @Override // org.apache.http.HttpRequestInterceptor
                public void process(HttpRequest httpRequest, HttpContext httpContext) {
                    if (httpRequest.containsHeader("Accept-Encoding")) {
                        return;
                    }
                    httpRequest.addHeader("Accept-Encoding", "gzip");
                }
            });
            this.client.addResponseInterceptor(new HttpResponseInterceptor() { // from class: com.rongkecloud.android.http.HttpUtil.InitHttpClient.3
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
            this.client.setKeepAliveStrategy(new ConnectionKeepAliveStrategy() { // from class: com.rongkecloud.android.http.HttpUtil.InitHttpClient.4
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
            sSLContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: com.rongkecloud.android.http.HttpUtil.SSLSocketFactoryImp.1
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
    /* renamed from: com.rongkecloud.android.http.HttpUtil$2 */
    public static /* synthetic */ class C299902 {
        static final /* synthetic */ int[] $SwitchMap$com$rongkecloud$android$http$Request$RequestType;

        static {
            int[] iArr = new int[Request.RequestType.values().length];
            $SwitchMap$com$rongkecloud$android$http$Request$RequestType = iArr;
            try {
                iArr[Request.RequestType.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static void cancelRequest(String str) {
        HttpRequestBase httpRequestBaseRemove = RUN_REQUEST.remove(str);
        if (httpRequestBaseRemove == null || httpRequestBaseRemove.isAborted()) {
            return;
        }
        httpRequestBaseRemove.abort();
    }

    public static void closeHttpEntity(HttpEntity httpEntity) {
        if (httpEntity != null) {
            if (httpEntity.isStreaming()) {
                try {
                    closeStream(httpEntity.getContent());
                } catch (IOException e11) {
                    RKCloudLog.log(3, TAG, "closeHttpEntity -- close stream is failed, exception info=" + e11.getMessage());
                }
            }
            try {
                httpEntity.consumeContent();
            } catch (IOException e12) {
                RKCloudLog.log(3, TAG, "closeHttpEntity -- release link is failed, exception info=" + e12.getMessage());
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

    public static String parseToFile(HttpResponse httpResponse, int i11, String str, File file, HttpCallback httpCallback) throws IllegalStateException, JSONException, NumberFormatException, IOException {
        int iIntValue;
        HttpResponse httpResponse2;
        File file2;
        int i12;
        String contentType = getContentType(httpResponse);
        RKCloudLog.log(3, TAG, String.format("parseToFile -- contentType=%s, requesterId=%s", contentType, str));
        if (contentType.contains("json")) {
            return EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
        }
        Header[] allHeaders = httpResponse.getAllHeaders();
        if (allHeaders == null || allHeaders.length <= 0) {
            iIntValue = 0;
        } else {
            for (Header header : allHeaders) {
                if ("Accept-Length".equals(header.getName())) {
                    iIntValue = Integer.valueOf(header.getValue()).intValue();
                    break;
                }
            }
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            httpResponse2 = httpResponse;
            Header[] headers = httpResponse2.getHeaders("Content-Length");
            if (headers != null && headers.length > 0) {
                iIntValue = Integer.parseInt(headers[0].getValue());
            }
        } else {
            httpResponse2 = httpResponse;
        }
        RKCloudLog.log(3, TAG, String.format("parseToFile -- get file Length from header, length=%d", Integer.valueOf(iIntValue)));
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        if (iIntValue > 0) {
            file2 = new File(file.getAbsolutePath() + System.currentTimeMillis() + ".tmp");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            InputStream content = httpResponse2.getEntity().getContent();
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
        closeHttpEntity(httpResponse2.getEntity());
        if (file2 != null && !file2.renameTo(file)) {
            RKCloudLog.log(3, TAG, "download complete. rename to " + file.getAbsolutePath() + " fail.");
            file2.delete();
        }
        RKCloudLog.log(3, TAG, String.format("parseToFile -- total=%d, fileLen=%d", Integer.valueOf(i12), Integer.valueOf(iIntValue)));
        if (i12 != iIntValue) {
            throw new IOException("Download file failed, because file size is error.");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(InterfaceC27329b.f102986h, 0);
        return jSONObject.toString();
    }

    public static Result process(Request request, HttpResponse httpResponse) throws IllegalStateException, ParseException, JSONException, IOException, NumberFormatException {
        Result result = new Result(request.extraData, request.type, request.requesterId);
        if (C299902.$SwitchMap$com$rongkecloud$android$http$Request$RequestType[request.requestType.ordinal()] != 1) {
            String string = EntityUtils.toString(httpResponse.getEntity(), "UTF-8");
            RKCloudLog.log(3, TAG, request.requesterId + " jsonContent : " + string);
            result.setJsonResult(string);
            return result;
        }
        String toFile = parseToFile(httpResponse, request.type, request.requesterId, new File(request.filePath), request.mHttpCallback);
        RKCloudLog.log(3, TAG, request.requesterId + " jsonContent : " + toFile);
        result.setJsonResult(toFile);
        return result;
    }

    private static Result processHttpResponse(Request request, HttpResponse httpResponse) {
        Result result = new Result(request.extraData, request.type, request.requesterId);
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        result.setHttpCode(statusCode);
        if (200 == statusCode) {
            try {
                return process(request, httpResponse);
            } catch (Exception e11) {
                result.setResultCode(1);
                RKCloudLog.log(5, TAG, String.format("processHttpResponse -------requestid=%s--------------- Exception info=" + e11.getMessage(), request.requesterId), e11);
            }
        } else if (404 == statusCode) {
            result.setResultCode(4);
            RKCloudLog.log(5, TAG, String.format("processRequest----requestid:%s------httpResp.getStatusLine=" + httpResponse.getStatusLine(), request.requesterId));
        } else if (408 == statusCode) {
            result.setResultCode(1);
            RKCloudLog.log(5, TAG, String.format("processRequest----requestid:%s------httpResp.getStatusLine=" + httpResponse.getStatusLine(), request.requesterId));
        } else {
            result.setResultCode(1);
            RKCloudLog.log(5, TAG, String.format("processRequest----requestid:%s------httpResp.getStatusLine=" + httpResponse.getStatusLine(), request.requesterId));
        }
        return result;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0272 A[PHI: r2 r6
  0x0272: PHI (r2v5 com.rongkecloud.android.http.Result) = 
  (r2v3 com.rongkecloud.android.http.Result)
  (r2v4 com.rongkecloud.android.http.Result)
  (r2v7 com.rongkecloud.android.http.Result)
 binds: [B:102:0x0270, B:113:0x02e2, B:109:0x02b2] A[DONT_GENERATE, DONT_INLINE]
  0x0272: PHI (r6v6 org.apache.http.HttpResponse) = (r6v2 org.apache.http.HttpResponse), (r6v4 org.apache.http.HttpResponse), (r6v7 org.apache.http.HttpResponse) binds: [B:102:0x0270, B:113:0x02e2, B:109:0x02b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0228  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Result processRequest(final Request request) throws Throwable {
        char c11;
        HttpResponse httpResponseExecute;
        Request.Method method;
        Request.Method method2;
        int i11;
        Result result = new Result(request.extraData, request.type, request.requesterId);
        try {
            try {
                try {
                    try {
                        String str = TAG;
                        try {
                            String str2 = request.requesterId;
                            Request.Method method3 = request.method;
                            method = Request.Method.GET;
                            try {
                                RKCloudLog.log(3, str, String.format("processRequest-requestid:%s---url:%s%s", str2, method3 == method ? "" : request.host.toHostString(), request.url));
                                method2 = request.method;
                            } catch (NumberFormatException e11) {
                                e = e11;
                                c11 = 0;
                            } catch (ClientProtocolException e12) {
                                e = e12;
                                c11 = 0;
                            } catch (Exception e13) {
                                e = e13;
                                c11 = 0;
                            }
                        } catch (NumberFormatException e14) {
                            e = e14;
                            c11 = 0;
                        } catch (ClientProtocolException e15) {
                            e = e15;
                            c11 = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        HttpResponse httpResponse = null;
                        if (0 != 0) {
                            closeHttpEntity(httpResponse.getEntity());
                        }
                        RUN_REQUEST.remove(request.requesterId);
                        throw th;
                    }
                } catch (Exception e16) {
                    e = e16;
                    c11 = 0;
                }
            } catch (NumberFormatException e17) {
                e = e17;
                c11 = 0;
            } catch (ClientProtocolException e18) {
                e = e18;
                c11 = 0;
            }
            try {
                try {
                    if (method2 == Request.Method.POST) {
                        HttpPost httpPost = new HttpPost(request.url);
                        HttpParams httpParams = CommonHttpParams.getInstance().getHttpParams();
                        HttpConnectionParams.setSoTimeout(httpParams, LogType.UNEXP_KNOWN_REASON);
                        HttpConnectionParams.setConnectionTimeout(httpParams, 10000);
                        httpPost.setParams(httpParams);
                        HashMap<String, File> map = request.files;
                        if (map == null || map.size() == 0) {
                            c11 = 0;
                            i11 = 32;
                            ArrayList arrayList = new ArrayList();
                            for (String str3 : request.params.keySet()) {
                                String str4 = request.params.get(str3);
                                RKCloudLog.log(3, TAG, String.format("processRequest---requestid:%s-----%s/%s:%s", request.requesterId, request.url, str3, str4));
                                arrayList.add(new BasicNameValuePair(str3, str4));
                            }
                            httpPost.setEntity(new UrlEncodedFormEntity(arrayList, "UTF-8"));
                        } else {
                            BaseCustomMultipartEntity.UploadProgressListener uploadProgressListener = new BaseCustomMultipartEntity.UploadProgressListener() { // from class: com.rongkecloud.android.http.HttpUtil.1
                                public long totalUploadFilesSize = 0;
                                public long processValue = 0;

                                @Override // com.rongkecloud.android.http.BaseCustomMultipartEntity.UploadProgressListener
                                public void progress(long j11) {
                                    if (request.mHttpCallback != null) {
                                        int iFloor = (int) Math.floor((j11 * 100) / this.totalUploadFilesSize);
                                        if (iFloor > 100) {
                                            iFloor = 100;
                                        }
                                        if (iFloor != this.processValue) {
                                            Request request2 = request;
                                            request2.mHttpCallback.onThreadProgress(new Progress(request2.type, request2.requesterId, iFloor));
                                        }
                                    }
                                }

                                @Override // com.rongkecloud.android.http.BaseCustomMultipartEntity.UploadProgressListener
                                public void setTotalUploadFilesSize(long j11) {
                                    this.totalUploadFilesSize = j11;
                                }
                            };
                            BaseCustomMultipartEntity baseCustomMultipartEntity = new BaseCustomMultipartEntity(uploadProgressListener);
                            for (String str5 : request.params.keySet()) {
                                c11 = 0;
                                try {
                                    String str6 = request.params.get(str5);
                                    RKCloudLog.log(3, TAG, String.format("processRequest---requestid:%s-----%s/%s:%s", request.requesterId, request.url, str5, str6));
                                    baseCustomMultipartEntity.addPart(str5, new StringBody(str6, Charset.forName("UTF-8")));
                                } catch (NumberFormatException e19) {
                                    e = e19;
                                    httpResponseExecute = null;
                                    String str7 = TAG;
                                    String str8 = "processRequest------requestid:%s--------NumberFormatException info=" + e.getMessage();
                                    Object[] objArr = new Object[1];
                                    objArr[c11] = request.requesterId;
                                    RKCloudLog.log(5, str7, String.format(str8, objArr), e);
                                    result.setResultCode(1);
                                    if (httpResponseExecute != null) {
                                        closeHttpEntity(httpResponseExecute.getEntity());
                                    }
                                    RUN_REQUEST.remove(request.requesterId);
                                    return result;
                                } catch (ClientProtocolException e21) {
                                    e = e21;
                                    httpResponseExecute = null;
                                    String str9 = TAG;
                                    String str10 = "processRequest-----requestid:%s-------ClientProtocolException info=" + e.getMessage();
                                    Object[] objArr2 = new Object[1];
                                    objArr2[c11] = request.requesterId;
                                    RKCloudLog.log(5, str9, String.format(str10, objArr2), e);
                                    result.setResultCode(1);
                                    if (httpResponseExecute != null) {
                                        closeHttpEntity(httpResponseExecute.getEntity());
                                    }
                                    RUN_REQUEST.remove(request.requesterId);
                                    return result;
                                } catch (Exception e22) {
                                    e = e22;
                                    httpResponseExecute = null;
                                    String str11 = TAG;
                                    String str12 = "processRequest------requestid:%s--------Exception info=" + e.getMessage();
                                    Object[] objArr3 = new Object[1];
                                    objArr3[c11] = request.requesterId;
                                    RKCloudLog.log(5, str11, String.format(str12, objArr3), e);
                                    result.setResultCode(1);
                                    if (httpResponseExecute != null) {
                                    }
                                    RUN_REQUEST.remove(request.requesterId);
                                    return result;
                                }
                            }
                            c11 = 0;
                            i11 = 32;
                            for (String str13 : request.files.keySet()) {
                                File file = request.files.get(str13);
                                baseCustomMultipartEntity.addPart(str13, new FileBody(file));
                                RKCloudLog.log(3, TAG, String.format("processRequest---requestid:%s---File--%s : %s", request.requesterId, str13, file.getPath()));
                            }
                            uploadProgressListener.setTotalUploadFilesSize(baseCustomMultipartEntity.getContentLength());
                            RKCloudLog.log(3, TAG, String.format("processRequest----requestid:%s------totalFileSize=%s", request.requesterId, Long.valueOf(baseCustomMultipartEntity.getContentLength())));
                            httpPost.setEntity(baseCustomMultipartEntity);
                        }
                        RUN_REQUEST.put(request.requesterId, httpPost);
                        DefaultHttpClient httpClient = getHttpClient(i11);
                        HttpHost httpHost = request.host;
                        httpResponseExecute = !C0264s.m968a(httpClient) ? httpClient.execute(httpHost, httpPost) : NBSInstrumentationHttpClient.execute(httpClient, httpHost, httpPost);
                        result = processHttpResponse(request, httpResponseExecute);
                    } else {
                        c11 = 0;
                        if (method2 != method) {
                            httpResponseExecute = null;
                            if (httpResponseExecute != null) {
                                closeHttpEntity(httpResponseExecute.getEntity());
                            }
                            RUN_REQUEST.remove(request.requesterId);
                            return result;
                        }
                        HttpGet httpGet = new HttpGet(request.url);
                        RUN_REQUEST.put(request.requesterId, httpGet);
                        DefaultHttpClient httpClient2 = getHttpClient(32);
                        httpResponseExecute = !C0264s.m968a(httpClient2) ? httpClient2.execute(httpGet) : NBSInstrumentationHttpClient.execute(httpClient2, httpGet);
                        result = processHttpResponse(request, httpResponseExecute);
                    }
                    if (httpResponseExecute != null) {
                    }
                    RUN_REQUEST.remove(request.requesterId);
                    return result;
                } catch (NumberFormatException e23) {
                    e = e23;
                    String str72 = TAG;
                    String str82 = "processRequest------requestid:%s--------NumberFormatException info=" + e.getMessage();
                    Object[] objArr4 = new Object[1];
                    objArr4[c11] = request.requesterId;
                    RKCloudLog.log(5, str72, String.format(str82, objArr4), e);
                    result.setResultCode(1);
                    if (httpResponseExecute != null) {
                    }
                    RUN_REQUEST.remove(request.requesterId);
                    return result;
                } catch (ClientProtocolException e24) {
                    e = e24;
                    String str92 = TAG;
                    String str102 = "processRequest-----requestid:%s-------ClientProtocolException info=" + e.getMessage();
                    Object[] objArr22 = new Object[1];
                    objArr22[c11] = request.requesterId;
                    RKCloudLog.log(5, str92, String.format(str102, objArr22), e);
                    result.setResultCode(1);
                    if (httpResponseExecute != null) {
                    }
                    RUN_REQUEST.remove(request.requesterId);
                    return result;
                } catch (Exception e25) {
                    e = e25;
                    String str112 = TAG;
                    String str122 = "processRequest------requestid:%s--------Exception info=" + e.getMessage();
                    Object[] objArr32 = new Object[1];
                    objArr32[c11] = request.requesterId;
                    RKCloudLog.log(5, str112, String.format(str122, objArr32), e);
                    result.setResultCode(1);
                    if (httpResponseExecute != null) {
                    }
                    RUN_REQUEST.remove(request.requesterId);
                    return result;
                }
            } catch (NumberFormatException e26) {
                e = e26;
                httpResponseExecute = null;
                String str722 = TAG;
                String str822 = "processRequest------requestid:%s--------NumberFormatException info=" + e.getMessage();
                Object[] objArr42 = new Object[1];
                objArr42[c11] = request.requesterId;
                RKCloudLog.log(5, str722, String.format(str822, objArr42), e);
                result.setResultCode(1);
                if (httpResponseExecute != null) {
                }
                RUN_REQUEST.remove(request.requesterId);
                return result;
            } catch (ClientProtocolException e27) {
                e = e27;
                httpResponseExecute = null;
                String str922 = TAG;
                String str1022 = "processRequest-----requestid:%s-------ClientProtocolException info=" + e.getMessage();
                Object[] objArr222 = new Object[1];
                objArr222[c11] = request.requesterId;
                RKCloudLog.log(5, str922, String.format(str1022, objArr222), e);
                result.setResultCode(1);
                if (httpResponseExecute != null) {
                }
                RUN_REQUEST.remove(request.requesterId);
                return result;
            } catch (Exception e28) {
                e = e28;
                httpResponseExecute = null;
                String str1122 = TAG;
                String str1222 = "processRequest------requestid:%s--------Exception info=" + e.getMessage();
                Object[] objArr322 = new Object[1];
                objArr322[c11] = request.requesterId;
                RKCloudLog.log(5, str1122, String.format(str1222, objArr322), e);
                result.setResultCode(1);
                if (httpResponseExecute != null) {
                }
                RUN_REQUEST.remove(request.requesterId);
                return result;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
