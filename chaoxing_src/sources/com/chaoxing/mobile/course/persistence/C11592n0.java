package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.fanzhou.loader.Result;
import com.vivo.push.PushClientConstants;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p684jg.InterfaceC35144c;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.n0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11592n0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.n0$a */
    public class a extends AbstractC33340c<Boolean> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return C11592n0.this.m44621h(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.n0$b */
    public class b extends AbstractC33340c<Boolean> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            return C11592n0.this.m44623j(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.n0$c */
    public class c extends AbstractC33340c<List<Clazz>> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<Clazz> mo879a(ResponseBody responseBody) throws IOException {
            return C11592n0.this.m44622i(responseBody.string());
        }
    }

    /* renamed from: d */
    public LiveData<C32518b<Boolean>> m44617d(Map<String, Object> params) {
        return ((InterfaceC35144c) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139436w(params);
    }

    /* renamed from: e */
    public LiveData<C32518b<Result<DataFolderTeamResponse>>> m44618e(String courseId, String dataId, String cpi, boolean newFolder) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139409H(courseId, dataId, cpi, newFolder);
    }

    /* renamed from: f */
    public LiveData<C32518b<List<Clazz>>> m44619f(String dataId) {
        return ((InterfaceC35144c) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139404C(dataId);
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m44620g(String courseId, String cpi, String dataName, String rootId, boolean shared, String classIds, String personIds, boolean openTeacherTeamAll) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139402A(courseId, cpi, dataName, rootId, shared, classIds, personIds, openTeacherTeamAll);
    }

    /* renamed from: k */
    public LiveData<C32518b<Boolean>> m44624k(Map<String, Object> params) {
        return ((InterfaceC35144c) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139412K(params);
    }

    /* renamed from: l */
    public LiveData<C32518b<Result>> m44625l(String courseId, String cpi, String dataName, String dataId, boolean shared, String classIds, String personIds, boolean openTeacherTeamAll, String deletePersonIds) {
        return ((InterfaceC35144c) new C33346i().m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139422i(courseId, cpi, dataName, dataId, shared, classIds, personIds, openTeacherTeamAll, deletePersonIds);
    }

    /* renamed from: h */
    public final Boolean m44621h(String ss2) {
        if (!C33960f.m137127c(ss2)) {
            try {
                boolean z11 = true;
                if (new JSONObject(ss2).getInt("result") != 1) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return Boolean.FALSE;
    }

    /* renamed from: i */
    public final List<Clazz> m44622i(String ss2) {
        if (!C33960f.m137127c(ss2)) {
            try {
                JSONObject jSONObject = new JSONObject(ss2);
                if (jSONObject.optInt("result") == 1) {
                    ArrayList arrayList = new ArrayList();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list");
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i11);
                            Clazz clazz = new Clazz();
                            clazz.f23564id = jSONObject2.optString("classId");
                            clazz.name = jSONObject2.optString(PushClientConstants.TAG_CLASS_NAME);
                            arrayList.add(clazz);
                        }
                    }
                    return arrayList;
                }
                return null;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: j */
    public final Boolean m44623j(String ss2) {
        if (!C33960f.m137127c(ss2)) {
            try {
                boolean z11 = true;
                if (new JSONObject(ss2).getInt("result") != 1) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return Boolean.FALSE;
    }
}
