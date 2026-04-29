package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.clientreport.manager.C31821a;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bl */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31907bl {
    /* renamed from: a */
    public static String m128798a() {
        return Build.VERSION.RELEASE + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL;
    }

    @TargetApi(9)
    /* renamed from: a */
    public static byte[] m128805a(String str) {
        byte[] bArrCopyOf = Arrays.copyOf(C31893ay.m128721a(str), 16);
        bArrCopyOf[0] = 68;
        bArrCopyOf[15] = 84;
        return bArrCopyOf;
    }

    /* renamed from: a */
    public static String m128799a(Context context) {
        String strM128809a = C31908bm.m128807a(context).m128809a("sp_client_report_status", "sp_client_report_key", "");
        if (!TextUtils.isEmpty(strM128809a)) {
            return strM128809a;
        }
        String strM128759a = C31897bb.m128759a(20);
        C31908bm.m128807a(context).m128811a("sp_client_report_status", "sp_client_report_key", strM128759a);
        return strM128759a;
    }

    /* renamed from: a */
    public static boolean m128803a(Context context) {
        return context.getApplicationContext().getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode >= 108;
    }

    /* renamed from: a */
    public static void m128800a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.xmsf.push.XMSF_UPLOAD_ACTIVE");
        intent.putExtra("pkgname", context.getPackageName());
        intent.putExtra("category", "category_client_report_data");
        intent.putExtra("name", "quality_support");
        intent.putExtra("data", str);
        context.sendBroadcast(intent, "com.xiaomi.xmsf.permission.USE_XMSF_UPLOAD");
    }

    /* renamed from: a */
    public static void m128802a(Context context, List<String> list) {
        if (list == null || list.size() <= 0 || !m128803a(context)) {
            return;
        }
        for (String str : list) {
            if (!TextUtils.isEmpty(str)) {
                m128800a(context, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m128801a(Context context, String str, String str2) throws Throwable {
        File file;
        RandomAccessFile randomAccessFile;
        Exception e11;
        if (context == null || str == null || str2 == null) {
            return;
        }
        File file2 = new File(context.getFilesDir(), str2);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(context.getFilesDir(), str);
        if (!file3.exists()) {
            file3.mkdirs();
            return;
        }
        File[] fileArrListFiles = file3.listFiles(new FilenameFilter() { // from class: com.xiaomi.push.bl.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file4, String str3) {
                if (!TextUtils.isEmpty(str3) && !str3.toLowerCase().endsWith(".lock")) {
                    return true;
                }
                return false;
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileLock fileLockLock = null;
        RandomAccessFile randomAccessFile2 = null;
        File file4 = null;
        for (File file5 : fileArrListFiles) {
            if (file5 != null) {
                try {
                } catch (Exception e12) {
                    file = file4;
                    randomAccessFile = randomAccessFile2;
                    e11 = e12;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (!TextUtils.isEmpty(file5.getAbsolutePath())) {
                    file = new File(file5.getAbsolutePath() + ".lock");
                    try {
                        C32217w.m131253a(file);
                        randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            try {
                                fileLockLock = randomAccessFile.getChannel().lock();
                                File file6 = new File(file2.getAbsolutePath() + File.separator + file5.getName() + jCurrentTimeMillis);
                                try {
                                    C32217w.m131256b(file5, file6);
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                    file5.delete();
                                    file6.delete();
                                }
                                file5.delete();
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e14) {
                                        AbstractC31818b.m128231a(e14);
                                    }
                                }
                                C32217w.m131249a(randomAccessFile);
                            } catch (Exception e15) {
                                e11 = e15;
                                AbstractC31818b.m128231a(e11);
                                if (fileLockLock != null && fileLockLock.isValid()) {
                                    try {
                                        fileLockLock.release();
                                    } catch (IOException e16) {
                                        AbstractC31818b.m128231a(e16);
                                    }
                                }
                                C32217w.m131249a(randomAccessFile);
                                if (file != null) {
                                    file.delete();
                                }
                                randomAccessFile2 = randomAccessFile;
                                file4 = file;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            randomAccessFile2 = randomAccessFile;
                            file4 = file;
                            if (fileLockLock != null && fileLockLock.isValid()) {
                                try {
                                    fileLockLock.release();
                                } catch (IOException e17) {
                                    AbstractC31818b.m128231a(e17);
                                }
                            }
                            C32217w.m131249a(randomAccessFile2);
                            if (file4 != null) {
                                file4.delete();
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Exception e18) {
                        randomAccessFile = randomAccessFile2;
                        e11 = e18;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    file.delete();
                    randomAccessFile2 = randomAccessFile;
                    file4 = file;
                } else {
                    if (fileLockLock != null && fileLockLock.isValid()) {
                        try {
                            fileLockLock.release();
                        } catch (IOException e19) {
                            AbstractC31818b.m128231a(e19);
                        }
                    }
                    C32217w.m131249a(randomAccessFile2);
                    if (file4 == null) {
                        file4.delete();
                    }
                }
            } else {
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                C32217w.m131249a(randomAccessFile2);
                if (file4 == null) {
                }
            }
        }
    }

    /* renamed from: a */
    public static boolean m128804a(Context context, String str) {
        File file = new File(str);
        long maxFileLength = C31821a.m128246a(context).m128261a().getMaxFileLength();
        if (file.exists()) {
            try {
                return file.length() <= maxFileLength;
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
                return false;
            }
        }
        C32217w.m131253a(file);
        return true;
    }

    /* renamed from: a */
    public static File[] m128806a(Context context, String str) {
        return new File(context.getFilesDir(), str).listFiles(new FilenameFilter() { // from class: com.xiaomi.push.bl.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                if (!TextUtils.isEmpty(str2) && !str2.toLowerCase().endsWith(".lock")) {
                    return true;
                }
                return false;
            }
        });
    }
}
