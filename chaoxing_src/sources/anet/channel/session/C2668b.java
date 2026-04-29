package anet.channel.session;

import android.os.Build;
import android.util.Pair;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2609a;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2686c;
import anet.channel.util.ALog;
import anet.channel.util.C2715a;
import anet.channel.util.C2716b;
import anet.channel.util.C2718d;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.taobao.accs.common.Constants;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.conn.ConnectTimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.session.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2668b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.session.b$a */
    public static class a {

        /* renamed from: a */
        public int f2251a;

        /* renamed from: b */
        public byte[] f2252b;

        /* renamed from: c */
        public Map<String, List<String>> f2253c;

        /* renamed from: d */
        public int f2254d;

        /* renamed from: e */
        public boolean f2255e;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x027d A[Catch: all -> 0x0090, Exception -> 0x0094, CancellationException -> 0x009c, ConnectException -> 0x00b1, ConnectTimeoutException -> 0x00b4, SocketTimeoutException -> 0x00b7, IOException -> 0x01d9, SSLException -> 0x01dc, SSLHandshakeException -> 0x01df, UnknownHostException -> 0x01e2, TryCatch #29 {all -> 0x0090, blocks: (B:12:0x003e, B:16:0x0056, B:60:0x00ee, B:62:0x0100, B:64:0x0160, B:66:0x016b, B:68:0x0171, B:70:0x017f, B:135:0x0319, B:148:0x036e, B:150:0x039c, B:156:0x03d4, B:158:0x0402, B:186:0x04a9, B:89:0x01ed, B:91:0x0206, B:93:0x022a, B:102:0x023d, B:104:0x0259, B:106:0x0268, B:107:0x026f, B:111:0x028c, B:114:0x02a4, B:116:0x02bd, B:109:0x027d, B:110:0x0284, B:121:0x02d3, B:123:0x02d9, B:124:0x02dd, B:126:0x02e6, B:128:0x02fa, B:127:0x02f5, B:142:0x034e, B:165:0x043c, B:172:0x0461, B:179:0x0486), top: B:219:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a4 A[Catch: all -> 0x0090, Exception -> 0x0094, CancellationException -> 0x009c, ConnectException -> 0x00b1, ConnectTimeoutException -> 0x00b4, SocketTimeoutException -> 0x00b7, IOException -> 0x01d9, SSLException -> 0x01dc, SSLHandshakeException -> 0x01df, UnknownHostException -> 0x01e2, TRY_ENTER, TryCatch #29 {all -> 0x0090, blocks: (B:12:0x003e, B:16:0x0056, B:60:0x00ee, B:62:0x0100, B:64:0x0160, B:66:0x016b, B:68:0x0171, B:70:0x017f, B:135:0x0319, B:148:0x036e, B:150:0x039c, B:156:0x03d4, B:158:0x0402, B:186:0x04a9, B:89:0x01ed, B:91:0x0206, B:93:0x022a, B:102:0x023d, B:104:0x0259, B:106:0x0268, B:107:0x026f, B:111:0x028c, B:114:0x02a4, B:116:0x02bd, B:109:0x027d, B:110:0x0284, B:121:0x02d3, B:123:0x02d9, B:124:0x02dd, B:126:0x02e6, B:128:0x02fa, B:127:0x02f5, B:142:0x034e, B:165:0x043c, B:172:0x0461, B:179:0x0486), top: B:219:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bd A[Catch: all -> 0x0090, Exception -> 0x0094, CancellationException -> 0x009c, ConnectException -> 0x00b1, ConnectTimeoutException -> 0x00b4, SocketTimeoutException -> 0x00b7, IOException -> 0x01d9, SSLException -> 0x01dc, SSLHandshakeException -> 0x01df, UnknownHostException -> 0x01e2, TRY_LEAVE, TryCatch #29 {all -> 0x0090, blocks: (B:12:0x003e, B:16:0x0056, B:60:0x00ee, B:62:0x0100, B:64:0x0160, B:66:0x016b, B:68:0x0171, B:70:0x017f, B:135:0x0319, B:148:0x036e, B:150:0x039c, B:156:0x03d4, B:158:0x0402, B:186:0x04a9, B:89:0x01ed, B:91:0x0206, B:93:0x022a, B:102:0x023d, B:104:0x0259, B:106:0x0268, B:107:0x026f, B:111:0x028c, B:114:0x02a4, B:116:0x02bd, B:109:0x027d, B:110:0x0284, B:121:0x02d3, B:123:0x02d9, B:124:0x02dd, B:126:0x02e6, B:128:0x02fa, B:127:0x02f5, B:142:0x034e, B:165:0x043c, B:172:0x0461, B:179:0x0486), top: B:219:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x039c A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #29 {all -> 0x0090, blocks: (B:12:0x003e, B:16:0x0056, B:60:0x00ee, B:62:0x0100, B:64:0x0160, B:66:0x016b, B:68:0x0171, B:70:0x017f, B:135:0x0319, B:148:0x036e, B:150:0x039c, B:156:0x03d4, B:158:0x0402, B:186:0x04a9, B:89:0x01ed, B:91:0x0206, B:93:0x022a, B:102:0x023d, B:104:0x0259, B:106:0x0268, B:107:0x026f, B:111:0x028c, B:114:0x02a4, B:116:0x02bd, B:109:0x027d, B:110:0x0284, B:121:0x02d3, B:123:0x02d9, B:124:0x02dd, B:126:0x02e6, B:128:0x02fa, B:127:0x02f5, B:142:0x034e, B:165:0x043c, B:172:0x0461, B:179:0x0486), top: B:219:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0402 A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #29 {all -> 0x0090, blocks: (B:12:0x003e, B:16:0x0056, B:60:0x00ee, B:62:0x0100, B:64:0x0160, B:66:0x016b, B:68:0x0171, B:70:0x017f, B:135:0x0319, B:148:0x036e, B:150:0x039c, B:156:0x03d4, B:158:0x0402, B:186:0x04a9, B:89:0x01ed, B:91:0x0206, B:93:0x022a, B:102:0x023d, B:104:0x0259, B:106:0x0268, B:107:0x026f, B:111:0x028c, B:114:0x02a4, B:116:0x02bd, B:109:0x027d, B:110:0x0284, B:121:0x02d3, B:123:0x02d9, B:124:0x02dd, B:126:0x02e6, B:128:0x02fa, B:127:0x02f5, B:142:0x034e, B:165:0x043c, B:172:0x0461, B:179:0x0486), top: B:219:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x042b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x033d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a m2540a(Request request, RequestCb requestCb) {
        String str;
        String str2;
        String str3;
        char c11;
        int i11;
        String singleHeaderFieldByKey;
        String str4 = "hostnameVerifier";
        String str5 = "sslSocketFactory";
        String str6 = "host";
        a aVar = new a();
        Throwable th2 = null;
        if (request != null && request.getUrl() != null) {
            Request requestBuild = request;
            HttpURLConnection httpURLConnectionM2541a = null;
            while (NetworkStatusHelper.isConnected()) {
                try {
                    try {
                        try {
                            try {
                                httpURLConnectionM2541a = m2541a(requestBuild);
                                if (ALog.isPrintLog(2)) {
                                    try {
                                        c11 = 0;
                                        ALog.m2655i("awcn.HttpConnector", "", requestBuild.getSeq(), "request URL", httpURLConnectionM2541a.getURL().toString());
                                        ALog.m2655i("awcn.HttpConnector", "", requestBuild.getSeq(), "request Method", httpURLConnectionM2541a.getRequestMethod());
                                        ALog.m2655i("awcn.HttpConnector", "", requestBuild.getSeq(), "request headers", httpURLConnectionM2541a.getRequestProperties().toString());
                                    } catch (ConnectException e11) {
                                        e = e11;
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONNECT_EXCEPTION, e);
                                        ALog.m2653e("awcn.HttpConnector", "HTTP Connect Exception", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM2541a != null) {
                                            try {
                                                httpURLConnectionM2541a.disconnect();
                                            } catch (Exception e12) {
                                                ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e12, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (SocketTimeoutException e13) {
                                        e = e13;
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SOCKET_TIME_OUT, e);
                                        ALog.m2653e("awcn.HttpConnector", "HTTP Socket Timeout", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM2541a != null) {
                                            try {
                                                httpURLConnectionM2541a.disconnect();
                                            } catch (Exception e14) {
                                                ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e14, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (UnknownHostException e15) {
                                        e = e15;
                                        str = str6;
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, e);
                                        ALog.m2654e("awcn.HttpConnector", "Unknown Host Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM2541a != null) {
                                        }
                                        return aVar;
                                    } catch (CancellationException e16) {
                                        e = e16;
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_REQUEST_CANCEL, e);
                                        ALog.m2653e("awcn.HttpConnector", "HTTP Request Cancel", requestBuild.getSeq(), e, new Object[0]);
                                        if (httpURLConnectionM2541a != null) {
                                            try {
                                                httpURLConnectionM2541a.disconnect();
                                            } catch (Exception e17) {
                                                ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e17, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (SSLHandshakeException e18) {
                                        e = e18;
                                        str2 = str4;
                                        str3 = str5;
                                        str = str6;
                                        C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                        ALog.m2654e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                        }
                                        if (httpURLConnectionM2541a != null) {
                                        }
                                        return aVar;
                                    } catch (SSLException e19) {
                                        e = e19;
                                        str2 = str4;
                                        str3 = str5;
                                        str = str6;
                                        C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                        ALog.m2654e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                        }
                                        if (httpURLConnectionM2541a != null) {
                                        }
                                        return aVar;
                                    } catch (ConnectTimeoutException e21) {
                                        e = e21;
                                        m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONN_TIME_OUT, e);
                                        ALog.m2653e("awcn.HttpConnector", "HTTP Connect Timeout", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM2541a != null) {
                                            try {
                                                httpURLConnectionM2541a.disconnect();
                                            } catch (Exception e22) {
                                                ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e22, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (IOException e23) {
                                        e = e23;
                                        str = str6;
                                        m2542a(requestBuild, aVar, requestCb, -404, e);
                                        ALog.m2654e("awcn.HttpConnector", "IO Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM2541a != null) {
                                        }
                                        return aVar;
                                    } catch (Exception e24) {
                                        e = e24;
                                        if ((e.getMessage() != null ? e.getMessage() : "").contains("not verified")) {
                                            C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                            m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_HOST_NOT_VERIFY_ERROR, e);
                                        } else {
                                            m2542a(requestBuild, aVar, requestCb, -101, e);
                                        }
                                        ALog.m2653e("awcn.HttpConnector", "HTTP Exception", requestBuild.getSeq(), e, new Object[0]);
                                        if (httpURLConnectionM2541a != null) {
                                            try {
                                                httpURLConnectionM2541a.disconnect();
                                            } catch (Exception e25) {
                                                ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e25, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        Throwable th4 = th;
                                        if (httpURLConnectionM2541a == null) {
                                            throw th4;
                                        }
                                        try {
                                            httpURLConnectionM2541a.disconnect();
                                            throw th4;
                                        } catch (Exception e26) {
                                            ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e26, new Object[0]);
                                            throw th4;
                                        }
                                    }
                                } else {
                                    c11 = 0;
                                }
                                requestBuild.f2186a.sendStart = System.currentTimeMillis();
                                RequestStatistic requestStatistic = requestBuild.f2186a;
                                str2 = str4;
                                str3 = str5;
                                try {
                                    requestStatistic.processTime = requestStatistic.sendStart - requestBuild.f2186a.start;
                                    httpURLConnectionM2541a.connect();
                                    m2539a(httpURLConnectionM2541a, requestBuild);
                                    requestBuild.f2186a.sendEnd = System.currentTimeMillis();
                                    RequestStatistic requestStatistic2 = requestBuild.f2186a;
                                    requestStatistic2.sendDataTime = requestStatistic2.sendEnd - requestBuild.f2186a.sendStart;
                                    aVar.f2251a = httpURLConnectionM2541a.getResponseCode();
                                    aVar.f2253c = HttpHelper.cloneMap(httpURLConnectionM2541a.getHeaderFields());
                                    String seq = requestBuild.getSeq();
                                    Integer numValueOf = Integer.valueOf(aVar.f2251a);
                                    Object[] objArr = new Object[2];
                                    objArr[c11] = "response code";
                                    objArr[1] = numValueOf;
                                    ALog.m2655i("awcn.HttpConnector", "", seq, objArr);
                                    String seq2 = requestBuild.getSeq();
                                    Map<String, List<String>> map = aVar.f2253c;
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c11] = "response headers";
                                    objArr2[1] = map;
                                    ALog.m2655i("awcn.HttpConnector", "", seq2, objArr2);
                                    if (!HttpHelper.checkRedirect(requestBuild, aVar.f2251a) || (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(aVar.f2253c, "Location")) == null) {
                                        str = str6;
                                        requestBuild.f2186a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f2253c, "Content-Encoding");
                                        requestBuild.f2186a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f2253c, "Content-Type");
                                        if (!"HEAD".equals(requestBuild.getMethod()) || (i11 = aVar.f2251a) == 304 || i11 == 204 || (i11 >= 100 && i11 < 200)) {
                                            if (requestCb != null) {
                                                requestCb.onResponseCode(aVar.f2251a, aVar.f2253c);
                                            }
                                            requestBuild.f2186a.rspStart = System.currentTimeMillis();
                                        } else {
                                            int contentLength = HttpHelper.parseContentLength(aVar.f2253c);
                                            aVar.f2254d = contentLength;
                                            requestBuild.f2186a.contentLength = contentLength;
                                            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(requestBuild.f2186a.contentEncoding);
                                            aVar.f2255e = zEqualsIgnoreCase;
                                            if (zEqualsIgnoreCase) {
                                                aVar.f2253c.remove("Content-Encoding");
                                                aVar.f2253c.remove("Content-Length");
                                            }
                                            if (requestCb != null) {
                                                requestCb.onResponseCode(aVar.f2251a, aVar.f2253c);
                                            }
                                            requestBuild.f2186a.rspStart = System.currentTimeMillis();
                                            m2543a(httpURLConnectionM2541a, requestBuild, aVar, requestCb);
                                        }
                                        RequestStatistic requestStatistic3 = requestBuild.f2186a;
                                        requestStatistic3.firstDataTime = requestStatistic3.rspStart - requestBuild.f2186a.sendEnd;
                                        if (!requestBuild.f2186a.isDone.get()) {
                                            requestBuild.f2186a.ret = 1;
                                            requestBuild.f2186a.statusCode = aVar.f2251a;
                                            requestBuild.f2186a.msg = "SUCCESS";
                                            requestBuild.f2186a.rspEnd = System.currentTimeMillis();
                                        }
                                        if (requestCb != null) {
                                            requestCb.onFinish(aVar.f2251a, "SUCCESS", requestBuild.f2186a);
                                        }
                                        try {
                                            httpURLConnectionM2541a.disconnect();
                                        } catch (Exception e27) {
                                            ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e27, new Object[0]);
                                        }
                                    } else {
                                        HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
                                        if (httpUrl != null) {
                                            String seq3 = requestBuild.getSeq();
                                            String string = httpUrl.toString();
                                            str = str6;
                                            try {
                                                Object[] objArr3 = new Object[2];
                                                objArr3[c11] = "to url";
                                                objArr3[1] = string;
                                                ALog.m2655i("awcn.HttpConnector", "redirect", seq3, objArr3);
                                                requestBuild = requestBuild.newBuilder().setMethod("GET").setBody(null).setUrl(httpUrl).setRedirectTimes(requestBuild.getRedirectTimes() + 1).setSslSocketFactory(null).setHostnameVerifier(null).build();
                                                requestBuild.f2186a.recordRedirect(aVar.f2251a, httpUrl.simpleUrlString());
                                                requestBuild.f2186a.locationUrl = singleHeaderFieldByKey;
                                                try {
                                                    httpURLConnectionM2541a.disconnect();
                                                } catch (Exception e28) {
                                                    ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e28, new Object[0]);
                                                }
                                                str6 = str;
                                                str4 = str2;
                                                str5 = str3;
                                                th2 = null;
                                            } catch (UnknownHostException e29) {
                                                e = e29;
                                                m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, e);
                                                ALog.m2654e("awcn.HttpConnector", "Unknown Host Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                NetworkStatusHelper.printNetworkDetail();
                                                if (httpURLConnectionM2541a != null) {
                                                    try {
                                                        httpURLConnectionM2541a.disconnect();
                                                    } catch (Exception e31) {
                                                        ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e31, new Object[0]);
                                                    }
                                                }
                                                return aVar;
                                            } catch (SSLHandshakeException e32) {
                                                e = e32;
                                                C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                                m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                                ALog.m2654e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                                }
                                                if (httpURLConnectionM2541a != null) {
                                                }
                                                return aVar;
                                            } catch (SSLException e33) {
                                                e = e33;
                                                C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                                m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                                ALog.m2654e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                                }
                                                if (httpURLConnectionM2541a != null) {
                                                }
                                                return aVar;
                                            } catch (IOException e34) {
                                                e = e34;
                                                m2542a(requestBuild, aVar, requestCb, -404, e);
                                                ALog.m2654e("awcn.HttpConnector", "IO Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                NetworkStatusHelper.printNetworkDetail();
                                                if (httpURLConnectionM2541a != null) {
                                                    try {
                                                        httpURLConnectionM2541a.disconnect();
                                                    } catch (Exception e35) {
                                                        ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e35, new Object[0]);
                                                    }
                                                }
                                                return aVar;
                                            }
                                        } else {
                                            str = str6;
                                            ALog.m2654e("awcn.HttpConnector", "redirect url is invalid!", requestBuild.getSeq(), "redirect url", singleHeaderFieldByKey);
                                            requestBuild.f2186a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f2253c, "Content-Encoding");
                                            requestBuild.f2186a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f2253c, "Content-Type");
                                            if ("HEAD".equals(requestBuild.getMethod())) {
                                                if (requestCb != null) {
                                                }
                                                requestBuild.f2186a.rspStart = System.currentTimeMillis();
                                                RequestStatistic requestStatistic32 = requestBuild.f2186a;
                                                requestStatistic32.firstDataTime = requestStatistic32.rspStart - requestBuild.f2186a.sendEnd;
                                                if (!requestBuild.f2186a.isDone.get()) {
                                                }
                                                if (requestCb != null) {
                                                }
                                                httpURLConnectionM2541a.disconnect();
                                            }
                                        }
                                    }
                                } catch (SSLHandshakeException e36) {
                                    e = e36;
                                    str = str6;
                                    C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                    m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                    ALog.m2654e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                    if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                        ALog.m2654e("awcn.HttpConnector", "SSL Error Info.", requestBuild.getSeq(), str3, ((HttpsURLConnection) httpURLConnectionM2541a).getSSLSocketFactory(), str2, ((HttpsURLConnection) httpURLConnectionM2541a).getHostnameVerifier());
                                    }
                                    if (httpURLConnectionM2541a != null) {
                                        try {
                                            httpURLConnectionM2541a.disconnect();
                                        } catch (Exception e37) {
                                            ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e37, new Object[0]);
                                        }
                                    }
                                    return aVar;
                                } catch (SSLException e38) {
                                    e = e38;
                                    str = str6;
                                    C2686c.a.f2343a.m2607b(requestBuild.getHost());
                                    m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                    ALog.m2654e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                    if (httpURLConnectionM2541a instanceof HttpsURLConnection) {
                                        ALog.m2654e("awcn.HttpConnector", "SSL Error Info.", requestBuild.getSeq(), str3, ((HttpsURLConnection) httpURLConnectionM2541a).getSSLSocketFactory(), str2, ((HttpsURLConnection) httpURLConnectionM2541a).getHostnameVerifier());
                                    }
                                    if (httpURLConnectionM2541a != null) {
                                        try {
                                            httpURLConnectionM2541a.disconnect();
                                        } catch (Exception e39) {
                                            ALog.m2653e("awcn.HttpConnector", "http disconnect", null, e39, new Object[0]);
                                        }
                                    }
                                    return aVar;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (SSLHandshakeException e41) {
                            e = e41;
                        } catch (SSLException e42) {
                            e = e42;
                        }
                    } catch (UnknownHostException e43) {
                        e = e43;
                    } catch (IOException e44) {
                        e = e44;
                    }
                } catch (ConnectException e45) {
                    e = e45;
                } catch (SocketTimeoutException e46) {
                    e = e46;
                } catch (CancellationException e47) {
                    e = e47;
                } catch (ConnectTimeoutException e48) {
                    e = e48;
                } catch (Exception e49) {
                    e = e49;
                }
            }
            m2542a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_NO_NETWORK, th2);
        } else if (requestCb != null) {
            requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), new RequestStatistic(null, null));
        }
        return aVar;
    }

    private C2668b() {
    }

    /* renamed from: a */
    private static void m2542a(Request request, a aVar, RequestCb requestCb, int i11, Throwable th2) {
        String errMsg = ErrorConstant.getErrMsg(i11);
        ALog.m2654e("awcn.HttpConnector", "onException", request.getSeq(), Constants.KEY_ERROR_CODE, Integer.valueOf(i11), "errMsg", errMsg, "url", request.getUrlString(), "host", request.getHost());
        if (aVar != null) {
            aVar.f2251a = i11;
        }
        if (!request.f2186a.isDone.get()) {
            request.f2186a.statusCode = i11;
            request.f2186a.msg = errMsg;
            request.f2186a.rspEnd = System.currentTimeMillis();
            if (i11 != -204) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(i11, errMsg, request.f2186a, th2));
            }
        }
        if (requestCb != null) {
            requestCb.onFinish(i11, errMsg, request.f2186a);
        }
    }

    /* renamed from: a */
    private static HttpURLConnection m2541a(Request request) throws IOException {
        HttpURLConnection httpURLConnection;
        Pair<String, Integer> wifiProxy = NetworkStatusHelper.getWifiProxy();
        Proxy proxy = wifiProxy != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) wifiProxy.first, ((Integer) wifiProxy.second).intValue())) : null;
        C2718d c2718dM2662a = C2718d.m2662a();
        if (NetworkStatusHelper.getStatus().isMobile() && c2718dM2662a != null) {
            proxy = c2718dM2662a.m2663b();
        }
        URL url = request.getUrl();
        if (proxy != null) {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxy));
        } else {
            httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
        }
        httpURLConnection.setConnectTimeout(request.getConnectTimeout());
        httpURLConnection.setReadTimeout(request.getReadTimeout());
        httpURLConnection.setRequestMethod(request.getMethod());
        if (request.containsBody()) {
            httpURLConnection.setDoOutput(true);
        }
        Map<String, String> headers = request.getHeaders();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
        }
        String host = headers.get("Host");
        if (host == null) {
            host = request.getHost();
        }
        String strConcatString = request.getHttpUrl().containsNonDefaultPort() ? StringUtils.concatString(host, com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR, String.valueOf(request.getHttpUrl().getPort())) : host;
        httpURLConnection.setRequestProperty("Host", strConcatString);
        if (NetworkStatusHelper.getApn().equals("cmwap")) {
            httpURLConnection.setRequestProperty(HttpConstant.X_ONLINE_HOST, strConcatString);
        }
        if (!headers.containsKey("Accept-Encoding")) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        }
        if (c2718dM2662a != null) {
            httpURLConnection.setRequestProperty("Authorization", c2718dM2662a.m2664c());
        }
        if (url.getProtocol().equalsIgnoreCase("https")) {
            m2544a(httpURLConnection, request, host);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m2544a(HttpURLConnection httpURLConnection, Request request, String str) {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            ALog.m2654e("awcn.HttpConnector", "supportHttps", "[supportHttps]Froyo 以下版本不支持https", new Object[0]);
            return;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        if (request.getSslSocketFactory() != null) {
            httpsURLConnection.setSSLSocketFactory(request.getSslSocketFactory());
        } else {
            SSLSocketFactory sSLSocketFactory = C2716b.f2438a;
            if (sSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                if (ALog.isPrintLog(2)) {
                    ALog.m2655i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "SslSocketFactory", C2716b.f2438a);
                }
            }
        }
        if (request.getHostnameVerifier() != null) {
            httpsURLConnection.setHostnameVerifier(request.getHostnameVerifier());
            return;
        }
        HostnameVerifier hostnameVerifier = C2716b.f2439b;
        if (hostnameVerifier != null) {
            httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            if (ALog.isPrintLog(2)) {
                ALog.m2655i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "HostnameVerifier", C2716b.f2439b);
                return;
            }
            return;
        }
        httpsURLConnection.setHostnameVerifier(new C2669c(str));
    }

    /* renamed from: a */
    private static int m2539a(HttpURLConnection httpURLConnection, Request request) throws IOException {
        int i11 = 0;
        if (!request.containsBody()) {
            return 0;
        }
        OutputStream outputStream = null;
        try {
            try {
                outputStream = httpURLConnection.getOutputStream();
                int iPostBody = request.postBody(outputStream);
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e11) {
                        ALog.m2653e("awcn.HttpConnector", "postData", request.getSeq(), e11, new Object[0]);
                    }
                }
                i11 = iPostBody;
            } catch (Exception e12) {
                ALog.m2653e("awcn.HttpConnector", "postData error", request.getSeq(), e12, new Object[0]);
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e13) {
                        ALog.m2653e("awcn.HttpConnector", "postData", request.getSeq(), e13, new Object[0]);
                    }
                }
            }
            long j11 = i11;
            request.f2186a.reqBodyInflateSize = j11;
            request.f2186a.reqBodyDeflateSize = j11;
            request.f2186a.sendDataSize = j11;
            return i11;
        } catch (Throwable th2) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    outputStream.close();
                } catch (IOException e14) {
                    ALog.m2653e("awcn.HttpConnector", "postData", request.getSeq(), e14, new Object[0]);
                }
            }
            throw th2;
        }
    }

    /* renamed from: a */
    private static void m2543a(HttpURLConnection httpURLConnection, Request request, a aVar, RequestCb requestCb) throws Throwable {
        InputStream errorStream;
        ByteArrayOutputStream byteArrayOutputStream;
        httpURLConnection.getURL().toString();
        C2715a c2715a = null;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException e11) {
            if (e11 instanceof FileNotFoundException) {
                ALog.m2657w("awcn.HttpConnector", "File not found", request.getSeq(), "url", request.getUrlString());
            }
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Exception e12) {
                ALog.m2653e("awcn.HttpConnector", "get error stream failed.", request.getSeq(), e12, new Object[0]);
                errorStream = null;
            }
        }
        if (errorStream == null) {
            m2542a(request, aVar, requestCb, -404, null);
            return;
        }
        if (requestCb == null) {
            int i11 = aVar.f2254d;
            if (i11 <= 0) {
                i11 = 1024;
            } else if (aVar.f2255e) {
                i11 *= 2;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i11);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            C2715a c2715a2 = new C2715a(errorStream);
            try {
                InputStream gZIPInputStream = aVar.f2255e ? new GZIPInputStream(c2715a2) : c2715a2;
                ByteArray byteArrayM2385a = null;
                while (!Thread.currentThread().isInterrupted()) {
                    if (byteArrayM2385a == null) {
                        byteArrayM2385a = C2609a.a.f2035a.m2385a(2048);
                    }
                    int from = byteArrayM2385a.readFrom(gZIPInputStream);
                    if (from != -1) {
                        if (byteArrayOutputStream != null) {
                            byteArrayM2385a.writeTo(byteArrayOutputStream);
                        } else {
                            requestCb.onDataReceive(byteArrayM2385a, false);
                            byteArrayM2385a = null;
                        }
                        long j11 = from;
                        request.f2186a.recDataSize += j11;
                        request.f2186a.rspBodyInflateSize += j11;
                    } else {
                        if (byteArrayOutputStream != null) {
                            byteArrayM2385a.recycle();
                        } else {
                            requestCb.onDataReceive(byteArrayM2385a, true);
                        }
                        if (byteArrayOutputStream != null) {
                            aVar.f2252b = byteArrayOutputStream.toByteArray();
                        }
                        request.f2186a.recDataTime = System.currentTimeMillis() - request.f2186a.rspStart;
                        request.f2186a.rspBodyDeflateSize = c2715a2.m2658a();
                        try {
                            gZIPInputStream.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                }
                throw new CancellationException("task cancelled");
            } catch (Throwable th2) {
                th = th2;
                c2715a = c2715a2;
                request.f2186a.recDataTime = System.currentTimeMillis() - request.f2186a.rspStart;
                request.f2186a.rspBodyDeflateSize = c2715a.m2658a();
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
