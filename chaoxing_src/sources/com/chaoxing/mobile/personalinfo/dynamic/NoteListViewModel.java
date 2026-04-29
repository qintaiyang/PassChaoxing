package com.chaoxing.mobile.personalinfo.dynamic;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.personalinfo.dynamic.NoteListFragment;
import com.chaoxing.mobile.personalinfo.dynamic.NoteListViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24686g;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p583fs.C33140i;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C24686g f74950a;

    /* renamed from: b */
    public NoteListFragment.Params f74951b;

    /* renamed from: c */
    public long f74952c;

    /* renamed from: d */
    public int f74953d;

    /* renamed from: e */
    public List<DynamicDataInfo> f74954e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.personalinfo.dynamic.NoteListViewModel$a */
    public class C20323a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f74955a;

        public C20323a(final MediatorLiveData val$liveData) {
            this.f74955a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean exits) {
            this.f74955a.postValue(exits);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e("TAG", "isShieldingMe =" + tr2);
            this.f74955a.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Boolean m80460a(NoteListViewModel noteListViewModel) {
        if (noteListViewModel.f74951b == null) {
            return Boolean.FALSE;
        }
        if (C33140i.m134546m(noteListViewModel.getApplication()).m134549j(noteListViewModel.f74951b.getPuid()) != null) {
            return Boolean.TRUE;
        }
        return Boolean.valueOf(C33140i.m134546m(noteListViewModel.getApplication()).m134548i(noteListViewModel.f74951b.getPuid()) != null);
    }

    /* renamed from: b */
    public int m80461b(List<DynamicDataInfo> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return 0;
        }
        Iterator<DynamicDataInfo> it = dataList.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            Iterator<DynamicDataInfo> it2 = this.f74954e.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (m80462c(next, it2.next())) {
                    it.remove();
                    break;
                }
            }
        }
        this.f74954e.addAll(dataList);
        return dataList.size();
    }

    /* renamed from: d */
    public List<DynamicDataInfo> m80463d() {
        return this.f74954e;
    }

    /* renamed from: e */
    public long m80464e() {
        return this.f74952c;
    }

    /* renamed from: f */
    public LiveData<Boolean> m80465f() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: zk.d
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return NoteListViewModel.m80460a(this.f152319a);
            }
        }).mo31205b(new C20323a(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: g */
    public LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m80466g() {
        if (this.f74951b == null) {
            return new MutableLiveData();
        }
        return this.f74950a.m101035k(AccountManager.m97946E().m97969F().getPuid(), this.f74951b.getPuid(), 1, 0, 720, this.f74952c, this.f74953d, 20);
    }

    /* renamed from: h */
    public void m80467h(int indexId) {
        this.f74953d = indexId;
    }

    /* renamed from: i */
    public void m80468i(long indexUpdateTime) {
        this.f74952c = indexUpdateTime;
    }

    /* renamed from: j */
    public void m80469j(NoteListFragment.Params params) {
        this.f74951b = params;
    }

    public NoteListViewModel(@NonNull Application application) {
        super(application);
        this.f74950a = new C24686g();
        this.f74952c = -1L;
        this.f74953d = -1;
        this.f74954e = new ArrayList();
    }

    /* renamed from: c */
    public final boolean m80462c(DynamicDataInfo item, DynamicDataInfo item2) {
        int type = item.getType();
        if (item2.getType() != type) {
            return false;
        }
        if (type == 1) {
            if (item.getTopic().getId() != item2.getTopic().getId()) {
                return false;
            }
            return true;
        }
        if (type == 2) {
            return Objects.equals(item.getNote().getCid(), item2.getNote().getCid());
        }
        if (type != 3) {
            return false;
        }
        return Objects.equals(item.getData().getResUrl(), item.getData().getResUrl());
    }
}
