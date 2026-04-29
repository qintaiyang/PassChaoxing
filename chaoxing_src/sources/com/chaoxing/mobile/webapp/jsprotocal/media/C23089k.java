package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.player.attachment.C20387a;
import com.chaoxing.mobile.player.web.WebVideoPlayerExtendActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VIDEO_PLAYER_EXTEND")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23089k extends AbstractC22898a {
    /* renamed from: H */
    public void m92610H(String videoListJsonString) {
        try {
            int iOptInt = new JSONObject(videoListJsonString).optInt("type");
            if (iOptInt != 1) {
                if (iOptInt == 2) {
                    m92609G(videoListJsonString);
                }
            } else {
                Intent intent = new Intent(m91909j(), (Class<?>) WebVideoPlayerExtendActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("videoListString", videoListJsonString);
                intent.putExtras(bundle);
                m91909j().startActivity(intent);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public C23089k(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: G */
    public final void m92609G(String videoListJsonString) {
        Attachment attachmentM80728a = C20387a.m80728a(videoListJsonString);
        if (attachmentM80728a != null && attachmentM80728a.getAtt_video() != null) {
            Intent intent = new Intent(this.f84530a, (Class<?>) AttachmentVideoActivity.class);
            intent.putExtra("videoAttachment", attachmentM80728a);
            m91909j().startActivity(intent);
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92610H(value);
    }
}
