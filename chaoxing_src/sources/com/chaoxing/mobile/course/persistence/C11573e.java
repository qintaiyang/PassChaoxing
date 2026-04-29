package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import ax.C2815a;
import com.chaoxing.fanya.common.model.C7428a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.bean.CourseData;
import com.chaoxing.mobile.course.bean.TeacherAssignClazz;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.note.TListData;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11573e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.e$a */
    public class a extends C2815a<List<TeacherAssignClazz.TeacherDetail>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.e$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f39610a;

        /* renamed from: b */
        public final /* synthetic */ Class f39611b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f39610a = val$args;
            this.f39611b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f39610a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f39611b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.e$c */
    public class c extends C2815a<List<Knowledge>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.e$d */
    public class d extends C2815a<List<CourseData>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.e$e */
    public class e extends C2815a<List<CourseAuthority>> {
        public e() {
        }
    }

    /* renamed from: r */
    public static ParameterizedType m44432r(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: a */
    public final TeacherAssignClazz m44433a() {
        TeacherAssignClazz teacherAssignClazz = new TeacherAssignClazz();
        teacherAssignClazz.setId("-1000");
        teacherAssignClazz.setName(C8104e.m30969l().m30979m().getString(C8207R.string.course_clazz_filed_clazzs));
        return teacherAssignClazz;
    }

    /* renamed from: b */
    public Knowledge m44434b(C7428a<Knowledge> gearKnowledge, String response) {
        try {
            return (Knowledge) gearKnowledge.m27554c(new JSONObject(response));
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public Result m44435c(String string) {
        Result result = new Result();
        if (!C33960f.m137127c(string)) {
            try {
                Clazz clazz = new Clazz();
                JSONObject jSONObject = new JSONObject(string);
                int iOptInt = jSONObject.optInt("result");
                String strOptString = jSONObject.optString("errorMsg");
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                if (iOptInt == 1) {
                    String strOptString2 = jSONObject.optString("data");
                    if (C33960f.m137137m(strOptString2)) {
                        clazz.f23564id = new JSONObject(strOptString2).optString("clazzid");
                        result.setData(clazz);
                        return result;
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: d */
    public Result<List<TeacherAssignClazz>> m44436d(String ss2) {
        Result<List<TeacherAssignClazz>> result = new Result<>();
        result.setStatus(0);
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optInt("result") != 1) {
                result.setMessage(jSONObject.optString("errorMsg"));
                return result;
            }
            result.setStatus(1);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            ArrayList arrayList = new ArrayList();
            TeacherAssignClazz teacherAssignClazzM44433a = m44433a();
            teacherAssignClazzM44433a.setIsFiled(1);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int i11 = 0;
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                    TeacherAssignClazz teacherAssignClazz = new TeacherAssignClazz();
                    int iOptInt = jSONObjectOptJSONObject.optInt("isFiled");
                    teacherAssignClazz.setId(jSONObjectOptJSONObject.optString("id"));
                    teacherAssignClazz.setName(jSONObjectOptJSONObject.optString("name"));
                    teacherAssignClazz.setIsFiled(jSONObjectOptJSONObject.optInt("isFiled"));
                    teacherAssignClazz.setStudentCount(jSONObjectOptJSONObject.optInt("studentCount"));
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("clazzAssign");
                    if (jSONArrayOptJSONArray2 != null) {
                        teacherAssignClazz.setClazzAssign((List) C0133a.m636a().m107936s(jSONArrayOptJSONArray2.toString(), new a().m2969g()));
                    } else {
                        teacherAssignClazz.setClazzAssign(new ArrayList());
                    }
                    if (iOptInt == 1) {
                        i11++;
                        if (i12 == jSONArrayOptJSONArray.length() - 1) {
                            teacherAssignClazzM44433a.setStudentCount(i11);
                        }
                        if (!arrayList.contains(teacherAssignClazzM44433a)) {
                            arrayList.add(teacherAssignClazzM44433a);
                        }
                    }
                    arrayList.add(teacherAssignClazz);
                }
            }
            result.setData(arrayList);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: e */
    public Result m44437e(String str) {
        Result result = new Result();
        result.setStatus(0);
        if (!C26117w.m106865q(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean zOptBoolean = jSONObject.optBoolean("status", false);
                String strOptString = jSONObject.optString("msg");
                result.setStatus(zOptBoolean ? 1 : 0);
                result.setMessage(strOptString);
                return result;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return result;
    }

    /* renamed from: f */
    public Result<List<CourseData>> m44438f(String string) {
        Result<List<CourseData>> result = new Result<>();
        if (!C33960f.m137127c(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                int iOptInt = jSONObject.optInt("result");
                result.setResult(iOptInt);
                if (iOptInt == 1) {
                    String strOptString = jSONObject.optString("data");
                    if (C33960f.m137137m(strOptString)) {
                        result.setData((List) C41243d.m166798a().m107936s(new JSONObject(strOptString).optString("list"), new d().m2969g()));
                        return result;
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: g */
    public List<CourseAuthority> m44439g(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new e().m2969g());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public Result m44440h(String ss2) {
        Result result = new Result();
        result.setStatus(0);
        if (!C26117w.m106865q(ss2)) {
            try {
                JSONObject jSONObject = new JSONObject(ss2);
                int iOptInt = jSONObject.optInt("status");
                String strOptString = jSONObject.optString("msg");
                result.setStatus(iOptInt);
                result.setMessage(strOptString);
                return result;
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return result;
    }

    /* renamed from: k */
    public Result m44443k(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        result.setStatus(0);
        if (!C33960f.m137129e(ss2)) {
            try {
                SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
                if (simpleData != null) {
                    if (simpleData.getResult() == 1) {
                        result.setStatus(1);
                        result.setMessage(simpleData.getMsg());
                        return result;
                    }
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                result.setStatus(0);
                return result;
            }
        }
        return result;
    }

    /* renamed from: l */
    public Result m44444l(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        result.setStatus(0);
        if (C33960f.m137129e(ss2)) {
            return result;
        }
        try {
            result.setStatus(new JSONObject(ss2).optInt("status", 0));
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: m */
    public Result m44445m(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        result.setStatus(0);
        if (C33960f.m137129e(ss2)) {
            return result;
        }
        try {
            if (new JSONObject(ss2).getBoolean("succ")) {
                result.setStatus(1);
                return result;
            }
            result.setStatus(0);
            result.setMessage("设置章节序号失败");
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: n */
    public Result m44446n(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        result.setStatus(0);
        if (!C33960f.m137129e(ss2)) {
            try {
                SimpleData simpleData = (SimpleData) C41243d.m166798a().m107935r(result.getRawData(), SimpleData.class);
                if (simpleData != null) {
                    if (simpleData.getResult() == 1) {
                        result.setStatus(1);
                        result.setMessage(simpleData.getMsg());
                        return result;
                    }
                    result.setStatus(0);
                    result.setMessage(simpleData.getErrorMsg());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                result.setStatus(0);
                return result;
            }
        }
        return result;
    }

    /* renamed from: o */
    public TListData<ContactPersonInfo> m44447o(String ss2) {
        TListData<ContactPersonInfo> tListData = new TListData<>();
        if (C26117w.m106865q(ss2)) {
            return tListData;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optInt("result", 0) == 0) {
                tListData.setResult(false);
                tListData.setMsg(jSONObject.optString("errorMsg"));
                return tListData;
            }
            TListData<ContactPersonInfo> tListData2 = (TListData) C41243d.m166798a().m107936s(jSONObject.optString("data"), m44432r(TListData.class, ContactPersonInfo.class));
            try {
                tListData2.setResult(true);
                return tListData2;
            } catch (JSONException e11) {
                tListData = tListData2;
                e = e11;
                e.printStackTrace();
                return tListData;
            }
        } catch (JSONException e12) {
            e = e12;
        }
    }

    /* renamed from: p */
    public Course m44448p(String ss2) {
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optInt("result") != 1) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("data"));
            Course course = new Course();
            course.name = jSONObject2.optString("name");
            course.imageurl = jSONObject2.optString("imageurl");
            course.mappingcourseid = jSONObject2.optInt("mappingcourseid");
            course.f23564id = jSONObject2.optString("id");
            course.jobcount = jSONObject2.optInt("jobcount");
            course.bulletformat = jSONObject2.optString("bulletformat");
            course.chapterList.addAll((List) C0133a.m638c(jSONObject2.optString("list"), new c().m2969g()));
            course.sortKnowledge();
            return course;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: q */
    public Result m44449q(String ss2) {
        Result result = new Result();
        result.setRawData(ss2);
        result.setStatus(0);
        if (!C33960f.m137129e(ss2)) {
            try {
                String strOptString = new JSONObject(ss2).optString("imageUrl");
                if (!C26117w.m106865q(strOptString)) {
                    result.setStatus(1);
                    result.setData(strOptString);
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: i */
    public Course m44441i(String ss2) {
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

    /* renamed from: j */
    public CourseQrCode m44442j(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
