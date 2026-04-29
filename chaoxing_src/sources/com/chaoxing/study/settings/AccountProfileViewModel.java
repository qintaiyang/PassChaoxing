package com.chaoxing.study.settings;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.security.NoSuchAlgorithmException;
import p1167zs.C41981f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AccountProfileViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C41981f f94400a;

    /* renamed from: b */
    public final MediatorLiveData<UnitAccountData> f94401b;

    /* renamed from: c */
    public final MediatorLiveData<FaceCollectionStatus> f94402c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileViewModel$a */
    public class C24816a implements Observer<C32518b<ResponseResult<UnitAccountData>>> {
        public C24816a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UnitAccountData>> apiResponse) {
            if (apiResponse.m132376g()) {
                ResponseResult<UnitAccountData> responseResult = apiResponse.f125855c;
                if (responseResult.getResult() == 1) {
                    AccountProfileViewModel.this.f94401b.postValue(responseResult.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.settings.AccountProfileViewModel$b */
    public class C24817b implements Observer<C32518b<FaceCollectionStatus>> {
        public C24817b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FaceCollectionStatus> apiResponse) {
            if (apiResponse.m132376g()) {
                AccountProfileViewModel.this.f94402c.setValue(apiResponse.f125855c);
            }
        }
    }

    /* renamed from: c */
    public MediatorLiveData<UnitAccountData> m101491c() {
        return this.f94401b;
    }

    /* renamed from: d */
    public MutableLiveData<FaceCollectionStatus> m101492d() {
        return this.f94402c;
    }

    /* renamed from: f */
    public void m101494f() {
        this.f94402c.addSource(this.f94400a.m170015b(), new C24817b());
    }

    public AccountProfileViewModel(@NonNull Application application) throws NoSuchAlgorithmException {
        super(application);
        this.f94400a = new C41981f();
        this.f94401b = new MediatorLiveData<>();
        this.f94402c = new MediatorLiveData<>();
        m101493e();
        m101494f();
    }

    /* renamed from: e */
    public void m101493e() throws NoSuchAlgorithmException {
        if (AccountManager.m97946E().m98012c0()) {
            this.f94401b.postValue(null);
        } else {
            this.f94401b.addSource(this.f94400a.m170014a(AccountManager.m97946E().m97969F().getPuid()), new C24816a());
        }
    }
}
