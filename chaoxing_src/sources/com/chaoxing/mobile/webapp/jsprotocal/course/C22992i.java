package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.res.Resources;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHAPTER_CHANGE_PAGE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22992i extends AbstractC22898a {
    /* renamed from: G */
    private void m92262G(int option, int cardNum) throws Resources.NotFoundException {
        Activity activity = this.f84530a;
        if (activity instanceof ChapterDetailActivity) {
            ((ChapterDetailActivity) activity).m25858U5(option, cardNum);
        }
    }

    /* renamed from: H */
    private void m92263H(String value) throws Resources.NotFoundException {
        try {
            JSONObject jSONObject = new JSONObject(value);
            m92262G(jSONObject.optInt("optionType", -1), jSONObject.optInt("cardNum", -1));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22992i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws Resources.NotFoundException {
        m92263H(value);
    }
}
