package com.chaoxing.mobile.study.home.mainpage2.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.widget.DialogC18987i0;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageAttentionViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ls.InterfaceC37553a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageAttentionViewModel extends AndroidViewModel {

    /* renamed from: a */
    public List<NoteGroup> f83264a;

    /* renamed from: b */
    public final NoteGroup m90156b(PersonGroup friendGroup) {
        NoteGroup noteGroup = new NoteGroup();
        noteGroup.setGroupId(friendGroup.getId() + "");
        noteGroup.setName(friendGroup.getName());
        noteGroup.setId(3);
        noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
        return noteGroup;
    }

    /* renamed from: c */
    public LiveData<List<NoteGroup>> m90157c() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        m90160f();
        List<PersonGroup> listM98747O = C24207u.m98747O();
        if (!listM98747O.isEmpty()) {
            this.f83264a.addAll(m90161g(listM98747O));
        }
        mutableLiveData.postValue(this.f83264a);
        return mutableLiveData;
    }

    /* renamed from: d */
    public LiveData<List<PersonGroup>> m90158d() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        final LiveData<C32518b<TDataList<PersonGroup>>> liveDataM154379B = ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154379B(accountM97969F.getUid(), accountM97969F.getPuid(), 1, 9999);
        mediatorLiveData.addSource(liveDataM154379B, new Observer() { // from class: xn.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageAttentionViewModel.m90155a(mediatorLiveData, liveDataM154379B, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: e */
    public List<NoteGroup> m90159e() {
        return this.f83264a;
    }

    /* renamed from: f */
    public void m90160f() {
        this.f83264a.clear();
        NoteGroup noteGroup = new NoteGroup(1, "全部");
        noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
        this.f83264a.add(noteGroup);
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (TextUtils.equals(fid, DialogC18987i0.f69519q) || TextUtils.equals(fid, DialogC18987i0.f69520r) || TextUtils.equals(fid, DialogC18987i0.f69521s) || ServiceAppConfig.getCurConfig().getNoNoteUnit() != 0) {
            return;
        }
        NoteGroup noteGroup2 = new NoteGroup(13, getApplication().getString(C8207R.string.pcenter_notes_same_unit));
        noteGroup2.setPuid(AccountManager.m97946E().m97969F().getPuid());
        this.f83264a.add(noteGroup2);
    }

    /* renamed from: g */
    public final List<NoteGroup> m90161g(List<PersonGroup> personGroups) {
        ArrayList arrayList = new ArrayList();
        if (personGroups != null) {
            Iterator<PersonGroup> it = personGroups.iterator();
            while (it.hasNext()) {
                arrayList.add(m90156b(it.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public boolean m90162h(List<PersonGroup> personGroupList) {
        if (personGroupList == null) {
            return false;
        }
        m90160f();
        this.f83264a.addAll(m90161g(personGroupList));
        return true;
    }

    public MainPageAttentionViewModel(@NonNull Application application) {
        super(application);
        this.f83264a = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m90155a(MediatorLiveData mediatorLiveData, LiveData liveData, C32518b c32518b) {
        T t11;
        if (!c32518b.m132375f()) {
            mediatorLiveData.removeSource(liveData);
            if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((TDataList) t11).getResult() == 1 && ((TDataList) c32518b.f125855c).getData() != null) {
                mediatorLiveData.postValue(((TDataList) c32518b.f125855c).getData().getList());
            }
        }
    }
}
