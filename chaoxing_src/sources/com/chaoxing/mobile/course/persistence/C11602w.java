package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.fanya.model.CourseResourceDataListResponse;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import ie.C33960f;
import ie.C33964j;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35109t;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11602w {

    /* renamed from: a */
    public static C11602w f39774a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.w$a */
    public class a extends AbstractC22114a<CourseResourceDataListResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.persistence.w$a$a, reason: collision with other inner class name */
        public class C42091a extends C2815a<CourseResourceDataListResponse> {
            public C42091a() {
            }
        }

        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseResourceDataListResponse mo25639c(String json) throws IOException {
            return (CourseResourceDataListResponse) C0133a.m638c(json, new C42091a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.w$b */
    public class b extends AbstractC22114a<CourseBaseResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.persistence.w$b$a */
        public class a extends C2815a<CourseBaseResponse> {
            public a() {
            }
        }

        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.w$c */
    public class c extends AbstractC22114a<CourseBaseResponse> {
        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* renamed from: d */
    public LiveData<C32518b<CourseResourceDataListResponse>> m44681d(LifecycleOwner owner, String courseId, String rootId, String personId, String unitId, int pageIndex, boolean isBusiness, String lastCourseDataId, boolean isFromKnowledgeGraph, String microTopicId, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154099O1(isFromKnowledgeGraph ? C40492a.m164637B2(courseId, rootId, "", pageIndex, personId, unitId, isBusiness, lastCourseDataId, microTopicId) : C40492a.m164632A2(courseId, rootId, "", pageIndex, personId, unitId, isBusiness, lastCourseDataId));
    }

    /* renamed from: c */
    public static C11602w m44678c() {
        if (f39774a == null) {
            synchronized (C11602w.class) {
                try {
                    if (f39774a == null) {
                        f39774a = new C11602w();
                    }
                } finally {
                }
            }
        }
        return f39774a;
    }

    /* renamed from: a */
    public LiveData<C35109t<DataModel<String>>> m44679a(String fid, String courseId) throws NoSuchAlgorithmException {
        return ((InterfaceC35144c) C35095f.m139223e("https://jcztapi.chaoxing.com/").m140462o(InterfaceC35144c.class)).m139416c(fid, courseId, C33964j.m137169c(fid + courseId + "Sr2rfhBHlgjjfnSGWrT9"));
    }

    /* renamed from: b */
    public LiveData<C32518b<CourseBaseResponse>> m44680b(LifecycleOwner owner, String courseId, String batchDeleteDataIds, String unitId, InterfaceC22118e callback) {
        String strM164867z2 = C40492a.m164867z2();
        HashMap map = new HashMap();
        map.put("courseId", courseId);
        map.put("dataId", batchDeleteDataIds);
        if (!C33960f.m137127c(unitId)) {
            map.put("unitId", unitId);
        }
        return ((InterfaceC37478d) new C33346i().m135176k(new b(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154077H0(strM164867z2, map);
    }

    /* renamed from: e */
    public LiveData<C32518b<CourseBaseResponse>> m44682e(LifecycleOwner owner, String courseId, String sortDataIds, String unitId, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC37478d.class)).m154141f0(C40492a.m164702Q2(courseId, sortDataIds, unitId));
    }
}
