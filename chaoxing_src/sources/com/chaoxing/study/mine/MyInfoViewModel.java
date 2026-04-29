package com.chaoxing.study.mine;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.group.UserPositionAndWorkplace;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.C17357l;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import ie.C33960f;
import java.math.BigDecimal;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p010a9.C0112b;
import p011aa.C0117a;
import p678j9.C35095f;
import p678j9.C35109t;
import p693js.C35189c;
import p744lj.InterfaceC37468b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyInfoViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C24686g f93741a;

    /* renamed from: b */
    public final MediatorLiveData<UserProfile> f93742b;

    /* renamed from: c */
    public final MediatorLiveData<UnitAccountData> f93743c;

    /* renamed from: d */
    public final MediatorLiveData<String> f93744d;

    /* renamed from: e */
    public final MediatorLiveData<UserStatistic> f93745e;

    /* renamed from: f */
    public final MediatorLiveData<StatisticCount> f93746f;

    /* renamed from: g */
    public boolean f93747g;

    /* renamed from: h */
    public boolean f93748h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$a */
    public class C24618a implements Observer<C32518b<TMsg<UserProfile>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93749a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C35189c val$personInfoDao;
            final /* synthetic */ UserProfile val$personalInfo;

            public a(final C35189c val$personInfoDao, final UserProfile val$personalInfo) {
                this.val$personInfoDao = val$personInfoDao;
                this.val$personalInfo = val$personalInfo;
            }

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$personInfoDao.m139917u0(this.val$personalInfo, "loadPersonalInfo");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24618a(final LiveData val$personalInfoSource) {
            this.f93749a = val$personalInfoSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserProfile>> apiResponse) {
            TMsg<UserProfile> tMsg;
            UserProfile msg;
            if (!apiResponse.m132375f()) {
                MyInfoViewModel.this.f93742b.removeSource(this.f93749a);
            }
            if (apiResponse.m132376g() && (tMsg = apiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                new Thread(new a(C35189c.m139842N(MyInfoViewModel.this.getApplication()), msg)).start();
                MyInfoViewModel.this.f93742b.postValue(msg);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$b */
    public class C24619b implements Observer<C35109t<ResponseData2<UnitAccountData>>> {
        public C24619b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData2<UnitAccountData>> response) {
            if (response.isSuccessful()) {
                ResponseData2<UnitAccountData> responseData2M139286g = response.m139286g();
                if (responseData2M139286g.getResult() == 1) {
                    MyInfoViewModel.this.f93743c.postValue(responseData2M139286g.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$c */
    public class C24620c implements Observer<C32518b<Result<String>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93752a;

        /* renamed from: b */
        public final /* synthetic */ String f93753b;

        public C24620c(final LiveData val$homeBackgroundSource, final String val$puid) {
            this.f93752a = val$homeBackgroundSource;
            this.f93753b = val$puid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> apiResponse) {
            if (!apiResponse.m132375f()) {
                MyInfoViewModel.this.f93744d.removeSource(this.f93752a);
            }
            if (apiResponse.m132376g()) {
                Result<String> result = apiResponse.f125855c;
                if (result.getResult() == 1) {
                    String data = result.getData();
                    MyInfoViewModel.this.f93741a.m101044t(MyInfoViewModel.this.getApplication(), this.f93753b, data);
                    MyInfoViewModel.this.f93744d.postValue(data);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$d */
    public class C24621d implements Observer<C32518b<UserStatistic>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93755a;

        public C24621d(final LiveData val$statisticSource) {
            this.f93755a = val$statisticSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<UserStatistic> apiResponse) {
            if (!apiResponse.m132375f()) {
                MyInfoViewModel.this.f93747g = false;
                MyInfoViewModel.this.f93745e.removeSource(this.f93755a);
            }
            if (apiResponse.m132376g()) {
                MyInfoViewModel.this.f93745e.postValue(apiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$e */
    public class C24622e implements Observer<C32518b<TData<StatisticCount>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93757a;

        public C24622e(final LiveData val$statisticSource) {
            this.f93757a = val$statisticSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<StatisticCount>> apiResponse) {
            if (!apiResponse.m132375f()) {
                MyInfoViewModel.this.f93748h = false;
                MyInfoViewModel.this.f93746f.removeSource(this.f93757a);
            }
            if (apiResponse.m132376g()) {
                TData<StatisticCount> tData = apiResponse.f125855c;
                if (tData.getResult() == 1 && tData.getData() != null) {
                    MyInfoViewModel.this.f93746f.postValue(tData.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$f */
    public class C24623f implements InterfaceC40499d<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93759a;

        public C24623f(final MediatorLiveData val$noteBookLiveData) {
            this.f93759a = val$noteBookLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            this.f93759a.postValue(noteBook);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.mine.MyInfoViewModel$g */
    public class C24624g implements InterfaceC40498c<NoteBook> {
        public C24624g() {
        }

        /* renamed from: a */
        public NoteBook m100739a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67444b = new C17357l(MyInfoViewModel.this.getApplication()).m67444b();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67444b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM100739a = m100739a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM100739a;
        }
    }

    /* renamed from: B */
    public void m100710B() {
        if (this.f93748h) {
            return;
        }
        this.f93748h = true;
        LiveData<C32518b<TData<StatisticCount>>> liveDataM101040p = this.f93741a.m101040p(AccountManager.m97946E().m97969F().getPuid(), null);
        this.f93746f.addSource(liveDataM101040p, new C24622e(liveDataM101040p));
    }

    /* renamed from: D */
    public void m100712D() {
        if (this.f93747g) {
            return;
        }
        this.f93747g = true;
        LiveData<C32518b<UserStatistic>> liveDataM101039o = this.f93741a.m101039o(AccountManager.m97946E().m97969F().getPuid());
        this.f93745e.addSource(liveDataM101039o, new C24621d(liveDataM101039o));
    }

    /* renamed from: E */
    public MediatorLiveData<UnitAccountData> m100713E() {
        return this.f93743c;
    }

    /* renamed from: F */
    public LiveData<Result<String>> m100714F(UriFile uriFile) {
        return this.f93741a.m101047w(getApplication(), uriFile);
    }

    /* renamed from: i */
    public final String m100715i(long count) {
        String str = count + "";
        if (count < 10000) {
            return str;
        }
        return new BigDecimal(count / 10000).setScale(1, 1).floatValue() + "万";
    }

    /* renamed from: j */
    public String m100716j() {
        UserStatistic value = this.f93745e.getValue();
        return value == null ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : m100715i(value.getNum16());
    }

    /* renamed from: l */
    public String m100718l() {
        UserStatistic value = this.f93745e.getValue();
        return value == null ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : m100715i(value.getNum17());
    }

    /* renamed from: m */
    public String m100719m() {
        StatisticCount value = this.f93746f.getValue();
        return value == null ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : m100715i(value.getTotalPraiseCount());
    }

    /* renamed from: n */
    public MediatorLiveData<String> m100720n() {
        return this.f93744d;
    }

    /* renamed from: o */
    public String m100721o() {
        UserPositionAndWorkplace userPositionAndWorkplace;
        UserProfile value = this.f93742b.getValue();
        if (value == null || !m100730x() || (userPositionAndWorkplace = value.getUserPositionAndWorkplace()) == null) {
            return null;
        }
        String position = userPositionAndWorkplace.getPosition();
        if (position == null) {
            position = "";
        }
        String workplace = userPositionAndWorkplace.getWorkplace();
        if (workplace == null) {
            workplace = "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(position);
        sb2.append(position.length() > 0 ? " | " : "");
        sb2.append(workplace);
        return sb2.toString();
    }

    /* renamed from: q */
    public MediatorLiveData<UserProfile> m100723q() {
        return this.f93742b;
    }

    /* renamed from: s */
    public LiveData<NoteBook> m100725s(LifecycleOwner owner) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164887c().mo31222a(new C24624g()).mo31204a(owner, new C24623f(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: t */
    public MediatorLiveData<StatisticCount> m100726t() {
        return this.f93746f;
    }

    /* renamed from: w */
    public MediatorLiveData<UserStatistic> m100729w() {
        return this.f93745e;
    }

    public MyInfoViewModel(@NonNull Application application) {
        super(application);
        this.f93741a = new C24686g();
        this.f93742b = new MediatorLiveData<>();
        this.f93743c = new MediatorLiveData<>();
        this.f93744d = new MediatorLiveData<>();
        this.f93745e = new MediatorLiveData<>();
        this.f93746f = new MediatorLiveData<>();
        m100709A();
        m100732z();
        m100712D();
        m100710B();
    }

    /* renamed from: A */
    public void m100709A() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        LiveData<C32518b<TMsg<UserProfile>>> liveDataM101036l = this.f93741a.m101036l(accountM97969F.getPuid(), accountM97969F.getPuid(), accountM97969F.getUid());
        this.f93742b.addSource(liveDataM101036l, new C24618a(liveDataM101036l));
    }

    /* renamed from: C */
    public void m100711C() throws NoSuchAlgorithmException {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        this.f93743c.addSource(((InterfaceC37468b) C35095f.m139223e("https://passport2.chaoxing.com/").m140462o(InterfaceC37468b.class)).m153959i(puid, C26104j.m106658d(puid + "uWwjeEKsri"), 1, 1), new C24619b());
    }

    /* renamed from: k */
    public DeptDesc m100717k(String fid, List<DeptDesc> deptDescList) {
        for (DeptDesc deptDesc : deptDescList) {
            if (Objects.equals(deptDesc.getFid(), fid)) {
                return deptDesc;
            }
        }
        return null;
    }

    /* renamed from: p */
    public String m100722p(boolean appendPuid) {
        String puid;
        int role;
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String name = accountM97969F.getName();
        if (appendPuid) {
            if (C0112b.m563d()) {
                puid = accountM97969F.getPuid();
            } else {
                puid = "";
            }
            CurrentUserAuth currentUserAuthM66321e = C17116d.m66319d().m66321e();
            if (currentUserAuthM66321e != null && ((role = currentUserAuthM66321e.getRole()) == 1 || role == 2 || role == 5)) {
                puid = accountM97969F.getPuid();
            }
            if (!C33960f.m137127c(puid)) {
                puid = "（" + puid + "）";
            }
            return name + puid;
        }
        return name;
    }

    /* renamed from: r */
    public String m100724r() {
        return AccountManager.m97946E().m97969F().getPhone();
    }

    /* renamed from: u */
    public String m100727u() {
        String puid;
        if (C0112b.m563d()) {
            puid = AccountManager.m97946E().m97969F().getPuid();
        } else {
            puid = null;
        }
        CurrentUserAuth currentUserAuthM66321e = C17116d.m66319d().m66321e();
        if (currentUserAuthM66321e != null) {
            int role = currentUserAuthM66321e.getRole();
            if (role == 1 || role == 2 || role == 5) {
                return AccountManager.m97946E().m97969F().getPuid();
            }
            return puid;
        }
        return puid;
    }

    /* renamed from: v */
    public String m100728v() {
        UnitItem unitItem;
        UnitAccountData value = m100713E().getValue();
        if (value == null) {
            return null;
        }
        List<UnitItem> fids = value.getFids();
        if (fids != null && !fids.isEmpty()) {
            unitItem = fids.get(0);
        } else {
            unitItem = null;
        }
        if (unitItem == null || C0117a.m582d(unitItem.getUnitname()) || m100723q().getValue() == null) {
            return null;
        }
        List<DeptDesc> deptDesc = m100723q().getValue().getDeptDesc();
        if (deptDesc == null) {
            deptDesc = new ArrayList<>();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(unitItem.getFid());
        String str = "";
        sb2.append("");
        DeptDesc deptDescM100717k = m100717k(sb2.toString(), deptDesc);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(unitItem.getUnitname());
        if (deptDescM100717k != null && !C33960f.m137127c(deptDescM100717k.getDeptDesc())) {
            str = " | " + deptDescM100717k.getDeptDesc();
        }
        sb3.append(str);
        return sb3.toString();
    }

    /* renamed from: x */
    public final boolean m100730x() {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (C10882d.f36811a.equals(accountM97969F.getFid())) {
            return true;
        }
        List<UnitConfigInfo> unitConfigInfos = accountM97969F.getUnitConfigInfos();
        if (unitConfigInfos != null) {
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (it.hasNext()) {
                if (it.next().getFid() == 1385) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: y */
    public boolean m100731y() {
        if (AccountManager.m97946E().m97969F().getIsCertify() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: z */
    public void m100732z() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        this.f93744d.setValue(this.f93741a.m101043s(getApplication(), puid));
        LiveData<C32518b<Result<String>>> liveDataM101033i = this.f93741a.m101033i(puid);
        this.f93744d.addSource(liveDataM101033i, new C24620c(liveDataM101033i, puid));
    }
}
