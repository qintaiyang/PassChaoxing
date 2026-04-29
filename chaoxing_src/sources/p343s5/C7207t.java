package p343s5;

import a5.b;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.aicommon.AiEmptyObserver;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.find.bean.SourceConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.p174db.AiMessageCacheDatabase;
import com.chaoxing.aicore.persistent.message.p174db.model.AiRobotCache;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p353t5.InterfaceC7275c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s5.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7207t {
    @NonNull
    /* renamed from: d */
    public static SourceConfig m24148d(@NonNull CozeCourse course) {
        SourceConfig sourceConfig = new SourceConfig();
        sourceConfig.setCourseId(course.getCourseId());
        sourceConfig.setClazzId(course.getClazzId());
        sourceConfig.setCpi(course.getPersonId());
        sourceConfig.setUt(course.isTeacher() ? DispatchConstants.TIMESTAMP : "u");
        sourceConfig.setUnitId(course.getUnitId());
        return sourceConfig;
    }

    @WorkerThread
    /* renamed from: e */
    public static List<AiRobotCache> m24149e(String uid, List<String> robotIds, String source) {
        if (robotIds == null || robotIds.isEmpty()) {
            return null;
        }
        return m24151g(uid).mo24439d(robotIds, source);
    }

    @WorkerThread
    /* renamed from: f */
    public static Map<String, AiRobotCache> m24150f(String uid, List<String> robotIds, String source) {
        HashMap map = new HashMap();
        List<AiRobotCache> listM24149e = m24149e(uid, robotIds, source);
        if (listM24149e != null) {
            for (AiRobotCache aiRobotCache : listM24149e) {
                map.put(source + "_" + aiRobotCache.getRobot_id(), aiRobotCache);
            }
        }
        return map;
    }

    @WorkerThread
    /* renamed from: h */
    public static void m24152h(@NonNull String puid, @NonNull AiCozeConfig robot, @Nullable CozeCourse course) {
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setApp_id(robot.getAppId());
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.coze.name());
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            aiRobotCache.setSourceConfig(m24148d(course));
        }
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m24158n(puid, aiRobotCache);
    }

    @WorkerThread
    /* renamed from: j */
    public static void m24154j(@NonNull String puid, @NonNull LearningRobot robot, @Nullable CozeCourse course) {
        if (course == null || TextUtils.isEmpty(course.getCourseId())) {
            return;
        }
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.learning.name());
        aiRobotCache.setSourceConfig(m24148d(course));
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m24158n(puid, aiRobotCache);
    }

    @WorkerThread
    /* renamed from: l */
    public static void m24156l(@NonNull String puid, @NonNull AiRobotConfig robot, @Nullable CozeCourse course) {
        AiRobotCache aiRobotCache = new AiRobotCache();
        aiRobotCache.setApp_id(robot.getRobotAppId());
        aiRobotCache.setApp_key(robot.getRobotAppKey());
        aiRobotCache.setRobot_id(robot.getRobotId());
        aiRobotCache.setName(robot.getRobotName());
        aiRobotCache.setIcon(robot.getRobotIcon());
        aiRobotCache.setSource(AiPlatform.robot.name());
        if (course != null && !TextUtils.isEmpty(course.getCourseId())) {
            aiRobotCache.setSourceConfig(m24148d(course));
        }
        aiRobotCache.setCreateTime(System.currentTimeMillis());
        aiRobotCache.setUpdateTime(System.currentTimeMillis());
        m24158n(puid, aiRobotCache);
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m24145a(String str, LearningRobot learningRobot, CozeCourse cozeCourse) {
        m24154j(str, learningRobot, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: b */
    public static /* synthetic */ Boolean m24146b(String str, AiCozeConfig aiCozeConfig, CozeCourse cozeCourse) {
        m24152h(str, aiCozeConfig, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: c */
    public static /* synthetic */ Boolean m24147c(String str, AiRobotConfig aiRobotConfig, CozeCourse cozeCourse) {
        m24156l(str, aiRobotConfig, cozeCourse);
        return Boolean.TRUE;
    }

    /* renamed from: g */
    public static InterfaceC7275c m24151g(String uid) {
        Application applicationG = b.f().g();
        if (TextUtils.isEmpty(uid)) {
            uid = C5281m.f15346b;
        }
        return AiMessageCacheDatabase.m16100h(applicationG, uid).mo16102j();
    }

    @MainThread
    /* renamed from: i */
    public static void m24153i(@NonNull final AiCozeConfig robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m15657c().m15659d().getUid();
        C6610a.m21747c(new InterfaceC6612c() { // from class: s5.r
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7207t.m24146b(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @MainThread
    /* renamed from: k */
    public static void m24155k(@NonNull final LearningRobot robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m15657c().m15659d().getUid();
        C6610a.m21747c(new InterfaceC6612c() { // from class: s5.q
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7207t.m24145a(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    @MainThread
    /* renamed from: m */
    public static void m24157m(@NonNull final AiRobotConfig robot, @Nullable final CozeCourse course) {
        final String uid = AiAccountManager.m15657c().m15659d().getUid();
        C6610a.m21747c(new InterfaceC6612c() { // from class: s5.s
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7207t.m24147c(uid, robot, course);
            }
        }).execute().observeForever(new AiEmptyObserver());
    }

    /* renamed from: n */
    public static void m24158n(String puid, AiRobotCache robot) {
        try {
            InterfaceC7275c interfaceC7275cM24151g = m24151g(puid);
            AiRobotCache aiRobotCacheMo24436a = interfaceC7275cM24151g.mo24436a(robot.getRobot_id(), robot.getSource());
            if (aiRobotCacheMo24436a != null) {
                robot.setId(aiRobotCacheMo24436a.getId());
                robot.setCreateTime(aiRobotCacheMo24436a.getCreateTime());
                interfaceC7275cM24151g.mo24437b(robot);
                return;
            }
            interfaceC7275cM24151g.mo24438c(robot);
        } catch (Exception unused) {
        }
    }
}
