package xcrash;

import android.content.Context;
import android.os.FileObserver;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p352t4.C7255b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7781b {

    /* renamed from: u */
    public static final C7781b f24063u = new C7781b();

    /* renamed from: e */
    public Context f24068e;

    /* renamed from: f */
    public int f24069f;

    /* renamed from: g */
    public String f24070g;

    /* renamed from: h */
    public String f24071h;

    /* renamed from: i */
    public String f24072i;

    /* renamed from: j */
    public String f24073j;

    /* renamed from: k */
    public boolean f24074k;

    /* renamed from: l */
    public int f24075l;

    /* renamed from: m */
    public int f24076m;

    /* renamed from: n */
    public int f24077n;

    /* renamed from: o */
    public boolean f24078o;

    /* renamed from: p */
    public boolean f24079p;

    /* renamed from: q */
    public InterfaceC7785f f24080q;

    /* renamed from: r */
    public InterfaceC7785f f24081r;

    /* renamed from: a */
    public final Date f24064a = new Date();

    /* renamed from: b */
    public final Pattern f24065b = Pattern.compile("^-----\\spid\\s(\\d+)\\sat\\s(.*)\\s-----$");

    /* renamed from: c */
    public final Pattern f24066c = Pattern.compile("^Cmd\\sline:\\s+(.*)$");

    /* renamed from: d */
    public final long f24067d = C7255b.f22713a;

    /* renamed from: s */
    public long f24082s = 0;

    /* renamed from: t */
    public FileObserver f24083t = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.b$a */
    public class a extends FileObserver {
        public a(String str, int i9) {
            super(str, i9);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i9, String str) throws Throwable {
            if (str != null) {
                try {
                    String str2 = "/data/anr/" + str;
                    if (str2.contains("trace")) {
                        C7781b.this.m25602e(str2);
                    }
                } catch (Exception e10) {
                    C7792m.m25690d().mo25610e("xcrash", "AnrHandler fileObserver onEvent failed", e10);
                }
            }
        }
    }

    /* renamed from: f */
    public void m25603f(Context context, int i9, String str, String str2, String str3, String str4, boolean z9, int i10, int i11, int i12, boolean z10, boolean z11, InterfaceC7785f interfaceC7785f, InterfaceC7785f interfaceC7785f2) {
    }

    /* renamed from: c */
    public static C7781b m25599c() {
        return f24063u;
    }

    /* renamed from: b */
    public final String m25600b(Date date, String str) {
        return C7790k.m25666i(this.f24064a, date, C7790k.f24140j, this.f24071h, this.f24072i) + "pid: " + this.f24069f + "  >>> " + this.f24070g + " <<<\n\n" + C7790k.f24135e + "\n" + str + "\n" + C7790k.f24136f + "\n\n";
    }

    /* renamed from: d */
    public final String m25601d(String str, long j9) throws Throwable {
        BufferedReader bufferedReader;
        Date date;
        String strGroup;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(str));
            boolean z9 = false;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!z9 && line.startsWith("----- pid ")) {
                        Matcher matcher = this.f24065b.matcher(line);
                        if (matcher.find() && matcher.groupCount() == 2) {
                            String strGroup2 = matcher.group(1);
                            String strGroup3 = matcher.group(2);
                            if (strGroup2 != null && strGroup3 != null && this.f24069f == Integer.parseInt(strGroup2) && (date = simpleDateFormat.parse(strGroup3)) != null && Math.abs(date.getTime() - j9) <= C7255b.f22713a) {
                                String line2 = bufferedReader.readLine();
                                if (line2 == null) {
                                    break;
                                }
                                Matcher matcher2 = this.f24066c.matcher(line2);
                                if (matcher2.find() && matcher2.groupCount() == 1 && (strGroup = matcher2.group(1)) != null && strGroup.equals(this.f24070g)) {
                                    sb.append(line2);
                                    sb.append('\n');
                                    sb.append("Mode: Watching /data/anr/*\n");
                                    z9 = true;
                                }
                            }
                        }
                    } else if (!z9) {
                        continue;
                    } else {
                        if (line.startsWith("----- end ")) {
                            break;
                        }
                        sb.append(line);
                        sb.append('\n');
                    }
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            }
            String string = sb.toString();
            try {
                bufferedReader.close();
            } catch (Exception unused4) {
            }
            return string;
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da A[Catch: all -> 0x00c4, Exception -> 0x00d7, TryCatch #2 {all -> 0x00c4, blocks: (B:33:0x00bc, B:39:0x00ca, B:41:0x00ce, B:43:0x00d2, B:49:0x00e9, B:51:0x00ed, B:52:0x00f8, B:54:0x00fc, B:55:0x0107, B:48:0x00da, B:64:0x011d), top: B:85:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[Catch: all -> 0x00c4, Exception -> 0x00d7, TryCatch #2 {all -> 0x00c4, blocks: (B:33:0x00bc, B:39:0x00ca, B:41:0x00ce, B:43:0x00d2, B:49:0x00e9, B:51:0x00ed, B:52:0x00f8, B:54:0x00fc, B:55:0x0107, B:48:0x00da, B:64:0x011d), top: B:85:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fc A[Catch: all -> 0x00c4, Exception -> 0x00d7, TryCatch #2 {all -> 0x00c4, blocks: (B:33:0x00bc, B:39:0x00ca, B:41:0x00ce, B:43:0x00d2, B:49:0x00e9, B:51:0x00ed, B:52:0x00f8, B:54:0x00fc, B:55:0x0107, B:48:0x00da, B:64:0x011d), top: B:85:0x00ad }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m25602e(String str) throws Throwable {
        String strM25600b;
        File fileM25622g;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        int i9;
        InterfaceC7785f interfaceC7785f;
        Date date = new Date();
        if (date.getTime() - this.f24082s < C7255b.f22713a) {
            return;
        }
        InterfaceC7785f interfaceC7785f2 = this.f24081r;
        RandomAccessFile randomAccessFile3 = null;
        String absolutePath = null;
        if (interfaceC7785f2 != null) {
            try {
                interfaceC7785f2.onCrash(null, null);
            } catch (Exception unused) {
            }
        }
        if (this.f24074k && !C7790k.m25659b(this.f24068e, C7255b.f22713a)) {
            return;
        }
        String strM25601d = m25601d(str, date.getTime());
        if (TextUtils.isEmpty(strM25601d)) {
            return;
        }
        this.f24082s = date.getTime();
        if (!C7784e.m25619l().m25630p()) {
            return;
        }
        try {
            strM25600b = m25600b(date, strM25601d);
        } catch (Exception e10) {
            C7792m.m25690d().mo25610e("xcrash", "AnrHandler getEmergency failed", e10);
            strM25600b = null;
        }
        try {
            String str2 = String.format(Locale.US, "%s/%s_%020d_%s__%s%s", this.f24073j, C7790k.f24141k, Long.valueOf(date.getTime() * 1000), this.f24072i, this.f24070g, C7790k.f24144n);
            C7784e c7784eM25619l = C7784e.m25619l();
            fileM25622g = c7784eM25619l.m25622g(str2);
            randomAccessFile = c7784eM25619l;
        } catch (Exception e11) {
            InterfaceC7787h interfaceC7787hM25690d = C7792m.m25690d();
            interfaceC7787hM25690d.mo25610e("xcrash", "AnrHandler createLogFile failed", e11);
            fileM25622g = null;
            randomAccessFile = interfaceC7787hM25690d;
        }
        try {
            if (fileM25622g != null) {
                try {
                    randomAccessFile2 = new RandomAccessFile(fileM25622g, "rws");
                    if (strM25600b != null) {
                        try {
                            randomAccessFile2.write(strM25600b.getBytes("UTF-8"));
                        } catch (Exception e12) {
                            e = e12;
                            C7792m.m25690d().mo25610e("xcrash", "AnrHandler write log file failed", e);
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (Exception unused2) {
                                }
                            }
                            interfaceC7785f = this.f24080q;
                            if (interfaceC7785f != null) {
                            }
                        }
                        try {
                            i9 = this.f24077n;
                            if (i9 <= 0 || this.f24075l > 0 || this.f24076m > 0) {
                                randomAccessFile2.write(C7790k.m25667j(i9, this.f24075l, this.f24076m).getBytes("UTF-8"));
                            }
                            if (this.f24078o) {
                                randomAccessFile2.write(C7790k.m25662e().getBytes("UTF-8"));
                            }
                            if (this.f24079p) {
                                randomAccessFile2.write(C7790k.m25671n().getBytes("UTF-8"));
                            }
                            randomAccessFile2.write(C7790k.m25669l().getBytes("UTF-8"));
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused3) {
                            }
                            strM25600b = null;
                        } catch (Exception e13) {
                            e = e13;
                            strM25600b = null;
                            C7792m.m25690d().mo25610e("xcrash", "AnrHandler write log file failed", e);
                            if (randomAccessFile2 != null) {
                            }
                            interfaceC7785f = this.f24080q;
                            if (interfaceC7785f != null) {
                            }
                        }
                    } else {
                        i9 = this.f24077n;
                        if (i9 <= 0) {
                            randomAccessFile2.write(C7790k.m25667j(i9, this.f24075l, this.f24076m).getBytes("UTF-8"));
                            if (this.f24078o) {
                            }
                            if (this.f24079p) {
                            }
                            randomAccessFile2.write(C7790k.m25669l().getBytes("UTF-8"));
                            randomAccessFile2.close();
                            strM25600b = null;
                        }
                    }
                } catch (Exception e14) {
                    e = e14;
                    randomAccessFile2 = null;
                } catch (Throwable th) {
                    th = th;
                    if (randomAccessFile3 != null) {
                        try {
                            randomAccessFile3.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            interfaceC7785f = this.f24080q;
            if (interfaceC7785f != null) {
                if (fileM25622g != null) {
                    try {
                        absolutePath = fileM25622g.getAbsolutePath();
                    } catch (Exception unused5) {
                        return;
                    }
                }
                interfaceC7785f.onCrash(absolutePath, strM25600b);
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile3 = randomAccessFile;
        }
    }

    /* renamed from: g */
    public void m25604g() {
        FileObserver fileObserver = this.f24083t;
        if (fileObserver != null) {
            try {
                fileObserver.stopWatching();
            } catch (Exception e10) {
                C7792m.m25690d().mo25610e("xcrash", "AnrHandler fileObserver stopWatching failed", e10);
            } finally {
                this.f24083t = null;
            }
        }
    }
}
