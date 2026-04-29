package com.chaoxing.mobile.login.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8761p;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.ResponseStatus;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.main.branch.model.UserUnitItem;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.task.InterfaceC26057a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p1119yd.C41628a;
import p693js.C35189c;
import p744lj.C37471e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserViewModel extends AndroidViewModel {

    /* renamed from: a */
    public C37471e f60013a;

    /* renamed from: b */
    public MediatorLiveData<List<UserUnitItem>> f60014b;

    /* renamed from: c */
    public ArrayList<UserUnitItem> f60015c;

    /* renamed from: d */
    public MediatorLiveData<ResponseStatus<List<UserUnitClass>>> f60016d;

    /* renamed from: e */
    public Map<String, List<UserUnitClass>> f60017e;

    /* renamed from: f */
    public MediatorLiveData<TMsg<UserProfile>> f60018f;

    /* renamed from: g */
    public C24207u f60019g;

    /* renamed from: h */
    public C35189c f60020h;

    /* renamed from: i */
    public UserProfile f60021i;

    /* renamed from: j */
    public UserFlower f60022j;

    /* renamed from: k */
    public String f60023k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.UserViewModel$a */
    public class C16870a implements Observer<C32518b<TMsg<UserProfile>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f60024a;

        public C16870a(final LiveData val$liveData) {
            this.f60024a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<UserProfile>> response) {
            if (!response.m132375f()) {
                UserViewModel.this.f60018f.removeSource(this.f60024a);
                if (response.m132376g()) {
                    TMsg<UserProfile> tMsg = response.f125855c;
                    if (tMsg == null) {
                        tMsg = new TMsg<>();
                        tMsg.setErrorMsg(C41628a.m168537a(new ApiDataEmptyException()));
                    } else if (tMsg.getMsg() != null) {
                        UserViewModel.this.f60021i = tMsg.getMsg();
                    }
                    UserViewModel.this.f60018f.setValue(tMsg);
                    return;
                }
                if (response.m132373d()) {
                    TMsg tMsg2 = new TMsg();
                    tMsg2.setErrorMsg(C41628a.m168537a(response.f125856d));
                    UserViewModel.this.f60018f.setValue(tMsg2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.UserViewModel$b */
    public class C16871b implements Observer<C32518b<ResponseResult<UserUnit>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f60026a;

        public C16871b(final LiveData val$liveData) {
            this.f60026a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult<UserUnit>> response) {
            if (response.m132376g()) {
                ResponseResult<UserUnit> responseResult = response.f125855c;
                if (responseResult != null && responseResult.getResult() == 1) {
                    List listM65334t = UserViewModel.this.m65334t(responseResult.getData().getConfigList());
                    UserViewModel.this.f60015c.clear();
                    if (listM65334t != null && !listM65334t.isEmpty()) {
                        UserViewModel.this.f60015c.addAll(listM65334t);
                    }
                }
                UserViewModel.this.f60014b.removeSource(this.f60026a);
                UserViewModel.this.f60014b.setValue(UserViewModel.this.f60015c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.UserViewModel$c */
    public class C16872c implements Observer<C32518b<ResponseStatus<List<UserUnitClass>>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f60028a;

        public C16872c(final LiveData val$liveData) {
            this.f60028a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseStatus<List<UserUnitClass>>> response) {
            List<UserUnitClass> data;
            if (response.m132376g()) {
                ResponseStatus<List<UserUnitClass>> responseStatus = response.f125855c;
                UserViewModel.this.f60017e.clear();
                if (responseStatus != null && responseStatus.isStatus() && (data = responseStatus.getData()) != null && !data.isEmpty()) {
                    UserViewModel.this.f60017e.putAll(UserViewModel.this.m65325k(data));
                }
                UserViewModel.this.f60016d.removeSource(this.f60028a);
                UserViewModel.this.f60016d.setValue(responseStatus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.viewmodel.UserViewModel$d */
    public class RunnableC16873d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ UserProfile val$userProfile;

        public RunnableC16873d(final UserProfile val$userProfile) {
            this.val$userProfile = val$userProfile;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            UserViewModel.this.f60020h.m139917u0(this.val$userProfile, "insertLocal UserProfile");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: B */
    public int m65313B(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    /* renamed from: q */
    public SpannableString m65331q(Context context, boolean isMyAttent, String remark, String groupNames) {
        SpannableString spannableString;
        SpannableString spannableString2;
        if (isMyAttent) {
            if (C33960f.m137127c(remark) && C33960f.m137127c(groupNames)) {
                remark = context.getString(C8207R.string.make_group_default);
                spannableString = new SpannableString(remark);
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, remark.length(), 33);
            } else {
                if (C33960f.m137127c(remark) || C33960f.m137127c(groupNames)) {
                    spannableString2 = null;
                    if (C33960f.m137127c(remark)) {
                        if (C33960f.m137127c(groupNames)) {
                            remark = "";
                        } else {
                            remark = "备注、" + groupNames;
                            spannableString = new SpannableString(remark);
                            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 6, 33);
                        }
                    }
                } else {
                    String str = remark + "，" + groupNames;
                    spannableString2 = new SpannableString(str);
                    int length = remark.length();
                    spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), length + 1, length + 4, 33);
                    remark = str;
                }
                spannableString = spannableString2;
            }
        } else if (C33960f.m137127c(groupNames)) {
            remark = context.getString(C8207R.string.group_label);
            spannableString = new SpannableString(remark);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, remark.length(), 33);
        } else {
            spannableString = new SpannableString(groupNames);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF999999")), 0, 3, 33);
            remark = groupNames;
        }
        return spannableString != null ? spannableString : new SpannableString(remark);
    }

    /* renamed from: t */
    public final List<UserUnitItem> m65334t(List<UserUnitItem> items) {
        List<UnitConfigInfo> unitConfigInfos;
        if (items == null || (unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (UserUnitItem userUnitItem : items) {
            String showUserFids = userUnitItem.getShowUserFids();
            String[] strArrSplit = !C33960f.m137127c(showUserFids) ? showUserFids.split(",") : null;
            Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
            while (true) {
                if (it.hasNext()) {
                    if ((strArrSplit != null ? Arrays.binarySearch(strArrSplit, it.next().getFid() + "") : -1) >= 0) {
                        arrayList.add(userUnitItem);
                        break;
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: C */
    public void m65314C(UserProfile userProfile) {
        new Thread(new RunnableC16873d(userProfile)).start();
    }

    /* renamed from: D */
    public LiveData<C32518b<ResponseResult<AttentionState>>> m65315D(String followedUid, String followedPuid) {
        return this.f60013a.m154002i(followedUid, followedPuid);
    }

    /* renamed from: F */
    public void m65317F(Context context, int from, ChatCourseInfo courseInfo) {
        if (this.f60021i == null || from != C10883e.f36854f0 || courseInfo == null) {
            return;
        }
        C8761p.m33716b(context).m33718c(this.f60021i.getUid(), this.f60021i.getPuid(), courseInfo);
    }

    /* renamed from: I */
    public void m65320I(UserFlower userFlower) {
        this.f60022j = userFlower;
    }

    /* renamed from: J */
    public void m65321J(String userRemark) {
        this.f60023k = userRemark;
    }

    /* renamed from: K */
    public void m65322K(Context context, boolean isMyAttent, boolean isAttentMe) {
        if (isMyAttent) {
            this.f60019g.m98838v(this.f60021i.getUid(), isAttentMe);
        } else {
            this.f60019g.m98846z0(this.f60021i.getUid(), this.f60021i.getPuid());
        }
        C24183b.m98425j(context).m98442u(this.f60021i.getUid(), this.f60021i.getPuid(), isMyAttent, isAttentMe);
    }

    /* renamed from: L */
    public Account m65323L(UserProfile userProfile) {
        if (userProfile == null) {
            return null;
        }
        Account account = new Account();
        account.setUid(userProfile.getUid());
        account.setName(userProfile.getName());
        account.setSex(userProfile.getSex());
        account.setPic(userProfile.getPic());
        account.setFid(userProfile.getFid());
        account.setDept(userProfile.getDept());
        account.setRights((int) userProfile.getRights());
        account.setEmail(userProfile.getEmail());
        account.setPhone(userProfile.getPhone());
        account.setPuid(userProfile.getPuid());
        return account;
    }

    /* renamed from: j */
    public void m65324j(FragmentActivity activity, InterfaceC26057a listener) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setEmail(this.f60021i.getEmail());
        contactPersonInfo.setPhone(this.f60021i.getPhone());
        contactPersonInfo.setName(this.f60021i.getName());
        contactPersonInfo.setType(2);
        selPersonInfo.list_person.add((SelPersonInfo.ArrayListObj<ContactPersonInfo>) contactPersonInfo);
        new C8709e2(activity, selPersonInfo, listener).m33066D();
    }

    /* renamed from: k */
    public final Map<String, List<UserUnitClass>> m65325k(List<UserUnitClass> classList) {
        HashMap map = new HashMap();
        for (UserUnitClass userUnitClass : classList) {
            String schoolid = userUnitClass.getSchoolid();
            if (!C33960f.m137127c(userUnitClass.getGroup1Name()) || !C33960f.m137127c(userUnitClass.getGroup2Name()) || !C33960f.m137127c(userUnitClass.getGroup3Name())) {
                List arrayList = (List) map.get(schoolid);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        arrayList.add(userUnitClass);
                        break;
                    }
                    UserUnitClass userUnitClass2 = (UserUnitClass) it.next();
                    String group1Name = userUnitClass2.getGroup1Name();
                    String group2Name = userUnitClass2.getGroup2Name();
                    String group3Name = userUnitClass2.getGroup3Name();
                    if (TextUtils.equals(group1Name, userUnitClass.getGroup1Name()) && TextUtils.equals(group2Name, userUnitClass.getGroup2Name()) && TextUtils.equals(group3Name, userUnitClass.getGroup3Name())) {
                        break;
                    }
                }
                map.put(schoolid, arrayList);
            }
        }
        return map;
    }

    /* renamed from: l */
    public SelPersonInfo m65326l(UserProfile userProfile) {
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        ArrayList arrayList = new ArrayList();
        contactPersonInfo.setUid(userProfile.getUid());
        contactPersonInfo.setPuid(userProfile.getPuid());
        contactPersonInfo.setName(userProfile.getName());
        contactPersonInfo.setDeptID(userProfile.getFid());
        contactPersonInfo.setDept(userProfile.getDept());
        contactPersonInfo.setPhone(userProfile.getPhone());
        contactPersonInfo.setEmail(userProfile.getEmail());
        arrayList.add(contactPersonInfo);
        selPersonInfo.addPersonList(arrayList);
        return selPersonInfo;
    }

    /* renamed from: m */
    public MediatorLiveData<ResponseStatus<List<UserUnitClass>>> m65327m() {
        return this.f60016d;
    }

    /* renamed from: n */
    public HashMap<String, List<UserUnitClass>> m65328n() {
        HashMap<String, List<UserUnitClass>> map = new HashMap<>();
        ArrayList<UserUnitItem> arrayList = this.f60015c;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        Iterator<UserUnitItem> it = this.f60015c.iterator();
        while (it.hasNext()) {
            String str = it.next().getFid() + "";
            List<UserUnitClass> list = this.f60017e.get(str);
            if (list != null && !list.isEmpty()) {
                map.put(str, list);
            }
        }
        return map;
    }

    /* renamed from: o */
    public MediatorLiveData<TMsg<UserProfile>> m65329o() {
        return this.f60018f;
    }

    /* renamed from: p */
    public SpannableString m65330p(Context context, boolean isShowRemark, boolean isMyAttent) {
        if (isShowRemark) {
            this.f60023k = C35189c.m139842N(context).m139883Z(this.f60021i.getPuid());
        } else {
            this.f60023k = "";
        }
        return m65331q(context, isMyAttent, this.f60023k, m65338x(this.f60021i));
    }

    /* renamed from: r */
    public int m65332r(FragmentActivity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: s */
    public ArrayList<UserUnitItem> m65333s() {
        return this.f60015c;
    }

    /* renamed from: u */
    public MediatorLiveData<List<UserUnitItem>> m65335u() {
        return this.f60014b;
    }

    /* renamed from: v */
    public void m65336v(String puid) {
        LiveData<C32518b<ResponseStatus<List<UserUnitClass>>>> liveDataM153997d = this.f60013a.m153997d(puid);
        this.f60016d.addSource(liveDataM153997d, new C16872c(liveDataM153997d));
    }

    /* renamed from: w */
    public UserFlower m65337w() {
        return this.f60022j;
    }

    /* renamed from: y */
    public UserProfile m65339y() {
        return this.f60021i;
    }

    /* renamed from: z */
    public String m65340z() {
        return this.f60023k;
    }

    public UserViewModel(@NonNull Application application) {
        super(application);
        this.f60014b = new MediatorLiveData<>();
        this.f60015c = new ArrayList<>();
        this.f60016d = new MediatorLiveData<>();
        this.f60017e = new HashMap();
        this.f60018f = new MediatorLiveData<>();
        this.f60023k = "";
        this.f60013a = new C37471e();
        this.f60019g = C24207u.m98746M(application);
        this.f60020h = C35189c.m139842N(application);
    }

    /* renamed from: A */
    public void m65312A(String puid) {
        LiveData<C32518b<ResponseResult<UserUnit>>> liveDataM153999f = this.f60013a.m153999f(puid, AccountManager.m97946E().m97969F().getPuid());
        this.f60014b.addSource(liveDataM153999f, new C16871b(liveDataM153999f));
    }

    /* renamed from: E */
    public void m65316E(String puid, String uid) {
        LiveData<C32518b<TMsg<UserProfile>>> liveDataM153998e = this.f60013a.m153998e(AccountManager.m97946E().m97969F().getPuid(), puid, uid);
        this.f60018f.addSource(liveDataM153998e, new C16870a(liveDataM153998e));
    }

    /* renamed from: G */
    public LiveData<C32518b<TMsg<String>>> m65318G(String psuids, String status) {
        return this.f60013a.m154006m(AccountManager.m97946E().m97969F().getPuid(), psuids, status);
    }

    /* renamed from: H */
    public LiveData<C32518b<ResponseResult>> m65319H(String fpuid, String banState) {
        return this.f60013a.m154007n(AccountManager.m97946E().m97969F().getPuid(), fpuid, banState);
    }

    /* renamed from: x */
    public String m65338x(UserProfile userProfile) {
        List<PersonGroup> listM98809W;
        if (!C33960f.m137127c(userProfile.getUid())) {
            listM98809W = this.f60019g.m98811X(userProfile.getUid());
        } else if (!C33960f.m137127c(userProfile.getPuid())) {
            listM98809W = this.f60019g.m98809W(userProfile.getPuid());
        } else {
            listM98809W = null;
        }
        if (listM98809W == null || listM98809W.isEmpty()) {
            return null;
        }
        int size = listM98809W.size();
        String str = "";
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 == size - 1) {
                str = str + listM98809W.get(i11).getName();
            } else {
                str = str + listM98809W.get(i11).getName() + "、";
            }
        }
        return "分组：" + str;
    }
}
