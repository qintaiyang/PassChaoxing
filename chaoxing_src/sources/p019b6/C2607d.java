package p019b6;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningConversation;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSourceKey;
import com.chaoxing.aicore.platform.learning.model.LearningWelcome;
import com.chaoxing.aicore.platform.learning.repository.C5324e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import p286n4.C6284a;
import p286n4.C6289f;
import p286n4.InterfaceC6286c;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p343s5.C7202o;
import p363u5.AbstractC7384m;
import p363u5.C7379h;
import q50.l;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2607d {

    /* renamed from: c */
    public static final String f2005c = "learning_robot_";

    /* renamed from: d */
    public static final C2607d f2006d = new C2607d();

    /* renamed from: a */
    public final Map<String, LearningRobot> f2007a = new HashMap();

    /* renamed from: b */
    public final Map<String, String> f2008b = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b6.d$b */
    public class b implements InterfaceC6808f<LearningDataModel<LearningConversation>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f2009a;

        public b(final MutableLiveData val$conLiveData) {
            this.f2009a = val$conLiveData;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<LearningDataModel<LearningConversation>> call, Throwable throwable) {
            this.f2009a.postValue(new LearningDataModel());
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<LearningDataModel<LearningConversation>> call, C6807e0<LearningDataModel<LearningConversation>> response) {
            LearningDataModel learningDataModel = new LearningDataModel();
            if (response.m22286g() && response.m22282a() != null) {
                LearningDataModel<LearningConversation> learningDataModelM22282a = response.m22282a();
                if (learningDataModelM22282a.getResult() == 1 && learningDataModelM22282a.getData() != null) {
                    learningDataModel.setResult(1);
                    learningDataModel.setData(learningDataModelM22282a.getData().getConversationid());
                }
            }
            this.f2009a.postValue(learningDataModel);
        }
    }

    @WorkerThread
    /* renamed from: o */
    public static boolean m1957o(LearningRobot robot, String content, String conversationId) {
        try {
            C6807e0<LearningDataModel<LearningSourceKey>> c6807e0Execute = C5324e.m16341s(robot, content, conversationId).execute();
            if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
                return c6807e0Execute.m22282a().getResult() == 1;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return false;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b6.d$a */
    public class a extends C6289f<AiTipMessage> {
        @Override // p286n4.C6289f, p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<AiTipMessage> data) {
            if (data.isSuccess() && data.getData() != null) {
                MessageCenter.m16064q().m16080x(data.getData());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ LearningDataModel m1950b(C2607d c2607d, LearningRobot learningRobot, CozeCourse cozeCourse) {
        LearningRobot learningRobot2 = c2607d.f2007a.get(learningRobot.getRobotId());
        if (learningRobot2 != null) {
            learningRobot.setWelcome(learningRobot2.getWelcome());
            learningRobot.setLastAnaData(learningRobot2.getLastAnaData());
        }
        if (learningRobot.getWelcome() == null) {
            LearningDataModel<LearningWelcome> learningDataModelM1956l = m1956l(cozeCourse);
            if (learningDataModelM1956l.getResult() == 1 && learningDataModelM1956l.getData() != null) {
                learningRobot.setWelcome(learningDataModelM1956l.getData());
            }
        }
        LearningDataModel<LearningRobot> learningDataModelM1955k = m1955k(cozeCourse);
        if (learningDataModelM1955k.getResult() == 1 && learningDataModelM1955k.getData() != null) {
            LearningRobot data = learningDataModelM1955k.getData();
            c2607d.m1966r(learningRobot, data.getClazzList());
            learningRobot.setMode(data.getMode());
            learningRobot.setClazzList(data.getClazzList());
            learningRobot.setLearningDataSource(data.getLearningDataSource());
            learningRobot.setSpecialDataDataSource(data.getSpecialDataDataSource());
            learningRobot.setCommonQuestions(data.getCommonQuestions());
            learningRobot.setLearningDesc(data.getLearningDesc());
            learningRobot.setSpecialDesc(data.getSpecialDesc());
            learningRobot.setDislikes(data.getDislikes());
            learningDataModelM1955k.setData(learningRobot);
        }
        c2607d.f2007a.put(learningRobot.getRobotId(), learningRobot);
        return learningDataModelM1955k;
    }

    /* renamed from: c */
    public static LiveData<LearningDataModel<String>> m1951c(LearningRobot robot) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        CozeCourse cozeCourse = robot.getCozeCourse();
        C5324e.m16328f(cozeCourse.getCourseId(), robot.getCurAnaData().m16286a(), cozeCourse.getPersonId()).mo22261i(new b(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public static C2607d m1954g() {
        return f2006d;
    }

    /* renamed from: p */
    public static String m1958p(String courseId) {
        return f2005c + courseId;
    }

    /* renamed from: e */
    public void m1959e() {
        this.f2008b.clear();
    }

    /* renamed from: h */
    public List<LearningClazz> m1960h(LearningRobot robot) {
        List<LearningClazz> arrayList = new ArrayList<>();
        if (robot != null) {
            arrayList = robot.getCurAnaData().m16286a();
        }
        return arrayList == null ? new ArrayList() : arrayList;
    }

    /* renamed from: i */
    public String m1961i(String robotId) {
        return this.f2008b.get(robotId);
    }

    /* renamed from: m */
    public LiveData<LearningDataModel<LearningRobot>> m1963m(final LearningRobot robot, final CozeCourse course) {
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: b6.a
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C2607d.m1950b(this.f1999a, robot, course);
            }
        }).execute(), new l() { // from class: b6.b
            public final Object invoke(Object obj) {
                return (LearningDataModel) ((com.chaoxing.aicommon.async2.AiCallData) obj).getData();
            }
        });
    }

    /* renamed from: r */
    public final void m1966r(LearningRobot robot, List<LearningClazz> clazzList) {
        if (clazzList == null || clazzList.isEmpty()) {
            return;
        }
        LearningClazz learningClazz = clazzList.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(learningClazz);
        robot.getLastAnaData().m16292g(arrayList);
        robot.getCurAnaData().m16292g(arrayList);
    }

    /* renamed from: a */
    public static /* synthetic */ AiTipMessage m1949a(String str, long j9, String str2) {
        AbstractC7384m abstractC7384mM24138u = C7202o.m24138u(a5.b.f().g(), str, j9, AiPlatform.learning.name());
        if (abstractC7384mM24138u != null && !(abstractC7384mM24138u instanceof C7379h)) {
            if (!(abstractC7384mM24138u instanceof AiTipMessage) || ((AiTipMessage) abstractC7384mM24138u).m16179w0() != AiTipMessage.Type.clear_context) {
                AiTipMessage aiTipMessageM16143w = C5281m.m16143w(UUID.randomUUID().toString());
                aiTipMessageM16143w.m24693f0(str);
                aiTipMessageM16143w.m24716r0(str2);
                aiTipMessageM16143w.m16180x0(AiTipMessage.Type.clear_context);
                aiTipMessageM16143w.m24676U(abstractC7384mM24138u.m24692f() + 1);
                aiTipMessageM16143w.m24714q0(abstractC7384mM24138u.m24692f() + 1);
                aiTipMessageM16143w.m24687c0(abstractC7384mM24138u.m24710o());
                return aiTipMessageM16143w;
            }
            return null;
        }
        return null;
    }

    /* renamed from: d */
    public static void m1952d(final String robotId, final long lastTime, final String conversationId) {
        if (TextUtils.isEmpty(conversationId)) {
            return;
        }
        C6284a.m20988a(new InterfaceC6286c() { // from class: b6.c
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C2607d.m1949a(robotId, lastTime, conversationId);
            }
        }).mo20990a(new a());
    }

    @WorkerThread
    /* renamed from: f */
    public static String m1953f(LearningRobot robot) {
        CozeCourse cozeCourse = robot.getCozeCourse();
        try {
            C6807e0<LearningDataModel<LearningConversation>> c6807e0Execute = C5324e.m16328f(cozeCourse.getCourseId(), robot.getCurAnaData().m16286a(), cozeCourse.getPersonId()).execute();
            if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
                LearningDataModel<LearningConversation> learningDataModelM22282a = c6807e0Execute.m22282a();
                if (learningDataModelM22282a.getResult() == 1 && learningDataModelM22282a.getData() != null) {
                    return learningDataModelM22282a.getData().getConversationid();
                }
                return null;
            }
            return null;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @WorkerThread
    /* renamed from: k */
    public static LearningDataModel<LearningRobot> m1955k(CozeCourse course) {
        try {
            C6807e0<LearningDataModel<LearningRobot>> c6807e0Execute = C5324e.m16335m(course.getCourseId(), course.getPersonId()).execute();
            if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
                return c6807e0Execute.m22282a();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return new LearningDataModel<>();
    }

    @WorkerThread
    /* renamed from: l */
    public static LearningDataModel<LearningWelcome> m1956l(CozeCourse course) {
        try {
            C6807e0<LearningDataModel<LearningWelcome>> c6807e0Execute = C5324e.m16337o(course.getCourseId(), course.getPersonId()).execute();
            if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
                return c6807e0Execute.m22282a();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        return new LearningDataModel<>();
    }

    /* renamed from: j */
    public LearningRobot m1962j(String robotId) {
        if (!TextUtils.isEmpty(robotId)) {
            return this.f2007a.get(robotId);
        }
        return null;
    }

    /* renamed from: n */
    public void m1964n() {
        m1959e();
        this.f2007a.clear();
    }

    /* renamed from: q */
    public void m1965q(String robotId, String conversationId) {
        if (!TextUtils.isEmpty(robotId) && !TextUtils.isEmpty(conversationId)) {
            this.f2008b.put(robotId, conversationId);
        }
    }
}
