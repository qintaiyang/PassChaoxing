package com.chaoxing.libspeechrecognizer;

import android.media.AmrInputStream;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.kvh.media.amr.AmrEncoder;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8183g {
    /* renamed from: b */
    public static void m31379b(InputStream inputStream, OutputStream outputStream, boolean z11) throws IOException {
        try {
            AmrEncoder.init(0);
            if (!z11) {
                outputStream.write(new byte[]{35, ISO7816.INS_VERIFY_21, 65, 77, 82, 10});
            }
            byte[] bArr = new byte[320];
            while (inputStream.read(bArr, 0, 320) > 0) {
                short[] sArr = new short[160];
                ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
                byte[] bArr2 = new byte[320];
                int iEncode = AmrEncoder.encode(AmrEncoder.Mode.MR122.ordinal(), sArr, bArr2);
                if (iEncode > 0) {
                    byte[] bArr3 = new byte[iEncode];
                    System.arraycopy(bArr2, 0, bArr3, 0, iEncode);
                    outputStream.write(bArr3, 0, iEncode);
                }
            }
            AmrEncoder.exit();
            outputStream.close();
            inputStream.close();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m31378a(File file, File file2) throws IOException {
        try {
            m31379b(new FileInputStream(file), new FileOutputStream(file2), false);
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m31380c(File file, File file2) throws IOException {
        try {
            C8182f c8182f = new C8182f(file);
            m31382e(c8182f, file2);
            c8182f.close();
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m31382e(InputStream inputStream, File file) throws IOException {
        try {
            AmrInputStream amrInputStream = new AmrInputStream(inputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            fileOutputStream.write(35);
            fileOutputStream.write(33);
            fileOutputStream.write(65);
            fileOutputStream.write(77);
            fileOutputStream.write(82);
            fileOutputStream.write(10);
            while (true) {
                int i11 = amrInputStream.read(bArr);
                if (i11 <= 0) {
                    fileOutputStream.close();
                    amrInputStream.close();
                    return;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m31381d(File file, File file2) throws IOException {
        m31378a(file, file2);
    }
}
