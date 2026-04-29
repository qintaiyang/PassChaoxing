package com.chaoxing.mobile.clouddisk.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCommonListResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import nf.C37947d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudRecycleBinViewModel extends AndroidViewModel {

    /* renamed from: l */
    public static int f36583l = 100;

    /* renamed from: a */
    public final MediatorLiveData<List<CloudDiskFile1>> f36584a;

    /* renamed from: b */
    public final MediatorLiveData<Boolean> f36585b;

    /* renamed from: c */
    public final MediatorLiveData<Boolean> f36586c;

    /* renamed from: d */
    public final MediatorLiveData<CloudBaseResponse> f36587d;

    /* renamed from: e */
    public final MediatorLiveData<CloudBaseResponse> f36588e;

    /* renamed from: f */
    public final List<CloudDiskFile1> f36589f;

    /* renamed from: g */
    public final List<CloudDiskFile1> f36590g;

    /* renamed from: h */
    public final List<CloudDiskFile1> f36591h;

    /* renamed from: i */
    public C37947d f36592i;

    /* renamed from: j */
    public MirrorConfig f36593j;

    /* renamed from: k */
    public int f36594k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$a */
    public class C10841a implements Observer<C32518b<CloudCommonListResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36595a;

        public C10841a(final LiveData val$liveData) {
            this.f36595a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCommonListResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                MediatorLiveData mediatorLiveData = CloudRecycleBinViewModel.this.f36585b;
                Boolean bool = Boolean.FALSE;
                mediatorLiveData.postValue(bool);
                if (CloudRecycleBinViewModel.this.f36594k == 1) {
                    CloudRecycleBinViewModel.this.f36589f.clear();
                }
                CloudCommonListResponse cloudCommonListResponse = apiResponse.f125855c;
                if (cloudCommonListResponse != null && cloudCommonListResponse.getResult() && apiResponse.f125855c.getData() != null) {
                    CloudRecycleBinViewModel.this.f36589f.addAll(apiResponse.f125855c.getData());
                    if (apiResponse.f125855c.getData().size() < CloudRecycleBinViewModel.f36583l) {
                        CloudRecycleBinViewModel.this.f36586c.postValue(bool);
                    } else {
                        CloudRecycleBinViewModel.this.f36586c.postValue(Boolean.TRUE);
                        CloudRecycleBinViewModel.m41300c(CloudRecycleBinViewModel.this);
                    }
                    CloudRecycleBinViewModel.this.f36584a.removeSource(this.f36595a);
                    CloudRecycleBinViewModel.this.f36584a.postValue(apiResponse.f125855c.getData());
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$b */
    public class C10842b implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36597a;

        public C10842b(final LiveData val$liveData) {
            this.f36597a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
                CloudRecycleBinViewModel.this.f36587d.removeSource(this.f36597a);
                CloudRecycleBinViewModel.this.f36587d.postValue(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$c */
    public class C10843c implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36599a;

        public C10843c(final LiveData val$liveData) {
            this.f36599a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
                CloudRecycleBinViewModel.this.f36587d.removeSource(this.f36599a);
                CloudRecycleBinViewModel.this.f36587d.postValue(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$d */
    public class C10844d implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36601a;

        public C10844d(final LiveData val$liveData) {
            this.f36601a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
                CloudRecycleBinViewModel.this.f36588e.removeSource(this.f36601a);
                CloudRecycleBinViewModel.this.f36588e.postValue(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$e */
    public class C10845e implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36603a;

        public C10845e(final LiveData val$liveData) {
            this.f36603a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
                CloudRecycleBinViewModel.this.f36587d.removeSource(this.f36603a);
                CloudRecycleBinViewModel.this.f36587d.postValue(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.viewmodel.CloudRecycleBinViewModel$f */
    public class C10846f implements Observer<C32518b<CloudBaseResponse>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f36605a;

        public C10846f(final LiveData val$liveData) {
            this.f36605a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.TRUE);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
                CloudRecycleBinViewModel.this.f36588e.removeSource(this.f36605a);
                CloudRecycleBinViewModel.this.f36588e.postValue(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudRecycleBinViewModel.this.f36585b.postValue(Boolean.FALSE);
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m41300c(CloudRecycleBinViewModel cloudRecycleBinViewModel) {
        int i11 = cloudRecycleBinViewModel.f36594k;
        cloudRecycleBinViewModel.f36594k = i11 + 1;
        return i11;
    }

    /* renamed from: v */
    private String m41307v(List<CloudDiskFile1> list) {
        String str = "";
        for (int i11 = 0; i11 < list.size(); i11++) {
            CloudDiskFile1 cloudDiskFile1 = list.get(i11);
            str = i11 == list.size() - 1 ? str + cloudDiskFile1.getResid() : str + cloudDiskFile1.getResid() + ",";
        }
        return str;
    }

    /* renamed from: A */
    public void m41308A(MirrorConfig mirror) {
        this.f36593j = mirror;
    }

    /* renamed from: j */
    public void m41309j() {
        LiveData<C32518b<CloudBaseResponse>> liveDataM156296b = this.f36592i.m156296b(this.f36593j, m41307v(this.f36590g));
        this.f36588e.addSource(liveDataM156296b, new C10846f(liveDataM156296b));
    }

    /* renamed from: k */
    public void m41310k() {
        LiveData<C32518b<CloudBaseResponse>> liveDataM156298d = this.f36592i.m156298d(this.f36593j, m41307v(this.f36590g));
        this.f36588e.addSource(liveDataM156298d, new C10844d(liveDataM156298d));
    }

    /* renamed from: l */
    public void m41311l() {
        LiveData<C32518b<CloudBaseResponse>> liveDataM156295a = this.f36592i.m156295a(this.f36593j, m41307v(this.f36589f));
        this.f36587d.addSource(liveDataM156295a, new C10842b(liveDataM156295a));
    }

    /* renamed from: m */
    public void m41312m(CloudDiskFile1 file1) {
        LiveData<C32518b<CloudBaseResponse>> liveDataM156296b = this.f36592i.m156296b(this.f36593j, file1.getResid());
        this.f36587d.addSource(liveDataM156296b, new C10845e(liveDataM156296b));
    }

    /* renamed from: n */
    public MediatorLiveData<CloudBaseResponse> m41313n() {
        return this.f36588e;
    }

    /* renamed from: o */
    public List<CloudDiskFile1> m41314o() {
        return this.f36590g;
    }

    /* renamed from: p */
    public List<CloudDiskFile1> m41315p() {
        return this.f36589f;
    }

    /* renamed from: q */
    public List<CloudDiskFile1> m41316q() {
        return this.f36591h;
    }

    /* renamed from: r */
    public void m41317r(boolean refresh) {
        LiveData<C32518b<CloudCommonListResponse>> liveDataM156297c = this.f36592i.m156297c(this.f36594k, f36583l, this.f36593j);
        this.f36584a.addSource(liveDataM156297c, new C10841a(liveDataM156297c));
    }

    /* renamed from: s */
    public LiveData<List<CloudDiskFile1>> m41318s() {
        return this.f36584a;
    }

    /* renamed from: t */
    public MediatorLiveData<Boolean> m41319t() {
        return this.f36586c;
    }

    /* renamed from: u */
    public MediatorLiveData<Boolean> m41320u() {
        return this.f36585b;
    }

    /* renamed from: w */
    public MediatorLiveData<CloudBaseResponse> m41321w() {
        return this.f36587d;
    }

    /* renamed from: x */
    public boolean m41322x() {
        return this.f36590g.size() > 0 && this.f36590g.size() == this.f36589f.size();
    }

    /* renamed from: y */
    public void m41323y(boolean selected, CloudDiskFile1 cloudDiskFile) {
        if (selected) {
            this.f36590g.add(cloudDiskFile);
        } else {
            this.f36590g.remove(cloudDiskFile);
        }
    }

    /* renamed from: z */
    public void m41324z(CloudDiskFile1 file1) {
        LiveData<C32518b<CloudBaseResponse>> liveDataM156298d = this.f36592i.m156298d(this.f36593j, file1.getResid());
        this.f36587d.addSource(liveDataM156298d, new C10843c(liveDataM156298d));
    }

    public CloudRecycleBinViewModel(@NonNull Application application) {
        super(application);
        this.f36584a = new MediatorLiveData<>();
        this.f36585b = new MediatorLiveData<>();
        this.f36586c = new MediatorLiveData<>();
        this.f36587d = new MediatorLiveData<>();
        this.f36588e = new MediatorLiveData<>();
        this.f36589f = new ArrayList();
        this.f36590g = new ArrayList();
        this.f36591h = new ArrayList();
        this.f36594k = 1;
        this.f36592i = new C37947d();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
