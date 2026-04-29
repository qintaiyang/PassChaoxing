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
public class C7788i implements Thread.UncaughtExceptionHandler {

    /* renamed from: r */
    public static final C7788i f24111r = new C7788i();

    /* renamed from: b */
    public int f24113b;

    /* renamed from: c */
    public String f24114c;

    /* renamed from: d */
    public String f24115d;

    /* renamed from: e */
    public String f24116e;

    /* renamed from: f */
    public boolean f24117f;

    /* renamed from: g */
    public String f24118g;

    /* renamed from: h */
    public int f24119h;

    /* renamed from: i */
    public int f24120i;

    /* renamed from: j */
    public int f24121j;

    /* renamed from: k */
    public boolean f24122k;

    /* renamed from: l */
    public boolean f24123l;

    /* renamed from: m */
    public boolean f24124m;

    /* renamed from: n */
    public int f24125n;

    /* renamed from: o */
    public String[] f24126o;

    /* renamed from: p */
    public InterfaceC7785f f24127p;

    /* renamed from: a */
    public final Date f24112a = new Date();

    /* renamed from: q */
    public Thread.UncaughtExceptionHandler f24128q = null;

    /* renamed from: g */
    public void m25639g(int i9, String str, String str2, String str3, String str4, boolean z9, int i10, int i11, int i12, boolean z10, boolean z11, boolean z12, int i13, String[] strArr, InterfaceC7785f interfaceC7785f) {
        this.f24113b = i9;
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        this.f24114c = str;
        this.f24115d = str2;
        this.f24116e = str3;
        this.f24117f = z9;
        this.f24118g = str4;
        this.f24119h = i10;
        this.f24120i = i11;
        this.f24121j = i12;
        this.f24122k = z10;
        this.f24123l = z11;
        this.f24124m = z12;
        this.f24125n = i13;
        this.f24126o = strArr;
        this.f24127p = interfaceC7785f;
        this.f24128q = Thread.getDefaultUncaughtExceptionHandler();
        try {
            Thread.setDefaultUncaughtExceptionHandler(this);
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler setDefaultUncaughtExceptionHandler failed", e10);
        }
    }

    /* renamed from: c */
    public static C7788i m25633c() {
        return f24111r;
    }

    /* renamed from: a */
    public final String m25634a(String str) {
        ArrayList arrayList = new ArrayList();
        if (!str.contains("UnsatisfiedLinkError")) {
            return "";
        }
        String strM25636d = null;
        for (String str2 : str.split("\"")) {
            if (!str2.isEmpty() && str2.endsWith(".so")) {
                arrayList.add(str2);
                String strSubstring = str2.substring(str2.lastIndexOf(47) + 1);
                arrayList.add(C7792m.f24169f + "/" + strSubstring);
                StringBuilder sb = new StringBuilder();
                sb.append("/vendor/lib/");
                sb.append(strSubstring);
                arrayList.add(sb.toString());
                arrayList.add("/vendor/lib64/" + strSubstring);
                arrayList.add("/system/lib/" + strSubstring);
                arrayList.add("/system/lib64/" + strSubstring);
                strM25636d = m25636d(arrayList);
            }
        }
        return "build id:\n" + strM25636d + "\n";
    }

    /* renamed from: b */
    public final String m25635b(Date date, Thread thread, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        return C7790k.m25666i(this.f24112a, date, C7790k.f24138h, this.f24115d, this.f24116e) + "pid: " + this.f24113b + ", tid: " + Process.myTid() + ", name: " + thread.getName() + "  >>> " + this.f24114c + " <<<\n\njava stacktrace:\n" + string + "\n" + m25634a(string);
    }

