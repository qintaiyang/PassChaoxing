package p572fb;

import com.chaoxing.facedetection.FaceLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33024a {

    /* renamed from: a */
    public static FaceLog f127182a;

    /* renamed from: a */
    public static FaceLog m134255a() {
        FaceLog faceLog = f127182a;
        if (faceLog != null) {
            return faceLog.renew();
        }
        return null;
    }

    /* renamed from: b */
    public static void m134256b(FaceLog faceLog) {
        f127182a = faceLog;
    }
}
