package p766mb;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Base64;
import com.chaoxing.facedetection.p211rw.util.C6894e;
import com.chaoxing.facedetection.sensetime.bean.SenseImage;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33959e;
import java.io.File;
import p713kb.C35296a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: mb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37724b {
    /* renamed from: b */
    public static String m155200b(SenseImage senseImage, File file) {
        Bitmap bitmapDecodeByteArray = null;
        try {
            try {
                byte[] bArrDecode = Base64.decode(senseImage.getImage(), 0);
                bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } catch (Exception e11) {
                e11.printStackTrace();
                if (bitmapDecodeByteArray == null) {
                    return "";
                }
            }
            if (C33959e.m137124e(bitmapDecodeByteArray, file, Bitmap.CompressFormat.JPEG, 70)) {
                String absolutePath = file.getAbsolutePath();
                if (bitmapDecodeByteArray != null) {
                    bitmapDecodeByteArray.recycle();
                }
                return absolutePath;
            }
            if (bitmapDecodeByteArray == null) {
                return "";
            }
            bitmapDecodeByteArray.recycle();
            return "";
        } catch (Throwable th2) {
            if (bitmapDecodeByteArray != null) {
                bitmapDecodeByteArray.recycle();
            }
            throw th2;
        }
    }

    /* renamed from: c */
    public static String m155201c(C35296a c35296a, File file) {
        Bitmap bitmapM25373a = null;
        try {
            try {
                bitmapM25373a = C6894e.m25373a(c35296a.f133294a, c35296a.f133295b, c35296a.f133296c, c35296a.f133297d, c35296a.f133298e);
            } catch (Exception e11) {
                e11.printStackTrace();
                if (bitmapM25373a == null) {
                    return "";
                }
            }
            if (C33959e.m137124e(bitmapM25373a, file, Bitmap.CompressFormat.JPEG, 70)) {
                String absolutePath = file.getAbsolutePath();
                if (bitmapM25373a != null) {
                    bitmapM25373a.recycle();
                }
                return absolutePath;
            }
            if (bitmapM25373a == null) {
                return "";
            }
            bitmapM25373a.recycle();
            return "";
        } catch (Throwable th2) {
            if (bitmapM25373a != null) {
                bitmapM25373a.recycle();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static File m155199a(Context context) {
        File file;
        if (context.getExternalCacheDir() != null) {
            file = new File(context.getExternalCacheDir(), "face_sense_detect_picture");
        } else {
            file = new File(context.getCacheDir(), "face_sense_detect_picture");
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }
}
