package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.course.bean.CourseUnit;
import com.chaoxing.mobile.course.bean.TDataList;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import p684jg.C35150i;
import p684jg.InterfaceC35144c;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p983ub.C40492a;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11594o0 {

    /* renamed from: b */
    public static C11594o0 f39741b;

    /* renamed from: a */
    public C11599t f39742a = new C11599t();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$a */
    public class a extends AbstractC22114a<Data<Course>> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Data<Course> mo25639c(String json) throws IOException {
            return C11594o0.this.f39742a.m44670a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$b */
    public class b extends AbstractC22114a<Data<Course>> {
        public b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Data<Course> mo25639c(String json) throws IOException {
            return C11594o0.this.f39742a.m44670a(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$c */
    public class c extends AbstractC22114a<CourseBaseResponse> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.persistence.o0$c$a */
        public class a extends C2815a<CourseBaseResponse> {
            public a() {
            }
        }

        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$d */
    public class d extends AbstractC22114a<TDataList<CourseUnit>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.course.persistence.o0$d$a */
        public class a extends C2815a<TDataList<CourseUnit>> {
            public a() {
            }
        }

        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public TDataList<CourseUnit> mo25639c(String json) throws IOException {
            return (TDataList) C0133a.m638c(json, new a().m2969g());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$e */
    public class e implements InterfaceC39534f<Result> {
        public e() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            C6335d.m22919d().mo22905d("", t11.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            C6335d.m22919d().mo22905d("", "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.o0$f */
    public class f extends AbstractC22114a<Result> {
        public f(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C11594o0.this.f39742a.m44673d(json);
        }
    }

    /* renamed from: i */
    public static C11594o0 m44630i() {
        if (f39741b == null) {
            synchronized (C11594o0.class) {
                try {
                    if (f39741b == null) {
                        f39741b = new C11594o0();
                    }
                } finally {
                }
            }
        }
        return f39741b;
    }

    /* renamed from: c */
    public LiveData<C32518b<String>> m44632c(Course course) {
        String strM164651E1 = C40492a.m164651E1(course.fid);
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证镜像cookie出错");
        return ((InterfaceC37478d) C32535s.m132431c("https://passport2.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154137e(strM164651E1);
    }

    /* renamed from: e */
    public LiveData<C32518b<CourseBaseResponse>> m44634e(String courseId, String clazzId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new c(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154143g(courseId, clazzId, "1");
    }

    /* renamed from: g */
    public LiveData<C32518b<DataModel<CourseQrCode>>> m44636g(Clazz clazz, String courseId) {
        return ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(courseId, clazz.f23564id, "");
    }

    /* renamed from: j */
    public LiveData<C32518b<TDataList<CourseUnit>>> m44638j(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35144c) new C33346i().m135176k(new d(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146629s).m160426g(InterfaceC35144c.class)).m139410I(courseId, "json");
    }

    /* renamed from: b */
    public LiveData<C32518b<String>> m44631b() {
        String strM164646D1 = C40492a.m164646D1();
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证公网cookie出错");
        return ((InterfaceC37478d) C32535s.m132431c("https://passport2.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154137e(strM164646D1);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m44633d(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new f(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154064D(C40492a.m164774h(courseId));
    }

    /* renamed from: f */
    public LiveData<C32518b<Data<Course>>> m44635f(Context context, String puid, String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35144c) new C33346i().m135176k(new a(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139414a(C35150i.m139495a(context, courseId, puid));
    }

    /* renamed from: h */
    public LiveData<CourseAuthority> m44637h(Context context, String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return C12315i.m47565A().m47602v(courseId, owner, callback);
    }

    /* renamed from: k */
    public void m44639k(String courseId, int isMirror, String fid, String clazzIds) {
        boolean z11;
        if (C26117w.m106865q(fid)) {
            fid = AccountManager.m97946E().m97969F().getFid();
        }
        String str = fid;
        if (C8528c.m32294a(str) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        ((InterfaceC37478d) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154103Q(str, courseId, AccountManager.m97946E().m97969F().getPuid(), z11 + "", isMirror, clazzIds).mo160392i(new e());
    }

    /* renamed from: l */
    public LiveData<C32518b<Data<Course>>> m44640l(Context context, String puid, String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35144c) C32535s.m132429a().m135176k(new b(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139414a(C35150i.m139496b(context, courseId, puid));
    }
}
