package m00;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import l00.C37291c;
import p10.C38866j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37590a implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    public static final String f138586c = "CrashHandler";

    /* renamed from: a */
    public Context f138587a;

    /* renamed from: b */
    public File f138588b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: m00.a$a */
    public static class a {

        /* renamed from: a */
        public static final C37590a f138589a = new C37590a();
    }

    public C37590a() {
    }

    /* renamed from: b */
    public static C37590a m154509b() {
        return a.f138589a;
    }

    /* renamed from: c */
    public final Map<String, String> m154511c(Context context) throws IllegalAccessException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        HashMap map = new HashMap();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                map.put("sdk_versionName", "2.4.3.6");
                map.put("versionName", packageInfo.versionName);
                map.put("versionCode", String.valueOf(packageInfo.versionCode));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        for (Field field : Build.class.getDeclaredFields()) {
            try {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (obj instanceof String[]) {
                    StringBuilder sb2 = new StringBuilder("[");
                    for (String str : (String[]) obj) {
                        sb2.append(str);
                        sb2.append(",");
                    }
                    sb2.deleteCharAt(sb2.length() - 1);
                    sb2.append("]");
                    map.put(field.getName(), sb2.toString());
                } else if (obj instanceof String) {
                    map.put(field.getName(), obj.toString());
                } else if (obj != null) {
                    map.put(field.getName(), obj.toString());
                }
            } catch (Exception unused2) {
            }
        }
        return map;
    }

    /* renamed from: d */
    public final void m154512d(Throwable th2) throws IOException {
        C37291c.m153265g(f138586c, "handleException: " + th2.toString());
        if (this.f138588b != null) {
            m154514f(th2, m154511c(this.f138587a));
            C38866j.m158669a(this.f138587a, this.f138588b);
        }
    }

    /* renamed from: e */
    public C37590a m154513e(Context context, File file) {
        this.f138587a = context;
        this.f138588b = file;
        return this;
    }

    /* renamed from: f */
    public final void m154514f(Throwable th2, Map<String, String> map) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        String str = new SimpleDateFormat("[MM-dd HH:mm:ss] ", Locale.getDefault()).format(new Date());
        Thread threadCurrentThread = Thread.currentThread();
        sb2.append(str);
        sb2.append("\n");
        sb2.append(threadCurrentThread.getName());
        sb2.append("@");
        sb2.append(threadCurrentThread.getId());
        sb2.append("\n");
        sb2.append(this.f138587a.getPackageName());
        sb2.append("\n");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb2.append(key);
            sb2.append("=");
            sb2.append(value);
            sb2.append("\n");
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th2.printStackTrace(printWriter);
        for (Throwable cause = th2.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        sb2.append(stringWriter.toString());
        try {
            String str2 = String.format("crash_%s.log", new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS", Locale.US).format(new Date()));
            File file = this.f138588b;
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, str2);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileWriter fileWriter = new FileWriter(file2, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(sb2.toString());
            bufferedWriter.newLine();
            bufferedWriter.flush();
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m154510a(Thread thread) {
        thread.setUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) throws IOException {
        m154512d(th2);
    }
}
