package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LifecycleOwner;
import ax.C2815a;
import com.android.common.utils.StringUtils;
import com.chaoxing.fanya.common.model.C7428a;
import com.chaoxing.fanya.common.model.ClassStudentListData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Content;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.common.model.StudentClassMember;
import com.chaoxing.fanya.common.model.StudentCourseDetail;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.course.bean.StudentInClazzResult;
import com.chaoxing.mobile.fanya.HomeworkInfo;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataListOld;
import com.fanzhou.util.C26117w;
import ht.C33686a;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import ml.C37780q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p983ub.C40493b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.h0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11580h0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.h0$a */
    public class a extends C2815a<List<StudentCourseDetail>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.h0$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f39629a;

        /* renamed from: b */
        public final /* synthetic */ Class f39630b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f39629a = val$args;
            this.f39630b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f39629a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f39630b;
        }
    }

    /* renamed from: n */
    public static ParameterizedType m44477n(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: a */
    public Result m44478a(String ss2) {
        Result result = new Result();
        if (C26117w.m106865q(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            int iOptInt = jSONObject.optInt("result");
            result.setStatus(iOptInt);
            if (iOptInt != 1) {
                result.setMessage(jSONObject.optString("msg"));
                return result;
            }
            result.setData((ClassStudentListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), DataParser.type(ClassStudentListData.class, StudentClassMember.class)));
            if (result.getData() != null) {
                return result;
            }
            result.setData(new ClassStudentListData());
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: b */
    public Result m44479b(String str) {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证cookie失败");
        if (C26117w.m106865q(str)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("status");
            result.setStatus(jSONObject.optBoolean("result") ? 1 : 0);
            String strOptString2 = jSONObject.optString("msg");
            if (C33960f.m137127c(strOptString2)) {
                strOptString2 = "0".equals(strOptString) ? "验证镜像cookie成功" : "连接服务器异常，请稍后再试";
            }
            result.setMessage(strOptString2);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: e */
    public Result m44482e(String str) {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证镜像cookie失败");
        if (C26117w.m106865q(str)) {
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("status");
            String strOptString2 = jSONObject.optString("msg");
            if (C33960f.m137127c(strOptString2)) {
                strOptString2 = "0".equals(strOptString) ? "验证镜像cookie成功" : "连接服务器异常，请稍后再试";
            }
            result.setStatus("0".equals(strOptString) ? 1 : 0);
            result.setMessage(strOptString2);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: f */
    public Result m44483f(String ss2) {
        Result result = new Result();
        if (C26117w.m106865q(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (!jSONObject.optBoolean("result")) {
                String strOptString = jSONObject.optString("msg");
                result.setStatus(0);
                result.setMessage(strOptString);
                return result;
            }
            CloudVideoObject cloudVideoObject = (CloudVideoObject) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), CloudVideoObject.class);
            if (cloudVideoObject == null) {
                result.setStatus(0);
                result.setMessage("暂时无法播放，请稍后再试…");
                return result;
            }
            if (C26117w.m106865q(!C26117w.m106867s(cloudVideoObject.getHd()) ? cloudVideoObject.getHd() : cloudVideoObject.getSd())) {
                result.setStatus(0);
                result.setMessage("暂时无法播放，请稍后再试…");
                return result;
            }
            result.setStatus(1);
            result.setData(cloudVideoObject);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: h */
    public Result m44485h(String str) {
        Result result = new Result();
        result.setStatus(0);
        if (!C26117w.m106865q(str)) {
            try {
                result.setStatus(new JSONObject(str).optBoolean("status") ? 1 : 0);
                return result;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return result;
    }

    /* renamed from: i */
    public StudentInClazzResult m44486i(String ss2, String clazzId, String personid, LifecycleOwner owner) {
        StudentInClazzResult studentInClazzResult = new StudentInClazzResult();
        if (C26117w.m106865q(ss2)) {
            if (C26117w.m106865q(clazzId)) {
                studentInClazzResult.setWhetherStudentInClazz(0);
                return studentInClazzResult;
            }
            studentInClazzResult.setWhetherStudentInClazz(1);
            studentInClazzResult.setClazzid(clazzId);
            return studentInClazzResult;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.has("error")) {
                studentInClazzResult.setWhetherStudentInClazz(3);
                return studentInClazzResult;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                studentInClazzResult.setWhetherStudentInClazz(2);
                return studentInClazzResult;
            }
            String strOptString = jSONArrayOptJSONArray.getJSONObject(0).optString("clazzid");
            int iOptInt = jSONArrayOptJSONArray.getJSONObject(0).optInt("popupagreement", 0);
            String strOptString2 = jSONArrayOptJSONArray.getJSONObject(0).optString(C37780q.f139454l);
            studentInClazzResult.setCreatetime(jSONArrayOptJSONArray.getJSONObject(0).optString(C14138b0.f48539u));
            if (C26117w.m106867s(clazzId) || clazzId.length() <= 1) {
                studentInClazzResult.setPopupagreement(iOptInt);
                studentInClazzResult.setClazzid(strOptString);
                studentInClazzResult.setWhetherStudentInClazz(1);
                studentInClazzResult.setPersonid(strOptString2);
                return studentInClazzResult;
            }
            int i11 = 0;
            while (true) {
                if (i11 >= jSONArrayOptJSONArray.length()) {
                    studentInClazzResult.setPopupagreement(iOptInt);
                    studentInClazzResult.setClazzid(strOptString);
                    studentInClazzResult.setWhetherStudentInClazz(1);
                    studentInClazzResult.setPersonid(strOptString2);
                    break;
                }
                if (clazzId.equals(jSONArrayOptJSONArray.getJSONObject(i11).optString("clazzid"))) {
                    int iOptInt2 = jSONArrayOptJSONArray.getJSONObject(i11).optInt("popupagreement", 0);
                    String strOptString3 = jSONArrayOptJSONArray.getJSONObject(i11).optString(C37780q.f139454l);
                    String strOptString4 = jSONArrayOptJSONArray.getJSONObject(i11).optString(C14138b0.f48539u);
                    studentInClazzResult.setClazzid(clazzId);
                    studentInClazzResult.setPopupagreement(iOptInt2);
                    studentInClazzResult.setPersonid(strOptString3);
                    studentInClazzResult.setCreatetime(strOptString4);
                    studentInClazzResult.setWhetherStudentInClazz(1);
                    break;
                }
                i11++;
            }
            if (!StringUtils.isEmpty(strOptString2) && !"0".equals(strOptString2) && !Objects.equals(personid, studentInClazzResult.getPersonid())) {
                studentInClazzResult.setUpdatePersonId(1);
            }
            return studentInClazzResult;
        } catch (JSONException unused) {
            studentInClazzResult.setWhetherStudentInClazz(3);
            return studentInClazzResult;
        }
    }

    /* renamed from: j */
    public Result m44487j(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        if (C26117w.m106865q(ss2)) {
            result.setStatus(0);
            return result;
        }
        try {
            ArrayList arrayList = new ArrayList();
            JSONObject jSONObject = new JSONObject(ss2);
            if (!jSONObject.optBoolean("status")) {
                result.setMessage(jSONObject.optString("msg"));
                result.setStatus(0);
                return result;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null) {
                for (StudentCourseDetail studentCourseDetail : (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new a().m2969g())) {
                    Content content = new Content();
                    content.setItemType(Content.ItemType.ITEM_LABEL.ordinal());
                    content.setLeft(studentCourseDetail.getTitle());
                    content.setRight(studentCourseDetail.getRight());
                    arrayList.add(content);
                    if (studentCourseDetail.getSubtitle() != null && !studentCourseDetail.getSubtitle().isEmpty()) {
                        arrayList.addAll(studentCourseDetail.getSubtitle());
                    }
                }
            }
            result.setStatus(1);
            result.setData(arrayList);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            result.setStatus(0);
            return result;
        }
    }

    /* renamed from: k */
    public C40493b m44488k(String ss2) {
        C40493b c40493b = new C40493b();
        if (!C26117w.m106867s(ss2)) {
            try {
                JSONObject jSONObject = new JSONObject(ss2);
                c40493b.f147835a = jSONObject.optBoolean("status");
                c40493b.f147836b = jSONObject.optBoolean("pass");
                c40493b.f147837c = jSONObject.optString("msg");
                return c40493b;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return c40493b;
    }

    /* renamed from: l */
    public TDataListOld<HomeworkInfo> m44489l(String ss2) {
        TDataListOld<HomeworkInfo> tDataListOld = new TDataListOld<>();
        if (C26117w.m106865q(ss2)) {
            return tDataListOld;
        }
        TDataListOld<HomeworkInfo> tDataListOld2 = (TDataListOld) C41243d.m166798a().m107936s(ss2, m44477n(TDataListOld.class, HomeworkInfo.class));
        tDataListOld2.setResult(true);
        return tDataListOld2;
    }

    /* renamed from: m */
    public Result<Integer> m44490m(String ss2) {
        Result<Integer> result = new Result<>();
        result.setStatus(0);
        if (!C26117w.m106865q(ss2)) {
            try {
                int iOptInt = new JSONObject(ss2).optJSONArray("data").optJSONObject(0).optInt("status");
                result.setStatus(1);
                result.setData(Integer.valueOf(iOptInt));
                return result;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return result;
    }

    /* renamed from: c */
    public Course m44480c(String ss2) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            Course course = (Course) new C7428a(Course.class).m27554c(new JSONObject(ss2));
            course.canStudy = false;
            return course;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public Clazz m44481d(String ss2) {
        JSONObject jSONObjectOptJSONObject;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            Clazz clazz = (Clazz) new C7428a(Clazz.class).m27554c(jSONObject);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
                clazz.isstart = jSONObjectOptJSONObject.optBoolean("isstart", true);
                return clazz;
            }
            return clazz;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public List<Knowledge> m44484g(String ss2, List<Knowledge> chapterList) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optString("msg", null) == null) {
                for (Knowledge knowledge : chapterList) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(knowledge.f23564id);
                    knowledge.unfinishcount = jSONObjectOptJSONObject.optInt("unfinishcount", 0);
                    knowledge.finishcount = jSONObjectOptJSONObject.optInt("finishcount", 0);
                    knowledge.clickcount = jSONObjectOptJSONObject.optInt(C33686a.f128888z, 0);
                    knowledge.openlock = jSONObjectOptJSONObject.optInt("openlock", 0);
                }
                return chapterList;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }
}
