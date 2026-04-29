package com.chaoxing.aicore.coze;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LiveData;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.bean.CozeCommonData;
import com.chaoxing.aicore.coze.bean.CozeConversation;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.CozeDataModel2;
import com.chaoxing.aicore.coze.bean.CozeHistoryList;
import com.chaoxing.aicore.coze.bean.CozeRobotInfo;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p019b6.C2607d;
import p026c2.C2656b;
import p234i2.AbstractC6021e;
import p278m6.C6238e;
import p284n2.C6276i;
import p287n5.C6290a;
import p347t.C7227a;
import p352t4.C7255b;
import p352t4.C7271r;
import p362u4.InterfaceC7370d;
import p412z4.C7905a;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5180h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$a */
    public class a implements InterfaceC7370d<CozeDataModel<CozeRobotInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f15236a;

        public a(final String val$appId) {
            this.f15236a = val$appId;
        }

        @Override // retrofit2.InterfaceC6814i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeDataModel<CozeRobotInfo> mo15864b(ResponseBody responseBody) throws IOException {
            return C5180h.m15878n(this.f15236a, responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$b */
    public class b extends ax.a<CozeCommonData<CozeRobotInfo>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$c */
    public class c extends ax.a<CozeDataModel2<List<MultiPlatformAgent>>> {
    }

    /* renamed from: c */
    public static InterfaceC6804d<CozeDataModel<String>> m15867c(String appId, String chatId, String conversationId) {
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15828j(appId, chatId, conversationId);
    }

    /* renamed from: g */
    public static LiveData<C7271r<CozeDataModel<Object>>> m15871g(Map<String, String> params) {
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15829k(params);
    }

    /* renamed from: h */
    public static LiveData<C7271r<CozeDataModel2<List<MultiPlatformAgent>>>> m15872h(final CozeCourse course) {
        HashMap map = new HashMap();
        if (course != null) {
            map.put("courseId", !TextUtils.isEmpty(course.getCourseId()) ? course.getCourseId() : "");
            map.put("clazzId", !TextUtils.isEmpty(course.getClazzId()) ? course.getClazzId() : "");
            map.put("cpi", TextUtils.isEmpty(course.getPersonId()) ? "" : course.getPersonId());
            map.put("ut", course.isTeacher() ? DispatchConstants.TIMESTAMP : "s");
        }
        return ((InterfaceC5166a) C7255b.m24272e(InterfaceC5166a.f15220b).m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.coze.g
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5180h.m15865a(course, responseBody);
            }
        }).m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15824f(map);
    }

    /* renamed from: j */
    public static InterfaceC6804d<CozeDataModel<CozeRobotInfo>> m15874j(String appId, String robotId) {
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24604p(new a(appId)).m24603o(InterfaceC5166a.class)).m15825g(appId, robotId);
    }

    /* renamed from: k */
    public static void m15875k(CozeDataModel2<List<MultiPlatformAgent>> data, CozeCourse course) {
        if (data == null || !data.isStatus() || data.getData() == null) {
            return;
        }
        for (MultiPlatformAgent multiPlatformAgent : data.getData()) {
            if (!TextUtils.isEmpty(multiPlatformAgent.getCmdVisitUrl())) {
                m15877m(multiPlatformAgent, course);
            } else if (!TextUtils.isEmpty(multiPlatformAgent.getVisitUrl())) {
                m15876l(multiPlatformAgent);
            }
        }
    }

    /* renamed from: n */
    public static CozeDataModel<CozeRobotInfo> m15878n(String appId, String json) {
        CozeDataModel<CozeRobotInfo> cozeDataModel = new CozeDataModel<>();
        try {
            JSONObject jSONObject = new JSONObject(json);
            int iOptInt = jSONObject.optInt(C6276i.f19320c);
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("errorMsg");
            cozeDataModel.setResult(iOptInt);
            cozeDataModel.setMsg(strOptString);
            cozeDataModel.setErrorMsg(strOptString2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AbstractC6021e.f18737m);
            if (jSONObjectOptJSONObject != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("upload", false);
                String strOptString3 = jSONObjectOptJSONObject.optString("botInfo");
                CozeRobotInfo cozeRobotInfo = !TextUtils.isEmpty(strOptString3) ? (CozeRobotInfo) ((CozeCommonData) C7905a.m26114b(strOptString3, new b().g())).getData() : null;
                if (cozeRobotInfo != null) {
                    cozeRobotInfo.app_id = appId;
                    cozeRobotInfo.upload = zOptBoolean;
                }
                cozeDataModel.setData(cozeRobotInfo);
            }
        } catch (JSONException unused) {
        }
        return cozeDataModel;
    }

    /* renamed from: o */
    public static LiveData<C7271r<CozeDataModel<String>>> m15879o(Map<String, String> params) {
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15822d(params);
    }

    /* renamed from: a */
    public static /* synthetic */ CozeDataModel2 m15865a(CozeCourse cozeCourse, ResponseBody responseBody) {
        CozeDataModel2 cozeDataModel2 = (CozeDataModel2) C7905a.m26114b(responseBody.string(), new c().g());
        m15875k(cozeDataModel2, cozeCourse);
        return cozeDataModel2;
    }

    /* renamed from: d */
    public static LiveData<C7271r<CozeDataModel<CozeConversation>>> m15868d(String appId, String robotId, CozeCourse course) {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        HashMap map = new HashMap();
        map.put(C2656b.f2097K0, appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            map.put("course_id", course.getCourseId());
        }
        if (course != null && !TextUtils.isEmpty(course.getClazzId())) {
            map.put("clazz_id", course.getClazzId());
        }
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15823e(map);
    }

    /* renamed from: e */
    public static InterfaceC6804d<CozeDataModel<CozeConversation>> m15869e(String appId, String robotId, CozeCourse course) {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        HashMap map = new HashMap();
        map.put(C2656b.f2097K0, appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            map.put("course_id", course.getCourseId());
        }
        if (course != null && !TextUtils.isEmpty(course.getClazzId())) {
            map.put("clazz_id", course.getClazzId());
        }
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15831m(map);
    }

    /* renamed from: f */
    public static Request m15870f(@NonNull AiCozeConfig robot, CozeCourse course, @NonNull String json) throws NoSuchAlgorithmException {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpUrl.Builder builderAddQueryParameter = HttpUrl.get("https://stat2-ans.chaoxing.com/bot/talk").newBuilder().addQueryParameter("appId", robot.getAppId()).addQueryParameter("botId", robot.getRobotId()).addQueryParameter("cozeEnc", C5142m.m15644c("ZlPVRQ0jd3QHKvPq" + robot.getRobotId() + robot.getAppId() + uid + jCurrentTimeMillis)).addQueryParameter("userId", uid).addQueryParameter(TypedValues.TransitionType.S_FROM, "1").addQueryParameter("timestamp", String.valueOf(jCurrentTimeMillis));
        if (course != null) {
            if (!TextUtils.isEmpty(course.getCourseId())) {
                builderAddQueryParameter.addQueryParameter("courseid", course.getCourseId());
            }
            if (!TextUtils.isEmpty(course.getClazzId())) {
                builderAddQueryParameter.addQueryParameter("clazzid", course.getClazzId());
            }
        }
        return new Request.Builder().url(builderAddQueryParameter.build()).post(RequestBody.create(MediaType.parse("application/json"), json)).build();
    }

    /* renamed from: i */
    public static LiveData<C7271r<CozeDataModel2<CozeHistoryList>>> m15873i(String appId, String robotId, String conversationId, int page) {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        HashMap map = new HashMap();
        map.put(C2656b.f2097K0, appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        map.put("startConversationId", conversationId);
        map.put("page", page + "");
        return ((InterfaceC5166a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6238e.m20736d()).m24603o(InterfaceC5166a.class)).m15821c(map);
    }

    /* renamed from: l */
    public static void m15876l(MultiPlatformAgent agent) {
        boolean z9;
        Uri uri = Uri.parse(agent.getVisitUrl());
        if (TextUtils.equals(uri.getHost(), "stat2-ans.chaoxing.com") && TextUtils.equals(uri.getPath(), "/bot/index")) {
            String queryParameter = uri.getQueryParameter(C2656b.f2097K0);
            String queryParameter2 = uri.getQueryParameter(SpeechConstant.BOT_ID);
            String queryParameter3 = uri.getQueryParameter("upload");
            if (queryParameter3 != null && TextUtils.equals(queryParameter3.trim().toLowerCase(), C7227a.f22670j)) {
                z9 = true;
            } else {
                z9 = false;
            }
            AiCozeConfig aiCozeConfig = new AiCozeConfig();
            aiCozeConfig.setAppId(queryParameter);
            aiCozeConfig.setRobotId(queryParameter2);
            aiCozeConfig.setRobotName(agent.getName());
            aiCozeConfig.setRobotIcon(agent.getIconUrl());
            aiCozeConfig.setUpload(z9);
            agent.setNativeAgent(aiCozeConfig);
            agent.setPlatform(AiPlatform.coze);
            agent.setRobot(true);
        }
    }

    /* renamed from: m */
    public static void m15877m(MultiPlatformAgent agent, CozeCourse course) {
        Uri uri = Uri.parse(agent.getCmdVisitUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String path = uri.getPath();
        if (TextUtils.equals(path, C6290a.f19381W)) {
            agent.setNativeAgent(new AiRobotConfig.C5160b().m15733h((String) map.get("robotAppId")).m15736k((String) map.get("robotId")).m15737l((String) map.get("robotName")).m15735j(agent.getIconUrl()).m15738m((String) map.get("robotAppId")).m15734i((String) map.get("robotKey")).m15732g());
            agent.setPlatform(AiPlatform.robot);
            agent.setRobot(true);
        } else if (TextUtils.equals(path, "/agent/change_agent") && TextUtils.equals((CharSequence) map.get("agentType"), "learningAnalyse")) {
            LearningRobot learningRobot = new LearningRobot(C2607d.m1958p(course.getCourseId()));
            learningRobot.setRobotName(agent.getName());
            learningRobot.setRobotIcon(agent.getIconUrl());
            learningRobot.setCozeCourse(course);
            agent.setNativeAgent(learningRobot);
            agent.setPlatform(AiPlatform.learning);
            agent.setRobot(true);
        }
    }
}
