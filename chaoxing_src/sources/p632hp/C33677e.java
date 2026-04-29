package p632hp;

import android.app.Activity;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.PacketReceiveInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8740k3;
import com.chaoxing.mobile.chat.util.C10014f0;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_PACKET")
/* renamed from: hp.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33677e extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        PacketReceiveInfo packetReceiveInfo;
        try {
            JSONObject jSONObject = new JSONObject(value);
            String strOptString = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
            if (strOptString != null && !strOptString.equals("")) {
                int iOptInt = jSONObject.optInt("isSingleChat");
                if ((iOptInt == 1 || iOptInt == 2 || iOptInt == 10) && (packetReceiveInfo = (PacketReceiveInfo) C41243d.m166798a().m107935r(value, PacketReceiveInfo.class)) != null) {
                    C8740k3.m33515a(this.f84530a).m33517c(packetReceiveInfo.getPacketId(), 1);
                    if (packetReceiveInfo.getCreateId().equals(packetReceiveInfo.getReceiveId())) {
                        C8717g0.m33237I0(C10014f0.m38223b(packetReceiveInfo, strOptString));
                        return;
                    }
                    EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
                    if (iOptInt == 1) {
                        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
                    } else if (iOptInt == 2) {
                        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
                    } else if (iOptInt == 10) {
                        eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.ChatRoom);
                    }
                    eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28100f));
                    eMMessageCreateSendMessage.setTo(strOptString);
                    try {
                        eMMessageCreateSendMessage.setAttribute("data", new JSONObject(value));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
                }
            }
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    public C33677e(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
