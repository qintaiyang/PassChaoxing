package com.chaoxing.mobile.personal;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserPositionAndWorkplace;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.personal.JobInfoSettingsViewModel;
import com.chaoxing.mobile.personal.model.JobLocation;
import com.chaoxing.mobile.personal.model.JobPosition;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p1089xk.C41427m;
import p678j9.C35109t;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class JobInfoSettingsViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MutableLiveData<UserProfile> f74889a;

    /* renamed from: b */
    public final MutableLiveData<List<JobPosition>> f74890b;

    /* renamed from: c */
    public final MutableLiveData<List<JobLocation>> f74891c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personal.JobInfoSettingsViewModel$a */
    public class C20299a implements InterfaceC39210l<C35109t<ResponseData<List<JobLocation>>>, ResponseData<List<JobLocation>>> {
        public C20299a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseData<List<JobLocation>> invoke(C35109t<ResponseData<List<JobLocation>>> response) {
            if (response.isSuccessful() && response.m139286g().status == 1) {
                List<JobLocation> arrayList = response.m139286g().data;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                JobInfoSettingsViewModel.this.f74891c.postValue(arrayList);
            }
            if (response.isSuccessful()) {
                return response.m139286g();
            }
            return new ResponseData<>(0, null, JobInfoSettingsViewModel.this.getApplication().getString(C8207R.string.personal_load_job_location_list_failed));
        }
    }

    /* renamed from: f */
    public LiveData<List<JobLocation>> m80384f() {
        return this.f74891c;
    }

    /* renamed from: g */
    public LiveData<List<JobPosition>> m80385g() {
        return this.f74890b;
    }

    /* renamed from: m */
    public LiveData<UserProfile> m80391m() {
        return this.f74889a;
    }

    public JobInfoSettingsViewModel(@NonNull Application application) {
        super(application);
        this.f74889a = new MutableLiveData<>();
        this.f74890b = new MutableLiveData<>();
        this.f74891c = new MutableLiveData<>();
    }

    /* renamed from: a */
    public static /* synthetic */ ResponseData m80379a(JobInfoSettingsViewModel jobInfoSettingsViewModel, String str, String str2, C35109t c35109t) {
        ResponseData responseData;
        jobInfoSettingsViewModel.getClass();
        if (c35109t.isSuccessful()) {
            responseData = (ResponseData) c35109t.m139286g();
        } else {
            responseData = new ResponseData(0, null, jobInfoSettingsViewModel.getApplication().getString(C8207R.string.personal_change_job_location_failed));
        }
        if (responseData.status == 1) {
            UserProfile value = jobInfoSettingsViewModel.f74889a.getValue();
            Objects.requireNonNull(value);
            UserPositionAndWorkplace userPositionAndWorkplace = value.getUserPositionAndWorkplace();
            if (userPositionAndWorkplace == null) {
                userPositionAndWorkplace = new UserPositionAndWorkplace();
            }
            userPositionAndWorkplace.setWorkplacePrivince(str);
            userPositionAndWorkplace.setWorkplaceCity(str2);
            StringBuilder sb2 = new StringBuilder();
            if (str == null) {
                str = "";
            }
            sb2.append(str);
            if (str2 == null) {
                str2 = "";
            }
            sb2.append(str2);
            userPositionAndWorkplace.setWorkplace(sb2.toString());
            jobInfoSettingsViewModel.f74889a.postValue(value);
        }
        return responseData;
    }

    /* renamed from: b */
    public static /* synthetic */ ResponseData m80380b(JobInfoSettingsViewModel jobInfoSettingsViewModel, String str, C35109t c35109t) {
        ResponseData responseData;
        jobInfoSettingsViewModel.getClass();
        if (c35109t.isSuccessful()) {
            responseData = (ResponseData) c35109t.m139286g();
        } else {
            responseData = new ResponseData(0, null, jobInfoSettingsViewModel.getApplication().getString(C8207R.string.personal_change_job_position_failed));
        }
        if (responseData.status == 1) {
            UserProfile value = jobInfoSettingsViewModel.f74889a.getValue();
            Objects.requireNonNull(value);
            UserPositionAndWorkplace userPositionAndWorkplace = value.getUserPositionAndWorkplace();
            if (userPositionAndWorkplace == null) {
                userPositionAndWorkplace = new UserPositionAndWorkplace();
            }
            userPositionAndWorkplace.setPosition(str);
            jobInfoSettingsViewModel.f74889a.postValue(value);
        }
        return responseData;
    }

    /* renamed from: c */
    public static /* synthetic */ ResponseData m80381c(JobInfoSettingsViewModel jobInfoSettingsViewModel, C35109t c35109t) {
        jobInfoSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            List<JobPosition> arrayList = (List) ((ResponseData) c35109t.m139286g()).data;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            jobInfoSettingsViewModel.f74890b.postValue(arrayList);
        }
        if (c35109t.isSuccessful()) {
            return (ResponseData) c35109t.m139286g();
        }
        return new ResponseData(0, null, jobInfoSettingsViewModel.getApplication().getString(C8207R.string.personal_load_job_position_list_failed));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ ResponseData m80382d(JobInfoSettingsViewModel jobInfoSettingsViewModel, C35109t c35109t) {
        jobInfoSettingsViewModel.getClass();
        if (c35109t.isSuccessful() && ((ResponseData) c35109t.m139286g()).status == 1) {
            jobInfoSettingsViewModel.f74889a.postValue((UserProfile) ((ResponseData) c35109t.m139286g()).data);
        }
        if (c35109t.isSuccessful()) {
            return (ResponseData) c35109t.m139286g();
        }
        return new ResponseData(0, null, jobInfoSettingsViewModel.getApplication().getString(C8207R.string.personal_load_user_info_failed));
    }

    /* renamed from: h */
    public LiveData<ResponseData<List<JobLocation>>> m80386h() {
        return Transformations.map(C41427m.m167724b(), new C20299a());
    }

    /* renamed from: i */
    public LiveData<ResponseData<List<JobPosition>>> m80387i(@Nullable String keyword) {
        return Transformations.map(C41427m.m167725c(keyword), new InterfaceC39210l() { // from class: xk.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return JobInfoSettingsViewModel.m80381c(this.f150664a, (C35109t) obj);
            }
        });
    }

    /* renamed from: j */
    public LiveData<ResponseData<UserProfile>> m80388j() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        return Transformations.map(C41427m.m167727e(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid()), new InterfaceC39210l() { // from class: xk.k
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return JobInfoSettingsViewModel.m80382d(this.f150667a, (C35109t) obj);
            }
        });
    }

    /* renamed from: k */
    public LiveData<ResponseData<Boolean>> m80389k(@Nullable final String province, @Nullable final String city) {
        return Transformations.map(C41427m.m167729g(AccountManager.m97946E().m97969F().getPuid(), province, city), new InterfaceC39210l() { // from class: xk.l
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return JobInfoSettingsViewModel.m80379a(this.f150668a, province, city, (C35109t) obj);
            }
        });
    }

    /* renamed from: l */
    public LiveData<ResponseData<Boolean>> m80390l(@Nullable final String jobPosition) {
        return Transformations.map(C41427m.m167728f(AccountManager.m97946E().m97969F().getPuid(), jobPosition), new InterfaceC39210l() { // from class: xk.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return JobInfoSettingsViewModel.m80380b(this.f150665a, jobPosition, (C35109t) obj);
            }
        });
    }
}
