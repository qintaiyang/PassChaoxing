package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.view.View;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.ChatRecordSearchByPicItemBean;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordSearchByPicFragment extends ChatRecordSearchByPicOrVideoFragment {
    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment, com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicAdapter.InterfaceC8861a
    /* renamed from: E6 */
    public void mo34658E6(View view, ChatRecordSearchByPicItemBean itemBean) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f29866q.size()) {
                i11 = 0;
                break;
            } else if (itemBean.m32376c() == this.f29866q.get(i11)) {
                break;
            } else {
                i11++;
            }
        }
        TopicImageViewerActivity.m60135G5(getContext(), this.f29866q, i11, false);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment
    /* renamed from: A9 */
    public ChatRecordSearchByPicItemBean mo34659A9(EMMessage emMessage) {
        if (emMessage.getLongAttribute("gifFileSize", 0L) > 0) {
            return null;
        }
        ChatRecordSearchByPicItemBean chatRecordSearchByPicItemBean = new ChatRecordSearchByPicItemBean();
        chatRecordSearchByPicItemBean.m32381j(emMessage);
        chatRecordSearchByPicItemBean.m32385o(emMessage.getMsgTime());
        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) emMessage.getBody();
        TopicImage topicImage = new TopicImage();
        File file = new File(eMImageMessageBody.getLocalUrl());
        if (file.isFile()) {
            topicImage.setImgUrl(file.getPath());
        } else {
            topicImage.setImgUrl(eMImageMessageBody.getRemoteUrl());
        }
        File file2 = new File(eMImageMessageBody.thumbnailLocalPath());
        if (file2.isFile()) {
            topicImage.setLitimg(file2.getPath());
        } else {
            topicImage.setLitimg(eMImageMessageBody.getThumbnailUrl());
        }
        chatRecordSearchByPicItemBean.m32382k(topicImage);
        chatRecordSearchByPicItemBean.m32383m(ChatRecordSearchByPicItemBean.ItemType.TYPE_PIC);
        return chatRecordSearchByPicItemBean;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment
    /* renamed from: E9 */
    public List<EMMessage> mo34660E9() {
        return this.f29868s.searchMsgFromDB(EMMessage.Type.IMAGE, this.f29869t, 28, (String) null, EMConversation.EMSearchDirection.UP);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ChatRecordSearchByPicOrVideoFragment, com.chaoxing.mobile.common.DefaultListRecyclerFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36747e.f36798c.setText(C8207R.string.picture);
    }
}
