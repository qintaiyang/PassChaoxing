package com.chaoxing.aicore.coze;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.utils.C5668m;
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
import com.chaoxing.mobile.rklive.C21760v1;
import et.C32902c;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import me.C37737b;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p042b6.C2884d;
import p1145z4.C41869a;
import p761m6.C37667e;
import p777n5.C37875a;
import p951t.C40111a;
import p956t4.C40159b;
import p956t4.C40175r;
import p977u4.InterfaceC40438d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5706h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$a */
    public class a implements InterfaceC40438d<CozeDataModel<CozeRobotInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f16963a;

        public a(final String val$appId) {
            this.f16963a = val$appId;
        }

        @Override // retrofit2.InterfaceC39540i
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CozeDataModel<CozeRobotInfo> mo19124b(ResponseBody responseBody) throws IOException {
            return C5706h.m19138n(this.f16963a, responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$b */
    public class b extends C2815a<CozeCommonData<CozeRobotInfo>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.coze.h$c */
    public class c extends C2815a<CozeDataModel2<List<MultiPlatformAgent>>> {
    }

    /* renamed from: c */
    public static InterfaceC39530d<CozeDataModel<String>> m19127c(String appId, String chatId, String conversationId) {
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19088j(appId, chatId, conversationId);
    }

    /* renamed from: g */
    public static LiveData<C40175r<CozeDataModel<Object>>> m19131g(Map<String, String> params) {
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19089k(params);
    }

    /* renamed from: h */
    public static LiveData<C40175r<CozeDataModel2<List<MultiPlatformAgent>>>> m19132h(final CozeCourse course) {
        HashMap map = new HashMap();
        if (course != null) {
            map.put("courseId", !TextUtils.isEmpty(course.getCourseId()) ? course.getCourseId() : "");
            map.put("clazzId", !TextUtils.isEmpty(course.getClazzId()) ? course.getClazzId() : "");
            map.put("cpi", TextUtils.isEmpty(course.getPersonId()) ? "" : course.getPersonId());
            map.put("ut", course.isTeacher() ? "t" : "s");
        }
        return ((InterfaceC5692a) C40159b.m163172e("https://mooc1-api.chaoxing.com/").m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.coze.g
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5706h.m19125a(course, responseBody);
            }
        }).m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19084f(map);
    }

    /* renamed from: j */
    public static InterfaceC39530d<CozeDataModel<CozeRobotInfo>> m19134j(String appId, String robotId) {
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164370p(new a(appId)).m164369o(InterfaceC5692a.class)).m19085g(appId, robotId);
    }

    /* renamed from: k */
    public static void m19135k(CozeDataModel2<List<MultiPlatformAgent>> data, CozeCourse course) {
        if (data == null || !data.isStatus() || data.getData() == null) {
            return;
        }
        for (MultiPlatformAgent multiPlatformAgent : data.getData()) {
            if (!TextUtils.isEmpty(multiPlatformAgent.getCmdVisitUrl())) {
                m19137m(multiPlatformAgent, course);
            } else if (!TextUtils.isEmpty(multiPlatformAgent.getVisitUrl())) {
                m19136l(multiPlatformAgent);
            }
        }
    }

    /* renamed from: n */
    public static CozeDataModel<CozeRobotInfo> m19138n(String appId, String json) {
        CozeDataModel<CozeRobotInfo> cozeDataModel = new CozeDataModel<>();
        try {
            JSONObject jSONObject = new JSONObject(json);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            String strOptString2 = jSONObject.optString("errorMsg");
            cozeDataModel.setResult(iOptInt);
            cozeDataModel.setMsg(strOptString);
            cozeDataModel.setErrorMsg(strOptString2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean(C32902c.c.f126783a, false);
                String strOptString3 = jSONObjectOptJSONObject.optString("botInfo");
                CozeRobotInfo cozeRobotInfo = !TextUtils.isEmpty(strOptString3) ? (CozeRobotInfo) ((CozeCommonData) C41869a.m169302b(strOptString3, new b().m2969g())).getData() : null;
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
    public static LiveData<C40175r<CozeDataModel<String>>> m19139o(Map<String, String> params) {
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19082d(params);
    }

    /* renamed from: a */
    public static /* synthetic */ CozeDataModel2 m19125a(CozeCourse cozeCourse, ResponseBody responseBody) {
        CozeDataModel2 cozeDataModel2 = (CozeDataModel2) C41869a.m169302b(responseBody.string(), new c().m2969g());
        m19135k(cozeDataModel2, cozeCourse);
        return cozeDataModel2;
    }

    /* renamed from: d */
    public static LiveData<C40175r<CozeDataModel<CozeConversation>>> m19128d(String appId, String robotId, CozeCourse course) {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        HashMap map = new HashMap();
        map.put("app_id", appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            map.put(C21760v1.f80264f, course.getCourseId());
        }
        if (course != null && !TextUtils.isEmpty(course.getClazzId())) {
            map.put("clazz_id", course.getClazzId());
        }
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19083e(map);
    }

    /* renamed from: e */
    public static InterfaceC39530d<CozeDataModel<CozeConversation>> m19129e(String appId, String robotId, CozeCourse course) {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        HashMap map = new HashMap();
        map.put("app_id", appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            map.put(C21760v1.f80264f, course.getCourseId());
        }
        if (course != null && !TextUtils.isEmpty(course.getClazzId())) {
            map.put("clazz_id", course.getClazzId());
        }
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19091m(map);
    }

    /* renamed from: f */
    public static Request m19130f(@NonNull AiCozeConfig robot, CozeCourse course, @NonNull String json) throws NoSuchAlgorithmException {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpUrl.Builder builderAddQueryParameter = HttpUrl.get("https://stat2-ans.chaoxing.com/bot/talk").newBuilder().addQueryParameter(C37737b.f139172f, robot.getAppId()).addQueryParameter("botId", robot.getRobotId()).addQueryParameter("cozeEnc", C5668m.m18904c("ZlPVRQ0jd3QHKvPq" + robot.getRobotId() + robot.getAppId() + uid + jCurrentTimeMillis)).addQueryParameter("userId", uid).addQueryParameter("from", "1").addQueryParameter("timestamp", String.valueOf(jCurrentTimeMillis));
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
    public static LiveData<C40175r<CozeDataModel2<CozeHistoryList>>> m19133i(String appId, String robotId, String conversationId, int page) {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        HashMap map = new HashMap();
        map.put("app_id", appId);
        map.put(SpeechConstant.BOT_ID, robotId);
        map.put("user_id", uid);
        map.put("startConversationId", conversationId);
        map.put("page", page + "");
        return ((InterfaceC5692a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37667e.m154747d()).m164369o(InterfaceC5692a.class)).m19081c(map);
    }

    /* renamed from: l */
    public static void m19136l(MultiPlatformAgent agent) {
        boolean z11;
        Uri uri = Uri.parse(agent.getVisitUrl());
        if (TextUtils.equals(uri.getHost(), "stat2-ans.chaoxing.com") && TextUtils.equals(uri.getPath(), "/bot/index")) {
            String queryParameter = uri.getQueryParameter("app_id");
            String queryParameter2 = uri.getQueryParameter(SpeechConstant.BOT_ID);
            String queryParameter3 = uri.getQueryParameter(C32902c.c.f126783a);
            if (queryParameter3 != null && TextUtils.equals(queryParameter3.trim().toLowerCase(), C40111a.f146200j)) {
                z11 = true;
            } else {
                z11 = false;
            }
            AiCozeConfig aiCozeConfig = new AiCozeConfig();
            aiCozeConfig.setAppId(queryParameter);
            aiCozeConfig.setRobotId(queryParameter2);
            aiCozeConfig.setRobotName(agent.getName());
            aiCozeConfig.setRobotIcon(agent.getIconUrl());
            aiCozeConfig.setUpload(z11);
            agent.setNativeAgent(aiCozeConfig);
            agent.setPlatform(AiPlatform.coze);
            agent.setRobot(true);
        }
    }

    /* renamed from: m */
    public static void m19137m(MultiPlatformAgent agent, CozeCourse course) {
        Uri uri = Uri.parse(agent.getCmdVisitUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String path = uri.getPath();
        if (TextUtils.equals(path, C37875a.f139868W)) {
            agent.setNativeAgent(new AiRobotConfig.C5686b().m18993h((String) map.get("robotAppId")).m18996k((String) map.get("robotId")).m18997l((String) map.get("robotName")).m18995j(agent.getIconUrl()).m18998m((String) map.get("robotAppId")).m18994i((String) map.get("robotKey")).m18992g());
            agent.setPlatform(AiPlatform.robot);
            agent.setRobot(true);
        } else if (TextUtils.equals(path, "/agent/change_agent") && TextUtils.equals((CharSequence) map.get("agentType"), "learningAnalyse")) {
            LearningRobot learningRobot = new LearningRobot(C2884d.m3987p(course.getCourseId()));
            learningRobot.setRobotName(agent.getName());
            learningRobot.setRobotIcon(agent.getIconUrl());
            learningRobot.setCozeCourse(course);
            agent.setNativeAgent(learningRobot);
            agent.setPlatform(AiPlatform.learning);
            agent.setRobot(true);
        }
    }
}
