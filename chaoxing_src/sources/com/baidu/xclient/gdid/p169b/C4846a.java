package com.baidu.xclient.gdid.p169b;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p128f.C4518a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.xclient.gdid.C4845a;
import com.baidu.xclient.gdid.C4851e;
import com.baidu.xclient.gdid.p173j.C4860d;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.UUID;

/* renamed from: com.baidu.xclient.gdid.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4846a {

    /* renamed from: a */
    public static String f13726a;

    /* renamed from: a */
    public static String m13698a(Context context) {
        try {
        } catch (Throwable th) {
            C4860d.m13849a(th);
            f13726a = "";
        }
        if (!TextUtils.isEmpty(f13726a)) {
            return f13726a;
        }
        String strM13700b = m13700b(context);
        f13726a = strM13700b;
        if (TextUtils.isEmpty(strM13700b)) {
            String strM13702c = m13702c(context);
            f13726a = strM13702c;
            if (TextUtils.isEmpty(strM13702c)) {
                f13726a = C4851e.m13737e().m13799q();
            }
        }
        if (TextUtils.isEmpty(f13726a)) {
            String strM12059a = C4522e.m12059a(UUID.randomUUID().toString());
            f13726a = strM12059a;
            String str = new String(Base64.encode(C4845a.m13686a(strM12059a.getBytes("UTF-8"), C4518a.m12044a(16)), 10), "UTF-8");
            C4851e.m13737e().m13759c(str);
            m13699a(context, str);
            m13701b(context, str);
        } else {
            f13726a = new String(C4845a.m13690b(Base64.decode(f13726a, 10), C4518a.m12044a(16)), "UTF-8");
        }
        return f13726a;
    }

    /* renamed from: b */
    public static String m13700b(Context context) {
        try {
            return C4515a.m12031a(context, "setting_gdidv", false);
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }

    /* renamed from: a */
    public static void m13699a(Context context, String str) {
        try {
            if (!TextUtils.isEmpty(str) && context.checkPermission("android.permission.WRITE_SETTINGS", Process.myPid(), Process.myUid()) == 0) {
                C4515a.m12033a(context, "setting_gdidv", str);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
        }
    }

    /* renamed from: b */
    public static void m13701b(Context context, String str) {
        Throwable th;
        FileChannel channel;
        FileOutputStream fileOutputStream;
        try {
            if (TextUtils.isEmpty(str) || context.checkPermission("android.permission.WRITE_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return;
            }
            FileLock fileLockTryLock = null;
            try {
                try {
                    File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
                    if (fileM12029a != null) {
                        File parentFile = fileM12029a.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdir();
                        }
                        if (!fileM12029a.exists()) {
                            fileM12029a.createNewFile();
                        }
                        byte[] bytes = str.getBytes();
                        fileOutputStream = new FileOutputStream(fileM12029a);
                        try {
                            channel = fileOutputStream.getChannel();
                            try {
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                    fileOutputStream.write(bytes);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    C4860d.m13849a(th);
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
                                        } catch (Throwable th3) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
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
                } catch (Throwable th5) {
                    th = th5;
                    channel = null;
                    fileOutputStream = null;
                }
            } catch (Throwable th6) {
                C4860d.m13849a(th6);
            }
        } catch (Throwable th7) {
            C4860d.m13849a(th7);
        }
    }

    /* renamed from: c */
    public static String m13702c(Context context) {
        try {
            if (context.checkPermission("android.permission.READ_EXTERNAL_STORAGE", Process.myPid(), Process.myUid()) == -1) {
                return "";
            }
            File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "backups/.gdidv");
            if (fileM12029a == null) {
                return null;
            }
            FileReader fileReader = new FileReader(fileM12029a);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    fileReader.close();
                    return sb.toString();
                }
                sb.append(line);
            }
        } catch (Throwable th) {
            C4860d.m13849a(th);
            return null;
        }
    }
}
