package com.chaoxing.mobile.study.home.education.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.education.bean.Education;
import com.chaoxing.mobile.study.home.education.bean.EducationStage;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data1;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;
import p890qm.C39301b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EducationStageViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<Object>> f81625a;

    /* renamed from: b */
    public List<Object> f81626b;

    /* renamed from: c */
    public List<Object> m88159c() {
        return this.f81626b;
    }

    /* renamed from: d */
    public LiveData<List<Object>> m88160d() {
        return this.f81625a;
    }

    /* renamed from: f */
    public Object m88162f(int position) {
        if (position < 0 || position >= this.f81626b.size()) {
            return null;
        }
        return this.f81626b.get(position);
    }

    /* renamed from: g */
    public Education m88163g() {
        for (Object obj : this.f81626b) {
            if (obj instanceof Education) {
                Education education = (Education) obj;
                if (education.isSelected()) {
                    return education;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public void m88164h(Education curEducation) {
        if (curEducation == null) {
            return;
        }
        for (Object obj : this.f81626b) {
            if (obj instanceof Education) {
                Education education = (Education) obj;
                if (education.getEducationId().equals(curEducation.getEducationId())) {
                    education.setSelected(true);
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    public final List<Object> m88165i(List<EducationStage> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (EducationStage educationStage : list) {
                arrayList.add(educationStage);
                if (educationStage.getChild() != null) {
                    for (EducationStage educationStage2 : educationStage.getChild()) {
                        Education education = new Education();
                        education.setEducationId(educationStage2.getCateId());
                        education.setEducationName(educationStage2.getCateName());
                        arrayList.add(education);
                    }
                }
            }
        }
        return arrayList;
    }

    public EducationStageViewModel(@NonNull Application application) {
        super(application);
        this.f81625a = new MediatorLiveData<>();
        this.f81626b = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m88157a(EducationStageViewModel educationStageViewModel, C32518b c32518b) {
        educationStageViewModel.getClass();
        if (!c32518b.m132375f()) {
            if (c32518b.m132376g()) {
                Data1 data1 = (Data1) c32518b.f125855c;
                if (data1 != null) {
                    if (data1.getResult() == 1) {
                        educationStageViewModel.f81626b.clear();
                        educationStageViewModel.f81626b.addAll(educationStageViewModel.m88165i((List) data1.getData()));
                        educationStageViewModel.f81625a.postValue(educationStageViewModel.f81626b);
                        return;
                    }
                    C6518a.m23606k(educationStageViewModel.getApplication(), data1.getMsg()).m23623s();
                    return;
                }
                return;
            }
            if (c32518b.m132373d()) {
                C6518a.m23606k(educationStageViewModel.getApplication(), C41628a.m168537a(c32518b.f125856d)).m23623s();
            }
        }
    }

    /* renamed from: b */
    public LiveData<C32518b<DataModel<Education>>> m88158b(String educationid) {
        return C39301b.m160003a().m160006d(AccountManager.m97946E().m97969F().getPuid(), educationid);
    }

    /* renamed from: e */
    public void m88161e() {
        this.f81625a.addSource(C39301b.m160003a().m160005c(), new Observer() { // from class: com.chaoxing.mobile.study.home.education.viewmodel.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EducationStageViewModel.m88157a(this.f81629a, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
