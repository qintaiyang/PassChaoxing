package com.chaoxing.mobile.study.home.invitecode;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeAdapter;
import com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeRestoreActivity;
import com.chaoxing.mobile.study.home.invitecode.search.InviteCodeSearchActivity;
import com.chaoxing.mobile.study.home.invitecode.search.InviteHeader;
import com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import ie.C33969o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import jm.C35165e;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import p1063wv.C41243d;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeHelper implements LifecycleOwner {

    /* renamed from: q */
    public static final String f81631q = "000000";

    /* renamed from: b */
    public Fragment f81633b;

    /* renamed from: c */
    public PopupWindow f81634c;

    /* renamed from: d */
    public SwipeRecyclerView f81635d;

    /* renamed from: e */
    public LinearLayoutManager f81636e;

    /* renamed from: f */
    public InviteCodeAdapter f81637f;

    /* renamed from: g */
    public View f81638g;

    /* renamed from: h */
    public View f81639h;

    /* renamed from: i */
    public InviteHeader f81640i;

    /* renamed from: j */
    public InviteCode f81641j;

    /* renamed from: k */
    public InterfaceC22150k f81642k;

    /* renamed from: a */
    public LifecycleRegistry f81632a = new LifecycleRegistry(this);

    /* renamed from: l */
    public InterfaceC37626h f81643l = new C22144e();

    /* renamed from: m */
    public InterfaceC37623e f81644m = new C22145f();

    /* renamed from: n */
    public InviteCodeListener f81645n = new C22146g();

    /* renamed from: o */
    public PopupWindow.OnDismissListener f81646o = new C22147h();

    /* renamed from: p */
    public InterfaceC37621c f81647p = new C22148i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$a */
    public class C22140a implements Observer<C32518b<Data>> {

        /* renamed from: a */
        public final /* synthetic */ String f81648a;

        public C22140a(final String val$inviteCode) {
            this.f81648a = val$inviteCode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data> response) {
            if (response.m132375f()) {
                InviteCodeHelper.this.f81638g.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                InviteCodeHelper.this.f81638g.setVisibility(8);
                if (response.f125855c.getResult() == 1) {
                    C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), response.f125855c.getMsg()).m23623s();
                    InviteCodeManager.m88225n().m88233m(InviteCodeHelper.this.f81633b.getContext(), this.f81648a);
                    InviteCodeHelper.this.m88199u();
                    return;
                }
                C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), response.f125855c.getErrorMsg()).m23623s();
                return;
            }
            if (response.m132373d()) {
                InviteCodeHelper.this.f81638g.setVisibility(8);
                C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), C33969o.m137222a(InviteCodeHelper.this.f81633b.getContext(), response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$b */
    public class C22141b extends RecyclerView.OnScrollListener {
        public C22141b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            InviteCodeHelper.this.m88178M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$c */
    public class C22142c implements InviteCodeAdapter.InterfaceC22176b {
        public C22142c() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.p251ui.InviteCodeAdapter.InterfaceC22176b
        /* renamed from: a */
        public void mo88212a(String inviteCode) {
            InviteCodeHelper.this.m88210x(inviteCode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$d */
    public class ViewOnClickListenerC22143d implements View.OnClickListener {
        public ViewOnClickListenerC22143d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InviteCodeHelper.this.f81634c.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$e */
    public class C22144e implements InterfaceC37626h {

        /* renamed from: a */
        public Paint f81653a = new Paint();

        public C22144e() {
        }

        /* renamed from: b */
        private C37627i m88213b(String menu, int backgroundColor) {
            this.f81653a.setTextSize(C6514d.m23595d(InviteCodeHelper.this.f81633b.getContext(), 14.0f));
            return new C37627i(InviteCodeHelper.this.f81633b.getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(14).m154677z((int) (((int) this.f81653a.measureText(menu)) + C6514d.m23592a(InviteCodeHelper.this.f81633b.getContext(), 24.0f))).m154666o(-1);
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            InviteCode inviteCodeM88302r;
            if (InviteCodeHelper.this.f81637f == null || InviteCodeHelper.this.f81633b == null || !InviteCodeHelper.this.f81633b.isAdded() || (inviteCodeM88302r = InviteCodeHelper.this.f81637f.m88302r(position)) == null || inviteCodeM88302r.getCanDel() != 1 || InviteCodeHelper.m88171C(inviteCodeM88302r)) {
                return;
            }
            rightMenu.m154641a(m88213b("删除", InviteCodeHelper.this.f81633b.getResources().getColor(C8207R.color.common_delete)));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$f */
    public class C22145f implements InterfaceC37623e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$f$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ InviteCode f81656a;

            public a(final InviteCode val$code) {
                this.f81656a = val$code;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                InviteCodeHelper.this.m88210x(this.f81656a.getDwcode());
            }
        }

        public C22145f() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            InviteCode inviteCodeM88302r;
            if (CommonUtils.isFastClick()) {
                return;
            }
            if (InviteCodeHelper.this.f81637f != null && (inviteCodeM88302r = InviteCodeHelper.this.f81637f.m88302r(position)) != null) {
                DialogC8106g dialogC8106g = new DialogC8106g(InviteCodeHelper.this.f81633b.getContext());
                dialogC8106g.m31017B("确认删除此邀请码？");
                dialogC8106g.m31026K(C25727R.string.delete, new a(inviteCodeM88302r));
                dialogC8106g.m31021F(R.string.cancel, null);
                dialogC8106g.setCanceledOnTouchOutside(false);
                dialogC8106g.show();
            }
            menuBridge.m154649a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$g */
    public class C22146g implements InviteCodeListener {
        public C22146g() {
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: a */
        public boolean mo83583a(String message) {
            if (InviteCodeHelper.this.f81634c == null) {
                return false;
            }
            InviteCodeHelper.this.f81638g.setVisibility(8);
            C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), message).m23623s();
            return true;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeListener
        /* renamed from: b */
        public void mo83584b(InviteCodeListener.Reason reason) {
            InviteCode inviteCodeM88299o;
            InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(InviteCodeHelper.this.f81633b.getContext());
            if (inviteCodeDataM88235p != null) {
                if (inviteCodeDataM88235p.getHasDelete() == 1) {
                    InviteCodeHelper.this.m88199u();
                } else {
                    InviteCodeHelper.this.m88174I();
                }
            }
            if (InviteCodeHelper.this.f81637f != null) {
                inviteCodeM88299o = InviteCodeHelper.this.f81637f.m88299o();
            } else {
                inviteCodeM88299o = null;
            }
            if (inviteCodeDataM88235p.getList() == null) {
                inviteCodeDataM88235p.setList(new ArrayList());
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(inviteCodeDataM88235p.getList());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InviteCode inviteCode = (InviteCode) it.next();
                if (Objects.equals(inviteCode.getDwcode(), "000000")) {
                    if (MainPageConfigManager.m89117n() == 2) {
                        arrayList2.add(0, inviteCode);
                    }
                    it.remove();
                } else if (inviteCode.getIsActive() == 1) {
                    arrayList2.add(inviteCode);
                    it.remove();
                }
            }
            arrayList2.addAll(arrayList);
            if (MainPageConfigManager.m89117n() == 2) {
                arrayList2.add(0, InviteCodeHelper.m88203z(arrayList2));
            }
            ArrayList<InviteCode> arrayList3 = new ArrayList(arrayList2);
            InviteCodeHelper.this.f81638g.setVisibility(8);
            if (InviteCodeHelper.this.f81637f != null) {
                InviteCodeHelper.this.f81637f.m88307w(arrayList3);
                InviteCodeHelper.this.f81635d.post(new Runnable() { // from class: com.chaoxing.mobile.study.home.invitecode.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        InviteCodeHelper.this.m88178M();
                    }
                });
            }
            if (MainPageConfigManager.m89117n() != 2) {
                for (InviteCode inviteCode2 : arrayList3) {
                    if (inviteCode2.getIsActive() == 1) {
                        if (inviteCodeM88299o == null || !Objects.equals(inviteCode2.getDwcode(), inviteCodeM88299o.getDwcode())) {
                            InviteCodeHelper.this.m88206F(inviteCode2);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$h */
    public class C22147h implements PopupWindow.OnDismissListener {
        public C22147h() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            InviteCodeHelper.this.f81641j = null;
            InviteCodeHelper.this.f81637f.m88297A(null);
            if (InviteCodeHelper.this.f81642k != null) {
                InviteCodeHelper.this.f81642k.mo83589a();
            }
            if (InviteCodeHelper.this.f81637f.m88303s()) {
                InviteCodeHelper.this.f81637f.m88308x(false);
                InviteCodeHelper.this.f81637f.notifyDataSetChanged();
            }
            InviteCodeHelper.this.f81632a.markState(Lifecycle.State.DESTROYED);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$i */
    public class C22148i implements InterfaceC37621c {
        public C22148i() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            if (!CommonUtils.isFastClick()) {
                if (InviteCodeHelper.this.f81637f.m88303s()) {
                    InviteCodeHelper.this.f81637f.m88308x(false);
                    InviteCodeHelper.this.f81637f.notifyDataSetChanged();
                    return;
                }
                InviteCode inviteCodeM88302r = InviteCodeHelper.this.f81637f.m88302r(position);
                if (inviteCodeM88302r != null) {
                    if (inviteCodeM88302r.getIsActive() == 1) {
                        InviteCodeHelper.this.f81634c.dismiss();
                        if (!Objects.equals(inviteCodeM88302r.getDwcode(), "000000")) {
                            InviteCodeHelper.m88200v(inviteCodeM88302r);
                            InviteCodeHelper.this.m88206F(inviteCodeM88302r);
                            return;
                        }
                        return;
                    }
                    if (!Objects.equals(inviteCodeM88302r.getDwcode(), "000000")) {
                        InviteCodeHelper.this.m88176K(inviteCodeM88302r);
                    } else {
                        InviteCodeHelper.this.f81634c.dismiss();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$j */
    public class C22149j implements InterfaceC22151l {

        /* renamed from: a */
        public final /* synthetic */ InviteCode f81661a;

        public C22149j(final InviteCode val$code) {
            this.f81661a = val$code;
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: a */
        public void mo88215a(boolean isCancel, String msg) {
            InviteCodeHelper.this.f81638g.setVisibility(8);
            InviteCodeHelper.this.f81641j = null;
            InviteCodeHelper.this.f81637f.m88297A(null);
            if (!TextUtils.isEmpty(msg)) {
                C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), msg).m23623s();
            }
            if (isCancel) {
                InviteCodeHelper.this.f81634c.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: b */
        public void mo88216b(String msg) {
            InviteCodeHelper.this.f81638g.setVisibility(8);
            InviteCodeHelper.this.f81641j = null;
            InviteCodeHelper.this.f81637f.m88297A(null);
            if (!TextUtils.isEmpty(msg)) {
                C6518a.m23606k(InviteCodeHelper.this.f81633b.getContext(), msg).m23623s();
            }
            InviteCodeHelper.this.m88173G(this.f81661a);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        /* renamed from: f */
        public void mo88217f() {
            InviteCodeHelper.this.f81638g.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper.InterfaceC22151l
        public void onSuccess() {
            InviteCodeHelper.this.f81638g.setVisibility(8);
            InviteCodeHelper.this.f81641j = null;
            InviteCodeHelper.this.f81637f.m88297A(null);
            InviteCodeHelper.this.f81634c.dismiss();
            InviteCodeHelper.this.m88206F(this.f81661a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$k */
    public interface InterfaceC22150k {
        /* renamed from: a */
        void mo83589a();

        /* renamed from: b */
        void mo83590b(InviteCode code);

        /* renamed from: c */
        void mo83591c(InviteCode code);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper$l */
    public interface InterfaceC22151l {
        /* renamed from: a */
        void mo88215a(boolean isCancel, String msg);

        /* renamed from: b */
        void mo88216b(String msg);

        /* renamed from: f */
        void mo88217f();

        void onSuccess();
    }

    /* renamed from: C */
    public static boolean m88171C(InviteCode inviteCode) {
        return inviteCode != null && Objects.equals(inviteCode.getDwcode(), "000000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void m88173G(InviteCode inviteCode) {
        this.f81634c.dismiss();
        inviteCode.setIsActive(1);
        InviteCodeManager.m88225n().m88227B(this.f81633b.getContext().getApplicationContext(), inviteCode, false);
        InterfaceC22150k interfaceC22150k = this.f81642k;
        if (interfaceC22150k != null) {
            interfaceC22150k.mo83591c(inviteCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m88174I() {
        View view;
        Fragment fragment = this.f81633b;
        if (fragment == null || !fragment.isAdded() || (view = this.f81639h) == null) {
            return;
        }
        this.f81635d.m131418p(view);
        this.f81639h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M */
    public void m88178M() {
        int itemCount = this.f81635d.getAdapter().getItemCount() - 1;
        int iFindLastVisibleItemPosition = this.f81636e.findLastVisibleItemPosition() - this.f81636e.findFirstVisibleItemPosition();
        if (iFindLastVisibleItemPosition <= 0 || itemCount <= iFindLastVisibleItemPosition) {
            this.f81640i.setVisibility(8);
        } else {
            this.f81640i.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void m88199u() {
        Fragment fragment = this.f81633b;
        if (fragment != null && fragment.isAdded() && this.f81639h == null) {
            View viewInflate = LayoutInflater.from(this.f81633b.getContext()).inflate(C8207R.layout.footer_invite_code_delete_list, (ViewGroup) null);
            this.f81639h = viewInflate;
            viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
            this.f81639h.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.invitecode.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InviteCodeHelper.m88183e(this.f81680a, view);
                }
            });
            this.f81635d.m131409b(this.f81639h);
        }
    }

    /* renamed from: w */
    public static void m88201w(List<InviteCode> codeList) {
        if (codeList != null) {
            try {
                if (codeList.isEmpty()) {
                    return;
                }
                Iterator<InviteCode> it = codeList.iterator();
                while (it.hasNext()) {
                    if (it.next().getIsActive() == 1) {
                        return;
                    }
                }
                codeList.get(0).setIsActive(1);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: y */
    public static void m88202y(List<InviteCode> codeList, boolean clearActive) {
        if (codeList == null || codeList.isEmpty()) {
            return;
        }
        Iterator<InviteCode> it = codeList.iterator();
        while (it.hasNext()) {
            InviteCode next = it.next();
            if (Objects.equals(next.getDwcode(), "000000")) {
                it.remove();
            } else if (clearActive) {
                next.setIsActive(0);
            }
        }
    }

    /* renamed from: z */
    public static InviteCode m88203z(List<InviteCode> codeList) {
        InviteCode inviteCode = null;
        if (codeList != null && !codeList.isEmpty()) {
            Iterator<InviteCode> it = codeList.iterator();
            while (it.hasNext()) {
                InviteCode next = it.next();
                if (Objects.equals(next.getDwcode(), "000000")) {
                    it.remove();
                    inviteCode = next;
                }
            }
        }
        if (inviteCode != null) {
            return inviteCode;
        }
        InviteCode inviteCode2 = new InviteCode();
        inviteCode2.setDwcode("000000");
        inviteCode2.setDisplayname("首页");
        inviteCode2.isExistCode = false;
        return inviteCode2;
    }

    /* renamed from: B */
    public void m88204B() {
        PopupWindow popupWindow = this.f81634c;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    /* renamed from: D */
    public boolean m88205D() {
        PopupWindow popupWindow = this.f81634c;
        return popupWindow != null && popupWindow.isShowing();
    }

    /* renamed from: F */
    public final void m88206F(InviteCode inviteCode) {
        InterfaceC22150k interfaceC22150k = this.f81642k;
        if (interfaceC22150k != null) {
            interfaceC22150k.mo83590b(inviteCode);
        }
    }

    /* renamed from: N */
    public void m88208N(InterfaceC22150k windowCallback) {
        this.f81642k = windowCallback;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f81632a;
    }

    public InviteCodeHelper(Fragment fragment) {
        this.f81633b = fragment;
        View viewInflate = LayoutInflater.from(fragment.getContext()).inflate(C8207R.layout.pw_invite_code_list, (ViewGroup) null);
        this.f81640i = (InviteHeader) viewInflate.findViewById(C8207R.id.view_invite_header);
        this.f81635d = (SwipeRecyclerView) viewInflate.findViewById(C8207R.id.rv_invite_code);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(fragment.getContext());
        this.f81636e = linearLayoutManager;
        this.f81635d.setLayoutManager(linearLayoutManager);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.loading_transparent);
        this.f81638g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f81635d.setOnItemClickListener(this.f81647p);
        this.f81635d.setOnItemMenuClickListener(this.f81644m);
        this.f81635d.setSwipeMenuCreator(this.f81643l);
        this.f81635d.addOnScrollListener(new C22141b());
        InviteCodeAdapter inviteCodeAdapter = new InviteCodeAdapter();
        this.f81637f = inviteCodeAdapter;
        inviteCodeAdapter.m88298B(false);
        this.f81635d.setAdapter(this.f81637f);
        this.f81637f.m88309y(new C22142c());
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        this.f81634c = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f81634c.setFocusable(true);
        this.f81634c.setBackgroundDrawable(new ColorDrawable(2130706432));
        this.f81634c.setOnDismissListener(this.f81646o);
        viewInflate.setOnClickListener(new ViewOnClickListenerC22143d());
        this.f81640i.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.study.home.invitecode.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InviteCodeHelper.m88182d(this.f81681a, view);
            }
        });
    }

    /* renamed from: A */
    public static InviteCode m88170A(Context context) {
        for (InviteCode inviteCode : InviteCodeManager.m88225n().m88235p(context).getList()) {
            if (inviteCode.getIsActive() == 1) {
                return inviteCode;
            }
        }
        return null;
    }

    /* renamed from: E */
    public static boolean m88172E() {
        InviteCode inviteCode;
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(C8104e.m30969l().m30979m());
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            if (inviteCodeDataM88235p.getList().size() > 1) {
                return true;
            }
            if (inviteCodeDataM88235p.getList().size() == 1 && (inviteCode = inviteCodeDataM88235p.getList().get(0)) != null && !"000000".equals(inviteCode.getDwcode())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: J */
    public static void m88175J(final AppCompatActivity activity, final InviteCode code, final boolean isAddCommonUse, final InterfaceC22151l callback) {
        InviteCodeManager.m88225n().m88245z(activity, code.getDwcode(), new Observer() { // from class: com.chaoxing.mobile.study.home.invitecode.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InviteCodeHelper.m88179a(activity, callback, code, isAddCommonUse, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m88176K(InviteCode code) {
        C35165e.m139665b();
        this.f81641j = code;
        this.f81637f.m88297A(code);
        this.f81637f.notifyDataSetChanged();
        m88175J((AppCompatActivity) this.f81633b.getActivity(), code, true, new C22149j(code));
    }

    /* renamed from: L */
    public static void m88177L(InviteCode inviteCode) {
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            Resource resource = new Resource();
            resource.setCataid("100000031");
            resource.setKey(inviteCode.getDwcode());
            resource.setContent(C41243d.m166798a().m107913D(inviteCode));
            C20740h.m82046l().m82056j(applicationM30979m, resource).observeForever(new EmptyObserver());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m88179a(AppCompatActivity appCompatActivity, InterfaceC22151l interfaceC22151l, InviteCode inviteCode, boolean z11, C32518b c32518b) {
        if (!appCompatActivity.isFinishing()) {
            if (c32518b.m132375f()) {
                if (interfaceC22151l != null) {
                    interfaceC22151l.mo88217f();
                    return;
                }
                return;
            }
            if (c32518b.m132376g()) {
                InviteCodeResult inviteCodeResult = (InviteCodeResult) c32518b.f125855c;
                int result = inviteCodeResult.getResult();
                if (result == 0) {
                    int errorCode = inviteCodeResult.getErrorCode();
                    if (errorCode == -2) {
                        Account account = new Account();
                        account.setUid(inviteCodeResult.getData().getNewfid() + "");
                        account.setDxfid(inviteCodeResult.getData().getNewdxfid());
                        account.setSchoolname(inviteCodeResult.getData().getNewfname());
                        InviteCodeManager.m88225n().m88229i(appCompatActivity, account, inviteCodeResult.getData().getLoginid(), inviteCode.getDwcode());
                        if (interfaceC22151l != null) {
                            interfaceC22151l.mo88215a(true, "");
                            return;
                        }
                        return;
                    }
                    if (errorCode == -3) {
                        if (interfaceC22151l != null) {
                            interfaceC22151l.mo88215a(true, inviteCodeResult.getErrorMsg());
                        }
                        AccountManager.m97946E().m98044x0();
                        return;
                    } else if (errorCode == -4) {
                        if (interfaceC22151l != null) {
                            interfaceC22151l.mo88215a(true, inviteCodeResult.getErrorMsg());
                            return;
                        }
                        return;
                    } else {
                        String errorMsg = inviteCodeResult.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "邀请码验证失败";
                        }
                        if (interfaceC22151l != null) {
                            interfaceC22151l.mo88216b(errorMsg);
                            return;
                        }
                        return;
                    }
                }
                if (result == 1) {
                    final InviteCode homeConfig = inviteCodeResult.getData().getHomeConfig();
                    AccountManager.m97946E().m98006X0(new InterfaceC24070g0() { // from class: com.chaoxing.mobile.study.home.invitecode.d
                        @Override // com.chaoxing.study.account.InterfaceC24070g0
                        /* renamed from: a */
                        public final boolean mo65079a(Account account2) {
                            return InviteCodeHelper.m88181c(homeConfig, account2);
                        }
                    });
                    if (interfaceC22151l != null) {
                        interfaceC22151l.mo88215a(true, ((InviteCodeResult) c32518b.f125855c).getMsg());
                        return;
                    }
                    return;
                }
                if (result == 2) {
                    InviteCode homeConfig2 = inviteCodeResult.getData().getHomeConfig();
                    if (homeConfig2 != null && homeConfig2.getIsActive() == 1) {
                        if (z11 && !"000000".equals(homeConfig2.getDwcode())) {
                            m88200v(homeConfig2);
                        }
                        InviteCodeManager.m88225n().m88227B(appCompatActivity, homeConfig2, false);
                        if (interfaceC22151l != null) {
                            interfaceC22151l.onSuccess();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (result == 3) {
                    AccountManager.m97946E().m97988O0();
                    return;
                }
                if (result == 4) {
                    InviteCodeManager.m88225n().m88237r(appCompatActivity, inviteCodeResult.getData());
                    if (interfaceC22151l != null) {
                        interfaceC22151l.mo88215a(true, "");
                        return;
                    }
                    return;
                }
                if (interfaceC22151l != null) {
                    interfaceC22151l.mo88216b("");
                    return;
                }
                return;
            }
            if (c32518b.m132373d() && interfaceC22151l != null) {
                interfaceC22151l.mo88216b(C33969o.m137222a(appCompatActivity, c32518b.f125856d));
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m88181c(InviteCode inviteCode, Account account) {
        account.setInvitecode(inviteCode.getDwcode());
        return true;
    }

    /* renamed from: d */
    public static /* synthetic */ void m88182d(InviteCodeHelper inviteCodeHelper, View view) {
        inviteCodeHelper.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        Intent intent = new Intent(inviteCodeHelper.f81633b.getContext(), (Class<?>) InviteCodeSearchActivity.class);
        intent.putExtra("from", 0);
        inviteCodeHelper.f81633b.startActivity(intent);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m88183e(InviteCodeHelper inviteCodeHelper, View view) {
        inviteCodeHelper.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InviteCodeRestoreActivity.m88322l5(inviteCodeHelper.f81633b.getContext());
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: v */
    public static void m88200v(InviteCode inviteCode) {
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            Resource resource = new Resource();
            resource.setCataid("100000031");
            resource.setKey(inviteCode.getDwcode());
            resource.setContent(C41243d.m166798a().m107913D(inviteCode));
            C20740h.m82046l().m82057k(applicationM30979m, resource);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m88207H(int mode) {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(this.f81633b.getContext());
        ArrayList arrayList = new ArrayList();
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            arrayList.addAll(inviteCodeDataM88235p.getList());
        }
        boolean z11 = false;
        if (mode == 2) {
            arrayList.add(0, m88203z(arrayList));
        } else {
            m88202y(arrayList, false);
            m88201w(arrayList);
        }
        InviteCodeAdapter inviteCodeAdapter = this.f81637f;
        if (inviteCodeAdapter != null) {
            if (mode != 2) {
                z11 = true;
            }
            inviteCodeAdapter.m88298B(z11);
            this.f81637f.m88307w(arrayList);
            this.f81635d.post(new RunnableC22160a(this));
        }
    }

    /* renamed from: O */
    public void m88209O(View v11) {
        InviteCodeData inviteCodeDataM88235p = InviteCodeManager.m88225n().m88235p(this.f81633b.getContext());
        ArrayList arrayList = new ArrayList();
        if (inviteCodeDataM88235p != null && inviteCodeDataM88235p.getList() != null) {
            arrayList.addAll(inviteCodeDataM88235p.getList());
        }
        if (MainPageConfigManager.m89117n() == 2) {
            arrayList.add(0, m88203z(arrayList));
        } else {
            m88202y(arrayList, false);
            m88201w(arrayList);
        }
        if (!arrayList.isEmpty()) {
            this.f81638g.setVisibility(8);
        }
        C39620a.m160853a(this.f81634c, v11);
        this.f81637f.m88307w(arrayList);
        this.f81635d.post(new RunnableC22160a(this));
        this.f81632a.markState(Lifecycle.State.RESUMED);
        InviteCodeManager.m88225n().m88228h(this, this.f81645n);
        InviteCodeManager.m88225n().m88238s(C8104e.m30969l().m30979m());
    }

    /* renamed from: x */
    public final void m88210x(final String inviteCode) {
        InviteCodeManager.m88225n().m88232l(this.f81633b, inviteCode, new C22140a(inviteCode));
    }
}
