package com.chaoxing.mobile.webapp.jsprotocal.notice;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Parcelable;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8751n;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LesssonOnlineActivitySw;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p514df.C32548f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEND_AFFAIR")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23147o extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.notice.o$a */
    public class a extends C2815a<ArrayList<Attachment>> {
        public a() {
        }
    }

    public C23147o(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws ClassNotFoundException {
        ChatCourseInfo chatCourseInfo;
        Intent intent;
        ComponentName callingActivity;
        if (!C26117w.m106867s(value)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                Gson gsonM166798a = C41243d.m166798a();
                Type typeM2969g = new a().m2969g();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extraInfo");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt = jSONObjectOptJSONObject.optInt("status");
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("sendMessage");
                    EventBus.getDefault().post(new C32548f(iOptInt));
                    if (iOptInt == 1 || iOptInt == 2) {
                        EventBus.getDefault().post(new C40753p());
                    }
                    if (iOptInt != 0) {
                        if (iOptInt != 2) {
                            if (iOptInt2 == 1) {
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                ArrayList<? extends Parcelable> arrayList = (ArrayList) gsonM166798a.m107936s(jSONObject.optJSONArray("message").toString(), typeM2969g);
                boolean zOptBoolean = jSONObject.optBoolean("openChatView", true);
                if (zOptBoolean && (callingActivity = this.f84530a.getCallingActivity()) != null) {
                    Class<?> cls = Class.forName(callingActivity.getClassName());
                    if (ChattingActivity.class.isAssignableFrom(cls) || LesssonOnlineActivitySw.class.isAssignableFrom(cls)) {
                        Intent intent2 = new Intent();
                        if (arrayList != null) {
                            intent2.putParcelableArrayListExtra("attachmentList", arrayList);
                        }
                        this.f84530a.setResult(-1, intent2);
                        this.f84530a.finish();
                        return;
                    }
                }
                int intExtra = this.f84530a.getIntent().getIntExtra(C10883e.f36843a, 0);
                String strOptString = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("courseChatInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    chatCourseInfo = (ChatCourseInfo) gsonM166798a.m107935r(jSONObjectOptJSONObject2.toString(), ChatCourseInfo.class);
                } else {
                    chatCourseInfo = null;
                }
                if (chatCourseInfo != null && !C26117w.m106867s(chatCourseInfo.getChatid())) {
                    intent = new Intent(m91909j(), (Class<?>) CourseChatActivity.class);
                    intent.putExtra("chatCourseInfo", chatCourseInfo);
                    if (C26117w.m106867s(strOptString)) {
                        strOptString = chatCourseInfo.getChatid();
                    }
                    intent.putExtra("imGroupName", strOptString);
                } else {
                    if (C26117w.m106867s(strOptString)) {
                        return;
                    }
                    Intent intent3 = new Intent(m91909j(), (Class<?>) ChattingActivity.class);
                    if (strOptString.length() < 13) {
                        intent3.putExtra("imUsername", strOptString);
                    } else {
                        intent3.putExtra("imGroupName", strOptString);
                    }
                    intent = intent3;
                }
                if (arrayList != null) {
                    Iterator<? extends Parcelable> it = arrayList.iterator();
                    while (it.hasNext()) {
                        AttChatCourse att_chat_course = ((Attachment) it.next()).getAtt_chat_course();
                        if (att_chat_course != null && att_chat_course.getType() == 5) {
                            C8751n.m33614L(m91909j()).m33691x0(strOptString, true, chatCourseInfo);
                        }
                    }
                }
                if (!zOptBoolean && arrayList != null) {
                    new C8722h0(this.f84530a).m33446g(strOptString, true, arrayList);
                    return;
                }
                intent.putExtra(C10883e.f36843a, intExtra);
                intent.putExtra(C10883e.f36845b, C10883e.f36881t);
                if (arrayList != null) {
                    intent.putParcelableArrayListExtra("attachmentList", arrayList);
                }
                this.f84530a.startActivity(intent);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }
}
