package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import bi.C2977b;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.persistence.C21246l;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import ml.C37769f;
import okhttp3.MultipartBody;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SubjectFolderCreateViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<SubjectResponse> f79659a;

    /* renamed from: b */
    public C21246l f79660b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.viewmodel.SubjectFolderCreateViewModel$a */
    public class C21588a implements Observer<C32518b<SubjectResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f79661a;

        /* renamed from: b */
        public final /* synthetic */ Context f79662b;

        public C21588a(final LiveData val$liveData, final Context val$context) {
            this.f79661a = val$liveData;
            this.f79662b = val$context;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse> response) {
            if (response.m132375f()) {
                return;
            }
            SubjectFolderCreateViewModel.this.f79659a.removeSource(this.f79661a);
            SubjectResponse subjectResponse = response.f125855c;
            if (subjectResponse != null) {
                SubjectFolderCreateViewModel.this.m85334c(this.f79662b, subjectResponse);
            } else {
                SubjectFolderCreateViewModel.this.f79659a.setValue(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.viewmodel.SubjectFolderCreateViewModel$b */
    public class C21589b implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ SubjectResponse f79664a;

        public C21589b(final SubjectResponse val$data) {
            this.f79664a = val$data;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            SubjectFolderCreateViewModel.this.f79659a.setValue(this.f79664a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            SubjectFolderCreateViewModel.this.f79659a.setValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.viewmodel.SubjectFolderCreateViewModel$c */
    public class C21590c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f79666a;

        /* renamed from: b */
        public final /* synthetic */ Context f79667b;

        public C21590c(final String val$dataJson, final Context val$context) {
            this.f79666a = val$dataJson;
            this.f79667b = val$context;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Resource resource = (Resource) C2977b.m4394a(this.f79666a, Resource.class);
                resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                C37769f c37769fM155342o = C37769f.m155342o(this.f79667b);
                Resource resourceM155350m = c37769fM155342o.m155350m(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey());
                if (resourceM155350m != null) {
                    resource.setOrder(resourceM155350m.getOrder());
                    c37769fM155342o.m155354s(resource);
                } else {
                    resource.setOrder(c37769fM155342o.m155352p());
                    c37769fM155342o.m155344g(resource);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: d */
    public void m85335d(Context context, MultipartBody params) {
        LiveData<C32518b<SubjectResponse>> liveDataM83907d = this.f79660b.m83907d(params);
        this.f79659a.addSource(liveDataM83907d, new C21588a(liveDataM83907d, context));
    }

    /* renamed from: e */
    public MediatorLiveData<SubjectResponse> m85336e() {
        return this.f79659a;
    }

    public SubjectFolderCreateViewModel(@NonNull Application application) {
        super(application);
        this.f79659a = new MediatorLiveData<>();
        this.f79660b = new C21246l();
    }

    /* renamed from: c */
    public final void m85334c(Context context, SubjectResponse data) {
        String infor = data.getInfor();
        if (data.getResult() != 0 && !C33960f.m137127c(infor)) {
            C40496a.m164887c().mo31222a(new C21590c(infor, context)).mo31205b(new C21589b(data));
        } else {
            this.f79659a.setValue(data);
        }
    }
}
