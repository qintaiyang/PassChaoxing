package p632hp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.p217ui.CreateRedPacketFragment;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10212g0;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.p230ui.AddGroupNewMember2Activity;
import com.chaoxing.mobile.redpaper.RedPaperParam;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p295ui.WebClient;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SEND_REDPACKET")
/* renamed from: hp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33675c extends AbstractC22898a {

    /* renamed from: k */
    public static final int f128765k = 65521;

    /* renamed from: l */
    public static final int f128766l = 65522;

    /* renamed from: m */
    public static final int f128767m = 65523;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: hp.c$a */
    public class a implements ViewOnClickListenerC10212g0.a {
        public a() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10212g0.a
        /* renamed from: a */
        public void mo39005a() {
            C33675c.this.m136211J();
        }

        @Override // com.chaoxing.mobile.chat.widget.ViewOnClickListenerC10212g0.a
        /* renamed from: b */
        public void mo39006b() {
            C33675c.this.m136210I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m136210I() {
        Intent intent = new Intent(this.f84530a, (Class<?>) MyChatGroupsActivity.class);
        intent.putExtra("title", this.f84530a.getString(C8207R.string.red_packet_choose_group_chat));
        intent.putExtra(C10883e.f36843a, C10883e.f36866l0);
        m91904D(intent, 65523);
    }

    /* renamed from: J */
    public final void m136211J() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this.f84530a, (Class<?>) AddGroupNewMember2Activity.class);
        C38006a.m156581c(new ArrayList());
        bundle.putParcelableArrayList("selectedDeptItems", new ArrayList<>());
        bundle.putInt("NEWJSP", 1);
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36843a, C10883e.f36871o);
        bundle.putString("pageTitle", this.f84530a.getString(C8207R.string.red_packet_choose_person));
        intent.putExtras(bundle);
        m91904D(intent, 65522);
    }

    /* renamed from: K */
    public final void m136212K(String value) {
        ViewOnClickListenerC10212g0 viewOnClickListenerC10212g0 = new ViewOnClickListenerC10212g0(this.f84530a);
        viewOnClickListenerC10212g0.m39004b(new a());
        viewOnClickListenerC10212g0.showAtLocation(this.f84536g, 80, 0, 0);
    }

    /* renamed from: L */
    public final void m136213L(Attachment attachment, int packetType, RedPaperParam attachs) {
        if (attachment == null || packetType == 0 || attachs == null) {
            return;
        }
        String strM107913D = C41243d.m166798a().m107913D(attachment);
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.TXT);
        eMMessageCreateSendMessage.addBody(new EMTextMessageBody("[" + C8280a.m31748c(attachment) + "]"));
        try {
            eMMessageCreateSendMessage.setAttribute("attachment", new JSONObject(strM107913D));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        if (packetType != 3) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        eMMessageCreateSendMessage.setTo(attachs.getSid());
        new ChatRecordManager(this.f84530a, new ArrayList()).m32708x1(eMMessageCreateSendMessage, attachment, false);
        C6518a.m23606k(this.f84530a, "发送成功").m23623s();
        this.f84533d.m106554x("CLIENT_OPEN_PAY");
        MobclickAgent.onEvent(this.f84530a, "sendMessage");
    }

    public C33675c(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 65521) {
            if (resultCode == -1) {
                m136213L((Attachment) data.getParcelableExtra("attachment"), data.getIntExtra("packetType", 0), (RedPaperParam) data.getParcelableExtra("attachs"));
                return;
            }
            return;
        }
        if (requestCode == 65522) {
            if (resultCode == -1) {
                ArrayList<ContactPersonInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra2 == null) {
                    parcelableArrayListExtra2 = C38006a.m156580b(true);
                }
                if (parcelableArrayListExtra2 != null && !parcelableArrayListExtra2.isEmpty()) {
                    ContactPersonInfo contactPersonInfo = parcelableArrayListExtra2.get(0);
                    Intent intent = new Intent(this.f84530a, (Class<?>) CreateRedPacketFragment.class);
                    RedPaperParam redPaperParam = new RedPaperParam();
                    redPaperParam.setStype("2");
                    redPaperParam.setSid(contactPersonInfo.getUid());
                    redPaperParam.setName(contactPersonInfo.getShowName());
                    intent.putExtra("attachs", redPaperParam);
                    intent.putExtra("personId", contactPersonInfo.getUid());
                    intent.putExtra("pic", contactPersonInfo.getPic());
                    m91906F(intent, 65521);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65523 && resultCode == -1 && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems")) != null && !parcelableArrayListExtra.isEmpty()) {
            ConversationInfo conversationInfo = (ConversationInfo) parcelableArrayListExtra.get(0);
            Intent intent2 = new Intent(this.f84530a, (Class<?>) CreateRedPacketFragment.class);
            RedPaperParam redPaperParam2 = new RedPaperParam();
            redPaperParam2.setStype("1");
            redPaperParam2.setSid(conversationInfo.getId());
            redPaperParam2.setName(conversationInfo.getTitle());
            intent2.putExtra("attachs", redPaperParam2);
            intent2.putExtra("emGroupId", conversationInfo.getId());
            intent2.putExtra("chatType", conversationInfo.getType());
            intent2.putExtra("imageResource", conversationInfo.getImageResourse());
            intent2.putStringArrayListExtra("listPic", (ArrayList) conversationInfo.getListPic());
            m91906F(intent2, 65521);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m136212K(value);
    }
}
