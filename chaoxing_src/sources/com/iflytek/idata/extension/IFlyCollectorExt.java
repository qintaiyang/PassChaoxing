package com.iflytek.idata.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.File;
import p1003v.C40593a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class IFlyCollectorExt {

    /* renamed from: g */
    private static volatile IFlyCollectorExt f106088g;

    /* renamed from: a */
    private Class<?> f106089a;

    /* renamed from: b */
    private Object f106090b;

    /* renamed from: c */
    private Context f106091c;

    /* renamed from: d */
    private volatile String f106092d;

    /* renamed from: e */
    private volatile boolean f106093e;

    /* renamed from: f */
    private volatile String f106094f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class z895z extends Thread {
        public z895z() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            SystemClock.sleep(5000L);
            new z986z(IFlyCollectorExt.this.f106091c).run();
        }
    }

    /* renamed from: a */
    private void m113323a(boolean z11) {
        try {
            if (this.f106093e) {
                return;
            }
            new Thread(new com.iflytek.idata.extension.z895z(this.f106091c, z11)).start();
            this.f106093e = true;
        } catch (Throwable unused) {
        }
    }

    private native Class<?> getClass(Context context, String str, String str2);

    /* renamed from: d */
    public byte[] m113328d() {
        try {
            Class<?> cls = this.f106089a;
            if (cls != null && this.f106090b != null) {
                Object objInvoke = cls.getMethod("getData", null).invoke(this.f106090b, null);
                if (objInvoke instanceof byte[]) {
                    return (byte[]) objInvoke;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static IFlyCollectorExt getInstance(Context context) {
        if (f106088g == null) {
            synchronized (IFlyCollectorExt.class) {
                try {
                    if (f106088g == null) {
                        f106088g = new IFlyCollectorExt(context);
                    }
                } finally {
                }
            }
        }
        return f106088g;
    }

    /* renamed from: b */
    public String m113326b() {
        String str = this.f106091c.getFilesDir().getAbsolutePath() + File.separator + "iflytek/idata/cache/";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    /* renamed from: c */
    public void m113327c() {
        m113322a(new File(m113326b()));
    }

    public String getAppId() {
        return this.f106092d;
    }

    public String getSubId() {
        return this.f106094f;
    }

    private IFlyCollectorExt(Context context) {
        boolean z11 = true;
        try {
            Context applicationContext = context.getApplicationContext();
            this.f106091c = applicationContext;
            Class<?> cls = getClass(applicationContext, m113324e(), m113326b());
            this.f106089a = cls;
            if (cls != null) {
                this.f106090b = cls.newInstance();
                this.f106089a.getMethod("init", Context.class).invoke(this.f106090b, this.f106091c);
                new z895z().start();
                z11 = false;
            }
        } catch (Throwable unused) {
            this.f106089a = null;
            this.f106090b = null;
        }
        m113323a(z11);
    }

    private static void deleteFile(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                deleteFile(file2);
            }
        }
        file.delete();
    }

    /* renamed from: e */
    private String m113324e() {
        File file = new File(m113326b());
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles.length == 1 && fileArrListFiles[0].exists() && fileArrListFiles[0].isFile()) {
                return fileArrListFiles[0].getName();
            }
            m113327c();
            return null;
        }
        return null;
    }

    public void setAppId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f106092d = str;
        }
    }

    public void setSubId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f106094f = str;
            SharedPreferences sharedPreferencesM165175d = C40593a.m165175d(this.f106091c);
            if (sharedPreferencesM165175d != null) {
                SharedPreferences.Editor editorEdit = sharedPreferencesM165175d.edit();
                editorEdit.remove("subid");
                editorEdit.apply();
            }
        }
    }

    /* renamed from: a */
    public String m113325a() {
        try {
            Class<?> cls = this.f106089a;
            if (cls != null && this.f106090b != null) {
                Object objInvoke = cls.getMethod("getVersion", null).invoke(this.f106090b, null);
                if (objInvoke instanceof String) {
                    return (String) objInvoke;
                }
                return "-1";
            }
            return "-1";
        } catch (Throwable unused) {
            return "-1";
        }
    }

    /* renamed from: a */
    private void m113322a(File file) {
        File[] fileArrListFiles;
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null) {
                deleteFile(file2);
            }
        }
    }
}
