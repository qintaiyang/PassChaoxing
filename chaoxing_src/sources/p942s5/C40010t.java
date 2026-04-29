package p942s5;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.find.bean.SourceConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.p207db.AiMessageCacheDatabase;
import com.chaoxing.aicore.persistent.message.p207db.model.AiRobotCache;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.umeng.analytics.pro.C30777bt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p006a5.C0092b;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p957t5.InterfaceC40194c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40010t {
    @NonNull
    /* renamed from: d */
    public static SourceConfig m162663d(@NonNull CozeCourse course) {
        SourceConfig sourceConfig = new SourceConfig();
        sourceConfig.setCourseId(course.getCourseId());
        sourceConfig.setClazzId(course.getClazzId());
        sourceConfig.setCpi(course.getPersonId());
        sourceConfig.setUt(course.isTeacher() ? "t" : C30777bt.f117964aN);
        sourceConfig.setUnitId(course.getUnitId());
        return sourceConfig;
    }

    @WorkerThread
    /* renamed from: e */
    public static List<AiRobotCache> m162664e(String uid, List<String> robotIds, String source) {
        if (robotIds == null || robotIds.isEmpty()) {
            return null;
        }
        return m162666g(uid).mo163339d(robotIds, source);
    }

    @WorkerThread
    /* renamed from: f */
    public static Map<String, AiRobotCache> m162665f(String uid, List<String> robotIds, String source) {
        HashMap map = new HashMap();
        List<AiRobotCache> listM162664e = m162664e(uid, robotIds, source);
        if (listM162664e != null) {
            for (AiRobotCache aiRobotCache : listM162664e) {
                map.put(source + "_" + aiRobotCache.getRobot_id(), aiRobotCache);
            }
        }
        return map;
    }

    @WorkerThread
    /* renamed from: h */
    public static void m162667h(@NonNull String puid, @NonNull AiCozeConfig robot, @Nullable CozeCourse course) {
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setApp_id(robot.getAppId());
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.coze.name());
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            aiRobotCache.setSourceConfig(m162663d(course));
        }
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m162673n(puid, aiRobotCache);
    }

    @WorkerThread
    /* renamed from: j */
    public static void m162669j(@NonNull String puid, @NonNull LearningRobot robot, @Nullable CozeCourse course) {
        if (course == null || TextUtils.isEmpty(course.getCourseId())) {
            return;
        }
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.learning.name());
        aiRobotCache.setSourceConfig(m162663d(course));
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m162673n(puid, aiRobotCache);
    }

    @WorkerThread
    /* renamed from: l */
    public static void m162671l(@NonNull String puid, @NonNull AiRobotConfig robot, @Nullable CozeCourse course) {
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setApp_id(robot.getRobotAppId());
        aiRobotCache.setApp_key(robot.getRobotAppKey());
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.robot.name());
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            aiRobotCache.setSourceConfig(m162663d(course));
        }
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m162673n(puid, aiRobotCache);
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m162660a(String str, LearningRobot learningRobot, CozeCourse cozeCourse) {
        m162669j(str, learningRobot, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m162661b(String str, AiCozeConfig aiCozeConfig, CozeCourse cozeCourse) {
        m162667h(str, aiCozeConfig, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m162662c(String str, AiRobotConfig aiRobotConfig, CozeCourse cozeCourse) {
        m162671l(str, aiRobotConfig, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: g */
    public static InterfaceC40194c m162666g(String uid) {
        Application applicationM385g = C0092b.m378f().m385g();
        if (TextUtils.isEmpty(uid)) {
            uid = "guest";
        }
        return AiMessageCacheDatabase.m19360h(applicationM385g, uid).mo19362j();
    }

    @MainThread
    /* renamed from: i */
    public static void m162668i(@NonNull final AiCozeConfig robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m18917c().m18919d().getUid();
        C38902a.m158854c(new InterfaceC38904c() { // from class: s5.r
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40010t.m162661b(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @MainThread
    /* renamed from: k */
    public static void m162670k(@NonNull final LearningRobot robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m18917c().m18919d().getUid();
        C38902a.m158854c(new InterfaceC38904c() { // from class: s5.q
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40010t.m162660a(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @MainThread
    /* renamed from: m */
    public static void m162672m(@NonNull final AiRobotConfig robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m18917c().m18919d().getUid();
        C38902a.m158854c(new InterfaceC38904c() { // from class: s5.s
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C40010t.m162662c(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    /* renamed from: n */
    public static void m162673n(String puid, AiRobotCache robot) {
        try {
            InterfaceC40194c interfaceC40194cM162666g = m162666g(puid);
            AiRobotCache aiRobotCacheMo163336a = interfaceC40194cM162666g.mo163336a(robot.getRobot_id(), robot.getSource());
            if (aiRobotCacheMo163336a != null) {
                robot.setId(aiRobotCacheMo163336a.getId());
                robot.setCreateTime(aiRobotCacheMo163336a.getCreateTime());
                interfaceC40194cM162666g.mo163337b(robot);
                return;
            }
            interfaceC40194cM162666g.mo163338c(robot);
        } catch (Exception unused) {
        }
    }
}
