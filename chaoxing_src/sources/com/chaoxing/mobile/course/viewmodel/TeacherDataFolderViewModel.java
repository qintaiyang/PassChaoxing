package com.chaoxing.mobile.course.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.course.bean.DataFolderTeamResponse;
import com.chaoxing.mobile.course.bean.TeacherFolderResource;
import com.chaoxing.mobile.course.persistence.C11592n0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kg.C35311b;
import ml.C37768e;
import p011aa.C0117a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherDataFolderViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<Result<DataFolderTeamResponse>> f41230a;

    /* renamed from: b */
    public MediatorLiveData<Boolean> f41231b;

    /* renamed from: c */
    public MediatorLiveData<Boolean> f41232c;

    /* renamed from: d */
    public MutableLiveData<Boolean> f41233d;

    /* renamed from: e */
    public C11592n0 f41234e;

    /* renamed from: f */
    public List<TeacherFolderResource> f41235f;

    /* renamed from: g */
    public List<TeacherFolderResource> f41236g;

    /* renamed from: h */
    public List<DataFolderTeamResponse.TeacherTeam> f41237h;

    /* renamed from: i */
    public C35311b f41238i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherDataFolderViewModel$a */
    public class C11991a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41239a;

        public C11991a(final LiveData val$createFolder) {
            this.f41239a = val$createFolder;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<Result> response) {
            boolean z11;
            if (response.m132375f()) {
                TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.TRUE);
                return;
            }
            TeacherDataFolderViewModel.this.f41231b.removeSource(this.f41239a);
            TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.FALSE);
            MediatorLiveData mediatorLiveData = TeacherDataFolderViewModel.this.f41231b;
            Result result = response.f125855c;
            if (result != null) {
                z11 = true;
                if (result.getResult() != 1) {
                    z11 = false;
                }
            }
            mediatorLiveData.setValue(Boolean.valueOf(z11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherDataFolderViewModel$b */
    public class C11992b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41241a;

        public C11992b(final LiveData val$createFolder) {
            this.f41241a = val$createFolder;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003c  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<Result> response) {
            boolean z11;
            if (response.m132375f()) {
                TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.TRUE);
                return;
            }
            TeacherDataFolderViewModel.this.f41232c.removeSource(this.f41241a);
            TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.FALSE);
            MediatorLiveData mediatorLiveData = TeacherDataFolderViewModel.this.f41232c;
            Result result = response.f125855c;
            if (result != null) {
                z11 = true;
                if (result.getResult() != 1) {
                    z11 = false;
                }
            }
            mediatorLiveData.setValue(Boolean.valueOf(z11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.viewmodel.TeacherDataFolderViewModel$c */
    public class C11993c implements Observer<C32518b<Result<DataFolderTeamResponse>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f41243a;

        public C11993c(final LiveData val$liveData) {
            this.f41243a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<DataFolderTeamResponse>> response) {
            Result<DataFolderTeamResponse> result;
            if (response.m132375f()) {
                TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.TRUE);
                return;
            }
            TeacherDataFolderViewModel.this.f41230a.removeSource(this.f41243a);
            TeacherDataFolderViewModel.this.f41233d.setValue(Boolean.FALSE);
            if (response.m132376g() && (result = response.f125855c) != null && result.getData() != null) {
                TeacherDataFolderViewModel.this.f41230a.setValue(response.f125855c);
            }
        }
    }

    /* renamed from: e */
    public void m46136e(Result<DataFolderTeamResponse> dataFolderTeam) {
        if (dataFolderTeam != null) {
            if (!this.f41236g.isEmpty()) {
                this.f41236g.clear();
            }
            if (dataFolderTeam.getData() != null && dataFolderTeam.getData().getClassList() != null) {
                for (DataFolderTeamResponse.Clazz clazz : dataFolderTeam.getData().getClassList()) {
                    TeacherFolderResource teacherFolderResource = new TeacherFolderResource();
                    teacherFolderResource.setData(clazz);
                    this.f41236g.add(teacherFolderResource);
                }
            }
        }
        if (dataFolderTeam != null) {
            if (!this.f41235f.isEmpty()) {
                this.f41235f.clear();
            }
            if (dataFolderTeam.getData() == null || dataFolderTeam.getData().getAllTeacherTeamArr() == null) {
                return;
            }
            for (DataFolderTeamResponse.TeacherTeam teacherTeam : dataFolderTeam.getData().getAllTeacherTeamArr()) {
                TeacherFolderResource teacherFolderResource2 = new TeacherFolderResource();
                teacherFolderResource2.setData(teacherTeam);
                this.f41235f.add(teacherFolderResource2);
            }
        }
    }

    /* renamed from: f */
    public void m46137f(List<Clazz> clazzList) {
        DataFolderTeamResponse.Clazz clazz;
        if (this.f41236g == null || clazzList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Clazz> it = clazzList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        for (TeacherFolderResource teacherFolderResource : this.f41236g) {
            if ((teacherFolderResource.getData() instanceof DataFolderTeamResponse.Clazz) && (clazz = (DataFolderTeamResponse.Clazz) teacherFolderResource.getData()) != null) {
                String classId = clazz.getClassId();
                if (clazz.isSelected()) {
                    if (!arrayList.contains(classId)) {
                        clazz.setSelected(false);
                    }
                } else if (arrayList.contains(classId)) {
                    clazz.setSelected(true);
                }
            }
        }
    }

    /* renamed from: g */
    public void m46138g(List<DataFolderTeamResponse.TeacherTeam> teacherList) {
        DataFolderTeamResponse.TeacherTeam teacherTeam;
        if (this.f41235f == null || teacherList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (DataFolderTeamResponse.TeacherTeam teacherTeam2 : teacherList) {
            if (teacherTeam2.isSelected()) {
                arrayList.add(teacherTeam2.getId());
            }
        }
        for (TeacherFolderResource teacherFolderResource : this.f41235f) {
            if ((teacherFolderResource.getData() instanceof DataFolderTeamResponse.TeacherTeam) && (teacherTeam = (DataFolderTeamResponse.TeacherTeam) teacherFolderResource.getData()) != null) {
                String id2 = teacherTeam.getId();
                if (teacherTeam.isSelected()) {
                    if (!arrayList.contains(id2)) {
                        teacherTeam.setSelected(false);
                        if (!this.f41237h.contains(teacherTeam)) {
                            this.f41237h.add(teacherTeam);
                        }
                    }
                } else if (arrayList.contains(id2)) {
                    teacherTeam.setSelected(true);
                    if (this.f41237h.contains(teacherTeam)) {
                        this.f41237h.remove(teacherTeam);
                    }
                }
            }
        }
    }

    /* renamed from: i */
    public List<TeacherFolderResource> m46140i() {
        return this.f41236g;
    }

    /* renamed from: j */
    public LiveData<Boolean> m46141j() {
        return this.f41231b;
    }

    /* renamed from: k */
    public void m46142k(Context context) {
        LiveData<C32518b<Result<DataFolderTeamResponse>>> liveDataM44618e = this.f41234e.m44618e(this.f41238i.m140631a(), this.f41238i.m140634d(), C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f41238i.m140631a()), !this.f41238i.m140643m());
        this.f41230a.addSource(liveDataM44618e, new C11993c(liveDataM44618e));
    }

    /* renamed from: l */
    public LiveData<Result<DataFolderTeamResponse>> m46143l() {
        return this.f41230a;
    }

    /* renamed from: m */
    public final String m46144m() {
        List<DataFolderTeamResponse.TeacherTeam> list = this.f41237h;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (DataFolderTeamResponse.TeacherTeam teacherTeam : this.f41237h) {
            if (!teacherTeam.isSelected()) {
                sb2.append(teacherTeam.getId());
                sb2.append(",");
            }
        }
        int iLastIndexOf = sb2.lastIndexOf(",");
        return iLastIndexOf > 0 ? sb2.substring(0, iLastIndexOf) : sb2.toString();
    }

    /* renamed from: n */
    public String m46145n() {
        String strM140637g = this.f41238i.m140637g();
        if (this.f41238i.m140642l() || C0117a.m583e(this.f41238i.m140640j())) {
            return strM140637g;
        }
        return strM140637g + C3734b.f7400h + this.f41238i.m140640j();
    }

    /* renamed from: o */
    public LiveData<Boolean> m46146o() {
        return this.f41233d;
    }

    /* renamed from: p */
    public boolean m46147p() {
        if (this.f41235f.isEmpty()) {
            return true;
        }
        for (TeacherFolderResource teacherFolderResource : this.f41235f) {
            if ((teacherFolderResource.getData() instanceof DataFolderTeamResponse.TeacherTeam) && !((DataFolderTeamResponse.TeacherTeam) teacherFolderResource.getData()).isSelected()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q */
    public C35311b m46148q() {
        return this.f41238i;
    }

    /* renamed from: r */
    public LiveData<Boolean> m46149r() {
        return this.f41232c;
    }

    /* renamed from: s */
    public final String m46150s() {
        StringBuilder sb2 = new StringBuilder();
        for (TeacherFolderResource teacherFolderResource : this.f41236g) {
            if (teacherFolderResource.getData() instanceof DataFolderTeamResponse.Clazz) {
                DataFolderTeamResponse.Clazz clazz = (DataFolderTeamResponse.Clazz) teacherFolderResource.getData();
                if (clazz.isSelected()) {
                    sb2.append(clazz.getClassId());
                    sb2.append(",");
                }
            }
        }
        int iLastIndexOf = sb2.lastIndexOf(",");
        return iLastIndexOf > 0 ? sb2.substring(0, iLastIndexOf) : sb2.toString();
    }

    /* renamed from: t */
    public final String m46151t() {
        StringBuilder sb2 = new StringBuilder();
        for (TeacherFolderResource teacherFolderResource : this.f41235f) {
            if (teacherFolderResource.getData() instanceof DataFolderTeamResponse.TeacherTeam) {
                DataFolderTeamResponse.TeacherTeam teacherTeam = (DataFolderTeamResponse.TeacherTeam) teacherFolderResource.getData();
                if (teacherTeam.isSelected()) {
                    sb2.append(teacherTeam.getId());
                    sb2.append(",");
                }
            }
        }
        int iLastIndexOf = sb2.lastIndexOf(",");
        return iLastIndexOf > 0 ? sb2.substring(0, iLastIndexOf) : sb2.toString();
    }

    /* renamed from: u */
    public List<TeacherFolderResource> m46152u() {
        return this.f41235f;
    }

    /* renamed from: v */
    public void m46153v() {
        this.f41235f.clear();
        this.f41236g.clear();
    }

    /* renamed from: x */
    public void m46155x(int position) {
        if (position < 0 || position >= this.f41236g.size()) {
            return;
        }
        Object data = this.f41236g.get(position).getData();
        if (data instanceof DataFolderTeamResponse.Clazz) {
            ((DataFolderTeamResponse.Clazz) data).setSelected(false);
        }
    }

    /* renamed from: y */
    public void m46156y(int position) {
        if (position < 0 || position >= this.f41235f.size()) {
            return;
        }
        Object data = this.f41235f.get(position).getData();
        if (data instanceof DataFolderTeamResponse.TeacherTeam) {
            DataFolderTeamResponse.TeacherTeam teacherTeam = (DataFolderTeamResponse.TeacherTeam) data;
            if (teacherTeam.isFolderCreator()) {
                return;
            }
            teacherTeam.setSelected(false);
            if (this.f41237h.contains(teacherTeam)) {
                return;
            }
            this.f41237h.add(teacherTeam);
        }
    }

    public TeacherDataFolderViewModel(@NonNull Application application) {
        super(application);
        this.f41230a = new MediatorLiveData<>();
        this.f41231b = new MediatorLiveData<>();
        this.f41232c = new MediatorLiveData<>();
        this.f41233d = new MediatorLiveData();
        this.f41234e = new C11592n0();
        this.f41238i = new C35311b();
        this.f41235f = new ArrayList();
        this.f41236g = new ArrayList();
        this.f41237h = new ArrayList();
    }

    /* renamed from: h */
    public void m46139h(Context context) {
        String str;
        boolean z11;
        String strM46150s = m46150s();
        String strM46151t = m46151t();
        int iM140635e = this.f41238i.m140635e();
        if (iM140635e == 0) {
            str = strM46150s;
            z11 = false;
        } else {
            if (iM140635e == 2) {
                if (strM46150s.length() == 0) {
                    C6518a.m23606k(C8104e.m30969l().m30979m(), "部分可见，请至少选择一个班级").m23623s();
                    return;
                }
            } else {
                if (iM140635e == 1) {
                    strM46150s = "";
                }
                str = strM46150s;
                z11 = false;
            }
            str = strM46150s;
            z11 = true;
        }
        LiveData<C32518b<Result>> liveDataM44620g = this.f41234e.m44620g(this.f41238i.m140631a(), C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f41238i.m140631a()), m46145n(), this.f41238i.m140639i(), z11, str, strM46151t, m46147p());
        this.f41231b.addSource(liveDataM44620g, new C11991a(liveDataM44620g));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: w */
    public void m46154w(Context context) {
        String str;
        boolean z11;
        String strM46150s = m46150s();
        String strM46151t = m46151t();
        String strM46144m = m46144m();
        int iM140635e = this.f41238i.m140635e();
        if (iM140635e == 0) {
            str = strM46150s;
            z11 = false;
        } else {
            if (iM140635e == 2) {
                if (strM46150s.length() == 0) {
                    C6518a.m23606k(C8104e.m30969l().m30979m(), "部分可见，请至少选择一个班级").m23623s();
                    return;
                }
            } else {
                if (iM140635e == 1) {
                    strM46150s = "";
                }
                str = strM46150s;
                z11 = false;
            }
            str = strM46150s;
            z11 = true;
        }
        LiveData<C32518b<Result>> liveDataM44625l = this.f41234e.m44625l(this.f41238i.m140631a(), C37768e.m155323q(context).m155333p(AccountManager.m97946E().m97969F().getUid(), this.f41238i.m140631a()), m46145n(), this.f41238i.m140634d(), z11, str, strM46151t, m46147p(), strM46144m);
        this.f41232c.addSource(liveDataM44625l, new C11992b(liveDataM44625l));
    }
}
