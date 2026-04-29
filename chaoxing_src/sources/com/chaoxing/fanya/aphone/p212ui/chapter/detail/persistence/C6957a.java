package com.chaoxing.fanya.aphone.p212ui.chapter.detail.persistence;

import ae.C0133a;
import androidx.lifecycle.LifecycleOwner;
import ax.C2815a;
import com.android.common.utils.StringUtils;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Clazz2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.reader.util.C23893r;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import ht.C33686a;
import java.util.ArrayList;
import java.util.List;
import ml.C37780q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6957a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a$a */
    public class a extends C2815a<List<Knowledge2>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a$b */
    public class b extends C2815a<ArrayList<Clazz2>> {
        public b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a$c */
    public class c extends C2815a<List<Knowledge2>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a$d */
    public class d extends C2815a<List<KnowledgeCard>> {
        public d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.persistence.a$e */
    public class e extends C2815a<SimpleData> {
        public e() {
        }
    }

    /* renamed from: a */
    public Knowledge2 m25762a(String ss2) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                Knowledge2 knowledge2 = new Knowledge2();
                knowledge2.f21929id = jSONObject.optString("id");
                knowledge2.layer = jSONObject.optInt("layer");
                knowledge2.name = jSONObject.optString("name");
                knowledge2.label = jSONObject.optString("label");
                knowledge2.createtime = jSONObject.optLong(C14138b0.f48539u);
                knowledge2.lastmodifytime = jSONObject.optLong("lastmodifytime");
                knowledge2.optype = jSONObject.optInt("optype", -1);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("card");
                if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("data")) {
                    return knowledge2;
                }
                knowledge2.cardList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new d().m2969g());
                return knowledge2;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: d */
    public Result<CourseAuthority> m25765d(String ss2) {
        Result<CourseAuthority> result = new Result<>();
        if (!C26117w.m106865q(ss2)) {
            try {
                JSONObject jSONObject = new JSONObject(ss2);
                if (jSONObject.optInt("result") == 1) {
                    result.setStatus(1);
                    result.setData((CourseAuthority) C0133a.m637b(jSONObject.optString("data"), CourseAuthority.class));
                    return result;
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: e */
    public Course2 m25766e(String ss2) {
        JSONArray jSONArrayOptJSONArray;
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray2 = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray2.get(0);
                Course2 course2 = new Course2();
                Clazz2 clazz2 = new Clazz2();
                clazz2.f21925id = jSONObject.optString("id");
                clazz2.name = jSONObject.optString("name");
                clazz2.state = jSONObject.optInt("state");
                clazz2.isstart = jSONObject.optBoolean("isstart");
                clazz2.isfiled = jSONObject.optInt("isfiled");
                clazz2.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
                clazz2.bbsid = jSONObject.optString("bbsid");
                clazz2.studentcount = jSONObject.optInt("studentcount");
                clazz2.invitecode = jSONObject.optString(C40304w.f146843w);
                course2.clazz = clazz2;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data")) != null && jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObject2 = (JSONObject) jSONArrayOptJSONArray.get(0);
                    course2.f21927id = jSONObject2.optString("id");
                    course2.name = jSONObject2.optString("name");
                    course2.bbsid = jSONObject2.optString("bbsid");
                    course2.imageurl = jSONObject2.optString("imageurl");
                    course2.teacherfactor = jSONObject2.optString("teacherfactor");
                    course2.mappingcourseid = jSONObject2.optInt("mappingcourseid");
                    course2.bulletformat = jSONObject2.optString("bulletformat");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("knowledge");
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString("data");
                        if (!C26117w.m106865q(strOptString)) {
                            course2.chapterList = (List) C41243d.m166798a().m107936s(strOptString, new a().m2969g());
                            course2.sortKnowledge();
                            return course2;
                        }
                    }
                }
                return course2;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: f */
    public Course2 m25767f(String personid, LifecycleOwner owner, String ss2) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(ss2).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                Course2 course2 = new Course2();
                course2.f21927id = jSONObject.optString("id");
                course2.name = jSONObject.optString("name");
                course2.imageurl = jSONObject.optString("imageurl");
                course2.teacherfactor = jSONObject.optString("teacherfactor");
                course2.mappingcourseid = jSONObject.optInt("mappingcourseid");
                course2.bulletformat = jSONObject.optString("bulletformat");
                course2.role = jSONObject.optInt("role");
                String strOptString = jSONObject.optString(C37780q.f139454l);
                if (!StringUtils.isEmpty(personid) && !C23893r.m97223a("0", strOptString) && !C23893r.m97223a(personid, strOptString)) {
                    course2.personid = strOptString;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clazz");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("data");
                    if (!C26117w.m106867s(strOptString2)) {
                        course2.clazzList = (ArrayList) C41243d.m166798a().m107936s(strOptString2, new b().m2969g());
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("knowledge");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString3 = jSONObjectOptJSONObject2.optString("data");
                    if (!C26117w.m106865q(strOptString3)) {
                        course2.chapterList = (List) C41243d.m166798a().m107936s(strOptString3, new c().m2969g());
                        course2.sortKnowledge();
                    }
                }
                return course2;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: b */
    public Boolean m25763b(String ss2, String chapterid) {
        int iOptInt;
        if (!C26117w.m106865q(ss2)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(ss2).optJSONObject(chapterid);
                boolean z11 = false;
                if (jSONObjectOptJSONObject == null) {
                    iOptInt = 0;
                } else {
                    iOptInt = jSONObjectOptJSONObject.optInt("openlock");
                }
                if (iOptInt == 0) {
                    if (jSONObjectOptJSONObject.optInt("unfinishcount", -1) == 0) {
                        z11 = true;
                    }
                    return Boolean.valueOf(z11);
                }
                return Boolean.TRUE;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return Boolean.FALSE;
    }

    /* renamed from: c */
    public List<Knowledge2> m25764c(String ss2, List<Knowledge2> chapterList) {
        if (C26117w.m106865q(ss2)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ss2);
            if (jSONObject.optString("msg", null) == null) {
                for (Knowledge2 knowledge2 : chapterList) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(knowledge2.f21929id);
                    knowledge2.unfinishcount = jSONObjectOptJSONObject.optInt("unfinishcount", 0);
                    knowledge2.finishcount = jSONObjectOptJSONObject.optInt("finishcount", 0);
                    knowledge2.clickcount = jSONObjectOptJSONObject.optInt(C33686a.f128888z, 0);
                    knowledge2.openlock = jSONObjectOptJSONObject.optInt("openlock", 0);
                }
                return chapterList;
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return null;
    }

    /* renamed from: g */
    public SimpleData m25768g(String ss2) {
        if (!C26117w.m106865q(ss2)) {
            return (SimpleData) C41243d.m166798a().m107936s(ss2, new e().m2969g());
        }
        return null;
    }
}
