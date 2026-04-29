package com.baidu.mapsdkplatform.comapi.commonutils;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.baidu.mapsdkplatform.comapi.commonutils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4978a {

    /* renamed from: a */
    private static final boolean f13926a = true;

    /* renamed from: a */
    public static Bitmap m14851a(String str, Context context) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            if (inputStreamOpen != null) {
                return NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpen);
            }
            return null;
        } catch (Exception unused) {
            return NBSBitmapFactoryInstrumentation.decodeFile(m14852a("assets/" + str, str, context));
        }
    }

    /* renamed from: a */
    private static String m14852a(String str, String str2, Context context) throws Throwable {
        String packageCodePath;
        ZipFile zipFile;
        File file;
        File file2;
        ZipEntry entry;
        StringBuilder sb2 = new StringBuilder(context.getFilesDir().getAbsolutePath());
        if (f13926a) {
            packageCodePath = context.getPackageCodePath();
        } else {
            packageCodePath = "";
        }
        ZipFile zipFile2 = null;
        try {
            try {
                try {
                    zipFile = new ZipFile(packageCodePath);
                } catch (IOException unused) {
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            int iLastIndexOf = str2.lastIndexOf("/");
            if (iLastIndexOf > 0) {
                file = new File(context.getFilesDir().getAbsolutePath());
                String strSubstring = str2.substring(0, iLastIndexOf);
                file2 = new File(file.getAbsolutePath() + "/" + strSubstring, str2.substring(iLastIndexOf + 1, str2.length()));
            } else {
                file = new File(context.getFilesDir(), "assets");
                file2 = new File(file.getAbsolutePath(), str2);
            }
            file.mkdirs();
            entry = zipFile.getEntry(str);
        } catch (Exception e12) {
            e = e12;
            zipFile2 = zipFile;
            Log.e(C4978a.class.getSimpleName(), "copyAssetsError", e);
            if (zipFile2 != null) {
                zipFile2.close();
            }
            return sb2.toString();
        } catch (Throwable th3) {
            th = th3;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        if (entry == null) {
            try {
                zipFile.close();
            } catch (IOException unused3) {
            }
            return null;
        }
        m14853a(zipFile.getInputStream(entry), new FileOutputStream(file2));
        sb2.append("/");
        sb2.append(str);
        zipFile.close();
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m14853a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i11);
                }
            } finally {
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused2) {
        }
    }
}
