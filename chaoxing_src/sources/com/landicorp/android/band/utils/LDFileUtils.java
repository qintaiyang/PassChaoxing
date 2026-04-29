package com.landicorp.android.band.utils;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDFileUtils {
    public static String getFileNameWithExt(String str) {
        return new File(str).getName();
    }

    public static String getFileNameWithNOExt(String str) {
        String name = new File(str).getName();
        return name.substring(0, name.length() - name.substring(name.lastIndexOf(C3734b.f7400h)).length());
    }

    public static byte[] readFile2Bytes(String str) {
        try {
            return readInputStream2Bytes(new FileInputStream(str));
        } catch (FileNotFoundException unused) {
            return null;
        }
    }

    public static byte[] readInputStream2Bytes(InputStream inputStream) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception unused) {
            return null;
        }
    }
}
