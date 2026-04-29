package com.chaoxing.mobile.fanya.persistence;

import ae.C0133a;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.android.common.utils.StringUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.course.bean.CourseData;
import com.chaoxing.mobile.course.persistence.C11573e;
import com.chaoxing.mobile.fanya.CourseAuthority;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.fanya.model.ManageClazzDataResp;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33967m;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import ml.C37768e;
import ml.C37780q;
import o40.C38092b;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p684jg.InterfaceC35144c;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p746lm.C37477c;
import p746lm.InterfaceC37478d;
import p951t.C40111a;
import p963tb.C40267b;
import p963tb.C40268c;
import p983ub.C40492a;
import r40.InterfaceC39432g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.persistence.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12315i {

    /* renamed from: c */
    public static C12315i f42300c = null;

    /* renamed from: d */
    public static final String f42301d = "course_class_list";

    /* renamed from: a */
    public final C11573e f42302a = new C11573e();

    /* renamed from: b */
    public C37768e f42303b = C37768e.m155323q(C8104e.m30969l().m30979m());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Course f42304a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42305b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f42306c;

        /* renamed from: d */
        public final /* synthetic */ Result f42307d;

        public a(final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final LifecycleOwner val$owner, final Result val$result) {
            this.f42304a = val$course;
            this.f42305b = val$courseDetailsLiveData;
            this.f42306c = val$owner;
            this.f42307d = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            this.f42307d.setMessage(t11.getMessage());
            C12315i.this.m47577B(this.f42304a, this.f42305b, this.f42307d);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (!response.m160417g()) {
                C12315i.this.m47577B(this.f42304a, this.f42305b, this.f42307d);
                return;
            }
            if (!C26117w.m106867s(response.m160413a())) {
                try {
                    if (!new JSONObject(response.m160413a()).optBoolean("result")) {
                        C12315i.this.m47577B(this.f42304a, this.f42305b, this.f42307d);
                        return;
                    }
                    if (!C40268c.f146638e) {
                        C40268c.f146638e = true;
                        C33967m.m137218y(C8104e.m30969l().m30979m(), "course", "last_update_cookie", System.currentTimeMillis());
                    }
                    C12315i.this.m47604x(this.f42304a, this.f42305b, this.f42306c);
                    return;
                } catch (Exception e11) {
                    e11.printStackTrace();
                    C12315i.this.m47577B(this.f42304a, this.f42305b, this.f42307d);
                    return;
                }
            }
            this.f42307d.setRawData(response.m160413a());
            C12315i.this.m47577B(this.f42304a, this.f42305b, this.f42307d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$a0 */
    public class a0 implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Course f42309a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42310b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f42311c;

        public a0(final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final LifecycleOwner val$owner) {
            this.f42309a = val$course;
            this.f42310b = val$courseDetailsLiveData;
            this.f42311c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C12315i.this.m47595o(this.f42309a, this.f42310b, this.f42311c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$b */
    public class b implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Course f42313a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42314b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f42315c;

        public b(final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final LifecycleOwner val$owner) {
            this.f42313a = val$course;
            this.f42314b = val$courseDetailsLiveData;
            this.f42315c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C12315i.this.m47594n(this.f42313a, this.f42314b, this.f42315c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$b0 */
    public class b0 extends AbstractC22114a<String> {
        public b0(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$c */
    public class c extends AbstractC22114a<String> {
        public c(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$d */
    public class d implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Course f42319a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42320b;

        /* renamed from: c */
        public final /* synthetic */ Result f42321c;

        public d(final Course val$course, final MediatorLiveData val$courseClazzLiveData, final Result val$result) {
            this.f42319a = val$course;
            this.f42320b = val$courseClazzLiveData;
            this.f42321c = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            C12315i.this.m47577B(this.f42319a, this.f42320b, this.f42321c);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (!response.m160417g()) {
                C12315i.this.m47577B(this.f42319a, this.f42320b, this.f42321c);
            } else if (!C26117w.m106867s(response.m160413a())) {
                C12315i.this.m47586K(this.f42319a, response.m160413a(), this.f42320b);
            } else {
                this.f42321c.setRawData(response.m160413a());
                C12315i.this.m47577B(this.f42319a, this.f42320b, this.f42321c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$e */
    public class e extends AbstractC22114a<String> {
        public e(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$f */
    public class f implements Observer<C32518b<Result<ManageClazzDataResp>>> {

        /* renamed from: a */
        public final /* synthetic */ Course f42324a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42325b;

        public f(final Course val$course, final MediatorLiveData val$courseClazzLiveData) {
            this.f42324a = val$course;
            this.f42325b = val$courseClazzLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<Result<ManageClazzDataResp>> response) {
            Result<ManageClazzDataResp> result;
            if (response.m132375f()) {
                return;
            }
            Result result2 = new Result();
            result2.setStatus(0);
            if (response.m132376g() && (result = response.f125855c) != null && result.getResult() == 1) {
                Course course = new Course();
                ArrayList<Clazz> clazzData = response.f125855c.getData().getClazzData();
                if (clazzData != null) {
                    course.clazzList = clazzData;
                } else {
                    course.clazzList.clear();
                }
                result2.setData(course);
                result2.setResult(response.f125855c.getResult());
                result2.setStatus(1);
                this.f42325b.postValue(result2);
                return;
            }
            if (response.f125855c == null) {
                result2.setRawData("");
            }
            C12315i.this.m47588M(this.f42324a, this.f42325b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$g */
    public class g extends C2815a<List<Clazz>> {
        public g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$h */
    public class h extends AbstractC22114a<Result> {
        public h(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C12315i.this.m47587L(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$i */
    public class i extends AbstractC33340c<Result> {
        public i() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C12315i.this.m47589N(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$j */
    public class j implements InterfaceC39432g<List<Clazz>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f42330a;

        public j(final MediatorLiveData val$searchListData) {
            this.f42330a = val$searchListData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<Clazz> clazzes) throws Exception {
            this.f42330a.postValue(clazzes);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$k */
    public class k extends AbstractC22114a<CourseAuthority> {
        public k(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseAuthority mo25639c(String json) throws IOException {
            return C12315i.this.m47585J(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$l */
    public class l implements InterfaceC34336c0<List<Clazz>> {

        /* renamed from: a */
        public final /* synthetic */ String f42333a;

        /* renamed from: b */
        public final /* synthetic */ List f42334b;

        public l(final String val$keyword, final List val$clazzes) {
            this.f42333a = val$keyword;
            this.f42334b = val$clazzes;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<Clazz>> emitter) throws Exception {
            String upperCase = this.f42333a.toUpperCase();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            for (Clazz clazz : this.f42334b) {
                String str = clazz.name;
                sb2.delete(0, sb2.length());
                if (!C26117w.m106865q(str)) {
                    sb2.append(str);
                }
                sb2.replace(0, sb2.length(), sb2.toString().toUpperCase());
                if (sb2.length() > 0 && sb2.indexOf(upperCase) != -1) {
                    arrayList.add(clazz);
                }
            }
            emitter.onNext(arrayList);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$m */
    public class m implements InterfaceC39534f<CloudMediaResponse> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f42336a;

        public m(final MediatorLiveData val$videoData) {
            this.f42336a = val$videoData;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CloudMediaResponse> call, C39533e0<CloudMediaResponse> response) {
            if (response.m160417g()) {
                this.f42336a.postValue(response.m160413a());
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CloudMediaResponse> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$n */
    public class n extends AbstractC33340c<CloudMediaResponse> {
        public n() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$o */
    public class o extends AbstractC22114a<Result> {
        public o(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C12315i.this.m47583H(json);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$p */
    public class p extends AbstractC22114a<CourseBaseResponse> {
        public p(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$q */
    public class q implements InterfaceC39534f<Result> {
        public q() {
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
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$r */
    public class r extends AbstractC33340c<Result> {
        public r() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            return C12315i.this.f42302a.m44435c(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$s */
    public class s extends AbstractC33340c<Result<List<CourseData>>> {
        public s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<CourseData>> mo879a(ResponseBody responseBody) throws IOException {
            return C12315i.this.f42302a.m44438f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$t */
    public class t extends AbstractC33340c<Result<List<CourseData>>> {
        public t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result<List<CourseData>> mo879a(ResponseBody responseBody) throws IOException {
            return C12315i.this.f42302a.m44438f(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$u */
    public class u implements Observer<C32518b<CourseAuthority>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f42345a;

        public u(final MediatorLiveData val$authorityLiveData) {
            this.f42345a = val$authorityLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CourseAuthority> apiResponse) {
            if (apiResponse.m132373d()) {
                this.f42345a.postValue(C12315i.this.m47598r());
                return;
            }
            if (!apiResponse.m132375f() && apiResponse.m132376g()) {
                CourseAuthority courseAuthority = apiResponse.f125855c;
                if (courseAuthority != null) {
                    this.f42345a.postValue(courseAuthority);
                } else {
                    this.f42345a.postValue(C12315i.this.m47598r());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$v */
    public class v implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ LifecycleOwner f42347a;

        /* renamed from: b */
        public final /* synthetic */ Course f42348b;

        /* renamed from: c */
        public final /* synthetic */ MediatorLiveData f42349c;

        /* renamed from: d */
        public final /* synthetic */ Result f42350d;

        public v(final LifecycleOwner val$owner, final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final Result val$result) {
            this.f42347a = val$owner;
            this.f42348b = val$course;
            this.f42349c = val$courseDetailsLiveData;
            this.f42350d = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            this.f42350d.setStatus(0);
            this.f42350d.setMessage(t11.getMessage());
            C12315i.this.m47577B(this.f42348b, this.f42349c, this.f42350d);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160414b() != 200) {
                C12315i.this.m47577B(this.f42348b, this.f42349c, this.f42350d);
            } else if (!C26117w.m106867s(response.m160413a())) {
                C12315i.this.m47584I(this.f42347a, this.f42348b, response.m160413a(), this.f42349c);
            } else {
                this.f42350d.setRawData(response.m160413a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$w */
    public class w implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Course f42352a;

        /* renamed from: b */
        public final /* synthetic */ MediatorLiveData f42353b;

        /* renamed from: c */
        public final /* synthetic */ LifecycleOwner f42354c;

        public w(final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final LifecycleOwner val$owner) {
            this.f42352a = val$course;
            this.f42353b = val$courseDetailsLiveData;
            this.f42354c = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C12315i.this.m47604x(this.f42352a, this.f42353b, this.f42354c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$x */
    public class x extends AbstractC22114a<String> {
        public x(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify) {
            super(context, owner, callback, verify);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public String mo25639c(String json) throws IOException {
            return json;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$y */
    public class y extends C2815a<List<Clazz>> {
        public y() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.persistence.i$z */
    public class z implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Result f42358a;

        /* renamed from: b */
        public final /* synthetic */ Course f42359b;

        /* renamed from: c */
        public final /* synthetic */ MediatorLiveData f42360c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleOwner f42361d;

        public z(final Result val$result, final Course val$course, final MediatorLiveData val$courseDetailsLiveData, final LifecycleOwner val$owner) {
            this.f42358a = val$result;
            this.f42359b = val$course;
            this.f42360c = val$courseDetailsLiveData;
            this.f42361d = val$owner;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            this.f42358a.setMessage(t11.getMessage());
            C12315i.this.m47577B(this.f42359b, this.f42360c, this.f42358a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160414b() != 200) {
                C12315i.this.m47577B(this.f42359b, this.f42360c, this.f42358a);
                return;
            }
            if (!C26117w.m106867s(response.m160413a())) {
                try {
                    if (!new JSONObject(response.m160413a()).optBoolean("result")) {
                        C12315i.this.m47577B(this.f42359b, this.f42360c, this.f42358a);
                        return;
                    }
                    this.f42358a.setStatus(1);
                    if (!C40268c.f146638e) {
                        C40268c.f146638e = true;
                        C33967m.m137218y(C8104e.m30969l().m30979m(), "course", "last_update_cookie", System.currentTimeMillis());
                    }
                    C12315i.this.m47604x(this.f42359b, this.f42360c, this.f42361d);
                    return;
                } catch (JSONException e11) {
                    e11.printStackTrace();
                    C12315i.this.m47577B(this.f42359b, this.f42360c, this.f42358a);
                    return;
                }
            }
            this.f42358a.setRawData(response.m160413a());
            C12315i.this.m47577B(this.f42359b, this.f42360c, this.f42358a);
        }
    }

    /* renamed from: A */
    public static C12315i m47565A() {
        if (f42300c == null) {
            synchronized (C12315i.class) {
                try {
                    if (f42300c == null) {
                        f42300c = new C12315i();
                    }
                } finally {
                }
            }
        }
        return f42300c;
    }

    /* renamed from: C */
    public LiveData<Result<Course>> m47578C(Course course, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC35144c) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC35144c.class)).m139411J(course.f23564id, C37768e.m155323q(C8104e.m30969l().m30979m()).m155333p(AccountManager.m97946E().m97969F().getUid(), course.f23564id), 0, "1").observe(owner, new f(course, mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: F */
    public LiveData<CloudMediaResponse> m47581F(String objectid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new n()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140551b0(AccountManager.m97946E().m97969F().getPuid(), "", objectid).mo160392i(new m(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: H */
    public final Result m47583H(String string) {
        Result result = new Result();
        result.setRawData(string);
        if (!C26117w.m106867s(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("result") == 1) {
                    result.setData(Integer.valueOf(jSONObject.optInt("data")));
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: I */
    public final void m47584I(LifecycleOwner owner, Course course, String body, MediatorLiveData<Result<Course>> courseDetailsLiveData) {
        Result result = new Result();
        result.setRawData(body);
        result.setStatus(0);
        result.setMessage("获取课程信息出错");
        if (C26117w.m106867s(body)) {
            result.setRawData(body);
            result.setStatus(0);
            result.setMessage("获取课程信息出错");
        } else {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(body).optJSONArray("data");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    result.setRawData(body);
                    result.setData(null);
                    result.setStatus(1);
                    result.setMessage("获取课程信息出错");
                } else {
                    try {
                        if (jSONArrayOptJSONArray.length() > 0) {
                            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                            course.f23564id = jSONObject.optString("id");
                            course.role = jSONObject.optInt("role");
                            course.bbsid = jSONObject.optString("bbsid");
                            course.name = jSONObject.optString("name");
                            course.description = jSONObject.optString("description");
                            course.imageurl = jSONObject.optString("imageurl");
                            course.infocontent = jSONObject.optString("infocontent");
                            course.teacherfactor = jSONObject.optString("teacherfactor");
                            course.mappingcourseid = jSONObject.optInt("mappingcourseid");
                            course.belongschoolid = jSONObject.optString("belongschoolid");
                            course.coursestate = jSONObject.optInt("coursestate", 0);
                            course.objectid = jSONObject.optString("objectid");
                            course.appinfo = jSONObject.optString("appinfo");
                            String strOptString = jSONObject.optString(C37780q.f139454l);
                            if (!StringUtils.isEmpty(strOptString) && !C23893r.m97223a("0", strOptString) && !C23893r.m97223a(course.personid, strOptString) && course.isMirror != 1) {
                                course.personid = strOptString;
                            }
                            course.charge = jSONObject.optInt("charge");
                            course.coursesetting = (CourseSetting) C0133a.m637b(jSONObject.optString("coursesetting"), CourseSetting.class);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clazz");
                            if (jSONObjectOptJSONObject != null) {
                                Collection<? extends Clazz> arrayList = (List) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optString("data"), new y().m2969g());
                                if (arrayList == null) {
                                    arrayList = new ArrayList<>();
                                }
                                ArrayList<Clazz> arrayList2 = new ArrayList<>();
                                course.clazzList = arrayList2;
                                arrayList2.addAll(arrayList);
                            }
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    C33967m.m137192F(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f42301d, course.f23564id);
                    C33967m.m137187A(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f42301d, course.f23564id, C41243d.m166798a().m107913D(course));
                    result.setRawData(body);
                    result.setData(course);
                    result.setStatus(1);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
                result.setRawData(body);
                result.setStatus(0);
                result.setMessage("获取课程信息出错");
            }
        }
        m47577B(course, courseDetailsLiveData, result);
    }

    /* renamed from: K */
    public final void m47586K(Course course, String body, MediatorLiveData<Result<Course>> courseClazzLiveData) {
        JSONObject jSONObject;
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("获取班级信息出错了");
        result.setRawData(body);
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(body).optJSONArray("data");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0)) != null) {
                List list = (List) C41243d.m166798a().m107936s(jSONObject.optJSONObject("clazz").optString("data"), new g().m2969g());
                if (list != null) {
                    course.clazzList = new ArrayList<>();
                    result.setData(course);
                    result.setStatus(1);
                    result.setRawData(body);
                    course.clazzList.addAll(list);
                    C33967m.m137192F(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f42301d, course.f23564id);
                    C33967m.m137187A(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f42301d, course.f23564id, C41243d.m166798a().m107913D(course));
                }
            }
            m47577B(course, courseClazzLiveData, result);
        } catch (Exception e11) {
            e11.printStackTrace();
            m47577B(course, courseClazzLiveData, result);
        }
    }

    /* renamed from: L */
    public final Result m47587L(String string) {
        Result result = new Result();
        result.setRawData(string);
        DataParser.parseResultStatus(C8104e.m30969l().m30979m(), result);
        return result;
    }

    /* renamed from: M */
    public final void m47588M(Course course, MediatorLiveData<Result<Course>> courseClazzLiveData) {
        Result<Course> result = new Result<>();
        result.setStatus(0);
        result.setMessage("获取班级信息出错了");
        try {
            String strM137208o = C33967m.m137208o(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid() + f42301d, course.f23564id, "");
            if (C26117w.m106867s(strM137208o)) {
                courseClazzLiveData.postValue(result);
            } else {
                try {
                    Course course2 = (Course) C41243d.m166798a().m107935r(strM137208o, Course.class);
                    result.setRawData(strM137208o);
                    result.setStatus(1);
                    result.setData(course2);
                    courseClazzLiveData.postValue(result);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    courseClazzLiveData.postValue(result);
                }
            }
            courseClazzLiveData.postValue(result);
        } catch (Exception e12) {
            e12.printStackTrace();
            courseClazzLiveData.postValue(result);
        }
    }

    /* renamed from: N */
    public final Result m47589N(String string) {
        Result result = new Result();
        result.setRawData(string);
        try {
            JSONObject jSONObject = new JSONObject(string);
            int i11 = jSONObject.getInt("result");
            int i12 = jSONObject.getJSONObject("data").getInt("allCount");
            if (i11 != 1) {
                return result;
            }
            result.setData(Integer.valueOf(i12));
            result.setStatus(1);
            return result;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: O */
    public LiveData<List<Clazz>> m47590O(List<Clazz> clazzes, String keyword) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new l(keyword, clazzes)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new j(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<C32518b<Result>> m47593m(boolean checkStatus, int missionControlStatus, LifecycleOwner owner, InterfaceC22118e callback) {
        String strM164796l1;
        if (checkStatus) {
            strM164796l1 = C40492a.m164796l1();
        } else if (missionControlStatus == 1) {
            strM164796l1 = String.format(C40492a.m164796l1() + "status=%s", 0);
        } else {
            strM164796l1 = String.format(C40492a.m164796l1() + "status=%s", 1);
        }
        return ((InterfaceC37478d) new C33346i().m135176k(new o(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, "https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154120X0(strM164796l1);
    }

    /* renamed from: o */
    public void m47595o(Course course, MediatorLiveData<Result<Course>> courseDetailsLiveData, LifecycleOwner owner) {
        String strM164651E1 = C40492a.m164651E1(course.fid);
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证镜像cookie出错");
        ((InterfaceC37478d) new C33346i().m135176k(new b0(C8104e.m30969l().m30979m(), owner, new a0(course, courseDetailsLiveData, owner))).m135169d(C32535s.a.f125886a, "https://passport2.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154068E0(strM164651E1).mo160392i(new z(result, course, courseDetailsLiveData, owner));
    }

    /* renamed from: p */
    public LiveData<C32518b<Result>> m47596p(String courseId, String chatId, String clazzName) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new r()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154096N1(courseId, chatId, this.f42303b.m155333p(AccountManager.m97946E().m97969F().getUid(), courseId), clazzName);
    }

    /* renamed from: r */
    public final CourseAuthority m47598r() {
        CourseAuthority courseAuthority = new CourseAuthority();
        courseAuthority.setPaperlibrary(1);
        courseAuthority.setActivity(1);
        courseAuthority.setExamine(1);
        courseAuthority.setCourseData(1);
        courseAuthority.setQbank(1);
        courseAuthority.setPiyueexam(1);
        courseAuthority.setFetchQbankQuestion(1);
        courseAuthority.setPiyuework(1);
        courseAuthority.setClazzManage(1);
        courseAuthority.setEditchapter(1);
        courseAuthority.setEditCoursedata(1);
        courseAuthority.setEditwork(1);
        courseAuthority.setEditExamRelation(1);
        courseAuthority.setTeamteacherManage(1);
        courseAuthority.setNotice(1);
        courseAuthority.setScoreWeightManage(1);
        courseAuthority.setHomework(1);
        courseAuthority.setEditQbankQuestion(1);
        courseAuthority.setEditWorkRelation(1);
        courseAuthority.setCoursereuse(1);
        courseAuthority.setWorklibrary(1);
        courseAuthority.setEditexam(1);
        courseAuthority.setDownloadCoursedata(1);
        courseAuthority.setEditexam(1);
        courseAuthority.setCourseManage(1);
        courseAuthority.setCourseset(1);
        courseAuthority.setInformation(1);
        courseAuthority.setAllowedUsePpt(1);
        courseAuthority.setStatistics(1);
        courseAuthority.setDiscuss(1);
        courseAuthority.setAllowedExportQuestion(1);
        courseAuthority.setShowTaskEngine(0);
        return courseAuthority;
    }

    /* renamed from: t */
    public LiveData<C32518b<CourseBaseResponse>> m47600t(Course course, String classId, int isfiled, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new p(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154143g(course.f23564id, classId, isfiled + "");
    }

    /* renamed from: u */
    public LiveData<C32518b<DataModel<CourseQrCode>>> m47601u(Clazz clazz, String courseId) {
        return ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(courseId, clazz.f23564id, this.f42303b.m155333p(AccountManager.m97946E().m97969F().getUid(), clazz.courseid));
    }

    /* renamed from: v */
    public LiveData<CourseAuthority> m47602v(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(((InterfaceC37478d) new C33346i().m135176k(new k(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154114U0(courseId, "", AccountManager.m97946E().m97969F().getPuid(), C40111a.f146200j, "json"), new u(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: w */
    public LiveData<Result<Course>> m47603w(Course course, LifecycleOwner owner, InterfaceC22118e callback) {
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("获取班级信息出错");
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ((InterfaceC37478d) new C33346i().m135176k(new e(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154068E0(C37477c.m154036b(course.f23564id, AccountManager.m97946E().m97969F().getPuid(), this.f42303b.m155333p(AccountManager.m97946E().m97969F().getUid(), course.f23564id))).mo160392i(new d(course, mediatorLiveData, result));
        return mediatorLiveData;
    }

    /* renamed from: x */
    public final void m47604x(Course course, MediatorLiveData<Result<Course>> courseDetailsLiveData, LifecycleOwner owner) {
        String strM155333p = this.f42303b.m155333p(AccountManager.m97946E().m97969F().getUid(), course.f23564id);
        course.personid = strM155333p;
        String strM154038d = C37477c.m154038d(course.f23564id, AccountManager.m97946E().m97969F().getPuid(), strM155333p);
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("获取课程信息出错");
        ((InterfaceC37478d) new C33346i().m135176k(new x(C8104e.m30969l().m30979m(), owner, new w(course, courseDetailsLiveData, owner), true)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154068E0(strM154038d).mo160392i(new v(owner, course, courseDetailsLiveData, result));
    }

    /* renamed from: y */
    public LiveData<Result<Course>> m47605y(Course course, LifecycleOwner owner) {
        MediatorLiveData<Result<Course>> mediatorLiveData = new MediatorLiveData<>();
        if (System.currentTimeMillis() - C33967m.m137206m(C8104e.m30969l().m30979m(), "course", "last_update_cookie", 0L) > 1800000) {
            C40268c.f146638e = false;
        }
        if (course.isMirror != 1) {
            m47604x(course, mediatorLiveData, owner);
            return mediatorLiveData;
        }
        if (C40268c.f146638e) {
            m47604x(course, mediatorLiveData, owner);
            return mediatorLiveData;
        }
        m47595o(course, mediatorLiveData, owner);
        return mediatorLiveData;
    }

    /* renamed from: B */
    public final void m47577B(Course course, MediatorLiveData<Result<Course>> courseClazzLiveData, Result result) {
        if (result.getStatus() == 0) {
            m47588M(course, courseClazzLiveData);
        } else {
            courseClazzLiveData.postValue(result);
        }
    }

    /* renamed from: D */
    public LiveData<C32518b<Result<List<CourseData>>>> m47579D(String chatId) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new s()).m135169d(C32535s.a.f125886a, InterfaceC41629a.f151109f).m160426g(InterfaceC37478d.class)).m154165n0(chatId);
    }

    /* renamed from: E */
    public LiveData<C32518b<Result<List<CourseData>>>> m47580E(String chatId, String enc) {
        return ((InterfaceC37478d) C32535s.m132429a().m135176k(new t()).m135169d(C32535s.a.f125886a, "https://cv-p.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154110S0(chatId, enc);
    }

    /* renamed from: G */
    public void m47582G(String courseId, int isMirror, String fid, String clazzIds) {
        boolean z11;
        if (C26117w.m106865q(fid)) {
            fid = AccountManager.m97946E().m97969F().getFid();
        }
        String str = fid;
        if (C8528c.m32294a(str) == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        ((InterfaceC37478d) C32535s.m132431c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154103Q(str, courseId, AccountManager.m97946E().m97969F().getPuid(), z11 + "", isMirror, clazzIds).mo160392i(new q());
    }

    /* renamed from: J */
    public final CourseAuthority m47585J(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return m47598r();
        }
        try {
            if (new JSONObject(rawData).optBoolean("status")) {
                CourseAuthority courseAuthority = (CourseAuthority) C0133a.m637b(rawData, CourseAuthority.class);
                if (courseAuthority == null) {
                    return m47598r();
                }
                return courseAuthority;
            }
            return m47598r();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return m47598r();
        }
    }

    /* renamed from: P */
    public LiveData<C32518b<String>> m47591P(String courseId, String chatId, String clazzid) {
        return ((InterfaceC37478d) C32535s.m132429a().m135169d(C32535s.a.f125886a, C40267b.f146624n).m160426g(InterfaceC37478d.class)).m154113U(courseId, chatId, clazzid);
    }

    /* renamed from: l */
    public LiveData<C32518b<String>> m47592l(String chatId, String courseid) {
        return ((InterfaceC37478d) C32535s.m132429a().m135169d(C32535s.a.f125886a, "https://cv-p.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154132c0(chatId, courseid);
    }

    /* renamed from: n */
    public void m47594n(Course course, MediatorLiveData<Result<Course>> courseDetailsLiveData, LifecycleOwner owner) {
        String strM164646D1 = C40492a.m164646D1();
        Result result = new Result();
        result.setStatus(0);
        result.setMessage("验证公网cookie出错");
        ((InterfaceC37478d) new C33346i().m135176k(new c(C8104e.m30969l().m30979m(), owner, new b(course, courseDetailsLiveData, owner))).m135169d(C32535s.a.f125886a, "https://passport2.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154068E0(strM164646D1).mo160392i(new a(course, courseDetailsLiveData, owner, result));
    }

    /* renamed from: q */
    public LiveData<C32518b<Result>> m47597q(String courseId, LifecycleOwner owner, InterfaceC22118e callback) {
        return ((InterfaceC37478d) new C33346i().m135176k(new h(C8104e.m30969l().m30979m(), owner, callback)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154064D(C40492a.m164774h(courseId));
    }

    /* renamed from: s */
    public LiveData<C32518b<TData<String>>> m47599s(String chatId, String courseid, String enc) {
        return ((InterfaceC37478d) C32535s.m132429a().m135169d(C32535s.a.f125886a, "https://cv-p.chaoxing.com/").m160426g(InterfaceC37478d.class)).m154075G1(chatId, courseid, enc);
    }

    /* renamed from: z */
    public LiveData<C32518b<Result>> m47606z(Course course) {
        StringBuilder sb2;
        String str;
        Application applicationM30979m = C8104e.m30969l().m30979m();
        if (course.isMirror == 1) {
            sb2 = new StringBuilder();
            str = "fyjxcourseId";
        } else {
            sb2 = new StringBuilder();
            str = "courseId";
        }
        sb2.append(str);
        sb2.append(course.f23564id);
        return ((InterfaceC37478d) new C33346i().m135176k(new i()).m135169d(C32535s.a.f125887b, C2986a.f3180f).m160426g(InterfaceC37478d.class)).m154181s1(C21883s.m87154m3(applicationM30979m, "1", 10, "", sb2.toString(), 1, 10));
    }
}
