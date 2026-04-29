package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import android.util.Base64InputStream;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ENV;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.request.Request;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2513d;
import anet.channel.util.ALog;
import anet.channel.util.C2526g;
import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: anet.channel.strategy.dispatch.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
class C2495b {

    /* renamed from: a */
    static AtomicInteger f1627a = new AtomicInteger(0);

    /* renamed from: b */
    static HostnameVerifier f1628b = new C2496c();

    /* renamed from: c */
    static Random f1629c = new Random();

    /* renamed from: a */
    public static List<IConnStrategy> m1680a(String str) {
        List<IConnStrategy> connStrategyListByHost = Collections.EMPTY_LIST;
        if (!NetworkStatusHelper.isProxy()) {
            connStrategyListByHost = StrategyCenter.getInstance().getConnStrategyListByHost(DispatchConstants.getAmdcServerDomain());
            ListIterator<IConnStrategy> listIterator = connStrategyListByHost.listIterator();
            while (listIterator.hasNext()) {
                if (!listIterator.next().getProtocol().protocol.equalsIgnoreCase(str)) {
                    listIterator.remove();
                }
            }
        }
        return connStrategyListByHost;
    }

    /* renamed from: a */
    public static void m1683a(Map map) {
        String schemeByHost;
        String strM1679a;
        IConnStrategy iConnStrategyRemove;
        String strM1679a2;
        if (map == null) {
            return;
        }
        if (AmdcRuntimeInfo.isForceHttps()) {
            schemeByHost = "https";
        } else {
            schemeByHost = StrategyCenter.getInstance().getSchemeByHost(DispatchConstants.getAmdcServerDomain(), "http");
        }
        List<IConnStrategy> listM1680a = m1680a(schemeByHost);
        for (int i9 = 0; i9 < 3; i9++) {
            HashMap map2 = new HashMap(map);
            if (i9 != 2) {
                iConnStrategyRemove = !listM1680a.isEmpty() ? listM1680a.remove(0) : null;
                if (iConnStrategyRemove != null) {
                    strM1679a2 = m1679a(schemeByHost, iConnStrategyRemove.getIp(), iConnStrategyRemove.getPort(), map2, i9);
                } else {
                    strM1679a2 = m1679a(schemeByHost, (String) null, 0, map2, i9);
                }
            } else {
                String[] amdcServerFixIp = DispatchConstants.getAmdcServerFixIp();
                if (amdcServerFixIp != null && amdcServerFixIp.length > 0) {
                    strM1679a = m1679a(schemeByHost, amdcServerFixIp[f1629c.nextInt(amdcServerFixIp.length)], 0, map2, i9);
                } else {
                    strM1679a = m1679a(schemeByHost, (String) null, 0, map2, i9);
                }
                String str = strM1679a;
                iConnStrategyRemove = null;
                strM1679a2 = str;
            }
            int iM1677a = m1677a(strM1679a2, map2, i9);
            if (iConnStrategyRemove != null) {
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = iM1677a == 0;
                StrategyCenter.getInstance().notifyConnEvent(DispatchConstants.getAmdcServerDomain(), iConnStrategyRemove, connEvent);
            }
            if (iM1677a == 0 || iM1677a == 2) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static String m1679a(String str, String str2, int i9, Map<String, String> map, int i10) {
        StringBuilder sb = new StringBuilder(64);
        if (!AmdcRuntimeInfo.isForceHttps() && i10 == 2 && "https".equalsIgnoreCase(str) && f1629c.nextBoolean()) {
            str = "http";
        }
        sb.append(str);
        sb.append(HttpConstant.SCHEME_SPLIT);
        if (str2 != null) {
            if (C2513d.m1711b(str2)) {
                sb.append('[');
                sb.append(str2);
                sb.append(']');
            } else {
                sb.append(str2);
            }
            if (i9 == 0) {
                i9 = "https".equalsIgnoreCase(str) ? 443 : 80;
            }
            sb.append(":");
            sb.append(i9);
        } else {
            sb.append(DispatchConstants.getAmdcServerDomain());
        }
        sb.append(DispatchConstants.serverPath);
        TreeMap treeMap = new TreeMap();
        treeMap.put("appkey", map.remove("appkey"));
        treeMap.put(DispatchConstants.VERSION, map.remove(DispatchConstants.VERSION));
        treeMap.put(DispatchConstants.PLATFORM, map.remove(DispatchConstants.PLATFORM));
        sb.append('?');
        sb.append(C2513d.m1709a(treeMap, "utf-8"));
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02dd A[Catch: all -> 0x02e2, TryCatch #0 {all -> 0x02e2, blocks: (B:115:0x02d3, B:117:0x02dd, B:120:0x02e5, B:123:0x02ee, B:125:0x02f2, B:127:0x02f6, B:131:0x02fe, B:133:0x0308, B:132:0x0304), top: B:146:0x02d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ee A[Catch: all -> 0x02e2, TRY_ENTER, TryCatch #0 {all -> 0x02e2, blocks: (B:115:0x02d3, B:117:0x02dd, B:120:0x02e5, B:123:0x02ee, B:125:0x02f2, B:127:0x02f6, B:131:0x02fe, B:133:0x0308, B:132:0x0304), top: B:146:0x02d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0315 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d1  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m1677a(String str, Map map, int i9) {
        URL url;
        HttpURLConnection httpURLConnection;
        String message;
        int i10;
        int i11;
        int i12;
        String str2 = "AMDC" + String.valueOf(f1627a.incrementAndGet());
        ALog.m1719i("awcn.DispatchCore", "send amdc request", str2, "url", str, "\nhost", map.get(DispatchConstants.DOMAIN).toString());
        ENV env = (ENV) map.remove("Env");
        try {
            url = new URL(str);
            try {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                try {
                    httpURLConnection.setConnectTimeout(20000);
                    httpURLConnection.setReadTimeout(20000);
                    httpURLConnection.setRequestMethod(Request.Method.POST);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.addRequestProperty("Connection", "close");
                    httpURLConnection.addRequestProperty(HttpConstant.ACCEPT_ENCODING, HttpConstant.GZIP);
                    httpURLConnection.addRequestProperty(HttpConstant.HOST, DispatchConstants.getAmdcServerDomain());
                    httpURLConnection.setInstanceFollowRedirects(false);
                    if (url.getProtocol().equals("https")) {
                        try {
                            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f1628b);
                            if (AwcnConfig.isHttpsSniEnable()) {
                                i12 = 1;
                                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new C2526g(DispatchConstants.getAmdcServerDomain()));
                            } else {
                                i12 = 1;
                            }
                            if (ALog.isPrintLog(i12)) {
                                String string = httpURLConnection.getRequestProperties().toString();
                                Object[] objArr = new Object[2];
                                objArr[0] = "headers";
                                objArr[i12] = string;
                                ALog.m1716d("awcn.DispatchCore", "amdc request.", str2, objArr);
                            }
                            httpURLConnection.getOutputStream().write(C2513d.m1709a(map, "utf-8").getBytes());
                            int responseCode = httpURLConnection.getResponseCode();
                            if (ALog.isPrintLog(i12)) {
                                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = "\nheaders";
                                objArr2[i12] = headerFields;
                                ALog.m1716d("awcn.DispatchCore", "amdc response. code: " + responseCode, str2, objArr2);
                            }
                            if (responseCode != 200) {
                                int i13 = (responseCode == 302 || responseCode == 307) ? 2 : 1;
                                m1682a(String.valueOf(responseCode), "response code not 200", url, i9, i13);
                                try {
                                    httpURLConnection.disconnect();
                                    return i13;
                                } catch (Exception e10) {
                                    ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e10, new Object[0]);
                                    return i13;
                                }
                            }
                            String headerField = httpURLConnection.getHeaderField("x-am-code");
                            if (!"1000".equals(headerField)) {
                                int i14 = ("1007".equals(headerField) || "1008".equals(headerField)) ? 2 : 1;
                                m1682a(headerField, "return code: " + headerField, url, i9, i14);
                                try {
                                    httpURLConnection.disconnect();
                                    return i14;
                                } catch (Exception e11) {
                                    ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e11, new Object[0]);
                                    return i14;
                                }
                            }
                            String headerField2 = httpURLConnection.getHeaderField("x-am-sign");
                            if (TextUtils.isEmpty(headerField2)) {
                                m1682a("-1001", "response sign is empty", url, i9, 1);
                                try {
                                    httpURLConnection.disconnect();
                                    return 1;
                                } catch (Exception e12) {
                                    ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e12, new Object[0]);
                                    return 1;
                                }
                            }
                            String strM1678a = m1678a(httpURLConnection.getInputStream(), HttpConstant.GZIP.equalsIgnoreCase(httpURLConnection.getContentEncoding()));
                            if (ALog.isPrintLog(1)) {
                                ALog.m1716d("awcn.DispatchCore", "amdc response body", str2, "\nbody", strM1678a);
                            }
                            try {
                                m1681a(str, r1.length, httpURLConnection.getContentLength());
                                if (TextUtils.isEmpty(strM1678a)) {
                                    m1682a("-1002", "read answer error", url, i9, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 1;
                                    } catch (Exception e13) {
                                        ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e13, new Object[0]);
                                        return 1;
                                    }
                                }
                                IAmdcSign sign = AmdcRuntimeInfo.getSign();
                                String strSign = sign != null ? sign.sign(strM1678a) : null;
                                if (!strSign.equalsIgnoreCase(headerField2)) {
                                    ALog.m1718e("awcn.DispatchCore", "check ret sign failed", str2, "retSign", headerField2, "checkSign", strSign);
                                    m1682a("-1003", "check sign failed", url, i9, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 1;
                                    } catch (Exception e14) {
                                        ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e14, new Object[0]);
                                        return 1;
                                    }
                                }
                                try {
                                    JSONObject jSONObject = (JSONObject) new JSONTokener(strM1678a).nextValue();
                                    if (GlobalAppRuntimeInfo.getEnv() != env) {
                                        ALog.m1721w("awcn.DispatchCore", "env change, do not notify result", str2, new Object[0]);
                                        try {
                                            httpURLConnection.disconnect();
                                            return 0;
                                        } catch (Exception e15) {
                                            ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e15, new Object[0]);
                                            return 0;
                                        }
                                    }
                                    HttpDispatcher.getInstance().m1673a(new DispatchEvent(1, jSONObject));
                                    m1682a(headerField, "request success", url, i9, 0);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 0;
                                    } catch (Exception e16) {
                                        ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e16, new Object[0]);
                                        return 0;
                                    }
                                } catch (JSONException unused) {
                                    HttpDispatcher.getInstance().m1673a(new DispatchEvent(0, null));
                                    ALog.m1718e("awcn.DispatchCore", "resolve amdc anser failed", str2, new Object[0]);
                                    m1682a("-1004", "resolve answer failed", url, i9, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception e17) {
                                        ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e17, new Object[0]);
                                    }
                                    return 1;
                                }
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            message = th.getMessage();
                            if (TextUtils.isEmpty(message)) {
                            }
                            if (!AmdcRuntimeInfo.isTimeoutRetryEnable()) {
                            }
                            Object[] objArr3 = new Object[i10];
                            objArr3[0] = th;
                            ALog.m1719i("awcn.DispatchCore", "amdc request fail", str2, objArr3);
                            if (httpURLConnection != null) {
                            }
                            return i11;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                httpURLConnection = null;
                message = th.getMessage();
                if (TextUtils.isEmpty(message)) {
                }
                if (!AmdcRuntimeInfo.isTimeoutRetryEnable()) {
                    i10 = 1;
                    m1682a("-1000", message, url, i9, 1);
                    i11 = 1;
                }
                Object[] objArr32 = new Object[i10];
                objArr32[0] = th;
                ALog.m1719i("awcn.DispatchCore", "amdc request fail", str2, objArr32);
                if (httpURLConnection != null) {
                }
                return i11;
            }
        } catch (Throwable th5) {
            th = th5;
            url = null;
        }
        try {
            message = th.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = th.toString();
            }
            if (!AmdcRuntimeInfo.isTimeoutRetryEnable() && ((th instanceof SocketTimeoutException) || (th instanceof ConnectException) || (th instanceof UnknownHostException))) {
                m1682a("-1000", message, url, i9, 2);
                i10 = 1;
                i11 = 2;
            } else {
                i10 = 1;
                m1682a("-1000", message, url, i9, 1);
                i11 = 1;
            }
            Object[] objArr322 = new Object[i10];
            objArr322[0] = th;
            ALog.m1719i("awcn.DispatchCore", "amdc request fail", str2, objArr322);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e18) {
                    ALog.m1717e("awcn.DispatchCore", "http disconnect failed", null, e18, new Object[0]);
                }
            }
            return i11;
        } finally {
        }
    }

    /* renamed from: a */
    public static String m1678a(InputStream inputStream, boolean z9) throws Throwable {
        Throwable th;
        IOException e10;
        FilterInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        if (z9) {
            try {
                try {
                    bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                } catch (IOException e11) {
                    e10 = e11;
                    ALog.m1717e("awcn.DispatchCore", "", null, e10, new Object[0]);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    bufferedInputStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        }
        FilterInputStream base64InputStream = new Base64InputStream(bufferedInputStream, 0);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i9 = base64InputStream.read(bArr);
                if (i9 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i9);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "utf-8");
            try {
                base64InputStream.close();
            } catch (IOException unused3) {
            }
            return str;
        } catch (IOException e12) {
            e10 = e12;
            bufferedInputStream = base64InputStream;
            ALog.m1717e("awcn.DispatchCore", "", null, e10, new Object[0]);
            bufferedInputStream.close();
            return null;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream = base64InputStream;
            bufferedInputStream.close();
            throw th;
        }
    }

    /* renamed from: a */
    public static void m1682a(String str, String str2, URL url, int i9, int i10) {
        if ((i10 != 1 || i9 == 2) && GlobalAppRuntimeInfo.isTargetProcess()) {
            try {
                AmdcStatistic amdcStatistic = new AmdcStatistic();
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                if (url != null) {
                    amdcStatistic.host = url.getHost();
                    amdcStatistic.url = url.toString();
                }
                amdcStatistic.retryTimes = i9;
                AppMonitor.getInstance().commitStat(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1681a(String str, long j9, long j10) {
        try {
            FlowStat flowStat = new FlowStat();
            flowStat.refer = "amdc";
            flowStat.protocoltype = "http";
            flowStat.req_identifier = str;
            flowStat.upstream = j9;
            flowStat.downstream = j10;
            NetworkAnalysis.getInstance().commitFlow(flowStat);
        } catch (Exception e10) {
            ALog.m1717e("awcn.DispatchCore", "commit flow info failed!", null, e10, new Object[0]);
        }
    }
}
