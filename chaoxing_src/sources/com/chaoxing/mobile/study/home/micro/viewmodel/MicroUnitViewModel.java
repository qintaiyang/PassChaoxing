package com.chaoxing.mobile.study.home.micro.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import ge.InterfaceC33345h;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;
import sm.C40074a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroUnitViewModel extends AndroidViewModel {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.viewmodel.MicroUnitViewModel$a */
    public class C22600a implements InterfaceC33345h<Data<InviteCodeData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f83487a;

        public C22600a(final MutableLiveData val$microUnitListLiveData) {
            this.f83487a = val$microUnitListLiveData;
        }

        @Override // ge.InterfaceC33345h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(Data<InviteCodeData> data) {
            if (data != null) {
                Result result = new Result();
                result.setResult(data.getResult());
                if (data.getResult() == 1) {
                    result.setData(MicroUnitViewModel.this.m90399b((InviteCodeData) data.getData()));
                } else {
                    result.setMessage(data.getErrorMsg());
                }
                this.f83487a.postValue(result);
            }
        }

        @Override // ge.InterfaceC33345h
        public void onFailure(Throwable throwable) {
            Result result = new Result();
            result.setMessage(C41628a.m168537a(throwable));
            this.f83487a.postValue(result);
        }
    }

    /* renamed from: d */
    public final boolean m90401d(InviteCode code) {
        if (code != null) {
            if (code.getSource() == 1) {
                return true;
            }
            if (C33960f.m137137m(code.getWeburl())) {
                return code.getWeburl().startsWith("http://uc.chaoxing.com") || code.getWeburl().startsWith("https://uc.chaoxing.com");
            }
        }
        return false;
    }

    /* renamed from: b */
    public final List<InviteCode> m90399b(InviteCodeData data) {
        ArrayList arrayList = new ArrayList();
        if (data != null && data.getList() != null) {
            for (InviteCode inviteCode : data.getList()) {
                if (m90401d(inviteCode)) {
                    arrayList.add(inviteCode);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public MutableLiveData<Result<List<InviteCode>>> m90400c() {
        MutableLiveData<Result<List<InviteCode>>> mutableLiveData = new MutableLiveData<>();
        C40074a.m162924b().m162927d(AccountManager.m97946E().m97969F().getUid(), new C22600a(mutableLiveData));
        return mutableLiveData;
    }

    public MicroUnitViewModel(@NonNull Application application) {
        super(application);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
