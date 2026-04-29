package com.chaoxing.aicore.coze;

import androidx.lifecycle.LiveData;
import bf.C2970w;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicore.coze.bean.CozeConversation;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.CozeHistoryList;
import com.chaoxing.aicore.coze.bean.CozeRobotInfo;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.coze.upload.CozeFileData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import p956t4.C40175r;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5692a {

    /* renamed from: a */
    public static final String f16946a = "https://stat2-ans.chaoxing.com/";

    /* renamed from: b */
    public static final String f16947b = "https://mooc1-api.chaoxing.com/";

    @InterfaceC40251o("bot/upload-file-v2")
    /* renamed from: b */
    InterfaceC39530d<CozeFileData> m19080b(@InterfaceC40237a MultipartBody body);

    @InterfaceC40242f("stat2/bot/history")
    /* renamed from: c */
    LiveData<C40175r<CozeDataModel2<CozeHistoryList>>> m19081c(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40251o("bot/api/update-record")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C40175r<CozeDataModel<String>>> m19082d(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("bot/api/new-conversation")
    /* renamed from: e */
    LiveData<C40175r<CozeDataModel<CozeConversation>>> m19083e(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40242f("course-ans/ai/phoneGetAiAgent")
    /* renamed from: f */
    LiveData<C40175r<CozeDataModel2<List<MultiPlatformAgent>>>> m19084f(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40242f("bot/api/bot-info")
    /* renamed from: g */
    InterfaceC39530d<CozeDataModel<CozeRobotInfo>> m19085g(@InterfaceC40256t("app_id") String appId, @InterfaceC40256t(SpeechConstant.BOT_ID) String botId);

    @InterfaceC40251o("mooc-ans/mycourse/save-chat-record")
    @InterfaceC40241e
    /* renamed from: h */
    InterfaceC39530d<CozeDataModel<String>> m19086h(@InterfaceC40240d HashMap<String, String> params);

    @InterfaceC40251o("bot/upload-img")
    /* renamed from: i */
    InterfaceC39530d<CozeFileData> m19087i(@InterfaceC40237a MultipartBody body);

    @InterfaceC40251o("bot/api/chat-cancel")
    @InterfaceC40241e
    /* renamed from: j */
    InterfaceC39530d<CozeDataModel<String>> m19088j(@InterfaceC40239c("app_id") String appId, @InterfaceC40239c("chat_id") String chatId, @InterfaceC40239c(C2970w.f3132m) String conId);

    @InterfaceC40251o("bot/api/feedback")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C40175r<CozeDataModel<Object>>> m19089k(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("bot/api/bot-info")
    /* renamed from: l */
    LiveData<C40175r<CozeDataModel<CozeRobotInfo>>> m19090l(@InterfaceC40256t("app_id") String appId, @InterfaceC40256t(SpeechConstant.BOT_ID) String botId);

    @InterfaceC40242f("bot/api/new-conversation")
    /* renamed from: m */
    InterfaceC39530d<CozeDataModel<CozeConversation>> m19091m(@InterfaceC40257u Map<String, String> params);
}
