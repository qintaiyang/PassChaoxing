package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.TopicReplyEditorActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;
import p1063wv.C41243d;
import p774n2.C37853i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = C23071w.f85153n)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23071w extends AbstractC22898a {

    /* renamed from: m */
    public static final int f85152m = 65518;

    /* renamed from: n */
    public static final String f85153n = "CLIENT_TRIGGER_REPLY_INPUT";

    /* renamed from: k */
    public Topic f85154k;

    /* renamed from: l */
    public TopicReply f85155l;

    /* renamed from: G */
    public final void m92555G(String value) {
        TopicReply topicReply;
        TopicReply topicReply2;
        this.f85154k = null;
        this.f85155l = null;
        if (!C26117w.m106865q(value) && f85153n.equals(this.f84532c)) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt(RemoteMessageConst.INPUT_TYPE);
                String strOptString = jSONObject.optString("groupId");
                if (C26117w.m106865q(strOptString)) {
                    strOptString = "0";
                }
                Group group = new Group();
                group.setId(strOptString);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("topicInfo");
                TopicBody topicBody = jSONObjectOptJSONObject != null ? (TopicBody) C41243d.m166798a().m107935r(jSONObjectOptJSONObject.toString(), TopicBody.class) : null;
                if (topicBody == null) {
                    topicBody = new TopicBody();
                    topicBody.setId(0L);
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("replyInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    this.f85155l = (TopicReply) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), TopicReply.class);
                }
                int iOptInt2 = jSONObject.optInt("replyLevel");
                int iOptInt3 = jSONObject.optInt("imageWidth");
                String strOptString2 = jSONObject.optString("flagInfo");
                if (("0".equals(group.getId()) || topicBody.getId() == 0) && C26117w.m106865q(strOptString2)) {
                    return;
                }
                if (iOptInt2 != 0 || (topicReply2 = this.f85155l) == null || topicReply2.getId() == 0) {
                    if (iOptInt2 == 0 || ((topicReply = this.f85155l) != null && topicReply.getId() != 0)) {
                        TopicReply topicReply3 = this.f85155l;
                        if (topicReply3 != null && topicReply3.getId() == 0) {
                            this.f85155l = null;
                        }
                        Intent intent = new Intent(this.f84530a, (Class<?>) TopicReplyEditorActivity.class);
                        Bundle bundle = new Bundle();
                        this.f85154k = m92556H(topicBody);
                        bundle.putInt(RemoteMessageConst.INPUT_TYPE, iOptInt);
                        bundle.putParcelable("group", group);
                        bundle.putParcelable("topic", this.f85154k);
                        bundle.putParcelable("parentReply", this.f85155l);
                        bundle.putInt("resultImageWidth", iOptInt3);
                        bundle.putString("flagInfo", strOptString2);
                        intent.putExtra("args", bundle);
                        m91910k().startActivityForResult(intent, 65518);
                        if (m91910k().getActivity() != null) {
                            m91910k().getActivity().overridePendingTransition(0, 0);
                        }
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: H */
    public final Topic m92556H(TopicBody topicBody) {
        Topic topic = new Topic();
        topic.setTopicBody(topicBody);
        topic.setChoice(topicBody.getChoice());
        topic.setContent(topicBody.getText_content());
        topic.setContent_imgs(topicBody.getImg_data());
        topic.setCreaterId(topicBody.getCreaterId());
        topic.setCreaterName(topicBody.getCreaterName());
        topic.setCreate_time(topicBody.getCreate_time());
        topic.setId(topicBody.getId());
        topic.setIsPraise(topicBody.getIsPraise());
        topic.setPhoto(topicBody.getPhoto());
        topic.setPraise_count(topicBody.getPraise_count());
        topic.setS_praisecount(topicBody.getS_praisecount());
        topic.setS_replycount(topicBody.getS_replycount());
        topic.setReply_count(topicBody.getReply_count());
        topic.setTitle(topicBody.getTitle());
        topic.setTop(topicBody.getTop());
        topic.setCreaterFacility(topicBody.getCreaterFacility());
        topic.setIsRepost(topicBody.getIsRepost());
        topic.setType(topicBody.getType());
        topic.setAttachment(topicBody.getAttachment());
        topic.setUuid("0");
        return topic;
    }

    public C23071w(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65518 && resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("args")) != null) {
            int i11 = bundleExtra.getInt(C37853i.f139777a);
            String string = bundleExtra.getString("resultJson");
            if (i11 == 1 && this.f85154k != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("topicId", this.f85154k.getId());
                    TopicReply topicReply = this.f85155l;
                    if (topicReply != null) {
                        jSONObject.put("replyID", topicReply.getId());
                    }
                    jSONObject.put("jsonResult", string);
                    this.f84533d.m106555y(f85153n, jSONObject.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92555G(value);
    }
}
