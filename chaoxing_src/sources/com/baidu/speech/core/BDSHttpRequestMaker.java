package com.baidu.speech.core;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.speech.utils.AsrError;
import com.baidu.speech.utils.CommonParam;
import com.baidu.speech.utils.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BDSHttpRequestMaker {
    private static final String BACKUP_URL_NORTH = "119.75.222.172";
    private static final String BACKUP_URL_SOUTH = "182.61.62.25";
    private static final int CONNECTION_TIMEOUT = 3;
    private static final String TAG = "BDSHttpRequestMaker";
    private static final int TIMEOUT_DURATION = 10;
    private static final int TYPE_DOWNLOAD_FINAL = 241;
    private static final int TYPE_DOWNLOAD_FINISH = 243;
    private static final int TYPE_DOWNLOAD_PARTIAL = 240;
    private static final int TYPE_DOWNLOAD_THIRD_DATA = 242;
    private static final int TYPE_UPLOAD_AUDIO = 1;
    private static final int TYPE_UPLOAD_CANCEL = 4;
    private static final int TYPE_UPLOAD_FINISH = 3;
    private static final int TYPE_UPLOAD_PARAM = 0;
    private static final int TYPE_UPLOAD_THIRD_DATA = 2;
    private String mNorthDownUrl;
    private String mNorthUpUrl;
    private String mSouthDownUrl;
    private String mSouthUpUrl;
    private static final Boolean DEBUG = Boolean.FALSE;
    private static SSLContext sSSLContext = null;
    private static String mHostIp = "";
    private static SSLSocketFactory defaultSslFactory = HttpsURLConnection.getDefaultSSLSocketFactory();
    private static HostnameVerifier defaulthostVerifier = HttpsURLConnection.getDefaultHostnameVerifier();
    private boolean mRetriedNorth = false;
    private boolean mRetriedSouth = false;
    private final int CONNECTION_STATUS_INIT = 0;
    private final int CONNECTION_STATUS_WORKING = 1;
    private final int CONNECTION_STATUS_CLOSE = 2;
    private HttpURLConnection mUploadConnection = null;
    private HttpURLConnection mDownloadConnection = null;
    private OutputStream mUploadOutputStream = null;
    private DataInputStream mDownloadInputStream = null;
    private int mUploadConnctionStatus = 0;
    private int mDownloadConnectionStatus = 0;
    private MyUploadThread mUploadThread = new MyUploadThread();
    private ArrayList<BDSHTTPResponse> mErrorArray = new ArrayList<>();
    private boolean mUploadedData = false;
    private boolean mAgentUpload = false;
    private boolean mAgentDownload = false;
    final HostnameVerifier DO_NOT_VERIFY = new HostnameVerifier() { // from class: com.baidu.speech.core.BDSHttpRequestMaker.1
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            String strConvertHostname = BDSHttpRequestMaker.convertHostname(str);
            if (TextUtils.isEmpty(strConvertHostname)) {
                return false;
            }
            if (Log.isLoggable(BDSHttpRequestMaker.TAG, 3) || BDSHttpRequestMaker.DEBUG.booleanValue()) {
                BDSHttpRequestMaker.this.logD(BDSHttpRequestMaker.TAG, "hostname : " + str + " verifyUrl : " + strConvertHostname);
            }
            if (!strConvertHostname.equals("vse.baidu.com") && !strConvertHostname.equals("vop.baidu.com") && !strConvertHostname.equals("openapi.baidu.com") && !strConvertHostname.equals("audiotest.baidu.com") && !strConvertHostname.equals(BDSHttpRequestMaker.BACKUP_URL_NORTH) && !strConvertHostname.equals(BDSHttpRequestMaker.BACKUP_URL_SOUTH) && !strConvertHostname.equals("httpsdns.baidu.com") && !strConvertHostname.equals("upl.baidu.com") && !strConvertHostname.contains(".baidu.")) {
                return false;
            }
            return true;
        }
    };

    public class AudioData {
        public byte[] mData;
        public boolean mIsLast;
        public int mType;

        public AudioData(int i11, byte[] bArr, boolean z11) {
            this.mType = i11;
            this.mIsLast = z11;
            int length = bArr.length;
            int i12 = length + 1;
            byte[] bArr2 = new byte[length + 5];
            this.mData = bArr2;
            System.arraycopy(new byte[]{(byte) (i12 & 255), (byte) ((i12 >> 8) & 255), (byte) ((i12 >> 16) & 255), (byte) (i12 >> 24)}, 0, bArr2, 0, 4);
            System.arraycopy(new byte[]{(byte) i11}, 0, this.mData, 4, 1);
            System.arraycopy(bArr, 0, this.mData, 5, bArr.length);
            if (Log.isLoggable(BDSHttpRequestMaker.TAG, 3) || BDSHttpRequestMaker.DEBUG.booleanValue()) {
                BDSHttpRequestMaker.this.logI(BDSHttpRequestMaker.TAG, "AudioData : mType = " + this.mType + " | mIsLast = " + this.mIsLast + " | mData = " + this.mData.length);
            }
        }
    }

    public class MyDownloadThread extends Thread {
        private MyDownloadThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }

    private void generateBackupUrls(String str, int i11) {
        if (1 == i11) {
            this.mNorthUpUrl = str.replace(mHostIp, BACKUP_URL_NORTH);
            this.mSouthUpUrl = str.replace(mHostIp, BACKUP_URL_SOUTH);
        } else if (2 == i11) {
            this.mNorthDownUrl = str.replace(mHostIp, BACKUP_URL_NORTH);
            this.mSouthDownUrl = str.replace(mHostIp, BACKUP_URL_SOUTH);
        }
    }

    public void cancelRequest() {
        try {
            this.mAgentDownload = false;
            this.mAgentUpload = false;
            HttpURLConnection httpURLConnection = this.mUploadConnection;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.mUploadConnection = null;
            }
            HttpURLConnection httpURLConnection2 = this.mDownloadConnection;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
                this.mDownloadConnection = null;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            Log.e(TAG, "BDSHttpRequestMaker cancelRequest exception");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int setupUploadConnection(String str, String[] strArr, float f11, int i11) throws IOException {
        String str2;
        int i12;
        try {
            Proxy agent = setAgent();
            if (agent != null) {
                this.mUploadConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(new URL(str).openConnection(agent));
                this.mAgentUpload = true;
            } else {
                this.mUploadConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            }
            HttpURLConnection httpURLConnection = this.mUploadConnection;
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.DO_NOT_VERIFY);
            }
            this.mUploadConnection.setConnectTimeout(3000);
            this.mUploadConnection.setReadTimeout(10000);
            this.mUploadConnection.setRequestMethod("POST");
            for (int i13 = 0; strArr != null && i13 < strArr.length - 1; i13 += 2) {
                this.mUploadConnection.setRequestProperty(strArr[i13], strArr[i13 + 1]);
            }
            this.mUploadConnection.setRequestProperty("Connection", "close");
            this.mUploadConnection.setChunkedStreamingMode(0);
            this.mUploadConnection.connect();
            this.mUploadConnctionStatus = 1;
        } catch (Exception e11) {
            e11.printStackTrace();
            if (this.mRetriedNorth) {
                if (!this.mRetriedSouth) {
                    this.mRetriedSouth = true;
                    str2 = this.mSouthUpUrl;
                }
                BDSHTTPResponse bDSHTTPResponse = new BDSHTTPResponse();
                if (!(e11 instanceof SocketTimeoutException)) {
                    i12 = 1003;
                } else if (this.mAgentUpload) {
                    i12 = 2002;
                } else {
                    bDSHTTPResponse.m_request_status = AsrError.ERROR_NETWORK_FAIL_AGENT_CONNECT_UP;
                    this.mAgentUpload = false;
                    bDSHTTPResponse.m_response_data = null;
                    bDSHTTPResponse.m_request_status = 0;
                    this.mErrorArray.add(bDSHTTPResponse);
                }
                bDSHTTPResponse.m_http_status = i12;
                this.mAgentUpload = false;
                bDSHTTPResponse.m_response_data = null;
                bDSHTTPResponse.m_request_status = 0;
                this.mErrorArray.add(bDSHTTPResponse);
            } else {
                this.mRetriedNorth = true;
                str2 = this.mNorthUpUrl;
            }
            setupUploadConnection(str2, strArr, f11, i11);
            BDSHTTPResponse bDSHTTPResponse2 = new BDSHTTPResponse();
            if (!(e11 instanceof SocketTimeoutException)) {
            }
            bDSHTTPResponse2.m_http_status = i12;
            this.mAgentUpload = false;
            bDSHTTPResponse2.m_response_data = null;
            bDSHTTPResponse2.m_request_status = 0;
            this.mErrorArray.add(bDSHTTPResponse2);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertHostname(String str) {
        return (str.equals("vse.baidu.com") || str.equals("vop.baidu.com") || str.equals("openapi.baidu.com") || str.equals("upl.baidu.com") || !str.equals(mHostIp)) ? str : CommonParam.REQUEST_URL;
    }

    public static BDSHttpRequestMaker newRequestMaker() throws NoSuchAlgorithmException, KeyManagementException {
        if (sSSLContext == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSSLContext = sSLContext;
                sSLContext.init(null, null, null);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return new BDSHttpRequestMaker();
    }

    private Proxy setAgent() {
        String str = CommonParam.AGENT_URL;
        if (str == "") {
            return null;
        }
        try {
            URL url = new URL(str);
            Log.e(TAG, "ip: " + InetAddress.getByName(url.getHost()).getHostAddress() + " port: " + url.getPort());
            return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(url.getHost(), url.getPort()));
        } catch (IOException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public void logD(String str, String str2) {
        Log.d(str, str2 + " &" + Integer.toHexString(hashCode()) + ", ");
    }

    public void logI(String str, String str2) {
        Log.i(str, str2 + " &" + Integer.toHexString(hashCode()) + ", ");
    }

    public void logW(String str, String str2) {
        Log.w(str, str2 + " &" + Integer.toHexString(hashCode()) + ", ");
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x027c, code lost:
    
        r15.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x027f, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0283, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0284, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021d A[Catch: all -> 0x01b7, Exception -> 0x01bb, IOException -> 0x01be, SocketTimeoutException -> 0x01c1, TryCatch #18 {all -> 0x01b7, blocks: (B:80:0x0194, B:82:0x01ae, B:94:0x01eb, B:96:0x01fb, B:100:0x020f, B:102:0x021d, B:103:0x0234, B:105:0x023a, B:108:0x024d, B:110:0x0256, B:112:0x0269, B:113:0x0277, B:99:0x0202, B:93:0x01c4), top: B:260:0x0194 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0359 A[Catch: all -> 0x0347, TryCatch #29 {all -> 0x0347, blocks: (B:173:0x0315, B:187:0x0352, B:189:0x0359, B:191:0x0367, B:205:0x038e, B:215:0x03c7), top: B:269:0x0352 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x033b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0287 A[EXC_TOP_SPLITTER, PHI: r9
  0x0287: PHI (r9v9 ??) = (r9v3 ??), (r9v6 ??), (r9v10 ??), (r9v40 ??), (r9v40 ??) binds: [B:181:0x0343, B:213:0x03c3, B:223:0x03e0, B:119:0x0284, B:116:0x027f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x027c A[EDGE_INSN: B:291:0x027c->B:115:0x027c BREAK  A[LOOP:0: B:8:0x0026->B:204:0x0383], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x038e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x013f A[EDGE_INSN: B:300:0x013f->B:78:0x013f BREAK  A[LOOP:2: B:61:0x0118->B:65:0x0123], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c4 A[Catch: all -> 0x01b7, Exception -> 0x01bb, IOException -> 0x01be, SocketTimeoutException -> 0x01c1, TRY_LEAVE, TryCatch #18 {all -> 0x01b7, blocks: (B:80:0x0194, B:82:0x01ae, B:94:0x01eb, B:96:0x01fb, B:100:0x020f, B:102:0x021d, B:103:0x0234, B:105:0x023a, B:108:0x024d, B:110:0x0256, B:112:0x0269, B:113:0x0277, B:99:0x0202, B:93:0x01c4), top: B:260:0x0194 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01fb A[Catch: all -> 0x01b7, Exception -> 0x0201, TRY_LEAVE, TryCatch #18 {all -> 0x01b7, blocks: (B:80:0x0194, B:82:0x01ae, B:94:0x01eb, B:96:0x01fb, B:100:0x020f, B:102:0x021d, B:103:0x0234, B:105:0x023a, B:108:0x024d, B:110:0x0256, B:112:0x0269, B:113:0x0277, B:99:0x0202, B:93:0x01c4), top: B:260:0x0194 }] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v5, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    /* JADX WARN: Type inference failed for: r9v47 */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v49 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v51 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.ByteArrayOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BDSHTTPResponse makeRequest(String str, byte[] bArr, String[] strArr, float f11, int i11) throws Throwable {
        BufferedInputStream bufferedInputStream;
        long j11;
        Throwable th2;
        BufferedInputStream bufferedInputStream2;
        ?? r13;
        ?? r132;
        ?? r92;
        ?? r93;
        ?? r133;
        BufferedInputStream bufferedInputStream3;
        BufferedInputStream bufferedInputStream4;
        Object obj;
        Object obj2;
        BufferedInputStream bufferedInputStream5;
        BufferedInputStream bufferedInputStream6;
        int i12;
        BufferedInputStream bufferedInputStream7;
        ?? byteArrayOutputStream;
        int i13;
        byte[] bArr2;
        int i14;
        Map<String, List<String>> headerFields;
        String str2;
        final URLConnection[] uRLConnectionArr;
        BDSHttpRequestMaker bDSHttpRequestMaker = this;
        byte[] bArr3 = bArr;
        String[] strArr2 = strArr;
        try {
            mHostIp = new URL(str).getHost();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        BDSHTTPResponse bDSHTTPResponse = new BDSHTTPResponse();
        long jCurrentTimeMillis = System.currentTimeMillis();
        char c11 = 0;
        int i15 = 0;
        loop0: while (true) {
            if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                bDSHttpRequestMaker.logD(TAG, "Begin request, url is " + str);
            }
            try {
                try {
                    if (System.currentTimeMillis() - jCurrentTimeMillis <= 500) {
                        try {
                            URL url = new URL(str);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                            try {
                                try {
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    try {
                                        try {
                                            if (httpURLConnection instanceof HttpsURLConnection) {
                                                try {
                                                    try {
                                                        ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(bDSHttpRequestMaker.DO_NOT_VERIFY);
                                                        for (i12 = 0; strArr2 != null && i12 < strArr2.length - 1; i12 += 2) {
                                                            httpURLConnection.setRequestProperty(strArr2[i12], strArr2[i12 + 1]);
                                                        }
                                                        httpURLConnection.setDoInput(true);
                                                        if (i11 == 1 || bArr3 == null) {
                                                            j11 = jCurrentTimeMillis;
                                                            int i16 = (int) (1000.0f * f11);
                                                            try {
                                                                httpURLConnection.setConnectTimeout(i16);
                                                                httpURLConnection.setReadTimeout(i16);
                                                            } catch (IOException e12) {
                                                                e = e12;
                                                                bufferedInputStream4 = null;
                                                                bufferedInputStream2 = bufferedInputStream4;
                                                                bufferedInputStream6 = bufferedInputStream2;
                                                                r13 = httpURLConnection;
                                                                r92 = bufferedInputStream6;
                                                                e.printStackTrace();
                                                                if (i15 >= 30) {
                                                                }
                                                            }
                                                        } else {
                                                            try {
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setFixedLengthStreamingMode(bArr3.length);
                                                                httpURLConnection.setReadTimeout(10000);
                                                                httpURLConnection.setConnectTimeout(8000);
                                                                try {
                                                                    uRLConnectionArr = new URLConnection[1];
                                                                    uRLConnectionArr[c11] = httpURLConnection;
                                                                    j11 = jCurrentTimeMillis;
                                                                } catch (IOException e13) {
                                                                    e = e13;
                                                                    j11 = jCurrentTimeMillis;
                                                                    r13 = httpURLConnection;
                                                                    bufferedInputStream2 = null;
                                                                    r92 = 0;
                                                                    e.printStackTrace();
                                                                    if (i15 >= 30) {
                                                                    }
                                                                }
                                                            } catch (IOException e14) {
                                                                e = e14;
                                                            }
                                                            try {
                                                                Executors.newSingleThreadExecutor().submit(new Callable<Void>() { // from class: com.baidu.speech.core.BDSHttpRequestMaker.2
                                                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                                                    @Override // java.util.concurrent.Callable
                                                                    public /* bridge */ /* synthetic */ Void call() throws Exception {
                                                                        NBSRunnableInstrumentation.preRunMethod(this);
                                                                        Void voidCall2 = call2();
                                                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                                                        return voidCall2;
                                                                    }

                                                                    @Override // java.util.concurrent.Callable
                                                                    /* renamed from: call, reason: avoid collision after fix types in other method */
                                                                    public Void call2() throws Exception {
                                                                        NBSRunnableInstrumentation.preRunMethod(this);
                                                                        uRLConnectionArr[0].connect();
                                                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                                                        return null;
                                                                    }
                                                                }).get(10L, TimeUnit.SECONDS);
                                                                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                                                bufferedOutputStream.write(bArr3);
                                                                bufferedOutputStream.close();
                                                            } catch (IOException e15) {
                                                                e = e15;
                                                                r13 = httpURLConnection;
                                                                bufferedInputStream2 = null;
                                                                r92 = 0;
                                                                e.printStackTrace();
                                                                if (i15 >= 30) {
                                                                }
                                                            }
                                                        }
                                                        bufferedInputStream7 = new BufferedInputStream(httpURLConnection.getInputStream());
                                                        try {
                                                            byteArrayOutputStream = new ByteArrayOutputStream();
                                                            i13 = 16384;
                                                            try {
                                                                try {
                                                                    bArr2 = new byte[16384];
                                                                    while (true) {
                                                                        i14 = bufferedInputStream7.read(bArr2, 0, i13);
                                                                        if (i14 != -1) {
                                                                            break;
                                                                        }
                                                                        try {
                                                                            byteArrayOutputStream.write(bArr2, 0, i14);
                                                                            i13 = 16384;
                                                                        } catch (Throwable th3) {
                                                                            th2 = th3;
                                                                            obj = byteArrayOutputStream;
                                                                            bufferedInputStream2 = bufferedInputStream7;
                                                                            r13 = httpURLConnection;
                                                                            r93 = obj;
                                                                            if (r13 != null) {
                                                                                r13.disconnect();
                                                                            }
                                                                            if (bufferedInputStream2 != null) {
                                                                                try {
                                                                                    bufferedInputStream2.close();
                                                                                } catch (IOException e16) {
                                                                                    e16.printStackTrace();
                                                                                }
                                                                            }
                                                                            if (r93 == 0) {
                                                                                throw th2;
                                                                            }
                                                                            try {
                                                                                r93.close();
                                                                                throw th2;
                                                                            } catch (IOException e17) {
                                                                                e17.printStackTrace();
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                    }
                                                                    byteArrayOutputStream.flush();
                                                                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                                    LogUtil.m16921d("End request from java: url: " + str, new String[0]);
                                                                    LogUtil.m16921d("http url: " + str, new String[0]);
                                                                    bDSHTTPResponse.m_response_data = byteArrayOutputStream.toByteArray();
                                                                    bDSHTTPResponse.m_http_status = httpURLConnection.getResponseCode();
                                                                    bDSHTTPResponse.m_request_status = 0;
                                                                    StringBuilder sb2 = new StringBuilder();
                                                                    sb2.append("connect_time=");
                                                                    r92 = byteArrayOutputStream;
                                                                    bufferedInputStream2 = bufferedInputStream7;
                                                                    try {
                                                                        try {
                                                                            sb2.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                                                                            sb2.append("&request-response_time=");
                                                                            sb2.append(jCurrentTimeMillis4 - jCurrentTimeMillis3);
                                                                            bDSHTTPResponse.m_log = sb2.toString();
                                                                            if (!Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                                                                                bDSHttpRequestMaker.logD(TAG, "Receive response, data: " + new String(bDSHTTPResponse.m_response_data) + " httpStatus: " + bDSHTTPResponse.m_http_status);
                                                                            }
                                                                            try {
                                                                                str2 = new String(bDSHTTPResponse.m_response_data);
                                                                                if (!str2.startsWith("license_begin")) {
                                                                                    new JSONObject(str2);
                                                                                }
                                                                            } catch (Exception e18) {
                                                                                e18.printStackTrace();
                                                                                bDSHTTPResponse.m_http_status = 2006;
                                                                                bDSHTTPResponse.m_response_data = null;
                                                                                bDSHTTPResponse.m_request_status = 0;
                                                                            }
                                                                            headerFields = httpURLConnection.getHeaderFields();
                                                                            if (headerFields.entrySet().size() > 0) {
                                                                                break;
                                                                            }
                                                                            bDSHTTPResponse.m_response_headers = new String[headerFields.entrySet().size() * 2];
                                                                            int i17 = 0;
                                                                            for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                                                                                int i18 = i17 + 1;
                                                                                bDSHTTPResponse.m_response_headers[i17] = entry.getKey() != null ? entry.getKey() : "";
                                                                                i17 += 2;
                                                                                bDSHTTPResponse.m_response_headers[i18] = entry.getValue().get(0) != null ? entry.getValue().get(0) : "";
                                                                            }
                                                                            break loop0;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            th2 = th;
                                                                            obj = r92;
                                                                            r13 = httpURLConnection;
                                                                            r93 = obj;
                                                                            if (r13 != null) {
                                                                            }
                                                                            if (bufferedInputStream2 != null) {
                                                                            }
                                                                            if (r93 == 0) {
                                                                            }
                                                                        }
                                                                    } catch (SocketTimeoutException e19) {
                                                                        e = e19;
                                                                        obj2 = r92;
                                                                        r133 = httpURLConnection;
                                                                        r92 = obj2;
                                                                        e.printStackTrace();
                                                                        bDSHTTPResponse.m_http_status = 2005;
                                                                        bDSHTTPResponse.m_request_status = 0;
                                                                        if (r133 != null) {
                                                                            r133.disconnect();
                                                                        }
                                                                        if (bufferedInputStream2 != null) {
                                                                            try {
                                                                                bufferedInputStream2.close();
                                                                            } catch (IOException e21) {
                                                                                e21.printStackTrace();
                                                                            }
                                                                        }
                                                                        if (r92 != 0) {
                                                                        }
                                                                        return bDSHTTPResponse;
                                                                    } catch (IOException e22) {
                                                                        e = e22;
                                                                        bufferedInputStream6 = r92;
                                                                        r13 = httpURLConnection;
                                                                        r92 = bufferedInputStream6;
                                                                        e.printStackTrace();
                                                                        if (i15 >= 30) {
                                                                        }
                                                                    } catch (Exception e23) {
                                                                        e = e23;
                                                                        bufferedInputStream5 = r92;
                                                                        r132 = httpURLConnection;
                                                                        r92 = bufferedInputStream5;
                                                                        e.printStackTrace();
                                                                        bDSHTTPResponse.m_http_status = 2000;
                                                                        bDSHTTPResponse.m_request_status = 2;
                                                                        bDSHTTPResponse.m_log = "error_msg=" + e.getMessage();
                                                                        if (r132 != null) {
                                                                        }
                                                                        if (bufferedInputStream2 != null) {
                                                                        }
                                                                        if (r92 != 0) {
                                                                        }
                                                                        return bDSHTTPResponse;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    r92 = byteArrayOutputStream;
                                                                    bufferedInputStream2 = bufferedInputStream7;
                                                                }
                                                            } catch (SocketTimeoutException e24) {
                                                                e = e24;
                                                                obj2 = byteArrayOutputStream;
                                                                bufferedInputStream2 = bufferedInputStream7;
                                                            } catch (IOException e25) {
                                                                e = e25;
                                                                bufferedInputStream6 = byteArrayOutputStream;
                                                                bufferedInputStream2 = bufferedInputStream7;
                                                            } catch (Exception e26) {
                                                                e = e26;
                                                                bufferedInputStream5 = byteArrayOutputStream;
                                                                bufferedInputStream2 = bufferedInputStream7;
                                                            }
                                                        } catch (SocketTimeoutException e27) {
                                                            e = e27;
                                                            bufferedInputStream2 = bufferedInputStream7;
                                                            obj2 = null;
                                                        } catch (IOException e28) {
                                                            e = e28;
                                                            bufferedInputStream2 = bufferedInputStream7;
                                                            bufferedInputStream6 = null;
                                                        } catch (Exception e29) {
                                                            e = e29;
                                                            bufferedInputStream2 = bufferedInputStream7;
                                                            bufferedInputStream5 = null;
                                                        } catch (Throwable th6) {
                                                            bufferedInputStream2 = bufferedInputStream7;
                                                            th2 = th6;
                                                            obj = null;
                                                        }
                                                    } catch (IOException e31) {
                                                        e = e31;
                                                        j11 = jCurrentTimeMillis;
                                                        r13 = httpURLConnection;
                                                        bufferedInputStream2 = null;
                                                        r92 = 0;
                                                        e.printStackTrace();
                                                        if (i15 >= 30) {
                                                        }
                                                    }
                                                } catch (SocketTimeoutException e32) {
                                                    e = e32;
                                                    r133 = httpURLConnection;
                                                    bufferedInputStream2 = null;
                                                    r92 = 0;
                                                    e.printStackTrace();
                                                    bDSHTTPResponse.m_http_status = 2005;
                                                    bDSHTTPResponse.m_request_status = 0;
                                                    if (r133 != null) {
                                                    }
                                                    if (bufferedInputStream2 != null) {
                                                    }
                                                    if (r92 != 0) {
                                                    }
                                                    return bDSHTTPResponse;
                                                } catch (Exception e33) {
                                                    e = e33;
                                                    r132 = httpURLConnection;
                                                    bufferedInputStream2 = null;
                                                    r92 = 0;
                                                    e.printStackTrace();
                                                    bDSHTTPResponse.m_http_status = 2000;
                                                    bDSHTTPResponse.m_request_status = 2;
                                                    bDSHTTPResponse.m_log = "error_msg=" + e.getMessage();
                                                    if (r132 != null) {
                                                    }
                                                    if (bufferedInputStream2 != null) {
                                                    }
                                                    if (r92 != 0) {
                                                    }
                                                    return bDSHTTPResponse;
                                                } catch (Throwable th7) {
                                                    th2 = th7;
                                                    r13 = httpURLConnection;
                                                    bufferedInputStream2 = null;
                                                    r93 = 0;
                                                    if (r13 != null) {
                                                    }
                                                    if (bufferedInputStream2 != null) {
                                                    }
                                                    if (r93 == 0) {
                                                    }
                                                }
                                            } else {
                                                while (strArr2 != null) {
                                                    httpURLConnection.setRequestProperty(strArr2[i12], strArr2[i12 + 1]);
                                                }
                                                httpURLConnection.setDoInput(true);
                                                if (i11 == 1) {
                                                    j11 = jCurrentTimeMillis;
                                                    int i162 = (int) (1000.0f * f11);
                                                    httpURLConnection.setConnectTimeout(i162);
                                                    httpURLConnection.setReadTimeout(i162);
                                                    bufferedInputStream7 = new BufferedInputStream(httpURLConnection.getInputStream());
                                                    byteArrayOutputStream = new ByteArrayOutputStream();
                                                    i13 = 16384;
                                                    bArr2 = new byte[16384];
                                                    while (true) {
                                                        i14 = bufferedInputStream7.read(bArr2, 0, i13);
                                                        if (i14 != -1) {
                                                        }
                                                        i13 = 16384;
                                                    }
                                                    byteArrayOutputStream.flush();
                                                    long jCurrentTimeMillis42 = System.currentTimeMillis();
                                                    LogUtil.m16921d("End request from java: url: " + str, new String[0]);
                                                    LogUtil.m16921d("http url: " + str, new String[0]);
                                                    bDSHTTPResponse.m_response_data = byteArrayOutputStream.toByteArray();
                                                    bDSHTTPResponse.m_http_status = httpURLConnection.getResponseCode();
                                                    bDSHTTPResponse.m_request_status = 0;
                                                    StringBuilder sb22 = new StringBuilder();
                                                    sb22.append("connect_time=");
                                                    r92 = byteArrayOutputStream;
                                                    bufferedInputStream2 = bufferedInputStream7;
                                                    sb22.append(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                                                    sb22.append("&request-response_time=");
                                                    sb22.append(jCurrentTimeMillis42 - jCurrentTimeMillis3);
                                                    bDSHTTPResponse.m_log = sb22.toString();
                                                    if (!Log.isLoggable(TAG, 3)) {
                                                        bDSHttpRequestMaker.logD(TAG, "Receive response, data: " + new String(bDSHTTPResponse.m_response_data) + " httpStatus: " + bDSHTTPResponse.m_http_status);
                                                        str2 = new String(bDSHTTPResponse.m_response_data);
                                                        if (!str2.startsWith("license_begin")) {
                                                        }
                                                        headerFields = httpURLConnection.getHeaderFields();
                                                        if (headerFields.entrySet().size() > 0) {
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Exception e34) {
                                            e = e34;
                                            bufferedInputStream3 = null;
                                            bufferedInputStream2 = bufferedInputStream3;
                                            bufferedInputStream5 = bufferedInputStream2;
                                            r132 = httpURLConnection;
                                            r92 = bufferedInputStream5;
                                            e.printStackTrace();
                                            bDSHTTPResponse.m_http_status = 2000;
                                            bDSHTTPResponse.m_request_status = 2;
                                            bDSHTTPResponse.m_log = "error_msg=" + e.getMessage();
                                            if (r132 != null) {
                                                r132.disconnect();
                                            }
                                            if (bufferedInputStream2 != null) {
                                                try {
                                                    bufferedInputStream2.close();
                                                } catch (IOException e35) {
                                                    e35.printStackTrace();
                                                }
                                            }
                                            if (r92 != 0) {
                                                r92.close();
                                            }
                                            return bDSHTTPResponse;
                                        }
                                    } catch (IOException e36) {
                                        e = e36;
                                        j11 = jCurrentTimeMillis;
                                    }
                                } catch (SocketTimeoutException e37) {
                                    e = e37;
                                    bufferedInputStream2 = null;
                                    obj2 = null;
                                } catch (Throwable th8) {
                                    th2 = th8;
                                    bufferedInputStream2 = null;
                                    obj = null;
                                }
                            } catch (IOException e38) {
                                e = e38;
                                j11 = jCurrentTimeMillis;
                                bufferedInputStream4 = null;
                            } catch (Exception e39) {
                                e = e39;
                                bufferedInputStream3 = null;
                            }
                        } catch (IOException e41) {
                            e = e41;
                            j11 = jCurrentTimeMillis;
                            bufferedInputStream = null;
                        }
                    } else {
                        j11 = jCurrentTimeMillis;
                        bufferedInputStream = null;
                        try {
                            throw new SocketTimeoutException();
                        } catch (SocketTimeoutException e42) {
                            e = e42;
                            bufferedInputStream2 = bufferedInputStream;
                            BufferedInputStream bufferedInputStream8 = bufferedInputStream2;
                            r133 = bufferedInputStream8;
                            r92 = bufferedInputStream8;
                            e.printStackTrace();
                            bDSHTTPResponse.m_http_status = 2005;
                            bDSHTTPResponse.m_request_status = 0;
                            if (r133 != null) {
                            }
                            if (bufferedInputStream2 != null) {
                            }
                            if (r92 != 0) {
                            }
                            return bDSHTTPResponse;
                        } catch (IOException e43) {
                            e = e43;
                        } catch (Exception e44) {
                            e = e44;
                            bufferedInputStream2 = bufferedInputStream;
                            BufferedInputStream bufferedInputStream9 = bufferedInputStream2;
                            r132 = bufferedInputStream9;
                            r92 = bufferedInputStream9;
                            e.printStackTrace();
                            bDSHTTPResponse.m_http_status = 2000;
                            bDSHTTPResponse.m_request_status = 2;
                            bDSHTTPResponse.m_log = "error_msg=" + e.getMessage();
                            if (r132 != null) {
                            }
                            if (bufferedInputStream2 != null) {
                            }
                            if (r92 != 0) {
                            }
                            return bDSHTTPResponse;
                        } catch (Throwable th9) {
                            th = th9;
                            th2 = th;
                            bufferedInputStream2 = bufferedInputStream;
                            BufferedInputStream bufferedInputStream10 = bufferedInputStream2;
                            r13 = bufferedInputStream10;
                            r93 = bufferedInputStream10;
                            if (r13 != null) {
                            }
                            if (bufferedInputStream2 != null) {
                            }
                            if (r93 == 0) {
                            }
                        }
                    }
                } catch (IOException e45) {
                    e = e45;
                    j11 = jCurrentTimeMillis;
                    bufferedInputStream = null;
                }
                bufferedInputStream2 = bufferedInputStream;
                BufferedInputStream bufferedInputStream11 = bufferedInputStream2;
                r13 = bufferedInputStream11;
                r92 = bufferedInputStream11;
                try {
                    e.printStackTrace();
                    if (i15 >= 30) {
                        LogUtil.m16921d(TAG, "EOF Exception from http connection, trying again...");
                        i15++;
                        if (r13 != null) {
                            r13.disconnect();
                        }
                        if (r13 != null) {
                            r13.disconnect();
                        }
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e46) {
                                e46.printStackTrace();
                            }
                        }
                        if (r92 != 0) {
                            try {
                                r92.close();
                            } catch (IOException e47) {
                                e47.printStackTrace();
                            }
                        }
                        bDSHttpRequestMaker = this;
                        bArr3 = bArr;
                        strArr2 = strArr;
                        jCurrentTimeMillis = j11;
                        c11 = 0;
                    } else {
                        LogUtil.m16921d(TAG, "EOF Exception from http connection giving up...");
                        bDSHTTPResponse.m_request_status = 2;
                        bDSHTTPResponse.m_http_status = 2000;
                        bDSHTTPResponse.m_log = "error_msg=" + e.getMessage();
                        if (r13 != null) {
                            r13.disconnect();
                        }
                        if (bufferedInputStream2 != null) {
                            try {
                                bufferedInputStream2.close();
                            } catch (IOException e48) {
                                e48.printStackTrace();
                            }
                        }
                        if (r92 != 0) {
                        }
                    }
                } catch (Throwable th10) {
                    th2 = th10;
                    r93 = r92;
                    if (r13 != null) {
                    }
                    if (bufferedInputStream2 != null) {
                    }
                    if (r93 == 0) {
                    }
                }
            } catch (SocketTimeoutException e49) {
                e = e49;
                bufferedInputStream = null;
            } catch (Exception e51) {
                e = e51;
                bufferedInputStream = null;
            } catch (Throwable th11) {
                th = th11;
                bufferedInputStream = null;
            }
        }
        try {
            r92.close();
        } catch (IOException e52) {
            e52.printStackTrace();
        }
        return bDSHTTPResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01b9 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BDSHTTPResponse readData() throws IOException {
        BDSHTTPResponse bDSHTTPResponse;
        byte[] bArr;
        int i11;
        BDSHTTPResponse bDSHTTPResponse2;
        byte[] bArr2;
        int i12;
        byte b11;
        BDSHTTPResponse bDSHTTPResponse3 = null;
        if (this.mDownloadConnectionStatus == 2) {
            logW(TAG, "Download connection stauts has already been closed.");
            return null;
        }
        if (this.mErrorArray.size() <= 0) {
            try {
                try {
                    if (this.mDownloadInputStream == null) {
                        try {
                            this.mDownloadInputStream = new DataInputStream(this.mDownloadConnection.getInputStream());
                        } catch (SocketTimeoutException unused) {
                            bDSHTTPResponse = null;
                            BDSHTTPResponse bDSHTTPResponse4 = new BDSHTTPResponse();
                            bDSHTTPResponse4.m_http_status = !this.mAgentDownload ? AsrError.ERROR_NETWORK_FAIL_AGENT_READ_DOWN : 2005;
                            bDSHTTPResponse4.m_response_data = null;
                            bDSHTTPResponse4.m_request_status = 0;
                            this.mAgentDownload = false;
                            this.mErrorArray.add(bDSHTTPResponse4);
                            if (this.mErrorArray.size() <= 0) {
                            }
                            BDSHTTPResponse bDSHTTPResponse5 = this.mErrorArray.get(0);
                            this.mErrorArray.clear();
                            return bDSHTTPResponse5;
                        } catch (SSLException unused2) {
                            bArr = null;
                            bDSHTTPResponse2 = null;
                            i11 = 2100;
                            BDSHTTPResponse bDSHTTPResponse6 = new BDSHTTPResponse();
                            logI(TAG, "SSLException");
                            bDSHTTPResponse6.m_http_status = i11;
                            bDSHTTPResponse6.m_response_data = bArr;
                            bDSHTTPResponse6.m_request_status = 0;
                            this.mErrorArray.add(bDSHTTPResponse6);
                            bDSHTTPResponse = bDSHTTPResponse2;
                            if (this.mErrorArray.size() <= 0) {
                            }
                            BDSHTTPResponse bDSHTTPResponse52 = this.mErrorArray.get(0);
                            this.mErrorArray.clear();
                            return bDSHTTPResponse52;
                        } catch (Exception e11) {
                            e = e11;
                            logI(TAG, "Exception");
                            e.printStackTrace();
                            BDSHTTPResponse bDSHTTPResponse7 = new BDSHTTPResponse();
                            bDSHTTPResponse7.m_http_status = 2100;
                            bDSHTTPResponse7.m_response_data = null;
                            bDSHTTPResponse7.m_request_status = 0;
                            this.mErrorArray.add(bDSHTTPResponse7);
                            bDSHTTPResponse = bDSHTTPResponse3;
                            if (this.mErrorArray.size() <= 0) {
                            }
                            BDSHTTPResponse bDSHTTPResponse522 = this.mErrorArray.get(0);
                            this.mErrorArray.clear();
                            return bDSHTTPResponse522;
                        }
                    }
                    try {
                        bArr2 = new byte[4];
                        this.mDownloadInputStream.readFully(bArr2, 0, 4);
                        i12 = (bArr2[0] & 255) | ((bArr2[1] << 8) & 65280) | ((bArr2[2] << 24) >>> 8) | (bArr2[3] << 24);
                        b11 = this.mDownloadInputStream.readByte();
                        int i13 = b11 & 255;
                        if (243 == i13) {
                            this.mUploadConnctionStatus = 2;
                            this.mDownloadConnectionStatus = 2;
                        }
                        if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                            logI(TAG, "readData dataType : " + i13 + " " + this.mDownloadConnection.getURL());
                        }
                    } catch (SSLException unused3) {
                        i11 = 2100;
                        bArr = null;
                        bDSHTTPResponse2 = null;
                    }
                } catch (SSLException unused4) {
                    bArr = null;
                    i11 = 2100;
                    bDSHTTPResponse2 = null;
                }
            } catch (SocketTimeoutException unused5) {
                bDSHTTPResponse = null;
            } catch (Exception e12) {
                e = e12;
                bDSHTTPResponse3 = null;
            }
            try {
                if (i12 <= 1) {
                    byte[] bArr3 = new byte[5];
                    System.arraycopy(bArr2, 0, bArr3, 0, 4);
                    bArr3[4] = b11;
                    bDSHTTPResponse = new BDSHTTPResponse();
                    bDSHTTPResponse.m_http_status = 200;
                    bDSHTTPResponse.m_response_data = bArr3;
                } else {
                    if (i12 > 67584) {
                        BDSHTTPResponse bDSHTTPResponse8 = new BDSHTTPResponse();
                        bDSHTTPResponse8.m_http_status = 2006;
                        bDSHTTPResponse8.m_response_data = null;
                        bDSHTTPResponse8.m_request_status = 0;
                        this.mErrorArray.add(bDSHTTPResponse8);
                        return bDSHTTPResponse8;
                    }
                    int i14 = i12 - 1;
                    byte[] bArr4 = new byte[i14];
                    int i15 = 0;
                    while (i15 < i14) {
                        i15 += this.mDownloadInputStream.read(bArr4, i15, i14 - i15);
                    }
                    String str = new String(bArr4);
                    if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                        logI(TAG, "response : " + str + " " + this.mDownloadConnection.getURL());
                    }
                    byte[] bArr5 = new byte[i12 + 4];
                    System.arraycopy(bArr2, 0, bArr5, 0, 4);
                    bArr5[4] = b11;
                    if (i14 > 0) {
                        System.arraycopy(bArr4, 0, bArr5, 5, i14);
                    }
                    bDSHTTPResponse = new BDSHTTPResponse();
                    bDSHTTPResponse.m_http_status = 200;
                    bDSHTTPResponse.m_response_data = bArr5;
                }
                bDSHTTPResponse.m_request_status = 0;
            } catch (SocketTimeoutException unused6) {
                BDSHTTPResponse bDSHTTPResponse42 = new BDSHTTPResponse();
                bDSHTTPResponse42.m_http_status = !this.mAgentDownload ? AsrError.ERROR_NETWORK_FAIL_AGENT_READ_DOWN : 2005;
                bDSHTTPResponse42.m_response_data = null;
                bDSHTTPResponse42.m_request_status = 0;
                this.mAgentDownload = false;
                this.mErrorArray.add(bDSHTTPResponse42);
                if (this.mErrorArray.size() <= 0) {
                }
                BDSHTTPResponse bDSHTTPResponse5222 = this.mErrorArray.get(0);
                this.mErrorArray.clear();
                return bDSHTTPResponse5222;
            } catch (SSLException unused7) {
                bDSHTTPResponse2 = bDSHTTPResponse;
                i11 = 2100;
                bArr = null;
                BDSHTTPResponse bDSHTTPResponse62 = new BDSHTTPResponse();
                logI(TAG, "SSLException");
                bDSHTTPResponse62.m_http_status = i11;
                bDSHTTPResponse62.m_response_data = bArr;
                bDSHTTPResponse62.m_request_status = 0;
                this.mErrorArray.add(bDSHTTPResponse62);
                bDSHTTPResponse = bDSHTTPResponse2;
                if (this.mErrorArray.size() <= 0) {
                }
                BDSHTTPResponse bDSHTTPResponse52222 = this.mErrorArray.get(0);
                this.mErrorArray.clear();
                return bDSHTTPResponse52222;
            } catch (Exception e13) {
                e = e13;
                bDSHTTPResponse3 = bDSHTTPResponse;
                logI(TAG, "Exception");
                e.printStackTrace();
                BDSHTTPResponse bDSHTTPResponse72 = new BDSHTTPResponse();
                bDSHTTPResponse72.m_http_status = 2100;
                bDSHTTPResponse72.m_response_data = null;
                bDSHTTPResponse72.m_request_status = 0;
                this.mErrorArray.add(bDSHTTPResponse72);
                bDSHTTPResponse = bDSHTTPResponse3;
                if (this.mErrorArray.size() <= 0) {
                }
                BDSHTTPResponse bDSHTTPResponse522222 = this.mErrorArray.get(0);
                this.mErrorArray.clear();
                return bDSHTTPResponse522222;
            }
            if (this.mErrorArray.size() <= 0) {
                return bDSHTTPResponse;
            }
        }
        BDSHTTPResponse bDSHTTPResponse5222222 = this.mErrorArray.get(0);
        this.mErrorArray.clear();
        return bDSHTTPResponse5222222;
    }

    public int sendData(byte[] bArr, boolean z11) throws IOException {
        HttpURLConnection httpURLConnection;
        if (this.mUploadConnctionStatus == 2) {
            logW(TAG, "Upload connection stauts has already been closed.");
            return 0;
        }
        int i11 = bArr[4] & 255;
        if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
            logI(TAG, "sendData  dataType : " + i11 + " " + this.mUploadConnection.getURL());
        }
        try {
            try {
                httpURLConnection = this.mUploadConnection;
            } catch (Exception e11) {
                e11.printStackTrace();
                BDSHTTPResponse bDSHTTPResponse = new BDSHTTPResponse();
                bDSHTTPResponse.m_http_status = this.mAgentUpload ? AsrError.ERROR_NETWORK_FAIL_AGENT_READ_UP : 2003;
                bDSHTTPResponse.m_response_data = null;
                bDSHTTPResponse.m_request_status = 0;
                this.mErrorArray.add(bDSHTTPResponse);
                this.mAgentUpload = false;
            }
            if (httpURLConnection == null) {
                Log.e(TAG, "Upload conncetion not exist");
                return -1;
            }
            if (this.mUploadOutputStream == null) {
                this.mUploadOutputStream = httpURLConnection.getOutputStream();
            }
            this.mUploadOutputStream.write(bArr);
            this.mUploadOutputStream.flush();
            if (z11) {
                this.mUploadOutputStream.close();
                try {
                    this.mUploadConnection.getInputStream().close();
                } catch (EOFException e12) {
                    e12.printStackTrace();
                }
                this.mUploadConnection.disconnect();
            }
            return 0;
        } catch (EOFException unused) {
            logW(TAG, "send data EOFException");
            BDSHTTPResponse bDSHTTPResponse2 = new BDSHTTPResponse();
            bDSHTTPResponse2.m_http_status = 2100;
            bDSHTTPResponse2.m_response_data = null;
            bDSHTTPResponse2.m_request_status = 0;
            this.mErrorArray.add(bDSHTTPResponse2);
            return -1;
        }
    }

    public int setupConnection(String str, String[] strArr, float f11, int i11) {
        if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
            logI(TAG, "url = " + str);
        }
        this.mErrorArray.clear();
        try {
            mHostIp = new URL(str).getHost();
            if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                logD(TAG, "url: " + str + " mHostIp: " + mHostIp);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (str.contains("up")) {
            generateBackupUrls(str, 1);
            return setupUploadConnection(str, strArr, f11, i11);
        }
        if (str.contains("down")) {
            generateBackupUrls(str, 2);
            return setupDownloadConnection(str, strArr, f11, i11);
        }
        Log.e(TAG, "Error url : " + str);
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int setupDownloadConnection(String str, String[] strArr, float f11, int i11) throws IOException {
        String str2;
        try {
            Proxy agent = setAgent();
            if (agent != null) {
                this.mDownloadConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(new URL(str).openConnection(agent));
                this.mAgentDownload = true;
            } else {
                this.mDownloadConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL(str).openConnection());
            }
            HttpURLConnection httpURLConnection = this.mDownloadConnection;
            if (httpURLConnection instanceof HttpsURLConnection) {
                ((HttpsURLConnection) httpURLConnection).setHostnameVerifier(this.DO_NOT_VERIFY);
            }
            this.mDownloadConnection.setConnectTimeout(3000);
            this.mDownloadConnection.setReadTimeout(10000);
            this.mDownloadConnection.setRequestMethod("POST");
            for (int i12 = 0; strArr != null && i12 < strArr.length - 1; i12 += 2) {
                this.mDownloadConnection.setRequestProperty(strArr[i12], strArr[i12 + 1]);
            }
            this.mDownloadConnection.setRequestProperty("Connection", "close");
            this.mDownloadConnection.setChunkedStreamingMode(0);
            this.mDownloadConnection.connect();
            this.mDownloadConnectionStatus = 1;
            AudioData audioData = new AudioData(3, new byte[0], true);
            OutputStream outputStream = this.mDownloadConnection.getOutputStream();
            outputStream.write(audioData.mData);
            outputStream.flush();
            outputStream.close();
            if (Log.isLoggable(TAG, 3) || DEBUG.booleanValue()) {
                for (int i13 = 0; i13 < audioData.mData.length; i13++) {
                    logI(TAG, "DownloadThread mData[" + i13 + "] = " + Integer.toHexString(audioData.mData[i13] & 255));
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            if (this.mRetriedNorth) {
                if (!this.mRetriedSouth) {
                    this.mRetriedSouth = true;
                    str2 = this.mSouthDownUrl;
                }
                BDSHTTPResponse bDSHTTPResponse = new BDSHTTPResponse();
                bDSHTTPResponse.m_http_status = !(e11 instanceof SocketTimeoutException) ? 1005 : this.mAgentDownload ? AsrError.ERROR_NETWORK_FAIL_AGENT_CONNECT_DOWN : 2004;
                bDSHTTPResponse.m_response_data = null;
                bDSHTTPResponse.m_request_status = 0;
                this.mErrorArray.add(bDSHTTPResponse);
                this.mAgentDownload = false;
            } else {
                this.mRetriedNorth = true;
                str2 = this.mNorthDownUrl;
            }
            setupDownloadConnection(str2, strArr, f11, i11);
            BDSHTTPResponse bDSHTTPResponse2 = new BDSHTTPResponse();
            bDSHTTPResponse2.m_http_status = !(e11 instanceof SocketTimeoutException) ? 1005 : this.mAgentDownload ? AsrError.ERROR_NETWORK_FAIL_AGENT_CONNECT_DOWN : 2004;
            bDSHTTPResponse2.m_response_data = null;
            bDSHTTPResponse2.m_request_status = 0;
            this.mErrorArray.add(bDSHTTPResponse2);
            this.mAgentDownload = false;
        }
        return 0;
    }

    public class MyUploadThread extends Thread {
        private MyUploadThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        }
    }
}
