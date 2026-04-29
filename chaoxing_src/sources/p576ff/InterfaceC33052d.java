package p576ff;

import android.content.Context;
import com.chaoxing.mobile.chat.rtc.EaseCallKit;
import com.chaoxing.mobile.chat.rtc.base.EaseCallEndReason;
import com.chaoxing.mobile.chat.rtc.base.EaseCallType;
import com.chaoxing.mobile.chat.rtc.base.SdkType;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ff.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC33052d {
    /* renamed from: a */
    void mo32897a(String channelName, String userName, int uid, InterfaceC33055g callback);

    /* renamed from: b */
    void mo32898b();

    /* renamed from: c */
    void mo32899c(Context context, String[] users, JSONObject ext);

    /* renamed from: d */
    void mo32900d(String userId, String channelName, String agoraAppId, InterfaceC33053e callback);

    /* renamed from: e */
    void mo32901e(EaseCallKit.EaseCallError type, int errorCode, String description);

    /* renamed from: f */
    void mo32902f(SdkType sdkType, EaseCallType callType, String userId, JSONObject ext);

    /* renamed from: g */
    void mo32903g(EaseCallType callType, String channelName, EaseCallEndReason reason, long callTime);
}
