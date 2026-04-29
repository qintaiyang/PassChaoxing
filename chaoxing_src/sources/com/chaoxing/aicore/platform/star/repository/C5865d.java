package com.chaoxing.aicore.platform.star.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiPanelPPTData;
import com.chaoxing.aicore.data.AiTextToImageConfig;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aicore.data.AiWritingType;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aicore.persistent.guide.AiGuideQuestion;
import com.chaoxing.aicore.persistent.guide.AiGuideResponse;
import com.chaoxing.android.log.C6335d;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p1145z4.C41869a;
import p761m6.C37667e;
import p956t4.C40159b;
import p956t4.C40175r;
import p977u4.InterfaceC40438d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.repository.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5865d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$a */
    public class a extends C2815a<List<AiGuideCategory>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$b */
    public class b extends C2815a<List<AiWritingType>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.repository.d$c */
    public class c extends C2815a<List<AiGuideQuestion>> {
    }

    /* renamed from: c */
    public static LiveData<C40175r<AiGuideResponse>> m19647c(final String channelId) {
        return ((InterfaceC5862a) C40159b.m163172e("https://literaturesearch.mh.chaoxing.com/").m164368n(C37667e.m154747d()).m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.platform.star.repository.b
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5865d.m19646b(channelId, responseBody);
            }
        }).m164369o(InterfaceC5862a.class)).m19643a(channelId, AiAccountManager.m18917c().m18919d().getIndustry() + "");
    }

    /* renamed from: d */
    public static LiveData<C40175r<AiGuideResponse>> m19648d() {
        return ((InterfaceC5862a) C40159b.m163172e("https://literaturesearch.mh.chaoxing.com/").m164368n(C37667e.m154747d()).m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.platform.star.repository.c
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5865d.m19649e(null, responseBody.string());
            }
        }).m164369o(InterfaceC5862a.class)).m19644b(AiAccountManager.m18917c().m18919d().getIndustry() + "");
    }

    /* renamed from: e */
    public static AiGuideResponse m19649e(String channelId, String json) {
        AiGuideResponse aiGuideResponse = new AiGuideResponse();
        try {
            JSONObject jSONObject = new JSONObject(json);
            aiGuideResponse.setCode(jSONObject.optInt("code"));
            aiGuideResponse.setMessage(jSONObject.optString("message"));
            aiGuideResponse.setStatus(jSONObject.optInt("status"));
            if (aiGuideResponse.getCode() == 1) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                String strOptString = jSONObjectOptJSONObject.optString("list");
                AiChannelData aiChannelData = new AiChannelData();
                if (TextUtils.isEmpty(channelId)) {
                    List<AiGuideCategory> list = (List) C41869a.m169302b(strOptString, new a().m2969g());
                    aiChannelData.setType(AiChannelData.Type.guide_category);
                    aiChannelData.setGuideCategories(list);
                } else if (TextUtils.equals(channelId, "6")) {
                    List<AiWritingType> list2 = (List) C41869a.m169302b(strOptString, new b().m2969g());
                    aiChannelData.setType(AiChannelData.Type.writing);
                    aiChannelData.setWritingTypes(list2);
                } else if (TextUtils.equals(channelId, "9")) {
                    AiTranslationData aiTranslationData = (AiTranslationData) C41869a.m169301a(jSONObjectOptJSONObject.toString(), AiTranslationData.class);
                    aiChannelData.setType(AiChannelData.Type.translation);
                    aiChannelData.setTranslationData(aiTranslationData);
                } else if (TextUtils.equals(channelId, "12")) {
                    AiTextToImageConfig aiTextToImageConfig = (AiTextToImageConfig) C41869a.m169301a(jSONObjectOptJSONObject.toString(), AiTextToImageConfig.class);
                    aiChannelData.setType(AiChannelData.Type.text_to_image);
                    aiChannelData.setTextToImageConfig(aiTextToImageConfig);
                } else if (TextUtils.equals(channelId, "13")) {
                    AiPanelPPTData aiPanelPPTData = (AiPanelPPTData) C41869a.m169301a(jSONObjectOptJSONObject.toString(), AiPanelPPTData.class);
                    aiChannelData.setType(AiChannelData.Type.ppt_create);
                    aiChannelData.setPptData(aiPanelPPTData);
                } else {
                    try {
                        List<AiGuideQuestion> list3 = (List) C41869a.m169302b(strOptString, new c().m2969g());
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
    public static /* synthetic */ AiGuideResponse m19646b(String str, ResponseBody responseBody) throws IOException {
        String strString = responseBody.string();
        C6335d.m22919d().m23008u().mo22905d("channel_data:", "data:" + str + "::" + strString);
        return m19649e(str, strString);
    }
}
