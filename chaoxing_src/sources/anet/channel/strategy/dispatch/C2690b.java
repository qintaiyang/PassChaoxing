package anet.channel.strategy.dispatch;

import android.text.TextUtils;
import android.util.Base64InputStream;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.entity.ENV;
import anet.channel.flow.FlowStat;
import anet.channel.flow.NetworkAnalysis;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.ConnEvent;
import anet.channel.strategy.IConnStrategy;
import anet.channel.strategy.StrategyCenter;
import anet.channel.strategy.utils.C2708d;
import anet.channel.util.ALog;
import anet.channel.util.C2721g;
import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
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
class C2690b {

    /* renamed from: a */
    static AtomicInteger f2357a = new AtomicInteger(0);

    /* renamed from: b */
    static HostnameVerifier f2358b = new C2691c();

    /* renamed from: c */
    static Random f2359c = new Random();

    /* renamed from: a */
    public static List<IConnStrategy> m2616a(String str) {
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
    public static void m2619a(Map map) {
        String schemeByHost;
        String strM2615a;
        IConnStrategy iConnStrategyRemove;
        String strM2615a2;
        if (map == null) {
            return;
        }
        if (AmdcRuntimeInfo.isForceHttps()) {
            schemeByHost = "https";
        } else {
            schemeByHost = StrategyCenter.getInstance().getSchemeByHost(DispatchConstants.getAmdcServerDomain(), "http");
        }
        List<IConnStrategy> listM2616a = m2616a(schemeByHost);
        for (int i11 = 0; i11 < 3; i11++) {
            HashMap map2 = new HashMap(map);
            if (i11 != 2) {
                iConnStrategyRemove = !listM2616a.isEmpty() ? listM2616a.remove(0) : null;
                if (iConnStrategyRemove != null) {
                    strM2615a2 = m2615a(schemeByHost, iConnStrategyRemove.getIp(), iConnStrategyRemove.getPort(), map2, i11);
                } else {
                    strM2615a2 = m2615a(schemeByHost, (String) null, 0, map2, i11);
                }
            } else {
                String[] amdcServerFixIp = DispatchConstants.getAmdcServerFixIp();
                if (amdcServerFixIp != null && amdcServerFixIp.length > 0) {
                    strM2615a = m2615a(schemeByHost, amdcServerFixIp[f2359c.nextInt(amdcServerFixIp.length)], 0, map2, i11);
                } else {
                    strM2615a = m2615a(schemeByHost, (String) null, 0, map2, i11);
                }
                String str = strM2615a;
                iConnStrategyRemove = null;
                strM2615a2 = str;
            }
            int iM2613a = m2613a(strM2615a2, map2, i11);
            if (iConnStrategyRemove != null) {
                ConnEvent connEvent = new ConnEvent();
                connEvent.isSuccess = iM2613a == 0;
                StrategyCenter.getInstance().notifyConnEvent(DispatchConstants.getAmdcServerDomain(), iConnStrategyRemove, connEvent);
            }
            if (iM2613a == 0 || iM2613a == 2) {
                return;
            }
        }
    }

    /* renamed from: a */
    private static String m2615a(String str, String str2, int i11, Map<String, String> map, int i12) {
        StringBuilder sb2 = new StringBuilder(64);
        if (!AmdcRuntimeInfo.isForceHttps() && i12 == 2 && "https".equalsIgnoreCase(str) && f2359c.nextBoolean()) {
            str = "http";
        }
        sb2.append(str);
        sb2.append(HttpConstant.SCHEME_SPLIT);
        if (str2 != null) {
            if (C2708d.m2647b(str2)) {
                sb2.append('[');
                sb2.append(str2);
                sb2.append(']');
            } else {
                sb2.append(str2);
            }
            if (i11 == 0) {
                i11 = "https".equalsIgnoreCase(str) ? 443 : 80;
            }
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(i11);
        } else {
            sb2.append(DispatchConstants.getAmdcServerDomain());
        }
        sb2.append(DispatchConstants.serverPath);
        TreeMap treeMap = new TreeMap();
        treeMap.put("appkey", map.remove("appkey"));
        treeMap.put("v", map.remove("v"));
        treeMap.put("platform", map.remove("platform"));
        sb2.append('?');
        sb2.append(C2708d.m2645a(treeMap, "utf-8"));
        return sb2.toString();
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
    public static int m2613a(String str, Map map, int i11) {
        URL url;
        HttpURLConnection httpURLConnection;
        String message;
        int i12;
        int i13;
        int i14;
        String str2 = "AMDC" + String.valueOf(f2357a.incrementAndGet());
        ALog.m2655i("awcn.DispatchCore", "send amdc request", str2, "url", str, "\nhost", map.get("domain").toString());
        ENV env = (ENV) map.remove("Env");
        try {
            url = new URL(str);
            try {
                httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                try {
                    httpURLConnection.setConnectTimeout(20000);
                    httpURLConnection.setReadTimeout(20000);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.addRequestProperty("Connection", "close");
                    httpURLConnection.addRequestProperty("Accept-Encoding", "gzip");
                    httpURLConnection.addRequestProperty("Host", DispatchConstants.getAmdcServerDomain());
                    httpURLConnection.setInstanceFollowRedirects(false);
                    if (url.getProtocol().equals("https")) {
                        try {
                            ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(f2358b);
                            if (AwcnConfig.isHttpsSniEnable()) {
                                i14 = 1;
                                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new C2721g(DispatchConstants.getAmdcServerDomain()));
                            } else {
                                i14 = 1;
                            }
                            if (ALog.isPrintLog(i14)) {
                                String string = httpURLConnection.getRequestProperties().toString();
                                Object[] objArr = new Object[2];
                                objArr[0] = "headers";
                                objArr[i14] = string;
                                ALog.m2652d("awcn.DispatchCore", "amdc request.", str2, objArr);
                            }
                            httpURLConnection.getOutputStream().write(C2708d.m2645a(map, "utf-8").getBytes());
                            int responseCode = httpURLConnection.getResponseCode();
                            if (ALog.isPrintLog(i14)) {
                                Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                                Object[] objArr2 = new Object[2];
                                objArr2[0] = "\nheaders";
                                objArr2[i14] = headerFields;
                                ALog.m2652d("awcn.DispatchCore", "amdc response. code: " + responseCode, str2, objArr2);
                            }
                            if (responseCode != 200) {
                                int i15 = (responseCode == 302 || responseCode == 307) ? 2 : 1;
                                m2618a(String.valueOf(responseCode), "response code not 200", url, i11, i15);
                                try {
                                    httpURLConnection.disconnect();
                                    return i15;
                                } catch (Exception e11) {
                                    ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e11, new Object[0]);
                                    return i15;
                                }
                            }
                            String headerField = httpURLConnection.getHeaderField("x-am-code");
                            if (!com.tencent.connect.common.Constants.DEFAULT_UIN.equals(headerField)) {
                                int i16 = ("1007".equals(headerField) || "1008".equals(headerField)) ? 2 : 1;
                                m2618a(headerField, "return code: " + headerField, url, i11, i16);
                                try {
                                    httpURLConnection.disconnect();
                                    return i16;
                                } catch (Exception e12) {
                                    ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e12, new Object[0]);
                                    return i16;
                                }
                            }
                            String headerField2 = httpURLConnection.getHeaderField("x-am-sign");
                            if (TextUtils.isEmpty(headerField2)) {
                                m2618a("-1001", "response sign is empty", url, i11, 1);
                                try {
                                    httpURLConnection.disconnect();
                                    return 1;
                                } catch (Exception e13) {
                                    ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e13, new Object[0]);
                                    return 1;
                                }
                            }
                            String strM2614a = m2614a(httpURLConnection.getInputStream(), "gzip".equalsIgnoreCase(httpURLConnection.getContentEncoding()));
                            if (ALog.isPrintLog(1)) {
                                ALog.m2652d("awcn.DispatchCore", "amdc response body", str2, "\nbody", strM2614a);
                            }
                            try {
                                m2617a(str, r1.length, httpURLConnection.getContentLength());
                                if (TextUtils.isEmpty(strM2614a)) {
                                    m2618a("-1002", "read answer error", url, i11, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 1;
                                    } catch (Exception e14) {
                                        ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e14, new Object[0]);
                                        return 1;
                                    }
                                }
                                IAmdcSign sign = AmdcRuntimeInfo.getSign();
                                String strSign = sign != null ? sign.sign(strM2614a) : null;
                                if (!strSign.equalsIgnoreCase(headerField2)) {
                                    ALog.m2654e("awcn.DispatchCore", "check ret sign failed", str2, "retSign", headerField2, "checkSign", strSign);
                                    m2618a("-1003", "check sign failed", url, i11, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 1;
                                    } catch (Exception e15) {
                                        ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e15, new Object[0]);
                                        return 1;
                                    }
                                }
                                try {
                                    JSONObject jSONObject = (JSONObject) new JSONTokener(strM2614a).nextValue();
                                    if (GlobalAppRuntimeInfo.getEnv() != env) {
                                        ALog.m2657w("awcn.DispatchCore", "env change, do not notify result", str2, new Object[0]);
                                        try {
                                            httpURLConnection.disconnect();
                                            return 0;
                                        } catch (Exception e16) {
                                            ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e16, new Object[0]);
                                            return 0;
                                        }
                                    }
                                    HttpDispatcher.getInstance().m2609a(new DispatchEvent(1, jSONObject));
                                    m2618a(headerField, "request success", url, i11, 0);
                                    try {
                                        httpURLConnection.disconnect();
                                        return 0;
                                    } catch (Exception e17) {
                                        ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e17, new Object[0]);
                                        return 0;
                                    }
                                } catch (JSONException unused) {
                                    HttpDispatcher.getInstance().m2609a(new DispatchEvent(0, null));
                                    ALog.m2654e("awcn.DispatchCore", "resolve amdc anser failed", str2, new Object[0]);
                                    m2618a("-1004", "resolve answer failed", url, i11, 1);
                                    try {
                                        httpURLConnection.disconnect();
                                    } catch (Exception e18) {
                                        ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e18, new Object[0]);
                                    }
                                    return 1;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            message = th.getMessage();
                            if (TextUtils.isEmpty(message)) {
                            }
                            if (!AmdcRuntimeInfo.isTimeoutRetryEnable()) {
                            }
                            Object[] objArr3 = new Object[i12];
                            objArr3[0] = th;
                            ALog.m2655i("awcn.DispatchCore", "amdc request fail", str2, objArr3);
                            if (httpURLConnection != null) {
                            }
                            return i13;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = null;
                message = th.getMessage();
                if (TextUtils.isEmpty(message)) {
                }
                if (!AmdcRuntimeInfo.isTimeoutRetryEnable()) {
                    i12 = 1;
                    m2618a("-1000", message, url, i11, 1);
                    i13 = 1;
                }
                Object[] objArr32 = new Object[i12];
                objArr32[0] = th;
                ALog.m2655i("awcn.DispatchCore", "amdc request fail", str2, objArr32);
                if (httpURLConnection != null) {
                }
                return i13;
            }
        } catch (Throwable th6) {
            th = th6;
            url = null;
        }
        try {
            message = th.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = th.toString();
            }
            if (!AmdcRuntimeInfo.isTimeoutRetryEnable() && ((th instanceof SocketTimeoutException) || (th instanceof ConnectException) || (th instanceof UnknownHostException))) {
                m2618a("-1000", message, url, i11, 2);
                i12 = 1;
                i13 = 2;
            } else {
                i12 = 1;
                m2618a("-1000", message, url, i11, 1);
                i13 = 1;
            }
            Object[] objArr322 = new Object[i12];
            objArr322[0] = th;
            ALog.m2655i("awcn.DispatchCore", "amdc request fail", str2, objArr322);
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e19) {
                    ALog.m2653e("awcn.DispatchCore", "http disconnect failed", null, e19, new Object[0]);
                }
            }
            return i13;
        } finally {
        }
    }

    /* renamed from: a */
    public static String m2614a(InputStream inputStream, boolean z11) throws Throwable {
        Throwable th2;
        IOException e11;
        FilterInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        if (z11) {
            try {
                try {
                    bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                } catch (IOException e12) {
                    e11 = e12;
                    ALog.m2653e("awcn.DispatchCore", "", null, e11, new Object[0]);
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                try {
                    bufferedInputStream.close();
                } catch (IOException unused2) {
                }
                throw th2;
            }
        }
        FilterInputStream base64InputStream = new Base64InputStream(bufferedInputStream, 0);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = base64InputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "utf-8");
            try {
                base64InputStream.close();
            } catch (IOException unused3) {
            }
            return str;
        } catch (IOException e13) {
            e11 = e13;
            bufferedInputStream = base64InputStream;
            ALog.m2653e("awcn.DispatchCore", "", null, e11, new Object[0]);
            bufferedInputStream.close();
            return null;
        } catch (Throwable th4) {
            th2 = th4;
            bufferedInputStream = base64InputStream;
            bufferedInputStream.close();
            throw th2;
        }
    }

    /* renamed from: a */
    public static void m2618a(String str, String str2, URL url, int i11, int i12) {
        if ((i12 != 1 || i11 == 2) && GlobalAppRuntimeInfo.isTargetProcess()) {
            try {
                AmdcStatistic amdcStatistic = new AmdcStatistic();
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                if (url != null) {
                    amdcStatistic.host = url.getHost();
                    amdcStatistic.url = url.toString();
                }
                amdcStatistic.retryTimes = i11;
                AppMonitor.getInstance().commitStat(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m2617a(String str, long j11, long j12) {
        try {
            FlowStat flowStat = new FlowStat();
            flowStat.refer = "amdc";
            flowStat.protocoltype = "http";
            flowStat.req_identifier = str;
            flowStat.upstream = j11;
            flowStat.downstream = j12;
            NetworkAnalysis.getInstance().commitFlow(flowStat);
        } catch (Exception e11) {
            ALog.m2653e("awcn.DispatchCore", "commit flow info failed!", null, e11, new Object[0]);
        }
    }
}
