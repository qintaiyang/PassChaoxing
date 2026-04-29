package com.chaoxing.mobile.study.home.micro.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import ge.InterfaceC33345h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import sm.C40074a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroAppCenterViewModel extends AndroidViewModel {

    /* renamed from: e */
    public static final String f83480e = "default_recommend";

    /* renamed from: a */
    public final InviteCodeData f83481a;

    /* renamed from: b */
    public final InviteCode f83482b;

    /* renamed from: c */
    public String f83483c;

    /* renamed from: d */
    public int f83484d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.viewmodel.MicroAppCenterViewModel$a */
    public class C22599a implements InterfaceC33345h<Data<InviteCodeData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f83485a;

        public C22599a(final MutableLiveData val$inviteCodeLiveData) {
            this.f83485a = val$inviteCodeLiveData;
        }

        @Override // ge.InterfaceC33345h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(Data<InviteCodeData> data) {
            if (data == null || data.getResult() != 1) {
                return;
            }
            List<InviteCode> list = MicroAppCenterViewModel.this.f83481a.getList();
            list.clear();
            list.add(MicroAppCenterViewModel.this.f83482b);
            MicroAppCenterViewModel.this.f83481a.setHasDelete(0);
            InviteCodeData inviteCodeData = (InviteCodeData) data.getData();
            if (inviteCodeData != null) {
                MicroAppCenterViewModel.this.f83481a.setHasDelete(inviteCodeData.getHasDelete());
                if (inviteCodeData.getList() != null) {
                    MicroAppCenterViewModel.this.m90387d(inviteCodeData.getList());
                    list.addAll(inviteCodeData.getList());
                }
            }
            this.f83485a.postValue(MicroAppCenterViewModel.this.f83481a);
        }

        @Override // ge.InterfaceC33345h
        public void onFailure(Throwable throwable) {
            List<InviteCode> list = MicroAppCenterViewModel.this.f83481a.getList();
            list.clear();
            list.add(MicroAppCenterViewModel.this.f83482b);
            this.f83485a.postValue(MicroAppCenterViewModel.this.f83481a);
        }
    }

    /* renamed from: l */
    public boolean m90395l(InviteCode code) {
        this.f83484d = -1;
        int iM90392i = m90392i(code);
        if (iM90392i == -1) {
            return false;
        }
        if (iM90392i > 1) {
            List<InviteCode> list = this.f83481a.getList();
            list.remove(code);
            list.add(1, code);
            this.f83484d = 1;
        } else {
            this.f83484d = iM90392i;
        }
        return true;
    }

    /* renamed from: e */
    public String m90388e() {
        return this.f83483c;
    }

    /* renamed from: f */
    public InviteCode m90389f(InviteCode selected) {
        if (selected == null) {
            return null;
        }
        for (InviteCode inviteCode : this.f83481a.getList()) {
            if (Objects.equals(inviteCode.getDwcode(), selected.getDwcode())) {
                return inviteCode;
            }
        }
        return null;
    }

    /* renamed from: g */
    public InviteCodeData m90390g() {
        return this.f83481a;
    }

    /* renamed from: h */
    public LiveData<InviteCodeData> m90391h() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40074a.m162924b().m162927d(AccountManager.m97946E().m97969F().getUid(), new C22599a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: i */
    public int m90392i(InviteCode code) {
        if (code == null) {
            return -1;
        }
        List<InviteCode> list = this.f83481a.getList();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (TextUtils.equals(list.get(i11).getDwcode(), code.getDwcode())) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public InviteCode m90393j() {
        int i11 = this.f83484d;
        if (i11 < 0 || i11 >= this.f83481a.getList().size()) {
            return null;
        }
        return this.f83481a.getList().get(this.f83484d);
    }

    /* renamed from: k */
    public int m90394k() {
        return this.f83484d;
    }

    /* renamed from: m */
    public void m90396m(String url) {
        this.f83483c = url;
        this.f83482b.setWeburl(url);
    }

    public MicroAppCenterViewModel(@NonNull Application application) {
        super(application);
        InviteCodeData inviteCodeData = new InviteCodeData();
        this.f83481a = inviteCodeData;
        InviteCode inviteCode = new InviteCode();
        this.f83482b = inviteCode;
        this.f83484d = -1;
        inviteCode.setDwcode(f83480e);
        inviteCode.setWeburl(this.f83483c);
        inviteCode.setDisplayname("推荐");
        inviteCode.setIsshowcode(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(inviteCode);
        inviteCodeData.setList(arrayList);
    }

    /* renamed from: d */
    public final void m90387d(List<InviteCode> codeList) {
        Iterator<InviteCode> it = codeList.iterator();
        while (it.hasNext()) {
            InviteCode next = it.next();
            if (next == null || TextUtils.equals(next.getDwcode(), "000000")) {
                it.remove();
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
