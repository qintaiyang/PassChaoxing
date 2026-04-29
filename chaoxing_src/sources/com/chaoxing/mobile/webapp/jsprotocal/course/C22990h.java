package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterCardFragment;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CHAPTER_OPTION")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22990h extends AbstractC22898a {
    /* renamed from: G */
    private void m92261G(String value) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("optionType", -1);
            if (iOptInt == 1) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject2 != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject2.optBoolean("scroll", false);
                    String strOptString = jSONObjectOptJSONObject2.optString("msg");
                    if (m91910k() instanceof ChapterCardFragment) {
                        ((ChapterCardFragment) m91910k()).m25802Db(iOptInt, zOptBoolean, strOptString);
                        return;
                    }
                    return;
                }
                return;
            }
            if (iOptInt != 2 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                return;
            }
            boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("scroll", false);
            String strOptString2 = jSONObjectOptJSONObject.optString("msg");
            if (m91910k() instanceof ChapterCardFragment) {
                ((ChapterCardFragment) m91910k()).m25802Db(iOptInt, zOptBoolean2, strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    public C22990h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92261G(value);
    }
}
