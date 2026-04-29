package com.chaoxing.mobile.login.viewmodel;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import ax.C2815a;
import com.chaoxing.mobile.login.InterfaceC16763k;
import com.chaoxing.mobile.login.personalInfo.PhoneEditResult;
import com.chaoxing.mobile.login.personalInfo.ReponseResult;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.login.personalInfo.UnitItem;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
import p1063wv.C41243d;
import p744lj.C37469c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonViewModel extends ViewModel {

    /* renamed from: a */
    public C37469c f59983a = new C37469c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$a */
    public class C16862a implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ String f59984a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f59985b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$a$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setName(C16862a.this.f59984a);
                return true;
            }
        }

        public C16862a(final String val$newName, final MutableLiveData val$data) {
            this.f59984a = val$newName;
            this.f59985b = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
            }
            this.f59985b.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$b */
    public class C16863b implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ int f59988a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f59989b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$b$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setSex(C16863b.this.f59988a);
                return true;
            }
        }

        public C16863b(final int val$sex, final MutableLiveData val$data) {
            this.f59988a = val$sex;
            this.f59989b = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
            }
            this.f59989b.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$c */
    public class C16864c implements Observer<ResponseResult> {

        /* renamed from: a */
        public final /* synthetic */ String f59992a;

        /* renamed from: b */
        public final /* synthetic */ MutableLiveData f59993b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$c$a */
        public class a implements InterfaceC24070g0 {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setDept(C16864c.this.f59992a);
                return true;
            }
        }

        public C16864c(final String val$description, final MutableLiveData val$data) {
            this.f59992a = val$description;
            this.f59993b = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ResponseResult result) {
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a());
            }
            this.f59993b.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$d */
    public class C16865d implements Observer<TMsg<String>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f59996a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$d$a */
        public class a implements InterfaceC24070g0 {

            /* renamed from: a */
            public final /* synthetic */ TMsg f59998a;

            public a(final TMsg val$result) {
                this.f59998a = val$result;
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setPic((String) this.f59998a.getMsg());
                return true;
            }
        }

        public C16865d(final MutableLiveData val$data) {
            this.f59996a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> result) {
            if (result.getResult() == 1) {
                AccountManager.m97946E().m98006X0(new a(result));
            }
            this.f59996a.setValue(result);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$e */
    public class C16866e implements InterfaceC16763k {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC16763k f60000a;

        public C16866e(final InterfaceC16763k val$listener) {
            this.f60000a = val$listener;
        }

        @Override // com.chaoxing.mobile.login.InterfaceC16763k
        /* renamed from: a */
        public void mo64972a(int per) {
            InterfaceC16763k interfaceC16763k = this.f60000a;
            if (interfaceC16763k != null) {
                interfaceC16763k.mo64972a(per);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$f */
    public class C16867f implements Observer<C32518b<ResponseResult>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f60002a;

        public C16867f(final MutableLiveData val$data) {
            this.f60002a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult> response) {
            if (response == null || !response.m132376g()) {
                return;
            }
            this.f60002a.setValue(response.f125855c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$g */
    public class C16868g implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f60004a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$g$a */
        public class a extends C2815a<List<UnitItem>> {
            public a() {
            }
        }

        public C16868g(final MutableLiveData val$data) {
            this.f60004a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> response) {
            if (response.m132376g()) {
                String str = response.f125855c;
                ResponseResult responseResult = new ResponseResult();
                if (!C33960f.m137127c(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        int i11 = jSONObject.getInt("result");
                        responseResult.setResult(i11);
                        if (i11 == 1) {
                            Collection arrayList = (List) C41243d.m166798a().m107936s(jSONObject.optString("loginInfoList"), new a().m2969g());
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            responseResult.setData(arrayList);
                        } else {
                            responseResult.setErrorMsg(jSONObject.optString("msg"));
                        }
                        this.f60004a.setValue(responseResult);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.viewmodel.PersonViewModel$h */
    public class C16869h implements Observer<C32518b<ResponseResult>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f60007a;

        public C16869h(final MutableLiveData val$data) {
            this.f60007a = val$data;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<ResponseResult> response) {
            if (response.m132376g()) {
                this.f60007a.setValue(response.f125855c);
            }
        }
    }

    /* renamed from: a */
    public LiveData<ReponseResult> m65275a(Context context, String url) {
        return this.f59983a.m153966b(context, url);
    }

    /* renamed from: b */
    public LiveData<ResponseResult> m65276b(LifecycleOwner owner, UnitItem unitItem) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String originalUname = unitItem.getOriginalUname();
        if (originalUname == null) {
            originalUname = "";
        }
        this.f59983a.m153967c(accountM97969F.getPuid(), unitItem.getFid() + "", originalUname).observe(owner, new C16867f(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: c */
    public LiveData<ResponseResult> m65277c(LifecycleOwner owner) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f59983a.m153968d(AccountManager.m97946E().m97969F().getPuid()).observe(owner, new C16868g(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: d */
    public LiveData<ResponseResult> m65278d() {
        return this.f59983a.m153970f();
    }

    /* renamed from: f */
    public LiveData<ResponseResult> m65280f(LifecycleOwner owner, String id2) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f59983a.m153974j(id2, AccountManager.m97946E().m97969F().getPuid()).observe(owner, new C16869h(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: g */
    public LiveData<C32518b<ResponseResult>> m65281g(UnitItem unit) {
        return this.f59983a.m153975k(unit.getId());
    }

    /* renamed from: h */
    public LiveData<TMsg<String>> m65282h(String filePath, LifecycleOwner owner, InterfaceC16763k listener) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f59983a.m153976l(AccountManager.m97946E().m97969F().getUid(), filePath, new C16866e(listener)).observe(owner, new C16865d(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: i */
    public LiveData<ResponseResult> m65283i(String description, LifecycleOwner owner) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        HashMap map = new HashMap();
        map.put("uid", accountM97969F.getUid());
        map.put("dept", description);
        this.f59983a.m153978n(map).observe(owner, new C16864c(description, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: j */
    public LiveData<ResponseResult> m65284j(String newName, LifecycleOwner owner) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        HashMap map = new HashMap();
        map.put("uid", accountM97969F.getUid());
        map.put("name", newName);
        this.f59983a.m153978n(map).observe(owner, new C16862a(newName, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: k */
    public LiveData<PhoneEditResult> m65285k(Context context, String countrycode, String phone, String rcode) {
        return this.f59983a.m153977m(context, countrycode, phone, rcode);
    }

    /* renamed from: l */
    public LiveData<ResponseResult> m65286l(int sex, LifecycleOwner owner) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        HashMap map = new HashMap();
        map.put("uid", accountM97969F.getUid());
        map.put("sex", sex + "");
        this.f59983a.m153978n(map).observe(owner, new C16863b(sex, mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e */
    public LiveData<ResponseResult<UnitAccountData>> m65279e() {
        return this.f59983a.m153972h(AccountManager.m97946E().m97969F().getPuid());
    }
}
