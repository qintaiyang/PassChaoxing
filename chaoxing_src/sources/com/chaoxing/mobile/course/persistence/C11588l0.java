package com.chaoxing.mobile.course.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCount;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCountDatabase;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33960f;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import ml.C37768e;
import o40.C38092b;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p40.InterfaceC38910f;
import p684jg.InterfaceC35144c;
import p684jg.InterfaceC35145d;
import p963tb.C40267b;
import p983ub.C40492a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11588l0 {

    /* renamed from: d */
    public static volatile C11588l0 f39695d;

    /* renamed from: a */
    public C11584j0 f39696a = new C11584j0();

    /* renamed from: b */
    public TaskRedCountDatabase f39697b;

    /* renamed from: c */
    public C37768e f39698c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$a */
    public class a extends AbstractC33340c<Result> {
        public a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11588l0.this.f39696a.m44554f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$b */
    public class b extends AbstractC33340c<Result> {
        public b() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11588l0.this.f39696a.m44550b(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$c */
    public class c extends AbstractC33340c<Result> {
        public c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11588l0.this.f39696a.m44551c(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$d */
    public class d extends AbstractC33340c<Result> {
        public d() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C11588l0.this.f39696a.m44553e(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$e */
    public class e extends AbstractC22114a<Result> {
        public e(LifecycleOwner owner, InterfaceC22118e callback) {
            super(owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            C11588l0.this.m44579l(result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$f */
    public class f implements Observer<List<TaskRedCount>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39704a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f39705b;

        public f(final MediatorLiveData val$localList, final LiveData val$liveData) {
            this.f39704a = val$localList;
            this.f39705b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@InterfaceC38910f List<TaskRedCount> entities) {
            this.f39704a.removeSource(this.f39705b);
            this.f39704a.postValue(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$g */
    public class g implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39707a;

        public g(final MediatorLiveData val$insertLiveData) {
            this.f39707a = val$insertLiveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
            this.f39707a.postValue(b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.l0$h */
    public class h implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TaskRedCount f39709a;

        public h(final TaskRedCount val$taskRedCount) {
            this.f39709a = val$taskRedCount;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            C11588l0.this.f39697b.mo44409i().mo44426a(this.f39709a);
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* renamed from: d */
    public static C11588l0 m44571d(Context context) {
        if (f39695d == null) {
            synchronized (C11588l0.class) {
                try {
                    if (f39695d == null) {
                        f39695d = new C11588l0(context);
                    }
                } finally {
                }
            }
        }
        return f39695d;
    }

    /* renamed from: e */
    public LiveData<C32518b<Result>> m44572e(String tpid, String chatId) {
        return ((InterfaceC35145d) new C33346i().m135176k(new b()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35145d.class)).m139462w(tpid, chatId);
    }

    /* renamed from: f */
    public LiveData<List<TaskRedCount>> m44573f(String puid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<List<TaskRedCount>> liveDataMo44427b = this.f39697b.mo44409i().mo44427b(puid);
        mediatorLiveData.addSource(liveDataMo44427b, new f(mediatorLiveData, liveDataMo44427b));
        return mediatorLiveData;
    }

    /* renamed from: i */
    public LiveData<C32518b<Result>> m44576i(String courseId, String clazzId, String joinClazzTime) throws SQLiteException {
        String strM155332o = this.f39698c.m155332o(AccountManager.m97946E().m97969F().getUid(), clazzId);
        if (C33960f.m137127c(joinClazzTime)) {
            joinClazzTime = "";
        }
        HashMap<String, String> map = new HashMap<>();
        if (C33960f.m137137m(joinClazzTime)) {
            map.put("joinclasstime", joinClazzTime);
        }
        return ((InterfaceC35145d) new C33346i().m135176k(new a()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35145d.class)).m139460u(courseId, clazzId, AccountManager.m97946E().m97969F().getPuid(), strM155332o, map);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m44577j(final LifecycleOwner owner, final String courseId, final String classId, final String cpi) {
        return ((InterfaceC35144c) new C33346i().m135176k(new e(owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.course.persistence.k0
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f39689a.m44577j(owner, courseId, classId, cpi);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139405D(courseId, classId, cpi);
    }

    /* renamed from: k */
    public LiveData<Boolean> m44578k(TaskRedCount taskRedCount) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new h(taskRedCount)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    public C11588l0(Context context) {
        this.f39697b = TaskRedCountDatabase.m44408h(context.getApplicationContext());
        this.f39698c = C37768e.m155323q(context.getApplicationContext());
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m44574g(String groupId, String classId, String bbsid) {
        return ((InterfaceC35145d) new C33346i().m135176k(new d()).m135169d(C32535s.a.f125887b, C2986a.f3179e).m160426g(InterfaceC35145d.class)).m139451l(C21883s.m86720I4(AccountManager.m97946E().m97969F().getPuid(), "", bbsid, "classId" + classId));
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m44575h(String streamName, String vdoid) {
        return ((InterfaceC35145d) new C33346i().m135176k(new c()).m135169d(C32535s.a.f125887b, C40267b.f146621k).m160426g(InterfaceC35145d.class)).m139459t(C40492a.m164787j2(streamName, vdoid));
    }

    /* renamed from: l */
    public void m44579l(Result result) {
        String rawData = result.getRawData();
        if (C26117w.m106865q(rawData)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            int iOptInt = jSONObject.optInt("result");
            String strOptString = jSONObject.optString("msg");
            int iOptInt2 = jSONObject.optJSONObject("data").optInt("redpoint");
            if (iOptInt == 1) {
                result.setStatus(1);
                result.setMessage(strOptString);
                result.setData(Integer.valueOf(iOptInt2));
            } else {
                String strOptString2 = jSONObject.optString("errorMsg");
                result.setStatus(0);
                result.setMessage(strOptString2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public LiveData<Boolean> m44580m(TaskRedCount taskRedCount) {
        return m44578k(taskRedCount);
    }
}
