package com.chaoxing.aicore.coze;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.coze.bean.CozeConversation;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.coze.bean.CozeRobotInfo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p237i5.C6029a;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import q50.l;
import retrofit2.C6807e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5178f {

    /* renamed from: c */
    public static final String f15231c = "f";

    /* renamed from: d */
    public static volatile C5178f f15232d;

    /* renamed from: a */
    public final Map<String, AiCozeConfig> f15233a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, String> f15234b = new ConcurrentHashMap();

    /* renamed from: e */
    public static CozeConversation m15850e(String appId, String robotId, CozeCourse course) {
        C6807e0<CozeDataModel<CozeConversation>> c6807e0Execute;
        try {
            c6807e0Execute = C5180h.m15869e(appId, robotId, course).execute();
        } catch (Exception e10) {
            com.chaoxing.android.log.d.d().u().d(f15231c, "createConversation err:" + e10.getMessage());
        }
        if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
            CozeDataModel<CozeConversation> cozeDataModelM22282a = c6807e0Execute.m22282a();
            if (cozeDataModelM22282a.getResult() == 1 && cozeDataModelM22282a.getData() != null) {
                return cozeDataModelM22282a.getData();
            }
            return null;
        }
        return null;
    }

    /* renamed from: f */
    public static LiveData<CozeDataModel<CozeConversation>> m15851f(final String appId, final String robotId, final CozeCourse course) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.coze.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5178f.m15848c(appId, robotId, course);
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.coze.c
            public final Object invoke(Object obj) {
                return C5178f.m15847b((AiCallData) obj);
            }
        });
    }

    /* renamed from: g */
    public static C5178f m15852g() {
        if (f15232d == null) {
            synchronized (C5178f.class) {
                try {
                    if (f15232d == null) {
                        f15232d = new C5178f();
                    }
                } finally {
                }
            }
        }
        return f15232d;
    }

    @WorkerThread
    /* renamed from: k */
    public static boolean m15853k(AiCozeConfig cozeRobot, boolean isLoadBotInfo, CozeCourse course, CozeConMode conMode) {
        String strM15858i;
        if (isLoadBotInfo) {
            m15852g().m15863r(m15855o(cozeRobot));
        }
        if (conMode == CozeConMode.normal) {
            strM15858i = m15852g().m15857h(cozeRobot.getRobotId());
        } else {
            CozeConMode cozeConMode = CozeConMode.memory;
            strM15858i = conMode == cozeConMode ? m15852g().m15858i(cozeRobot.getRobotId(), cozeConMode) : null;
        }
        if (!TextUtils.isEmpty(strM15858i)) {
            return true;
        }
        CozeConversation cozeConversationM15850e = m15850e(cozeRobot.getAppId(), cozeRobot.getRobotId(), course);
        if (cozeConversationM15850e == null || TextUtils.isEmpty(cozeConversationM15850e.getConversationId())) {
            return false;
        }
        m15852g().m15862q(cozeRobot.getRobotId(), cozeConversationM15850e);
        return true;
    }

    /* renamed from: l */
    public static LiveData<Boolean> m15854l(final AiCozeConfig cozeRobot, final boolean isLoadBotInfo, final CozeCourse course, final CozeConMode conMode) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.coze.d
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(C5178f.m15853k(cozeRobot, isLoadBotInfo, course, conMode));
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.coze.e
            public final Object invoke(Object obj) {
                return C5178f.m15846a((AiCallData) obj);
            }
        });
    }

    /* renamed from: h */
    public String m15857h(String robotId) {
        return m15858i(robotId, CozeConMode.normal);
    }

    /* renamed from: m */
    public void m15860m() {
        this.f15233a.clear();
        this.f15234b.clear();
        f15232d = null;
    }

    /* renamed from: r */
    public void m15863r(AiCozeConfig cozeRobot) {
        if (cozeRobot != null) {
            this.f15233a.put(cozeRobot.getRobotId(), cozeRobot);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m15846a(AiCallData aiCallData) {
        boolean z9;
        if (aiCallData.isSuccess() && ((Boolean) aiCallData.getData()).booleanValue()) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    /* renamed from: b */
    public static /* synthetic */ CozeDataModel m15847b(AiCallData aiCallData) {
        if (aiCallData.getData() == null) {
            return new CozeDataModel();
        }
        return (CozeDataModel) aiCallData.getData();
    }

    /* renamed from: c */
    public static /* synthetic */ CozeDataModel m15848c(String str, String str2, CozeCourse cozeCourse) {
        CozeConversation cozeConversationM15850e = m15850e(str, str2, cozeCourse);
        CozeDataModel cozeDataModel = new CozeDataModel();
        if (cozeConversationM15850e != null && !TextUtils.isEmpty(cozeConversationM15850e.getConversationId())) {
            cozeDataModel.setResult(1);
            cozeDataModel.setData(cozeConversationM15850e);
            m15852g().m15862q(str2, cozeConversationM15850e);
        }
        return cozeDataModel;
    }

    @WorkerThread
    /* renamed from: o */
    public static AiCozeConfig m15855o(AiCozeConfig cozeRobot) {
        AiCozeConfig aiCozeConfigM15859j = m15852g().m15859j(cozeRobot.getRobotId());
        if (aiCozeConfigM15859j != null && aiCozeConfigM15859j.isPrepared()) {
            m15856p(cozeRobot, aiCozeConfigM15859j);
            return aiCozeConfigM15859j;
        }
        CozeRobotInfo data = null;
        try {
            C6807e0<CozeDataModel<CozeRobotInfo>> c6807e0Execute = C5180h.m15874j(cozeRobot.getAppId(), cozeRobot.getRobotId()).execute();
            if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null && c6807e0Execute.m22282a().getResult() == 1) {
                data = c6807e0Execute.m22282a().getData();
            }
        } catch (Exception e10) {
            com.chaoxing.android.log.d.d().u().d(f15231c, "requestRobotInfo err:" + e10.getMessage());
        }
        if (data == null) {
            return cozeRobot;
        }
        if (cozeRobot.isUseOwnIcon()) {
            cozeRobot.setRobotIcon(data.icon_url);
        }
        CozeRobotInfo.OnboardingInfo onboardingInfo = data.onboarding_info;
        if (onboardingInfo != null) {
            cozeRobot.setPrologue(onboardingInfo.prologue);
            cozeRobot.setSuggested_questions(data.onboarding_info.suggested_questions);
        }
        cozeRobot.setPrepared(true);
        return cozeRobot;
    }

    /* renamed from: p */
    public static void m15856p(AiCozeConfig newRobot, AiCozeConfig cacheRobot) {
        if (TextUtils.isEmpty(newRobot.getRobotIcon())) {
            newRobot.setRobotIcon(cacheRobot.getRobotIcon());
        }
        if (TextUtils.isEmpty(newRobot.getRobotName())) {
            newRobot.setRobotName(cacheRobot.getRobotName());
        }
    }

    /* renamed from: i */
    public String m15858i(String robotId, CozeConMode conMode) {
        if (TextUtils.isEmpty(robotId)) {
            return null;
        }
        String str = this.f15234b.get(robotId);
        if (conMode == CozeConMode.normal && TextUtils.isEmpty(str)) {
            String strM20324a = C6029a.m20324a(a5.b.f().g(), robotId);
            if (!TextUtils.isEmpty(strM20324a)) {
                this.f15234b.put(robotId, strM20324a);
            }
            return strM20324a;
        }
        return str;
    }

    /* renamed from: j */
    public AiCozeConfig m15859j(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            return this.f15233a.get(robotId);
        }
        return null;
    }

    /* renamed from: n */
    public void m15861n(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            this.f15234b.remove(robotId);
            C6029a.m20326c(a5.b.f().g(), robotId);
        }
    }

    /* renamed from: q */
    public void m15862q(String robotId, CozeConversation conversation) {
        if (!TextUtils.isEmpty(robotId) && conversation != null) {
            this.f15234b.put(robotId, conversation.getConversationId());
            C6029a.m20327d(a5.b.f().g(), robotId, conversation);
        }
    }
}
