package com.chaoxing.study.settings.cache;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.study.settings.cache.CacheService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CacheFileViewModel extends AndroidViewModel {

    /* renamed from: a */
    public String f94458a;

    /* renamed from: b */
    public CacheService.BinderC24858i f94459b;

    /* renamed from: c */
    public MediatorLiveData<List<CacheFile>> f94460c;

    /* renamed from: a */
    public void m101557a(CacheFile cacheFile) {
        this.f94460c.getValue().add(cacheFile);
    }

    /* renamed from: b */
    public LiveData<Long> m101558b() {
        return this.f94459b.m101629b(this.f94458a, this.f94460c.getValue());
    }

    /* renamed from: c */
    public LiveData<CacheItem> m101559c() {
        return this.f94459b.m101630c(this.f94458a);
    }

    /* renamed from: d */
    public LiveData<List<CacheFile>> m101560d() {
        return this.f94460c;
    }

    /* renamed from: e */
    public boolean m101561e(CacheFile cacheFile) {
        Iterator<CacheFile> it = this.f94460c.getValue().iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getPath(), cacheFile.getPath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m101563g() {
        this.f94460c.postValue(new ArrayList());
    }

    /* renamed from: h */
    public void m101564h(CacheFile cacheFile) {
        Iterator<CacheFile> it = this.f94460c.getValue().iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getPath(), cacheFile.getPath())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: i */
    public void m101565i(String cacheItemKey) {
        this.f94458a = cacheItemKey;
    }

    /* renamed from: j */
    public void m101566j(CacheService.BinderC24858i cacheBinder) {
        this.f94459b = cacheBinder;
    }

    public CacheFileViewModel(@NonNull Application application) {
        super(application);
        MediatorLiveData<List<CacheFile>> mediatorLiveData = new MediatorLiveData<>();
        this.f94460c = mediatorLiveData;
        mediatorLiveData.setValue(new ArrayList());
    }

    /* renamed from: f */
    public void m101562f() {
        m101563g();
        this.f94459b.m101632e();
    }
}
