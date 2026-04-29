package com.baidu.speech.utils.auth;

import com.baidu.speech.utils.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class HttpClientUtil {
    public static final String APPLICATION_JSON = "application/json";
    public static final String APPLICATION_OCTET_STREAM = "application/octet-stream";
    public static final int DEFAULT_TIMEOUT = 5000;
    private static final String REQUESTMETHOD_GET = "GET";
    private static final String REQUESTMETHOD_POST = "POST";
    private static final String TAG = "HttpClientUtil";
    private static SSLContext mSSLContext;
    private boolean isUrlEncodingEnabled = true;
    private int mTimeOut = 5000;
    private Proxy proxy = null;
    private String contentType = null;
    private int statusCode = -1;
    private HttpURLConnection httpURLConnection = null;
    private Map<String, String> headers = null;
    final HostnameVerifier DO_NOT_VERIFY = new HostnameVerifier() { // from class: com.baidu.speech.utils.auth.HttpClientUtil.1
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            HostnameVerifier defaultHostnameVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
            String strConvertHostname = HttpClientUtil.convertHostname(str);
            if (defaultHostnameVerifier.verify("tts.baidu.com", sSLSession) || defaultHostnameVerifier.verify("tsn.baidu.com", sSLSession) || defaultHostnameVerifier.verify("upl.baidu.com", sSLSession) || defaultHostnameVerifier.verify("httpdns.baidubce.com", sSLSession) || defaultHostnameVerifier.verify("httpsdns.baidu.com", sSLSession) || strConvertHostname.contains(".baidu.")) {
                return true;
            }
            return false;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertHostname(String str) {
        if (!"vse.baidu.com".equals(str) && !"vop.baidu.com".equals(str) && !"openapi.baidu.com".equals(str)) {
            "upl.baidu.com".equals(str);
        }
        return str;
    }

    private void makeRequest(String str, String str2, String str3, ResponseHandlerInterface responseHandlerInterface) {
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> headerFields = null;
        try {
            try {
                try {
                    try {
                        try {
                            URL url = !this.isUrlEncodingEnabled ? new URL(URLDecoder.decode(str, "UTF-8")) : new URL(str);
                            if (url.getProtocol().toLowerCase().equals("https")) {
                                Proxy proxy = this.proxy;
                                this.httpURLConnection = (HttpsURLConnection) (proxy != null ? NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxy)) : NBSInstrumentation.openConnection(url.openConnection()));
                                ((HttpsURLConnection) this.httpURLConnection).setHostnameVerifier(this.DO_NOT_VERIFY);
                            } else {
                                Proxy proxy2 = this.proxy;
                                this.httpURLConnection = (HttpURLConnection) (proxy2 != null ? NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxy2)) : NBSInstrumentation.openConnection(url.openConnection()));
                            }
                            Map<String, String> map = this.headers;
                            if (map != null) {
                                for (String str4 : map.keySet()) {
                                    this.httpURLConnection.setRequestProperty(str4, this.headers.get(str4));
                                }
                            }
                            if (responseHandlerInterface instanceof RangeFileAsyncHttpResponseHandler) {
                                LogUtil.m16921d(TAG, "RangeFileAsyncHttpResponseHandler");
                                ((RangeFileAsyncHttpResponseHandler) responseHandlerInterface).updateRequestHeaders(this.httpURLConnection);
                            }
                            responseHandlerInterface.setRequestURI(URI.create(str));
                            this.httpURLConnection.setRequestMethod(str3);
                            this.httpURLConnection.setConnectTimeout(this.mTimeOut);
                            this.httpURLConnection.setReadTimeout(this.mTimeOut);
                            if (str3 == "POST") {
                                this.httpURLConnection.setDoInput(true);
                                this.httpURLConnection.setDoOutput(true);
                                OutputStream outputStream = this.httpURLConnection.getOutputStream();
                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
                                bufferedOutputStream.write(str2.getBytes());
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                outputStream.close();
                            } else {
                                this.httpURLConnection.setDoInput(true);
                            }
                            this.statusCode = this.httpURLConnection.getResponseCode();
                            LogUtil.m16921d(TAG, "ResponseCode: " + this.statusCode);
                            this.contentType = this.httpURLConnection.getContentType();
                            headerFields = this.httpURLConnection.getHeaderFields();
                            HttpResponseEntity httpResponseEntity = new HttpResponseEntity();
                            httpResponseEntity.setContentLength(this.httpURLConnection.getContentLength());
                            httpResponseEntity.setInputStream(this.httpURLConnection.getInputStream());
                            httpResponseEntity.setHeader(headerFields);
                            httpResponseEntity.setContentEncoding(this.httpURLConnection.getContentEncoding());
                            httpResponseEntity.setContentType(this.contentType);
                            httpResponseEntity.setResponseCode(this.statusCode);
                            responseHandlerInterface.sendResponseMessage(httpResponseEntity);
                            HttpURLConnection httpURLConnection2 = this.httpURLConnection;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                        } catch (Exception e11) {
                            if (responseHandlerInterface != null) {
                                responseHandlerInterface.sendErrorMessage(this.statusCode, headerFields, this.contentType, e11);
                            }
                            httpURLConnection = this.httpURLConnection;
                            if (httpURLConnection == null) {
                                return;
                            }
                            httpURLConnection.disconnect();
                        }
                    } catch (InterruptedIOException e12) {
                        LogUtil.m16921d(TAG, e12.toString());
                        httpURLConnection = this.httpURLConnection;
                        if (httpURLConnection == null) {
                            return;
                        }
                        httpURLConnection.disconnect();
                    }
                } catch (IOException e13) {
                    if (responseHandlerInterface != null) {
                        responseHandlerInterface.sendErrorMessage(this.statusCode, headerFields, this.contentType, e13);
                    }
                    e13.printStackTrace();
                    httpURLConnection = this.httpURLConnection;
                    if (httpURLConnection == null) {
                        return;
                    }
                    httpURLConnection.disconnect();
                }
            } catch (MalformedURLException e14) {
                if (responseHandlerInterface != null) {
                    responseHandlerInterface.sendErrorMessage(this.statusCode, headerFields, this.contentType, e14);
                }
                e14.printStackTrace();
                httpURLConnection = this.httpURLConnection;
                if (httpURLConnection == null) {
                    return;
                }
                httpURLConnection.disconnect();
            } catch (SocketTimeoutException e15) {
                if (responseHandlerInterface != null) {
                    responseHandlerInterface.sendErrorMessage(this.statusCode, headerFields, this.contentType, e15);
                }
                e15.printStackTrace();
                httpURLConnection = this.httpURLConnection;
                if (httpURLConnection == null) {
                    return;
                }
                httpURLConnection.disconnect();
            }
        } catch (Throwable th2) {
            HttpURLConnection httpURLConnection3 = this.httpURLConnection;
            if (httpURLConnection3 != null) {
                httpURLConnection3.disconnect();
            }
            throw th2;
        }
    }

    public void get(String str, ResponseHandlerInterface responseHandlerInterface) {
        makeRequest(str, "", "GET", responseHandlerInterface);
    }

    public int getTimeOut(int i11) {
        return this.mTimeOut;
    }

    public boolean isUrlEncodingEnabled() {
        return this.isUrlEncodingEnabled;
    }

    public void post(String str, String str2, ResponseHandlerInterface responseHandlerInterface) {
        makeRequest(str, str2, "POST", responseHandlerInterface);
    }

    public void setHeaders(Map<String, String> map) {
        this.headers = map;
    }

    public void setProxy(String str, int i11) {
        this.proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i11));
    }

    public void setTimeOut(int i11) {
        if (i11 < 1000) {
            i11 = 5000;
        }
        this.mTimeOut = i11;
    }

    public void setURLEncodingEnabled(boolean z11) {
        this.isUrlEncodingEnabled = z11;
    }

    public void stop() {
        HttpURLConnection httpURLConnection = this.httpURLConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
