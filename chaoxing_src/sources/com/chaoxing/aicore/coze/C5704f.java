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
import com.chaoxing.android.log.C6335d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;
import p646i5.C33835a;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.coze.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5704f {

    /* renamed from: c */
    public static final String f16958c = "f";

    /* renamed from: d */
    public static volatile C5704f f16959d;

    /* renamed from: a */
    public final Map<String, AiCozeConfig> f16960a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, String> f16961b = new ConcurrentHashMap();

    /* renamed from: e */
    public static CozeConversation m19110e(String appId, String robotId, CozeCourse course) {
        C39533e0<CozeDataModel<CozeConversation>> c39533e0Execute;
        try {
            c39533e0Execute = C5706h.m19129e(appId, robotId, course).execute();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22905d(f16958c, "createConversation err:" + e11.getMessage());
        }
        if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
            CozeDataModel<CozeConversation> cozeDataModelM160413a = c39533e0Execute.m160413a();
            if (cozeDataModelM160413a.getResult() == 1 && cozeDataModelM160413a.getData() != null) {
                return cozeDataModelM160413a.getData();
            }
            return null;
        }
        return null;
    }

    /* renamed from: f */
    public static LiveData<CozeDataModel<CozeConversation>> m19111f(final String appId, final String robotId, final CozeCourse course) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.coze.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5704f.m19108c(appId, robotId, course);
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.coze.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5704f.m19107b((AiCallData) obj);
            }
        });
    }

    /* renamed from: g */
    public static C5704f m19112g() {
        if (f16959d == null) {
            synchronized (C5704f.class) {
                try {
                    if (f16959d == null) {
                        f16959d = new C5704f();
                    }
                } finally {
                }
            }
        }
        return f16959d;
    }

    @WorkerThread
    /* renamed from: k */
    public static boolean m19113k(AiCozeConfig cozeRobot, boolean isLoadBotInfo, CozeCourse course, CozeConMode conMode) {
        String strM19118i;
        if (isLoadBotInfo) {
            m19112g().m19123r(m19115o(cozeRobot));
        }
        if (conMode == CozeConMode.normal) {
            strM19118i = m19112g().m19117h(cozeRobot.getRobotId());
        } else {
            CozeConMode cozeConMode = CozeConMode.memory;
            strM19118i = conMode == cozeConMode ? m19112g().m19118i(cozeRobot.getRobotId(), cozeConMode) : null;
        }
        if (!TextUtils.isEmpty(strM19118i)) {
            return true;
        }
        CozeConversation cozeConversationM19110e = m19110e(cozeRobot.getAppId(), cozeRobot.getRobotId(), course);
        if (cozeConversationM19110e == null || TextUtils.isEmpty(cozeConversationM19110e.getConversationId())) {
            return false;
        }
        m19112g().m19122q(cozeRobot.getRobotId(), cozeConversationM19110e);
        return true;
    }

    /* renamed from: l */
    public static LiveData<Boolean> m19114l(final AiCozeConfig cozeRobot, final boolean isLoadBotInfo, final CozeCourse course, final CozeConMode conMode) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.coze.d
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(C5704f.m19113k(cozeRobot, isLoadBotInfo, course, conMode));
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.coze.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5704f.m19106a((AiCallData) obj);
            }
        });
    }

    /* renamed from: h */
    public String m19117h(String robotId) {
        return m19118i(robotId, CozeConMode.normal);
    }

    /* renamed from: m */
    public void m19120m() {
        this.f16960a.clear();
        this.f16961b.clear();
        f16959d = null;
    }

    /* renamed from: r */
    public void m19123r(AiCozeConfig cozeRobot) {
        if (cozeRobot != null) {
            this.f16960a.put(cozeRobot.getRobotId(), cozeRobot);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m19106a(AiCallData aiCallData) {
        boolean z11;
        if (aiCallData.isSuccess() && ((Boolean) aiCallData.getData()).booleanValue()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: b */
    public static /* synthetic */ CozeDataModel m19107b(AiCallData aiCallData) {
        if (aiCallData.getData() == null) {
            return new CozeDataModel();
        }
        return (CozeDataModel) aiCallData.getData();
    }

    /* renamed from: c */
    public static /* synthetic */ CozeDataModel m19108c(String str, String str2, CozeCourse cozeCourse) {
        CozeConversation cozeConversationM19110e = m19110e(str, str2, cozeCourse);
        CozeDataModel cozeDataModel = new CozeDataModel();
        if (cozeConversationM19110e != null && !TextUtils.isEmpty(cozeConversationM19110e.getConversationId())) {
            cozeDataModel.setResult(1);
            cozeDataModel.setData(cozeConversationM19110e);
            m19112g().m19122q(str2, cozeConversationM19110e);
        }
        return cozeDataModel;
    }

    @WorkerThread
    /* renamed from: o */
    public static AiCozeConfig m19115o(AiCozeConfig cozeRobot) {
        AiCozeConfig aiCozeConfigM19119j = m19112g().m19119j(cozeRobot.getRobotId());
        if (aiCozeConfigM19119j != null && aiCozeConfigM19119j.isPrepared()) {
            m19116p(cozeRobot, aiCozeConfigM19119j);
            return aiCozeConfigM19119j;
        }
        CozeRobotInfo data = null;
        try {
            C39533e0<CozeDataModel<CozeRobotInfo>> c39533e0Execute = C5706h.m19134j(cozeRobot.getAppId(), cozeRobot.getRobotId()).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                data = c39533e0Execute.m160413a().getData();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22905d(f16958c, "requestRobotInfo err:" + e11.getMessage());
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
    public static void m19116p(AiCozeConfig newRobot, AiCozeConfig cacheRobot) {
        if (TextUtils.isEmpty(newRobot.getRobotIcon())) {
            newRobot.setRobotIcon(cacheRobot.getRobotIcon());
        }
        if (TextUtils.isEmpty(newRobot.getRobotName())) {
            newRobot.setRobotName(cacheRobot.getRobotName());
        }
    }

    /* renamed from: i */
    public String m19118i(String robotId, CozeConMode conMode) {
        if (TextUtils.isEmpty(robotId)) {
            return null;
        }
        String str = this.f16961b.get(robotId);
        if (conMode == CozeConMode.normal && TextUtils.isEmpty(str)) {
            String strM136904a = C33835a.m136904a(C0092b.m378f().m385g(), robotId);
            if (!TextUtils.isEmpty(strM136904a)) {
                this.f16961b.put(robotId, strM136904a);
            }
            return strM136904a;
        }
        return str;
    }

    /* renamed from: j */
    public AiCozeConfig m19119j(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            return this.f16960a.get(robotId);
        }
        return null;
    }

    /* renamed from: n */
    public void m19121n(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            this.f16961b.remove(robotId);
            C33835a.m136906c(C0092b.m378f().m385g(), robotId);
        }
    }

    /* renamed from: q */
    public void m19122q(String robotId, CozeConversation conversation) {
        if (!TextUtils.isEmpty(robotId) && conversation != null) {
            this.f16961b.put(robotId, conversation.getConversationId());
            C33835a.m136907d(C0092b.m378f().m385g(), robotId, conversation);
        }
    }
}
