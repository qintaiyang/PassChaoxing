package com.chaoxing.mobile.study.home.micro;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeAdapter;
import com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import m30.InterfaceC37621c;
import p1119yd.C41628a;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroInviteCodeHelper implements LifecycleOwner, PopupWindow.OnDismissListener, InterfaceC37621c {

    /* renamed from: i */
    public static final String f83450i = "000000";

    /* renamed from: b */
    public Activity f83452b;

    /* renamed from: c */
    public PopupWindow f83453c;

    /* renamed from: d */
    public SwipeRecyclerView f83454d;

    /* renamed from: e */
    public InviteCodeAdapter f83455e;

    /* renamed from: f */
    public View f83456f;

    /* renamed from: g */
    public InterfaceC22593c f83457g;

    /* renamed from: a */
    public LifecycleRegistry f83451a = new LifecycleRegistry(this);

    /* renamed from: h */
    public InviteCodeListener f83458h = new C22591a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper$a */
    public class C22591a implements InviteCodeListener {
        public C22591a() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: a */
        public boolean mo83583a(String message) {
            if (MicroInviteCodeHelper.this.f83453c == null) {
                return false;
            }
            MicroInviteCodeHelper.this.f83456f.setVisibility(8);
            C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, message).m23623s();
            return true;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: b */
        public void mo83584b(InviteCodeListener.Reason reason) {
            InviteCode inviteCodeM88299o = MicroInviteCodeHelper.this.f83455e.m88299o();
            InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(MicroInviteCodeHelper.this.f83452b);
            if (inviteCodeDataM88235p.getList() == null) {
                inviteCodeDataM88235p.setList(new ArrayList());
            }
            ArrayList arrayList = new ArrayList(inviteCodeDataM88235p.getList());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            InviteCode inviteCode = null;
            while (it.hasNext()) {
                InviteCode inviteCode2 = (InviteCode) it.next();
                if (Objects.equals(inviteCode2.getDwcode(), "000000")) {
                    it.remove();
                } else if (inviteCode2.getIsActive() == 1) {
                    arrayList2.add(inviteCode2);
                    it.remove();
                    inviteCode = inviteCode2;
                }
            }
            arrayList2.addAll(arrayList);
            ArrayList arrayList3 = new ArrayList(arrayList2);
            MicroInviteCodeHelper.this.f83456f.setVisibility(8);
            MicroInviteCodeHelper.this.f83455e.m88307w(arrayList3);
            if (inviteCode == null || inviteCode.getIsActive() != 1) {
                return;
            }
            if ((inviteCodeM88299o == null || !Objects.equals(inviteCode.getDwcode(), inviteCodeM88299o.getDwcode())) && MicroInviteCodeHelper.this.f83457g != null) {
                MicroInviteCodeHelper.this.f83457g.mo88603b(inviteCode);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper$b */
    public class C22592b implements Observer<C32518b<InviteCodeResult>> {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f83460a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper$b$a */
        public class a implements InterfaceC24070g0 {

            /* renamed from: a */
            public final /* synthetic */ InviteCode f83462a;

            public a(final InviteCode val$selectedCode) {
                this.f83462a = val$selectedCode;
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setInvitecode(this.f83462a.getDwcode());
                return true;
            }
        }

        public C22592b(final InviteCode val$code) {
            this.f83460a = val$code;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<InviteCodeResult> response) {
            if (response.m132375f()) {
                MicroInviteCodeHelper.this.f83456f.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                MicroInviteCodeHelper.this.f83455e.m88297A(null);
                MicroInviteCodeHelper.this.f83456f.setVisibility(8);
                InviteCodeResult inviteCodeResult = response.f125855c;
                InviteCodeResult inviteCodeResult2 = inviteCodeResult;
                int result = inviteCodeResult.getResult();
                if (result == 0) {
                    int errorCode = inviteCodeResult2.getErrorCode();
                    if (errorCode == -2) {
                        Account account = new Account();
                        account.setUid(inviteCodeResult2.getData().getNewfid() + "");
                        account.setDxfid(inviteCodeResult2.getData().getNewdxfid());
                        account.setSchoolname(inviteCodeResult2.getData().getNewfname());
                        InviteCodeManager.m88225n().m88229i(MicroInviteCodeHelper.this.f83452b, account, inviteCodeResult2.getData().getLoginid(), this.f83460a.getDwcode());
                        MicroInviteCodeHelper.this.f83453c.dismiss();
                        return;
                    }
                    if (errorCode == -3) {
                        C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, inviteCodeResult2.getErrorMsg()).m23623s();
                        MicroInviteCodeHelper.this.f83453c.dismiss();
                        AccountManager.m97946E().m98044x0();
                        return;
                    } else if (errorCode == -4) {
                        C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, inviteCodeResult2.getErrorMsg()).m23623s();
                        MicroInviteCodeHelper.this.f83453c.dismiss();
                        return;
                    } else {
                        String errorMsg = inviteCodeResult2.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "邀请码验证失败";
                        }
                        C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, errorMsg).m23623s();
                        return;
                    }
                }
                if (result == 1) {
                    AccountManager.m97946E().m98006X0(new a(inviteCodeResult2.getData().getHomeConfig()));
                    C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, response.f125855c.getMsg()).m23623s();
                    MicroInviteCodeHelper.this.f83453c.dismiss();
                    return;
                }
                if (result == 2) {
                    MicroInviteCodeHelper.this.f83453c.dismiss();
                    InviteCode homeConfig = inviteCodeResult2.getData().getHomeConfig();
                    if (homeConfig != null && homeConfig.getIsActive() == 1) {
                        InviteCodeManager.m88225n().m88227B(MicroInviteCodeHelper.this.f83452b, homeConfig, false);
                        if (MicroInviteCodeHelper.this.f83457g != null) {
                            MicroInviteCodeHelper.this.f83457g.mo88603b(this.f83460a);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (result == 3) {
                    AccountManager.m97946E().m97988O0();
                    return;
                } else {
                    if (result == 4) {
                        InviteCodeManager.m88225n().m88237r(MicroInviteCodeHelper.this.f83452b, inviteCodeResult2.getData());
                        MicroInviteCodeHelper.this.f83453c.dismiss();
                        return;
                    }
                    return;
                }
            }
            if (response.m132373d()) {
                MicroInviteCodeHelper.this.f83455e.m88297A(null);
                MicroInviteCodeHelper.this.f83456f.setVisibility(8);
                C6518a.m23606k(MicroInviteCodeHelper.this.f83452b, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.micro.MicroInviteCodeHelper$c */
    public interface InterfaceC22593c {
        /* renamed from: a */
        void mo88602a();

        /* renamed from: b */
        void mo88603b(InviteCode code);
    }

    /* renamed from: i */
    private void m90362i(List<InviteCode> codeList) {
        if (codeList == null || codeList.isEmpty()) {
            return;
        }
        Iterator<InviteCode> it = codeList.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getDwcode(), "000000")) {
                it.remove();
            }
        }
    }

    /* renamed from: k */
    private void m90363k(InviteCode code) {
        this.f83455e.m88297A(code);
        this.f83455e.notifyDataSetChanged();
        InviteCodeManager.m88225n().m88245z(this, code.getDwcode(), new C22592b(code));
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f83451a;
    }

    /* renamed from: h */
    public void m90364h() {
        PopupWindow popupWindow = this.f83453c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: j */
    public boolean m90365j() {
        PopupWindow popupWindow = this.f83453c;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: l */
    public void m90366l(InterfaceC22593c windowCallback) {
        this.f83457g = windowCallback;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f83455e.m88297A(null);
        InterfaceC22593c interfaceC22593c = this.f83457g;
        if (interfaceC22593c != null) {
            interfaceC22593c.mo88602a();
        }
        if (this.f83455e.m88303s()) {
            this.f83455e.m88308x(false);
            this.f83455e.notifyDataSetChanged();
        }
        this.f83451a.markState(Lifecycle.State.DESTROYED);
    }

    public MicroInviteCodeHelper(Activity activity) {
        this.f83452b = activity;
        View viewInflate = LayoutInflater.from(activity).inflate(C8207R.layout.pw_invite_code_list, (ViewGroup) null);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_invite_code);
        this.f83454d = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f83452b));
        View viewFindViewById = viewInflate.findViewById(C8207R.id.loading_transparent);
        this.f83456f = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f83454d.setOnItemClickListener(this);
        InviteCodeAdapter inviteCodeAdapter = new InviteCodeAdapter();
        this.f83455e = inviteCodeAdapter;
        this.f83454d.setAdapter(inviteCodeAdapter);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f83453c = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f83453c.setFocusable(true);
        this.f83453c.setBackgroundDrawable(new ColorDrawable(2130706432));
        this.f83453c.setOnDismissListener(this);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: bo.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicroInviteCodeHelper.m90356b(this.f3241a, view);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m90356b(MicroInviteCodeHelper microInviteCodeHelper, View view) {
        microInviteCodeHelper.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        microInviteCodeHelper.m90364h();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int position) {
        if (!CommonUtils.isFastClick()) {
            if (this.f83455e.m88303s()) {
                this.f83455e.m88308x(false);
                this.f83455e.notifyDataSetChanged();
            } else {
                InviteCode inviteCodeM88302r = this.f83455e.m88302r(position);
                if (inviteCodeM88302r.getIsActive() == 0) {
                    m90363k(inviteCodeM88302r);
                }
            }
        }
    }

    /* renamed from: m */
    public void m90367m(View v11) {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(this.f83452b);
        this.f83456f.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            arrayList.addAll(inviteCodeDataM88235p.getList());
            m90362i(arrayList);
        }
        C39620a.m160853a(this.f83453c, v11);
        this.f83455e.m88307w(arrayList);
        this.f83451a.markState(Lifecycle.State.RESUMED);
        InviteCodeManager.m88225n().m88228h(this, this.f83458h);
        InviteCodeManager.m88225n().m88238s(C8104e.m30969l().m30979m());
    }
}
