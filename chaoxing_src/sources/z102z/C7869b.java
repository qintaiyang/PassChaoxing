package z102z;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.regex.Pattern;
import m90.C6252a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C7869b {

    /* renamed from: a */
    public static boolean f24556a = true;

    /* renamed from: b */
    public static final Pattern f24557b = Pattern.compile("[0-3][0-9a-f]{32}");

    /* renamed from: c */
    public static String f24558c = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z102z.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f24559a;

        /* renamed from: b */
        final /* synthetic */ String f24560b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, String str) {
            this.f24559a = context;
            this.f24560b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7869b.m25974l(this.f24559a, ".2F6E2C5B63F0F83B", this.f24560b);
            C7869b.m25977o(this.f24559a, "com.iflytek.id", "pref.deviceid.key", this.f24560b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z102z.b$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f24561a;

        /* renamed from: b */
        final /* synthetic */ String f24562b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Context context, String str) {
            this.f24561a = context;
            this.f24562b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7869b.m25974l(this.f24561a, ".2F6E2C5B63F0F83B", this.f24562b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: k */
    public static String m25973k(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            DebugLog.LogS(th);
            return str3;
        }
    }

    /* renamed from: o */
    public static void m25977o(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str2, str3);
                editorEdit.commit();
            }
        } catch (Throwable th) {
            DebugLog.LogS(th);
        }
    }

    /* renamed from: a */
    public static String m25963a(Context context) {
        String strM25964b = m25964b(context, ".2F6E2C5B63F0F83B");
        if (!m25975m(strM25964b)) {
            return strM25964b;
        }
        String strM25973k = m25973k(context, "com.iflytek.id", "pref.deviceid.key", null);
        if (!m25975m(strM25973k)) {
            new Thread(new b(context, strM25973k)).start();
            return strM25973k;
        }
        String strM25976n = m25976n(context);
        new Thread(new a(context, strM25976n)).start();
        return strM25976n;
    }

    /* renamed from: d */
    public static String m25966d(String str) {
        try {
            return m25967e(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m25967e(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            int i9 = b2 & 255;
            if (i9 < 16) {
                sb.append('0');
            }
            sb.append(Integer.toHexString(i9));
        }
        return sb.toString();
    }

    /* renamed from: h */
    public static void m25970h(File file, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
            if (m25971i(9)) {
                Class<?> cls = file.getClass();
                Class<?> cls2 = Boolean.TYPE;
                cls.getMethod("setReadable", cls2, cls2).invoke(file, Boolean.TRUE, Boolean.FALSE);
            } else {
                Runtime.getRuntime().exec("chmod 444 " + file.getAbsolutePath());
            }
        } catch (Throwable th) {
            DebugLog.LogS(th);
        }
    }

    /* renamed from: i */
    public static boolean m25971i(int i9) {
        return Build.VERSION.SDK_INT >= i9;
    }

    /* renamed from: l */
    public static void m25974l(Context context, String str, String str2) {
        m25970h(new File(Environment.getExternalStorageDirectory() + "/msc", str), str2);
    }

    /* renamed from: m */
    public static final boolean m25975m(String str) {
        return str == null || "".equals(str.trim()) || !f24557b.matcher(str).matches();
    }

    /* renamed from: p */
    public static synchronized String m25978p(Context context) {
        try {
            if (f24558c == null) {
                f24558c = m25963a(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24558c;
    }

    /* renamed from: b */
    public static String m25964b(Context context, String str) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                DebugLog.LogD("create file:" + str);
                return m25965c(new File(Environment.getExternalStorageDirectory() + "/msc", str));
            } catch (Throwable th) {
                DebugLog.LogS(th);
                return null;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m25965c(File file) {
        try {
            if (file.exists() && file.canRead()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[33];
                int i9 = fileInputStream.read(bArr);
                fileInputStream.close();
                return new String(bArr, 0, i9);
            }
            return null;
        } catch (Throwable th) {
            DebugLog.LogS(th);
            return null;
        }
    }

    /* renamed from: j */
    public static String m25972j(Context context) {
        C6252a c6252aM26013d = C7876i.m26013d(context);
        String strM20749c = c6252aM26013d.m20749c("os.imei");
        String strM20749c2 = c6252aM26013d.m20749c("os.android_id");
        if (strM20749c == null && strM20749c2 == null) {
            return System.currentTimeMillis() + "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strM20749c);
        sb.append('-');
        sb.append(strM20749c2);
        if (f24556a) {
            sb.append('-');
            sb.append("");
        }
        return sb.toString();
    }

    /* renamed from: n */
    public static String m25976n(Context context) {
        return "2" + m25966d(m25972j(context));
    }
}
