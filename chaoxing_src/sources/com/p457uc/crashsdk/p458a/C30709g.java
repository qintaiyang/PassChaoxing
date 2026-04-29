package com.p457uc.crashsdk.p458a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.fanzhou.document.SpeechInfo;
import com.p457uc.crashsdk.C30711b;
import com.p457uc.crashsdk.C30716g;
import com.p457uc.crashsdk.JNIBridge;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30709g {

    /* renamed from: a */
    static final /* synthetic */ boolean f117438a = true;

    /* renamed from: b */
    private static Context f117439b;

    /* renamed from: c */
    private static String f117440c;

    /* renamed from: d */
    private static String f117441d;

    /* renamed from: e */
    private static String f117442e;

    /* renamed from: f */
    private static String f117443f;

    /* renamed from: g */
    private static String f117444g;

    /* renamed from: h */
    private static boolean f117445h;

    /* renamed from: i */
    private static final Object f117446i = new Object();

    /* renamed from: j */
    private static final char[] f117447j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static void m124596a(File file, File file2) throws Throwable {
        FileOutputStream fileOutputStream;
        byte[] bArr = new byte[524288];
        File parentFile = file2.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        if (file2.isDirectory()) {
            file2 = new File(file2, file.getName());
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    try {
                        int i11 = fileInputStream2.read(bArr);
                        if (i11 == -1) {
                            m124595a(fileInputStream2);
                            m124595a(fileOutputStream);
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStream2;
                        m124595a(fileInputStream);
                        m124595a(fileOutputStream);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* renamed from: b */
    public static void m124605b(File file) {
        m124600a(file, "");
    }

    /* renamed from: c */
    public static String m124610c(File file) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return "";
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[256];
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    String string = sb2.toString();
                    m124595a(fileInputStream);
                    return string;
                }
                sb2.append(new String(bArr, 0, i11));
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            try {
                m124598a(th, false);
                return "";
            } finally {
                m124595a(fileInputStream2);
            }
        }
    }

    /* renamed from: d */
    public static String m124612d(File file) {
        return m124589a(file, 64, true);
    }

    /* renamed from: e */
    public static byte[] m124615e(File file) {
        FileInputStream fileInputStream;
        if (!file.exists()) {
            return null;
        }
        try {
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream = new FileInputStream(file);
            try {
                fileInputStream.read(bArr);
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                try {
                    m124598a(th, false);
                    return null;
                } finally {
                    m124595a(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public static boolean m124599a(File file) {
        String[] list;
        if (file.isDirectory() && (list = file.list()) != null) {
            for (String str : list) {
                if (!m124599a(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    /* renamed from: b */
    public static boolean m124607b(String str) {
        return !m124602a(str);
    }

    /* renamed from: d */
    public static String m124611d() {
        String str = f117442e;
        return str != null ? str : "";
    }

    /* renamed from: f */
    public static boolean m124616f() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    /* renamed from: j */
    public static void m124620j() {
        C30708f.m124584a(0, new RunnableC30707e(800), 15000L);
    }

    /* renamed from: k */
    public static void m124621k() {
        if (C30711b.f117506d && f117445h) {
            JNIBridge.set(123, f117443f);
            JNIBridge.set(InterfaceC32369r.f125218l0, f117444g);
        }
    }

    /* renamed from: l */
    private static void m124622l() {
        String strTrim;
        int iIndexOf;
        int iIndexOf2;
        if (f117445h) {
            return;
        }
        synchronized (f117446i) {
            try {
                if (f117445h) {
                    return;
                }
                String strM124591a = m124591a(new String[]{"sh", "-c", "type su"});
                if (!m124602a(strM124591a) && (iIndexOf = (strTrim = strM124591a.trim()).indexOf(32)) > 0 && strTrim.contains("/su") && (iIndexOf2 = strTrim.indexOf(47, iIndexOf + 1)) > 0) {
                    String strSubstring = strTrim.substring(iIndexOf2);
                    f117443f = strSubstring;
                    String strM124591a2 = m124591a(new String[]{SpeechInfo.IS_LAST_SENTENCE, "-l", strSubstring});
                    if (!m124602a(strM124591a2)) {
                        f117444g = strM124591a2.trim();
                    }
                }
                f117445h = true;
                m124621k();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public static void m124606b(Throwable th2) {
        m124598a(th2, true);
    }

    /* renamed from: g */
    public static boolean m124617g() {
        int iIndexOf;
        String strM124619i = m124619i();
        if (!m124602a(strM124619i) && (iIndexOf = strM124619i.indexOf(" root ")) > 0) {
            String strSubstring = strM124619i.substring(0, iIndexOf);
            if (strSubstring.contains("x") || strSubstring.contains("s")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: h */
    public static String m124618h() {
        m124622l();
        if (m124602a(f117443f)) {
            return "";
        }
        return f117443f;
    }

    /* renamed from: i */
    public static String m124619i() {
        m124622l();
        if (m124602a(f117444g)) {
            return "";
        }
        return f117444g;
    }

    /* renamed from: b */
    public static String m124604b() {
        return f117440c;
    }

    /* renamed from: d */
    public static String m124613d(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        try {
            byte[] bytes = str.getBytes("utf-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
            for (byte b11 : bArrDigest) {
                char[] cArr = f117447j;
                char c11 = cArr[(b11 & InterfaceC3877j.a.f7822b0) >> 4];
                char c12 = cArr[b11 & 15];
                sb2.append(c11);
                sb2.append(c12);
            }
            return sb2.toString();
        } catch (Exception e11) {
            C30703a.m124546a("crashsdk", "getMD5: ", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m124589a(File file, int i11, boolean z11) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[i11];
                int i12 = fileInputStream.read(bArr);
                if (i12 > 0) {
                    return new String(bArr, 0, i12);
                }
            } catch (Throwable th2) {
                th = th2;
                if (z11) {
                    try {
                        m124598a(th, false);
                    } finally {
                        m124595a(fileInputStream);
                    }
                }
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        return null;
    }

    /* renamed from: e */
    public static boolean m124614e() {
        if (m124617g()) {
            return true;
        }
        return m124616f();
    }

    /* renamed from: c */
    public static long m124608c(String str) throws NumberFormatException {
        if (!m124602a(str)) {
            try {
                long j11 = Long.parseLong(str.trim());
                if (j11 < 0) {
                    return 0L;
                }
                return j11;
            } catch (NumberFormatException unused) {
            }
        }
        return 0L;
    }

    /* renamed from: c */
    public static String m124609c() {
        return f117441d;
    }

    /* renamed from: a */
    public static ArrayList<String> m124592a(File file, int i11) {
        BufferedReader bufferedReader;
        ArrayList<String> arrayList = new ArrayList<>();
        FileReader fileReader = null;
        try {
            FileReader fileReader2 = new FileReader(file);
            try {
                bufferedReader = new BufferedReader(fileReader2, 512);
                int i12 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        arrayList.add(line);
                        i12++;
                        if (i11 > 0 && i12 >= i11) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileReader = fileReader2;
                        try {
                            m124598a(th, false);
                            m124595a(fileReader);
                            m124595a(bufferedReader);
                            return arrayList;
                        } catch (Throwable th3) {
                            m124595a(fileReader);
                            m124595a(bufferedReader);
                            throw th3;
                        }
                    }
                }
                m124595a(fileReader2);
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
        }
        m124595a(bufferedReader);
        return arrayList;
    }

    /* renamed from: a */
    public static boolean m124601a(File file, byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                m124595a(fileOutputStream2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                try {
                    m124598a(th, false);
                    return false;
                } finally {
                    m124595a(fileOutputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static boolean m124600a(File file, String str) {
        FileWriter fileWriter = null;
        try {
            FileWriter fileWriter2 = new FileWriter(file);
            try {
                fileWriter2.write(str, 0, str.length());
                m124595a(fileWriter2);
                return true;
            } catch (Throwable th2) {
                th = th2;
                fileWriter = fileWriter2;
                try {
                    m124598a(th, false);
                    return false;
                } finally {
                    m124595a(fileWriter);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static void m124595a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th2) {
                m124598a(th2, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a A[PHI: r2
  0x002a: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0017, B:9:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m124590a(String str, String str2, boolean z11) throws Throwable {
        String str3 = null;
        if (new File(str).exists()) {
            String strM124551a = C30704b.m124551a(str);
            if (!m124602a(strM124551a)) {
                if (z11) {
                    strM124551a = strM124551a.trim();
                    if (strM124551a.toLowerCase().startsWith("http")) {
                        str3 = strM124551a;
                    }
                }
            }
        }
        return str3 == null ? str2 : str3;
    }

    /* renamed from: a */
    public static boolean m124602a(String str) {
        return str == null || str.trim().length() == 0;
    }

    /* renamed from: a */
    public static boolean m124603a(StringBuffer stringBuffer) {
        return stringBuffer == null || stringBuffer.length() == 0;
    }

    /* renamed from: a */
    public static void m124597a(Throwable th2) {
        m124598a(th2, false);
    }

    /* renamed from: a */
    private static void m124598a(Throwable th2, boolean z11) {
        if (!z11) {
            try {
                if (!C30716g.m124947P()) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        th2.printStackTrace();
    }

    /* renamed from: a */
    public static void m124594a(Context context) {
        if (f117439b != null) {
            C30703a.m124547b("mContext is existed");
        }
        f117439b = context;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        f117440c = applicationInfo.dataDir;
        f117441d = applicationInfo.sourceDir;
        try {
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(applicationInfo);
            if (obj == null || !(obj instanceof String)) {
                return;
            }
            f117442e = (String) obj;
        } catch (Throwable th2) {
            m124598a(th2, false);
        }
    }

    /* renamed from: a */
    public static Context m124588a() {
        return f117439b;
    }

    /* renamed from: a */
    public static void m124593a(int i11) {
        if (i11 != 800) {
            if (!f117438a) {
                throw new AssertionError();
            }
        } else {
            m124622l();
        }
    }

    /* renamed from: a */
    private static String m124591a(String[] strArr) {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        String strTrim = null;
        try {
            inputStreamReader = new InputStreamReader(Runtime.getRuntime().exec(strArr).getInputStream());
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 512);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    strTrim = sb2.toString().trim();
                    m124595a(bufferedReader);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        m124598a(th, false);
                        m124595a(bufferedReader);
                        m124595a(inputStreamReader);
                        return strTrim;
                    } catch (Throwable th3) {
                        m124595a(bufferedReader);
                        m124595a(inputStreamReader);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader = null;
            inputStreamReader = null;
        }
        m124595a(inputStreamReader);
        return strTrim;
    }
}
