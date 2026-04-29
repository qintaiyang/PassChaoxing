package n00;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.alibaba.android.arouter.utils.C3734b;
import com.rkcloud.conferenceengine.common.LogType;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import l00.InterfaceC37290b;
import l30.C37317b;
import q50.InterfaceC39210l;
import r00.AbstractC39373c;
import r00.AbstractC39374d;
import r00.C39371a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: n00.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37841f implements InterfaceC37290b {

    /* renamed from: g */
    public static final String f139714g = "a";

    /* renamed from: h */
    public static volatile boolean f139715h = true;

    /* renamed from: i */
    public static int f139716i = 3;

    /* renamed from: j */
    public static final HashMap f139717j;

    /* renamed from: c */
    public File f139720c;

    /* renamed from: d */
    public final Handler f139721d;

    /* renamed from: f */
    public final LogType f139723f;

    /* renamed from: a */
    public String f139718a = "sdk_";

    /* renamed from: b */
    public BufferedOutputStream f139719b = null;

    /* renamed from: e */
    public final DateFormat f139722e = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);

    @Override // l00.InterfaceC37290b
    /* renamed from: a */
    public void mo153254a(String str, String str2) {
        m155658e(4, str, str2, null);
    }

    @Override // l00.InterfaceC37290b
    /* renamed from: b */
    public void mo153256b(String str, String str2) {
        m155658e(6, str, str2, null);
    }

    @Override // l00.InterfaceC37290b
    /* renamed from: c */
    public void mo153258c(String str, String str2) {
        m155658e(5, str, str2, null);
    }

    @Override // l00.InterfaceC37290b
    /* renamed from: d */
    public void mo153259d(String str, String str2) {
        m155658e(3, str, str2, null);
    }

    /* renamed from: j */
    public final synchronized void m155663j(byte[] bArr) {
        if (f139715h) {
            BufferedOutputStream bufferedOutputStream = this.f139719b;
            if (bufferedOutputStream == null) {
                return;
            }
            try {
                bufferedOutputStream.write(bArr);
                this.f139719b.flush();
            } catch (Exception e11) {
                Log.e(f139714g, "log: ", e11);
                m155656c();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        f139717j = map;
        map.put(2, "VERBOSE");
        map.put(3, "DEBUG");
        map.put(4, "INFO");
        map.put(5, "WARN");
        map.put(6, "ERROR");
        map.put(7, "ASSERT");
    }

    @Override // l00.InterfaceC37290b
    /* renamed from: a */
    public void mo153255a(String str, String str2, Throwable th2) {
        m155658e(5, str, str2, th2);
    }

    @Override // l00.InterfaceC37290b
    /* renamed from: b */
    public void mo153257b(String str, String str2, Throwable th2) {
        m155658e(6, str, str2, th2);
    }

    /* renamed from: c */
    public final void m155656c() throws IOException {
        BufferedOutputStream bufferedOutputStream = this.f139719b;
        if (bufferedOutputStream != null) {
            try {
                bufferedOutputStream.close();
            } catch (IOException e11) {
                Log.e(f139714g, "", e11);
            }
        }
        this.f139719b = null;
    }

    /* renamed from: d */
    public void m155657d(int i11) {
        if (i11 < 2 || i11 > 7) {
            i11 = 3;
        }
        f139716i = i11;
    }

    /* renamed from: e */
    public final void m155658e(int i11, String str, String str2, Throwable th2) {
        if (!f139715h || i11 < f139716i) {
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        String str3 = threadCurrentThread.getName() + "@" + threadCurrentThread.getId();
        if (th2 != null) {
            str2 = str2 + String.format("\n%s", m155655b(th2));
        }
        Log.println(i11, str, str2);
        m155666m(String.format("[%s] %s [%s] %s: %s\n", this.f139722e.format(new Date()), f139717j.get(Integer.valueOf(i11)), str3, str, str2));
    }

    /* renamed from: f */
    public void m155659f(final Context context, final String str, final String str2) {
        this.f139721d.post(new Runnable() { // from class: n00.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f139710a.m155665l(context, str2, str);
            }
        });
    }

    /* renamed from: h */
    public final /* synthetic */ void m155661h(String str) {
        try {
            m155663j(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e11) {
            Log.e(f139714g, "log error ", e11);
        }
    }

    /* renamed from: i */
    public void m155662i(boolean z11) {
        f139715h = z11;
    }

    /* renamed from: k */
    public final void m155664k() {
        int i11;
        if (this.f139720c.exists()) {
            m155660g(this.f139720c);
        } else if (!this.f139720c.mkdirs()) {
            return;
        }
        String[] list = this.f139720c.list();
        int i12 = 0;
        if (list != null) {
            for (String str : list) {
                File file = new File(this.f139720c, str);
                if (file.isFile() && file.length() <= 1000) {
                    file.delete();
                }
            }
        }
        String string = Build.VERSION.SDK_INT >= 26 ? LocalDate.now().toString() : new SimpleDateFormat(C37317b.f137893b, Locale.US).format(new Date());
        String str2 = this.f139718a + string;
        if (this.f139723f == LogType.WebRTC) {
            str2 = "rtc_" + string;
        }
        File[] fileArrListFiles = this.f139720c.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i13 = 0;
            while (i12 < length) {
                File file2 = fileArrListFiles[i12];
                if (!file2.isDirectory()) {
                    String name = file2.getName();
                    if (name.contains(str2)) {
                        String strSubstring = name.substring(name.lastIndexOf("_") + 1, name.lastIndexOf(C3734b.f7400h));
                        if (AbstractC39373c.m160146e(strSubstring) && (i11 = Integer.parseInt(strSubstring)) > i13) {
                            i13 = i11;
                        }
                    }
                }
                i12++;
            }
            i12 = i13;
        }
        File file3 = new File(this.f139720c, (str2 + "_" + (i12 + 1)) + ".log");
        if (file3.exists() || file3.createNewFile()) {
            this.f139719b = new BufferedOutputStream(new FileOutputStream(file3, true));
            if (f139715h) {
                Log.i(f139714g, "intialize--log file path = " + file3.getAbsolutePath());
            }
        }
    }

    /* renamed from: m */
    public final void m155666m(final String str) {
        this.f139721d.post(new Runnable() { // from class: n00.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f139707a.m155661h(str);
            }
        });
    }

    public C37841f(LogType logType) {
        this.f139723f = logType;
        HandlerThread handlerThread = new HandlerThread("Log_" + logType.name());
        handlerThread.start();
        this.f139721d = new Handler(handlerThread.getLooper());
    }

    /* renamed from: b */
    public final String m155655b(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        for (Throwable cause = th2; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    /* renamed from: g */
    public final void m155660g(File file) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C39371a.m160140a(file, new InterfaceC39210l() { // from class: n00.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jCurrentTimeMillis - ((Long) obj).longValue() > 864000000);
            }
        });
    }

    /* renamed from: l */
    public final /* synthetic */ void m155665l(Context context, String str, String str2) {
        try {
            this.f139720c = AbstractC39374d.m160152f(context, str);
            this.f139718a = String.format("sdk_%s_", str2);
            m155656c();
            m155664k();
        } catch (Exception e11) {
            Log.e(f139714g, "", e11);
        }
    }
}
