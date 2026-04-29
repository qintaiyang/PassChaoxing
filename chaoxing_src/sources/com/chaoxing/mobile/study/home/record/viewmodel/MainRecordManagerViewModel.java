package com.chaoxing.mobile.study.home.record.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.record.viewmodel.MainRecordManagerViewModel;
import de.C32518b;
import ie.C33960f;
import io.C34185i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p1119yd.C41628a;
import p748lo.C37487b0;
import p748lo.C37495f0;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainRecordManagerViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<ResourceLog>> f83630a;

    /* renamed from: b */
    public final MediatorLiveData<List<ResourceLog>> f83631b;

    /* renamed from: c */
    public final MutableLiveData<Boolean> f83632c;

    /* renamed from: d */
    public final MutableLiveData<Boolean> f83633d;

    /* renamed from: e */
    public final List<ResourceLog> f83634e;

    /* renamed from: f */
    public final List<ResourceLog> f83635f;

    /* renamed from: g */
    public final int f83636g;

    /* renamed from: h */
    public boolean f83637h;

    /* renamed from: i */
    public boolean f83638i;

    /* renamed from: c */
    public static /* synthetic */ void m90608c(MainRecordManagerViewModel mainRecordManagerViewModel, LiveData liveData, List list) {
        mainRecordManagerViewModel.f83630a.removeSource(liveData);
        mainRecordManagerViewModel.f83634e.clear();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ResourceLog resourceLog = (ResourceLog) it.next();
                resourceLog.setSynced(true);
                resourceLog.setSelected(mainRecordManagerViewModel.m90624s(resourceLog));
                mainRecordManagerViewModel.f83634e.add(resourceLog);
                if (resourceLog.isSelected()) {
                    arrayList.add(resourceLog);
                }
            }
            mainRecordManagerViewModel.f83635f.clear();
            mainRecordManagerViewModel.f83635f.addAll(arrayList);
        }
        mainRecordManagerViewModel.m90612g(mainRecordManagerViewModel.f83634e);
        mainRecordManagerViewModel.f83630a.postValue(mainRecordManagerViewModel.f83634e);
    }

    /* renamed from: e */
    public LiveData<Boolean> m90610e() {
        return C37487b0.m154230T().m154262F(getApplication(), new ArrayList(this.f83635f));
    }

    /* renamed from: f */
    public LiveData<DataModel<String>> m90611f() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        ArrayList arrayList = new ArrayList(this.f83635f);
        if (arrayList.isEmpty()) {
            return mediatorLiveData;
        }
        final DataModel dataModel = new DataModel();
        mediatorLiveData.addSource(C37495f0.m154285o().m154294i(arrayList), new Observer() { // from class: io.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerViewModel.m90609d(dataModel, mediatorLiveData, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: g */
    public final void m90612g(List<ResourceLog> commonUseList) {
        int size = this.f83635f.size();
        if (size <= 0 || commonUseList.size() != m90619n(commonUseList) + size) {
            this.f83637h = false;
            this.f83632c.setValue(Boolean.FALSE);
        } else {
            this.f83637h = true;
            this.f83632c.setValue(Boolean.TRUE);
        }
        this.f83633d.setValue(Boolean.valueOf(size > 0));
    }

    /* renamed from: h */
    public void m90613h() {
        this.f83635f.clear();
        ArrayList arrayList = new ArrayList(this.f83634e);
        Iterator<ResourceLog> it = arrayList.iterator();
        while (it.hasNext()) {
            if (it.next().isSelected()) {
                it.remove();
            }
        }
        m90612g(arrayList);
        this.f83631b.postValue(arrayList);
    }

    /* renamed from: i */
    public List<ResourceLog> m90614i() {
        return this.f83634e;
    }

    /* renamed from: k */
    public LiveData<List<ResourceLog>> m90616k() {
        return this.f83631b;
    }

    /* renamed from: l */
    public LiveData<List<ResourceLog>> m90617l() {
        return this.f83630a;
    }

    /* renamed from: m */
    public LiveData<Boolean> m90618m() {
        return this.f83633d;
    }

    /* renamed from: o */
    public LiveData<Boolean> m90620o() {
        return this.f83632c;
    }

    /* renamed from: p */
    public final int m90621p() {
        Iterator<ResourceLog> it = this.f83634e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getSpeTop() == 1) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: q */
    public int m90622q() {
        return this.f83636g;
    }

    /* renamed from: r */
    public int m90623r() {
        Iterator<ResourceLog> it = this.f83634e.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (it.next().getTopSign() == 2) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: s */
    public final boolean m90624s(ResourceLog resourceLog) {
        if (this.f83635f.isEmpty()) {
            return false;
        }
        Iterator<ResourceLog> it = this.f83635f.iterator();
        while (it.hasNext()) {
            if (m90626u(it.next(), resourceLog)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: t */
    public boolean m90625t() {
        return this.f83635f.size() > 0;
    }

    /* renamed from: x */
    public void m90629x() {
        boolean z11 = this.f83637h;
        this.f83635f.clear();
        for (ResourceLog resourceLog : this.f83634e) {
            if (z11 || resourceLog.getTopSign() < 1 || !C22300b.m88749e(resourceLog)) {
                resourceLog.setSelected(false);
            } else {
                resourceLog.setSelected(true);
                this.f83635f.add(resourceLog);
            }
        }
        m90612g(this.f83634e);
        this.f83630a.postValue(this.f83634e);
    }

    /* renamed from: y */
    public LiveData<Boolean> m90630y() {
        final ArrayList arrayList = new ArrayList(this.f83634e);
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: io.a
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return Boolean.valueOf(C34185i.m137393g(arrayList));
            }
        }).execute();
        return C34185i.m137396j(getApplication(), arrayList);
    }

    /* renamed from: z */
    public LiveData<Boolean> m90631z(final ResourceLog record, final int topSign) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final LiveData<Boolean> liveDataM154267K = C37487b0.m154230T().m154267K(getApplication(), record, topSign);
        mediatorLiveData.addSource(liveDataM154267K, new Observer() { // from class: io.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerViewModel.m90607b(this.f129558a, mediatorLiveData, liveDataM154267K, topSign, record, (Boolean) obj);
            }
        });
        return mediatorLiveData;
    }

    public MainRecordManagerViewModel(@NonNull Application application) {
        super(application);
        this.f83630a = new MediatorLiveData<>();
        this.f83631b = new MediatorLiveData<>();
        this.f83632c = new MutableLiveData<>();
        this.f83633d = new MutableLiveData<>();
        this.f83634e = new ArrayList();
        this.f83635f = new ArrayList();
        this.f83636g = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 2;
    }

    /* renamed from: b */
    public static /* synthetic */ void m90607b(MainRecordManagerViewModel mainRecordManagerViewModel, MediatorLiveData mediatorLiveData, LiveData liveData, int i11, ResourceLog resourceLog, Boolean bool) {
        mainRecordManagerViewModel.getClass();
        mediatorLiveData.removeSource(liveData);
        Boolean bool2 = Boolean.TRUE;
        if (bool2 == bool) {
            if (i11 == 1) {
                mainRecordManagerViewModel.f83634e.remove(resourceLog);
                mainRecordManagerViewModel.f83634e.add(mainRecordManagerViewModel.m90623r(), resourceLog);
                mediatorLiveData.postValue(bool2);
                return;
            }
            if (i11 == 2) {
                mainRecordManagerViewModel.f83634e.remove(resourceLog);
                mainRecordManagerViewModel.f83634e.add(mainRecordManagerViewModel.m90621p(), resourceLog);
                mediatorLiveData.postValue(bool2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m90609d(DataModel dataModel, MediatorLiveData mediatorLiveData, C32518b c32518b) {
        if (c32518b.m132375f()) {
            return;
        }
        if (c32518b.m132376g()) {
            DataModel dataModel2 = (DataModel) c32518b.f125855c;
            if (dataModel2 != null && dataModel2.getResult() == 1) {
                dataModel.setResult(1);
            } else {
                String errorMsg = "删除失败";
                if (dataModel2 != null && C33960f.m137137m(dataModel2.getErrorMsg())) {
                    errorMsg = dataModel2.getErrorMsg();
                }
                dataModel.setErrorMsg(errorMsg);
            }
        } else if (c32518b.m132373d()) {
            dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
        }
        mediatorLiveData.postValue(dataModel);
    }

    /* renamed from: j */
    public void m90615j() {
        final LiveData<List<ResourceLog>> liveDataM154265I = C37487b0.m154230T().m154265I(getApplication(), -1, 0);
        this.f83630a.addSource(liveDataM154265I, new Observer() { // from class: io.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainRecordManagerViewModel.m90608c(this.f129563a, liveDataM154265I, (List) obj);
            }
        });
    }

    /* renamed from: n */
    public final int m90619n(List<ResourceLog> commonUseList) {
        int i11 = 0;
        for (ResourceLog resourceLog : commonUseList) {
            if (resourceLog.getTopSign() >= 1 && !C22300b.m88749e(resourceLog)) {
                i11++;
            }
        }
        return i11;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: u */
    public final boolean m90626u(ResourceLog record, ResourceLog record2) {
        if (Objects.equals(record.getCataid(), record2.getCataid()) && Objects.equals(record.getKey(), record2.getKey())) {
            return true;
        }
        return false;
    }

    /* renamed from: v */
    public void m90627v(ResourceLog record, boolean selected) {
        record.setSelected(selected);
        this.f83635f.clear();
        for (ResourceLog resourceLog : this.f83634e) {
            if (resourceLog.isSelected() && resourceLog.getTopSign() >= 1 && C22300b.m88749e(resourceLog)) {
                this.f83635f.add(resourceLog);
            }
        }
        m90612g(this.f83634e);
    }

    /* renamed from: w */
    public LiveData<C32518b<String>> m90628w(ResourceLog record, int topSign) {
        return C37495f0.m154285o().m154309y(record, topSign);
    }
}
