package com.chaoxing.mobile.study.home.invitecode;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.login.p231ui.CompleteValueActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.login.p231ui.ValidInvitationCodeActivity;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeListener;
import com.chaoxing.mobile.study.model.Data;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24068f0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.MsAccount;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ge.InterfaceC33345h;
import ie.C33960f;
import ie.C33967m;
import ie.C33968n;
import ie.C33969o;
import ie.InterfaceC33958d;
import ie.InterfaceC33966l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p540e9.SharedPreferencesC32779b;
import sm.C40074a;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InviteCodeManager {

    /* renamed from: c */
    public static final String f81663c = "inviteCode";

    /* renamed from: d */
    public static final String f81664d = "data";

    /* renamed from: e */
    public static InviteCodeManager f81665e;

    /* renamed from: f */
    public static Handler f81666f = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public Map<LifecycleOwner, InviteCodeListener> f81667a = new LinkedHashMap();

    /* renamed from: b */
    public boolean f81668b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager$a */
    public class RunnableC22153a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LifecycleOwner val$ownerr;

        public RunnableC22153a(final LifecycleOwner val$ownerr) {
            this.val$ownerr = val$ownerr;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = InviteCodeManager.this.f81667a.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((Map.Entry) it.next()).getKey() == this.val$ownerr) {
                    it.remove();
                    break;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager$b */
    public class C22154b implements InterfaceC33345h<Data<InviteCodeData>> {

        /* renamed from: a */
        public final /* synthetic */ Context f81670a;

        /* renamed from: b */
        public final /* synthetic */ Account f81671b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager$b$a */
        public class a implements InterfaceC24068f0 {

            /* renamed from: a */
            public final /* synthetic */ long f81673a;

            public a(final long val$wfwfid) {
                this.f81673a = val$wfwfid;
            }

            @Override // com.chaoxing.study.account.InterfaceC24068f0
            /* renamed from: a */
            public boolean mo83585a(MsAccount msAccount) {
                msAccount.setWfwfid(this.f81673a);
                return true;
            }
        }

        public C22154b(final Context val$appContext, final Account val$account) {
            this.f81670a = val$appContext;
            this.f81671b = val$account;
        }

        @Override // ge.InterfaceC33345h
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResponse(Data<InviteCodeData> data) {
            InviteCodeManager.this.f81668b = false;
            if (data.getResult() != 1) {
                InviteCodeManager.this.m88240u(data.getErrorMsg());
                return;
            }
            if (data.getData() == null) {
                data.setData(new InviteCodeData());
            }
            if (((InviteCodeData) data.getData()).getList() == null) {
                ((InviteCodeData) data.getData()).setList(new ArrayList());
            }
            InviteCodeManager.this.m88243x(this.f81670a, this.f81671b, (InviteCodeData) data.getData());
            Iterator<InviteCode> it = ((InviteCodeData) data.getData()).getList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InviteCode next = it.next();
                if (next.getIsActive() == 1) {
                    AccountManager.m97946E().m98004W0(new a(next.getFid()));
                    break;
                }
            }
            InviteCodeManager.this.m88239t(InviteCodeListener.Reason.INVITE_LOADED);
        }

        @Override // ge.InterfaceC33345h
        public void onFailure(Throwable t11) {
            InviteCodeManager.this.f81668b = false;
            InviteCodeManager.this.m88240u(C33969o.m137222a(this.f81670a, t11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager$c */
    public class C22155c implements Comparator<InviteCode> {
        public C22155c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(InviteCode code1, InviteCode code2) {
            if (code1.getIsActive() == 1) {
                return -1;
            }
            if (code2.getIsActive() == 1) {
                return 1;
            }
            if (code1.getSort() == code2.getSort()) {
                return 0;
            }
            return Integer.compare(code1.getSort(), code2.getSort());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager$d */
    public class C22156d implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ InviteCodeResultData f81676a;

        /* renamed from: b */
        public final /* synthetic */ Activity f81677b;

        public C22156d(final InviteCodeResultData val$data, final Activity val$activity) {
            this.f81676a = val$data;
            this.f81677b = val$activity;
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            String des = this.f81676a.getDes();
            if (C26117w.m106867s(des)) {
                des = "请完善信息";
            }
            String field = this.f81676a.getField();
            Intent intent = new Intent(this.f81677b, (Class<?>) CompleteValueActivity.class);
            intent.putExtra("title", des);
            intent.putExtra(TrackReferenceTypeBox.TYPE1, field);
            intent.putExtra(InviteCodeManager.f81663c, this.f81676a.getInvitecode());
            intent.putExtra(C40304w.f146840t, 0);
            this.f81677b.startActivityForResult(intent, C17118f.f61101m);
        }
    }

    /* renamed from: A */
    public void m88226A(Context context, InviteCode activeCode) {
        m88227B(context, activeCode, true);
    }

    /* renamed from: n */
    public static InviteCodeManager m88225n() {
        if (f81665e == null) {
            synchronized (InviteCodeManager.class) {
                try {
                    if (f81665e == null) {
                        f81665e = new InviteCodeManager();
                    }
                } finally {
                }
            }
        }
        return f81665e;
    }

    /* renamed from: h */
    public void m88228h(LifecycleOwner owner, InviteCodeListener listener) {
        if (this.f81667a.get(owner) != listener) {
            owner.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.study.home.invitecode.InviteCodeManager.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        InviteCodeManager.this.m88241v(source);
                        source.getLifecycle().removeObserver(this);
                    }
                }
            });
            this.f81667a.put(owner, listener);
        }
    }

    /* renamed from: i */
    public void m88229i(Activity activity, Account unit, int accountType, String inviteCode) {
        Intent intent = new Intent(activity, (Class<?>) ValidInvitationCodeActivity.class);
        intent.putExtra(C40304w.f146840t, accountType);
        intent.putExtra("unitInfo", unit);
        intent.putExtra(f81663c, inviteCode);
        activity.startActivityForResult(intent, 886);
    }

    /* renamed from: j */
    public void m88230j(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        activity.startActivityForResult(intent, C17118f.f61098j);
    }

    /* renamed from: l */
    public void m88232l(LifecycleOwner owner, final String inviteCode, final Observer<C32518b<Data>> observer) {
        if (owner == null || inviteCode == null) {
            return;
        }
        C40074a.m162924b().m162925a(owner, inviteCode, observer);
    }

    /* renamed from: p */
    public InviteCodeData m88235p(final Context context) {
        final InviteCodeData inviteCodeData = new InviteCodeData();
        inviteCodeData.setList(new ArrayList());
        return (InviteCodeData) C33968n.m137220a(inviteCodeData, new InterfaceC33966l() { // from class: com.chaoxing.mobile.study.home.invitecode.h
            @Override // ie.InterfaceC33966l
            public final Object run() {
                return InviteCodeManager.m88218a(this.f81692a, context, inviteCodeData);
            }
        });
    }

    /* renamed from: r */
    public void m88237r(final Activity activity, final InviteCodeResultData data) {
        C33968n.m137221b(new C22156d(data, activity));
    }

    /* renamed from: t */
    public final void m88239t(InviteCodeListener.Reason reason) {
        for (InviteCodeListener inviteCodeListener : this.f81667a.values()) {
            if (inviteCodeListener != null) {
                inviteCodeListener.mo83584b(reason);
            }
        }
    }

    /* renamed from: u */
    public final void m88240u(String message) {
        for (InviteCodeListener inviteCodeListener : this.f81667a.values()) {
            if (inviteCodeListener != null && inviteCodeListener.mo83583a(message)) {
                return;
            }
        }
    }

    /* renamed from: v */
    public void m88241v(LifecycleOwner ownerr) {
        f81666f.post(new RunnableC22153a(ownerr));
    }

    /* renamed from: w */
    public final void m88242w(final Context context, final Account account, final InviteCodeData data) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.mobile.study.home.invitecode.g
            @Override // ie.InterfaceC33958d
            public final void run() {
                InviteCodeManager.m88219b(this.f81688a, account, data, context);
            }
        });
    }

    /* renamed from: y */
    public void m88244y(LifecycleOwner owner, final String inviteCode, int loginId, int completeValue, int mustBindHome, Observer<C32518b<InviteCodeResult>> observer) {
        if (owner == null || inviteCode == null) {
            return;
        }
        C40074a.m162924b().m162929f(owner, inviteCode, loginId, completeValue, mustBindHome, observer);
    }

    /* renamed from: z */
    public void m88245z(LifecycleOwner owner, final String inviteCode, Observer<C32518b<InviteCodeResult>> observer) {
        if (owner == null || inviteCode == null) {
            return;
        }
        C40074a.m162924b().m162930g(owner, inviteCode, observer);
    }

    /* renamed from: a */
    public static /* synthetic */ InviteCodeData m88218a(InviteCodeManager inviteCodeManager, Context context, InviteCodeData inviteCodeData) {
        String string = SharedPreferencesC32779b.m133260k(context, inviteCodeManager.m88236q()).m133264h().getString("data", null);
        if (C33960f.m137127c(string)) {
            string = SharedPreferencesC32779b.m133260k(context, inviteCodeManager.m88236q()).getString("data", null);
            if (C33960f.m137137m(string)) {
                SharedPreferencesC32779b.m133260k(context, inviteCodeManager.m88236q()).m133264h().edit().putString("data", string).apply();
                SharedPreferencesC32779b.m133260k(context, inviteCodeManager.m88236q()).edit().clear().apply();
            }
        }
        if (C33960f.m137137m(string)) {
            InviteCodeData inviteCodeData2 = (InviteCodeData) C0133a.m637b(string, InviteCodeData.class);
            if (inviteCodeData2.getList() == null) {
                inviteCodeData2.setList(new ArrayList());
            }
            return inviteCodeData2;
        }
        return inviteCodeData;
    }

    /* renamed from: b */
    public static /* synthetic */ void m88219b(InviteCodeManager inviteCodeManager, Account account, InviteCodeData inviteCodeData, Context context) {
        inviteCodeManager.getClass();
        if (account != null && C33960f.m137137m(account.getPuid())) {
            SharedPreferencesC32779b.m133260k(context, inviteCodeManager.m88236q()).m133264h().edit().putString("data", C0133a.m642g(inviteCodeData)).apply();
        }
    }

    /* renamed from: B */
    public void m88227B(Context context, InviteCode activeCode, boolean isNotify) {
        InviteCodeData inviteCodeDataM88235p = m88225n().m88235p(context);
        List<InviteCode> list = inviteCodeDataM88235p.getList();
        if (activeCode.getIsActive() == 1) {
            Iterator<InviteCode> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InviteCode next = it.next();
                if (next.getIsActive() == 1) {
                    next.setIsActive(0);
                    break;
                }
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 < list.size()) {
                if (Objects.equals(list.get(i11).getDwcode(), activeCode.getDwcode())) {
                    list.set(i11, activeCode);
                    break;
                }
                i11++;
            } else {
                list.add(0, activeCode);
                break;
            }
        }
        Collections.sort(list, new C22155c());
        m88242w(context, AccountManager.m97946E().m97969F(), inviteCodeDataM88235p);
        if (isNotify) {
            m88239t(InviteCodeListener.Reason.INVITE_ADD);
        }
    }

    /* renamed from: k */
    public void m88231k(Context context) {
        C33967m.m137196c(context, m88236q());
    }

    /* renamed from: m */
    public void m88233m(final Context context, final String inviteCode) {
        InviteCodeData inviteCodeDataM88235p = m88235p(context);
        Iterator<InviteCode> it = inviteCodeDataM88235p.getList().iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().getDwcode(), inviteCode)) {
                it.remove();
                m88242w(context, AccountManager.m97946E().m97969F(), inviteCodeDataM88235p);
                m88239t(InviteCodeListener.Reason.INVITE_LOADED);
                return;
            }
        }
    }

    /* renamed from: o */
    public InviteCode m88234o(final Context context) {
        for (InviteCode inviteCode : m88235p(context).getList()) {
            if (inviteCode.getIsActive() == 1) {
                return inviteCode;
            }
        }
        return null;
    }

    /* renamed from: q */
    public final String m88236q() {
        if (!AccountManager.m97946E().m98012c0()) {
            return "inviteCode_" + AccountManager.m97946E().m97969F().getPuid();
        }
        return f81663c;
    }

    @MainThread
    /* renamed from: s */
    public void m88238s(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (this.f81668b) {
            return;
        }
        synchronized (InviteCodeManager.class) {
            try {
                if (this.f81668b) {
                    return;
                }
                Account accountM97969F = AccountManager.m97946E().m97969F();
                if (accountM97969F == null) {
                    return;
                }
                this.f81668b = true;
                C40074a.m162924b().m162927d(accountM97969F.getUid(), new C22154b(applicationContext, accountM97969F));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: x */
    public final void m88243x(Context appContext, Account account, InviteCodeData data) {
        InviteCodeData inviteCodeDataM88235p;
        if (data.getHasWfw() == 0 && (inviteCodeDataM88235p = m88235p(appContext)) != null && inviteCodeDataM88235p.getList() != null && !inviteCodeDataM88235p.getList().isEmpty()) {
            return;
        }
        m88242w(appContext, account, data);
    }
}
