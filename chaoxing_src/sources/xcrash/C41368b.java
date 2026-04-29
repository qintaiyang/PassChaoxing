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
import org.android.agoo.common.AgooConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xcrash.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41368b {

    /* renamed from: u */
    public static final C41368b f150416u = new C41368b();

    /* renamed from: e */
    public Context f150421e;

    /* renamed from: f */
    public int f150422f;

    /* renamed from: g */
    public String f150423g;

    /* renamed from: h */
    public String f150424h;

    /* renamed from: i */
    public String f150425i;

    /* renamed from: j */
    public String f150426j;

    /* renamed from: k */
    public boolean f150427k;

    /* renamed from: l */
    public int f150428l;

    /* renamed from: m */
    public int f150429m;

    /* renamed from: n */
    public int f150430n;

    /* renamed from: o */
    public boolean f150431o;

    /* renamed from: p */
    public boolean f150432p;

    /* renamed from: q */
    public InterfaceC41372f f150433q;

    /* renamed from: r */
    public InterfaceC41372f f150434r;

    /* renamed from: a */
    public final Date f150417a = new Date();

    /* renamed from: b */
    public final Pattern f150418b = Pattern.compile("^-----\\spid\\s(\\d+)\\sat\\s(.*)\\s-----$");

    /* renamed from: c */
    public final Pattern f150419c = Pattern.compile("^Cmd\\sline:\\s+(.*)$");

    /* renamed from: d */
    public final long f150420d = 15000;

    /* renamed from: s */
    public long f150435s = 0;

    /* renamed from: t */
    public FileObserver f150436t = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: xcrash.b$a */
    public class a extends FileObserver {
        public a(String str, int i11) {
            super(str, i11);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i11, String str) throws Throwable {
            if (str != null) {
                try {
                    String str2 = "/data/anr/" + str;
                    if (str2.contains(AgooConstants.MESSAGE_TRACE)) {
                        C41368b.this.m167489e(str2);
                    }
                } catch (Exception e11) {
                    C41379m.m167577d().mo167497e("xcrash", "AnrHandler fileObserver onEvent failed", e11);
                }
            }
        }
    }

    /* renamed from: f */
    public void m167490f(Context context, int i11, String str, String str2, String str3, String str4, boolean z11, int i12, int i13, int i14, boolean z12, boolean z13, InterfaceC41372f interfaceC41372f, InterfaceC41372f interfaceC41372f2) {
    }

    /* renamed from: c */
    public static C41368b m167486c() {
        return f150416u;
    }

    /* renamed from: b */
    public final String m167487b(Date date, String str) {
        return C41377k.m167553i(this.f150417a, date, "anr", this.f150424h, this.f150425i) + "pid: " + this.f150422f + "  >>> " + this.f150423g + " <<<\n\n--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---\n" + str + "\n" + C41377k.f150489f + "\n\n";
    }

    /* renamed from: d */
    public final String m167488d(String str, long j11) throws Throwable {
        BufferedReader bufferedReader;
        Date date;
        String strGroup;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(str));
            boolean z11 = false;
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!z11 && line.startsWith("----- pid ")) {
                        Matcher matcher = this.f150418b.matcher(line);
                        if (matcher.find() && matcher.groupCount() == 2) {
                            String strGroup2 = matcher.group(1);
                            String strGroup3 = matcher.group(2);
                            if (strGroup2 != null && strGroup3 != null && this.f150422f == Integer.parseInt(strGroup2) && (date = simpleDateFormat.parse(strGroup3)) != null && Math.abs(date.getTime() - j11) <= 15000) {
                                String line2 = bufferedReader.readLine();
                                if (line2 == null) {
                                    break;
                                }
                                Matcher matcher2 = this.f150419c.matcher(line2);
                                if (matcher2.find() && matcher2.groupCount() == 1 && (strGroup = matcher2.group(1)) != null && strGroup.equals(this.f150423g)) {
                                    sb2.append(line2);
                                    sb2.append('\n');
                                    sb2.append("Mode: Watching /data/anr/*\n");
                                    z11 = true;
                                }
                            }
                        }
                    } else if (!z11) {
                        continue;
                    } else {
                        if (line.startsWith("----- end ")) {
                            break;
                        }
                        sb2.append(line);
                        sb2.append('\n');
                    }
                } catch (Exception unused) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused2) {
                        }
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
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
            String string = sb2.toString();
            try {
                bufferedReader.close();
            } catch (Exception unused4) {
            }
            return string;
        } catch (Exception unused5) {
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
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
    public final void m167489e(String str) throws Throwable {
        String strM167487b;
        File fileM167509g;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        int i11;
        InterfaceC41372f interfaceC41372f;
        Date date = new Date();
        if (date.getTime() - this.f150435s < 15000) {
            return;
        }
        InterfaceC41372f interfaceC41372f2 = this.f150434r;
        RandomAccessFile randomAccessFile3 = null;
        String absolutePath = null;
        if (interfaceC41372f2 != null) {
            try {
                interfaceC41372f2.onCrash(null, null);
            } catch (Exception unused) {
            }
        }
        if (this.f150427k && !C41377k.m167546b(this.f150421e, 15000L)) {
            return;
        }
        String strM167488d = m167488d(str, date.getTime());
        if (TextUtils.isEmpty(strM167488d)) {
            return;
        }
        this.f150435s = date.getTime();
        if (!C41371e.m167506l().m167517p()) {
            return;
        }
        try {
            strM167487b = m167487b(date, strM167488d);
        } catch (Exception e11) {
            C41379m.m167577d().mo167497e("xcrash", "AnrHandler getEmergency failed", e11);
            strM167487b = null;
        }
        try {
            String str2 = String.format(Locale.US, "%s/%s_%020d_%s__%s%s", this.f150426j, C41377k.f150494k, Long.valueOf(date.getTime() * 1000), this.f150425i, this.f150423g, C41377k.f150497n);
            C41371e c41371eM167506l = C41371e.m167506l();
            fileM167509g = c41371eM167506l.m167509g(str2);
            randomAccessFile = c41371eM167506l;
        } catch (Exception e12) {
            InterfaceC41374h interfaceC41374hM167577d = C41379m.m167577d();
            interfaceC41374hM167577d.mo167497e("xcrash", "AnrHandler createLogFile failed", e12);
            fileM167509g = null;
            randomAccessFile = interfaceC41374hM167577d;
        }
        try {
            if (fileM167509g != null) {
                try {
                    randomAccessFile2 = new RandomAccessFile(fileM167509g, "rws");
                    if (strM167487b != null) {
                        try {
                            randomAccessFile2.write(strM167487b.getBytes("UTF-8"));
                        } catch (Exception e13) {
                            e = e13;
                            C41379m.m167577d().mo167497e("xcrash", "AnrHandler write log file failed", e);
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (Exception unused2) {
                                }
                            }
                            interfaceC41372f = this.f150433q;
                            if (interfaceC41372f != null) {
                            }
                        }
                        try {
                            i11 = this.f150430n;
                            if (i11 <= 0 || this.f150428l > 0 || this.f150429m > 0) {
                                randomAccessFile2.write(C41377k.m167554j(i11, this.f150428l, this.f150429m).getBytes("UTF-8"));
                            }
                            if (this.f150431o) {
                                randomAccessFile2.write(C41377k.m167549e().getBytes("UTF-8"));
                            }
                            if (this.f150432p) {
                                randomAccessFile2.write(C41377k.m167558n().getBytes("UTF-8"));
                            }
                            randomAccessFile2.write(C41377k.m167556l().getBytes("UTF-8"));
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused3) {
                            }
                            strM167487b = null;
                        } catch (Exception e14) {
                            e = e14;
                            strM167487b = null;
                            C41379m.m167577d().mo167497e("xcrash", "AnrHandler write log file failed", e);
                            if (randomAccessFile2 != null) {
                            }
                            interfaceC41372f = this.f150433q;
                            if (interfaceC41372f != null) {
                            }
                        }
                    } else {
                        i11 = this.f150430n;
                        if (i11 <= 0) {
                            randomAccessFile2.write(C41377k.m167554j(i11, this.f150428l, this.f150429m).getBytes("UTF-8"));
                            if (this.f150431o) {
                            }
                            if (this.f150432p) {
                            }
                            randomAccessFile2.write(C41377k.m167556l().getBytes("UTF-8"));
                            randomAccessFile2.close();
                            strM167487b = null;
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    randomAccessFile2 = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (randomAccessFile3 != null) {
                        try {
                            randomAccessFile3.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            }
            interfaceC41372f = this.f150433q;
            if (interfaceC41372f != null) {
                if (fileM167509g != null) {
                    try {
                        absolutePath = fileM167509g.getAbsolutePath();
                    } catch (Exception unused5) {
                        return;
                    }
                }
                interfaceC41372f.onCrash(absolutePath, strM167487b);
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile3 = randomAccessFile;
        }
    }

    /* renamed from: g */
    public void m167491g() {
        FileObserver fileObserver = this.f150436t;
        if (fileObserver != null) {
            try {
                fileObserver.stopWatching();
            } catch (Exception e11) {
                C41379m.m167577d().mo167497e("xcrash", "AnrHandler fileObserver stopWatching failed", e11);
            } finally {
                this.f150436t = null;
            }
        }
    }
}
