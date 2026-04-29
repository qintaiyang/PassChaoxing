package p652ib;

import androidx.annotation.NonNull;
import com.sensetime.senseid.ErrorCode;
import com.sensetime.senseid.Message;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ib.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33941a {
    /* renamed from: a */
    public static String m137072a(@NonNull Message message) {
        int actionType = message.getActionType();
        if (actionType != 0) {
            if (actionType != 1) {
                if (actionType != 2) {
                    if (actionType != 3) {
                        if (actionType != 4) {
                            return "";
                        }
                        return "请上下点头";
                    }
                    return "请缓慢摇头";
                }
                return "请缓慢张嘴";
            }
            return "请连续眨眼";
        }
        if (message.getColor() >= 0) {
            return "请保持不动";
        }
        return "请面向屏幕";
    }

    /* renamed from: b */
    public static String m137073b(int i11) {
        switch (i11) {
            case ErrorCode.FACE_NOT_FORWARD /* -131082 */:
                return "请正视屏幕";
            case ErrorCode.FACE_OCCLUSION /* -131081 */:
                return "请正视屏幕，勿遮挡面部";
            case ErrorCode.FACE_LOW_QUALITY /* -131080 */:
                return "请保持不动";
            case ErrorCode.FACE_TOO_SMALL /* -131079 */:
                return "请靠近一点";
            case ErrorCode.FACE_NOT_IN_ROI /* -131078 */:
                return "请保持人脸在检测框内";
            case ErrorCode.MULTIPLE_FACES /* -131077 */:
                return "请保持检测框内只有一个人脸";
            default:
                return "请面向屏幕";
        }
    }
}
