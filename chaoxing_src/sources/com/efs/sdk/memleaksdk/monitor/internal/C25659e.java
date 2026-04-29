package com.efs.sdk.memleaksdk.monitor.internal;

import android.content.Context;
import android.os.StatFs;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.efs.sdk.memleaksdk.monitor.internal.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25659e {

    /* renamed from: a */
    private static String f98150a;

    /* renamed from: b */
    private static String f98151b;

    /* renamed from: com.efs.sdk.memleaksdk.monitor.internal.e$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract boolean mo104442a(String str);
    }

    /* renamed from: a */
    public static void m104958a(String str) {
        if (str != null) {
            f98151b = str;
        }
        f98150a = UMUtils.getAppVersionName(UMonitor.getContext());
    }

    /* renamed from: b */
    public static File m104959b() {
        File file = new File(m104952a(), "memory/hprof_analysis");
        file.mkdirs();
        return file;
    }

    /* renamed from: c */
    public static File m104962c() {
        File file = new File(m104952a(), "memory/hprof_script");
        file.mkdirs();
        return file;
    }

    /* renamed from: d */
    public static File m104964d() {
        File file = new File(m104952a(), "thread");
        file.mkdirs();
        return file;
    }

    /* renamed from: e */
    public static File m104965e() {
        File file = new File(m104952a(), IjkMediaPlayer.OnNativeInvokeListener.ARG_FD);
        file.mkdirs();
        return file;
    }

    /* renamed from: f */
    public static boolean m104966f() {
        StatFs statFs = new StatFs(m104959b().getPath());
        return ((double) (statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong())) > 1258291.2d;
    }

    /* renamed from: a */
    public static void m104955a(Context context, String str) {
        if (str != null) {
            f98151b = str;
        }
        f98150a = UMUtils.getAppVersionName(context);
    }

    /* renamed from: b */
    public static File m104960b(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m104959b(), f98150a + "_" + str + ".json");
    }

    /* renamed from: c */
    public static File m104963c(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m104962c(), f98150a + "_" + str + ".hprof");
    }

    /* renamed from: a */
    public static File m104952a() {
        return new File(f98151b);
    }

    /* renamed from: b */
    public static String m104961b(File file) {
        BufferedReader bufferedReader;
        FileInputStream fileInputStream;
        String string = null;
        if (!file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                }
                string = sb2.toString();
            } catch (Throwable th3) {
                th = th3;
                try {
                    C25661g.m104974b(UMonitor.TAG, "read file failed", th);
                    return string;
                } finally {
                    C25663i.m104982a(bufferedReader);
                    C25663i.m104982a(fileInputStream);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            fileInputStream = null;
        }
        return string;
    }

    /* renamed from: a */
    public static File m104954a(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(date);
        return new File(m104959b(), f98150a + "_" + str + ".hprof");
    }

    /* renamed from: a */
    public static File m104953a(File file) {
        return new File(file, "dump.txt");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* renamed from: a */
    public static void m104956a(File file, a aVar) throws Throwable {
        FileInputStream fileInputStream;
        ?? line;
        if (file.exists()) {
            BufferedReader bufferedReader = null;
            bufferedReader = null;
            BufferedReader bufferedReader2 = null;
            bufferedReader = null;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(fileInputStream, "UTF-8"));
                        do {
                            try {
                                line = bufferedReader3.readLine();
                                if (line == 0) {
                                    break;
                                } else {
                                    line = aVar.mo104442a(line);
                                }
                            } catch (Exception e11) {
                                e = e11;
                                bufferedReader2 = bufferedReader3;
                                C25661g.m104974b(UMonitor.TAG, "read file failed", e);
                                C25663i.m104982a(bufferedReader2);
                                bufferedReader = bufferedReader2;
                                C25663i.m104982a(fileInputStream);
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedReader = bufferedReader3;
                                C25663i.m104982a(bufferedReader);
                                C25663i.m104982a(fileInputStream);
                                throw th;
                            }
                        } while (line != 0);
                        C25663i.m104982a(bufferedReader3);
                        bufferedReader = line;
                    } catch (Exception e12) {
                        e = e12;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e13) {
                e = e13;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
            C25663i.m104982a(fileInputStream);
        }
    }

    /* renamed from: a */
    public static void m104957a(File file, String str) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            fileOutputStream.write(str.getBytes("UTF-8"));
            C25663i.m104982a(fileOutputStream);
        } catch (Exception e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            C25661g.m104974b(UMonitor.TAG, "write file failed", e);
            C25663i.m104982a(fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            C25663i.m104982a(fileOutputStream2);
            throw th;
        }
    }
}
