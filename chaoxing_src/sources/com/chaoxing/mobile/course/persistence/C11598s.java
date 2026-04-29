package com.chaoxing.mobile.course.persistence;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.fanya.model.TeacherCourseManageResponse;
import com.chaoxing.mobile.resource.bean.CourseUnitDataList;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.ResponseBody;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35109t;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11598s {

    /* renamed from: b */
    public static C11598s f39761b;

    /* renamed from: a */
    public final C11587l f39762a = new C11587l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$a */
    public class a extends AbstractC22114a<Result> {
        public a(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44566d(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$b */
    public class b extends AbstractC22114a<Result> {
        public b(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44564b(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$c */
    public class c extends AbstractC22114a<Result> {
        public c(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44567e(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$d */
    public class d extends AbstractC22114a<Result> {
        public d(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44563a(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$e */
    public class e extends AbstractC33340c<TeacherCourseManageResponse> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TeacherCourseManageResponse mo879a(ResponseBody responseBody) throws IOException {
            return (TeacherCourseManageResponse) C41243d.m166798a().m107935r(responseBody.string(), TeacherCourseManageResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$f */
    public class f extends AbstractC22114a<Result> {
        public f(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44567e(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.s$g */
    public class g extends AbstractC22114a<Result> {
        public g(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11598s.this.f39762a.m44566d(result);
            return result;
        }
    }

    /* renamed from: m */
    public static C11598s m44653m() {
        if (f39761b == null) {
            synchronized (C11598s.class) {
                try {
                    if (f39761b == null) {
                        f39761b = new C11598s();
                    }
                } finally {
                }
            }
        }
        return f39761b;
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m44654h(final LifecycleOwner lifecycleOwner, final Course course, final boolean z11) {
        return ((InterfaceC37478d) new C33346i().m135176k(new d(lifecycleOwner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.q
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39754a.m44654h(lifecycleOwner, course, z11);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164838t3(course.f23564id, !z11 ? 1 : 0));
    }

    /* renamed from: i */
    public LiveData<C35109t<ResponseData2>> m44655i(HashMap<String, String> map) {
        return ((InterfaceC37478d) C35095f.m139223e(C40267b.f146614d).m140461n(C32535s.a.f125886a).m140462o(InterfaceC37478d.class)).m154058B(map);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44656j(final LifecycleOwner owner, final Course course, final int activityTranMode) {
        return ((InterfaceC37478d) new C33346i().m135176k(new g(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.m
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39711a.m44656j(owner, course, activityTranMode);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164833s3(course.f23564id, activityTranMode));
    }

    /* renamed from: k */
    public LiveData<C32518b<Result>> m44657k(final LifecycleOwner lifecycleOwner, final Course course, final boolean z11) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c(lifecycleOwner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.o
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39737a.m44657k(lifecycleOwner, course, z11);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164842u2(course.f23564id, z11 ? 1 : 0));
    }

    /* renamed from: l */
    public LiveData<C32518b<Result>> m44658l(final LifecycleOwner owner, final Course course) {
        return ((InterfaceC37478d) new C33346i().m135176k(new f(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.r
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39758a.m44658l(owner, course);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C21883s.m86957Z0(course.f23564id, "", 0L, 0, ""));
    }

    /* renamed from: n */
    public LiveData<C32518b<Result>> m44659n(final LifecycleOwner owner, final Course course) {
        return ((InterfaceC37478d) new C33346i().m135176k(new a(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.p
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39751a.m44659n(owner, course);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164785j0(course.f23564id));
    }

    /* renamed from: o */
    public LiveData<C32518b<Result>> m44660o(final LifecycleOwner owner, final Course course) {
        return ((InterfaceC37478d) new C33346i().m135176k(new b(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.n
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39731a.m44660o(owner, course);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154072F1(C40492a.m164842u2(course.f23564id, -1));
    }

    /* renamed from: p */
    public LiveData<C32518b<TeacherCourseManageResponse>> m44661p(Course course) {
        return ((InterfaceC37478d) new C33346i().m135176k(new e()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154190v1(course.f23564id, course.personid);
    }

    /* renamed from: q */
    public LiveData<C35109t<ResponseData2<CourseUnitDataList>>> m44662q(HashMap<String, String> map) {
        return ((InterfaceC37478d) C35095f.m139223e(C40267b.f146614d).m140461n(C32535s.a.f125886a).m140462o(InterfaceC37478d.class)).m154144g0(map);
    }
}
