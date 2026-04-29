package p621hb;

import android.app.Application;
import com.chaoxing.facedetection.p211rw.C6878R;
import com.chaoxing.library.app.C8104e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hb.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33618a {

    /* renamed from: a */
    public static final int f128431a = 1000;

    /* renamed from: b */
    public static final int f128432b = 1001;

    /* renamed from: c */
    public static final int f128433c = 1002;

    /* renamed from: d */
    public static final int f128434d = 1003;

    /* renamed from: e */
    public static final int f128435e = 2000;

    /* renamed from: f */
    public static final int f128436f = 2001;

    /* renamed from: a */
    public static String m135935a(int i11) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        switch (i11) {
            case 1001:
                return applicationM30979m.getString(C6878R.string.face_no_face_detected);
            case 1002:
                return applicationM30979m.getString(C6878R.string.face_only_one_person);
            case 1003:
                return applicationM30979m.getString(C6878R.string.face_move_face_into_circle);
            default:
                return "";
        }
    }
}
