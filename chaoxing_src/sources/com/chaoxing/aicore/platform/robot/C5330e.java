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
import com.chaoxing.aicore.platform.robot.repository.C5335d;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import p184d6.C5702a;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p352t4.C7271r;
import q50.l;
import retrofit2.C6807e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5330e {

    /* renamed from: c */
    public static final String f15411c = "e";

    /* renamed from: d */
    public static volatile C5330e f15412d;

    /* renamed from: a */
    public final Map<String, AiRobotConfig> f15413a = new ConcurrentHashMap();

    /* renamed from: b */
    public final Map<String, String> f15414b = new ConcurrentHashMap();

    /* renamed from: a */
    public static /* synthetic */ RobotDataModel m16355a(AiRobotConfig aiRobotConfig, C7271r c7271r) throws JSONException {
        RobotDataModel robotDataModel = new RobotDataModel();
        robotDataModel.setStatusCode(0);
        if (c7271r.m24407e() && c7271r.m24405a() != null) {
            RobotDataModel robotDataModel2 = (RobotDataModel) c7271r.m24405a();
            robotDataModel.setMsg(robotDataModel2.getMsg());
            if (robotDataModel2.getStatusCode() == 0 && robotDataModel2.getData() != null && ((RobotConversation) robotDataModel2.getData()).getCvsInfo() != null) {
                String conversationId = ((RobotConversation) robotDataModel2.getData()).getCvsInfo().getConversationId();
                if (!TextUtils.isEmpty(conversationId)) {
                    robotDataModel.setStatusCode(1);
                    robotDataModel.setData(conversationId);
                    m16359e().m16368n(aiRobotConfig, conversationId);
                }
            }
        }
        return robotDataModel;
    }

    /* renamed from: d */
    public static LiveData<RobotDataModel<String>> m16358d(final AiRobotConfig robot, CozeCourse cozeCourse) {
        return Transformations.map(C5335d.m16378b(robot, (cozeCourse == null || TextUtils.isEmpty(cozeCourse.getUnitId())) ? AiAccountManager.m15657c().m15659d().getFid() : cozeCourse.getUnitId()), new l() { // from class: com.chaoxing.aicore.platform.robot.d
            public final Object invoke(Object obj) {
                return C5330e.m16355a(robot, (C7271r) obj);
            }
        });
    }

    /* renamed from: e */
    public static C5330e m16359e() {
        if (f15412d == null) {
            synchronized (MessageCenter.class) {
                try {
                    if (f15412d == null) {
                        f15412d = new C5330e();
                    }
                } finally {
                }
            }
        }
        return f15412d;
    }

    /* renamed from: h */
    public static String m16360h(AiRobotConfig robot) {
        return robot.getRobotAppId() + "_" + robot.getRobotId();
    }

    /* renamed from: f */
    public AiRobotConfig m16363f(AiRobotConfig robot) {
        if (robot != null) {
            return this.f15413a.get(m16360h(robot));
        }
        return null;
    }

    /* renamed from: j */
    public LiveData<Boolean> m16366j(final AiRobotConfig robot, final CozeCourse cozeCourse) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: com.chaoxing.aicore.platform.robot.b
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return Boolean.valueOf(this.f15407a.m16365i(robot, cozeCourse));
            }
        }).execute(), new l() { // from class: com.chaoxing.aicore.platform.robot.c
            public final Object invoke(Object obj) {
                return C5330e.m16356b((AiCallData) obj);
            }
        });
    }

    /* renamed from: k */
    public void m16367k() {
        this.f15413a.clear();
        f15412d = null;
    }

    /* renamed from: n */
    public void m16368n(AiRobotConfig robot, String conversationId) throws JSONException {
        if (robot == null || TextUtils.isEmpty(conversationId)) {
            return;
        }
        String strM16360h = m16360h(robot);
        this.f15414b.put(m16360h(robot), conversationId);
        C5702a.m19221d(a5.b.f().g(), strM16360h, conversationId);
    }

    /* renamed from: o */
    public void m16369o(AiRobotConfig robot) {
        this.f15413a.put(m16360h(robot), robot);
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m16356b(AiCallData aiCallData) {
        boolean z9;
        if (aiCallData.isSuccess() && ((Boolean) aiCallData.getData()).booleanValue()) {
            z9 = true;
        } else {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:8:0x0011, B:10:0x001b, B:14:0x002e, B:16:0x003c, B:18:0x0042, B:20:0x004f, B:22:0x005b, B:13:0x0022), top: B:29:0x0011 }] */
    @WorkerThread
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AiRobotConfig m16361l(AiRobotConfig robot, CozeCourse cozeCourse) {
        String unitId;
        AiRobotConfig aiRobotConfigM16363f = m16359e().m16363f(robot);
        if (aiRobotConfigM16363f != null) {
            m16362m(robot, aiRobotConfigM16363f);
            return robot;
        }
        RobotInfo data = null;
        if (cozeCourse != null) {
            try {
                if (!TextUtils.isEmpty(cozeCourse.getUnitId())) {
                    unitId = cozeCourse.getUnitId();
                } else {
                    unitId = AiAccountManager.m15657c().m15659d().getFid();
                }
                C6807e0<RobotDataModel<RobotInfo>> c6807e0Execute = C5335d.m16381e(robot, unitId).execute();
                if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null && c6807e0Execute.m22282a().getStatusCode() == 1 && c6807e0Execute.m22282a().getData() != null) {
                    data = c6807e0Execute.m22282a().getData();
                }
            } catch (Exception e10) {
                com.chaoxing.android.log.d.d().u().d(f15411c, "requestRobotInfo err:" + e10.getMessage());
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
    public static void m16362m(AiRobotConfig newRobot, AiRobotConfig cacheRobot) {
        if (TextUtils.isEmpty(newRobot.getRobotIcon())) {
            newRobot.setRobotIcon(cacheRobot.getRobotIcon());
        }
        if (TextUtils.isEmpty(newRobot.getRobotName())) {
            newRobot.setRobotName(cacheRobot.getRobotName());
        }
        newRobot.setWelList(cacheRobot.getWelList());
    }

    /* renamed from: g */
    public String m16364g(AiRobotConfig robot) {
        String strM16360h = m16360h(robot);
        String str = this.f15414b.get(strM16360h);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strM19218a = C5702a.m19218a(a5.b.f().g(), strM16360h);
        if (!TextUtils.isEmpty(strM19218a)) {
            this.f15414b.put(strM16360h, strM19218a);
        }
        return strM19218a;
    }

    @WorkerThread
    /* renamed from: i */
    public boolean m16365i(AiRobotConfig robot, CozeCourse cozeCourse) {
        m16369o(m16361l(robot, cozeCourse));
        return true;
    }
}
