package com.chaoxing.mobile.study.home.invitecode.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.fanzhou.loader.Data1;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;
import sm.C40074a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeRestoreViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<InviteCode>> f81754a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.viewmodel.InviteCodeRestoreViewModel$a */
    public class C22182a implements Observer<C32518b<Data1<InviteCodeData>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f81755a;

        public C22182a(final LiveData val$inviteCodeLiveData) {
            this.f81755a = val$inviteCodeLiveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data1<InviteCodeData>> response) {
            if (response.m132375f()) {
                return;
            }
            InviteCodeRestoreViewModel.this.f81754a.removeSource(this.f81755a);
            ArrayList arrayList = new ArrayList();
            if (response.m132376g()) {
                Data1<InviteCodeData> data1 = response.f125855c;
                if (data1 != null) {
                    if (data1.getResult() == 1) {
                        if (data1.getData() != null && data1.getData().getList() != null) {
                            arrayList.addAll(data1.getData().getList());
                        }
                    } else {
                        C6518a.m23606k(InviteCodeRestoreViewModel.this.getApplication(), data1.getErrorMsg()).m23623s();
                    }
                }
            } else if (response.m132373d()) {
                C6518a.m23606k(InviteCodeRestoreViewModel.this.getApplication(), C41628a.m168537a(response.f125856d)).m23623s();
            }
            InviteCodeRestoreViewModel.this.f81754a.postValue(arrayList);
        }
    }

    /* renamed from: c */
    public LiveData<List<InviteCode>> m88331c() {
        return this.f81754a;
    }

    public InviteCodeRestoreViewModel(@NonNull Application application) {
        super(application);
        this.f81754a = new MediatorLiveData<>();
    }

    /* renamed from: b */
    public void m88330b() {
        LiveData<C32518b<Data1<InviteCodeData>>> liveDataM162926c = C40074a.m162924b().m162926c();
        this.f81754a.addSource(liveDataM162926c, new C22182a(liveDataM162926c));
    }

    /* renamed from: d */
    public LiveData<C32518b<InviteCodeResult>> m88332d(InviteCode inviteCode) {
        return C40074a.m162924b().m162928e(inviteCode.getDwcode());
    }
}
