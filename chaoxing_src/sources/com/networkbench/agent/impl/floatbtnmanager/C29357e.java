package com.networkbench.agent.impl.floatbtnmanager;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.session.screen.NBSBitmapBean;
import com.networkbench.agent.impl.session.screen.NBSBitmapBeansControl;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29357e {
    /* renamed from: a */
    private static boolean m118168a() {
        return Environment.getExternalStorageState() != null && Environment.getExternalStorageState().equals("mounted");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m118170b(File file, File file2) throws IOException {
        FileOutputStream fileOutputStream;
        FileChannel channel;
        FileChannel channel2;
        long j11;
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    channel2 = fileInputStream2.getChannel();
                    try {
                        channel = fileOutputStream.getChannel();
                        try {
                            long size = channel2.size();
                            for (long jTransferFrom = 0; jTransferFrom < size; jTransferFrom += channel.transferFrom(channel2, jTransferFrom, j11)) {
                                j11 = size - jTransferFrom;
                                if (j11 > 52428800) {
                                    j11 = 52428800;
                                }
                            }
                            m118163a(channel);
                            m118163a(fileOutputStream);
                            m118163a(channel2);
                            m118163a(fileInputStream2);
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            try {
                                C29245h.m117475c("doCopyFile has an error : ", th);
                                if (file.length() == file2.length()) {
                                }
                            } finally {
                                m118163a(channel);
                                m118163a(fileOutputStream);
                                m118163a(channel2);
                                m118163a(fileInputStream);
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        channel = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    channel = null;
                    channel2 = channel;
                    fileInputStream = fileInputStream2;
                    C29245h.m117475c("doCopyFile has an error : ", th);
                    if (file.length() == file2.length()) {
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
                channel = null;
            }
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            channel = null;
            channel2 = null;
        }
        if (file.length() == file2.length()) {
            return;
        }
        throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "'");
    }

    /* renamed from: a */
    public static String m118161a(Context context) {
        if (context != null) {
            if (m118168a() && context.getExternalFilesDir("") != null) {
                return context.getExternalFilesDir("").getAbsolutePath();
            }
            return context.getFilesDir().getAbsolutePath();
        }
        throw new NullPointerException("context is null point");
    }

    /* renamed from: a */
    public static void m118166a(String str, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (Exception unused) {
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    public static void m118165a(File file, String str) {
        try {
            File file2 = new File(m118169b(str));
            if (!file2.exists()) {
                file2.mkdir();
                Logger.debug("DirManager", "newBitmapBean.bitMapPath  mkdir  ");
            }
            m118164a(file, new File(file2, str + ".webp"));
            Logger.debug("DirManager", "bitmapBean testFile : " + new File(m118162a(str)).length());
        } catch (IOException unused) {
        }
    }

    /* renamed from: a */
    public static void m118167a(String str, NBSBitmapBean nBSBitmapBean) throws Throwable {
        File file;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file2 = new File(str);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file = new File(str, System.currentTimeMillis() + ".webp");
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception unused) {
                return;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            nBSBitmapBean.getImage_data().compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream);
            fileOutputStream.flush();
            nBSBitmapBean.setBitMapPath(file.getPath());
            nBSBitmapBean.deletBitMap();
            NBSBitmapBeansControl.getInstance().setLastBean(nBSBitmapBean);
            C29680ae.m119551a(nBSBitmapBean);
            fileOutputStream.close();
        } catch (Exception unused3) {
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            fileOutputStream2 = fileOutputStream;
            th = th3;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception unused4) {
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    public static String m118169b(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m118161a(C29705p.m119822v().m119833K()));
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("tingyunScreen");
        sb2.append(str2);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: a */
    public static void m118164a(File file, File file2) throws IOException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 != null) {
            if (file.exists()) {
                if (!file.isDirectory()) {
                    if (!file.getCanonicalPath().equals(file2.getCanonicalPath())) {
                        if (file2.getParentFile() != null && !file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
                            throw new IOException("Destination '" + file2 + "' directory cannot be created");
                        }
                        if (file2.exists() && !file2.canWrite()) {
                            throw new IOException("Destination '" + file2 + "' exists but is read-only");
                        }
                        m118170b(file, file2);
                        return;
                    }
                    throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
                }
                throw new IOException("Source '" + file + "' exists but is a directory");
            }
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        throw new NullPointerException("Destination must not be null");
    }

    /* renamed from: a */
    public static String m118162a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m118161a(C29705p.m119822v().m119833K()));
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append("tingyunScreen");
        sb2.append(str2);
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str);
        sb2.append(".webp");
        return sb2.toString();
    }

    /* renamed from: a */
    public static void m118163a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
