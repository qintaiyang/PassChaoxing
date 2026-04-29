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
import m90.C37700a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41829b {

    /* renamed from: a */
    public static boolean f151830a = true;

    /* renamed from: b */
    public static final Pattern f151831b = Pattern.compile("[0-3][0-9a-f]{32}");

    /* renamed from: c */
    public static String f151832c = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z102z.b$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f151833a;

        /* renamed from: b */
        final /* synthetic */ String f151834b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Context context, String str) {
            this.f151833a = context;
            this.f151834b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C41829b.m169162l(this.f151833a, ".2F6E2C5B63F0F83B", this.f151834b);
            C41829b.m169165o(this.f151833a, "com.iflytek.id", "pref.deviceid.key", this.f151834b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: z102z.b$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f151835a;

        /* renamed from: b */
        final /* synthetic */ String f151836b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(Context context, String str) {
            this.f151835a = context;
            this.f151836b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C41829b.m169162l(this.f151835a, ".2F6E2C5B63F0F83B", this.f151836b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: k */
    public static String m169161k(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th2) {
            DebugLog.LogS(th2);
            return str3;
        }
    }

    /* renamed from: o */
    public static void m169165o(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(str2, str3);
                editorEdit.commit();
            }
        } catch (Throwable th2) {
            DebugLog.LogS(th2);
        }
    }

    /* renamed from: a */
    public static String m169151a(Context context) {
        String strM169152b = m169152b(context, ".2F6E2C5B63F0F83B");
        if (!m169163m(strM169152b)) {
            return strM169152b;
        }
        String strM169161k = m169161k(context, "com.iflytek.id", "pref.deviceid.key", null);
        if (!m169163m(strM169161k)) {
            new Thread(new b(context, strM169161k)).start();
            return strM169161k;
        }
        String strM169164n = m169164n(context);
        new Thread(new a(context, strM169164n)).start();
        return strM169164n;
    }

    /* renamed from: d */
    public static String m169154d(String str) {
        try {
            return m169155e(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m169155e(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            int i11 = b11 & 255;
            if (i11 < 16) {
                sb2.append('0');
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public static void m169158h(File file, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
            if (m169159i(9)) {
                Class<?> cls = file.getClass();
                Class<?> cls2 = Boolean.TYPE;
                cls.getMethod("setReadable", cls2, cls2).invoke(file, Boolean.TRUE, Boolean.FALSE);
            } else {
                Runtime.getRuntime().exec("chmod 444 " + file.getAbsolutePath());
            }
        } catch (Throwable th2) {
            DebugLog.LogS(th2);
        }
    }

    /* renamed from: i */
    public static boolean m169159i(int i11) {
        return Build.VERSION.SDK_INT >= i11;
    }

    /* renamed from: l */
    public static void m169162l(Context context, String str, String str2) {
        m169158h(new File(Environment.getExternalStorageDirectory() + "/msc", str), str2);
    }

    /* renamed from: m */
    public static final boolean m169163m(String str) {
        return str == null || "".equals(str.trim()) || !f151831b.matcher(str).matches();
    }

    /* renamed from: p */
    public static synchronized String m169166p(Context context) {
        try {
            if (f151832c == null) {
                f151832c = m169151a(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f151832c;
    }

    /* renamed from: b */
    public static String m169152b(Context context, String str) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            try {
                DebugLog.LogD("create file:" + str);
                return m169153c(new File(Environment.getExternalStorageDirectory() + "/msc", str));
            } catch (Throwable th2) {
                DebugLog.LogS(th2);
                return null;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m169153c(File file) {
        try {
            if (file.exists() && file.canRead()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[33];
                int i11 = fileInputStream.read(bArr);
                fileInputStream.close();
                return new String(bArr, 0, i11);
            }
            return null;
        } catch (Throwable th2) {
            DebugLog.LogS(th2);
            return null;
        }
    }

    /* renamed from: j */
    public static String m169160j(Context context) {
        C37700a c37700aM169201d = C41836i.m169201d(context);
        String strM154840c = c37700aM169201d.m154840c("os.imei");
        String strM154840c2 = c37700aM169201d.m154840c("os.android_id");
        if (strM154840c == null && strM154840c2 == null) {
            return System.currentTimeMillis() + "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM154840c);
        sb2.append('-');
        sb2.append(strM154840c2);
        if (f151830a) {
            sb2.append('-');
            sb2.append("");
        }
        return sb2.toString();
    }

    /* renamed from: n */
    public static String m169164n(Context context) {
        return "2" + m169154d(m169160j(context));
    }
}
