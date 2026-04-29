package com.chaoxing.aicore.coze;

import androidx.lifecycle.LiveData;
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
import p026c2.C2656b;
import p352t4.C7271r;
import retrofit2.InterfaceC6804d;
import t80.InterfaceC7305a;
import t80.InterfaceC7307c;
import t80.InterfaceC7308d;
import t80.InterfaceC7309e;
import t80.InterfaceC7310f;
import t80.InterfaceC7319o;
import t80.InterfaceC7324t;
import t80.InterfaceC7325u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5166a {

    /* renamed from: a */
    public static final String f15219a = "https://stat2-ans.chaoxing.com/";

    /* renamed from: b */
    public static final String f15220b = "https://mooc1-api.chaoxing.com/";

    @InterfaceC7319o("bot/upload-file-v2")
    /* renamed from: b */
    InterfaceC6804d<CozeFileData> m15820b(@InterfaceC7305a MultipartBody body);

    @InterfaceC7310f("stat2/bot/history")
    /* renamed from: c */
    LiveData<C7271r<CozeDataModel2<CozeHistoryList>>> m15821c(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7319o("bot/api/update-record")
    @InterfaceC7309e
    /* renamed from: d */
    LiveData<C7271r<CozeDataModel<String>>> m15822d(@InterfaceC7308d Map<String, String> params);

    @InterfaceC7310f("bot/api/new-conversation")
    /* renamed from: e */
    LiveData<C7271r<CozeDataModel<CozeConversation>>> m15823e(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7310f("course-ans/ai/phoneGetAiAgent")
    /* renamed from: f */
    LiveData<C7271r<CozeDataModel2<List<MultiPlatformAgent>>>> m15824f(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7310f("bot/api/bot-info")
    /* renamed from: g */
    InterfaceC6804d<CozeDataModel<CozeRobotInfo>> m15825g(@InterfaceC7324t(C2656b.f2097K0) String appId, @InterfaceC7324t(SpeechConstant.BOT_ID) String botId);

    @InterfaceC7319o("mooc-ans/mycourse/save-chat-record")
    @InterfaceC7309e
    /* renamed from: h */
    InterfaceC6804d<CozeDataModel<String>> m15826h(@InterfaceC7308d HashMap<String, String> params);

    @InterfaceC7319o("bot/upload-img")
    /* renamed from: i */
    InterfaceC6804d<CozeFileData> m15827i(@InterfaceC7305a MultipartBody body);

    @InterfaceC7319o("bot/api/chat-cancel")
    @InterfaceC7309e
    /* renamed from: j */
    InterfaceC6804d<CozeDataModel<String>> m15828j(@InterfaceC7307c(C2656b.f2097K0) String appId, @InterfaceC7307c("chat_id") String chatId, @InterfaceC7307c("conversation_id") String conId);

    @InterfaceC7319o("bot/api/feedback")
    @InterfaceC7309e
    /* renamed from: k */
    LiveData<C7271r<CozeDataModel<Object>>> m15829k(@InterfaceC7308d Map<String, String> params);

    @InterfaceC7310f("bot/api/bot-info")
    /* renamed from: l */
    LiveData<C7271r<CozeDataModel<CozeRobotInfo>>> m15830l(@InterfaceC7324t(C2656b.f2097K0) String appId, @InterfaceC7324t(SpeechConstant.BOT_ID) String botId);

    @InterfaceC7310f("bot/api/new-conversation")
    /* renamed from: m */
    InterfaceC6804d<CozeDataModel<CozeConversation>> m15831m(@InterfaceC7325u Map<String, String> params);
}
