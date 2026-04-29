package com.coralline.sea01;

import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.p0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25343p0 {

    /* renamed from: a */
    public static int f96461a;

    static {
        new HashSet();
        f96461a = 1;
    }

    /* renamed from: b */
    public static String m103595b(String str) throws IOException {
        byte[] bArrDecode = Base64.decode(str, 2);
        Inflater inflater = new Inflater();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArrDecode.length);
        try {
            try {
                byte[] bArr = new byte[1024];
                inflater.setInput(bArrDecode);
                while (!inflater.finished()) {
                    byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
                }
                bArrDecode = byteArrayOutputStream.toByteArray();
            } catch (DataFormatException e11) {
                e11.printStackTrace();
            }
            try {
                byteArrayOutputStream.close();
                inflater.end();
            } catch (Exception unused) {
            }
            return new String(bArrDecode);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
                inflater.end();
            } catch (Exception unused2) {
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static String m103594a(String str) throws IOException {
        int i11;
        byte[] bytes = str.getBytes();
        byte[] byteArray = new byte[0];
        if (bytes == null) {
            byteArray = null;
        } else {
            try {
                if (bytes.length <= 1024) {
                    i11 = 1;
                } else if (bytes.length <= 5) {
                    i11 = 5;
                } else {
                    i11 = 9;
                }
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length);
                Deflater deflater = new Deflater(i11);
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                deflaterOutputStream.write(bytes);
                deflaterOutputStream.close();
                deflater.end();
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException unused) {
            }
        }
        if (byteArray == null) {
            return null;
        }
        return Base64.encodeToString(byteArray, 2);
    }
}
