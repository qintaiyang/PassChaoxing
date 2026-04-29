package cn.fly.tools.network;

import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C3321ad;
import cn.fly.commons.C3379f;
import cn.fly.commons.C3387n;
import cn.fly.commons.C3390q;
import cn.fly.commons.C3391r;
import cn.fly.commons.FlyProduct;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.AbstractRunnableC3524i;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NetCommunicator implements PublicMemberKeeper {
    public static final String KEY_DUID_PREVIOUS = "duidPrevious";
    public static final String KEY_IS_MODIFIED = "isModified";

    /* renamed from: b */
    private BigInteger f5805b;

    /* renamed from: c */
    private BigInteger f5806c;

    /* renamed from: d */
    private FlyRSA f5807d;

    /* renamed from: e */
    private NetworkHelper f5808e;

    /* renamed from: f */
    private NetworkHelper.NetworkTimeOut f5809f;

    /* renamed from: g */
    private ThreadPoolExecutor f5810g;
    public static final String KEY_DUID = C3387n.m6897a("0041babebgba");

    /* renamed from: a */
    private static final ThreadPoolExecutor f5804a = new ThreadPoolExecutor(3, 20, 60, TimeUnit.SECONDS, new LinkedBlockingDeque());

    public NetCommunicator(int i11, String str, String str2) {
        this(i11, str, str2, null);
    }

    public static String checkHRU(String str) {
        return C3391r.m6929b(str, true);
    }

    public static String dynaMU(String str) {
        return C3391r.m6918a(str, true);
    }

    public <T> void request(HashMap<String, Object> map, String str, boolean z11, Callback<T> callback) {
        request(true, null, map, str, z11, callback);
    }

    public <T> T requestSynchronized(HashMap<String, Object> map, String str, boolean z11) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, map, str, z11);
    }

    public static class NetworkError extends Exception implements PublicMemberKeeper {
        private static final long serialVersionUID = -8447657431687664787L;

        public NetworkError(String str) {
            super(str);
        }
    }

    public NetCommunicator(int i11, String str, String str2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        this.f5807d = new FlyRSA(i11);
        this.f5805b = new BigInteger(str, 16);
        this.f5806c = new BigInteger(str2, 16);
        this.f5808e = new NetworkHelper();
        if (networkTimeOut != null) {
            this.f5809f = networkTimeOut;
        } else {
            NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
            this.f5809f = networkTimeOut2;
            networkTimeOut2.readTimout = 30000;
            networkTimeOut2.connectionTimeout = 5000;
        }
        this.f5810g = f5804a;
    }

    public static HashMap<String, String> getCommonDefaultHeaders() throws Throwable {
        HashMap<String, String> map = new HashMap<>();
        map.put(C3387n.m6897a("003DcfQd(ca"), C3390q.m6904a());
        map.put(C3387n.m6897a("013Mcidg5d-bhficcbaXdcg bg=g$ca"), C3321ad.m6424e());
        map.put(C3387n.m6897a("004Tbdbibgba"), C3449c.m7704a(FlySDK.getContext()).m7709d().mo7542ap());
        return map;
    }

    public static synchronized String getDUID(FlyProduct flyProduct) {
        return C3379f.m6811a(flyProduct);
    }

    public static synchronized HashMap<String, Object> getDUIDWithModifyInfo(FlyProduct flyProduct) {
        return C3379f.m6815b(flyProduct);
    }

    public <T> void request(HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z11, Callback<T> callback) {
        request(true, map, map2, str, z11, callback);
    }

    public <T> T requestSynchronized(HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z11) throws Throwable {
        return (T) requestSynchronized(true, map, map2, str, z11);
    }

    public String requestSynchronizedGet(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        return this.f5808e.httpGetNew(str, map, map2, this.f5809f);
    }

    public void setThreadPool(ThreadPoolExecutor threadPoolExecutor) {
        this.f5810g = threadPoolExecutor;
    }

    /* renamed from: a */
    private String m7944a(HashMap<String, Object> map) {
        if (map == null) {
            return "{}";
        }
        String strFromHashMap = HashonHelper.fromHashMap(map);
        return strFromHashMap.length() == 0 ? "{}" : strFromHashMap;
    }

    public static String checkHttpRequestUrl(String str) {
        return C3391r.m6928b(str);
    }

    public static String dynamicModifyUrl(String str) {
        return C3391r.m6916a(str);
    }

    public <T> void request(final boolean z11, final HashMap<String, String> map, final HashMap<String, Object> map2, final String str, final boolean z12, final Callback<T> callback) {
        this.f5810g.execute(new AbstractRunnableC3524i() { // from class: cn.fly.tools.network.NetCommunicator.1
            @Override // cn.fly.tools.utils.AbstractRunnableC3524i
            /* renamed from: a */
            public void mo6162a() {
                try {
                    final Object objRequestSynchronized = NetCommunicator.this.requestSynchronized(z11, map, map2, str, z12);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.network.NetCommunicator.1.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultOk(objRequestSynchronized);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th2) {
                    FlyLog.getInstance().m7920d(th2);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.network.NetCommunicator.1.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultError(th2);
                                return false;
                            }
                        });
                    }
                }
            }
        });
    }

    public <T> T requestSynchronized(String str, String str2, boolean z11) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, str, str2, z11);
    }

    public <T> T requestWithoutEncode(boolean z11, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z12) throws Throwable {
        return (T) m7942a(z11, map, m7944a(map2), str, true, false, z12);
    }

    public <T> T requestSynchronized(HashMap<String, String> map, String str, String str2, boolean z11) throws Throwable {
        return (T) requestSynchronized(true, map, str, str2, z11);
    }

    public <T> T requestSynchronized(boolean z11, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z12) throws Throwable {
        return (T) m7942a(z11, map, m7944a(map2), str, z12, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private <T> T m7942a(boolean z11, HashMap<String, String> map, String str, String str2, boolean z12, boolean z13, boolean z14) throws Throwable {
        String str3;
        byte[] bArrM6933c = C3391r.m6933c();
        byte[] bArrM7949a = m7949a(bArrM6933c, str, z12);
        String[] strArr = new String[1];
        HttpResponseCallback httpResponseCallbackM7940a = m7940a(bArrM6933c, strArr, z14);
        if (z13) {
            String strEncodeToString = Base64.encodeToString(bArrM7949a, 2);
            HashMap<String, String> mapM7947a = m7947a(z11, map, str, strEncodeToString.getBytes("utf-8").length);
            StringPart stringPart = new StringPart();
            stringPart.append(strEncodeToString);
            FlyLog.getInstance().m7919d(">>>  request(" + str2 + "): " + str + "\nheader = " + mapM7947a.toString(), new Object[0]);
            str3 = str2;
            this.f5808e.rawPost(str3, mapM7947a, stringPart, -1, httpResponseCallbackM7940a, this.f5809f);
        } else {
            HashMap<String, String> mapM7947a2 = m7947a(z11, map, str, -1);
            FlyLog.getInstance().m7919d(">>>  request(" + str2 + "): " + str + "\nheader = " + mapM7947a2.toString(), new Object[0]);
            str3 = str2;
            this.f5808e.httpPostWithBytes(str3, bArrM7949a, mapM7947a2, -1, httpResponseCallbackM7940a, this.f5809f);
        }
        if (strArr[0] == 0) {
            return null;
        }
        FlyLog.getInstance().m7919d(">>> response(" + str3 + "): " + strArr[0], new Object[0]);
        if (z14) {
            return (T) m7941a(strArr[0]);
        }
        return (T) strArr[0];
    }

    public <T> T requestSynchronized(boolean z11, HashMap<String, String> map, String str, String str2, boolean z12) throws Throwable {
        return (T) m7942a(z11, map, str, str2, z12, true, true);
    }

    public static class Callback<T> implements PublicMemberKeeper {
        public void onResultError(Throwable th2) {
        }

        public void onResultOk(T t11) {
        }
    }

    public void addTcpIntercept(String str) {
    }

    public void removeTcpIntercept(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private byte[] m7949a(byte[] bArr, String str, boolean z11) throws Throwable {
        byte[] bytes;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        GZIPOutputStream gZIPOutputStream;
        DataOutputStream dataOutputStream = null;
        if (z11) {
            try {
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(gZIPOutputStream);
                        try {
                            bufferedOutputStream.write(str.getBytes("utf-8"));
                            bufferedOutputStream.flush();
                            C3391r.m6924a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream2);
                            bytes = byteArrayOutputStream2.toByteArray();
                        } catch (Throwable th2) {
                            th = th2;
                            dataOutputStream = bufferedOutputStream;
                            C3391r.m6924a(dataOutputStream, gZIPOutputStream, byteArrayOutputStream2);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                byteArrayOutputStream2 = null;
                gZIPOutputStream = null;
            }
        } else {
            bytes = str.getBytes("utf-8");
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArrEncode = this.f5807d.encode(bArr, this.f5805b, this.f5806c);
                    dataOutputStream2.writeInt(bArrEncode.length);
                    dataOutputStream2.write(bArrEncode);
                    byte[] bArrAES128Encode = Data.AES128Encode(bArr, bytes);
                    dataOutputStream2.writeInt(bArrAES128Encode.length);
                    dataOutputStream2.write(bArrAES128Encode);
                    dataOutputStream2.flush();
                    C3391r.m6924a(dataOutputStream2, byteArrayOutputStream);
                    return byteArrayOutputStream.toByteArray();
                } catch (Throwable th6) {
                    th = th6;
                    dataOutputStream = dataOutputStream2;
                    C3391r.m6924a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            byteArrayOutputStream = null;
        }
    }

    /* renamed from: a */
    private HashMap<String, String> m7947a(boolean z11, HashMap<String, String> map, String str, int i11) throws Throwable {
        HashMap<String, String> map2;
        if (!z11) {
            map2 = null;
        } else if (i11 > 0) {
            map2 = m7946a(str, i11);
        } else {
            map2 = getCommonDefaultHeaders();
        }
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (map != null) {
            map2.putAll(map);
        }
        return map2;
    }

    /* renamed from: a */
    private HashMap<String, String> m7946a(String str, int i11) throws Throwable {
        HashMap<String, String> commonDefaultHeaders = getCommonDefaultHeaders();
        commonDefaultHeaders.put(C3387n.m6897a("004'dgbgch=c"), Data.MD5(str + FlySDK.getAppSecret()));
        commonDefaultHeaders.put(C3387n.m6897a("014!cbbi1cgdcg$fidc@dc,ch!gf"), String.valueOf(i11));
        return commonDefaultHeaders;
    }

    /* renamed from: a */
    private HttpResponseCallback m7940a(final byte[] bArr, final String[] strArr, final boolean z11) {
        return new HttpResponseCallback() { // from class: cn.fly.tools.network.NetCommunicator.2
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStream errorStream;
                int responseCode = httpConnection.getResponseCode();
                ByteArrayOutputStream byteArrayOutputStream = null;
                try {
                    if (responseCode == 200) {
                        errorStream = httpConnection.getInputStream();
                    } else {
                        errorStream = httpConnection.getErrorStream();
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[1024];
                            for (int i11 = errorStream.read(bArr2); i11 != -1; i11 = errorStream.read(bArr2)) {
                                byteArrayOutputStream2.write(bArr2, 0, i11);
                            }
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            if (responseCode == 200) {
                                if (z11) {
                                    long jM7938a = NetCommunicator.this.m7938a(httpConnection);
                                    if (jM7938a != -1 && jM7938a == byteArray.length) {
                                        strArr[0] = NetCommunicator.this.m7945a(bArr, byteArray);
                                    } else {
                                        HashMap map = new HashMap();
                                        map.put(C3387n.m6897a("010fggh0cjAgbg;bedg"), Integer.valueOf(responseCode));
                                        map.put(C3387n.m6897a("006$dg'gbg4bedg"), -2);
                                        map.put(C3387n.m6897a("005d:bhbhbibh"), "Illegal content length");
                                        throw new NetworkError(HashonHelper.fromHashMap(map));
                                    }
                                } else {
                                    strArr[0] = new String(byteArray, "utf-8");
                                }
                                C3391r.m6924a(byteArrayOutputStream2, errorStream);
                                return;
                            }
                            HashMap mapFromJson = HashonHelper.fromJson(new String(byteArray, "utf-8"));
                            mapFromJson.put(C3387n.m6897a("010fgghRcj[gbgMbedg"), Integer.valueOf(responseCode));
                            throw new NetworkError(HashonHelper.fromHashMap(mapFromJson));
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            C3391r.m6924a(byteArrayOutputStream, errorStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    errorStream = null;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public long m7938a(HttpConnection httpConnection) throws Throwable {
        List<String> listM7948a = m7948a(httpConnection, C3387n.m6897a("014JcbbiScgdcgRfidc;dc,ch%gf"));
        if (listM7948a == null || listM7948a.size() <= 0) {
            return -1L;
        }
        return Long.parseLong(listM7948a.get(0));
    }

    /* renamed from: a */
    private List<String> m7948a(HttpConnection httpConnection, String str) throws Throwable {
        Map<String, List<String>> headerFields = httpConnection.getHeaderFields();
        if (headerFields == null || headerFields.isEmpty()) {
            return null;
        }
        for (String str2 : headerFields.keySet()) {
            if (str2 != null && str2.equals(str)) {
                return headerFields.get(str2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m7945a(byte[] bArr, byte[] bArr2) throws Throwable {
        return new String(Data.AES128Decode(bArr, Base64.decode(bArr2, 2)), "utf-8");
    }

    /* renamed from: a */
    private Object m7941a(String str) throws Throwable {
        if (str != null) {
            HashMap mapFromJson = HashonHelper.fromJson(str.trim());
            if (!mapFromJson.isEmpty()) {
                Object obj = mapFromJson.get(C3387n.m6897a("003Pbh3d6dg"));
                return obj == null ? mapFromJson.get(C3387n.m6897a("004NbaJbgb")) : obj;
            }
            HashMap map = new HashMap();
            map.put(C3387n.m6897a("0062dg8gbgVbedg"), -1);
            map.put(C3387n.m6897a("005d7bhbhbibh"), "RS is empty");
            throw new NetworkError(HashonHelper.fromHashMap(map));
        }
        HashMap map2 = new HashMap();
        map2.put(C3387n.m6897a("006PdgWgbgJbedg"), -1);
        map2.put(C3387n.m6897a("005dPbhbhbibh"), "RS is empty");
        throw new NetworkError(HashonHelper.fromHashMap(map2));
    }
}
