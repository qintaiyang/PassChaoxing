package p782nb;

import android.graphics.PointF;
import android.graphics.RectF;
import android.media.FaceDetector;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37899a {
    /* renamed from: a */
    public static RectF m155884a(FaceDetector.Face face, int i11, int i12, int i13, int i14) {
        RectF rectF = new RectF();
        if (face != null) {
            try {
                float fMax = Math.max((i13 * 1.0f) / i11, (i14 * 1.0f) / i12);
                PointF pointF = new PointF();
                face.getMidPoint(pointF);
                float fEyesDistance = face.eyesDistance();
                float f11 = pointF.x;
                rectF.left = (f11 * fMax) - fEyesDistance;
                float f12 = pointF.y;
                rectF.top = (f12 * fMax) - fEyesDistance;
                rectF.right = (f11 * fMax) + fEyesDistance;
                rectF.bottom = (f12 * fMax) + fEyesDistance;
                return rectF;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return rectF;
    }
}
