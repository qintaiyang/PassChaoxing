package v00;

import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import kotlin.jvm.internal.C35645f0;
import okhttp3.Callback;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40601a implements Callback {
    /* renamed from: b */
    public abstract void mo164263b(RKConfErrorCode rKConfErrorCode);

    /* renamed from: a */
    public final void m165226a(int i11) {
        if (i11 == 1001) {
            RKConfErrorCode PARAMS_ERROR = RKConfErrorCode.PARAMS_ERROR;
            C35645f0.m144275o(PARAMS_ERROR, "PARAMS_ERROR");
            mo164263b(PARAMS_ERROR);
            return;
        }
        if (i11 == 4010) {
            RKConfErrorCode KICKEDUSER_CANNOT_JOIN = RKConfErrorCode.KICKEDUSER_CANNOT_JOIN;
            C35645f0.m144275o(KICKEDUSER_CANNOT_JOIN, "KICKEDUSER_CANNOT_JOIN");
            mo164263b(KICKEDUSER_CANNOT_JOIN);
            return;
        }
        if (i11 == 1007) {
            RKConfErrorCode SESSION_UNVALID = RKConfErrorCode.SESSION_UNVALID;
            C35645f0.m144275o(SESSION_UNVALID, "SESSION_UNVALID");
            mo164263b(SESSION_UNVALID);
            return;
        }
        if (i11 == 1008) {
            RKConfErrorCode CLIENTKEY_AUTH_FAILED = RKConfErrorCode.CLIENTKEY_AUTH_FAILED;
            C35645f0.m144275o(CLIENTKEY_AUTH_FAILED, "CLIENTKEY_AUTH_FAILED");
            mo164263b(CLIENTKEY_AUTH_FAILED);
        } else if (i11 == 4002) {
            RKConfErrorCode ROOM_NOT_EXIST = RKConfErrorCode.ROOM_NOT_EXIST;
            C35645f0.m144275o(ROOM_NOT_EXIST, "ROOM_NOT_EXIST");
            mo164263b(ROOM_NOT_EXIST);
        } else if (i11 != 4003) {
            RKConfErrorCode FAILURE_NO_REASON = RKConfErrorCode.FAILURE_NO_REASON;
            C35645f0.m144275o(FAILURE_NO_REASON, "FAILURE_NO_REASON");
            mo164263b(FAILURE_NO_REASON);
        } else {
            RKConfErrorCode UN_MEETING_USER = RKConfErrorCode.UN_MEETING_USER;
            C35645f0.m144275o(UN_MEETING_USER, "UN_MEETING_USER");
            mo164263b(UN_MEETING_USER);
        }
    }
}
