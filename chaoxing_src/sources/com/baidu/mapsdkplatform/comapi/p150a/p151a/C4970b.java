package com.baidu.mapsdkplatform.comapi.p150a.p151a;

import android.content.Context;
import android.os.Build;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.C5020e;
import com.baidu.mapsdkplatform.comapi.util.C5021f;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.JNIHandler;
import com.chaoxing.router.reader.bean.BookFormat;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mapsdkplatform.comapi.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4970b {

    /* renamed from: a */
    private static String f13865a = "";

    /* renamed from: b */
    private static String f13866b = "";

    /* renamed from: c */
    private static String f13867c = "";

    /* renamed from: d */
    private Context f13868d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.mapsdkplatform.comapi.a.a.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C5020e.m15197b().m15198a() == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File file = new File(C4970b.f13865a);
            if (!file.exists()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                try {
                    Arrays.sort(fileArrListFiles, new C4971c());
                } catch (Exception unused) {
                }
                int length = fileArrListFiles.length;
                if (length > 10) {
                    length = 10;
                }
                for (int i11 = 0; i11 < length; i11++) {
                    File file2 = fileArrListFiles[i11];
                    if (!file2.isDirectory() && file2.exists() && file2.isFile() && file2.getName().contains(C4970b.f13866b)) {
                        if (file2.getName().endsWith(BookFormat.FORMAT_TXT)) {
                            C4970b.this.m14824b(file2);
                        } else if (file2.getName().endsWith(".zip") && file2.exists()) {
                            C4970b.this.m14824b(file2);
                        }
                    }
                }
                if (fileArrListFiles.length > 10) {
                    C4970b.this.m14820a(fileArrListFiles);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.a.a.b$b */
    public static final class b {

        /* renamed from: a */
        private static final C4970b f13870a = new C4970b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0137 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[Catch: all -> 0x000f, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #8 {, blocks: (B:7:0x000b, B:47:0x00ff, B:52:0x0108, B:53:0x010e, B:66:0x0124, B:71:0x012d, B:75:0x0137, B:76:0x013a, B:79:0x0141, B:84:0x014a, B:88:0x0154), top: B:114:0x0003 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m14824b(File file) {
        HttpURLConnection httpURLConnectionM14827e;
        OutputStream outputStream;
        InputStream inputStream;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        bufferedReader = null;
        bufferedReader2 = null;
        InputStream inputStream2 = null;
        bufferedReader = null;
        bufferedReader2 = null;
        BufferedReader bufferedReader3 = null;
        try {
            httpURLConnectionM14827e = m14827e();
            if (httpURLConnectionM14827e == null) {
                if (httpURLConnectionM14827e != null) {
                    try {
                        httpURLConnectionM14827e.disconnect();
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            try {
                httpURLConnectionM14827e.connect();
                outputStream = httpURLConnectionM14827e.getOutputStream();
                try {
                    outputStream.write(m14822a(m14817a(file).toString().getBytes()));
                    outputStream.write(m14822a(("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"file\"; filename=\"c.txt\"\r\n\r\n").getBytes()));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = dataInputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i11);
                    }
                    outputStream.write(m14822a(byteArrayOutputStream.toByteArray()));
                    dataInputStream.close();
                    byteArrayOutputStream.close();
                    outputStream.write(m14822a("\r\n--bd_map_sdk_cc--\r\n".getBytes()));
                    outputStream.flush();
                    if (httpURLConnectionM14827e.getResponseCode() == 200) {
                        inputStream = httpURLConnectionM14827e.getInputStream();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                            try {
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        int i12 = bufferedReader.read();
                                        if (i12 == -1) {
                                            break;
                                        }
                                        stringBuffer.append((char) i12);
                                    }
                                    try {
                                        JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                                        if (jSONObject.has("status") && jSONObject.getInt("status") == 0 && file.exists()) {
                                            file.delete();
                                        }
                                    } catch (Exception unused2) {
                                    }
                                    inputStream2 = inputStream;
                                } catch (Exception unused3) {
                                    bufferedReader3 = bufferedReader;
                                    if (outputStream != null) {
                                        try {
                                            outputStream.close();
                                        } catch (Exception unused4) {
                                        }
                                    }
                                    if (inputStream != null && bufferedReader3 != null) {
                                        try {
                                            inputStream.close();
                                            bufferedReader3.close();
                                        } catch (Exception unused5) {
                                        }
                                    }
                                    if (httpURLConnectionM14827e != null) {
                                        try {
                                            httpURLConnectionM14827e.disconnect();
                                        } catch (Exception unused6) {
                                        }
                                    }
                                    return false;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader2 = bufferedReader;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (Exception unused7) {
                                    }
                                }
                                if (inputStream != null && bufferedReader2 != null) {
                                    try {
                                        inputStream.close();
                                        bufferedReader2.close();
                                    } catch (Exception unused8) {
                                    }
                                }
                                if (httpURLConnectionM14827e != null) {
                                    throw th;
                                }
                                try {
                                    httpURLConnectionM14827e.disconnect();
                                    throw th;
                                } catch (Exception unused9) {
                                    throw th;
                                }
                            }
                        } catch (Exception unused10) {
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        bufferedReader = null;
                    }
                    try {
                        outputStream.close();
                    } catch (Exception unused11) {
                    }
                    if (inputStream2 != null && bufferedReader != null) {
                        try {
                            inputStream2.close();
                            bufferedReader.close();
                        } catch (Exception unused12) {
                        }
                    }
                    try {
                        httpURLConnectionM14827e.disconnect();
                    } catch (Exception unused13) {
                    }
                    return true;
                } catch (Exception unused14) {
                    inputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                }
            } catch (Exception unused15) {
                outputStream = null;
                inputStream = outputStream;
                if (outputStream != null) {
                }
                if (inputStream != null) {
                    inputStream.close();
                    bufferedReader3.close();
                }
                if (httpURLConnectionM14827e != null) {
                }
                return false;
            } catch (Throwable th5) {
                th = th5;
                outputStream = null;
                inputStream = outputStream;
                if (outputStream != null) {
                }
                if (inputStream != null) {
                    inputStream.close();
                    bufferedReader2.close();
                }
                if (httpURLConnectionM14827e != null) {
                }
            }
        } catch (Exception unused16) {
            httpURLConnectionM14827e = null;
            outputStream = null;
        } catch (Throwable th6) {
            th = th6;
            httpURLConnectionM14827e = null;
            outputStream = null;
        }
    }

    /* renamed from: d */
    private void m14826d() {
        File filesDir;
        Context context = this.f13868d;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return;
        }
        String path = filesDir.getPath();
        if (path.isEmpty()) {
            return;
        }
        String str = path + File.separator + CrashHianalyticsData.EVENT_ID_CRASH;
        File file = new File(str);
        if (file.exists()) {
            f13865a = str;
        } else if (file.mkdir()) {
            f13865a = str;
        } else {
            f13865a = path;
        }
    }

    /* renamed from: e */
    private HttpURLConnection m14827e() throws ProtocolException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL("https://api.map.baidu.com/lbs_sdkcc/report").openConnection());
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Connection", "keep-alive");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=bd_map_sdk_cc");
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.setConnectTimeout(10000);
            return httpURLConnection;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    private void m14828f() {
        String str;
        String str2 = f13865a;
        if (str2 == null || str2.isEmpty() || (str = f13866b) == null || str.isEmpty()) {
            return;
        }
        String str3 = f13865a + File.separator + f13866b;
        C4969a.m14812a().m14814a(str3);
        JNIHandler.registerNativeHandler(str3);
    }

    /* renamed from: g */
    private void m14829g() {
        if (NetworkUtil.isNetworkAvailable(this.f13868d)) {
            new Thread(new a()).start();
        }
    }

    /* renamed from: c */
    public static C4970b m14825c() {
        return b.f13870a;
    }

    /* renamed from: a */
    public void m14830a(Context context) {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            f13867c = strArr[0];
        }
        this.f13868d = context;
        String strM15218g = C5021f.m15218g();
        if (strM15218g.isEmpty()) {
            return;
        }
        if (strM15218g.contains("_")) {
            strM15218g = strM15218g.replaceAll("_", "");
        }
        f13866b = strM15218g + "_" + C5021f.m15225n() + "_";
        m14826d();
        m14828f();
        m14829g();
    }

    /* renamed from: a */
    public void m14831a(String str, String str2) {
        JNIHandler.addLog(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m14820a(File[] fileArr) {
        int length = fileArr.length;
        for (int i11 = 0; i11 < length - 10; i11++) {
            int i12 = i11 + 10;
            File file = fileArr[i12];
            if (file != null && file.exists()) {
                fileArr[i12].delete();
            }
        }
    }

    /* renamed from: a */
    private StringBuilder m14817a(File file) {
        String[] strArrSplit = file.getName().substring(0, file.getName().length() - 4).split("_");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--bd_map_sdk_cc");
        sb2.append("\r\n");
        sb2.append("Content-Disposition: form-data; name=\"phoneinfo\"\r\n");
        sb2.append("\r\n");
        sb2.append(URLDecoder.decode(SyncSysInfo.getPhoneInfo() + "&abi=" + f13867c));
        sb2.append("\r\n");
        sb2.append("--bd_map_sdk_cc");
        sb2.append("\r\n");
        String str = strArrSplit[0];
        if (str != null && !str.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"packname\"\r\n");
            sb2.append("\r\n");
            sb2.append(strArrSplit[0]);
            sb2.append("\r\n");
            sb2.append("--bd_map_sdk_cc");
            sb2.append("\r\n");
        }
        String str2 = strArrSplit[1];
        if (str2 != null && !str2.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"version\"\r\n");
            sb2.append("\r\n");
            sb2.append(strArrSplit[1]);
            sb2.append("\r\n");
            sb2.append("--bd_map_sdk_cc");
            sb2.append("\r\n");
        }
        String str3 = strArrSplit[2];
        if (str3 != null && !str3.isEmpty()) {
            sb2.append("Content-Disposition: form-data; name=\"timestamp\"\r\n");
            sb2.append("\r\n");
            sb2.append(strArrSplit[2]);
            sb2.append("\r\n");
            sb2.append("--bd_map_sdk_cc");
            sb2.append("\r\n");
        }
        sb2.append("Content-Disposition: form-data; name=\"os\"\r\n");
        sb2.append("\r\n");
        sb2.append("android");
        sb2.append("\r\n");
        sb2.append("--bd_map_sdk_cc");
        sb2.append("\r\n");
        return sb2;
    }

    /* renamed from: a */
    private byte[] m14822a(byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        m14819a(byteArrayInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byteArrayInputStream.close();
        return byteArray;
    }

    /* renamed from: a */
    private void m14819a(InputStream inputStream, OutputStream outputStream) throws Exception {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inputStream.read(bArr, 0, 1024);
            if (i11 != -1) {
                gZIPOutputStream.write(bArr, 0, i11);
            } else {
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                try {
                    outputStream.close();
                    inputStream.close();
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }
}
