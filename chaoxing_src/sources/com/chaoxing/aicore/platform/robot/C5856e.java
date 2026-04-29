package com.chaoxing.aicore.platform.robot;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.platform.robot.model.RobotConversation;
import com.chaoxing.aicore.platform.robot.model.RobotDataModel;
import com.chaoxing.aicore.platform.robot.model.RobotInfo;
import com.chaoxing.aicore.platform.robot.repository.C5861d;
import com.chaoxing.android.log.C6335d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;
import p506d6.C32400a;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p956t4.C40175r;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5856e {

    /* renamed from: c */
    public static final String f17138c = "e";

    /* renamed from: d */
    public static volatile C5856e f17139d;

    /* renamed from: a */
    public final Map<String, AiRobotConfig> f17140a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, String> f17141b = new ConcurrentHashMap();

    /* renamed from: a */
    public static /* synthetic */ RobotDataModel m19615a(AiRobotConfig aiRobotConfig, C40175r c40175r) {
        RobotDataModel robotDataModel = new RobotDataModel();
        robotDataModel.setStatusCode(0);
        if (c40175r.m163307e() && c40175r.m163305a() != null) {
            RobotDataModel robotDataModel2 = (RobotDataModel) c40175r.m163305a();
            robotDataModel.setMsg(robotDataModel2.getMsg());
            if (robotDataModel2.getStatusCode() == 0 && robotDataModel2.getData() != null && ((RobotConversation) robotDataModel2.getData()).getCvsInfo() != null) {
                String conversationId = ((RobotConversation) robotDataModel2.getData()).getCvsInfo().getConversationId();
                if (!TextUtils.isEmpty(conversationId)) {
                    robotDataModel.setStatusCode(1);
                    robotDataModel.setData(conversationId);
                    m19619e().m19628n(aiRobotConfig, conversationId);
                }
            }
        }
        return robotDataModel;
    }

    /* renamed from: d */
    public static LiveData<RobotDataModel<String>> m19618d(final AiRobotConfig robot, CozeCourse cozeCourse) {
        return Transformations.map(C5861d.m19638b(robot, (cozeCourse == null || TextUtils.isEmpty(cozeCourse.getUnitId())) ? AiAccountManager.m18917c().m18919d().getFid() : cozeCourse.getUnitId()), new InterfaceC39210l() { // from class: com.chaoxing.aicore.platform.robot.d
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5856e.m19615a(robot, (C40175r) obj);
            }
        });
    }

    /* renamed from: e */
    public static C5856e m19619e() {
        if (f17139d == null) {
            synchronized (MessageCenter.class) {
                try {
                    if (f17139d == null) {
                        f17139d = new C5856e();
                    }
                } finally {
                }
            }
        }
        return f17139d;
    }

    /* renamed from: h */
    public static String m19620h(AiRobotConfig robot) {
        return robot.getRobotAppId() + "_" + robot.getRobotId();
    }

    /* renamed from: f */
    public AiRobotConfig m19623f(AiRobotConfig robot) {
        if (robot != null) {
            return this.f17140a.get(m19620h(robot));
        }
        return null;
    }

    /* renamed from: j */
    public LiveData<Boolean> m19626j(final AiRobotConfig robot, final CozeCourse cozeCourse) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.platform.robot.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f17134a.m19625i(robot, cozeCourse));
            }
        }).execute(), new InterfaceC39210l() { // from class: com.chaoxing.aicore.platform.robot.c
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C5856e.m19616b((AiCallData) obj);
            }
        });
    }

    /* renamed from: k */
    public void m19627k() {
        this.f17140a.clear();
        f17139d = null;
    }

    /* renamed from: n */
    public void m19628n(AiRobotConfig robot, String conversationId) {
        if (robot == null || TextUtils.isEmpty(conversationId)) {
            return;
        }
        String strM19620h = m19620h(robot);
        this.f17141b.put(m19620h(robot), conversationId);
        C32400a.m132015d(C0092b.m378f().m385g(), strM19620h, conversationId);
    }

    /* renamed from: o */
    public void m19629o(AiRobotConfig robot) {
        this.f17140a.put(m19620h(robot), robot);
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m19616b(AiCallData aiCallData) {
        boolean z11;
        if (aiCallData.isSuccess() && ((Boolean) aiCallData.getData()).booleanValue()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:8:0x0011, B:10:0x001b, B:14:0x002e, B:16:0x003c, B:18:0x0042, B:20:0x004f, B:22:0x005b, B:13:0x0022), top: B:29:0x0011 }] */
    @WorkerThread
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AiRobotConfig m19621l(AiRobotConfig robot, CozeCourse cozeCourse) {
        String unitId;
        AiRobotConfig aiRobotConfigM19623f = m19619e().m19623f(robot);
        if (aiRobotConfigM19623f != null) {
            m19622m(robot, aiRobotConfigM19623f);
            return robot;
        }
        RobotInfo data = null;
        if (cozeCourse != null) {
            try {
                if (!TextUtils.isEmpty(cozeCourse.getUnitId())) {
                    unitId = cozeCourse.getUnitId();
                } else {
                    unitId = AiAccountManager.m18917c().m18919d().getFid();
                }
                C39533e0<RobotDataModel<RobotInfo>> c39533e0Execute = C5861d.m19641e(robot, unitId).execute();
                if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getStatusCode() == 1 && c39533e0Execute.m160413a().getData() != null) {
                    data = c39533e0Execute.m160413a().getData();
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22905d(f17138c, "requestRobotInfo err:" + e11.getMessage());
            }
        }
        if (data == null) {
            return robot;
        }
        robot.setRobotIcon(data.getAvatar());
        robot.setRobotName(data.getRobotNickname());
        robot.setWelList(data.getWelText());
        return robot;
    }

    /* renamed from: m */
    public static void m19622m(AiRobotConfig newRobot, AiRobotConfig cacheRobot) {
        if (TextUtils.isEmpty(newRobot.getRobotIcon())) {
            newRobot.setRobotIcon(cacheRobot.getRobotIcon());
        }
        if (TextUtils.isEmpty(newRobot.getRobotName())) {
            newRobot.setRobotName(cacheRobot.getRobotName());
        }
        newRobot.setWelList(cacheRobot.getWelList());
    }

    /* renamed from: g */
    public String m19624g(AiRobotConfig robot) {
        String strM19620h = m19620h(robot);
        String str = this.f17141b.get(strM19620h);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strM132012a = C32400a.m132012a(C0092b.m378f().m385g(), strM19620h);
        if (!TextUtils.isEmpty(strM132012a)) {
            this.f17141b.put(strM19620h, strM132012a);
        }
        return strM132012a;
    }

    @WorkerThread
    /* renamed from: i */
    public boolean m19625i(AiRobotConfig robot, CozeCourse cozeCourse) {
        m19629o(m19621l(robot, cozeCourse));
        return true;
    }
}
