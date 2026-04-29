package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_COURSE_CHAT")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23016z extends AbstractC22898a {
    public C23016z(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        ChatCourseInfo chatCourseInfo;
        if (!C26117w.m106867s(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("courseChatInfo");
                if (jSONObjectOptJSONObject != null) {
                    chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), ChatCourseInfo.class);
                } else {
                    chatCourseInfo = null;
                }
                if (chatCourseInfo == null) {
                    return;
                }
                Intent intent = new Intent(m91909j(), (Class<?>) CourseChatActivity.class);
                intent.putExtra("chatCourseInfo", chatCourseInfo);
                intent.putExtra("imGroupName", chatCourseInfo.getChatid());
                long jOptLong = jSONObject.optLong("loadTimestamp", 0L);
                if (jOptLong > 0) {
                    intent.putExtra("firstMsgTime", jOptLong);
                }
                intent.putExtra(C10883e.f36843a, C10883e.f36826J);
                this.f84530a.startActivity(intent);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
