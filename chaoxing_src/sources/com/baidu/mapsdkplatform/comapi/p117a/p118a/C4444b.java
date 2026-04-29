package com.baidu.mapsdkplatform.comapi.p117a.p118a;

import android.content.Context;
import android.os.Build;
import anet.channel.request.Request;
import anet.channel.util.HttpConstant;
import com.alibaba.android.arouter.utils.C3208a;
import com.baidu.mapapi.NetworkUtil;
import com.baidu.mapsdkplatform.comapi.util.C4494e;
import com.baidu.mapsdkplatform.comapi.util.C4495f;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.util.JNIHandler;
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
public class C4444b {

    /* renamed from: a */
    private static String f12138a = "";

    /* renamed from: b */
    private static String f12139b = "";

    /* renamed from: c */
    private static String f12140c = "";

    /* renamed from: d */
    private Context f12141d;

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
            if (C4494e.m11916b().m11917a() == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File file = new File(C4444b.f12138a);
            if (!file.exists()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                try {
                    Arrays.sort(fileArrListFiles, new C4445c());
                } catch (Exception unused) {
                }
                int length = fileArrListFiles.length;
                if (length > 10) {
                    length = 10;
                }
                for (int i9 = 0; i9 < length; i9++) {
                    File file2 = fileArrListFiles[i9];
                    if (!file2.isDirectory() && file2.exists() && file2.isFile() && file2.getName().contains(C4444b.f12139b)) {
                        if (file2.getName().endsWith(".txt")) {
                            C4444b.this.m11543b(file2);
                        } else if (file2.getName().endsWith(C3208a.f5660b) && file2.exists()) {
                            C4444b.this.m11543b(file2);
                        }
                    }
                }
                if (fileArrListFiles.length > 10) {
                    C4444b.this.m11539a(fileArrListFiles);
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
        private static final C4444b f12143a = new C4444b();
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
    public synchronized boolean m11543b(File file) {
        HttpURLConnection httpURLConnectionM11546e;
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
            httpURLConnectionM11546e = m11546e();
            if (httpURLConnectionM11546e == null) {
                if (httpURLConnectionM11546e != null) {
                    try {
                        httpURLConnectionM11546e.disconnect();
                    } catch (Exception unused) {
                    }
                }
                return false;
            }
            try {
                httpURLConnectionM11546e.connect();
                outputStream = httpURLConnectionM11546e.getOutputStream();
                try {
                    outputStream.write(m11541a(m11536a(file).toString().getBytes()));
                    outputStream.write(m11541a(("--bd_map_sdk_cc\r\nContent-Disposition: form-data; name=\"file\"; filename=\"c.txt\"\r\n\r\n").getBytes()));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) file.length());
                    DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i9 = dataInputStream.read(bArr);
                        if (i9 == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i9);
                    }
                    outputStream.write(m11541a(byteArrayOutputStream.toByteArray()));
                    dataInputStream.close();
                    byteArrayOutputStream.close();
                    outputStream.write(m11541a("\r\n--bd_map_sdk_cc--\r\n".getBytes()));
                    outputStream.flush();
                    if (httpURLConnectionM11546e.getResponseCode() == 200) {
                        inputStream = httpURLConnectionM11546e.getInputStream();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                            try {
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        int i10 = bufferedReader.read();
                                        if (i10 == -1) {
                                            break;
                                        }
                                        stringBuffer.append((char) i10);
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
                                    if (httpURLConnectionM11546e != null) {
                                        try {
                                            httpURLConnectionM11546e.disconnect();
                                        } catch (Exception unused6) {
                                        }
                                    }
                                    return false;
                                }
                            } catch (Throwable th) {
                                th = th;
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
                                if (httpURLConnectionM11546e != null) {
                                    throw th;
                                }
                                try {
                                    httpURLConnectionM11546e.disconnect();
                                    throw th;
                                } catch (Exception unused9) {
                                    throw th;
                                }
                            }
                        } catch (Exception unused10) {
                        } catch (Throwable th2) {
                            th = th2;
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
                        httpURLConnectionM11546e.disconnect();
                    } catch (Exception unused13) {
                    }
                    return true;
                } catch (Exception unused14) {
                    inputStream = null;
                } catch (Throwable th3) {
                    th = th3;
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
                if (httpURLConnectionM11546e != null) {
                }
                return false;
            } catch (Throwable th4) {
                th = th4;
                outputStream = null;
                inputStream = outputStream;
                if (outputStream != null) {
                }
                if (inputStream != null) {
                    inputStream.close();
                    bufferedReader2.close();
                }
                if (httpURLConnectionM11546e != null) {
                }
            }
        } catch (Exception unused16) {
            httpURLConnectionM11546e = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            httpURLConnectionM11546e = null;
            outputStream = null;
        }
    }

    /* renamed from: d */
    private void m11545d() {
        File filesDir;
        Context context = this.f12141d;
        if (context == null || (filesDir = context.getFilesDir()) == null) {
            return;
        }
        String path = filesDir.getPath();
        if (path.isEmpty()) {
            return;
        }
        String str = path + File.separator + "crash";
        File file = new File(str);
        if (file.exists()) {
            f12138a = str;
        } else if (file.mkdir()) {
            f12138a = str;
        } else {
            f12138a = path;
        }
    }

    /* renamed from: e */
    private HttpURLConnection m11546e() throws ProtocolException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(new URL("https://api.map.baidu.com/lbs_sdkcc/report").openConnection());
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod(Request.Method.POST);
            httpURLConnection.setRequestProperty("Connection", "keep-alive");
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=bd_map_sdk_cc");
            httpURLConnection.setRequestProperty(HttpConstant.CACHE_CONTROL, "no-cache");
            httpURLConnection.setRequestProperty(HttpConstant.CONTENT_ENCODING, HttpConstant.GZIP);
            httpURLConnection.setConnectTimeout(10000);
            return httpURLConnection;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    private void m11547f() {
        String str;
        String str2 = f12138a;
        if (str2 == null || str2.isEmpty() || (str = f12139b) == null || str.isEmpty()) {
            return;
        }
        String str3 = f12138a + File.separator + f12139b;
        C4443a.m11531a().m11533a(str3);
        JNIHandler.registerNativeHandler(str3);
    }

    /* renamed from: g */
    private void m11548g() {
        if (NetworkUtil.isNetworkAvailable(this.f12141d)) {
            new Thread(new a()).start();
        }
    }

    /* renamed from: c */
    public static C4444b m11544c() {
        return b.f12143a;
    }

    /* renamed from: a */
    public void m11549a(Context context) {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            f12140c = strArr[0];
        }
        this.f12141d = context;
        String strM11937g = C4495f.m11937g();
        if (strM11937g.isEmpty()) {
            return;
        }
        if (strM11937g.contains("_")) {
            strM11937g = strM11937g.replaceAll("_", "");
        }
        f12139b = strM11937g + "_" + C4495f.m11944n() + "_";
        m11545d();
        m11547f();
        m11548g();
    }

    /* renamed from: a */
    public void m11550a(String str, String str2) {
        JNIHandler.addLog(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11539a(File[] fileArr) {
        int length = fileArr.length;
        for (int i9 = 0; i9 < length - 10; i9++) {
            int i10 = i9 + 10;
            File file = fileArr[i10];
            if (file != null && file.exists()) {
                fileArr[i10].delete();
            }
        }
    }

    /* renamed from: a */
    private StringBuilder m11536a(File file) {
        String[] strArrSplit = file.getName().substring(0, file.getName().length() - 4).split("_");
        StringBuilder sb = new StringBuilder();
        sb.append("--bd_map_sdk_cc");
        sb.append("\r\n");
        sb.append("Content-Disposition: form-data; name=\"phoneinfo\"\r\n");
        sb.append("\r\n");
        sb.append(URLDecoder.decode(SyncSysInfo.getPhoneInfo() + "&abi=" + f12140c));
        sb.append("\r\n");
        sb.append("--bd_map_sdk_cc");
        sb.append("\r\n");
        String str = strArrSplit[0];
        if (str != null && !str.isEmpty()) {
            sb.append("Content-Disposition: form-data; name=\"packname\"\r\n");
            sb.append("\r\n");
            sb.append(strArrSplit[0]);
            sb.append("\r\n");
            sb.append("--bd_map_sdk_cc");
            sb.append("\r\n");
        }
        String str2 = strArrSplit[1];
        if (str2 != null && !str2.isEmpty()) {
            sb.append("Content-Disposition: form-data; name=\"version\"\r\n");
            sb.append("\r\n");
            sb.append(strArrSplit[1]);
            sb.append("\r\n");
            sb.append("--bd_map_sdk_cc");
            sb.append("\r\n");
        }
        String str3 = strArrSplit[2];
        if (str3 != null && !str3.isEmpty()) {
            sb.append("Content-Disposition: form-data; name=\"timestamp\"\r\n");
            sb.append("\r\n");
            sb.append(strArrSplit[2]);
            sb.append("\r\n");
            sb.append("--bd_map_sdk_cc");
            sb.append("\r\n");
        }
        sb.append("Content-Disposition: form-data; name=\"os\"\r\n");
        sb.append("\r\n");
        sb.append("android");
        sb.append("\r\n");
        sb.append("--bd_map_sdk_cc");
        sb.append("\r\n");
        return sb;
    }

    /* renamed from: a */
    private byte[] m11541a(byte[] bArr) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        m11538a(byteArrayInputStream, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.flush();
        byteArrayOutputStream.close();
        byteArrayInputStream.close();
        return byteArray;
    }

    /* renamed from: a */
    private void m11538a(InputStream inputStream, OutputStream outputStream) throws Exception {
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        byte[] bArr = new byte[1024];
        while (true) {
            int i9 = inputStream.read(bArr, 0, 1024);
            if (i9 != -1) {
                gZIPOutputStream.write(bArr, 0, i9);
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
