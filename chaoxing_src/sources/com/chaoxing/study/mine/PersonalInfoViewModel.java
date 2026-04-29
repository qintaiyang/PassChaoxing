package com.chaoxing.study.mine;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8761p;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.DeptDesc;
import com.chaoxing.mobile.group.UserPositionAndWorkplace;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.Model.CurrentUserAuth;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.Unit;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.ResponseCareUserBean;
import com.chaoxing.study.contacts.bean.TContactDataList;
import com.chaoxing.study.contacts.blacklist.model.BlackedPersonEntity;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.greenrobot.eventbus.EventBus;
import p010a9.C0112b;
import p010a9.C0115e;
import p1022vo.C40780g;
import p1125yk.C41644b;
import p583fs.C33140i;
import p693js.C35189c;
import p693js.C35191e;
import p723ks.C37258c;
import p770mj.C37752a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonalInfoViewModel extends AndroidViewModel {

    /* renamed from: u */
    public static final String f93849u = "PersonalInfoViewModel";

    /* renamed from: a */
    public C24686g f93850a;

    /* renamed from: b */
    public String f93851b;

    /* renamed from: c */
    public String f93852c;

    /* renamed from: d */
    public MediatorLiveData<UserProfile> f93853d;

    /* renamed from: e */
    public MediatorLiveData<UserUnit> f93854e;

    /* renamed from: f */
    public MediatorLiveData<List<UserUnitClass>> f93855f;

    /* renamed from: g */
    public MediatorLiveData<String> f93856g;

    /* renamed from: h */
    public MediatorLiveData<Integer> f93857h;

    /* renamed from: i */
    public MediatorLiveData<Integer> f93858i;

    /* renamed from: j */
    public MediatorLiveData<UserStatistic> f93859j;

    /* renamed from: k */
    public MediatorLiveData<StatisticCount> f93860k;

    /* renamed from: l */
    public MediatorLiveData<AttentionState> f93861l;

    /* renamed from: m */
    public MediatorLiveData<Boolean> f93862m;

    /* renamed from: n */
    public Boolean f93863n;

    /* renamed from: o */
    public MediatorLiveData<String> f93864o;

    /* renamed from: p */
    public boolean f93865p;

    /* renamed from: q */
    public boolean f93866q;

    /* renamed from: r */
    public boolean f93867r;

    /* renamed from: s */
    public boolean f93868s;

    /* renamed from: t */
    public boolean f93869t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$a */
    public class C24647a implements Observer<C32518b<TMsg<UserProfile>>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93870a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f93871b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C35189c val$personInfoDao;
            final /* synthetic */ UserProfile val$userProfile;

            public a(final UserProfile val$userProfile, final C35189c val$personInfoDao) {
                this.val$userProfile = val$userProfile;
                this.val$personInfoDao = val$personInfoDao;
            }

            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (TextUtils.isEmpty(PersonalInfoViewModel.this.f93852c)) {
                    PersonalInfoViewModel.this.m100887B0(this.val$userProfile.getUid());
                }
                if (TextUtils.isEmpty(PersonalInfoViewModel.this.f93851b)) {
                    PersonalInfoViewModel.this.m100885A0(this.val$userProfile.getPuid());
                }
                this.val$personInfoDao.m139917u0(this.val$userProfile, "loadPersonalInfo uid=" + this.val$userProfile.getUid() + ",puid=" + this.val$userProfile.getPuid());
                C24647a.this.m100947c(this.val$userProfile);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C24647a(final MediatorLiveData val$personalInfo, final LiveData val$personalInfoSource) {
            this.f93870a = val$personalInfo;
            this.f93871b = val$personalInfoSource;
        }

        /* renamed from: c */
        public final void m100947c(UserProfile userProfile) throws InterruptedException {
            ContactPersonInfo contactPersonInfoM139950o;
            if (userProfile == null) {
                return;
            }
            String uid = userProfile.getUid();
            if (TextUtils.isEmpty(uid) || (contactPersonInfoM139950o = C35191e.m139942m(PersonalInfoViewModel.this.getApplication()).m139950o(uid)) == null) {
                return;
            }
            contactPersonInfoM139950o.setName(userProfile.getName());
            contactPersonInfoM139950o.setNick(userProfile.getNick());
            contactPersonInfoM139950o.setPic(userProfile.getPic());
            contactPersonInfoM139950o.setFullpinyin(userProfile.getFullpinyin());
            contactPersonInfoM139950o.setDept(userProfile.getDept());
            contactPersonInfoM139950o.setFid(userProfile.getFid());
            boolean zM139955t = C35191e.m139942m(PersonalInfoViewModel.this.getApplication()).m139955t(contactPersonInfoM139950o);
            C6335d.m22919d().m23008u().mo22909i(PersonalInfoViewModel.f93849u, "updateMyFollow result=" + zM139955t);
            C24207u.m98746M(PersonalInfoViewModel.this.getApplication()).m98800R0();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserProfile>> apiResponse) {
            TMsg<UserProfile> tMsg;
            UserProfile msg;
            if (!apiResponse.m132375f()) {
                this.f93870a.removeSource(this.f93871b);
            }
            if (apiResponse.m132376g() && (tMsg = apiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                new Thread(new a(msg, C35189c.m139842N(PersonalInfoViewModel.this.getApplication()))).start();
            }
            this.f93870a.setValue(apiResponse);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$b */
    public class C24648b implements Observer<String> {
        public C24648b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(String remark) {
            PersonalInfoViewModel.this.f93864o.postValue(remark);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$c */
    public class C24649c implements InterfaceC40499d<BlackedPersonEntity> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f93874a;

        public C24649c(final MediatorLiveData val$liveData) {
            this.f93874a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(BlackedPersonEntity blackedPersonEntity) {
            this.f93874a.postValue(Boolean.valueOf(blackedPersonEntity != null));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22907e("TAG", "isShieldingMe =" + tr2);
            this.f93874a.postValue(Boolean.FALSE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$d */
    public class C24650d implements Comparator<UserUnitItem> {
        public C24650d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(UserUnitItem o12, UserUnitItem o22) {
            return Integer.compare(o12.getFid(), o22.getFid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$e */
    public class C24651e implements Comparator<Unit> {
        public C24651e() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Unit o12, Unit o22) {
            return Integer.compare(o12.getFid(), o22.getFid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$f */
    public class C24652f extends C26058b {
        public C24652f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            PersonalInfoViewModel.this.f93869t = false;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$g */
    public class C24653g implements Observer<ResponseData<Boolean>> {
        public C24653g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ResponseData<Boolean> responseData) {
            PersonalInfoViewModel.this.f93862m.postValue(Boolean.valueOf(responseData.status == 1 ? responseData.data.booleanValue() : false));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$h */
    public class C24654h implements Observer<C32518b<ResponseResult<UserUnit>>> {
        public C24654h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UserUnit>> apiResponse) {
            ResponseResult<UserUnit> responseResult;
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93865p = false;
            }
            if (apiResponse.m132376g() && (responseResult = apiResponse.f125855c) != null && responseResult.getResult() == 1) {
                UserUnit data = responseResult.getData();
                if (data == null) {
                    data = new UserUnit();
                }
                if (data.getFidList() == null) {
                    data.setConfigList(new ArrayList());
                }
                if (data.getConfigList() == null) {
                    data.setConfigList(new ArrayList());
                }
                if (data.getFidDetailList() == null) {
                    data.setFidDetailList(new ArrayList());
                }
                PersonalInfoViewModel.this.f93854e.postValue(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$i */
    public class C24655i implements Observer<C32518b<ResponseResult<List<UserUnitClass>>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93881a;

        public C24655i(final LiveData val$unitClazzListSource) {
            this.f93881a = val$unitClazzListSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<List<UserUnitClass>>> apiResponse) {
            ResponseResult<List<UserUnitClass>> responseResult;
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93866q = false;
                PersonalInfoViewModel.this.f93855f.removeSource(this.f93881a);
            }
            if (apiResponse.m132376g() && (responseResult = apiResponse.f125855c) != null && responseResult.isStatus()) {
                List<UserUnitClass> data = responseResult.getData();
                if (data == null) {
                    data = new ArrayList<>();
                }
                PersonalInfoViewModel.this.f93855f.postValue(data);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$j */
    public class C24656j implements Observer<C32518b<Result<String>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93883a;

        /* renamed from: b */
        public final /* synthetic */ UserProfile f93884b;

        public C24656j(final LiveData val$homeBackgroundSource, final UserProfile val$personalInfo) {
            this.f93883a = val$homeBackgroundSource;
            this.f93884b = val$personalInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result<String>> apiResponse) {
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93856g.removeSource(this.f93883a);
            }
            if (apiResponse.m132376g()) {
                Result<String> result = apiResponse.f125855c;
                if (result.getResult() == 1) {
                    String data = result.getData();
                    PersonalInfoViewModel.this.f93850a.m101044t(PersonalInfoViewModel.this.getApplication(), this.f93884b.getPuid(), data);
                    PersonalInfoViewModel.this.f93856g.postValue(data);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$k */
    public class C24657k implements Observer<C32518b<TContactDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93886a;

        public C24657k(final LiveData val$attentionListSource) {
            this.f93886a = val$attentionListSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TContactDataList<ContactPersonInfo>> apiResponse) {
            int allCount;
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93857h.removeSource(this.f93886a);
            }
            if (apiResponse.m132376g()) {
                TContactDataList<ContactPersonInfo> tContactDataList = apiResponse.f125855c;
                if (tContactDataList.getResult() == 1) {
                    if (tContactDataList.getData() != null) {
                        allCount = tContactDataList.getData().getAllCount();
                    } else {
                        allCount = 0;
                    }
                    PersonalInfoViewModel.this.f93857h.postValue(Integer.valueOf(allCount));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$l */
    public class C24658l implements Observer<C32518b<TContactDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93888a;

        public C24658l(final LiveData val$attentionListSource) {
            this.f93888a = val$attentionListSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TContactDataList<ContactPersonInfo>> apiResponse) {
            int allCount;
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93858i.removeSource(this.f93888a);
            }
            if (apiResponse.m132376g()) {
                TContactDataList<ContactPersonInfo> tContactDataList = apiResponse.f125855c;
                if (tContactDataList.getResult() == 1) {
                    if (tContactDataList.getData() != null) {
                        allCount = tContactDataList.getData().getAllCount();
                    } else {
                        allCount = 0;
                    }
                    PersonalInfoViewModel.this.f93858i.postValue(Integer.valueOf(allCount));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$m */
    public class C24659m implements Observer<C32518b<UserStatistic>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93890a;

        public C24659m(final LiveData val$statisticSource) {
            this.f93890a = val$statisticSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<UserStatistic> apiResponse) {
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93867r = false;
                PersonalInfoViewModel.this.f93859j.removeSource(this.f93890a);
            }
            if (apiResponse.m132376g()) {
                PersonalInfoViewModel.this.f93859j.postValue(apiResponse.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$n */
    public class C24660n implements Observer<C32518b<TData<StatisticCount>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93892a;

        public C24660n(final LiveData val$statisticSource) {
            this.f93892a = val$statisticSource;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<StatisticCount>> apiResponse) {
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93868s = false;
                PersonalInfoViewModel.this.f93860k.removeSource(this.f93892a);
            }
            if (apiResponse.m132376g()) {
                TData<StatisticCount> tData = apiResponse.f125855c;
                if (tData.getResult() == 1 && tData.getData() != null) {
                    PersonalInfoViewModel.this.f93860k.postValue(tData.getData());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.mine.PersonalInfoViewModel$o */
    public class C24661o implements Observer<C32518b<ResponseResult<AttentionState>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f93894a;

        /* renamed from: b */
        public final /* synthetic */ UserProfile f93895b;

        public C24661o(final LiveData val$attentionStateSource, final UserProfile val$personalInfo) {
            this.f93894a = val$attentionStateSource;
            this.f93895b = val$personalInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<AttentionState>> apiResponse) {
            ResponseResult<AttentionState> responseResult;
            AttentionState data;
            if (!apiResponse.m132375f()) {
                PersonalInfoViewModel.this.f93861l.removeSource(this.f93894a);
            }
            if (apiResponse.m132376g() && (responseResult = apiResponse.f125855c) != null && responseResult.getResult() == 1 && (data = responseResult.getData()) != null) {
                PersonalInfoViewModel.this.f93861l.postValue(data);
                if (data.isFollower() && data.isFollowed()) {
                    C24207u.m98746M(PersonalInfoViewModel.this.getApplication()).m98838v(this.f93895b.getUid(), true);
                } else if (data.isFollower()) {
                    C24207u.m98746M(PersonalInfoViewModel.this.getApplication()).m98838v(this.f93895b.getUid(), false);
                } else {
                    C24207u.m98746M(PersonalInfoViewModel.this.getApplication()).m98846z0(this.f93895b.getUid(), this.f93895b.getPuid());
                }
                EventBus.getDefault().post(new C37258c());
            }
        }
    }

    /* renamed from: c0 */
    private boolean m100866c0() {
        return false;
    }

    /* renamed from: E0 */
    public static SelPersonInfo m100862E0(UserProfile personalInfo) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        ArrayList arrayList = new ArrayList();
        contactPersonInfo.setUid(personalInfo.getUid());
        contactPersonInfo.setPuid(personalInfo.getPuid());
        contactPersonInfo.setName(personalInfo.getName());
        contactPersonInfo.setDeptID(personalInfo.getFid());
        contactPersonInfo.setDept(personalInfo.getDept());
        contactPersonInfo.setPhone(personalInfo.getPhone());
        contactPersonInfo.setEmail(personalInfo.getEmail());
        arrayList.add(contactPersonInfo);
        selPersonInfo.addPersonList(arrayList);
        return selPersonInfo;
    }

    /* renamed from: a */
    public static /* synthetic */ BlackedPersonEntity m100863a(PersonalInfoViewModel personalInfoViewModel) {
        MediatorLiveData<UserProfile> mediatorLiveData = personalInfoViewModel.f93853d;
        if (mediatorLiveData != null && mediatorLiveData.getValue() != null) {
            return C33140i.m134546m(personalInfoViewModel.getApplication()).m134549j(personalInfoViewModel.f93853d.getValue().getPuid());
        }
        C6335d.m22919d().m23008u().mo22911w("TAG", "isShieldingMe doInBackground is null,return...");
        return null;
    }

    /* renamed from: z */
    private String m100883z(long count) {
        String str = count + "";
        if (count < 10000) {
            return str;
        }
        return new BigDecimal(count / 10000).setScale(1, 1).floatValue() + "万";
    }

    /* renamed from: A0 */
    public void m100885A0(String puid) {
        this.f93851b = puid;
    }

    /* renamed from: B */
    public String m100886B() {
        return this.f93851b;
    }

    /* renamed from: B0 */
    public void m100887B0(String uid) {
        this.f93852c = uid;
    }

    /* renamed from: C */
    public String m100888C() {
        return this.f93852c;
    }

    /* renamed from: C0 */
    public void m100889C0(Fragment fragment) {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            C40307a.m163716j().mo63301m(fragment.getContext(), value);
        }
    }

    /* renamed from: D */
    public MediatorLiveData<Integer> m100890D() {
        return this.f93857h;
    }

    /* renamed from: D0 */
    public boolean m100891D0() {
        UserProfile value = this.f93853d.getValue();
        return (value == null || value.getHiddenPhone() == 1) ? false : true;
    }

    /* renamed from: E */
    public String m100892E() {
        UserStatistic value = this.f93859j.getValue();
        return m100883z(value != null ? value.getNum16() : 0L);
    }

    /* renamed from: F */
    public MediatorLiveData<AttentionState> m100893F() {
        return this.f93861l;
    }

    /* renamed from: F0 */
    public List<UnitConfigInfo> m100894F0(List<Integer> unitList) {
        ArrayList arrayList = new ArrayList();
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            for (Integer num : unitList) {
                Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
                while (true) {
                    if (it.hasNext()) {
                        UnitConfigInfo next = it.next();
                        if (Integer.valueOf(next.getFid()).equals(num)) {
                            arrayList.add(next);
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: G */
    public String m100895G() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getPic();
        }
        return null;
    }

    /* renamed from: G0 */
    public void m100896G0(ChatCourseInfo courseInfo) {
        UserProfile value = this.f93853d.getValue();
        if (courseInfo != null) {
            C8761p.m33716b(getApplication()).m33718c(value.getUid(), value.getPuid(), courseInfo);
        }
    }

    /* renamed from: H */
    public String m100897H() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getDept();
        }
        return null;
    }

    /* renamed from: J */
    public MediatorLiveData<Integer> m100899J() {
        return this.f93858i;
    }

    /* renamed from: K */
    public String m100900K() {
        UserStatistic value = this.f93859j.getValue();
        return m100883z(value != null ? value.getNum17() : 0L);
    }

    /* renamed from: L */
    public String m100901L() {
        StatisticCount value = this.f93860k.getValue();
        return m100883z(value != null ? value.getTotalPraiseCount() : 0L);
    }

    /* renamed from: M */
    public MediatorLiveData<String> m100902M() {
        return this.f93856g;
    }

    /* renamed from: N */
    public String m100903N() {
        UserPositionAndWorkplace userPositionAndWorkplace;
        UserProfile value = this.f93853d.getValue();
        if (value == null || !m100866c0() || (userPositionAndWorkplace = value.getUserPositionAndWorkplace()) == null) {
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
        sb2.append(position.isEmpty() ? "" : " | ");
        sb2.append(workplace);
        return sb2.toString();
    }

    /* renamed from: O */
    public String m100904O() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getName();
        }
        return null;
    }

    /* renamed from: P */
    public String m100905P() {
        int role;
        UserProfile value = this.f93853d.getValue();
        if (value == null) {
            return null;
        }
        String value2 = m100909T().getValue() != null ? m100909T().getValue() : m100904O();
        if (value2 == null) {
            value2 = "";
        }
        String puid = C0112b.m563d() ? value.getPuid() : "";
        CurrentUserAuth currentUserAuthM66321e = C17116d.m66319d().m66321e();
        if (currentUserAuthM66321e != null && ((role = currentUserAuthM66321e.getRole()) == 1 || role == 2 || role == 5)) {
            puid = value.getPuid();
        }
        if (!C33960f.m137127c(puid)) {
            puid = "（" + puid + "）";
        }
        return value2 + puid;
    }

    /* renamed from: Q */
    public MediatorLiveData<UserProfile> m100906Q() {
        return this.f93853d;
    }

    /* renamed from: R */
    public String m100907R() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getPhone();
        }
        return null;
    }

    /* renamed from: S */
    public String m100908S() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getPuid();
        }
        return null;
    }

    /* renamed from: T */
    public MediatorLiveData<String> m100909T() {
        return this.f93864o;
    }

    /* renamed from: U */
    public LiveData<Boolean> m100910U() {
        return this.f93862m;
    }

    /* renamed from: V */
    public int m100911V() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            return value.getSex();
        }
        return -1;
    }

    /* renamed from: W */
    public MediatorLiveData<StatisticCount> m100912W() {
        return this.f93860k;
    }

    /* renamed from: X */
    public String m100913X() {
        UserProfile value = this.f93853d.getValue();
        if (value != null) {
            if (C0112b.m563d() || m100922i0()) {
                return value.getPuid();
            }
            return null;
        }
        if (C0112b.m563d() || m100922i0()) {
            return m100886B();
        }
        return null;
    }

    /* renamed from: Y */
    public MediatorLiveData<List<UserUnitClass>> m100914Y() {
        return this.f93855f;
    }

    /* renamed from: Z */
    public MediatorLiveData<UserUnit> m100915Z() {
        return this.f93854e;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m100916a0() throws NumberFormatException {
        int i11;
        UserUnitItem next;
        Unit next2;
        String str;
        List<Unit> fidDetailList;
        UserProfile value = this.f93853d.getValue();
        String string = null;
        if (value == null) {
            return null;
        }
        List<UserUnitItem> listM168635a = C41644b.m168635a(this.f93854e.getValue());
        if (this.f93853d.getValue().getFid() != null) {
            try {
                i11 = Integer.parseInt(this.f93853d.getValue().getFid());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            i11 = 0;
        }
        if (i11 == 0 && AccountManager.m97946E().m97969F().getFid() != null) {
            try {
                i11 = Integer.parseInt(AccountManager.m97946E().m97969F().getFid());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        if (listM168635a == null || listM168635a.isEmpty()) {
            next = null;
        } else {
            Iterator<UserUnitItem> it = listM168635a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getFid() == i11) {
                    break;
                }
            }
            if (next == null) {
                Collections.sort(listM168635a, new C24650d());
                next = listM168635a.get(0);
            }
            if (next != null && C33960f.m137127c(next.getName())) {
            }
        }
        if (next != null || !m100922i0() || (fidDetailList = this.f93854e.getValue().getFidDetailList()) == null || fidDetailList.isEmpty()) {
            next2 = null;
        } else if (i11 != 0) {
            Iterator<Unit> it2 = fidDetailList.iterator();
            while (it2.hasNext()) {
                next2 = it2.next();
                if (next2.getFid() == i11) {
                    break;
                }
            }
            next2 = null;
            if (next2 == null) {
                Collections.sort(fidDetailList, new C24651e());
                next2 = fidDetailList.get(0);
            }
        } else {
            next2 = null;
            if (next2 == null) {
            }
        }
        String str2 = "";
        if (next != null) {
            List<DeptDesc> deptDesc = value.getDeptDesc();
            if (deptDesc == null) {
                deptDesc = new ArrayList<>();
            }
            DeptDesc deptDescM100898I = m100898I(next.getFid() + "", deptDesc);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(!C33960f.m137127c(next.getName()) ? next.getName() : "");
            if (deptDescM100898I == null || C33960f.m137127c(deptDescM100898I.getDeptDesc())) {
                str = "";
            } else {
                str = " | " + deptDescM100898I.getDeptDesc();
            }
            sb2.append(str);
            string = sb2.toString();
        }
        if (string != null || next2 == null) {
            return string;
        }
        List<DeptDesc> deptDesc2 = value.getDeptDesc();
        if (deptDesc2 == null) {
            deptDesc2 = new ArrayList<>();
        }
        DeptDesc deptDescM100898I2 = m100898I(next2.getFid() + "", deptDesc2);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(!C33960f.m137127c(next2.getSchoolname()) ? next2.getSchoolname() : "");
        if (deptDescM100898I2 != null && !C33960f.m137127c(deptDescM100898I2.getDeptDesc())) {
            str2 = " | " + deptDescM100898I2.getDeptDesc();
        }
        sb3.append(str2);
        return sb3.toString();
    }

    /* renamed from: b0 */
    public MediatorLiveData<UserStatistic> m100917b0() {
        return this.f93859j;
    }

    /* renamed from: d0 */
    public boolean m100918d0() {
        UserProfile value = this.f93853d.getValue();
        return value != null && value.getSign_ban() == 1;
    }

    /* renamed from: f0 */
    public boolean m100919f0() {
        UserProfile value = this.f93853d.getValue();
        return value != null && value.getIsShield() == 1;
    }

    /* renamed from: g0 */
    public boolean m100920g0() {
        UserProfile value = this.f93853d.getValue();
        return value != null && value.getSign_rname() == 1;
    }

    /* renamed from: h0 */
    public boolean m100921h0() {
        UserProfile value = this.f93853d.getValue();
        return value != null && value.getStatus() == -1;
    }

    /* renamed from: j0 */
    public LiveData<Boolean> m100923j0() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.mine.y
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return PersonalInfoViewModel.m100863a(this.f93977a);
            }
        }).mo31205b(new C24649c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: n0 */
    public void m100926n0(int isFollower) {
        UserProfile value = this.f93853d.getValue();
        LiveData<C32518b<TContactDataList<ContactPersonInfo>>> liveDataM101029e = this.f93850a.m101029e(value.getPuid(), value.getUid(), isFollower, -1, 1, 20);
        if (isFollower == 1) {
            this.f93857h.addSource(liveDataM101029e, new C24657k(liveDataM101029e));
        } else if (isFollower == 0) {
            this.f93858i.addSource(liveDataM101029e, new C24658l(liveDataM101029e));
        }
    }

    /* renamed from: o0 */
    public void m100927o0() {
        UserProfile value = this.f93853d.getValue();
        LiveData<C32518b<ResponseResult<AttentionState>>> liveDataM101030f = this.f93850a.m101030f(value.getPuid(), value.getUid());
        this.f93861l.addSource(liveDataM101030f, new C24661o(liveDataM101030f, value));
    }

    /* renamed from: p0 */
    public void m100928p0() {
        UserProfile value = this.f93853d.getValue();
        this.f93856g.setValue(this.f93850a.m101043s(getApplication(), value.getPuid()));
        LiveData<C32518b<Result<String>>> liveDataM101033i = this.f93850a.m101033i(value.getPuid());
        this.f93856g.addSource(liveDataM101033i, new C24656j(liveDataM101033i, value));
    }

    /* renamed from: q0 */
    public LiveData<C32518b<TMsg<UserProfile>>> m100929q0() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<C32518b<TMsg<UserProfile>>> liveDataM101036l = this.f93850a.m101036l(AccountManager.m97946E().m97969F().getPuid(), this.f93851b, this.f93852c);
        mediatorLiveData.addSource(liveDataM101036l, new C24647a(mediatorLiveData, liveDataM101036l));
        return mediatorLiveData;
    }

    /* renamed from: r0 */
    public void m100930r0() {
        UserProfile value;
        String puid = this.f93851b;
        if (puid == null && (value = this.f93853d.getValue()) != null) {
            puid = value.getPuid();
        }
        this.f93850a.m101041q(getApplication(), puid).observeForever(new C24648b());
    }

    /* renamed from: s0 */
    public void m100931s0() {
        this.f93862m.addSource(C40780g.m165650i(this.f93851b, this.f93852c, null), new C24653g());
    }

    /* renamed from: t0 */
    public void m100933t0() {
        if (this.f93853d.getValue() == null || this.f93868s) {
            return;
        }
        this.f93868s = true;
        LiveData<C32518b<TData<StatisticCount>>> liveDataM101040p = this.f93850a.m101040p(AccountManager.m97946E().m97969F().getPuid(), this.f93853d.getValue().getPuid());
        this.f93860k.addSource(liveDataM101040p, new C24660n(liveDataM101040p));
    }

    /* renamed from: u0 */
    public void m100935u0() {
        if (this.f93866q) {
            return;
        }
        this.f93866q = true;
        LiveData<C32518b<ResponseResult<List<UserUnitClass>>>> liveDataM101037m = this.f93850a.m101037m(this.f93853d.getValue().getPuid());
        this.f93855f.addSource(liveDataM101037m, new C24655i(liveDataM101037m));
    }

    /* renamed from: v */
    public void m100936v(Fragment fragment, int requestCode) {
        UserProfile value = this.f93853d.getValue();
        AttentionState value2 = this.f93861l.getValue();
        if (value == null || value2 == null) {
            return;
        }
        C37752a.m155285b(fragment, value, !value2.isFollower(), requestCode);
    }

    /* renamed from: v0 */
    public void m100937v0() {
        UserProfile value = this.f93853d.getValue();
        if (value == null || this.f93865p) {
            return;
        }
        this.f93865p = true;
        this.f93854e.addSource(this.f93850a.m101038n(AccountManager.m97946E().m97969F().getPuid(), value.getPuid()), new C24654h());
    }

    /* renamed from: w0 */
    public void m100939w0() {
        if (this.f93853d.getValue() == null || this.f93867r) {
            return;
        }
        this.f93867r = true;
        LiveData<C32518b<UserStatistic>> liveDataM101039o = this.f93850a.m101039o(this.f93853d.getValue().getPuid());
        this.f93859j.addSource(liveDataM101039o, new C24659m(liveDataM101039o));
    }

    /* renamed from: x */
    public void m100940x(Fragment fragment) {
        UserProfile value = this.f93853d.getValue();
        String phone = value != null ? value.getPhone() : null;
        if (C33960f.m137127c(phone)) {
            return;
        }
        C0115e.m577a(getApplication(), phone);
        C6518a.m23605j(fragment.getContext(), C8207R.string.copy_success).m23623s();
    }

    /* renamed from: y */
    public void m100942y(Context context, InterfaceC26057a listener) {
        UserProfile value = this.f93853d.getValue();
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setEmail(value.getEmail());
        contactPersonInfo.setPhone(value.getPhone());
        contactPersonInfo.setName(value.getName());
        contactPersonInfo.setType(2);
        selPersonInfo.list_person.add((SelPersonInfo.ArrayListObj<ContactPersonInfo>) contactPersonInfo);
        new C8709e2(context, selPersonInfo, listener).m33066D();
    }

    /* renamed from: y0 */
    public void m100943y0(Fragment fragment) {
        UserProfile value = this.f93853d.getValue();
        if (value == null) {
            return;
        }
        C37752a.m155288e(fragment, m100862E0(value));
    }

    /* renamed from: z0 */
    public void m100944z0(Fragment fragment, int from, int from2, ChatCourseInfo courseInfo) {
        UserProfile value = this.f93853d.getValue();
        if (value == null) {
            return;
        }
        if (from == C10883e.f36859i) {
            fragment.getActivity().finish();
            return;
        }
        if (!C33960f.m137127c(value.getUid())) {
            if (from2 == C10883e.f36854f0) {
                m100896G0(courseInfo);
            }
            C37752a.m155286c(fragment.getContext(), value);
        } else {
            if (this.f93869t) {
                return;
            }
            this.f93869t = true;
            m100942y(fragment.getContext(), new C24652f());
        }
    }

    public PersonalInfoViewModel(@NonNull Application application) {
        super(application);
        this.f93850a = new C24686g();
        this.f93853d = new MediatorLiveData<>();
        this.f93854e = new MediatorLiveData<>();
        this.f93855f = new MediatorLiveData<>();
        this.f93856g = new MediatorLiveData<>();
        this.f93857h = new MediatorLiveData<>();
        this.f93858i = new MediatorLiveData<>();
        this.f93859j = new MediatorLiveData<>();
        this.f93860k = new MediatorLiveData<>();
        this.f93861l = new MediatorLiveData<>();
        this.f93862m = new MediatorLiveData<>();
        this.f93864o = new MediatorLiveData<>();
    }

    /* renamed from: A */
    public LiveData<C32518b<ResponseResult<String>>> m100884A(int signBan) {
        return this.f93850a.m101042r(AccountManager.m97946E().m97969F().getPuid(), this.f93853d.getValue().getPuid(), signBan);
    }

    /* renamed from: I */
    public DeptDesc m100898I(String fid, List<DeptDesc> deptDescList) {
        for (DeptDesc deptDesc : deptDescList) {
            if (Objects.equals(deptDesc.getFid(), fid)) {
                return deptDesc;
            }
        }
        return null;
    }

    /* renamed from: i0 */
    public boolean m100922i0() {
        CurrentUserAuth currentUserAuthM66321e = C17116d.m66319d().m66321e();
        if (currentUserAuthM66321e == null) {
            return false;
        }
        int role = currentUserAuthM66321e.getRole();
        if (role != 1 && role != 2 && role != 5) {
            return false;
        }
        return true;
    }

    /* renamed from: k0 */
    public boolean m100924k0() {
        List<Unit> fidDetailList;
        if (m100922i0()) {
            UserUnit value = this.f93854e.getValue();
            if (value != null) {
                fidDetailList = value.getFidDetailList();
            } else {
                fidDetailList = null;
            }
            if (fidDetailList != null && fidDetailList.size() > 1) {
                return true;
            }
            return false;
        }
        List<UserUnitItem> listM168635a = C41644b.m168635a(this.f93854e.getValue());
        if (listM168635a != null && listM168635a.size() > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: m0 */
    public boolean m100925m0() {
        MediatorLiveData<UserProfile> mediatorLiveDataM100906Q = m100906Q();
        if (mediatorLiveDataM100906Q != null && mediatorLiveDataM100906Q.getValue() != null) {
            return mediatorLiveDataM100906Q.getValue().isSmartService();
        }
        return false;
    }

    /* renamed from: t */
    public LiveData<C32518b<TMsg<String>>> m100932t(int status) {
        return this.f93850a.m101025a(AccountManager.m97946E().m97969F().getPuid(), this.f93853d.getValue().getPuid(), status);
    }

    /* renamed from: u */
    public LiveData<C32518b<TData<String>>> m100934u(int type) {
        C6335d.m22919d().m23008u().mo22909i(f93849u, "addOrRemoveToCareList = " + type);
        return this.f93850a.m101026b(AccountManager.m97946E().m97969F().getUid(), this.f93853d.getValue().getUid(), type);
    }

    /* renamed from: w */
    public LiveData<C32518b<TData<ResponseCareUserBean>>> m100938w() {
        C6335d.m22919d().m23008u().mo22909i(f93849u, "checkCareFormTuid...");
        return this.f93850a.m101027c(AccountManager.m97946E().m97969F().getUid(), this.f93852c);
    }

    /* renamed from: x0 */
    public LiveData<C32518b<TMsg<String>>> m100941x0(String puid) {
        return this.f93850a.m101025a(AccountManager.m97946E().m97969F().getPuid(), puid, 0);
    }
}
