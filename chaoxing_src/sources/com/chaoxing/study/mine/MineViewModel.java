package com.chaoxing.study.mine;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.BookshelfActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.group.HomeGroupContainerActivity;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.branch.HomeGroupFragment;
import com.chaoxing.mobile.main.branch.AppSettingActivity;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21128g;
import com.chaoxing.mobile.resource.C21247q;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.settings.account.C21976a;
import com.chaoxing.mobile.settings.account.LocalAccount;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import java.util.List;
import jm.C35166f;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p047bk.C2987b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MineViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C24686g f93599a;

    /* renamed from: b */
    public MediatorLiveData<UserProfile> f93600b;

    /* renamed from: c */
    public final MutableLiveData<Boolean> f93601c;

    /* renamed from: d */
    public boolean f93602d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MineViewModel$a */
    public class C24583a implements Observer<C32518b<TMsg<UserProfile>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93603a;

        public C24583a(final LiveData val$personalInfoSource) {
            this.f93603a = val$personalInfoSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserProfile>> apiResponse) {
            TMsg<UserProfile> tMsg;
            UserProfile msg;
            if (!apiResponse.m132375f()) {
                MineViewModel.this.f93602d = false;
                MineViewModel.this.f93600b.removeSource(this.f93603a);
            }
            if (apiResponse.m132376g() && (tMsg = apiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                MineViewModel.this.f93600b.postValue(msg);
            }
        }
    }

    /* renamed from: e */
    public LiveData<UserProfile> m100534e() {
        return this.f93600b;
    }

    /* renamed from: f */
    public LiveData<Boolean> m100535f() {
        return this.f93601c;
    }

    /* renamed from: g */
    public void m100536g() {
        if (this.f93602d) {
            return;
        }
        this.f93602d = true;
        if (AccountManager.m97946E().m98012c0()) {
            this.f93602d = false;
            return;
        }
        Account accountM97969F = AccountManager.m97946E().m97969F();
        LiveData<C32518b<TMsg<UserProfile>>> liveDataM101036l = this.f93599a.m101036l(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid());
        this.f93600b.addSource(liveDataM101036l, new C24583a(liveDataM101036l));
    }

    /* renamed from: h */
    public void m100537h() {
        this.f93600b.postValue(null);
    }

    public MineViewModel(@NonNull Application application) {
        super(application);
        this.f93600b = new MediatorLiveData<>();
        this.f93601c = new MediatorLiveData();
        this.f93599a = new C24686g();
    }

    /* renamed from: a */
    public static /* synthetic */ void m100530a(MineViewModel mineViewModel) {
        List<LocalAccount> listM87739e = C21976a.m87739e(mineViewModel.getApplication());
        MutableLiveData<Boolean> mutableLiveData = mineViewModel.f93601c;
        boolean z11 = true;
        if (listM87739e.size() <= 1) {
            z11 = false;
        }
        mutableLiveData.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: d */
    public String m100533d() {
        if (AccountManager.m97946E().m98012c0()) {
            return getApplication().getResources().getString(C8207R.string.unlogin);
        }
        return AccountManager.m97946E().m97969F().getName();
    }

    /* renamed from: i */
    public void m100538i(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        BookshelfActivity.m23811T4(activity, activity.getString(C8207R.string.mine_bookshelf));
        C35166f.m139699h();
        Resource resourceM83925g = C21247q.m83925g();
        if (resourceM83925g != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83925g);
        }
    }

    /* renamed from: j */
    public void m100539j(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setFolderEnable(1);
        cloudParams.setTitleClickAble(0);
        cloudParams.setCloudType(0);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(activity, cloudParams);
        C35166f.m139709r();
        Resource resourceM83920b = C21247q.m83920b();
        if (resourceM83920b != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83920b);
        }
    }

    /* renamed from: k */
    public void m100540k(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        CloudParams cloudParams = new CloudParams();
        cloudParams.setFolderEnable(1);
        cloudParams.setTitleClickAble(0);
        cloudParams.setCloudType(0);
        cloudParams.setIsMirror(1);
        cloudParams.setFid(C2987b.m4484e());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(activity, cloudParams);
        C35166f.m139709r();
    }

    /* renamed from: l */
    public void m100541l(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        C21128g.m83502a(activity, 0);
        C35166f.m139700i();
        Resource resourceM83921c = C21247q.m83921c();
        if (resourceM83921c != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83921c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m */
    public void m100542m(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        C6335d.m22919d().mo22935D("openGroupListActivity...");
        if ((activity instanceof InterfaceC2923f) && (activity instanceof InterfaceC2922e)) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(HomeGroupFragment.f47389T, true);
            ((InterfaceC2923f) activity).mo4108a1().m22179j9(HomeGroupFragment.m53308wa(bundle));
        } else {
            activity.startActivity(new Intent(activity, (Class<?>) HomeGroupContainerActivity.class));
        }
        C35166f.m139702k();
        Resource resourceM83922d = C21247q.m83922d();
        if (resourceM83922d != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83922d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public void m100543n(Activity activity) {
        HubFragment hubFragmentMo4108a1;
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        Bundle bundle = new Bundle();
        if (!(activity instanceof InterfaceC2923f) || !(activity instanceof InterfaceC2922e) || (hubFragmentMo4108a1 = ((InterfaceC2923f) activity).mo4108a1()) == null) {
            C8107h.m31046a(activity, NoteListResultFragment.class, bundle);
        } else {
            hubFragmentMo4108a1.m22179j9(NoteListResultFragment.m70737Sa(bundle));
        }
        C35166f.m139704m();
        Resource resourceM83923e = C21247q.m83923e();
        if (resourceM83923e != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83923e);
        }
    }

    /* renamed from: o */
    public void m100544o(Activity activity) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            activity.startActivity(new Intent(activity, (Class<?>) MyInfoEditActivity.class));
            C35166f.m139701j();
        }
    }

    /* renamed from: p */
    public void m100545p(Fragment fragment) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        C17267s.m66911e(fragment.getContext());
        Resource resourceM83924f = C21247q.m83924f();
        if (resourceM83924f != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83924f);
        }
    }

    /* renamed from: q */
    public void m100546q(Activity activity) {
        C35166f.m139708q();
        activity.startActivity(new Intent(activity, (Class<?>) AppSettingActivity.class));
    }

    /* renamed from: r */
    public void m100547r() {
        if (AccountManager.m97946E().m98012c0()) {
            this.f93601c.postValue(Boolean.FALSE);
        } else {
            new Thread(new Runnable() { // from class: com.chaoxing.study.mine.h
                @Override // java.lang.Runnable
                public final void run() {
                    MineViewModel.m100530a(this.f93960a);
                }
            }).start();
        }
    }
}
