package anet.channel.session;

import android.os.Build;
import android.util.Pair;
import anet.channel.RequestCb;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.bytes.ByteArray;
import anet.channel.bytes.C2413a;
import anet.channel.request.Request;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.C2490c;
import anet.channel.util.ALog;
import anet.channel.util.C2519a;
import anet.channel.util.C2520b;
import anet.channel.util.C2522d;
import anet.channel.util.ErrorConstant;
import anet.channel.util.HttpConstant;
import anet.channel.util.HttpHelper;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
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
public class C2472b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: anet.channel.session.b$a */
    public static class a {

        /* renamed from: a */
        public int f1521a;

        /* renamed from: b */
        public byte[] f1522b;

        /* renamed from: c */
        public Map<String, List<String>> f1523c;

        /* renamed from: d */
        public int f1524d;

        /* renamed from: e */
        public boolean f1525e;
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
    public static a m1604a(Request request, RequestCb requestCb) {
        String str;
        String str2;
        String str3;
        char c2;
        int i2;
        String singleHeaderFieldByKey;
        String str4 = "hostnameVerifier";
        String str5 = "sslSocketFactory";
        String str6 = "host";
        a aVar = new a();
        Throwable th = null;
        if (request != null && request.getUrl() != null) {
            Request requestBuild = request;
            HttpURLConnection httpURLConnectionM1605a = null;
            while (NetworkStatusHelper.isConnected()) {
                try {
                    try {
                        try {
                            try {
                                httpURLConnectionM1605a = m1605a(requestBuild);
                                if (ALog.isPrintLog(2)) {
                                    try {
                                        c2 = 0;
                                        ALog.m1719i("awcn.HttpConnector", "", requestBuild.getSeq(), "request URL", httpURLConnectionM1605a.getURL().toString());
                                        ALog.m1719i("awcn.HttpConnector", "", requestBuild.getSeq(), "request Method", httpURLConnectionM1605a.getRequestMethod());
                                        ALog.m1719i("awcn.HttpConnector", "", requestBuild.getSeq(), "request headers", httpURLConnectionM1605a.getRequestProperties().toString());
                                    } catch (ConnectException e2) {
                                        e = e2;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONNECT_EXCEPTION, e);
                                        ALog.m1717e("awcn.HttpConnector", "HTTP Connect Exception", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM1605a != null) {
                                            try {
                                                httpURLConnectionM1605a.disconnect();
                                            } catch (Exception e3) {
                                                ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e3, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (SocketTimeoutException e4) {
                                        e = e4;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SOCKET_TIME_OUT, e);
                                        ALog.m1717e("awcn.HttpConnector", "HTTP Socket Timeout", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM1605a != null) {
                                            try {
                                                httpURLConnectionM1605a.disconnect();
                                            } catch (Exception e5) {
                                                ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e5, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (UnknownHostException e6) {
                                        e = e6;
                                        str = str6;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, e);
                                        ALog.m1718e("awcn.HttpConnector", "Unknown Host Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM1605a != null) {
                                        }
                                        return aVar;
                                    } catch (CancellationException e7) {
                                        e = e7;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_REQUEST_CANCEL, e);
                                        ALog.m1717e("awcn.HttpConnector", "HTTP Request Cancel", requestBuild.getSeq(), e, new Object[0]);
                                        if (httpURLConnectionM1605a != null) {
                                            try {
                                                httpURLConnectionM1605a.disconnect();
                                            } catch (Exception e8) {
                                                ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e8, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (SSLHandshakeException e10) {
                                        e = e10;
                                        str2 = str4;
                                        str3 = str5;
                                        str = str6;
                                        C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                        ALog.m1718e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                        }
                                        if (httpURLConnectionM1605a != null) {
                                        }
                                        return aVar;
                                    } catch (SSLException e11) {
                                        e = e11;
                                        str2 = str4;
                                        str3 = str5;
                                        str = str6;
                                        C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                        ALog.m1718e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                        }
                                        if (httpURLConnectionM1605a != null) {
                                        }
                                        return aVar;
                                    } catch (ConnectTimeoutException e12) {
                                        e = e12;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_CONN_TIME_OUT, e);
                                        ALog.m1717e("awcn.HttpConnector", "HTTP Connect Timeout", requestBuild.getSeq(), e, new Object[0]);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM1605a != null) {
                                            try {
                                                httpURLConnectionM1605a.disconnect();
                                            } catch (Exception e13) {
                                                ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e13, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (IOException e14) {
                                        e = e14;
                                        str = str6;
                                        m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_IO_EXCEPTION, e);
                                        ALog.m1718e("awcn.HttpConnector", "IO Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                        NetworkStatusHelper.printNetworkDetail();
                                        if (httpURLConnectionM1605a != null) {
                                        }
                                        return aVar;
                                    } catch (Exception e15) {
                                        e = e15;
                                        if ((e.getMessage() != null ? e.getMessage() : "").contains("not verified")) {
                                            C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                            m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_HOST_NOT_VERIFY_ERROR, e);
                                        } else {
                                            m1606a(requestBuild, aVar, requestCb, -101, e);
                                        }
                                        ALog.m1717e("awcn.HttpConnector", "HTTP Exception", requestBuild.getSeq(), e, new Object[0]);
                                        if (httpURLConnectionM1605a != null) {
                                            try {
                                                httpURLConnectionM1605a.disconnect();
                                            } catch (Exception e16) {
                                                ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e16, new Object[0]);
                                            }
                                        }
                                        return aVar;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        Throwable th3 = th;
                                        if (httpURLConnectionM1605a == null) {
                                            throw th3;
                                        }
                                        try {
                                            httpURLConnectionM1605a.disconnect();
                                            throw th3;
                                        } catch (Exception e17) {
                                            ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e17, new Object[0]);
                                            throw th3;
                                        }
                                    }
                                } else {
                                    c2 = 0;
                                }
                                requestBuild.f1456a.sendStart = System.currentTimeMillis();
                                RequestStatistic requestStatistic = requestBuild.f1456a;
                                str2 = str4;
                                str3 = str5;
                                try {
                                    requestStatistic.processTime = requestStatistic.sendStart - requestBuild.f1456a.start;
                                    httpURLConnectionM1605a.connect();
                                    m1603a(httpURLConnectionM1605a, requestBuild);
                                    requestBuild.f1456a.sendEnd = System.currentTimeMillis();
                                    RequestStatistic requestStatistic2 = requestBuild.f1456a;
                                    requestStatistic2.sendDataTime = requestStatistic2.sendEnd - requestBuild.f1456a.sendStart;
                                    aVar.f1521a = httpURLConnectionM1605a.getResponseCode();
                                    aVar.f1523c = HttpHelper.cloneMap(httpURLConnectionM1605a.getHeaderFields());
                                    String seq = requestBuild.getSeq();
                                    Integer numValueOf = Integer.valueOf(aVar.f1521a);
                                    Object[] objArr = new Object[2];
                                    objArr[c2] = "response code";
                                    objArr[1] = numValueOf;
                                    ALog.m1719i("awcn.HttpConnector", "", seq, objArr);
                                    String seq2 = requestBuild.getSeq();
                                    Map<String, List<String>> map = aVar.f1523c;
                                    Object[] objArr2 = new Object[2];
                                    objArr2[c2] = "response headers";
                                    objArr2[1] = map;
                                    ALog.m1719i("awcn.HttpConnector", "", seq2, objArr2);
                                    if (!HttpHelper.checkRedirect(requestBuild, aVar.f1521a) || (singleHeaderFieldByKey = HttpHelper.getSingleHeaderFieldByKey(aVar.f1523c, HttpConstant.LOCATION)) == null) {
                                        str = str6;
                                        requestBuild.f1456a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f1523c, HttpConstant.CONTENT_ENCODING);
                                        requestBuild.f1456a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f1523c, HttpConstant.CONTENT_TYPE);
                                        if (!Request.Method.HEAD.equals(requestBuild.getMethod()) || (i2 = aVar.f1521a) == 304 || i2 == 204 || (i2 >= 100 && i2 < 200)) {
                                            if (requestCb != null) {
                                                requestCb.onResponseCode(aVar.f1521a, aVar.f1523c);
                                            }
                                            requestBuild.f1456a.rspStart = System.currentTimeMillis();
                                        } else {
                                            int contentLength = HttpHelper.parseContentLength(aVar.f1523c);
                                            aVar.f1524d = contentLength;
                                            requestBuild.f1456a.contentLength = contentLength;
                                            boolean zEqualsIgnoreCase = HttpConstant.GZIP.equalsIgnoreCase(requestBuild.f1456a.contentEncoding);
                                            aVar.f1525e = zEqualsIgnoreCase;
                                            if (zEqualsIgnoreCase) {
                                                aVar.f1523c.remove(HttpConstant.CONTENT_ENCODING);
                                                aVar.f1523c.remove(HttpConstant.CONTENT_LENGTH);
                                            }
                                            if (requestCb != null) {
                                                requestCb.onResponseCode(aVar.f1521a, aVar.f1523c);
                                            }
                                            requestBuild.f1456a.rspStart = System.currentTimeMillis();
                                            m1607a(httpURLConnectionM1605a, requestBuild, aVar, requestCb);
                                        }
                                        RequestStatistic requestStatistic3 = requestBuild.f1456a;
                                        requestStatistic3.firstDataTime = requestStatistic3.rspStart - requestBuild.f1456a.sendEnd;
                                        if (!requestBuild.f1456a.isDone.get()) {
                                            requestBuild.f1456a.ret = 1;
                                            requestBuild.f1456a.statusCode = aVar.f1521a;
                                            requestBuild.f1456a.msg = HttpConstant.SUCCESS;
                                            requestBuild.f1456a.rspEnd = System.currentTimeMillis();
                                        }
                                        if (requestCb != null) {
                                            requestCb.onFinish(aVar.f1521a, HttpConstant.SUCCESS, requestBuild.f1456a);
                                        }
                                        try {
                                            httpURLConnectionM1605a.disconnect();
                                        } catch (Exception e18) {
                                            ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e18, new Object[0]);
                                        }
                                    } else {
                                        HttpUrl httpUrl = HttpUrl.parse(singleHeaderFieldByKey);
                                        if (httpUrl != null) {
                                            String seq3 = requestBuild.getSeq();
                                            String string = httpUrl.toString();
                                            str = str6;
                                            try {
                                                Object[] objArr3 = new Object[2];
                                                objArr3[c2] = "to url";
                                                objArr3[1] = string;
                                                ALog.m1719i("awcn.HttpConnector", "redirect", seq3, objArr3);
                                                requestBuild = requestBuild.newBuilder().setMethod(Request.Method.GET).setBody(null).setUrl(httpUrl).setRedirectTimes(requestBuild.getRedirectTimes() + 1).setSslSocketFactory(null).setHostnameVerifier(null).build();
                                                requestBuild.f1456a.recordRedirect(aVar.f1521a, httpUrl.simpleUrlString());
                                                requestBuild.f1456a.locationUrl = singleHeaderFieldByKey;
                                                try {
                                                    httpURLConnectionM1605a.disconnect();
                                                } catch (Exception e19) {
                                                    ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e19, new Object[0]);
                                                }
                                                str6 = str;
                                                str4 = str2;
                                                str5 = str3;
                                                th = null;
                                            } catch (UnknownHostException e20) {
                                                e = e20;
                                                m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_UNKNOWN_HOST_EXCEPTION, e);
                                                ALog.m1718e("awcn.HttpConnector", "Unknown Host Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                NetworkStatusHelper.printNetworkDetail();
                                                if (httpURLConnectionM1605a != null) {
                                                    try {
                                                        httpURLConnectionM1605a.disconnect();
                                                    } catch (Exception e21) {
                                                        ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e21, new Object[0]);
                                                    }
                                                }
                                                return aVar;
                                            } catch (SSLHandshakeException e22) {
                                                e = e22;
                                                C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                                m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                                ALog.m1718e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                                }
                                                if (httpURLConnectionM1605a != null) {
                                                }
                                                return aVar;
                                            } catch (SSLException e23) {
                                                e = e23;
                                                C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                                m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                                ALog.m1718e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                                }
                                                if (httpURLConnectionM1605a != null) {
                                                }
                                                return aVar;
                                            } catch (IOException e24) {
                                                e = e24;
                                                m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_IO_EXCEPTION, e);
                                                ALog.m1718e("awcn.HttpConnector", "IO Exception", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                                NetworkStatusHelper.printNetworkDetail();
                                                if (httpURLConnectionM1605a != null) {
                                                    try {
                                                        httpURLConnectionM1605a.disconnect();
                                                    } catch (Exception e25) {
                                                        ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e25, new Object[0]);
                                                    }
                                                }
                                                return aVar;
                                            }
                                        } else {
                                            str = str6;
                                            ALog.m1718e("awcn.HttpConnector", "redirect url is invalid!", requestBuild.getSeq(), "redirect url", singleHeaderFieldByKey);
                                            requestBuild.f1456a.contentEncoding = HttpHelper.getSingleHeaderFieldByKey(aVar.f1523c, HttpConstant.CONTENT_ENCODING);
                                            requestBuild.f1456a.contentType = HttpHelper.getSingleHeaderFieldByKey(aVar.f1523c, HttpConstant.CONTENT_TYPE);
                                            if (Request.Method.HEAD.equals(requestBuild.getMethod())) {
                                                if (requestCb != null) {
                                                }
                                                requestBuild.f1456a.rspStart = System.currentTimeMillis();
                                                RequestStatistic requestStatistic32 = requestBuild.f1456a;
                                                requestStatistic32.firstDataTime = requestStatistic32.rspStart - requestBuild.f1456a.sendEnd;
                                                if (!requestBuild.f1456a.isDone.get()) {
                                                }
                                                if (requestCb != null) {
                                                }
                                                httpURLConnectionM1605a.disconnect();
                                            }
                                        }
                                    }
                                } catch (SSLHandshakeException e26) {
                                    e = e26;
                                    str = str6;
                                    C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                    m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                    ALog.m1718e("awcn.HttpConnector", "HTTP Connect SSLHandshakeException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                    if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                        ALog.m1718e("awcn.HttpConnector", "SSL Error Info.", requestBuild.getSeq(), str3, ((HttpsURLConnection) httpURLConnectionM1605a).getSSLSocketFactory(), str2, ((HttpsURLConnection) httpURLConnectionM1605a).getHostnameVerifier());
                                    }
                                    if (httpURLConnectionM1605a != null) {
                                        try {
                                            httpURLConnectionM1605a.disconnect();
                                        } catch (Exception e27) {
                                            ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e27, new Object[0]);
                                        }
                                    }
                                    return aVar;
                                } catch (SSLException e28) {
                                    e = e28;
                                    str = str6;
                                    C2490c.a.f1613a.m1671b(requestBuild.getHost());
                                    m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_SSL_ERROR, e);
                                    ALog.m1718e("awcn.HttpConnector", "connect SSLException", requestBuild.getSeq(), str, requestBuild.getHost(), e);
                                    if (httpURLConnectionM1605a instanceof HttpsURLConnection) {
                                        ALog.m1718e("awcn.HttpConnector", "SSL Error Info.", requestBuild.getSeq(), str3, ((HttpsURLConnection) httpURLConnectionM1605a).getSSLSocketFactory(), str2, ((HttpsURLConnection) httpURLConnectionM1605a).getHostnameVerifier());
                                    }
                                    if (httpURLConnectionM1605a != null) {
                                        try {
                                            httpURLConnectionM1605a.disconnect();
                                        } catch (Exception e29) {
                                            ALog.m1717e("awcn.HttpConnector", "http disconnect", null, e29, new Object[0]);
                                        }
                                    }
                                    return aVar;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (SSLHandshakeException e30) {
                            e = e30;
                        } catch (SSLException e31) {
                            e = e31;
                        }
                    } catch (UnknownHostException e32) {
                        e = e32;
                    } catch (IOException e33) {
                        e = e33;
                    }
                } catch (ConnectException e34) {
                    e = e34;
                } catch (SocketTimeoutException e35) {
                    e = e35;
                } catch (CancellationException e36) {
                    e = e36;
                } catch (ConnectTimeoutException e37) {
                    e = e37;
                } catch (Exception e38) {
                    e = e38;
                }
            }
            m1606a(requestBuild, aVar, requestCb, ErrorConstant.ERROR_NO_NETWORK, th);
        } else if (requestCb != null) {
            requestCb.onFinish(-102, ErrorConstant.getErrMsg(-102), new RequestStatistic(null, null));
        }
        return aVar;
    }

    private C2472b() {
    }

    /* renamed from: a */
    private static void m1606a(Request request, a aVar, RequestCb requestCb, int i2, Throwable th) {
        String errMsg = ErrorConstant.getErrMsg(i2);
        ALog.m1718e("awcn.HttpConnector", "onException", request.getSeq(), "errorCode", Integer.valueOf(i2), "errMsg", errMsg, "url", request.getUrlString(), "host", request.getHost());
        if (aVar != null) {
            aVar.f1521a = i2;
        }
        if (!request.f1456a.isDone.get()) {
            request.f1456a.statusCode = i2;
            request.f1456a.msg = errMsg;
            request.f1456a.rspEnd = System.currentTimeMillis();
            if (i2 != -204) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(i2, errMsg, request.f1456a, th));
            }
        }
        if (requestCb != null) {
            requestCb.onFinish(i2, errMsg, request.f1456a);
        }
    }

    /* renamed from: a */
    private static HttpURLConnection m1605a(Request request) throws IOException {
        HttpURLConnection httpURLConnection;
        Pair<String, Integer> wifiProxy = NetworkStatusHelper.getWifiProxy();
        Proxy proxy = wifiProxy != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) wifiProxy.first, ((Integer) wifiProxy.second).intValue())) : null;
        C2522d c2522dM1726a = C2522d.m1726a();
        if (NetworkStatusHelper.getStatus().isMobile() && c2522dM1726a != null) {
            proxy = c2522dM1726a.m1727b();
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
        String host = headers.get(HttpConstant.HOST);
        if (host == null) {
            host = request.getHost();
        }
        String strConcatString = request.getHttpUrl().containsNonDefaultPort() ? StringUtils.concatString(host, ":", String.valueOf(request.getHttpUrl().getPort())) : host;
        httpURLConnection.setRequestProperty(HttpConstant.HOST, strConcatString);
        if (NetworkStatusHelper.getApn().equals("cmwap")) {
            httpURLConnection.setRequestProperty(HttpConstant.X_ONLINE_HOST, strConcatString);
        }
        if (!headers.containsKey(HttpConstant.ACCEPT_ENCODING)) {
            httpURLConnection.setRequestProperty(HttpConstant.ACCEPT_ENCODING, HttpConstant.GZIP);
        }
        if (c2522dM1726a != null) {
            httpURLConnection.setRequestProperty(HttpConstant.AUTHORIZATION, c2522dM1726a.m1728c());
        }
        if (url.getProtocol().equalsIgnoreCase("https")) {
            m1608a(httpURLConnection, request, host);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    /* renamed from: a */
    private static void m1608a(HttpURLConnection httpURLConnection, Request request, String str) {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            ALog.m1718e("awcn.HttpConnector", "supportHttps", "[supportHttps]Froyo 以下版本不支持https", new Object[0]);
            return;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        if (request.getSslSocketFactory() != null) {
            httpsURLConnection.setSSLSocketFactory(request.getSslSocketFactory());
        } else {
            SSLSocketFactory sSLSocketFactory = C2520b.f1708a;
            if (sSLSocketFactory != null) {
                httpsURLConnection.setSSLSocketFactory(sSLSocketFactory);
                if (ALog.isPrintLog(2)) {
                    ALog.m1719i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "SslSocketFactory", C2520b.f1708a);
                }
            }
        }
        if (request.getHostnameVerifier() != null) {
            httpsURLConnection.setHostnameVerifier(request.getHostnameVerifier());
            return;
        }
        HostnameVerifier hostnameVerifier = C2520b.f1709b;
        if (hostnameVerifier != null) {
            httpsURLConnection.setHostnameVerifier(hostnameVerifier);
            if (ALog.isPrintLog(2)) {
                ALog.m1719i("awcn.HttpConnector", "HttpSslUtil", request.getSeq(), "HostnameVerifier", C2520b.f1709b);
                return;
            }
            return;
        }
        httpsURLConnection.setHostnameVerifier(new C2473c(str));
    }

    /* renamed from: a */
    private static int m1603a(HttpURLConnection httpURLConnection, Request request) throws IOException {
        int i2 = 0;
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
                    } catch (IOException e2) {
                        ALog.m1717e("awcn.HttpConnector", "postData", request.getSeq(), e2, new Object[0]);
                    }
                }
                i2 = iPostBody;
            } catch (Exception e3) {
                ALog.m1717e("awcn.HttpConnector", "postData error", request.getSeq(), e3, new Object[0]);
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e4) {
                        ALog.m1717e("awcn.HttpConnector", "postData", request.getSeq(), e4, new Object[0]);
                    }
                }
            }
            long j2 = i2;
            request.f1456a.reqBodyInflateSize = j2;
            request.f1456a.reqBodyDeflateSize = j2;
            request.f1456a.sendDataSize = j2;
            return i2;
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    outputStream.close();
                } catch (IOException e5) {
                    ALog.m1717e("awcn.HttpConnector", "postData", request.getSeq(), e5, new Object[0]);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static void m1607a(HttpURLConnection httpURLConnection, Request request, a aVar, RequestCb requestCb) throws Throwable {
        InputStream errorStream;
        ByteArrayOutputStream byteArrayOutputStream;
        httpURLConnection.getURL().toString();
        C2519a c2519a = null;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException e2) {
            if (e2 instanceof FileNotFoundException) {
                ALog.m1721w("awcn.HttpConnector", "File not found", request.getSeq(), "url", request.getUrlString());
            }
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Exception e3) {
                ALog.m1717e("awcn.HttpConnector", "get error stream failed.", request.getSeq(), e3, new Object[0]);
                errorStream = null;
            }
        }
        if (errorStream == null) {
            m1606a(request, aVar, requestCb, ErrorConstant.ERROR_IO_EXCEPTION, null);
            return;
        }
        if (requestCb == null) {
            int i2 = aVar.f1524d;
            if (i2 <= 0) {
                i2 = 1024;
            } else if (aVar.f1525e) {
                i2 *= 2;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i2);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            C2519a c2519a2 = new C2519a(errorStream);
            try {
                InputStream gZIPInputStream = aVar.f1525e ? new GZIPInputStream(c2519a2) : c2519a2;
                ByteArray byteArrayM1449a = null;
                while (!Thread.currentThread().isInterrupted()) {
                    if (byteArrayM1449a == null) {
                        byteArrayM1449a = C2413a.a.f1305a.m1449a(2048);
                    }
                    int from = byteArrayM1449a.readFrom(gZIPInputStream);
                    if (from != -1) {
                        if (byteArrayOutputStream != null) {
                            byteArrayM1449a.writeTo(byteArrayOutputStream);
                        } else {
                            requestCb.onDataReceive(byteArrayM1449a, false);
                            byteArrayM1449a = null;
                        }
                        long j2 = from;
                        request.f1456a.recDataSize += j2;
                        request.f1456a.rspBodyInflateSize += j2;
                    } else {
                        if (byteArrayOutputStream != null) {
                            byteArrayM1449a.recycle();
                        } else {
                            requestCb.onDataReceive(byteArrayM1449a, true);
                        }
                        if (byteArrayOutputStream != null) {
                            aVar.f1522b = byteArrayOutputStream.toByteArray();
                        }
                        request.f1456a.recDataTime = System.currentTimeMillis() - request.f1456a.rspStart;
                        request.f1456a.rspBodyDeflateSize = c2519a2.m1722a();
                        try {
                            gZIPInputStream.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                }
                throw new CancellationException("task cancelled");
            } catch (Throwable th) {
                th = th;
                c2519a = c2519a2;
                request.f1456a.recDataTime = System.currentTimeMillis() - request.f1456a.rspStart;
                request.f1456a.rspBodyDeflateSize = c2519a.m1722a();
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
