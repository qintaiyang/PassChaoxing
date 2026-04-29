package com.chaoxing.mobile.group.viewmodel;

import ai.C0154g;
import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.mobile.group.branch.TopicList;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import de.C32518b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C0154g f56828a;

    /* renamed from: b */
    public MediatorLiveData<Result> f56829b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.viewmodel.TopicListViewModel$a */
    public class C15959a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f56830a;

        public C15959a(final LiveData val$liveData) {
            this.f56830a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c != null) {
                        TopicListViewModel.this.f56829b.removeSource(this.f56830a);
                        TopicListViewModel.this.f56829b.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.viewmodel.TopicListViewModel$b */
    public class C15960b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f56832a;

        public C15960b(final LiveData val$liveData) {
            this.f56832a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (apiResponse.f125855c != null) {
                        TopicListViewModel.this.f56829b.removeSource(this.f56832a);
                        TopicListViewModel.this.f56829b.postValue(apiResponse.f125855c);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: b */
    public LiveData<TData<String>> m61682b(String bbsid, String uuids) {
        return this.f56828a.m873a(bbsid, uuids);
    }

    /* renamed from: c */
    public MediatorLiveData<Result> m61683c() {
        return this.f56829b;
    }

    /* renamed from: d */
    public LiveData<TData<TopicList>> m61684d(String bbsid, int mContentImgMaxW, Map<String, Object> paramMap) {
        if (paramMap == null) {
            paramMap = new HashMap<>();
        }
        return this.f56828a.m874c(bbsid, mContentImgMaxW, paramMap);
    }

    /* renamed from: e */
    public LiveData<TData<String>> m61685e(String bbsid, String uuids, String folder_uuid) {
        return this.f56828a.m876e(bbsid, uuids, folder_uuid);
    }

    /* renamed from: f */
    public void m61686f(Context context, UriFile uri, String bbsid, String id2) {
        LiveData<C32518b<Result>> liveDataM877f = this.f56828a.m877f(context, uri, bbsid, id2);
        this.f56829b.addSource(liveDataM877f, new C15960b(liveDataM877f));
    }

    /* renamed from: g */
    public void m61687g(Context context, UriFile uri, HashMap<String, String> fieldsMap) {
        LiveData<C32518b<Result>> liveDataM878g = this.f56828a.m878g(context, uri, fieldsMap);
        this.f56829b.addSource(liveDataM878g, new C15959a(liveDataM878g));
    }

    public TopicListViewModel(@NonNull Application application) {
        super(application);
        this.f56829b = new MediatorLiveData<>();
        this.f56828a = C0154g.m872b();
    }
}
