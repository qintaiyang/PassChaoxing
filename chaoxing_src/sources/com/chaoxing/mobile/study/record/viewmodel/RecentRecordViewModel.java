package com.chaoxing.mobile.study.record.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.record.viewmodel.RecentRecordViewModel;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p748lo.C37487b0;
import p748lo.C37495f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecentRecordViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<ResourceLog>> f83777a;

    /* renamed from: b */
    public MediatorLiveData<List<ResourceLog>> f83778b;

    /* renamed from: c */
    public int f83779c;

    /* renamed from: m */
    public void m90853m(boolean isLoadCommonUse) {
        final LiveData<List<ResourceLog>> liveDataM154265I = isLoadCommonUse ? C37487b0.m154230T().m154265I(getApplication(), -1, -1) : C37487b0.m154230T().m154264H(getApplication(), -1);
        this.f83777a.addSource(liveDataM154265I, new Observer() { // from class: no.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecentRecordViewModel.m90841a(this.f140366a, liveDataM154265I, (List) obj);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m90841a(RecentRecordViewModel recentRecordViewModel, LiveData liveData, List list) {
        recentRecordViewModel.f83777a.removeSource(liveData);
        recentRecordViewModel.f83777a.setValue(list);
    }

    /* renamed from: b */
    public static /* synthetic */ void m90842b(RecentRecordViewModel recentRecordViewModel, LiveData liveData, List list) {
        recentRecordViewModel.f83778b.removeSource(liveData);
        recentRecordViewModel.f83778b.postValue(list);
    }

    /* renamed from: h */
    public ResourceLog m90848h(int position) {
        List<ResourceLog> value = this.f83778b.getValue();
        if (value == null || position < 0 || position >= value.size()) {
            return null;
        }
        return value.get(position);
    }

    /* renamed from: i */
    public LiveData<List<ResourceLog>> m90849i() {
        return this.f83778b;
    }

    /* renamed from: j */
    public LiveData<List<ResourceLog>> m90850j() {
        return this.f83777a;
    }

    /* renamed from: k */
    public int m90851k() {
        return this.f83779c;
    }

    /* renamed from: o */
    public LiveData<C32518b<Boolean>> m90855o(ResourceLog commonUseRecord) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(commonUseRecord);
        return C37495f0.m154285o().m154286A(arrayList);
    }

    public RecentRecordViewModel(@NonNull Application application) {
        super(application);
        this.f83777a = new MediatorLiveData<>();
        this.f83778b = new MediatorLiveData<>();
        this.f83779c = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 3;
    }

    /* renamed from: c */
    public LiveData<C32518b<String>> m90843c(ResourceLog record) {
        return C37495f0.m154285o().m154291f(record);
    }

    /* renamed from: d */
    public LiveData<Integer> m90844d(ResourceLog resourceLog) {
        return C37487b0.m154230T().m154258B(getApplication(), resourceLog);
    }

    /* renamed from: e */
    public LiveData<Boolean> m90845e() {
        return C37487b0.m154230T().m154270N(getApplication());
    }

    /* renamed from: f */
    public LiveData<C32518b<String>> m90846f(ResourceLog record) {
        return C37495f0.m154285o().m154296k(record);
    }

    /* renamed from: g */
    public LiveData<Boolean> m90847g(ResourceLog record) {
        return C37487b0.m154230T().m154273Q(getApplication(), record);
    }

    /* renamed from: l */
    public void m90852l() {
        final LiveData<List<ResourceLog>> liveDataM154265I = C37487b0.m154230T().m154265I(getApplication(), -1, 0);
        this.f83778b.addSource(liveDataM154265I, new Observer() { // from class: no.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecentRecordViewModel.m90842b(this.f140364a, liveDataM154265I, (List) obj);
            }
        });
    }

    /* renamed from: n */
    public LiveData<Boolean> m90854n(ResourceLog commonUseRecord) {
        return C37487b0.m154230T().m154266J(getApplication(), commonUseRecord);
    }
}
