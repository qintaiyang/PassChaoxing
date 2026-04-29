package xcrash;

import android.annotation.SuppressLint;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"StaticFieldLeak"})
/* renamed from: xcrash.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41375i implements Thread.UncaughtExceptionHandler {

    /* renamed from: r */
    public static final C41375i f150464r = new C41375i();

    /* renamed from: b */
    public int f150466b;

    /* renamed from: c */
    public String f150467c;

    /* renamed from: d */
    public String f150468d;

    /* renamed from: e */
    public String f150469e;

    /* renamed from: f */
    public boolean f150470f;

    /* renamed from: g */
    public String f150471g;

    /* renamed from: h */
    public int f150472h;

    /* renamed from: i */
    public int f150473i;

    /* renamed from: j */
    public int f150474j;

    /* renamed from: k */
    public boolean f150475k;

    /* renamed from: l */
    public boolean f150476l;

    /* renamed from: m */
    public boolean f150477m;

    /* renamed from: n */
    public int f150478n;

    /* renamed from: o */
    public String[] f150479o;

    /* renamed from: p */
    public InterfaceC41372f f150480p;

    /* renamed from: a */
    public final Date f150465a = new Date();

    /* renamed from: q */
    public Thread.UncaughtExceptionHandler f150481q = null;

    /* renamed from: g */
    public void m167526g(int i11, String str, String str2, String str3, String str4, boolean z11, int i12, int i13, int i14, boolean z12, boolean z13, boolean z14, int i15, String[] strArr, InterfaceC41372f interfaceC41372f) {
        this.f150466b = i11;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        this.f150467c = str;
        this.f150468d = str2;
        this.f150469e = str3;
        this.f150470f = z11;
        this.f150471g = str4;
        this.f150472h = i12;
        this.f150473i = i13;
        this.f150474j = i14;
        this.f150475k = z12;
        this.f150476l = z13;
        this.f150477m = z14;
        this.f150478n = i15;
        this.f150479o = strArr;
        this.f150480p = interfaceC41372f;
        this.f150481q = Thread.getDefaultUncaughtExceptionHandler();
        try {
            Thread.setDefaultUncaughtExceptionHandler(this);
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler setDefaultUncaughtExceptionHandler failed", e11);
        }
    }

    /* renamed from: c */
    public static C41375i m167520c() {
        return f150464r;
    }

    /* renamed from: a */
    public final String m167521a(String str) {
        ArrayList arrayList = new ArrayList();
        if (!str.contains("UnsatisfiedLinkError")) {
            return "";
        }
        String strM167523d = null;
        for (String str2 : str.split("\"")) {
            if (!str2.isEmpty() && str2.endsWith(".so")) {
                arrayList.add(str2);
                String strSubstring = str2.substring(str2.lastIndexOf(47) + 1);
                arrayList.add(C41379m.f150522f + "/" + strSubstring);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("/vendor/lib/");
                sb2.append(strSubstring);
                arrayList.add(sb2.toString());
                arrayList.add("/vendor/lib64/" + strSubstring);
                arrayList.add("/system/lib/" + strSubstring);
                arrayList.add("/system/lib64/" + strSubstring);
                strM167523d = m167523d(arrayList);
            }
        }
        return "build id:\n" + strM167523d + "\n";
    }

    /* renamed from: b */
    public final String m167522b(Date date, Thread thread, Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        return C41377k.m167553i(this.f150465a, date, "java", this.f150468d, this.f150469e) + "pid: " + this.f150466b + ", tid: " + Process.myTid() + ", name: " + thread.getName() + "  >>> " + this.f150467c + " <<<\n\njava stacktrace:\n" + string + "\n" + m167521a(string);
    }

    /* renamed from: d */
    public final String m167523d(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                String strM167552h = C41377k.m167552h(file);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C41377k.f150490g, Locale.US);
                Date date = new Date(file.lastModified());
                sb2.append("    ");
                sb2.append(str);
                sb2.append("(BuildId: unknown. FileSize: ");
                sb2.append(file.length());
                sb2.append(". LastModified: ");
                sb2.append(simpleDateFormat.format(date));
                sb2.append(". MD5: ");
                sb2.append(strM167552h);
                sb2.append(")\n");
            } else {
                sb2.append("    ");
                sb2.append(str);
                sb2.append(" (Not found)\n");
            }
        }
        return sb2.toString();
    }

    /* renamed from: e */
    public final String m167524e(Thread thread) {
        ArrayList<Pattern> arrayList;
        if (this.f150479o != null) {
            arrayList = new ArrayList<>();
            for (String str : this.f150479o) {
                try {
                    arrayList.add(Pattern.compile(str));
                } catch (Exception e11) {
                    C41379m.m167577d().mo167501w("xcrash", "JavaCrashHandler pattern compile failed", e11);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb2 = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!key.getName().equals(thread.getName()) && (arrayList == null || m167527h(arrayList, key.getName()))) {
                i12++;
                int i14 = this.f150478n;
                if (i14 <= 0 || i11 < i14) {
                    sb2.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                    sb2.append("pid: ");
                    sb2.append(this.f150466b);
                    sb2.append(", tid: ");
                    sb2.append(key.getId());
                    sb2.append(", name: ");
                    sb2.append(key.getName());
                    sb2.append("  >>> ");
                    sb2.append(this.f150467c);
                    sb2.append(" <<<\n");
                    sb2.append("\n");
                    sb2.append("java stacktrace:\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb2.append("    at ");
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    sb2.append("\n");
                    i11++;
                } else {
                    i13++;
                }
            }
        }
        if (allStackTraces.size() > 1) {
            if (i11 == 0) {
                sb2.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }
            sb2.append("total JVM threads (exclude the crashed thread): ");
            sb2.append(allStackTraces.size() - 1);
            sb2.append("\n");
            if (arrayList != null) {
                sb2.append("JVM threads matched whitelist: ");
                sb2.append(i12);
                sb2.append("\n");
            }
            if (this.f150478n > 0) {
                sb2.append("JVM threads ignored by max count limit: ");
                sb2.append(i13);
                sb2.append("\n");
            }
            sb2.append("dumped JVM threads:");
            sb2.append(i11);
            sb2.append("\n");
            sb2.append("+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++\n");
        }
        return sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[Catch: all -> 0x008c, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:21:0x0093, B:23:0x0097, B:25:0x009b, B:31:0x00b3, B:33:0x00b7, B:34:0x00c2, B:36:0x00c6, B:37:0x00d1, B:41:0x00f8, B:43:0x0110, B:30:0x00a4), top: B:69:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7 A[Catch: all -> 0x008c, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:21:0x0093, B:23:0x0097, B:25:0x009b, B:31:0x00b3, B:33:0x00b7, B:34:0x00c2, B:36:0x00c6, B:37:0x00d1, B:41:0x00f8, B:43:0x0110, B:30:0x00a4), top: B:69:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6 A[Catch: all -> 0x008c, Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:21:0x0093, B:23:0x0097, B:25:0x009b, B:31:0x00b3, B:33:0x00b7, B:34:0x00c2, B:36:0x00c6, B:37:0x00d1, B:41:0x00f8, B:43:0x0110, B:30:0x00a4), top: B:69:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110 A[Catch: all -> 0x008c, Exception -> 0x00a0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00a0, blocks: (B:21:0x0093, B:23:0x0097, B:25:0x009b, B:31:0x00b3, B:33:0x00b7, B:34:0x00c2, B:36:0x00c6, B:37:0x00d1, B:41:0x00f8, B:43:0x0110, B:30:0x00a4), top: B:69:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m167525f(Thread thread, Throwable th2) throws Throwable {
        File fileM167509g;
        String strM167522b;
        RandomAccessFile randomAccessFile;
        int i11;
        InterfaceC41372f interfaceC41372f;
        Date date = new Date();
        NativeHandler.m167465a().m167468d();
        C41368b.m167486c().m167491g();
        RandomAccessFile randomAccessFile2 = null;
        String absolutePath = null;
        try {
            fileM167509g = C41371e.m167506l().m167509g(String.format(Locale.US, "%s/%s_%020d_%s__%s%s", this.f150471g, C41377k.f150494k, Long.valueOf(this.f150465a.getTime() * 1000), this.f150469e, this.f150467c, C41377k.f150495l));
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler createLogFile failed", e11);
            fileM167509g = null;
        }
        try {
            strM167522b = m167522b(date, thread, th2);
        } catch (Exception e12) {
            C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler getEmergency failed", e12);
            strM167522b = null;
        }
        if (fileM167509g != null) {
            try {
                randomAccessFile = new RandomAccessFile(fileM167509g, "rws");
                if (strM167522b != null) {
                    try {
                        try {
                            randomAccessFile.write(strM167522b.getBytes("UTF-8"));
                            try {
                                i11 = this.f150474j;
                                if (i11 <= 0 || this.f150472h > 0 || this.f150473i > 0) {
                                    randomAccessFile.write(C41377k.m167554j(i11, this.f150472h, this.f150473i).getBytes("UTF-8"));
                                }
                                if (this.f150475k) {
                                    randomAccessFile.write(C41377k.m167549e().getBytes("UTF-8"));
                                }
                                if (this.f150476l) {
                                    randomAccessFile.write(C41377k.m167558n().getBytes("UTF-8"));
                                }
                                randomAccessFile.write(C41377k.m167556l().getBytes("UTF-8"));
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("foreground:\n");
                                sb2.append(!C41367a.m167481d().m167484f() ? "yes" : "no");
                                sb2.append("\n\n");
                                randomAccessFile.write(sb2.toString().getBytes("UTF-8"));
                                if (this.f150477m) {
                                    randomAccessFile.write(m167524e(thread).getBytes("UTF-8"));
                                }
                                try {
                                    randomAccessFile.close();
                                } catch (Exception unused) {
                                }
                                strM167522b = null;
                            } catch (Exception e13) {
                                e = e13;
                                strM167522b = null;
                                C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler write log file failed", e);
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                interfaceC41372f = this.f150480p;
                                if (interfaceC41372f != null) {
                                }
                            }
                        } catch (Exception e14) {
                            e = e14;
                            C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler write log file failed", e);
                            if (randomAccessFile != null) {
                            }
                            interfaceC41372f = this.f150480p;
                            if (interfaceC41372f != null) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        randomAccessFile2 = randomAccessFile;
                        if (randomAccessFile2 != null) {
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } else {
                    i11 = this.f150474j;
                    if (i11 <= 0) {
                        randomAccessFile.write(C41377k.m167554j(i11, this.f150472h, this.f150473i).getBytes("UTF-8"));
                        if (this.f150475k) {
                        }
                        if (this.f150476l) {
                        }
                        randomAccessFile.write(C41377k.m167556l().getBytes("UTF-8"));
                        StringBuilder sb22 = new StringBuilder();
                        sb22.append("foreground:\n");
                        sb22.append(!C41367a.m167481d().m167484f() ? "yes" : "no");
                        sb22.append("\n\n");
                        randomAccessFile.write(sb22.toString().getBytes("UTF-8"));
                        if (this.f150477m) {
                        }
                        randomAccessFile.close();
                        strM167522b = null;
                    }
                }
            } catch (Exception e15) {
                e = e15;
                randomAccessFile = null;
            } catch (Throwable th4) {
                th = th4;
                if (randomAccessFile2 != null) {
                }
                throw th;
            }
        }
        interfaceC41372f = this.f150480p;
        if (interfaceC41372f != null) {
            if (fileM167509g != null) {
                try {
                    absolutePath = fileM167509g.getAbsolutePath();
                } catch (Exception unused4) {
                    return;
                }
            }
            interfaceC41372f.onCrash(absolutePath, strM167522b);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) throws Throwable {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f150481q;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            m167525f(thread, th2);
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "JavaCrashHandler handleException failed", e11);
        }
        if (!this.f150470f) {
            C41367a.m167481d().m167482c();
            Process.killProcess(this.f150466b);
            System.exit(10);
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f150481q;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th2);
            }
        }
    }

    /* renamed from: h */
    public final boolean m167527h(ArrayList<Pattern> arrayList, String str) {
        Iterator<Pattern> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }
}
