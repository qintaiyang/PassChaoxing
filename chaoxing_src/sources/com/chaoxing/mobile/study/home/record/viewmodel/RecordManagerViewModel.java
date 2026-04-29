package com.chaoxing.mobile.study.home.record.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.record.RecordManagerActivity;
import com.chaoxing.mobile.study.home.record.viewmodel.RecordManagerViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import io.C34185i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p748lo.C37487b0;
import p748lo.C37495f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordManagerViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<ResourceLog>> f83639a;

    /* renamed from: b */
    public MediatorLiveData<Boolean> f83640b;

    /* renamed from: c */
    public MediatorLiveData<DataModel<List<ResourceLog>>> f83641c;

    /* renamed from: d */
    public List<String> f83642d;

    /* renamed from: e */
    public List<ResourceLog> f83643e;

    /* renamed from: f */
    public List<ResourceLog> f83644f;

    /* renamed from: g */
    public List<ResourceLog> f83645g;

    /* renamed from: h */
    public List<ResourceLog> f83646h;

    /* renamed from: i */
    public boolean f83647i;

    /* renamed from: j */
    public int f83648j;

    /* renamed from: k */
    public RecordManagerActivity.Params f83649k;

    /* renamed from: d */
    public void m90640d(ResourceLog resourceLog) {
        resourceLog.setTopSign(1);
        Iterator<ResourceLog> it = this.f83644f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResourceLog next = it.next();
            if (m90636w(next, resourceLog)) {
                resourceLog.setSynced(next.isSynced());
                it.remove();
                break;
            }
        }
        int iM90635t = 0;
        for (ResourceLog resourceLog2 : this.f83643e) {
            if (resourceLog2.getSpeTop() == 1 || resourceLog2.getTopSign() == 2) {
                iM90635t++;
            }
            if (m90636w(resourceLog2, resourceLog)) {
                return;
            }
        }
        if (this.f83649k.mode == 0 && m90658x(resourceLog)) {
            iM90635t = m90635t();
            resourceLog.setTopSign(2);
            this.f83647i = true;
        }
        this.f83643e.add(iM90635t, resourceLog);
        this.f83639a.postValue(this.f83643e);
        this.f83640b.postValue(Boolean.TRUE);
    }

    /* renamed from: h */
    public void m90644h(ResourceLog deleteLog) {
        deleteLog.setTopSign(0);
        Iterator<ResourceLog> it = this.f83643e.iterator();
        while (it.hasNext()) {
            ResourceLog next = it.next();
            if (m90636w(deleteLog, next)) {
                next.setTopSign(0);
                it.remove();
                if (this.f83649k.mode == 2) {
                    this.f83645g.remove(next);
                } else {
                    this.f83644f.add(next);
                    this.f83640b.postValue(Boolean.TRUE);
                }
                this.f83639a.postValue(this.f83643e);
                return;
            }
        }
    }

    /* renamed from: r */
    public int m90654r(ResourceLog resourceLog) {
        for (int i11 = 0; i11 < this.f83646h.size(); i11++) {
            if (m90636w(this.f83646h.get(i11), resourceLog)) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static /* synthetic */ void m90632a(RecordManagerViewModel recordManagerViewModel, LiveData liveData, DataModel dataModel) {
        recordManagerViewModel.f83641c.removeSource(liveData);
        recordManagerViewModel.f83646h.clear();
        if (dataModel != null && dataModel.getResult() == 1 && dataModel.getData() != null) {
            recordManagerViewModel.f83646h.addAll((Collection) dataModel.getData());
        }
        recordManagerViewModel.m90660z();
        recordManagerViewModel.f83641c.postValue(dataModel);
    }

    /* renamed from: b */
    public static /* synthetic */ void m90633b(RecordManagerViewModel recordManagerViewModel, LiveData liveData, List list) {
        recordManagerViewModel.f83639a.removeSource(liveData);
        recordManagerViewModel.f83643e.clear();
        recordManagerViewModel.f83644f.clear();
        recordManagerViewModel.f83645g.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ResourceLog resourceLog = (ResourceLog) it.next();
                resourceLog.setSynced(true);
                recordManagerViewModel.f83643e.add(resourceLog);
                if (resourceLog.getTopSign() == 2) {
                    recordManagerViewModel.f83645g.add(resourceLog);
                }
            }
        }
        recordManagerViewModel.f83639a.postValue(recordManagerViewModel.f83643e);
    }

    /* renamed from: t */
    private int m90635t() {
        Iterator<ResourceLog> it = this.f83643e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getSpeTop() == 1) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: B */
    public void m90638B(RecordManagerActivity.Params params) {
        this.f83649k = params;
        this.f83642d.clear();
        RecordManagerActivity.Params params2 = this.f83649k;
        if (params2 != null) {
            int i11 = params2.mode;
            if (i11 == 0) {
                this.f83642d.add(getApplication().getResources().getString(C8207R.string.string_home_add_common));
                this.f83642d.add(getApplication().getResources().getString(C8207R.string.string_home_edit_common));
            } else if (i11 == 1) {
                this.f83642d.add(getApplication().getResources().getString(C8207R.string.string_home_add_common));
            } else {
                this.f83642d.add(getApplication().getResources().getString(C8207R.string.string_home_edit_common));
            }
        }
    }

    /* renamed from: C */
    public LiveData<Boolean> m90639C(final ResourceLog record, final int topSign) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<Boolean> liveDataM154267K = C37487b0.m154230T().m154267K(getApplication(), record, topSign);
        mediatorLiveData.addSource(liveDataM154267K, new Observer() { // from class: io.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecordManagerViewModel.m90634c(this.f129577a, mediatorLiveData, liveDataM154267K, topSign, record, (Boolean) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<Boolean> m90641e() {
        ArrayList arrayList = new ArrayList();
        for (ResourceLog resourceLog : this.f83643e) {
            if (!resourceLog.isSynced() && resourceLog.getTopSign() == 1) {
                arrayList.add(resourceLog);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ResourceLog resourceLog2 : this.f83644f) {
            if (resourceLog2.isSynced() && resourceLog2.getTopSign() == 0) {
                arrayList2.add(resourceLog2);
            }
        }
        ArrayList arrayList3 = new ArrayList(this.f83643e);
        C34185i.m137392f(arrayList, arrayList2, this.f83647i ? arrayList3 : null);
        if (!this.f83647i) {
            arrayList3 = null;
        }
        return C34185i.m137395i(arrayList, arrayList2, arrayList3);
    }

    /* renamed from: i */
    public MediatorLiveData<Boolean> m90645i() {
        return this.f83640b;
    }

    /* renamed from: k */
    public List<ResourceLog> m90647k() {
        return this.f83643e;
    }

    /* renamed from: l */
    public LiveData<List<ResourceLog>> m90648l() {
        return this.f83639a;
    }

    /* renamed from: m */
    public List<String> m90649m() {
        return this.f83642d;
    }

    /* renamed from: n */
    public ResourceLog m90650n(int position) {
        if (position < 0 || position >= this.f83646h.size()) {
            return null;
        }
        return this.f83646h.get(position);
    }

    /* renamed from: p */
    public List<ResourceLog> m90652p() {
        return this.f83646h;
    }

    /* renamed from: q */
    public LiveData<DataModel<List<ResourceLog>>> m90653q() {
        return this.f83641c;
    }

    /* renamed from: s */
    public RecordManagerActivity.Params m90655s() {
        return this.f83649k;
    }

    /* renamed from: u */
    public int m90656u() {
        return this.f83648j;
    }

    /* renamed from: v */
    public int m90657v() {
        int i11 = 0;
        for (ResourceLog resourceLog : this.f83643e) {
            if (resourceLog.getSpeTop() == 1 || resourceLog.getTopSign() == 2) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: x */
    public final boolean m90658x(ResourceLog resourceLog) {
        Iterator<ResourceLog> it = this.f83645g.iterator();
        while (it.hasNext()) {
            if (m90636w(it.next(), resourceLog)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: y */
    public final void m90659y(ResourceLog resourceLog) {
        Iterator<ResourceLog> it = this.f83645g.iterator();
        while (it.hasNext()) {
            if (m90636w(it.next(), resourceLog)) {
                it.remove();
            }
        }
    }

    /* renamed from: z */
    public void m90660z() {
        ArrayList arrayList = new ArrayList(this.f83643e);
        for (ResourceLog resourceLog : this.f83646h) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    resourceLog.setTopSign(0);
                    break;
                }
                ResourceLog resourceLog2 = (ResourceLog) it.next();
                if (m90636w(resourceLog2, resourceLog)) {
                    resourceLog.setTopSign(resourceLog2.getTopSign());
                    break;
                }
            }
        }
    }

    public RecordManagerViewModel(@NonNull Application application) {
        super(application);
        this.f83639a = new MediatorLiveData<>();
        this.f83640b = new MediatorLiveData<>();
        this.f83641c = new MediatorLiveData<>();
        this.f83642d = new ArrayList();
        this.f83643e = new ArrayList();
        this.f83644f = new ArrayList();
        this.f83645g = new ArrayList();
        this.f83646h = new ArrayList();
        this.f83648j = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 2;
    }

    /* renamed from: c */
    public static /* synthetic */ void m90634c(RecordManagerViewModel recordManagerViewModel, MediatorLiveData mediatorLiveData, LiveData liveData, int i11, ResourceLog resourceLog, Boolean bool) {
        recordManagerViewModel.getClass();
        mediatorLiveData.removeSource(liveData);
        Boolean bool2 = Boolean.TRUE;
        if (bool2 == bool) {
            if (i11 == 1) {
                recordManagerViewModel.m90659y(resourceLog);
                recordManagerViewModel.f83643e.remove(resourceLog);
                recordManagerViewModel.f83643e.add(recordManagerViewModel.m90657v(), resourceLog);
                mediatorLiveData.postValue(bool2);
                return;
            }
            if (i11 == 2) {
                recordManagerViewModel.m90659y(resourceLog);
                recordManagerViewModel.f83645g.add(0, resourceLog);
                int iM90635t = recordManagerViewModel.m90635t();
                recordManagerViewModel.f83643e.remove(resourceLog);
                recordManagerViewModel.f83643e.add(iM90635t, resourceLog);
                mediatorLiveData.postValue(bool2);
            }
        }
    }

    /* renamed from: w */
    private boolean m90636w(ResourceLog record, ResourceLog record2) {
        if (Objects.equals(record.getCataid(), record2.getCataid()) && Objects.equals(record.getKey(), record2.getKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: A */
    public LiveData<C32518b<String>> m90637A(ResourceLog record, int topSign) {
        return C37495f0.m154285o().m154309y(record, topSign);
    }

    /* renamed from: f */
    public LiveData<Boolean> m90642f(ResourceLog resourceLog) {
        return C37487b0.m154230T().m154273Q(getApplication(), resourceLog);
    }

    /* renamed from: g */
    public LiveData<C32518b<String>> m90643g(ResourceLog record) {
        return C37495f0.m154285o().m154296k(record);
    }

    /* renamed from: j */
    public void m90646j() {
        final LiveData<List<ResourceLog>> liveDataM154265I = C37487b0.m154230T().m154265I(getApplication(), -1, 0);
        this.f83639a.addSource(liveDataM154265I, new Observer() { // from class: io.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecordManagerViewModel.m90633b(this.f129582a, liveDataM154265I, (List) obj);
            }
        });
    }

    /* renamed from: o */
    public void m90651o(String fid, String dwcode) {
        final LiveData<DataModel<List<ResourceLog>>> liveDataM154304t = C37495f0.m154285o().m154304t(AccountManager.m97946E().m97969F().getPuid(), fid, dwcode);
        this.f83641c.addSource(liveDataM154304t, new Observer() { // from class: io.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RecordManagerViewModel.m90632a(this.f129584a, liveDataM154304t, (DataModel) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
