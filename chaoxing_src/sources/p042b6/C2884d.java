package p042b6;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningConversation;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSourceKey;
import com.chaoxing.aicore.platform.learning.model.LearningWelcome;
import com.chaoxing.aicore.platform.learning.repository.C5850e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p006a5.C0092b;
import p776n4.C37868a;
import p776n4.C37873f;
import p776n4.InterfaceC37870c;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p942s5.C40005o;
import p978u5.AbstractC40454m;
import p978u5.C40449h;
import q50.InterfaceC39210l;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2884d {

    /* renamed from: c */
    public static final String f2878c = "learning_robot_";

    /* renamed from: d */
    public static final C2884d f2879d = new C2884d();

    /* renamed from: a */
    public final Map<String, LearningRobot> f2880a = new HashMap();

    /* renamed from: b */
    public final Map<String, String> f2881b = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b6.d$b */
    public class b implements InterfaceC39534f<LearningDataModel<LearningConversation>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f2882a;

        public b(final MutableLiveData val$conLiveData) {
            this.f2882a = val$conLiveData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<LearningDataModel<LearningConversation>> call, Throwable throwable) {
            this.f2882a.postValue(new LearningDataModel());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<LearningDataModel<LearningConversation>> call, C39533e0<LearningDataModel<LearningConversation>> response) {
            LearningDataModel learningDataModel = new LearningDataModel();
            if (response.m160417g() && response.m160413a() != null) {
                LearningDataModel<LearningConversation> learningDataModelM160413a = response.m160413a();
                if (learningDataModelM160413a.getResult() == 1 && learningDataModelM160413a.getData() != null) {
                    learningDataModel.setResult(1);
                    learningDataModel.setData(learningDataModelM160413a.getData().getConversationid());
                }
            }
            this.f2882a.postValue(learningDataModel);
        }
    }

    @WorkerThread
    /* renamed from: o */
    public static boolean m3986o(LearningRobot robot, String content, String conversationId) {
        try {
            C39533e0<LearningDataModel<LearningSourceKey>> c39533e0Execute = C5850e.m19601s(robot, content, conversationId).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                return c39533e0Execute.m160413a().getResult() == 1;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b6.d$a */
    public class a extends C37873f<AiTipMessage> {
        @Override // p776n4.C37873f, p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<AiTipMessage> data) {
            if (data.isSuccess() && data.getData() != null) {
                MessageCenter.m19324q().m19340x(data.getData());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ LearningDataModel m3979b(C2884d c2884d, LearningRobot learningRobot, CozeCourse cozeCourse) {
        LearningRobot learningRobot2 = c2884d.f2880a.get(learningRobot.getRobotId());
        if (learningRobot2 != null) {
            learningRobot.setWelcome(learningRobot2.getWelcome());
            learningRobot.setLastAnaData(learningRobot2.getLastAnaData());
        }
        if (learningRobot.getWelcome() == null) {
            LearningDataModel<LearningWelcome> learningDataModelM3985l = m3985l(cozeCourse);
            if (learningDataModelM3985l.getResult() == 1 && learningDataModelM3985l.getData() != null) {
                learningRobot.setWelcome(learningDataModelM3985l.getData());
            }
        }
        LearningDataModel<LearningRobot> learningDataModelM3984k = m3984k(cozeCourse);
        if (learningDataModelM3984k.getResult() == 1 && learningDataModelM3984k.getData() != null) {
            LearningRobot data = learningDataModelM3984k.getData();
            c2884d.m3995r(learningRobot, data.getClazzList());
            learningRobot.setMode(data.getMode());
            learningRobot.setClazzList(data.getClazzList());
            learningRobot.setLearningDataSource(data.getLearningDataSource());
            learningRobot.setSpecialDataDataSource(data.getSpecialDataDataSource());
            learningRobot.setCommonQuestions(data.getCommonQuestions());
            learningRobot.setLearningDesc(data.getLearningDesc());
            learningRobot.setSpecialDesc(data.getSpecialDesc());
            learningRobot.setDislikes(data.getDislikes());
            learningDataModelM3984k.setData(learningRobot);
        }
        c2884d.f2880a.put(learningRobot.getRobotId(), learningRobot);
        return learningDataModelM3984k;
    }

    /* renamed from: c */
    public static LiveData<LearningDataModel<String>> m3980c(LearningRobot robot) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        CozeCourse cozeCourse = robot.getCozeCourse();
        C5850e.m19588f(cozeCourse.getCourseId(), robot.getCurAnaData().m19546a(), cozeCourse.getPersonId()).mo160392i(new b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public static C2884d m3983g() {
        return f2879d;
    }

    /* renamed from: p */
    public static String m3987p(String courseId) {
        return f2878c + courseId;
    }

    /* renamed from: e */
    public void m3988e() {
        this.f2881b.clear();
    }

    /* renamed from: h */
    public List<LearningClazz> m3989h(LearningRobot robot) {
        List<LearningClazz> arrayList = new ArrayList<>();
        if (robot != null) {
            arrayList = robot.getCurAnaData().m19546a();
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* renamed from: i */
    public String m3990i(String robotId) {
        return this.f2881b.get(robotId);
    }

    /* renamed from: m */
    public LiveData<LearningDataModel<LearningRobot>> m3992m(final LearningRobot robot, final CozeCourse course) {
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: b6.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C2884d.m3979b(this.f2872a, robot, course);
            }
        }).execute(), new InterfaceC39210l() { // from class: b6.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (LearningDataModel) ((com.chaoxing.aicommon.async2.AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: r */
    public final void m3995r(LearningRobot robot, List<LearningClazz> clazzList) {
        if (clazzList == null || clazzList.isEmpty()) {
            return;
        }
        LearningClazz learningClazz = clazzList.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(learningClazz);
        robot.getLastAnaData().m19552g(arrayList);
        robot.getCurAnaData().m19552g(arrayList);
    }

    /* renamed from: a */
    public static /* synthetic */ AiTipMessage m3978a(String str, long j11, String str2) {
        AbstractC40454m abstractC40454mM162653u = C40005o.m162653u(C0092b.m378f().m385g(), str, j11, AiPlatform.learning.name());
        if (abstractC40454mM162653u != null && !(abstractC40454mM162653u instanceof C40449h)) {
            if (!(abstractC40454mM162653u instanceof AiTipMessage) || ((AiTipMessage) abstractC40454mM162653u).m19439w0() != AiTipMessage.Type.clear_context) {
                AiTipMessage aiTipMessageM19403w = C5807m.m19403w(UUID.randomUUID().toString());
                aiTipMessageM19403w.m164471f0(str);
                aiTipMessageM19403w.m164494r0(str2);
                aiTipMessageM19403w.m19440x0(AiTipMessage.Type.clear_context);
                aiTipMessageM19403w.m164454U(abstractC40454mM162653u.m164470f() + 1);
                aiTipMessageM19403w.m164492q0(abstractC40454mM162653u.m164470f() + 1);
                aiTipMessageM19403w.m164465c0(abstractC40454mM162653u.m164488o());
                return aiTipMessageM19403w;
            }
            return null;
        }
        return null;
    }

    /* renamed from: d */
    public static void m3981d(final String robotId, final long lastTime, final String conversationId) {
        if (TextUtils.isEmpty(conversationId)) {
            return;
        }
        C37868a.m155840a(new InterfaceC37870c() { // from class: b6.c
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C2884d.m3978a(robotId, lastTime, conversationId);
            }
        }).mo155842a(new a());
    }

    @WorkerThread
    /* renamed from: f */
    public static String m3982f(LearningRobot robot) {
        CozeCourse cozeCourse = robot.getCozeCourse();
        try {
            C39533e0<LearningDataModel<LearningConversation>> c39533e0Execute = C5850e.m19588f(cozeCourse.getCourseId(), robot.getCurAnaData().m19546a(), cozeCourse.getPersonId()).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                LearningDataModel<LearningConversation> learningDataModelM160413a = c39533e0Execute.m160413a();
                if (learningDataModelM160413a.getResult() == 1 && learningDataModelM160413a.getData() != null) {
                    return learningDataModelM160413a.getData().getConversationid();
                }
                return null;
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @WorkerThread
    /* renamed from: k */
    public static LearningDataModel<LearningRobot> m3984k(CozeCourse course) {
        try {
            C39533e0<LearningDataModel<LearningRobot>> c39533e0Execute = C5850e.m19595m(course.getCourseId(), course.getPersonId()).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                return c39533e0Execute.m160413a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return new LearningDataModel<>();
    }

    @WorkerThread
    /* renamed from: l */
    public static LearningDataModel<LearningWelcome> m3985l(CozeCourse course) {
        try {
            C39533e0<LearningDataModel<LearningWelcome>> c39533e0Execute = C5850e.m19597o(course.getCourseId(), course.getPersonId()).execute();
            if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
                return c39533e0Execute.m160413a();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return new LearningDataModel<>();
    }

    /* renamed from: j */
    public LearningRobot m3991j(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            return this.f2880a.get(robotId);
        }
        return null;
    }

    /* renamed from: n */
    public void m3993n() {
        m3988e();
        this.f2880a.clear();
    }

    /* renamed from: q */
    public void m3994q(String robotId, String conversationId) {
        if (!TextUtils.isEmpty(robotId) && !TextUtils.isEmpty(conversationId)) {
            this.f2881b.put(robotId, conversationId);
        }
    }
}
