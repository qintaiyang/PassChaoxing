package org.android.spdy;

import android.content.Context;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.text.C36700v0;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class SpdyAgent {
    public static final int ACCS_ONLINE_SERVER = 1;
    public static final int ACCS_TEST_SERVER = 0;
    private static final boolean HAVE_CLOSE = false;
    private static final int KB32 = 32768;
    private static final int KB8 = 8192;
    private static final int MAX_SPDY_SESSION_COUNT = 50;
    private static final int MB5 = 5242880;
    static final int MODE_QUIC = 256;
    static final int SPDY_CUSTOM_CONTROL_FRAME_RECV = 4106;
    static final int SPDY_DATA_CHUNK_RECV = 4097;
    static final int SPDY_DATA_RECV = 4098;
    static final int SPDY_DATA_SEND = 4099;
    static final int SPDY_PING_RECV = 4101;
    static final int SPDY_REQUEST_RECV = 4102;
    static final int SPDY_SESSION_CLOSE = 4103;
    static final int SPDY_SESSION_CREATE = 4096;
    static final int SPDY_SESSION_FAILED_ERROR = 4105;
    static final int SPDY_STREAM_CLOSE = 4100;
    static final int SPDY_STREAM_RESPONSE_RECV = 4104;
    private static final String TNET_SO_VERSION = "tnet-3.1.14";
    private static Object domainHashLock;
    private static HashMap<String, Integer> domainHashMap;
    public static volatile boolean enableDebug;
    public static volatile boolean enableTimeGaurd;
    private static volatile SpdyAgent gSingleInstance;
    private static volatile boolean loadSucc;
    private static Object lock;

    /* renamed from: r */
    private static final Lock f141269r;
    private static final ReentrantReadWriteLock rwLock;
    private static int totalDomain;

    /* renamed from: w */
    private static final Lock f141270w;
    private AccsSSLCallback accsSSLCallback;
    private long agentNativePtr;
    private HashMap<String, SpdySession> sessionMgr = new HashMap<>(5);
    private LinkedList<SpdySession> sessionQueue = new LinkedList<>();
    private AtomicBoolean closed = new AtomicBoolean();
    private String proxyUsername = null;
    private String proxyPassword = null;

    public static void InvlidCharJudge(byte[] bArr, byte[] bArr2) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            if ((b11 & 255) < 32 || (b11 & 255) > 126) {
                bArr[i11] = 63;
            }
        }
        for (int i12 = 0; i12 < bArr2.length; i12++) {
            byte b12 = bArr2[i12];
            if ((b12 & 255) < 32 || (b12 & 255) > 126) {
                bArr2[i12] = 63;
            }
        }
    }

    private native int closeSessionN(long j11);

    private static native int configIpStackModeN(int i11);

    private native int configLogFileN(String str, int i11, int i12);

    private native int configLogFileN(String str, int i11, int i12, int i13);

    private native long createSessionN(long j11, SpdySession spdySession, int i11, byte[] bArr, char c11, byte[] bArr2, char c12, byte[] bArr3, byte[] bArr4, Object obj, int i12, int i13, int i14, byte[] bArr5);

    private native int freeAgent(long j11);

    public static SpdyAgent getInstance(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind) throws SpdyErrorException, UnsatisfiedLinkError {
        if (gSingleInstance == null) {
            synchronized (lock) {
                try {
                    if (gSingleInstance == null) {
                        gSingleInstance = new SpdyAgent(context, spdyVersion, spdySessionKind, null);
                    }
                } finally {
                }
            }
        }
        return gSingleInstance;
    }

    private byte[] getSSLMeta(SpdySession spdySession) {
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[getSSLMeta] - session is null");
            return null;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb != null) {
            return intenalcb.getSSLMeta(spdySession);
        }
        spduLog.Logi("tnet-jni", "[getSSLMeta] - session.intenalcb is null");
        return null;
    }

    private native long getSession(long j11, byte[] bArr, char c11);

    private native long initAgent(int i11, int i12, int i13);

    private native void logFileCloseN();

    private native void logFileFlushN();

    private int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[putSSLMeta] - session is null");
            return -1;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb != null) {
            return intenalcb.putSSLMeta(spdySession, bArr);
        }
        spduLog.Logi("tnet-jni", "[putSSLMeta] - session.intenalcb is null");
        return -1;
    }

    private native int setConTimeout(long j11, int i11);

    private native int setSessionKind(long j11, int i11);

    private void spdyDataSendCallback(SpdySession spdySession, boolean z11, int i11, int i12, int i13) {
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyDataSendCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyDataSendCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyDataSendCallback(spdySession, z11, j11, i12, i13);
        }
    }

    private void spdyRequestRecvCallback(SpdySession spdySession, int i11, int i12) {
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyRequestRecvCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyRequestRecvCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyRequestRecvCallback(spdySession, j11, i12);
        }
    }

    public static Map<String, List<String>> stringArrayToMap(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        HashMap map = new HashMap(5);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 2;
            if (i12 > strArr.length) {
                return map;
            }
            String str = strArr[i11];
            if (str == null) {
                break;
            }
            int i13 = i11 + 1;
            if (strArr[i13] == null) {
                break;
            }
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(strArr[i11], arrayList);
            }
            arrayList.add(strArr[i13]);
            i11 = i12;
        }
        return null;
    }

    public int configLogFile(String str, int i11, int i12) {
        if (loadSucc) {
            return configLogFileN(str, i11, i12);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, Object obj, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return createSession(str, "", obj, sessionCb, null, i11, 0);
    }

    @Deprecated
    public int setSessionKind(SpdySessionKind spdySessionKind) throws SpdyErrorException {
        agentIsOpen();
        try {
            return setSessionKind(this.agentNativePtr, spdySessionKind.getint());
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i11) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i11, 0, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        rwLock = reentrantReadWriteLock;
        f141269r = reentrantReadWriteLock.readLock();
        f141270w = reentrantReadWriteLock.writeLock();
        loadSucc = false;
        gSingleInstance = null;
        lock = new Object();
        domainHashLock = new Object();
        domainHashMap = new HashMap<>();
        totalDomain = 0;
    }

    private void agentIsOpen() throws SpdyErrorException {
        if (this.closed.get()) {
            throw new SpdyErrorException("SPDY_JNI_ERR_ASYNC_CLOSE", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
        checkLoadSo();
    }

    private void bioPingRecvCallback(SpdySession spdySession, int i11) {
        spduLog.Logi("tnet-jni", "[bioPingRecvCallback] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[bioPingRecvCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[bioPingRecvCallback] - session.intenalcb is null");
        } else {
            intenalcb.bioPingRecvCallback(spdySession, i11);
        }
    }

    private void checkLoadSo() throws SpdyErrorException {
        if (loadSucc) {
            return;
        }
        try {
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        synchronized (lock) {
            try {
                if (loadSucc) {
                    return;
                }
                loadSucc = SoInstallMgrSdk.initSo(TNET_SO_VERSION, 1);
                this.agentNativePtr = initAgent(0, 0, 0);
                if (!loadSucc) {
                    throw new SpdyErrorException("TNET_JNI_ERR_LOAD_SO_FAIL", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
                }
            } finally {
            }
        }
    }

    public static boolean checkLoadSucc() {
        return loadSucc;
    }

    public static int configIpStackMode(int i11) {
        spduLog.Logi("tnet-jni", "[configIpStackMode] - " + i11);
        return configIpStackModeN(i11);
    }

    private int getDomainHashIndex(String str) {
        Integer numValueOf;
        synchronized (domainHashLock) {
            try {
                numValueOf = domainHashMap.get(str);
                if (numValueOf == null) {
                    HashMap<String, Integer> map = domainHashMap;
                    int i11 = totalDomain + 1;
                    totalDomain = i11;
                    map.put(str, Integer.valueOf(i11));
                    numValueOf = Integer.valueOf(totalDomain);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return numValueOf.intValue();
    }

    private byte[] getSSLPublicKey(int i11, byte[] bArr) {
        AccsSSLCallback accsSSLCallback = this.accsSSLCallback;
        if (accsSSLCallback != null) {
            return accsSSLCallback.getSSLPublicKey(i11, bArr);
        }
        spduLog.Logd("tnet-jni", "[getSSLPublicKey] - accsSSLCallback is null.");
        return null;
    }

    public static void headJudge(Map<String, String> map) {
        if (map != null) {
            int length = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                InvlidCharJudge(key.getBytes(), value.getBytes());
                length += key.length() + 1 + value.length();
                securityCheck(length, value.length());
            }
        }
    }

    public static String mapBodyToString(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        if (map == null) {
            return null;
        }
        int length = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb2.append(key);
            sb2.append(C32947a.f126952h);
            sb2.append(value);
            sb2.append(C36700v0.f136560d);
            length += key.length() + 1 + value.length();
            tableListJudge(length);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static String[] mapToByteArray(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        String[] strArr = new String[map.size() * 2];
        int i11 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i11] = entry.getKey();
            strArr[i11 + 1] = entry.getValue();
            i11 += 2;
        }
        return strArr;
    }

    private void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        spduLog.Logi("tnet-jni", "[spdyCustomControlFrameFailCallback] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameFailCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameFailCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyCustomControlFrameFailCallback(spdySession, obj, i11, i12);
        }
    }

    private void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyCustomControlFrameRecvCallback(spdySession, obj, i11, i12, i13, i14, bArr);
        }
    }

    private void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, int i11, SpdyByteArray spdyByteArray, int i12) {
        spduLog.Logi("tnet-jni", "[spdyDataChunkRecvCB] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyDataChunkRecvCB] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyDataChunkRecvCB] - session.intenalcb is null");
        } else {
            intenalcb.spdyDataChunkRecvCB(spdySession, z11, j11, spdyByteArray, i12);
        }
    }

    private void spdyDataRecvCallback(SpdySession spdySession, boolean z11, int i11, int i12, int i13) {
        spduLog.Logi("tnet-jni", "[spdyDataRecvCallback] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyDataRecvCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyDataRecvCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyDataRecvCallback(spdySession, z11, j11, i12, i13);
        }
    }

    private void spdyPingRecvCallback(SpdySession spdySession, int i11, Object obj) {
        spduLog.Logi("tnet-jni", "[spdyPingRecvCallback] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyPingRecvCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyPingRecvCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyPingRecvCallback(spdySession, i11, obj);
        }
    }

    private void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        spduLog.Logi("tnet-jni", "[spdySessionCloseCallback] - errorCode = " + i11);
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdySessionCloseCallback] - session is null");
        } else {
            try {
                Intenalcb intenalcb = spdySession.intenalcb;
                if (intenalcb == null) {
                    spduLog.Logi("tnet-jni", "[spdySessionCloseCallback] - session.intenalcb is null");
                } else {
                    intenalcb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i11);
                }
                spdySession.cleanUp();
            } catch (Throwable th2) {
                spdySession.cleanUp();
                throw th2;
            }
        }
        spdySession.releasePptr();
    }

    private void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi("tnet-jni", "[spdySessionConnectCB] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdySessionConnectCB] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdySessionConnectCB] - session.intenalcb is null");
        } else {
            intenalcb.spdySessionConnectCB(spdySession, superviseConnectInfo);
        }
    }

    private void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        spduLog.Logi("tnet-jni", "[spdySessionFailedError] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdySessionFailedError] - session is null");
        } else {
            try {
                Intenalcb intenalcb = spdySession.intenalcb;
                if (intenalcb == null) {
                    spduLog.Logi("tnet-jni", "[spdySessionFailedError] - session.intenalcb is null");
                } else {
                    intenalcb.spdySessionFailedError(spdySession, i11, obj);
                }
                spdySession.cleanUp();
            } catch (Throwable th2) {
                spdySession.cleanUp();
                throw th2;
            }
        }
        spdySession.releasePptr();
    }

    private void spdySessionOnWritable(SpdySession spdySession, Object obj, int i11) {
        spduLog.Logi("tnet-jni", "[spdySessionOnWritable] - ");
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdySessionOnWritable] - session is null");
            return;
        }
        try {
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb == null) {
                spduLog.Logi("tnet-jni", "[spdySessionOnWritable] - session.intenalcb is null");
            } else {
                intenalcb.spdySessionOnWritable(spdySession, obj, i11);
            }
        } catch (Throwable th2) {
            spduLog.Loge("tnet-jni", "[spdySessionOnWritable] - exception:" + th2);
        }
    }

    private void spdyStreamCloseCallback(SpdySession spdySession, int i11, int i12, int i13, SuperviseData superviseData) {
        spduLog.Logi("tnet-jni", "[spdyStreamCloseCallback] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyStreamCloseCallback] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyStreamCloseCallback] - session.intenalcb is null");
        } else {
            intenalcb.spdyStreamCloseCallback(spdySession, j11, i12, i13, superviseData);
        }
    }

    private void spdyStreamResponseRecv(SpdySession spdySession, int i11, String[] strArr, int i12) {
        spduLog.Logi("tnet-jni", "[spdyStreamResponseRecv] - ");
        Map<String, List<String>> mapStringArrayToMap = stringArrayToMap(strArr);
        long j11 = i11 & 4294967295L;
        if (spdySession == null) {
            spduLog.Logi("tnet-jni", "[spdyStreamResponseRecv] - session is null");
            return;
        }
        Intenalcb intenalcb = spdySession.intenalcb;
        if (intenalcb == null) {
            spduLog.Logi("tnet-jni", "[spdyStreamResponseRecv] - session.intenalcb is null");
        } else {
            intenalcb.spdyOnStreamResponse(spdySession, j11, mapStringArrayToMap, i12);
        }
    }

    public static void tableListJudge(int i11) {
        if (i11 < 5242880) {
            return;
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + i11, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public void clearSpdySession(String str, String str2, int i11) {
        if (str != null) {
            Lock lock2 = f141270w;
            lock2.lock();
            try {
                this.sessionMgr.remove(str + str2 + i11);
                lock2.unlock();
            } catch (Throwable th2) {
                try {
                    th2.printStackTrace();
                } finally {
                    f141270w.unlock();
                }
            }
        }
    }

    public int configLogFile(String str, int i11, int i12, int i13) {
        if (loadSucc) {
            return configLogFileN(str, i11, i12, i13);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i11, 0);
    }

    public HashMap<String, SpdySession> getAllSession() {
        return this.sessionMgr;
    }

    public void logFileClose() {
        if (loadSucc) {
            logFileFlushN();
            logFileCloseN();
        }
    }

    public void logFileFlush() {
        if (loadSucc) {
            logFileFlushN();
        }
    }

    public void removeSession(SpdySession spdySession) {
        Lock lock2 = f141270w;
        lock2.lock();
        try {
            this.sessionQueue.remove(spdySession);
            lock2.unlock();
        } catch (Throwable th2) {
            f141270w.unlock();
            throw th2;
        }
    }

    public void setAccsSslCallback(AccsSSLCallback accsSSLCallback) {
        spduLog.Logi("tnet-jni", "[setAccsSslCallback] - " + accsSSLCallback.getClass());
        this.accsSSLCallback = accsSSLCallback;
    }

    public void setProxyUsernamePassword(String str, String str2) {
        this.proxyUsername = str;
        this.proxyPassword = str2;
    }

    private SpdyAgent(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws UnsatisfiedLinkError {
        try {
            SoInstallMgrSdk.init(context);
            loadSucc = SoInstallMgrSdk.initSo(TNET_SO_VERSION, 1);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            this.agentNativePtr = initAgent(spdyVersion.getInt(), spdySessionKind.getint(), SslVersion.SLIGHT_VERSION_V1.getint());
            this.accsSSLCallback = accsSSLCallback;
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
        this.closed.set(false);
    }

    public static byte[] dataproviderToByteArray(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider) {
        byte[] bytes;
        headJudge(spdyRequest.getHeaders());
        if (spdyDataProvider == null) {
            return null;
        }
        String strMapBodyToString = mapBodyToString(spdyDataProvider.postBody);
        if (strMapBodyToString != null) {
            bytes = strMapBodyToString.getBytes();
        } else {
            bytes = spdyDataProvider.data;
        }
        if (bytes != null && bytes.length >= 5242880) {
            throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + bytes.length, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        return bytes;
    }

    public static void securityCheck(int i11, int i12) {
        if (i11 < 32768) {
            if (i12 < 8192) {
                return;
            }
            throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:value=" + i12, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + i11, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public int closeSession(long j11) {
        return closeSessionN(j11);
    }

    @Deprecated
    public SpdySession createSession(String str, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11) throws SpdyErrorException {
        return createSession(str, "", obj, sessionCb, sslCertcb, i11, 0);
    }

    @Deprecated
    public int setConnectTimeOut(int i11) throws SpdyErrorException {
        agentIsOpen();
        try {
            return setConTimeout(this.agentNativePtr, i11);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i11, i12, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    public SpdySession createSession(SessionInfo sessionInfo) throws SpdyErrorException {
        return createSession(sessionInfo.getAuthority(), sessionInfo.getDomain(), sessionInfo.getSessonUserData(), sessionInfo.getSessionCb(), null, sessionInfo.getMode(), sessionInfo.getPubKeySeqNum(), sessionInfo.getConnectionTimeoutMs(), sessionInfo.getCertHost());
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, sslCertcb, i11, i12, -1);
    }

    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i11, int i12) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, null, i11, i12);
    }

    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12, int i13) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, sslCertcb, i11, i12, i13, null);
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, (SslCertcb) null, i11);
    }

    @Deprecated
    public static SpdyAgent getInstance(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws SpdyErrorException, UnsatisfiedLinkError {
        if (gSingleInstance == null) {
            synchronized (lock) {
                try {
                    if (gSingleInstance == null) {
                        gSingleInstance = new SpdyAgent(context, spdyVersion, spdySessionKind, accsSSLCallback);
                    }
                } finally {
                }
            }
        }
        return gSingleInstance;
    }

    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12, int i13, String str3) throws SpdyErrorException {
        String str4;
        byte[] bArr;
        SpdySession spdySession;
        String str5;
        char c11;
        int i14;
        long jCreateSessionN;
        int i15;
        if (str != null) {
            String[] strArrSplit = str.split("/");
            char c12 = 0;
            int iLastIndexOf = strArrSplit[0].lastIndexOf(58);
            String strSubstring = strArrSplit[0].substring(0, iLastIndexOf);
            String strSubstring2 = strArrSplit[0].substring(iLastIndexOf + 1);
            byte[] bytes = "0.0.0.0".getBytes();
            if (strArrSplit.length != 1) {
                String[] strArrSplit2 = strArrSplit[1].split(Constants.COLON_SEPARATOR);
                byte[] bytes2 = strArrSplit2[0].getBytes();
                c12 = (char) Integer.parseInt(strArrSplit2[1]);
                str4 = str;
                bArr = bytes2;
            } else {
                str4 = str + "/0.0.0.0:0";
                bArr = bytes;
            }
            agentIsOpen();
            Lock lock2 = f141269r;
            lock2.lock();
            try {
                SpdySession spdySession2 = this.sessionMgr.get(str4 + str2 + i11);
                boolean z11 = this.sessionMgr.size() >= 50;
                lock2.unlock();
                if (z11) {
                    throw new SpdyErrorException("SPDY_SESSION_EXCEED_MAXED: session count exceed max", TnetStatusCode.TNET_SESSION_EXCEED_MAXED);
                }
                if (spdySession2 != null) {
                    spdySession2.increRefCount();
                    return spdySession2;
                }
                f141270w.lock();
                SpdySession spdySession3 = null;
                try {
                    spdySession = this.sessionMgr.get(str4 + str2 + i11);
                } catch (Throwable unused) {
                    spdySession = null;
                }
                if (spdySession != null) {
                    f141270w.unlock();
                    spdySession.increRefCount();
                    return spdySession;
                }
                try {
                    SpdySession spdySession4 = new SpdySession(0L, this, str4, str2, sessionCb, i11, i12, obj);
                    String str6 = str4;
                    byte[] bytes3 = str3 == null ? null : str3.getBytes();
                    int domainHashIndex = getDomainHashIndex(str2 + i11);
                    if (this.proxyUsername != null && this.proxyPassword != null) {
                        c11 = 1;
                        str5 = str;
                        jCreateSessionN = createSessionN(this.agentNativePtr, spdySession4, domainHashIndex, strSubstring.getBytes(), (char) Integer.parseInt(strSubstring2), bArr, c12, this.proxyUsername.getBytes(), this.proxyPassword.getBytes(), obj, i11, i12, i13, bytes3);
                        i14 = i11;
                    } else {
                        str5 = str;
                        c11 = 1;
                        i14 = i11;
                        jCreateSessionN = createSessionN(this.agentNativePtr, spdySession4, domainHashIndex, strSubstring.getBytes(), (char) Integer.parseInt(strSubstring2), bArr, c12, null, null, obj, i14, i12, i13, bytes3);
                    }
                    spduLog.Logi("tnet-jni", " create new session: " + str5);
                    if ((jCreateSessionN & 1) == 1) {
                        i15 = (int) (jCreateSessionN >> c11);
                        jCreateSessionN = 0;
                    } else {
                        i15 = 0;
                    }
                    if (jCreateSessionN != 0) {
                        spdySession4.setSessionNativePtr(jCreateSessionN);
                        this.sessionMgr.put(str6 + str2 + i14, spdySession4);
                        this.sessionQueue.add(spdySession4);
                        spdySession3 = spdySession4;
                    } else if (i15 != 0) {
                        throw new SpdyErrorException("create session error: " + i15, i15);
                    }
                    f141270w.unlock();
                    return spdySession3;
                } catch (Throwable th2) {
                    f141270w.unlock();
                    throw th2;
                }
            } catch (Throwable th3) {
                f141269r.unlock();
                throw th3;
            }
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public void close() {
    }

    private static void crashReporter(int i11) {
    }

    @Deprecated
    public static void inspect(String str) {
    }

    @Deprecated
    public void switchAccsServer(int i11) {
    }

    private void getPerformance(SpdySession spdySession, SslPermData sslPermData) {
    }
}
