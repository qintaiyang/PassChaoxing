package com.baidu.xclient.gdid.p202b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p161f.C5044a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.xclient.gdid.C5371a;
import com.baidu.xclient.gdid.C5377e;
import com.baidu.xclient.gdid.p206j.C5386d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* renamed from: com.baidu.xclient.gdid.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5372a {

    /* renamed from: a */
    public static String f15453a;

    /* renamed from: a */
    public static String m16979a(Context context) {
        try {
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            f15453a = "";
        }
        if (!TextUtils.isEmpty(f15453a)) {
            return f15453a;
        }
        String strM16981b = m16981b(context);
        f15453a = strM16981b;
        if (TextUtils.isEmpty(strM16981b)) {
            String strM16983c = m16983c(context);
            f15453a = strM16983c;
            if (TextUtils.isEmpty(strM16983c)) {
                f15453a = C5377e.m17018e().m17080q();
            }
        }
        if (TextUtils.isEmpty(f15453a)) {
            String strM15340a = C5048e.m15340a(UUID.randomUUID().toString());
            f15453a = strM15340a;
            String str = new String(Base64.encode(C5371a.m16967a(strM15340a.getBytes("UTF-8"), C5044a.m15325a(16)), 10), "UTF-8");
            C5377e.m17018e().m17040c(str);
            m16980a(context, str);
            m16982b(context, str);
        } else {
            f15453a = new String(C5371a.m16971b(Base64.decode(f15453a, 10), C5044a.m15325a(16)), "UTF-8");
        }
        return f15453a;
    }

    /* renamed from: b */
    public static String m16981b(Context context) {
        try {
            return C5041a.m15312a(context, "setting_gdidv", false);
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }

    /* renamed from: a */
    public static void m16980a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_SETTINGS", Process.myPid(), Process.myUid()) == 0) {
                C5041a.m15314a(context, "setting_gdidv", str);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
        }
    }

    /* renamed from: b */
    public static void m16982b(Context context, String str) {
        Throwable th2;
        FileChannel channel;
        FileOutputStream fileOutputStream;
        try {
            if (TextUtils.isEmpty(str) || context.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return;
            }
            FileLock fileLockTryLock = null;
            try {
                try {
                    File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (fileM15310a != null) {
                        File parentFile = fileM15310a.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!fileM15310a.exists()) {
                            fileM15310a.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(fileM15310a);
                        try {
                            channel = fileOutputStream.getChannel();
                            try {
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    C5386d.m17130a(th2);
                                    if (fileLockTryLock != null) {
                                        fileLockTryLock.release();
                                    }
                                    if (channel != null) {
                                        channel.close();
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                        return;
                                    }
                                    return;
                                } finally {
                                    if (fileLockTryLock != null) {
                                        try {
                                        } catch (Throwable th4) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            th2 = th5;
                            channel = null;
                        }
                    } else {
                        channel = null;
                        fileOutputStream = null;
                    }
                    if (fileLockTryLock != null) {
                        fileLockTryLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    channel = null;
                    fileOutputStream = null;
                }
            } catch (Throwable th7) {
                C5386d.m17130a(th7);
            }
        } catch (Throwable th8) {
            C5386d.m17130a(th8);
        }
    }

    /* renamed from: c */
    public static String m16983c(Context context) {
        try {
            if (context.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (fileM15310a == null) {
                return null;
            }
            FileReader fileReader = new FileReader(fileM15310a);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    fileReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (Throwable th2) {
            C5386d.m17130a(th2);
            return null;
        }
    }
}
