package com.chaoxing.mobile.webapp.jsprotocal.note;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.p217ui.ChattingForSearchActivity;
import com.chaoxing.mobile.chat.p217ui.CourseChatForSearchActivity;
import com.chaoxing.mobile.chat.p217ui.MsgRecordSearchResultActivity;
import com.chaoxing.mobile.chat.viewmodel.MessageSearchViewModel;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_CONVERSATION_CHAT_RECORD")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.note.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23111e extends AbstractC22898a {

    /* renamed from: k */
    public String f85275k;

    /* renamed from: l */
    public MessageSearchViewModel f85276l;

    /* renamed from: G */
    public final void m92635G(String jsonNoteInfo) {
        Intent intent;
        try {
            C6335d.m22919d().m23008u().mo22909i(this.f85275k, "openMessageSearchResult = " + jsonNoteInfo);
            JSONObject jSONObject = new JSONObject(jsonNoteInfo);
            String strOptString = jSONObject.optString("conversationId", "");
            String strOptString2 = jSONObject.optString("searchWords", "");
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(strOptString);
            if (conversation == null) {
                C6335d.m22919d().m23008u().mo22907e(this.f84532c, "conversation is null = " + strOptString);
                return;
            }
            List<EMMessage> listSearchMsgFromDB = conversation.searchMsgFromDB(strOptString2, 10000 + System.currentTimeMillis(), 200, (String) null, EMConversation.EMSearchDirection.UP);
            if (listSearchMsgFromDB != null && listSearchMsgFromDB.size() != 0) {
                if (this.f85276l == null) {
                    this.f85276l = new MessageSearchViewModel(m91909j().getApplication());
                }
                List<MessageSearchResult> listM38363i = this.f85276l.m38363i(listSearchMsgFromDB, strOptString2);
                if (listM38363i != null && listM38363i.size() != 0) {
                    MessageSearchResult messageSearchResult = listM38363i.get(0);
                    if (messageSearchResult.getListMsg().size() > 1) {
                        Intent intent2 = new Intent(this.f84530a, (Class<?>) MsgRecordSearchResultActivity.class);
                        intent2.putExtra("kw", strOptString2);
                        intent2.putExtra("messageSearchResult", messageSearchResult);
                        this.f84530a.startActivity(intent2);
                        return;
                    }
                    int conversationType = messageSearchResult.getConversationType();
                    ChatCourseInfo chatCourseInfo = messageSearchResult.getChatCourseInfo();
                    if (chatCourseInfo != null) {
                        intent = new Intent(this.f84530a, (Class<?>) CourseChatForSearchActivity.class);
                        intent.putExtra("chatCourseInfo", chatCourseInfo);
                    } else {
                        intent = new Intent(this.f84530a, (Class<?>) ChattingForSearchActivity.class);
                    }
                    if (conversationType == 1 || conversationType == 2) {
                        intent.putExtra("imGroupName", messageSearchResult.getId());
                    } else {
                        intent.putExtra("imUsername", messageSearchResult.getId());
                    }
                    intent.putExtra("firstMsgTime", messageSearchResult.getLastMsgTime());
                    intent.putExtra("kw", strOptString2);
                    intent.putExtra(C10883e.f36843a, C10883e.f36829M);
                    this.f84530a.startActivity(intent);
                    return;
                }
                C6335d.m22919d().m23008u().mo22907e(this.f84532c, "handleMsgSearchResult is null = " + strOptString);
                return;
            }
            C6335d.m22919d().m23008u().mo22907e(this.f84532c, "searchMsgFromDB is null = " + strOptString);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(this.f84532c, "openMessageSearchResult e = " + e11);
        }
    }

    public C23111e(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85275k = "ClientOpenConversationChatRecord";
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92635G(value);
    }
}
