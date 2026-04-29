package com.chaoxing.mobile.personalinfo.dynamic;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.personalinfo.dynamic.DynamicFragment;
import com.chaoxing.study.account.AccountManager;
import p1160zk.C41945b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C41945b f74904a;

    /* renamed from: b */
    public DynamicFragment.Params f74905b;

    /* renamed from: c */
    public MediatorLiveData<TabDataCounter> f74906c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.DynamicViewModel$a */
    public class C20305a implements Observer<TabDataCounter> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f74907a;

        public C20305a(final LiveData val$dataCounterSource) {
            this.f74907a = val$dataCounterSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TabDataCounter dataCounter) {
            DynamicViewModel.this.f74906c.removeSource(this.f74907a);
            DynamicViewModel.this.f74906c.postValue(dataCounter);
        }
    }

    /* renamed from: b */
    public void m80411b() {
        LiveData<TabDataCounter> liveDataM169834f = this.f74904a.m169834f(AccountManager.m97946E().m97969F().getPuid(), this.f74905b.puid);
        this.f74906c.addSource(liveDataM169834f, new C20305a(liveDataM169834f));
    }

    /* renamed from: c */
    public LiveData<TabDataCounter> m80412c() {
        return this.f74906c;
    }

    /* renamed from: g */
    public DynamicFragment.Params m80416g() {
        return this.f74905b;
    }

    /* renamed from: h */
    public void m80417h(DynamicFragment.Params params) {
        this.f74905b = params;
    }

    public DynamicViewModel(@NonNull Application application) {
        super(application);
        this.f74904a = new C41945b();
        this.f74906c = new MediatorLiveData<>();
    }

    /* renamed from: d */
    public String m80413d() {
        return getApplication().getString(C8207R.string.personal_info_public_note);
    }

    /* renamed from: e */
    public String m80414e() {
        return getApplication().getString(C8207R.string.personal_info_subject);
    }

    /* renamed from: f */
    public String m80415f() {
        return getApplication().getString(C8207R.string.personal_info_zhi_video);
    }
}
