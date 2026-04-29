package com.chaoxing.study.mine;

import android.app.Application;
import android.net.Uri;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26119y;
import de.C32518b;
import java.security.NoSuchAlgorithmException;
import p1089xk.C41427m;
import p678j9.C35109t;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalInfoEditViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C24686g f93765a;

    /* renamed from: b */
    public final MediatorLiveData<UnitAccountData> f93766b;

    /* renamed from: c */
    public MediatorLiveData<String> f93767c;

    /* renamed from: d */
    public MutableLiveData<Pair<String, String>> f93768d;

    /* renamed from: e */
    public String f93769e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoEditViewModel$a */
    public class C24626a implements Observer<C32518b<ResponseResult<UnitAccountData>>> {
        public C24626a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UnitAccountData>> apiResponse) {
            if (apiResponse.m132376g()) {
                ResponseResult<UnitAccountData> responseResult = apiResponse.f125855c;
                if (responseResult.getResult() == 1) {
                    PersonalInfoEditViewModel.this.f93766b.postValue(responseResult.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoEditViewModel$b */
    public class C24627b implements Observer<C32518b<Result<String>>> {
        public C24627b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> apiResponse) {
            if (apiResponse.m132376g()) {
                Result<String> result = apiResponse.f125855c;
                if (result.getResult() == 1) {
                    String data = result.getData();
                    PersonalInfoEditViewModel.this.f93765a.m101044t(PersonalInfoEditViewModel.this.getApplication(), AccountManager.m97946E().m97969F().getPuid(), data);
                    PersonalInfoEditViewModel.this.f93767c.postValue(data);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoEditViewModel$c */
    public class C24628c implements InterfaceC39210l<UriFile, LiveData<C32518b<Result<String>>>> {
        public C24628c() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LiveData<C32518b<Result<String>>> invoke(UriFile input) {
            return PersonalInfoEditViewModel.this.f93765a.m101046v(PersonalInfoEditViewModel.this.m100747g(), input);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoEditViewModel$d */
    public class C24629d implements InterfaceC39210l<C35109t<ResponseData<Pair<String, String>>>, ResponseData<Pair<String, String>>> {
        public C24629d() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ResponseData<Pair<String, String>> invoke(C35109t<ResponseData<Pair<String, String>>> response) {
            if (response.isSuccessful() && response.m139286g().status == 1) {
                PersonalInfoEditViewModel.this.f93768d.postValue(response.m139286g().data);
            }
            if (response.isSuccessful()) {
                return response.m139286g();
            }
            return new ResponseData<>(0, null, PersonalInfoEditViewModel.this.getApplication().getString(C8207R.string.personal_fetch_last_avatar_failed));
        }
    }

    /* renamed from: f */
    public void m100746f() {
        this.f93768d.postValue(null);
    }

    /* renamed from: g */
    public final String m100747g() {
        return this.f93769e + C26119y.m106907X();
    }

    /* renamed from: h */
    public MediatorLiveData<UnitAccountData> m100748h() {
        return this.f93766b;
    }

    /* renamed from: i */
    public MediatorLiveData<String> m100749i() {
        return this.f93767c;
    }

    /* renamed from: j */
    public LiveData<Pair<String, String>> m100750j() {
        return this.f93768d;
    }

    /* renamed from: l */
    public void m100752l() {
        this.f93767c.addSource(this.f93765a.m101033i(AccountManager.m97946E().m97969F().getPuid()), new C24627b());
    }

    /* renamed from: n */
    public void m100754n(String homeBackgroundUrl) {
        this.f93765a.m101044t(getApplication(), AccountManager.m97946E().m97969F().getPuid(), homeBackgroundUrl);
        this.f93767c.setValue(homeBackgroundUrl);
    }

    /* renamed from: p */
    public LiveData<Result<String>> m100756p(UriFile uriFile) {
        return this.f93765a.m101047w(getApplication(), uriFile);
    }

    public PersonalInfoEditViewModel(@NonNull Application application) {
        super(application);
        this.f93765a = new C24686g();
        this.f93766b = new MediatorLiveData<>();
        this.f93767c = new MediatorLiveData<>();
        this.f93768d = new MutableLiveData<>();
        this.f93769e = "https://learn.chaoxing.com/apis/user/uploadhead?";
        this.f93767c.postValue(C24680a0.m101023a(application, AccountManager.m97946E().m97969F().getPuid()));
        m100752l();
    }

    /* renamed from: k */
    public void m100751k() throws NoSuchAlgorithmException {
        if (AccountManager.m97946E().m98012c0()) {
            this.f93766b.postValue(null);
        } else {
            this.f93766b.addSource(this.f93765a.m101032h(AccountManager.m97946E().m97969F().getPuid()), new C24626a());
        }
    }

    /* renamed from: m */
    public LiveData<ResponseData<Pair<String, String>>> m100753m() {
        return Transformations.map(C41427m.m167726d(AccountManager.m97946E().m97969F().getPuid()), new C24629d());
    }

    /* renamed from: o */
    public LiveData<C32518b<Result<String>>> m100755o(Uri uri) {
        if (!UriFile.isFileUri(uri) && !UriFile.isMediaUri(uri)) {
            return new MutableLiveData();
        }
        return Transformations.switchMap(UriFile.factory().mo22841d().mo22828a(getApplication(), uri), new C24628c());
    }
}
