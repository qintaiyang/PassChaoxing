package com.reconova.facesdk.util;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AssetFileUtil {
    private static final String TAG = "AssetFileExtraction";

    public static void extract(Context context, String str, String str2) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2;
        InputStream inputStream;
        Log.d(TAG, "extract: dst dir " + str2);
        AssetManager assets = context.getResources().getAssets();
        for (String str3 : assets.list(str)) {
            Log.d(TAG, str3);
            if (assets.list(str + "/" + str3).length > 0) {
                extract(context, str + "/" + str3, str2 + "/" + str3);
            } else {
                InputStream inputStream2 = null;
                try {
                    InputStream inputStreamOpen = assets.open(str + "/" + str3);
                    try {
                        File file = new File(str2, str3);
                        if (file.getParentFile() != null && !file.getParentFile().exists()) {
                            file.getParentFile().mkdirs();
                        }
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i11 = inputStreamOpen.read(bArr);
                                if (i11 == -1) {
                                    break;
                                } else {
                                    bufferedOutputStream.write(bArr, 0, i11);
                                }
                            }
                            CloseUtil.close(inputStreamOpen);
                            CloseUtil.close(bufferedOutputStream);
                        } catch (Exception e11) {
                            inputStream = inputStreamOpen;
                            bufferedOutputStream2 = bufferedOutputStream;
                            e = e11;
                            inputStream2 = inputStream;
                            try {
                                e.printStackTrace();
                                CloseUtil.close(inputStream2);
                                CloseUtil.close(bufferedOutputStream2);
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedOutputStream = bufferedOutputStream2;
                                CloseUtil.close(inputStream2);
                                CloseUtil.close(bufferedOutputStream);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream2 = inputStreamOpen;
                            CloseUtil.close(inputStream2);
                            CloseUtil.close(bufferedOutputStream);
                            throw th;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        inputStream = inputStreamOpen;
                        bufferedOutputStream2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    bufferedOutputStream2 = null;
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = null;
                }
            }
        }
    }

    public static String[] list(Context context, String str) throws IOException {
        return context.getResources().getAssets().list(str);
    }

    public static String readFileContent(Context context, String str, String str2) throws Throwable {
        InputStream inputStreamOpen = context.getResources().getAssets().open(str + "/" + str2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(inputStreamOpen);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = bufferedInputStream2.read(bArr);
                    if (i11 != -1) {
                        byteArrayOutputStream.write(bArr, 0, i11);
                    } else {
                        CloseUtil.close(bufferedInputStream2);
                        return new String(byteArrayOutputStream.toByteArray());
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                CloseUtil.close(bufferedInputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
