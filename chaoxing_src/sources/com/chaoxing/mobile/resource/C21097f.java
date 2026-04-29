package com.chaoxing.mobile.resource;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.fanya.model.CourseBaseResponse;
import com.chaoxing.mobile.resource.home.HomeResource;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ge.AbstractC33340c;
import ge.C33346i;
import ie.C33968n;
import ie.InterfaceC33958d;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import ml.C37764a;
import ml.C37768e;
import o40.C38092b;
import okhttp3.ResponseBody;
import org.apache.http.entity.mime.MultipartEntity;
import org.apache.http.entity.mime.content.StringBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32562m;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21097f {

    /* renamed from: l */
    public static final String f77401l = "my_course_";

    /* renamed from: m */
    public static final String f77402m = "mcode";

    /* renamed from: n */
    public static C21097f f77403n;

    /* renamed from: h */
    public Resource f77411h;

    /* renamed from: i */
    public boolean f77412i;

    /* renamed from: k */
    public c0 f77414k;

    /* renamed from: a */
    public Set<g0> f77404a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public Set<i0> f77405b = new CopyOnWriteArraySet();

    /* renamed from: c */
    public Set<h0> f77406c = new CopyOnWriteArraySet();

    /* renamed from: d */
    public MediatorLiveData<List<Resource>> f77407d = new MediatorLiveData<>();

    /* renamed from: e */
    public MediatorLiveData<List<String>> f77408e = new MediatorLiveData<>();

    /* renamed from: f */
    public List<Resource> f77409f = new ArrayList();

    /* renamed from: g */
    public List<Resource> f77410g = new ArrayList();

    /* renamed from: j */
    public Set<d0> f77413j = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$a */
    public class a extends AbstractC22114a<CourseBaseResponse> {
        public a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public CourseBaseResponse mo25639c(String json) throws IOException {
            return (CourseBaseResponse) C41243d.m166798a().m107935r(json, CourseBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$a0 */
    public class a0 implements InterfaceC39534f<CourseBaseResponse> {

        /* renamed from: a */
        public final /* synthetic */ Result f77416a;

        /* renamed from: b */
        public final /* synthetic */ j0 f77417b;

        /* renamed from: c */
        public final /* synthetic */ Resource f77418c;

        public a0(final Result val$result, final j0 val$listener, final Resource val$item) {
            this.f77416a = val$result;
            this.f77417b = val$listener;
            this.f77418c = val$item;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<CourseBaseResponse> call, Throwable t11) {
            this.f77416a.setStatus(0);
            this.f77416a.setMessage(t11.getMessage());
            j0 j0Var = this.f77417b;
            if (j0Var != null) {
                j0Var.mo45382a(this.f77418c, this.f77416a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<CourseBaseResponse> call, C39533e0<CourseBaseResponse> response) {
            if (response.m160417g()) {
                CourseBaseResponse courseBaseResponseM160413a = response.m160413a();
                if (courseBaseResponseM160413a != null) {
                    if (courseBaseResponseM160413a.isStatus()) {
                        this.f77416a.setStatus(1);
                        this.f77416a.setMessage(courseBaseResponseM160413a.getMsg());
                    } else {
                        this.f77416a.setStatus(0);
                        this.f77416a.setMessage(courseBaseResponseM160413a.getMsg());
                    }
                    j0 j0Var = this.f77417b;
                    if (j0Var != null) {
                        j0Var.mo45382a(this.f77418c, this.f77416a);
                        return;
                    }
                    return;
                }
                if (this.f77417b != null) {
                    this.f77416a.setStatus(0);
                    this.f77417b.mo45382a(this.f77418c, this.f77416a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$b */
    public class b implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ j0 f77420a;

        /* renamed from: b */
        public final /* synthetic */ Resource f77421b;

        public b(final j0 val$listener, final Resource val$item) {
            this.f77420a = val$listener;
            this.f77421b = val$item;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                j0 j0Var = this.f77420a;
                if (j0Var != null) {
                    j0Var.mo45382a(this.f77421b, resultM160413a);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$b0 */
    public class b0 implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Resource f77423a;

        /* renamed from: b */
        public final /* synthetic */ j0 f77424b;

        /* renamed from: c */
        public final /* synthetic */ Context f77425c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleOwner f77426d;

        /* renamed from: e */
        public final /* synthetic */ int f77427e;

        /* renamed from: f */
        public final /* synthetic */ String f77428f;

        /* renamed from: g */
        public final /* synthetic */ String f77429g;

        public b0(final Resource val$item, final j0 val$listener, final Context val$appContext, final LifecycleOwner val$owner, final int val$type, final String val$courseId, final String val$cpi) {
            this.f77423a = val$item;
            this.f77424b = val$listener;
            this.f77425c = val$appContext;
            this.f77426d = val$owner;
            this.f77427e = val$type;
            this.f77428f = val$courseId;
            this.f77429g = val$cpi;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C21097f.this.m83280T(this.f77423a, this.f77424b, this.f77425c, this.f77426d, this.f77427e, this.f77428f, this.f77429g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$c */
    public class c implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Resource f77431a;

        /* renamed from: b */
        public final /* synthetic */ j0 f77432b;

        /* renamed from: c */
        public final /* synthetic */ Context f77433c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleOwner f77434d;

        /* renamed from: e */
        public final /* synthetic */ int f77435e;

        /* renamed from: f */
        public final /* synthetic */ String f77436f;

        /* renamed from: g */
        public final /* synthetic */ String f77437g;

        /* renamed from: h */
        public final /* synthetic */ String f77438h;

        /* renamed from: i */
        public final /* synthetic */ long f77439i;

        public c(final Resource val$item, final j0 val$listener, final Context val$appContext, final LifecycleOwner val$owner, final int val$type, final String val$courseId, final String val$classId, final String val$cpi, final long val$folderId) {
            this.f77431a = val$item;
            this.f77432b = val$listener;
            this.f77433c = val$appContext;
            this.f77434d = val$owner;
            this.f77435e = val$type;
            this.f77436f = val$courseId;
            this.f77437g = val$classId;
            this.f77438h = val$cpi;
            this.f77439i = val$folderId;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C21097f.this.m83299v(this.f77431a, this.f77432b, this.f77433c, this.f77434d, this.f77435e, this.f77436f, this.f77437g, this.f77438h, this.f77439i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$c0 */
    public interface c0 {
        /* renamed from: a */
        List<Resource> mo45385a();

        /* renamed from: b */
        Resource mo45386b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$d */
    public class d extends AbstractC22114a<Result> {

        /* renamed from: c */
        public final /* synthetic */ Context f77441c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, LifecycleOwner owner, InterfaceC22118e callback, final Context val$appContext) {
            super(context, owner, callback);
            this.f77441c = val$appContext;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            DataParser.parseResultStatus(this.f77441c, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$d0 */
    public interface d0 {
        /* renamed from: a */
        void mo45387a(Resource folder, List<Resource> movedList);

        /* renamed from: b */
        void mo45388b(Resource item);

        /* renamed from: c */
        void mo45389c();

        /* renamed from: d */
        void mo45390d(Resource folder, Resource item);

        /* renamed from: e */
        void mo45391e(List<Resource> deleteList);

        /* renamed from: f */
        void mo45392f(Resource folder, List<Resource> movedList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$e */
    public class e implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ e0 f77443a;

        public e(final e0 val$listener) {
            this.f77443a = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
            Result result = new Result();
            e0 e0Var = this.f77443a;
            if (e0Var != null) {
                e0Var.mo37010a(result);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                e0 e0Var = this.f77443a;
                if (e0Var != null) {
                    e0Var.mo37010a(resultM160413a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$e0 */
    public interface e0 {
        /* renamed from: a */
        void mo37010a(Result result);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$f */
    public class f implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ ChatCourseInfo f77445a;

        /* renamed from: b */
        public final /* synthetic */ e0 f77446b;

        /* renamed from: c */
        public final /* synthetic */ Context f77447c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleOwner f77448d;

        public f(final ChatCourseInfo val$item, final e0 val$listener, final Context val$appContext, final LifecycleOwner val$owner) {
            this.f77445a = val$item;
            this.f77446b = val$listener;
            this.f77447c = val$appContext;
            this.f77448d = val$owner;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C21097f.this.m83298u(this.f77445a, this.f77446b, this.f77447c, this.f77448d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$f0 */
    public interface f0 {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$g */
    public class g extends AbstractC22114a<Result> {

        /* renamed from: c */
        public final /* synthetic */ Context f77450c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context, LifecycleOwner owner, InterfaceC22118e callback, final Context val$appContext) {
            super(context, owner, callback);
            this.f77450c = val$appContext;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            DataParser.parseResultStatus(this.f77450c, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$g0 */
    public interface g0 {
        /* renamed from: a */
        void mo26204a(List<Resource> courseList);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$h */
    public class h implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ j0 f77452a;

        /* renamed from: b */
        public final /* synthetic */ Resource f77453b;

        public h(final j0 val$listener, final Resource val$folder) {
            this.f77452a = val$listener;
            this.f77453b = val$folder;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                j0 j0Var = this.f77452a;
                if (j0Var != null) {
                    j0Var.mo45382a(this.f77453b, resultM160413a);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$h0 */
    public interface h0 {
        /* renamed from: a */
        void mo45378a(boolean isOpen);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$i */
    public class i implements InterfaceC22118e {

        /* renamed from: a */
        public final /* synthetic */ Context f77455a;

        /* renamed from: b */
        public final /* synthetic */ LifecycleOwner f77456b;

        /* renamed from: c */
        public final /* synthetic */ Resource f77457c;

        /* renamed from: d */
        public final /* synthetic */ List f77458d;

        /* renamed from: e */
        public final /* synthetic */ j0 f77459e;

        public i(final Context val$context, final LifecycleOwner val$owner, final Resource val$folder, final List val$courseList, final j0 val$listener) {
            this.f77455a = val$context;
            this.f77456b = val$owner;
            this.f77457c = val$folder;
            this.f77458d = val$courseList;
            this.f77459e = val$listener;
        }

        @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
        /* renamed from: a */
        public void mo25642a() {
            C21097f.this.m83273M(this.f77455a, this.f77456b, this.f77457c, this.f77458d, this.f77459e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$i0 */
    public interface i0 {
        /* renamed from: a */
        void mo45379a(List<Resource> courseList, String message, Result result);

        /* renamed from: b */
        void mo45380b(String message);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$j */
    public class j extends AbstractC22114a<Result> {

        /* renamed from: c */
        public final /* synthetic */ Context f77461c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context, LifecycleOwner owner, InterfaceC22118e callback, final Context val$appContext) {
            super(context, owner, callback);
            this.f77461c = val$appContext;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            DataParser.parseResultStatus(this.f77461c, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$j0 */
    public interface j0 {
        /* renamed from: a */
        void mo45382a(Resource item, Result result);

        /* renamed from: b */
        void mo45383b(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$k */
    public class k implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ g0 f77463a;

        public k(final g0 val$listener) {
            this.f77463a = val$listener;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            this.f77463a.onStart();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$l */
    public class l implements InterfaceC40499d<List<Resource>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.f$l$a */
        public class a implements InterfaceC33958d {

            /* renamed from: a */
            public final /* synthetic */ g0 f77466a;

            /* renamed from: b */
            public final /* synthetic */ List f77467b;

            public a(final g0 val$listener, final List val$list) {
                this.f77466a = val$listener;
                this.f77467b = val$list;
            }

            @Override // ie.InterfaceC33958d
            public void run() throws Throwable {
                if (this.f77466a != null) {
                    ArrayList arrayList = new ArrayList();
                    C21097f.this.m83294q(arrayList, this.f77467b);
                    this.f77466a.mo26204a(arrayList);
                }
            }
        }

        public l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Resource> list) {
            Iterator it = C21097f.this.f77404a.iterator();
            while (it.hasNext()) {
                C33968n.m137221b(new a((g0) it.next(), list));
            }
            C21097f.this.f77412i = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$m */
    public class m implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Result f77469a;

        /* renamed from: b */
        public final /* synthetic */ Context f77470b;

        /* renamed from: c */
        public final /* synthetic */ j0 f77471c;

        public m(final Result val$result, final Context val$appContext, final j0 val$listener) {
            this.f77469a = val$result;
            this.f77470b = val$appContext;
            this.f77471c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                String strM160413a = response.m160413a();
                if (!C26117w.m106865q(strM160413a)) {
                    this.f77469a.setRawData(strM160413a);
                    DataParser.parseResultStatus(this.f77470b, this.f77469a);
                }
                j0 j0Var = this.f77471c;
                if (j0Var != null) {
                    j0Var.mo45382a(null, this.f77469a);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$n */
    public class n implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Result f77473a;

        /* renamed from: b */
        public final /* synthetic */ Context f77474b;

        /* renamed from: c */
        public final /* synthetic */ j0 f77475c;

        public n(final Result val$result, final Context val$appContext, final j0 val$listener) {
            this.f77473a = val$result;
            this.f77474b = val$appContext;
            this.f77475c = val$listener;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                String strM160413a = response.m160413a();
                if (!C26117w.m106865q(strM160413a)) {
                    this.f77473a.setRawData(strM160413a);
                    DataParser.parseResultStatus(this.f77474b, this.f77473a);
                }
                j0 j0Var = this.f77475c;
                if (j0Var != null) {
                    j0Var.mo45382a(null, this.f77473a);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.f$o */
    public class o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ LifecycleOwner val$owner;

        public o(final Context val$appContext, final LifecycleOwner val$owner) {
            this.val$appContext = val$appContext;
            this.val$owner = val$owner;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (C37768e.m155323q(this.val$appContext).m155331n(AccountManager.m97946E().m97969F().getUid()).isEmpty()) {
                    C21097f.m83252H().m83271K(this.val$appContext, this.val$owner);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$p */
    public class p implements InterfaceC39432g<List<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f77477a;

        public p(final MediatorLiveData val$liveData) {
            this.f77477a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<Resource> data) throws Exception {
            if (data != null) {
                this.f77477a.postValue(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$q */
    public class q implements InterfaceC34336c0<List<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ Context f77479a;

        public q(final Context val$context) {
            this.f77479a = val$context;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<Resource>> emitter) throws Exception {
            ArrayList<Resource> arrayList = new ArrayList();
            arrayList.addAll(C37768e.m155323q(this.f77479a.getApplicationContext()).m155331n(AccountManager.m97946E().m97969F().getUid()));
            ArrayList arrayList2 = new ArrayList();
            for (Resource resource : arrayList) {
                if (resource.getKey().contains("tea_")) {
                    arrayList2.add(resource);
                }
            }
            emitter.onNext(arrayList2);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$r */
    public class r implements Observer<List<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f77481a;

        public r(final MediatorLiveData val$liveData) {
            this.f77481a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Resource> resources) {
            C21097f.this.f77407d.removeSource(this.f77481a);
            C21097f.this.f77407d.postValue(resources);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$s */
    public class s implements InterfaceC39432g<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f77483a;

        public s(final MediatorLiveData val$liveData) {
            this.f77483a = val$liveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(List<String> data) throws Exception {
            if (data != null) {
                this.f77483a.postValue(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$t */
    public class t implements InterfaceC34336c0<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ Context f77485a;

        public t(final Context val$context) {
            this.f77485a = val$context;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<List<String>> emitter) throws Exception {
            emitter.onNext(C37768e.m155323q(this.f77485a.getApplicationContext()).m155329l());
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$u */
    public class u implements Observer<List<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f77487a;

        public u(final MediatorLiveData val$liveData) {
            this.f77487a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<String> resources) {
            C21097f.this.f77408e.removeSource(this.f77487a);
            C21097f.this.f77408e.postValue(resources);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.f$v */
    public class v implements InterfaceC40498c<List<Resource>> {

        /* renamed from: a */
        public final /* synthetic */ Context f77489a;

        public v(final Context val$appContext) {
            this.f77489a = val$appContext;
        }

        /* renamed from: a */
        public List<Resource> m83313a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                List<Resource> listM155331n = C37768e.m155323q(this.f77489a).m155331n(AccountManager.m97946E().m97969F().getUid());
                C21093d.m83207h().m83224v(listM155331n);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return listM155331n;
            } catch (Exception e11) {
                e11.printStackTrace();
                C21097f.this.f77412i = false;
                ArrayList arrayList = new ArrayList();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Resource> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM83313a = m83313a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM83313a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$w */
    public class w implements InterfaceC39534f<Boolean> {
        public w() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Boolean> call, C39533e0<Boolean> response) {
            boolean zBooleanValue;
            if (response.m160417g()) {
                for (h0 h0Var : C21097f.this.f77406c) {
                    if (h0Var != null) {
                        Boolean boolM160413a = response.m160413a();
                        if (boolM160413a != null) {
                            zBooleanValue = boolM160413a.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        h0Var.mo45378a(zBooleanValue);
                    }
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Boolean> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$x */
    public class x extends AbstractC33340c<Boolean> {
        public x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean mo879a(ResponseBody responseBody) throws IOException {
            try {
                String strString = responseBody.string();
                if (!C26117w.m106865q(strString)) {
                    return Boolean.valueOf(new JSONObject(strString).optBoolean("haveElectiveCourse"));
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$y */
    public class y implements InterfaceC39534f<Result> {

        /* renamed from: a */
        public final /* synthetic */ Context f77493a;

        public y(final Context val$appContext) {
            this.f77493a = val$appContext;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<Result> call, C39533e0<Result> response) {
            if (response.m160417g()) {
                Result resultM160413a = response.m160413a();
                ArrayList arrayList = new ArrayList();
                if (resultM160413a != null && resultM160413a.getStatus() == 1) {
                    arrayList.addAll((Collection) resultM160413a.getData());
                    C21093d.m83207h().m83224v(arrayList);
                }
                for (i0 i0Var : C21097f.this.f77405b) {
                    if (i0Var != null && resultM160413a != null) {
                        if (resultM160413a.getStatus() == 1) {
                            ArrayList arrayList2 = new ArrayList();
                            C21097f.this.m83294q(arrayList2, arrayList);
                            arrayList2.addAll(arrayList);
                            i0Var.mo45379a(arrayList2, resultM160413a.getMessage(), resultM160413a);
                        } else {
                            i0Var.mo45380b(resultM160413a.getMessage());
                        }
                    }
                }
                EventBus.getDefault().post(new C32562m(null));
                C21226j.m83806b().m83808c();
                return;
            }
            try {
                for (i0 i0Var2 : C21097f.this.f77405b) {
                    if (i0Var2 != null) {
                        i0Var2.mo45380b(response.m160415e().string());
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C21226j.m83806b().m83808c();
            C21093d.m83207h().m83214k(this.f77493a);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<Result> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.f$z */
    public class z extends AbstractC22114a<Result> {

        /* renamed from: c */
        public final /* synthetic */ Context f77495c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify, final Context val$appContext) {
            super(context, owner, callback, verify);
            this.f77495c = val$appContext;
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            return C21097f.this.m83275O(this.f77495c, AccountManager.m97946E().m97969F(), json);
        }
    }

    /* renamed from: s */
    public void m83296s() {
        this.f77414k = null;
    }

    /* renamed from: H */
    public static C21097f m83252H() {
        if (f77403n == null) {
            synchronized (C21097f.class) {
                try {
                    if (f77403n == null) {
                        f77403n = new C21097f();
                    }
                } finally {
                }
            }
        }
        return f77403n;
    }

    /* renamed from: A */
    public Resource m83263A(String cataId, String key) {
        for (Resource resource : this.f77411h.getSubResource()) {
            if (Objects.equals(key, resource.getKey())) {
                return resource;
            }
        }
        return null;
    }

    /* renamed from: C */
    public List<Resource> m83264C() {
        return this.f77410g;
    }

    /* renamed from: D */
    public final int m83265D(Context context, String uid) {
        return context.getSharedPreferences(f77401l + uid, 0).getInt(f77402m, -1);
    }

    /* renamed from: E */
    public c0 m83266E() {
        return this.f77414k;
    }

    /* renamed from: F */
    public Resource m83267F() {
        return this.f77411h;
    }

    /* renamed from: G */
    public MediatorLiveData<List<Resource>> m83268G(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new q(context)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new p(mediatorLiveData));
        this.f77407d.addSource(mediatorLiveData, new r(mediatorLiveData));
        return this.f77407d;
    }

    /* renamed from: I */
    public void m83269I(Context context) {
        if (context == null || AccountManager.m97946E().m98012c0() || this.f77412i) {
            return;
        }
        this.f77412i = true;
        for (g0 g0Var : this.f77404a) {
            if (g0Var != null) {
                C33968n.m137221b(new k(g0Var));
            }
        }
        C40496a.m164886b().mo31222a(new v(context.getApplicationContext())).mo31205b(new l());
    }

    /* renamed from: K */
    public void m83271K(Context context, final LifecycleOwner owner) {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        for (i0 i0Var : this.f77405b) {
            if (i0Var != null) {
                i0Var.onStart();
            }
        }
        int iM83265D = m83265D(applicationContext, AccountManager.m97946E().m97969F().getUid());
        ((InterfaceC37478d) new C33346i().m135176k(new z(context, owner, new InterfaceC22118e() { // from class: com.chaoxing.mobile.resource.e
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f77396a.m83271K(applicationContext, owner);
            }
        }, true, applicationContext)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154200z(C21883s.m87176na(iM83265D != -1 ? iM83265D + "" : "")).mo160392i(new y(applicationContext));
    }

    /* renamed from: L */
    public void m83272L(Context context, LifecycleOwner owner) {
        if (context == null) {
            return;
        }
        new Thread(new o(context.getApplicationContext(), owner)).start();
    }

    /* renamed from: M */
    public void m83273M(Context context, LifecycleOwner owner, final Resource folder, List<Resource> courseList, final j0 listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<Resource> it = courseList.iterator();
            while (it.hasNext()) {
                Object contents = it.next().getContents();
                JSONObject jSONObject = new JSONObject();
                if (contents instanceof Clazz) {
                    jSONObject.put("type", 1);
                    Clazz clazz = (Clazz) contents;
                    jSONObject.put("courseId", clazz.course.f23564id);
                    jSONObject.put("classId", clazz.f23564id);
                    jSONObject.put("cpi", clazz.cpi);
                    jSONArray.put(jSONObject);
                } else if (contents instanceof Course) {
                    jSONObject.put("type", 0);
                    Course course = (Course) contents;
                    jSONObject.put("courseId", course.f23564id);
                    jSONObject.put("classId", 0);
                    jSONObject.put("cpi", course.cpi);
                    jSONArray.put(jSONObject);
                }
            }
            if (listener != null) {
                listener.mo45383b(folder);
            }
            HashMap map = new HashMap();
            map.put("catalogId", C21081a0.m83141a(folder).getCfid() + "");
            map.put("myCourseIds", jSONArray.toString() + "");
            ((InterfaceC37478d) new C33346i().m135176k(new j(context, owner, new i(context, owner, folder, courseList, listener), applicationContext)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154071F0(map).mo160392i(new h(listener, folder));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: N */
    public void m83274N(Resource folder, Resource item) {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45390d(folder, item);
            }
        }
    }

    /* renamed from: O */
    public final Result m83275O(Context context, Account user, String rawData) {
        Result result = new Result();
        result.setStatus(0);
        result.setRawData(rawData);
        try {
            JSONObject jSONObject = new JSONObject(rawData);
            if (jSONObject.has("error")) {
                return result;
            }
            if (jSONObject.optInt("result", -1) != 1) {
                result.setStatus(0);
                result.setMessage(jSONObject.optString("errorMsg"));
                return result;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    Resource resourceM83997d = C21267t.m83997d(jSONArrayOptJSONArray.optJSONObject(i11));
                    resourceM83997d.setOwner(user.getUid());
                    arrayList.add(resourceM83997d);
                }
            }
            C37764a c37764a = new C37764a(context);
            List<HomeResource> listM155307m = c37764a.m155307m(user.getUid());
            for (HomeResource homeResource : listM155307m) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c37764a.m155304j(homeResource.getUserId(), homeResource.getCataid(), homeResource.getKey());
                        break;
                    }
                    Resource resource = (Resource) it.next();
                    if (C26117w.m106852d(homeResource.getCataid(), resource.getCataid()) && C26117w.m106852d(homeResource.getKey(), resource.getKey())) {
                        homeResource.setResourceJson(C41243d.m166798a().m107913D(resource));
                        break;
                    }
                }
            }
            c37764a.m155308n(user.getUid(), listM155307m);
            C37768e c37768e = new C37768e(context);
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                Resource resource2 = (Resource) arrayList.get(i12);
                if (resource2.getTopsign() == 1) {
                    resource2.setOrder(i12);
                } else {
                    resource2.setOrder(0);
                }
            }
            c37768e.m155337u(user.getUid(), arrayList);
            C8698c2.m32992l(context).m32996e();
            List<Resource> listM155331n = c37768e.m155331n(user.getUid());
            arrayList.clear();
            arrayList.addAll(listM155331n);
            result.setStatus(1);
            result.setMessage(jSONObject.optString("msg"));
            result.setData(arrayList);
            m83285Y(context, user.getUid(), jSONObject.optInt(f77402m));
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(context, e11));
            return result;
        }
    }

    /* renamed from: P */
    public void m83276P(g0 listener) {
        this.f77404a.remove(listener);
    }

    /* renamed from: Q */
    public void m83277Q(h0 listener) {
        this.f77406c.remove(listener);
    }

    /* renamed from: R */
    public void m83278R(i0 listener) {
        this.f77405b.remove(listener);
    }

    /* renamed from: S */
    public void m83279S(d0 listener) {
        this.f77413j.remove(listener);
    }

    /* renamed from: T */
    public final void m83280T(Resource item, j0 listener, Context appContext, LifecycleOwner owner, int type, String courseId, String cpi) {
        if (listener != null) {
            listener.mo45383b(item);
        }
        ((InterfaceC37478d) new C33346i().m135176k(new a(appContext, owner, new b0(item, listener, appContext, owner, type, courseId, cpi))).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154140f(courseId, cpi, AccountManager.m97946E().m97969F().getPuid(), 1, cpi).mo160392i(new a0(new Result(), listener, item));
    }

    /* renamed from: U */
    public void m83281U(final h0 listener) {
        this.f77406c.add(listener);
        m83270J();
    }

    /* renamed from: V */
    public void m83282V(c0 moveCallback) {
        this.f77414k = moveCallback;
    }

    /* renamed from: W */
    public void m83283W(g0 onLoadCourseListener) {
        this.f77404a.add(onLoadCourseListener);
    }

    /* renamed from: X */
    public void m83284X(i0 onLoadCourseListener) {
        this.f77405b.add(onLoadCourseListener);
    }

    /* renamed from: Y */
    public final void m83285Y(Context context, String uid, int mCode) {
        context.getSharedPreferences(f77401l + uid, 0).edit().putInt(f77402m, mCode).commit();
    }

    /* renamed from: Z */
    public void m83286Z(Context context, Resource folder, List<Resource> courseList, final j0 listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<Resource> it = courseList.iterator();
            while (it.hasNext()) {
                Object contents = it.next().getContents();
                JSONObject jSONObject = new JSONObject();
                if (contents instanceof Clazz) {
                    jSONObject.put("type", 1);
                    Clazz clazz = (Clazz) contents;
                    String str = clazz.cpi;
                    jSONObject.put("courseId", clazz.course.f23564id);
                    jSONObject.put("classId", clazz.f23564id);
                    jSONObject.put("cpi", str);
                    jSONArray.put(jSONObject);
                } else if (contents instanceof Course) {
                    jSONObject.put("type", 0);
                    Course course = (Course) contents;
                    String str2 = course.cpi;
                    jSONObject.put("courseId", course.f23564id);
                    jSONObject.put("classId", 0);
                    jSONObject.put("cpi", str2);
                    jSONArray.put(jSONObject);
                }
            }
            if (listener != null) {
                listener.mo45383b(null);
            }
            HashMap map = new HashMap();
            map.put("catalogId", C21081a0.m83141a(folder).getCfid() + "");
            map.put("myCourseIds", jSONArray.toString() + "");
            ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154169o1(map).mo160392i(new n(new Result(), applicationContext, listener));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a0 */
    public void m83287a0() {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45389c();
            }
        }
    }

    /* renamed from: k */
    public void m83288k(d0 listener) {
        this.f77413j.add(listener);
    }

    /* renamed from: l */
    public MediatorLiveData<List<String>> m83289l(Context context) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new t(context)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new s(mediatorLiveData));
        this.f77408e.addSource(mediatorLiveData, new u(mediatorLiveData));
        return this.f77408e;
    }

    /* renamed from: m */
    public void m83290m(List<Resource> movedList) {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45391e(movedList);
            }
        }
    }

    /* renamed from: n */
    public void m83291n(Resource folder, List<Resource> movedList) {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45392f(folder, movedList);
            }
        }
    }

    /* renamed from: o */
    public void m83292o(Resource folder, List<Resource> movedList) {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45387a(folder, movedList);
            }
        }
    }

    /* renamed from: p */
    public final void m83293p(Resource parent, List<Resource> courseList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : courseList) {
            if (resource.getCfid() == C21081a0.m83141a(parent).getCfid()) {
                resource.setParent(parent);
                arrayList.add(resource);
            }
        }
        parent.setSubResource(arrayList);
        courseList.removeAll(arrayList);
        for (Resource resource2 : arrayList) {
            if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                m83293p(resource2, courseList);
            }
        }
    }

    /* renamed from: q */
    public final void m83294q(List<Resource> data, List<Resource> list) {
        this.f77409f.clear();
        this.f77409f.addAll(list);
        this.f77410g.clear();
        this.f77410g.addAll(list);
        if (this.f77411h == null) {
            this.f77411h = m83297t();
        }
        m83293p(this.f77411h, this.f77409f);
        C21093d.m83208u(this.f77411h);
        data.addAll(this.f77409f);
    }

    /* renamed from: t */
    public Resource m83297t() {
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setCfid(-2L);
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setCfid(-1L);
        folderInfo.setFolderName(C6759c.m24571b(C8207R.string.note_root));
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: u */
    public void m83298u(ChatCourseInfo chatCourseInfo, e0 e0Var, Context context, LifecycleOwner lifecycleOwner) {
        if (chatCourseInfo == null) {
            return;
        }
        String strM86957Z0 = C21883s.m86957Z0(chatCourseInfo.getCourseid(), chatCourseInfo.getClassid(), 0L, !chatCourseInfo.isTeacher() ? 1 : 0, "");
        if (e0Var != null) {
            e0Var.onStart();
        }
        ((InterfaceC37478d) new C33346i().m135176k(new g(context, lifecycleOwner, new f(chatCourseInfo, e0Var, context, lifecycleOwner), context)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154129b0(strM86957Z0).mo160392i(new e(e0Var));
    }

    /* renamed from: v */
    public void m83299v(Resource item, j0 listener, Context appContext, LifecycleOwner owner, int type, String courseId, String classId, String cpi, long folderId) {
        String strM86957Z0 = C21883s.m86957Z0(courseId, classId, folderId, type, cpi);
        if (listener != null) {
            listener.mo45383b(item);
        }
        ((InterfaceC37478d) new C33346i().m135176k(new d(appContext, owner, new c(item, listener, appContext, owner, type, courseId, classId, cpi, folderId), appContext)).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154129b0(strM86957Z0).mo160392i(new b(listener, item));
    }

    /* renamed from: w */
    public void m83300w(Context context, List<Resource> courseList, final j0 listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<Resource> it = courseList.iterator();
            while (it.hasNext()) {
                Object contents = it.next().getContents();
                JSONObject jSONObject = new JSONObject();
                if (contents instanceof Clazz) {
                    jSONObject.put("type", 1);
                    Clazz clazz = (Clazz) contents;
                    jSONObject.put("courseId", clazz.course.f23564id);
                    jSONObject.put("classId", clazz.f23564id);
                    jSONObject.put("cpi", clazz.cpi);
                    jSONArray.put(jSONObject);
                } else if (contents instanceof Course) {
                    jSONObject.put("type", 0);
                    Course course = (Course) contents;
                    jSONObject.put("courseId", course.f23564id);
                    jSONObject.put("classId", 0);
                    jSONObject.put("cpi", course.cpi);
                    jSONArray.put(jSONObject);
                }
            }
            new MultipartEntity().addPart("myCourseIds", new StringBody(jSONArray.toString(), Charset.forName("UTF-8")));
            if (listener != null) {
                listener.mo45383b(null);
            }
            HashMap map = new HashMap();
            map.put("myCourseIds", jSONArray.toString() + "");
            ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154136d1(map).mo160392i(new m(new Result(), applicationContext, listener));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y */
    public void m83302y(Resource item) {
        for (d0 d0Var : this.f77413j) {
            if (d0Var != null) {
                d0Var.mo45388b(item);
            }
        }
    }

    /* renamed from: z */
    public Resource m83303z(Resource root, String cataId, String key) {
        if (this.f77411h == null) {
            return null;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this.f77411h);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (C26117w.m106852d(resource.getCataid(), cataId) && C26117w.m106852d(resource.getKey(), key)) {
                return resource;
            }
            if (resource.getSubResource() != null) {
                for (Resource resource2 : resource.getSubResource()) {
                    if (C26117w.m106852d(resource2.getCataid(), cataId) && C26117w.m106852d(resource2.getKey(), key)) {
                        return resource2;
                    }
                    if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        arrayDeque.add(resource2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: B */
    public static Resource m83251B(Resource item) {
        if (item.getParent() == null) {
            return item;
        }
        return m83251B(item.getParent());
    }

    /* renamed from: J */
    public final void m83270J() {
        ((InterfaceC37478d) new C33346i().m135176k(new x()).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154142f1(C21883s.m87024d8()).mo160392i(new w());
    }

    /* renamed from: r */
    public List<String> m83295r(Context context) {
        return C37768e.m155323q(context.getApplicationContext()).m155329l();
    }

    /* renamed from: x */
    public void m83301x(Context context, LifecycleOwner owner, final Resource item, final j0 listener) {
        if (!AccountManager.m97946E().m98012c0()) {
            Context applicationContext = context.getApplicationContext();
            Object objM82675A = ResourceClassBridge.m82675A(item);
            if (objM82675A instanceof Clazz) {
                Clazz clazz = (Clazz) objM82675A;
                m83299v(item, listener, applicationContext, owner, 1, clazz.course.f23564id, clazz.f23564id, clazz.cpi, 0L);
                return;
            }
            if (objM82675A instanceof Course) {
                Course course = (Course) objM82675A;
                String str = course.f23564id;
                String str2 = course.cpi;
                if (course.roletype != 0) {
                    m83299v(item, listener, applicationContext, owner, 0, str, null, str2, 0L);
                    return;
                } else {
                    m83280T(item, listener, applicationContext, owner, 0, str, str2);
                    return;
                }
            }
            if (objM82675A instanceof FolderInfo) {
                FolderInfo folderInfo = (FolderInfo) objM82675A;
                m83299v(item, listener, applicationContext, owner, 2, null, null, folderInfo.getCpi(), folderInfo.getCfid());
            }
        }
    }
}
