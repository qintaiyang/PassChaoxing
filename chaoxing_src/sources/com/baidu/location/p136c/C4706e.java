package com.baidu.location.p136c;

import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.ServiceC4716f;
import com.baidu.location.p135b.C4673b;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p142g.ServiceC4792a;
import com.baidu.location.p143h.C4793a;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4801d;
import com.baidu.location.p143h.C4802e;
import com.baidu.location.p143h.C4806i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.lang.Thread;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import org.apache.http.HttpHeaders;

@NBSInstrumented
/* renamed from: com.baidu.location.c.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4706e implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    private static C4706e f11201a;

    /* renamed from: b */
    private int f11202b = 0;

    /* renamed from: a */
    public static C4706e m13265a() {
        if (f11201a == null) {
            f11201a = new C4706e();
        }
        return f11201a;
    }

    /* renamed from: a */
    private String m13266a(Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.close();
        return stringWriter.toString();
    }

    /* renamed from: b */
    public void m13269b() {
        String str;
        try {
            File file = new File((Environment.getExternalStorageDirectory().getPath() + "/traces") + "/error_fs2.dat");
            if (file.exists()) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                randomAccessFile.seek(280L);
                if (1326 == randomAccessFile.readInt()) {
                    randomAccessFile.seek(308L);
                    int i11 = randomAccessFile.readInt();
                    String str2 = null;
                    if (i11 <= 0 || i11 >= 2048) {
                        str = null;
                    } else {
                        byte[] bArr = new byte[i11];
                        randomAccessFile.read(bArr, 0, i11);
                        str = new String(bArr, 0, i11);
                    }
                    randomAccessFile.seek(600L);
                    int i12 = randomAccessFile.readInt();
                    if (i12 > 0 && i12 < 2048) {
                        byte[] bArr2 = new byte[i12];
                        randomAccessFile.read(bArr2, 0, i12);
                        str2 = new String(bArr2, 0, i12);
                    }
                    if (m13268a(str, str2)) {
                        randomAccessFile.seek(280L);
                        randomAccessFile.writeInt(12346);
                    }
                }
                randomAccessFile.close();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void uncaughtException(Thread thread, Throwable th2) throws IOException {
        String strM13266a;
        String str;
        String strEncode;
        boolean z11 = true;
        int i11 = this.f11202b + 1;
        this.f11202b = i11;
        if (i11 <= 2) {
            if (System.currentTimeMillis() - ServiceC4792a.m13808b() < 10000 && 9.571f > ServiceC4716f.getFrameVersion()) {
                if (System.currentTimeMillis() - C4802e.m13845a().m13848b() < 40000) {
                    File file = new File(C4806i.m13899g() + File.separator + ServiceC4716f.getJarFileName());
                    if (file.exists()) {
                        file.delete();
                    }
                } else {
                    C4802e.m13845a().m13847a(System.currentTimeMillis());
                }
            }
            boolean z12 = false;
            File file2 = null;
            try {
                strM13266a = m13266a(th2);
            } catch (Exception unused) {
                strM13266a = null;
            }
            if (strM13266a != null) {
                try {
                    if (!strM13266a.contains("com.baidu.location")) {
                        z11 = false;
                    }
                    String str2 = C4797b.m13822a().m13824a(false) + C4673b.m12860a().m12878d();
                    strEncode = str2 != null ? Jni.encode(str2) : null;
                    z12 = z11;
                    str = strM13266a;
                } catch (Exception unused2) {
                    str = strM13266a;
                    strEncode = null;
                    if (z12) {
                    }
                    Process.killProcess(Process.myPid());
                }
                if (z12) {
                    try {
                        String str3 = Environment.getExternalStorageDirectory().getPath() + "/traces";
                        File file3 = new File(str3 + "/error_fs2.dat");
                        if (file3.exists()) {
                            RandomAccessFile randomAccessFile = new RandomAccessFile(file3, "rw");
                            randomAccessFile.seek(300L);
                            if (System.currentTimeMillis() - randomAccessFile.readLong() > 86400000) {
                                m13267a(file3, strEncode, str);
                            }
                            randomAccessFile.close();
                        } else {
                            File file4 = new File(str3);
                            if (!file4.exists()) {
                                file4.mkdirs();
                            }
                            if (file3.createNewFile()) {
                                file2 = file3;
                            }
                            m13267a(file2, strEncode, str);
                        }
                    } catch (Exception unused3) {
                    }
                }
            }
        }
        Process.killProcess(Process.myPid());
    }

    private C4706e() {
    }

    /* renamed from: a */
    private void m13267a(File file, String str, String str2) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            randomAccessFile.seek(280L);
            randomAccessFile.writeInt(12346);
            randomAccessFile.seek(300L);
            randomAccessFile.writeLong(System.currentTimeMillis());
            byte[] bytes = str.getBytes();
            randomAccessFile.writeInt(bytes.length);
            randomAccessFile.write(bytes, 0, bytes.length);
            randomAccessFile.seek(600L);
            byte[] bytes2 = str2.getBytes();
            randomAccessFile.writeInt(bytes2.length);
            randomAccessFile.write(bytes2, 0, bytes2.length);
            if (!m13268a(str, str2)) {
                randomAccessFile.seek(280L);
                randomAccessFile.writeInt(1326);
            }
            randomAccessFile.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private boolean m13268a(String str, String str2) throws IOException {
        HttpsURLConnection httpsURLConnection;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !C4768f.m13694a().m13741m()) {
            return false;
        }
        try {
            URL url = new URL(C4801d.f11731a);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("e0");
            stringBuffer.append("=");
            stringBuffer.append(str);
            stringBuffer.append("&");
            stringBuffer.append("e1");
            stringBuffer.append("=");
            stringBuffer.append(str2);
            stringBuffer.append("&");
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            httpsURLConnection = (HttpsURLConnection) NBSInstrumentation.openConnection(url.openConnection());
            httpsURLConnection.setRequestMethod("POST");
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setDoOutput(true);
            httpsURLConnection.setUseCaches(false);
            httpsURLConnection.setConnectTimeout(C4793a.f11658a);
            httpsURLConnection.setReadTimeout(C4793a.f11658a);
            httpsURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
            httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "UTF-8");
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            outputStream.write(stringBuffer.toString().getBytes());
            outputStream.flush();
            outputStream.close();
        } catch (Exception unused) {
        }
        return httpsURLConnection.getResponseCode() == 200;
    }
}
