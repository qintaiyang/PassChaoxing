package com.chaoxing.mobile.study.home.mainpage2.home;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeAdapter;
import com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchActivity;
import com.chaoxing.mobile.study.home.invitecode.search.InviteHeader;
import com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import m30.InterfaceC37621c;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeHelperNew implements LifecycleOwner, PopupWindow.OnDismissListener, InterfaceC37621c {

    /* renamed from: k */
    public static final String f82729k = "000000";

    /* renamed from: b */
    public Activity f82731b;

    /* renamed from: c */
    public PopupWindow f82732c;

    /* renamed from: d */
    public SwipeRecyclerView f82733d;

    /* renamed from: e */
    public LinearLayoutManager f82734e;

    /* renamed from: f */
    public InviteCodeAdapter f82735f;

    /* renamed from: g */
    public View f82736g;

    /* renamed from: h */
    public InviteHeader f82737h;

    /* renamed from: i */
    public InterfaceC22439d f82738i;

    /* renamed from: a */
    public LifecycleRegistry f82730a = new LifecycleRegistry(this);

    /* renamed from: j */
    public InviteCodeListener f82739j = new C22437b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew$a */
    public class C22436a extends RecyclerView.OnScrollListener {
        public C22436a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            InviteCodeHelperNew.this.m89520q();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew$b */
    public class C22437b implements InviteCodeListener {
        public C22437b() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: a */
        public boolean mo83583a(String message) {
            if (InviteCodeHelperNew.this.f82732c == null) {
                return false;
            }
            InviteCodeHelperNew.this.f82736g.setVisibility(8);
            C6518a.m23606k(InviteCodeHelperNew.this.f82731b, message).m23623s();
            return true;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: b */
        public void mo83584b(InviteCodeListener.Reason reason) {
            InviteCode inviteCodeM88299o = InviteCodeHelperNew.this.f82735f.m88299o();
            InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(InviteCodeHelperNew.this.f82731b);
            if (inviteCodeDataM88235p.getList() == null) {
                inviteCodeDataM88235p.setList(new ArrayList());
            }
            ArrayList arrayList = new ArrayList(inviteCodeDataM88235p.getList());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            InviteCode inviteCode = null;
            while (it.hasNext()) {
                InviteCode inviteCode2 = (InviteCode) it.next();
                if (!Objects.equals(inviteCode2.getDwcode(), "000000") && inviteCode2.getIsActive() == 1) {
                    arrayList2.add(inviteCode2);
                    it.remove();
                    inviteCode = inviteCode2;
                }
            }
            arrayList2.addAll(arrayList);
            InviteCode inviteCodeM88203z = InviteCodeHelper.m88203z(arrayList2);
            if (inviteCode == null && inviteCodeM88203z.getIsActive() == 1) {
                inviteCodeM88203z.setIsActive(0);
            }
            arrayList2.add(0, inviteCodeM88203z);
            ArrayList arrayList3 = new ArrayList(arrayList2);
            InviteCodeHelperNew.this.f82736g.setVisibility(8);
            InviteCodeHelperNew.this.f82735f.m88307w(arrayList3);
            InviteCodeHelperNew.this.f82733d.post(new Runnable() { // from class: fn.d
                @Override // java.lang.Runnable
                public final void run() {
                    InviteCodeHelperNew.this.m89520q();
                }
            });
            if (inviteCode == null || inviteCode.getIsActive() != 1) {
                return;
            }
            if ((inviteCodeM88299o == null || !Objects.equals(inviteCode.getDwcode(), inviteCodeM88299o.getDwcode())) && InviteCodeHelperNew.this.f82738i != null) {
                InviteCodeHelperNew.this.f82738i.mo89528b(inviteCode);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew$c */
    public class C22438c implements InviteCodeHelper.InterfaceC22151l {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f82742a;

        public C22438c(final InviteCode val$code) {
            this.f82742a = val$code;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: a */
        public void mo88215a(boolean isCancel, String msg) {
            InviteCodeHelperNew.this.f82736g.setVisibility(8);
            InviteCodeHelperNew.this.f82735f.m88297A(null);
            if (!TextUtils.isEmpty(msg)) {
                C6518a.m23606k(InviteCodeHelperNew.this.f82731b, msg).m23623s();
            }
            if (isCancel) {
                InviteCodeHelperNew.this.f82732c.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: b */
        public void mo88216b(String msg) {
            InviteCodeHelperNew.this.f82736g.setVisibility(8);
            InviteCodeHelperNew.this.f82735f.m88297A(null);
            if (!TextUtils.isEmpty(msg)) {
                C6518a.m23606k(InviteCodeHelperNew.this.f82731b, msg).m23623s();
            }
            InviteCodeHelperNew.this.m89523o(this.f82742a);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: f */
        public void mo88217f() {
            InviteCodeHelperNew.this.f82736g.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        public void onSuccess() {
            InviteCodeHelperNew.this.f82736g.setVisibility(8);
            InviteCodeHelperNew.this.f82735f.m88297A(null);
            InviteCodeHelperNew.this.f82732c.dismiss();
            if (InviteCodeHelperNew.this.f82738i != null) {
                InviteCodeHelperNew.this.f82738i.mo89528b(this.f82742a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.home.InviteCodeHelperNew$d */
    public interface InterfaceC22439d {
        /* renamed from: a */
        void mo89527a();

        /* renamed from: b */
        void mo89528b(InviteCode code);

        /* renamed from: c */
        void mo89529c(InviteCode code);
    }

    /* renamed from: p */
    private void m89519p(InviteCode code) {
        this.f82735f.m88297A(code);
        this.f82735f.notifyDataSetChanged();
        InviteCodeHelper.m88175J((AppCompatActivity) this.f82731b, code, false, new C22438c(code));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m89520q() {
        int itemCount = this.f82733d.getAdapter().getItemCount() - 1;
        int iFindLastVisibleItemPosition = this.f82734e.findLastVisibleItemPosition() - this.f82734e.findFirstVisibleItemPosition();
        if (iFindLastVisibleItemPosition <= 0 || itemCount <= iFindLastVisibleItemPosition) {
            this.f82737h.setVisibility(8);
        } else {
            this.f82737h.setVisibility(0);
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f82730a;
    }

    /* renamed from: m */
    public void m89521m() {
        PopupWindow popupWindow = this.f82732c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: n */
    public boolean m89522n() {
        PopupWindow popupWindow = this.f82732c;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: o */
    public final void m89523o(InviteCode inviteCode) {
        this.f82732c.dismiss();
        inviteCode.setIsActive(1);
        InviteCodeManager.m88225n().m88227B(this.f82731b.getApplicationContext(), inviteCode, false);
        InterfaceC22439d interfaceC22439d = this.f82738i;
        if (interfaceC22439d != null) {
            interfaceC22439d.mo89529c(inviteCode);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f82735f.m88297A(null);
        InterfaceC22439d interfaceC22439d = this.f82738i;
        if (interfaceC22439d != null) {
            interfaceC22439d.mo89527a();
        }
        if (this.f82735f.m88303s()) {
            this.f82735f.m88308x(false);
            this.f82735f.notifyDataSetChanged();
        }
        this.f82730a.markState(Lifecycle.State.DESTROYED);
    }

    /* renamed from: r */
    public void m89524r(InterfaceC22439d windowCallback) {
        this.f82738i = windowCallback;
    }

    public InviteCodeHelperNew(Activity activity) {
        this.f82731b = activity;
        View viewInflate = LayoutInflater.from(activity).inflate(C8207R.layout.pw_invite_code_list, (ViewGroup) null);
        this.f82737h = (InviteHeader) viewInflate.findViewById(C8207R.id.view_invite_header);
        this.f82733d = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_invite_code);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f82731b);
        this.f82734e = linearLayoutManager;
        this.f82733d.setLayoutManager(linearLayoutManager);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.loading_transparent);
        this.f82736g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f82733d.setOnItemClickListener(this);
        InviteCodeAdapter inviteCodeAdapter = new InviteCodeAdapter();
        this.f82735f = inviteCodeAdapter;
        this.f82733d.setAdapter(inviteCodeAdapter);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f82732c = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f82732c.setFocusable(true);
        this.f82732c.setBackgroundDrawable(new ColorDrawable(2130706432));
        this.f82732c.setOnDismissListener(this);
        this.f82733d.addOnScrollListener(new C22436a());
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: fn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteCodeHelperNew.m89508b(this.f127348a, view);
            }
        });
        this.f82737h.setOnClickListener(new View.OnClickListener() { // from class: fn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteCodeHelperNew.m89509c(this.f127349a, view);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m89508b(InviteCodeHelperNew inviteCodeHelperNew, View view) {
        inviteCodeHelperNew.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        inviteCodeHelperNew.m89521m();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: c */
    public static /* synthetic */ void m89509c(InviteCodeHelperNew inviteCodeHelperNew, View view) {
        inviteCodeHelperNew.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Intent intent = new Intent(inviteCodeHelperNew.f82731b, (Class<?>) InviteCodeSearchActivity.class);
        intent.putExtra("from", 2);
        inviteCodeHelperNew.f82731b.startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int position) {
        if (!CommonUtils.isFastClick()) {
            if (this.f82735f.m88303s()) {
                this.f82735f.m88308x(false);
                this.f82735f.notifyDataSetChanged();
                return;
            }
            InviteCode inviteCodeM88302r = this.f82735f.m88302r(position);
            if (inviteCodeM88302r.getIsActive() == 0) {
                if (Objects.equals(inviteCodeM88302r.getDwcode(), "000000")) {
                    PopupWindow popupWindow = this.f82732c;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    Activity activity = this.f82731b;
                    if (activity != null && !activity.isFinishing()) {
                        this.f82731b.onBackPressed();
                        return;
                    }
                    return;
                }
                m89519p(inviteCodeM88302r);
            }
        }
    }

    /* renamed from: s */
    public void m89525s(View v11) {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(this.f82731b);
        this.f82736g.setVisibility(8);
        ArrayList arrayList = new ArrayList();
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            arrayList.addAll(inviteCodeDataM88235p.getList());
        }
        arrayList.add(0, InviteCodeHelper.m88203z(arrayList));
        C39620a.m160853a(this.f82732c, v11);
        this.f82735f.m88307w(arrayList);
        this.f82733d.post(new Runnable() { // from class: fn.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f127350a.m89520q();
            }
        });
        this.f82730a.markState(Lifecycle.State.RESUMED);
        InviteCodeManager.m88225n().m88228h(this, this.f82739j);
        InviteCodeManager.m88225n().m88238s(C8104e.m30969l().m30979m());
    }
}
