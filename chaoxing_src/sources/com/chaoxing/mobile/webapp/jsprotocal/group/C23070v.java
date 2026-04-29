package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.group.C16017x;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.TopicListActivity;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Objects;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_GROUP")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23070v extends AbstractC22898a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.v$a */
    public class a implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ String f85145a;

        /* renamed from: b */
        public final /* synthetic */ String f85146b;

        /* renamed from: c */
        public final /* synthetic */ int f85147c;

        /* renamed from: d */
        public final /* synthetic */ String f85148d;

        public a(final String val$groupId, final String val$groupbbsid, final int val$userRole, final String val$classId) {
            this.f85145a = val$groupId;
            this.f85146b = val$groupbbsid;
            this.f85147c = val$userRole;
            this.f85148d = val$classId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                C23070v.this.m91910k().startActivity(C14125v.m54290e(C23070v.this.f84530a, this.f85145a, this.f85146b, null, course, this.f85147c, C23070v.this.m92551I(course, this.f85148d), course.clazzList));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.v$b */
    public class b implements Observer<Clazz> {

        /* renamed from: a */
        public final /* synthetic */ String f85150a;

        public b(final String val$groupbbsid) {
            this.f85150a = val$groupbbsid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz != null) {
                Course course = clazz.course;
                if (course.clazzList == null) {
                    course.clazzList = new ArrayList<>();
                }
                if (clazz.course.clazzList.isEmpty()) {
                    Clazz clazz2 = new Clazz();
                    clazz2.name = clazz.name;
                    clazz2.f23564id = clazz.f23564id;
                    clazz2.bbsid = clazz.bbsid;
                    clazz2.chatid = clazz.chatid;
                    clazz.course.clazzList.add(clazz);
                }
                Activity activityM91909j = C23070v.this.m91909j();
                String str = this.f85150a;
                Course course2 = clazz.course;
                C23070v.this.m91910k().startActivity(C14125v.m54290e(activityM91909j, null, str, null, course2, 0, 0, course2.clazzList));
            }
        }
    }

    /* renamed from: J */
    public final void m92552J(String groupId, String groupbbsid, String courseId, int userRole, String classId) {
        if (userRole == 1 || userRole == 2 || userRole == 3) {
            C6932e.m25629k(m91909j(), courseId, m91910k(), new a(groupId, groupbbsid, userRole, classId));
        } else {
            C6932e.m25624f(m91909j(), courseId, m91910k(), new b(groupbbsid));
        }
    }

    public C23070v(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: I */
    public final int m92551I(Course course, String classId) {
        if (C33960f.m137127c(classId)) {
            return -1;
        }
        if (C33960f.m137131g(course.clazzList)) {
            return -1;
        }
        for (int i11 = 0; i11 < course.clazzList.size(); i11++) {
            if (Objects.equals(classId, course.clazzList.get(i11).f23564id)) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        JSONObject jSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3;
        JSONObject jSONObjectOptJSONObject;
        String strOptString4;
        JSONObject jSONObjectOptJSONObject2;
        if (C26117w.m106865q(value)) {
            return;
        }
        try {
            jSONObject = new JSONObject(value);
            strOptString = jSONObject.optString("GroupId");
            strOptString2 = jSONObject.optString("Groupbbsid");
            strOptString3 = jSONObject.optString("GroupInfo");
            jSONObjectOptJSONObject = jSONObject.optJSONObject("funConfig");
        } catch (Exception e11) {
            e = e11;
        }
        try {
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt(CreateCourseActivity.f78417G, -1) == 1 && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data")) != null) {
                m92552J(strOptString, strOptString2, jSONObjectOptJSONObject2.optString("courseId"), jSONObjectOptJSONObject2.optInt("role"), jSONObjectOptJSONObject2.optString("classId"));
                return;
            }
            int iOptInt = jSONObject.optInt("sourceType");
            if (!C26117w.m106865q(strOptString3)) {
                strOptString4 = new JSONObject(strOptString3).optString("type");
            } else {
                strOptString4 = null;
            }
            jSONObject.optInt("ctype", 1);
            Intent intent = new Intent(m91909j(), (Class<?>) TopicListActivity.class);
            Bundle bundle = new Bundle();
            if (!C26117w.m106867s(strOptString3)) {
                bundle.putString("groupInfo4Res", strOptString3);
                bundle.putInt("from", 5);
                WebViewerParams webViewerParams = this.f84535f;
                if (webViewerParams != null) {
                    String url = webViewerParams.getUrl();
                    int useClientTool = this.f84535f.getUseClientTool();
                    String title = this.f84535f.getTitle();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", url);
                    jSONObject2.put("showClientToolbar", useClientTool);
                    jSONObject2.put("title", title);
                    if (C16017x.f57239p.equals(strOptString4)) {
                        bundle.putInt("resourceType", 3);
                    } else if (C16017x.f57240q.equals(strOptString4)) {
                        bundle.putInt("resourceType", 4);
                    }
                    bundle.putString("resourceEntry", jSONObject2.toString());
                    bundle.putBoolean("hideRight", true);
                }
                intent.putExtras(bundle);
            } else if (!C26117w.m106867s(strOptString) || !C26117w.m106867s(strOptString2)) {
                intent = C14125v.m54294i(m91909j(), strOptString, strOptString2, null, iOptInt);
            }
            m91909j().startActivity(intent);
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
        }
    }
}
