package com.fanzhou.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.chaoxing.android.widget.C6518a;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26096b {
    /* renamed from: b */
    public static boolean m106572b(Context context, String assetsApk) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(assetsApk);
            if (inputStreamOpen == null) {
                C6518a.m23606k(context, "assets no apk").m23623s();
                return false;
            }
            File file = new File(C39258a.m159706h(context).getDirectory(), "Android/data");
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(C39258a.m159706h(context).getDirectory(), "Android/data/SpeechService.apk");
            if (!m106574d(inputStreamOpen, file2)) {
                return false;
            }
            m106571a(context, file2.getAbsolutePath());
            return true;
        } catch (IOException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m106574d(InputStream stream, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = stream.read(bArr);
                if (i11 == -1) {
                    fileOutputStream.flush();
                    try {
                        fileOutputStream.close();
                        stream.close();
                        return true;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return false;
                    }
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            try {
                fileOutputStream2.close();
                stream.close();
                return false;
            } catch (IOException e14) {
                e14.printStackTrace();
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            try {
                fileOutputStream2.close();
                stream.close();
                throw th;
            } catch (IOException e15) {
                e15.printStackTrace();
                return false;
            }
        }
    }

    /* renamed from: a */
    public static void m106571a(Context context, String apkPath) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setDataAndType(Uri.fromFile(new File(apkPath)), "application/vnd.android.package-archive");
            context.startActivity(intent);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m106573c(Context context, String url) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
