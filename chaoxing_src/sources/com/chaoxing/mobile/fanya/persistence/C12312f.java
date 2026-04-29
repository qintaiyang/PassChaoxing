package com.chaoxing.mobile.fanya.persistence;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.CourseManageItem;
import com.chaoxing.mobile.fanya.CourseTeacher;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.fanzhou.util.C26117w;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12312f {

    /* renamed from: b */
    public static C12312f f42291b;

    /* renamed from: a */
    public Context f42292a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.f$a */
    public class a implements InterfaceC39534f<List<CourseManageItem>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f42293a;

        public a(final MediatorLiveData val$teacherListResponse) {
            this.f42293a = val$teacherListResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<List<CourseManageItem>> call, C39533e0<List<CourseManageItem>> response) {
            if (response.m160417g()) {
                this.f42293a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<List<CourseManageItem>> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.f$b */
    public class b extends AbstractC22114a<List<CourseManageItem>> {
        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<CourseManageItem> mo25639c(String json) throws IOException {
            return C12312f.this.m47559g(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.f$c */
    public class c extends C2815a<List<CourseAuthority>> {
        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.f$d */
    public class d implements InterfaceC39534f<CourseBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f42297a;

        public d(final MediatorLiveData val$deleteResponse) {
            this.f42297a = val$deleteResponse;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CourseBaseResponse> call, C39533e0<CourseBaseResponse> response) {
            if (response.m160417g()) {
                this.f42297a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CourseBaseResponse> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.f$e */
    public class e extends AbstractC22114a<CourseBaseResponse> {
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* renamed from: c */
    public static C12312f m47554c(Context applicationContext) {
        if (f42291b == null) {
            synchronized (C12312f.class) {
                try {
                    if (f42291b == null) {
                        f42291b = new C12312f(applicationContext);
                    }
                } finally {
                }
            }
        }
        return f42291b;
    }

    /* renamed from: b */
    public LiveData<CourseBaseResponse> m47555b(String courseId, String personId, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37478d) new C33346i().m135176k(new e(this.f42292a, owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154097O(courseId, personId).mo160392i(new d(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: d */
    public LiveData<List<CourseManageItem>> m47556d(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37478d) new C33346i().m135176k(new b(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154177r0(courseId).mo160392i(new a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: f */
    public final List<CourseAuthority> m47558f(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    return (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new c().m2969g());
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public final List<CourseManageItem> m47559g(String rawData) {
        ArrayList arrayList = new ArrayList();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                if (jSONObject.optInt("result") == 1) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("teamTeacherList");
                    CourseManageItem courseManageItem = new CourseManageItem();
                    courseManageItem.setType(CourseManageItem.COURSE_TEACHER_TEAM);
                    if (jSONArrayOptJSONArray.length() > 0) {
                        courseManageItem.setEmpty(false);
                    } else {
                        courseManageItem.setEmpty(true);
                    }
                    arrayList.add(courseManageItem);
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        CourseTeacher courseTeacher = (CourseTeacher) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(i11).toString(), CourseTeacher.class);
                        CourseManageItem courseManageItem2 = new CourseManageItem();
                        courseManageItem2.setType(CourseManageItem.COURSE_TEACHER_ITEM);
                        courseManageItem2.setCourseTeacher(courseTeacher);
                        arrayList.add(courseManageItem2);
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("teamAssistantList");
                    CourseManageItem courseManageItem3 = new CourseManageItem();
                    courseManageItem3.setType(CourseManageItem.COURSE_ASSISTANT_TEAM);
                    if (jSONArrayOptJSONArray2.length() > 0) {
                        courseManageItem3.setEmpty(false);
                    } else {
                        courseManageItem3.setEmpty(true);
                    }
                    arrayList.add(courseManageItem3);
                    for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                        CourseTeacher courseTeacher2 = (CourseTeacher) C41243d.m166798a().m107935r(jSONArrayOptJSONArray2.get(i12).toString(), CourseTeacher.class);
                        CourseManageItem courseManageItem4 = new CourseManageItem();
                        courseManageItem4.setType(CourseManageItem.COURSE_TEACHER_ITEM);
                        courseManageItem4.setCourseTeacher(courseTeacher2);
                        arrayList.add(courseManageItem4);
                    }
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
                return arrayList;
            }
        }
        return arrayList;
    }

    public C12312f(Context context) {
        this.f42292a = context;
    }

    /* renamed from: e */
    public LiveData<CourseAuthority> m47557e(String mCourseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return C12315i.m47565A().m47602v(mCourseId, owner, callback);
    }
}
