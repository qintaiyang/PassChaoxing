package com.reconova.utils;

import android.content.Context;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class FileTool {
    private static final String TAG = "FileTool";

    public static void copyFile(String str, String str2) throws Throwable {
        copyFile(new File(str), new File(str2));
    }

    public static void copyAssetFiles2(Context context, String str) throws IOException {
        File file = new File(str + "/assets/rw_models");
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            String[] list = context.getResources().getAssets().list("rw_models");
            if (list != null) {
                for (String str2 : list) {
                    copyOneAssetFile(context, str, "rw_models/" + str2);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private static void copyOneAssetFile(Context context, String str, String str2) throws IOException {
        String str3 = str + "/assets/" + str2;
        if (new File(str3).exists()) {
            return;
        }
        try {
            InputStream inputStreamOpen = context.getResources().getAssets().open(str2);
            FileOutputStream fileOutputStream = new FileOutputStream(str3);
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = inputStreamOpen.read(bArr);
                if (i11 == -1) {
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public static void deleteFiles(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            deleteFiles(file2);
        }
    }

    public static String getCurrentTime() {
        return new SimpleDateFormat("MM月dd日 HH:mm ").format(new Date(System.currentTimeMillis()));
    }

    public static void copyFile(File file, File file2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
            try {
                byte[] bArr = new byte[BmLocated.HALF_LEFT_TOP];
                while (true) {
                    int i11 = bufferedInputStream2.read(bArr);
                    if (i11 != -1) {
                        bufferedOutputStream.write(bArr, 0, i11);
                    } else {
                        bufferedOutputStream.flush();
                        bufferedInputStream2.close();
                        bufferedOutputStream.close();
                        return;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                if (bufferedOutputStream != null) {
                    bufferedOutputStream.close();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedOutputStream = null;
        }
    }
}
