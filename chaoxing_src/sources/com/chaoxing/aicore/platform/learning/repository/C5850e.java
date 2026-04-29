package com.chaoxing.aicore.platform.learning.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import ax.C2815a;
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
import com.chaoxing.aicore.request.C5929s;
import com.taobao.accs.common.Constants;
import java.io.IOException;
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
import p042b6.C2884d;
import p1145z4.C41869a;
import p761m6.C37669g;
import p911r6.C39463d;
import p911r6.InterfaceC39465f;
import p956t4.C40159b;
import p956t4.C40175r;
import p977u4.InterfaceC40438d;
import p978u5.AbstractC40445d;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.learning.repository.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5850e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$a */
    public class a extends C2815a<LearningDataModel<LearningData>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$b */
    public class b extends C2815a<LearningDataModel<HashMap<String, List<LearningSpecialData>>>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.learning.repository.e$c */
    public class c extends C2815a<LearningDataModel<HashMap<String, List<LearningSpecialTopic>>>> {
    }

    /* renamed from: b */
    public static /* synthetic */ void m19584b(InterfaceC39465f interfaceC39465f, long j11, long j12, boolean z11) {
        if (interfaceC39465f != null) {
            interfaceC39465f.mo5282a(j11, j12, z11);
        }
    }

    /* renamed from: d */
    public static InterfaceC39530d<LearningDataModel<String>> m19586d(String courseId, String uid, String conversationId) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19575d(courseId, uid, conversationId);
    }

    /* renamed from: e */
    public static String m19587e(List<LearningClazz> clazzIdList) {
        StringBuilder sb2 = new StringBuilder();
        if (clazzIdList != null && !clazzIdList.isEmpty()) {
            Iterator<LearningClazz> it = clazzIdList.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().getClazzId());
                sb2.append(",");
            }
        }
        String string = sb2.toString();
        return string.endsWith(",") ? string.substring(0, string.length() - 1) : string;
    }

    /* renamed from: g */
    public static Request m19589g(AbstractC40445d askMessage, C5929s param) {
        String string;
        LearningRobot learningRobot = param.f17399e;
        CozeCourse cozeCourse = learningRobot.getCozeCourse();
        LearningAnalysisData curAnaData = learningRobot.getCurAnaData();
        String strM19587e = m19587e(C2884d.m3983g().m3989h(learningRobot));
        String strM19591i = m19591i(curAnaData);
        String strM19592j = m19592j(curAnaData);
        HttpUrl httpUrlBuild = HttpUrl.get("https://stat2-ans.chaoxing.com/stat2/study-ai/api/talk").newBuilder().addQueryParameter("courseid", cozeCourse.getCourseId()).addQueryParameter("clazzids", strM19587e).addQueryParameter("cpi", cozeCourse.getPersonId()).addQueryParameter("uid", AiAccountManager.m18917c().m18919d().getUid()).addQueryParameter("conversationid", param.f17400f).addQueryParameter("dataVersion", String.valueOf(curAnaData.m19548c().dataVersion)).addQueryParameter("dataSourceType", strM19591i).addQueryParameter("clazzWorkRelationIds", strM19592j).addQueryParameter("clazzTopicId", m19590h(curAnaData)).addQueryParameter(Constants.KEY_MODEL, String.valueOf(learningRobot.getMode())).addQueryParameter("realCurrent", "1").build();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content", askMessage.mo164391w0());
            string = jSONObject.toString();
        } catch (JSONException unused) {
            string = "";
        }
        return new Request.Builder().url(httpUrlBuild).post(RequestBody.create(MediaType.parse("application/json"), string)).build();
    }

    /* renamed from: k */
    public static LiveData<C40175r<LearningDataModel<String>>> m19593k(String courseId, String recordId, String reasonType, String content) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19573b(courseId, recordId, reasonType, content);
    }

    /* renamed from: l */
    public static InterfaceC39530d<LearningDataModel<String>> m19594l(String courseId) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19581j(courseId);
    }

    /* renamed from: m */
    public static InterfaceC39530d<LearningDataModel<LearningRobot>> m19595m(final String courseId, String personId) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.platform.learning.repository.d
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5850e.m19598p(courseId, responseBody.string());
            }
        }).m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19579h(courseId, "", personId);
    }

    /* renamed from: o */
    public static InterfaceC39530d<LearningDataModel<LearningWelcome>> m19597o(String courseId, String personId) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19578g(courseId, "", personId);
    }

    /* renamed from: p */
    public static LearningDataModel<LearningRobot> m19598p(String courseId, String json) {
        LearningDataModel<LearningRobot> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C41869a.m169302b(json, new a().m2969g());
        learningDataModel.setResult(learningDataModel2.getResult());
        learningDataModel.setStatus(learningDataModel2.isStatus());
        LearningData learningData = (LearningData) learningDataModel2.getData();
        if (learningDataModel.getResult() == 1 && learningData != null) {
            LearningRobot learningRobot = new LearningRobot(C2884d.m3987p(courseId));
            learningRobot.setMode(learningData.mode);
            if (learningData.clazzList != null) {
                for (int i11 = 0; i11 < learningData.clazzList.size(); i11++) {
                    learningData.clazzList.get(i11).setIndex(i11);
                }
            }
            learningRobot.setClazzList(learningData.clazzList);
            for (LearningData.DataSource dataSource : learningData.dataSource) {
                List<LearningSource> list = dataSource.learningDataSource;
                if (list != null) {
                    m19604v(list, dataSource.dataversion);
                    learningRobot.setLearningDataSource(dataSource.learningDataSource);
                    learningRobot.setLearningDesc(dataSource.description);
                }
                List<LearningSource> list2 = dataSource.commonQuestions;
                if (list2 != null) {
                    m19604v(list2, dataSource.dataversion);
                    learningRobot.setCommonQuestions(dataSource.commonQuestions);
                }
                List<LearningSource> list3 = dataSource.specialDataDataSource;
                if (list3 != null) {
                    m19604v(list3, dataSource.dataversion);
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
    public static LearningDataModel<List<LearningSpecial>> m19599q(String dataSourceType, String json) {
        List<LearningSpecialData> list;
        LearningDataModel<List<LearningSpecial>> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C41869a.m169302b(json, new b().m2969g());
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
    public static LearningDataModel<List<LearningSpecial>> m19600r(String dataSourceType, String json) {
        List list;
        LearningDataModel<List<LearningSpecial>> learningDataModel = new LearningDataModel<>();
        LearningDataModel learningDataModel2 = (LearningDataModel) C41869a.m169302b(json, new c().m2969g());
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
    public static InterfaceC39530d<LearningDataModel<LearningSourceKey>> m19602t(HashMap<String, String> params) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19577f(params);
    }

    /* renamed from: u */
    public static InterfaceC39530d<LearningDataModel<LearningSourceKey>> m19603u(HashMap<String, String> params) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19574c(params);
    }

    /* renamed from: w */
    public static LiveData<C40175r<LearningDataModel<String>>> m19605w(String courseId, String recordId, int praise) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19576e(courseId, recordId, praise);
    }

    /* renamed from: x */
    public static InterfaceC39530d<LearningDataModel<LearningUploadData>> m19606x(LearningRobot robot, String conversationId, AiAgentFile agentFile, final InterfaceC39465f progressListener) {
        try {
            C39463d c39463d = new C39463d(agentFile, new InterfaceC39465f() { // from class: com.chaoxing.aicore.platform.learning.repository.b
                @Override // p911r6.InterfaceC39465f
                /* renamed from: a */
                public final void mo5282a(long j11, long j12, boolean z11) {
                    C5850e.m19584b(progressListener, j11, j12, z11);
                }
            });
            CozeCourse cozeCourse = robot.getCozeCourse();
            String strM19587e = m19587e(C2884d.m3983g().m3989h(robot));
            HashMap map = new HashMap();
            map.put("courseid", cozeCourse.getCourseId());
            map.put("cpi", cozeCourse.getPersonId());
            map.put("clazzids", strM19587e);
            map.put("conversationid", conversationId);
            return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154750c()).m164369o(InterfaceC5846a.class)).m19580i(map, new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", agentFile.getName(), c39463d).build());
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ LearningDataModel m19583a(String str, ResponseBody responseBody) throws IOException {
        String strString = responseBody.string();
        if (TextUtils.equals(str, "34")) {
            return m19600r(str, strString);
        }
        return m19599q(str, strString);
    }

    /* renamed from: f */
    public static InterfaceC39530d<LearningDataModel<LearningConversation>> m19588f(String courseId, List<LearningClazz> clazzList, String personId) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19572a(courseId, m19587e(clazzList), personId, 0);
    }

    /* renamed from: h */
    public static String m19590h(LearningAnalysisData analysisData) {
        LearningSpecial learningSpecialM19550e = analysisData.m19550e();
        if (learningSpecialM19550e != null && learningSpecialM19550e.getSpecialTopic() != null) {
            LearningSpecialTopic specialTopic = learningSpecialM19550e.getSpecialTopic();
            if (specialTopic.getId() != null) {
                return specialTopic.getId();
            }
            return "";
        }
        return "";
    }

    /* renamed from: i */
    public static String m19591i(LearningAnalysisData analysisData) {
        LearningAnalysisData.DataVersion dataVersionM19548c = analysisData.m19548c();
        if (dataVersionM19548c == LearningAnalysisData.DataVersion.built_in) {
            if (analysisData.m19549d() != null) {
                return analysisData.m19549d().getDataSourceType();
            }
            if (analysisData.m19550e() != null) {
                return analysisData.m19550e().getDataSourceType();
            }
            return "";
        }
        if (dataVersionM19548c == LearningAnalysisData.DataVersion.common_question) {
            return analysisData.m19547b().getDataSourceType();
        }
        return "";
    }

    /* renamed from: j */
    public static String m19592j(LearningAnalysisData analysisData) {
        LearningSpecial learningSpecialM19550e = analysisData.m19550e();
        if (learningSpecialM19550e != null && learningSpecialM19550e.getSpecialData() != null) {
            LearningSpecialData specialData = learningSpecialM19550e.getSpecialData();
            if (specialData.getClazzWorkRelationIds() != null) {
                return C41869a.m169307g(specialData.getClazzWorkRelationIds());
            }
            return "";
        }
        return "";
    }

    /* renamed from: n */
    public static LiveData<C40175r<LearningDataModel<List<LearningSpecial>>>> m19596n(String courseId, List<LearningClazz> clazzList, String personId, final String dataSourceType) {
        return ((InterfaceC5846a) C40159b.m163172e("https://stat2-ans.chaoxing.com/").m164370p(new InterfaceC40438d() { // from class: com.chaoxing.aicore.platform.learning.repository.c
            @Override // retrofit2.InterfaceC39540i
            /* renamed from: b */
            public final Object mo19124b(ResponseBody responseBody) {
                return C5850e.m19583a(dataSourceType, responseBody);
            }
        }).m164368n(C37669g.m154751d()).m164369o(InterfaceC5846a.class)).m19582k(courseId, m19587e(clazzList), personId, dataSourceType);
    }

    /* renamed from: s */
    public static InterfaceC39530d<LearningDataModel<LearningSourceKey>> m19601s(LearningRobot robot, String content, String conversationId) {
        CozeCourse cozeCourse = robot.getCozeCourse();
        LearningAnalysisData curAnaData = robot.getCurAnaData();
        String strM19587e = m19587e(C2884d.m3983g().m3989h(robot));
        String strM19591i = m19591i(curAnaData);
        String strM19592j = m19592j(curAnaData);
        String strM19590h = m19590h(curAnaData);
        HashMap map = new HashMap();
        map.put("courseid", cozeCourse.getCourseId());
        map.put("clazzids", strM19587e);
        map.put("cpi", cozeCourse.getPersonId());
        map.put("uid", AiAccountManager.m18917c().m18919d().getUid());
        map.put("conversationid", conversationId);
        map.put("dataVersion", String.valueOf(curAnaData.m19548c().dataVersion));
        map.put("dataSourceType", strM19591i);
        map.put("clazzWorkRelationIds", strM19592j);
        map.put("clazzTopicId", strM19590h);
        if (curAnaData.m19548c() == LearningAnalysisData.DataVersion.auto_match) {
            map.put("question", content);
        }
        if (curAnaData.m19548c() == LearningAnalysisData.DataVersion.built_in) {
            return m19602t(map);
        }
        return m19603u(map);
    }

    /* renamed from: v */
    public static void m19604v(List<LearningSource> sourceList, int dataVersion) {
        Iterator<LearningSource> it = sourceList.iterator();
        while (it.hasNext()) {
            it.next().setDataVersion(dataVersion);
        }
    }
}
