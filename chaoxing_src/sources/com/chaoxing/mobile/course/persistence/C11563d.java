package com.chaoxing.mobile.course.persistence;

import ae.C0133a;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.fanya.MissionListData;
import com.chaoxing.mobile.fanya.TaskGroupResponse;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.Result;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p684jg.InterfaceC35142a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p963tb.C40267b;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11563d {

    /* renamed from: b */
    public static C11563d f39565b;

    /* renamed from: a */
    public final C11561c f39566a = new C11561c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44334p(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44334p(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$c */
    public class c extends AbstractC33340c<Result> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44328j(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$d */
    public class d extends AbstractC33340c<Result> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44332n(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$e */
    public class e extends AbstractC33340c<Result> {
        public e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44329k(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$f */
    public class f extends AbstractC33340c<CloudMediaResponse> {
        public f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C0133a.m637b(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$g */
    public class g extends AbstractC33340c<Result> {
        public g() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44332n(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$h */
    public class h extends AbstractC33340c<Result> {
        public h() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44326h(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$i */
    public class i extends AbstractC33340c<Result> {
        public i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44333o(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$j */
    public class j extends AbstractC33340c<Result> {
        public j() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44327i(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$k */
    public class k extends AbstractC33340c<Result> {
        public k() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$l */
    public class l extends AbstractC22114a<Result<List<ContactPersonInfo>>> {
        public l(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result<List<ContactPersonInfo>> mo25639c(String json) throws IOException {
            return C11563d.this.f39566a.m44324f(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$m */
    public class m extends AbstractC33340c<Result<List<MissionListData>>> {
        public m() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<MissionListData>> mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44330l(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$n */
    public class n extends AbstractC33340c<Result> {
        public n() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$o */
    public class o extends AbstractC33340c<Result> {
        public o() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$p */
    public class p extends AbstractC33340c<Result> {
        public p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$q */
    public class q extends AbstractC33340c<Result> {
        public q() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$r */
    public class r extends AbstractC33340c<Result> {
        public r() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$s */
    public class s extends AbstractC33340c<Result> {
        public s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44331m(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$t */
    public class t extends AbstractC33340c<Result> {
        public t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44325g(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.d$u */
    public class u extends AbstractC33340c<Result> {
        public u() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11563d.this.f39566a.m44325g(responseBody.string());
        }
    }

    /* renamed from: l */
    public static C11563d m44343l() {
        if (f39565b == null) {
            synchronized (C11563d.class) {
                try {
                    if (f39565b == null) {
                        f39565b = new C11563d();
                    }
                } finally {
                }
            }
        }
        return f39565b;
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m44344b(String aids) {
        return ((InterfaceC35142a) new C33346i().m135176k(new o()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139364k(aids, -1);
    }

    /* renamed from: e */
    public LiveData<C32518b<Result>> m44347e(String id2) {
        return ((InterfaceC35142a) new C33346i().m135176k(new r()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139358e(id2);
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m44348f(String id2, String name) {
        return ((InterfaceC35142a) new C33346i().m135176k(new q()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139361h(id2, name);
    }

    /* renamed from: g */
    public InterfaceC39530d<Result> m44349g(String url) {
        return ((InterfaceC35142a) new C33346i().m135176k(new j()).m135169d(C32535s.a.f125887b, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC35142a.class)).m139360g(url);
    }

    /* renamed from: h */
    public LiveData<C32518b<Result<List<ContactPersonInfo>>>> m44350h(String url, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC35142a) new C33346i().m135176k(new l(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125887b, C40267b.f146614d).m160426g(InterfaceC35142a.class)).m139355b(url);
    }

    /* renamed from: i */
    public LiveData<C32518b<CloudMediaResponse>> m44351i(String domain, String resid, String objectId) {
        String str = C2986a.f3175a;
        if (!C33960f.m137139o(domain)) {
            domain = str;
        }
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new f()).m135168c(domain).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), resid, objectId);
    }

    /* renamed from: m */
    public LiveData<C32518b<Result>> m44354m(String aid, int status) {
        return ((InterfaceC35142a) new C33346i().m135176k(new h()).m135169d(C32535s.a.f125887b, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC35142a.class)).m139367n(aid, status);
    }

    /* renamed from: n */
    public LiveData<C32518b<Result<List<MissionListData>>>> m44355n(String courseId, String classId, String uid, int status, int type, String mcode, int role) {
        HashMap map = new HashMap();
        map.put("courseId", courseId);
        map.put("classId", classId);
        map.put("uid", uid);
        map.put("status", Integer.valueOf(status));
        map.put("type", Integer.valueOf(type));
        map.put(C21097f.f77402m, mcode);
        map.put("role", Integer.valueOf(role));
        return ((InterfaceC35142a) new C33346i().m135176k(new m()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139357d(map);
    }

    /* renamed from: o */
    public LiveData<C32518b<Result>> m44356o(String aid) {
        return ((InterfaceC35142a) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139356c(aid + "");
    }

    /* renamed from: p */
    public LiveData<C32518b<Result>> m44357p(String courseId, String uid, String classId) {
        return ((InterfaceC35142a) new C33346i().m135176k(new g()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139372s(courseId, uid, classId);
    }

    /* renamed from: t */
    public LiveData<C32518b<Result>> m44361t(String aids, String planId) {
        return ((InterfaceC35142a) new C33346i().m135176k(new p()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139363j(aids, planId);
    }

    /* renamed from: u */
    public InterfaceC39530d<Result> m44362u(String url) {
        return ((InterfaceC35142a) new C33346i().m135176k(new i()).m135169d(C32535s.a.f125887b, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC35142a.class)).m139371r(url);
    }

    /* renamed from: v */
    public LiveData<C32518b<Result>> m44363v(String courseId, String data) {
        return ((InterfaceC35142a) new C33346i().m135176k(new s()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139373t(courseId, data);
    }

    /* renamed from: w */
    public LiveData<C32518b<DataModel>> m44364w(String courseId, String cpi, String clazzIds) {
        return ((InterfaceC35142a) C32535s.m132434f(C40267b.f146614d).m160426g(InterfaceC35142a.class)).m139374u(courseId, cpi, clazzIds);
    }

    /* renamed from: x */
    public LiveData<C32518b<Result>> m44365x(String data) {
        return ((InterfaceC35142a) new C33346i().m135176k(new k()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139365l(data);
    }

    /* renamed from: y */
    public LiveData<C32518b<Result>> m44366y(String data) {
        return ((InterfaceC35142a) new C33346i().m135176k(new n()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139375v(data);
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m44345c(String name, String courseId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return ((InterfaceC35142a) new C33346i().m135176k(new t()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139362i(name, courseId, puid);
    }

    /* renamed from: d */
    public InterfaceC39530d<Result> m44346d(String name, String courseId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return ((InterfaceC35142a) new C33346i().m135176k(new u()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139359f(name, courseId, puid);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44352j(String circleId, String bbsid, String classId) {
        return ((InterfaceC35142a) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125887b, C2986a.f3179e).m160426g(InterfaceC35142a.class)).m139369p(AccountManager.m97946E().m97969F().getPuid(), circleId, bbsid, "classId" + classId);
    }

    /* renamed from: k */
    public LiveData<C32518b<Result>> m44353k(String objectId) {
        return ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new e()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140562f("", AccountManager.m97946E().m97969F().getPuid(), objectId);
    }

    /* renamed from: q */
    public LiveData<C32518b<Result>> m44358q(String courseId, String classId, String mcode, String status) {
        return ((InterfaceC35142a) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139368o(courseId, classId, AccountManager.m97946E().m97969F().getPuid(), mcode, status);
    }

    /* renamed from: r */
    public LiveData<C32518b<Result>> m44359r(String courseId, String classId, String mcode, String status, String types, String userid) {
        return ((InterfaceC35142a) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139370q(courseId, classId, AccountManager.m97946E().m97969F().getPuid(), mcode, status, types, userid);
    }

    /* renamed from: s */
    public LiveData<C32518b<TaskGroupResponse>> m44360s(String courseId) {
        return ((InterfaceC35142a) C32535s.m132429a().m135168c(C40267b.f146621k).m160426g(InterfaceC35142a.class)).m139366m(courseId);
    }
}
