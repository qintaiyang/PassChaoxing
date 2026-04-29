package com.chaoxing.aicore.platform.learning.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.platform.learning.LearningAnalysisData;
import com.chaoxing.aicore.platform.learning.model.LearningClazz;
import com.chaoxing.aicore.platform.learning.model.LearningConversation;
import com.chaoxing.aicore.platform.learning.model.LearningData;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSource;
import com.chaoxing.aicore.platform.learning.model.LearningSourceKey;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.model.LearningSpecialData;
import com.chaoxing.aicore.platform.learning.model.LearningSpecialTopic;
import com.chaoxing.aicore.platform.learning.model.LearningWelcome;
import com.chaoxing.aicore.platform.learning.upload.LearningUploadData;
import com.chaoxing.aicore.request.C5403s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p019b6.C2607d;
import p278m6.C6240g;
import p333r6.C6769d;
import p333r6.InterfaceC6771f;
import p352t4.C7255b;
import p352t4.C7271r;
import p362u4.InterfaceC7370d;
import p363u5.AbstractC7375d;
import p412z4.C7905a;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.learning.repository.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5324e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$a */
    public class a extends ax.a<LearningDataModel<LearningData>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$b */
    public class b extends ax.a<LearningDataModel<HashMap<String, List<LearningSpecialData>>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$c */
    public class c extends ax.a<LearningDataModel<HashMap<String, List<LearningSpecialTopic>>>> {
    }

    /* renamed from: b */
    public static /* synthetic */ void m16324b(InterfaceC6771f interfaceC6771f, long j9, long j10, boolean z9) {
        if (interfaceC6771f != null) {
            interfaceC6771f.mo2212a(j9, j10, z9);
        }
    }

    /* renamed from: d */
    public static InterfaceC6804d<LearningDataModel<String>> m16326d(String courseId, String uid, String conversationId) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16315d(courseId, uid, conversationId);
    }

    /* renamed from: e */
    public static String m16327e(List<LearningClazz> clazzIdList) {
        StringBuilder sb = new StringBuilder();
        if (clazzIdList != null && !clazzIdList.isEmpty()) {
            Iterator<LearningClazz> it = clazzIdList.iterator();
            while (it.hasNext()) {
                sb.append(it.next().getClazzId());
                sb.append(",");
            }
        }
        String string = sb.toString();
        return string.endsWith(",") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: g */
    public static Request m16329g(AbstractC7375d askMessage, C5403s param) throws JSONException {
        String string;
        LearningRobot learningRobot = param.f15672e;
        CozeCourse cozeCourse = learningRobot.getCozeCourse();
        LearningAnalysisData curAnaData = learningRobot.getCurAnaData();
        String strM16327e = m16327e(C2607d.m1954g().m1960h(learningRobot));
        String strM16331i = m16331i(curAnaData);
        String strM16332j = m16332j(curAnaData);
        HttpUrl httpUrlBuild = HttpUrl.get("https://stat2-ans.chaoxing.com/stat2/study-ai/api/talk").newBuilder().addQueryParameter("courseid", cozeCourse.getCourseId()).addQueryParameter("clazzids", strM16327e).addQueryParameter("cpi", cozeCourse.getPersonId()).addQueryParameter("uid", AiAccountManager.m15657c().m15659d().getUid()).addQueryParameter("conversationid", param.f15673f).addQueryParameter("dataVersion", String.valueOf(curAnaData.m16288c().dataVersion)).addQueryParameter("dataSourceType", strM16331i).addQueryParameter("clazzWorkRelationIds", strM16332j).addQueryParameter("clazzTopicId", m16330h(curAnaData)).addQueryParameter("model", String.valueOf(learningRobot.getMode())).addQueryParameter("realCurrent", "1").build();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", askMessage.mo24613w0());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return new Request.Builder().url(httpUrlBuild).post(RequestBody.create(MediaType.parse("application/json"), string)).build();
    }

    /* renamed from: k */
    public static LiveData<C7271r<LearningDataModel<String>>> m16333k(String courseId, String recordId, String reasonType, String content) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16313b(courseId, recordId, reasonType, content);
    }

    /* renamed from: l */
    public static InterfaceC6804d<LearningDataModel<String>> m16334l(String courseId) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16321j(courseId);
    }

    /* renamed from: m */
    public static InterfaceC6804d<LearningDataModel<LearningRobot>> m16335m(final String courseId, String personId) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.platform.learning.repository.d
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5324e.m16338p(courseId, responseBody.string());
            }
        }).m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16319h(courseId, "", personId);
    }

    /* renamed from: o */
    public static InterfaceC6804d<LearningDataModel<LearningWelcome>> m16337o(String courseId, String personId) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16318g(courseId, "", personId);
    }

    /* renamed from: p */
    public static LearningDataModel<LearningRobot> m16338p(String courseId, String json) {
        LearningDataModel<LearningRobot> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C7905a.m26114b(json, new a().g());
        learningDataModel.setResult(learningDataModel2.getResult());
        learningDataModel.setStatus(learningDataModel2.isStatus());
        LearningData learningData = (LearningData) learningDataModel2.getData();
        if (learningDataModel.getResult() == 1 && learningData != null) {
            LearningRobot learningRobot = new LearningRobot(C2607d.m1958p(courseId));
            learningRobot.setMode(learningData.mode);
            if (learningData.clazzList != null) {
                for (int i9 = 0; i9 < learningData.clazzList.size(); i9++) {
                    learningData.clazzList.get(i9).setIndex(i9);
                }
            }
            learningRobot.setClazzList(learningData.clazzList);
            for (LearningData.DataSource dataSource : learningData.dataSource) {
                List<LearningSource> list = dataSource.learningDataSource;
                if (list != null) {
                    m16344v(list, dataSource.dataversion);
                    learningRobot.setLearningDataSource(dataSource.learningDataSource);
                    learningRobot.setLearningDesc(dataSource.description);
                }
                List<LearningSource> list2 = dataSource.commonQuestions;
                if (list2 != null) {
                    m16344v(list2, dataSource.dataversion);
                    learningRobot.setCommonQuestions(dataSource.commonQuestions);
                }
                List<LearningSource> list3 = dataSource.specialDataDataSource;
                if (list3 != null) {
                    m16344v(list3, dataSource.dataversion);
                    learningRobot.setSpecialDataDataSource(dataSource.specialDataDataSource);
                    learningRobot.setSpecialDesc(dataSource.description);
                }
            }
            learningRobot.setDislikes(learningData.dislikelist);
            learningDataModel.setData(learningRobot);
        }
        return learningDataModel;
    }

    /* renamed from: q */
    public static LearningDataModel<List<LearningSpecial>> m16339q(String dataSourceType, String json) {
        List<LearningSpecialData> list;
        LearningDataModel<List<LearningSpecial>> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C7905a.m26114b(json, new b().g());
        ArrayList arrayList = new ArrayList();
        if (learningDataModel2.getData() != null && (list = (List) ((HashMap) learningDataModel2.getData()).get(dataSourceType)) != null && !list.isEmpty()) {
            for (LearningSpecialData learningSpecialData : list) {
                learningSpecialData.setDataSourceType(dataSourceType);
                LearningSpecial learningSpecial = new LearningSpecial(learningSpecialData);
                learningSpecial.setDataSourceType(dataSourceType);
                arrayList.add(learningSpecial);
            }
        }
        learningDataModel.setResult(learningDataModel2.getResult());
        learningDataModel.setStatus(learningDataModel2.isStatus());
        learningDataModel.setData(arrayList);
        return learningDataModel;
    }

    /* renamed from: r */
    public static LearningDataModel<List<LearningSpecial>> m16340r(String dataSourceType, String json) {
        List list;
        LearningDataModel<List<LearningSpecial>> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C7905a.m26114b(json, new c().g());
        ArrayList arrayList = new ArrayList();
        if (learningDataModel2.getData() != null && (list = (List) ((HashMap) learningDataModel2.getData()).get(dataSourceType)) != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LearningSpecial learningSpecial = new LearningSpecial((LearningSpecialTopic) it.next());
                learningSpecial.setDataSourceType(dataSourceType);
                arrayList.add(learningSpecial);
            }
        }
        learningDataModel.setResult(learningDataModel2.getResult());
        learningDataModel.setStatus(learningDataModel2.isStatus());
        learningDataModel.setData(arrayList);
        return learningDataModel;
    }

    /* renamed from: t */
    public static InterfaceC6804d<LearningDataModel<LearningSourceKey>> m16342t(HashMap<String, String> params) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16317f(params);
    }

    /* renamed from: u */
    public static InterfaceC6804d<LearningDataModel<LearningSourceKey>> m16343u(HashMap<String, String> params) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16314c(params);
    }

    /* renamed from: w */
    public static LiveData<C7271r<LearningDataModel<String>>> m16345w(String courseId, String recordId, int praise) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16316e(courseId, recordId, praise);
    }

    /* renamed from: x */
    public static InterfaceC6804d<LearningDataModel<LearningUploadData>> m16346x(LearningRobot robot, String conversationId, AiAgentFile agentFile, final InterfaceC6771f progressListener) {
        try {
            C6769d c6769d = new C6769d(agentFile, new InterfaceC6771f() { // from class: com.chaoxing.aicore.platform.learning.repository.b
                @Override // p333r6.InterfaceC6771f
                /* renamed from: a */
                public final void mo2212a(long j9, long j10, boolean z9) {
                    C5324e.m16324b(progressListener, j9, j10, z9);
                }
            });
            CozeCourse cozeCourse = robot.getCozeCourse();
            String strM16327e = m16327e(C2607d.m1954g().m1960h(robot));
            HashMap map = new HashMap();
            map.put("courseid", cozeCourse.getCourseId());
            map.put("cpi", cozeCourse.getPersonId());
            map.put("clazzids", strM16327e);
            map.put("conversationid", conversationId);
            return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20739c()).m24603o(InterfaceC5320a.class)).m16320i(map, new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", agentFile.getName(), c6769d).build());
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ LearningDataModel m16323a(String str, ResponseBody responseBody) {
        String strString = responseBody.string();
        if (TextUtils.equals(str, "34")) {
            return m16340r(str, strString);
        }
        return m16339q(str, strString);
    }

    /* renamed from: f */
    public static InterfaceC6804d<LearningDataModel<LearningConversation>> m16328f(String courseId, List<LearningClazz> clazzList, String personId) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16312a(courseId, m16327e(clazzList), personId, 0);
    }

    /* renamed from: h */
    public static String m16330h(LearningAnalysisData analysisData) {
        LearningSpecial learningSpecialM16290e = analysisData.m16290e();
        if (learningSpecialM16290e != null && learningSpecialM16290e.getSpecialTopic() != null) {
            LearningSpecialTopic specialTopic = learningSpecialM16290e.getSpecialTopic();
            if (specialTopic.getId() != null) {
                return specialTopic.getId();
            }
            return "";
        }
        return "";
    }

    /* renamed from: i */
    public static String m16331i(LearningAnalysisData analysisData) {
        LearningAnalysisData.DataVersion dataVersionM16288c = analysisData.m16288c();
        if (dataVersionM16288c == LearningAnalysisData.DataVersion.built_in) {
            if (analysisData.m16289d() != null) {
                return analysisData.m16289d().getDataSourceType();
            }
            if (analysisData.m16290e() != null) {
                return analysisData.m16290e().getDataSourceType();
            }
            return "";
        }
        if (dataVersionM16288c == LearningAnalysisData.DataVersion.common_question) {
            return analysisData.m16287b().getDataSourceType();
        }
        return "";
    }

    /* renamed from: j */
    public static String m16332j(LearningAnalysisData analysisData) {
        LearningSpecial learningSpecialM16290e = analysisData.m16290e();
        if (learningSpecialM16290e != null && learningSpecialM16290e.getSpecialData() != null) {
            LearningSpecialData specialData = learningSpecialM16290e.getSpecialData();
            if (specialData.getClazzWorkRelationIds() != null) {
                return C7905a.m26119g(specialData.getClazzWorkRelationIds());
            }
            return "";
        }
        return "";
    }

    /* renamed from: n */
    public static LiveData<C7271r<LearningDataModel<List<LearningSpecial>>>> m16336n(String courseId, List<LearningClazz> clazzList, String personId, final String dataSourceType) {
        return ((InterfaceC5320a) C7255b.m24272e("https://stat2-ans.chaoxing.com/").m24604p(new InterfaceC7370d() { // from class: com.chaoxing.aicore.platform.learning.repository.c
            @Override // retrofit2.InterfaceC6814i
            /* renamed from: b */
            public final Object mo15864b(ResponseBody responseBody) {
                return C5324e.m16323a(dataSourceType, responseBody);
            }
        }).m24602n(C6240g.m20740d()).m24603o(InterfaceC5320a.class)).m16322k(courseId, m16327e(clazzList), personId, dataSourceType);
    }

    /* renamed from: s */
    public static InterfaceC6804d<LearningDataModel<LearningSourceKey>> m16341s(LearningRobot robot, String content, String conversationId) {
        CozeCourse cozeCourse = robot.getCozeCourse();
        LearningAnalysisData curAnaData = robot.getCurAnaData();
        String strM16327e = m16327e(C2607d.m1954g().m1960h(robot));
        String strM16331i = m16331i(curAnaData);
        String strM16332j = m16332j(curAnaData);
        String strM16330h = m16330h(curAnaData);
        HashMap map = new HashMap();
        map.put("courseid", cozeCourse.getCourseId());
        map.put("clazzids", strM16327e);
        map.put("cpi", cozeCourse.getPersonId());
        map.put("uid", AiAccountManager.m15657c().m15659d().getUid());
        map.put("conversationid", conversationId);
        map.put("dataVersion", String.valueOf(curAnaData.m16288c().dataVersion));
        map.put("dataSourceType", strM16331i);
        map.put("clazzWorkRelationIds", strM16332j);
        map.put("clazzTopicId", strM16330h);
        if (curAnaData.m16288c() == LearningAnalysisData.DataVersion.auto_match) {
            map.put("question", content);
        }
        if (curAnaData.m16288c() == LearningAnalysisData.DataVersion.built_in) {
            return m16342t(map);
        }
        return m16343u(map);
    }

    /* renamed from: v */
    public static void m16344v(List<LearningSource> sourceList, int dataVersion) {
        Iterator<LearningSource> it = sourceList.iterator();
        while (it.hasNext()) {
            it.next().setDataVersion(dataVersion);
        }
    }
}
