package com.chaoxing.aicore.platform.star.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiPanelPPTData;
import com.chaoxing.aicore.data.AiTextToImageConfig;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import java.util.List;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p278m6.C6238e;
import p352t4.C7255b;
import p352t4.C7271r;
import p362u4.InterfaceC7370d;
import p412z4.C7905a;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.repository.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5339d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$a */
    public class a extends ax.a<List<AiGuideCategory>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$b */
    public class b extends ax.a<List<AiWritingType>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$c */
    public class c extends ax.a<List<AiGuideQuestion>> {
    }

    /* renamed from: c */
    public static LiveData<C7271r<AiGuideResponse>> m16387c(final String channelId) {
        return ((InterfaceC5336a) C7255b.m24272e("https://literaturesearch.mh.chaoxing.com/").m24602n(C6238e.m20736d()).m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.platform.star.repository.b
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5339d.m16386b(channelId, responseBody);
            }
        }).m24603o(InterfaceC5336a.class)).m16383a(channelId, AiAccountManager.m15657c().m15659d().getIndustry() + "");
    }

    /* renamed from: d */
    public static LiveData<C7271r<AiGuideResponse>> m16388d() {
        return ((InterfaceC5336a) C7255b.m24272e("https://literaturesearch.mh.chaoxing.com/").m24602n(C6238e.m20736d()).m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.platform.star.repository.c
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5339d.m16389e(null, responseBody.string());
            }
        }).m24603o(InterfaceC5336a.class)).m16384b(AiAccountManager.m15657c().m15659d().getIndustry() + "");
    }

    /* renamed from: e */
    public static AiGuideResponse m16389e(String channelId, String json) {
        AiGuideResponse aiGuideResponse = new AiGuideResponse();
        try {
            JSONObject jSONObject = new JSONObject(json);
            aiGuideResponse.setCode(jSONObject.optInt(TombstoneParser.f24050v));
            aiGuideResponse.setMessage(jSONObject.optString("message"));
            aiGuideResponse.setStatus(jSONObject.optInt("status"));
            if (aiGuideResponse.getCode() == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
                String strOptString = jSONObjectOptJSONObject.optString("list");
                AiChannelData aiChannelData = new AiChannelData();
                if (TextUtils.isEmpty(channelId)) {
                    List<AiGuideCategory> list = (List) C7905a.m26114b(strOptString, new a().g());
                    aiChannelData.setType(AiChannelData.Type.guide_category);
                    aiChannelData.setGuideCategories(list);
                } else if (TextUtils.equals(channelId, AiChannelData.channel_writing)) {
                    List<AiWritingType> list2 = (List) C7905a.m26114b(strOptString, new b().g());
                    aiChannelData.setType(AiChannelData.Type.writing);
                    aiChannelData.setWritingTypes(list2);
                } else if (TextUtils.equals(channelId, AiChannelData.channel_translation)) {
                    AiTranslationData aiTranslationData = (AiTranslationData) C7905a.m26113a(jSONObjectOptJSONObject.toString(), AiTranslationData.class);
                    aiChannelData.setType(AiChannelData.Type.translation);
                    aiChannelData.setTranslationData(aiTranslationData);
                } else if (TextUtils.equals(channelId, AiChannelData.channel_text_to_image)) {
                    AiTextToImageConfig aiTextToImageConfig = (AiTextToImageConfig) C7905a.m26113a(jSONObjectOptJSONObject.toString(), AiTextToImageConfig.class);
                    aiChannelData.setType(AiChannelData.Type.text_to_image);
                    aiChannelData.setTextToImageConfig(aiTextToImageConfig);
                } else if (TextUtils.equals(channelId, AiChannelData.channel_ppt)) {
                    AiPanelPPTData aiPanelPPTData = (AiPanelPPTData) C7905a.m26113a(jSONObjectOptJSONObject.toString(), AiPanelPPTData.class);
                    aiChannelData.setType(AiChannelData.Type.ppt_create);
                    aiChannelData.setPptData(aiPanelPPTData);
                } else {
                    try {
                        List<AiGuideQuestion> list3 = (List) C7905a.m26114b(strOptString, new c().g());
                        aiChannelData.setType(AiChannelData.Type.guide_question);
                        aiChannelData.setGuideQuestions(list3);
                    } catch (Exception unused) {
                    }
                }
                aiGuideResponse.setData(aiChannelData);
            }
        } catch (Exception unused2) {
        }
        return aiGuideResponse;
    }

    /* renamed from: b */
    public static /* synthetic */ AiGuideResponse m16386b(String str, ResponseBody responseBody) {
        String strString = responseBody.string();
        com.chaoxing.android.log.d.d().u().d("channel_data:", "data:" + str + "::" + strString);
        return m16389e(str, strString);
    }
}