    /* renamed from: d */
    public final String m25636d(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                String strM25665h = C7790k.m25665h(file);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C7790k.f24137g, Locale.US);
                Date date = new Date(file.lastModified());
                sb.append("    ");
                sb.append(str);
                sb.append("(BuildId: unknown. FileSize: ");
                sb.append(file.length());
                sb.append(". LastModified: ");
                sb.append(simpleDateFormat.format(date));
                sb.append(". MD5: ");
                sb.append(strM25665h);
                sb.append(")\n");
            } else {
                sb.append("    ");
                sb.append(str);
                sb.append(" (Not found)\n");
            }
        }
        return sb.toString();
    }

    /* renamed from: e */
    public final String m25637e(Thread thread) {
        ArrayList<Pattern> arrayList;
        if (this.f24126o != null) {
            arrayList = new ArrayList<>();
            for (String str : this.f24126o) {
                try {
                    arrayList.add(Pattern.compile(str));
                } catch (Exception e10) {
                    C7792m.m25690d().mo25614w("xcrash", "JavaCrashHandler pattern compile failed", e10);
                }
            }
        } else {
            arrayList = null;
        }
        StringBuilder sb = new StringBuilder();
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
            Thread key = entry.getKey();
            StackTraceElement[] value = entry.getValue();
            if (!key.getName().equals(thread.getName()) && (arrayList == null || m25640h(arrayList, key.getName()))) {
                i10++;
                int i12 = this.f24125n;
                if (i12 <= 0 || i9 < i12) {
                    sb.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
                    sb.append("pid: ");
                    sb.append(this.f24113b);
                    sb.append(", tid: ");
                    sb.append(key.getId());
                    sb.append(", name: ");
                    sb.append(key.getName());
                    sb.append("  >>> ");
                    sb.append(this.f24114c);
                    sb.append(" <<<\n");
                    sb.append("\n");
                    sb.append("java stacktrace:\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb.append("    at ");
                        sb.append(stackTraceElement.toString());
                        sb.append("\n");
                    }
                    sb.append("\n");
                    i9++;
                } else {
                    i11++;
                }
            }
        }
        if (allStackTraces.size() > 1) {
            if (i9 == 0) {
                sb.append("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n");
            }
            sb.append("total JVM threads (exclude the crashed thread): ");
            sb.append(allStackTraces.size() - 1);
            sb.append("\n");
            if (arrayList != null) {
                sb.append("JVM threads matched whitelist: ");
                sb.append(i10);
                sb.append("\n");
            }
            if (this.f24125n > 0) {
                sb.append("JVM threads ignored by max count limit: ");
                sb.append(i11);
                sb.append("\n");
            }
            sb.append("dumped JVM threads:");
            sb.append(i9);
            sb.append("\n");
            sb.append("+++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++ +++\n");
        }
        return sb.toString();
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
    public final void m25638f(Thread thread, Throwable th) throws Throwable {
        File fileM25622g;
        String strM25635b;
        RandomAccessFile randomAccessFile;
        int i9;
        InterfaceC7785f interfaceC7785f;
        Date date = new Date();
        NativeHandler.m25578a().m25581d();
        C7781b.m25599c().m25604g();
        RandomAccessFile randomAccessFile2 = null;
        String absolutePath = null;
        try {
            fileM25622g = C7784e.m25619l().m25622g(String.format(Locale.US, "%s/%s_%020d_%s__%s%s", this.f24118g, C7790k.f24141k, Long.valueOf(this.f24112a.getTime() * 1000), this.f24116e, this.f24114c, C7790k.f24142l));
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler createLogFile failed", e10);
            fileM25622g = null;
        }
        try {
            strM25635b = m25635b(date, thread, th);
        } catch (Exception e11) {
            C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler getEmergency failed", e11);
            strM25635b = null;
        }
        if (fileM25622g != null) {
            try {
                randomAccessFile = new RandomAccessFile(fileM25622g, "rws");
                if (strM25635b != null) {
                    try {
                        try {
                            randomAccessFile.write(strM25635b.getBytes("UTF-8"));
                            try {
                                i9 = this.f24121j;
                                if (i9 <= 0 || this.f24119h > 0 || this.f24120i > 0) {
                                    randomAccessFile.write(C7790k.m25667j(i9, this.f24119h, this.f24120i).getBytes("UTF-8"));
                                }
                                if (this.f24122k) {
                                    randomAccessFile.write(C7790k.m25662e().getBytes("UTF-8"));
                                }
                                if (this.f24123l) {
                                    randomAccessFile.write(C7790k.m25671n().getBytes("UTF-8"));
                                }
                                randomAccessFile.write(C7790k.m25669l().getBytes("UTF-8"));
                                StringBuilder sb = new StringBuilder();
                                sb.append("foreground:\n");
                                sb.append(!C7780a.m25594d().m25597f() ? "yes" : "no");
                                sb.append("\n\n");
                                randomAccessFile.write(sb.toString().getBytes("UTF-8"));
                                if (this.f24124m) {
                                    randomAccessFile.write(m25637e(thread).getBytes("UTF-8"));
                                }
                                try {
                                    randomAccessFile.close();
                                } catch (Exception unused) {
                                }
                                strM25635b = null;
                            } catch (Exception e12) {
                                e = e12;
                                strM25635b = null;
                                C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler write log file failed", e);
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                                interfaceC7785f = this.f24127p;
                                if (interfaceC7785f != null) {
                                }
                            }
                        } catch (Exception e13) {
                            e = e13;
                            C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler write log file failed", e);
                            if (randomAccessFile != null) {
                            }
                            interfaceC7785f = this.f24127p;
                            if (interfaceC7785f != null) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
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
                    i9 = this.f24121j;
                    if (i9 <= 0) {
                        randomAccessFile.write(C7790k.m25667j(i9, this.f24119h, this.f24120i).getBytes("UTF-8"));
                        if (this.f24122k) {
                        }
                        if (this.f24123l) {
                        }
                        randomAccessFile.write(C7790k.m25669l().getBytes("UTF-8"));
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("foreground:\n");
                        sb2.append(!C7780a.m25594d().m25597f() ? "yes" : "no");
                        sb2.append("\n\n");
                        randomAccessFile.write(sb2.toString().getBytes("UTF-8"));
                        if (this.f24124m) {
                        }
                        randomAccessFile.close();
                        strM25635b = null;
                    }
                }
            } catch (Exception e14) {
                e = e14;
                randomAccessFile = null;
            } catch (Throwable th3) {
                th = th3;
                if (randomAccessFile2 != null) {
                }
                throw th;
            }
        }
        interfaceC7785f = this.f24127p;
        if (interfaceC7785f != null) {
            if (fileM25622g != null) {
                try {
                    absolutePath = fileM25622g.getAbsolutePath();
                } catch (Exception unused4) {
                    return;
                }
            }
            interfaceC7785f.onCrash(absolutePath, strM25635b);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) throws Throwable {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f24128q;
        if (uncaughtExceptionHandler != null) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }
        try {
            m25638f(thread, th);
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "JavaCrashHandler handleException failed", e10);
        }
        if (!this.f24117f) {
            C7780a.m25594d().m25595c();
            Process.killProcess(this.f24113b);
            System.exit(10);
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f24128q;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        }
    }

    /* renamed from: h */
    public final boolean m25640h(ArrayList<Pattern> arrayList, String str) {
        Iterator<Pattern> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }
}
