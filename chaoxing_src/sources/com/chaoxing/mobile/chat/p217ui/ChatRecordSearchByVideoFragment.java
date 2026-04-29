package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByPicItemBean;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import java.util.List;
import ne.C37914j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByVideoFragment extends ChatRecordSearchByPicOrVideoFragment {
    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment
    /* renamed from: E9 */
    public List<EMMessage> mo34660E9() {
        return this.f29868s.searchMsgFromDB("\\\"att_video\\\":", this.f29869t, 28, (String) null, EMConversation.EMSearchDirection.UP);
    }

    /* renamed from: H9 */
    public final ChatRecordSearchByPicItemBean m34684H9(EMMessage emMessage) {
        Attachment attachmentM156009a;
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute) || (attachmentM156009a = C37914j.m156009a(stringAttribute)) == null || attachmentM156009a.getAtt_video() == null) {
            return null;
        }
        ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean = new ChatRecordSearchByPicItemBean();
        chatRecordSearchByPicItemBean.m32381j(emMessage);
        chatRecordSearchByPicItemBean.m32385o(emMessage.getMsgTime());
        chatRecordSearchByPicItemBean.m32386p(attachmentM156009a);
        chatRecordSearchByPicItemBean.m32383m(ChatRecordSearchByPicItemBean.ItemType.TYPE_PIC);
        return chatRecordSearchByPicItemBean;
    }

    /* renamed from: I9 */
    public final void m34685I9(Attachment attachment) {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", attachment);
        startActivity(intent);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment
    /* renamed from: A9 */
    public ChatRecordSearchByPicItemBean mo34659A9(EMMessage emMessage) {
        return m34684H9(emMessage);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment, com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicAdapter.InterfaceC8861a
    /* renamed from: E6 */
    public void mo34658E6(View view, ChatRecordSearchByPicItemBean itemBean) {
        m34685I9(itemBean.m32380i());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment, com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36747e.f36798c.setText(C8207R.string.attach_video);
    }
}
