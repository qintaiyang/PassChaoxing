package com.iflytek.cloud;

import android.content.Context;
import android.graphics.Bitmap;
import com.iflytek.cloud.msc.module.z743z;
import x861x.C41338i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class FaceDetector extends z743z {

    /* renamed from: b */
    private static FaceDetector f105850b;

    /* renamed from: a */
    private C41338i f105851a;

    @Override // com.iflytek.cloud.msc.module.z743z
    public synchronized boolean destroy() {
        C41338i c41338i;
        try {
            c41338i = this.f105851a;
            synchronized (this) {
                this.f105851a = null;
            }
            return zDestroy;
        } finally {
        }
        if (c41338i != null) {
            c41338i.m167325d();
        }
        boolean zDestroy = super.destroy();
        if (zDestroy) {
            synchronized (z743z.sSync) {
                f105850b = null;
            }
        }
        return zDestroy;
    }

    public synchronized String detectARGB(Bitmap bitmap) {
        String strM167322a;
        synchronized (this) {
            try {
                C41338i c41338i = this.f105851a;
                strM167322a = c41338i != null ? c41338i.m167322a(bitmap) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM167322a;
        return strM167322a;
    }

    public synchronized String detectGray(Bitmap bitmap) {
        String strM167327f;
        synchronized (this) {
            try {
                C41338i c41338i = this.f105851a;
                strM167327f = c41338i != null ? c41338i.m167327f(bitmap) : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strM167327f;
        return strM167327f;
    }

    public synchronized String trackNV21(byte[] bArr, int i11, int i12, int i13, int i14) {
        String strM167323b;
        synchronized (this) {
            try {
                C41338i c41338i = this.f105851a;
                strM167323b = c41338i != null ? c41338i.m167323b(bArr, i11, i12, i13, i14) : null;
            } finally {
            }
        }
        return strM167323b;
        return strM167323b;
    }

    public static synchronized FaceDetector createDetector(Context context, String str) throws SpeechError {
        FaceDetector faceDetector;
        synchronized (z743z.sSync) {
            try {
                if (f105850b == null && SpeechUtility.getUtility() != null) {
                    f105850b = new FaceDetector(context);
                }
                faceDetector = f105850b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return faceDetector;
    }

    public static synchronized FaceDetector getDetector() {
        return f105850b;
    }

    private FaceDetector(Context context) throws SpeechError {
        try {
            this.f105851a = new C41338i(context, null);
        } catch (UnsatisfiedLinkError unused) {
            throw new SpeechError(ErrorCode.ERROR_UNSATISFIED_LINK);
        }
    }
}
