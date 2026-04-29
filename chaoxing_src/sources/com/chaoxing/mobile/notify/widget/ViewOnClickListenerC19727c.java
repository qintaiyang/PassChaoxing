package com.chaoxing.mobile.notify.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.bean.NoticeSendAuthInfo;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.notify.widget.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC19727c extends PopupWindow implements View.OnClickListener {

    /* renamed from: a */
    public Context f72484a;

    /* renamed from: b */
    public TextView f72485b;

    /* renamed from: c */
    public TextView f72486c;

    /* renamed from: d */
    public TextView f72487d;

    /* renamed from: e */
    public TextView f72488e;

    /* renamed from: f */
    public TextView f72489f;

    /* renamed from: g */
    public TextView f72490g;

    /* renamed from: h */
    public TextView f72491h;

    /* renamed from: i */
    public b f72492i;

    /* renamed from: j */
    public View f72493j;

    /* renamed from: k */
    public View f72494k;

    /* renamed from: l */
    public View f72495l;

    /* renamed from: m */
    public View f72496m;

    /* renamed from: n */
    public View f72497n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.c$a */
    public class a implements Observer<C32518b<TData<NoticeSendAuthInfo>>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoticeSendAuthInfo>> tDataApiResponse) {
            if (tDataApiResponse.m132376g()) {
                TData<NoticeSendAuthInfo> tData = tDataApiResponse.f125855c;
                if (tData != null) {
                    if (tData.getResult() == 1) {
                        NoticeSendAuthInfo data = tData.getData();
                        if (data.getShowEmailRemindSet() == 1) {
                            ViewOnClickListenerC19727c.this.f72485b.setVisibility(0);
                            ViewOnClickListenerC19727c.this.f72494k.setVisibility(0);
                        }
                        if (data.getShowSmsRemindSet() == 1) {
                            ViewOnClickListenerC19727c.this.f72487d.setVisibility(0);
                            ViewOnClickListenerC19727c.this.f72495l.setVisibility(0);
                        }
                        if (data.getShowVoiceRemindSet() == 1) {
                            ViewOnClickListenerC19727c.this.f72488e.setVisibility(0);
                            ViewOnClickListenerC19727c.this.f72496m.setVisibility(0);
                        }
                        if (data.getShowAppRemindSet() == 1) {
                            ViewOnClickListenerC19727c.this.f72489f.setVisibility(0);
                            ViewOnClickListenerC19727c.this.f72497n.setVisibility(0);
                        }
                        if (data.getShowWxRemindSet() == 1) {
                            ViewOnClickListenerC19727c.this.f72490g.setVisibility(0);
                        }
                        if (data.getShowEmailRemindSet() == 0 && data.getShowSmsRemindSet() == 0 && data.getShowVoiceRemindSet() == 0 && data.getShowAppRemindSet() == 0 && data.getShowWxRemindSet() == 0) {
                            ViewOnClickListenerC19727c.this.f72485b.setVisibility(8);
                            ViewOnClickListenerC19727c.this.f72487d.setVisibility(8);
                            ViewOnClickListenerC19727c.this.f72488e.setVisibility(8);
                            ViewOnClickListenerC19727c.this.f72489f.setVisibility(8);
                            ViewOnClickListenerC19727c.this.f72490g.setVisibility(8);
                            ViewOnClickListenerC19727c.this.f72486c.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    C6518a.m23606k(ViewOnClickListenerC19727c.this.f72484a, tData.getErrorMsg()).m23623s();
                    return;
                }
                return;
            }
            if (tDataApiResponse.m132373d() && tDataApiResponse.f125856d != null) {
                C6518a.m23606k(ViewOnClickListenerC19727c.this.f72484a, tDataApiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.c$b */
    public interface b {
        /* renamed from: a */
        void mo76632a();

        /* renamed from: b */
        void mo76633b();

        /* renamed from: c */
        void mo76634c();

        /* renamed from: d */
        void mo76635d();

        /* renamed from: e */
        void mo76636e();

        /* renamed from: f */
        void mo76637f();
    }

    /* renamed from: g */
    public final void m77705g() {
        String strM91367f = C22775j0.m91367f(this.f72484a, "ds", null);
        String strM91367f2 = C22775j0.m91367f(this.f72484a, "noticeId_s", null);
        String strM91367f3 = C22775j0.m91367f(this.f72484a, "noticeUUID_s", "");
        String strM91367f4 = C22775j0.m91367f(this.f72484a, "idCode_s", "");
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            ((InterfaceC19019a) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19019a.class)).m74847o(AccountManager.m97946E().m97969F().getPuid(), TextUtils.isEmpty(strM91367f) ? null : "14", strM91367f2, strM91367f4, strM91367f3).observe((LifecycleOwner) this.f72484a, new a());
        }
    }

    /* renamed from: h */
    public void m77706h(b onMenuItemClickListener) {
        this.f72492i = onMenuItemClickListener;
    }

    public ViewOnClickListenerC19727c(Context context) {
        this.f72484a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.create_notify_menu, (ViewGroup) null);
        this.f72493j = viewInflate;
        this.f72485b = (TextView) viewInflate.findViewById(C8207R.id.btn_save_email);
        this.f72487d = (TextView) this.f72493j.findViewById(C8207R.id.btnSave);
        this.f72488e = (TextView) this.f72493j.findViewById(C8207R.id.btnSave_call);
        this.f72489f = (TextView) this.f72493j.findViewById(C8207R.id.btnSave_app);
        this.f72490g = (TextView) this.f72493j.findViewById(C8207R.id.btnSave_wx);
        this.f72491h = (TextView) this.f72493j.findViewById(C8207R.id.btnCancel);
        this.f72486c = (TextView) this.f72493j.findViewById(C8207R.id.tv_test);
        this.f72494k = this.f72493j.findViewById(C8207R.id.divider_email);
        this.f72495l = this.f72493j.findViewById(C8207R.id.divider_sms);
        this.f72496m = this.f72493j.findViewById(C8207R.id.divider_call);
        this.f72497n = this.f72493j.findViewById(C8207R.id.divider_app);
        this.f72485b.setOnClickListener(this);
        this.f72487d.setOnClickListener(this);
        this.f72488e.setOnClickListener(this);
        this.f72489f.setOnClickListener(this);
        this.f72490g.setOnClickListener(this);
        this.f72491h.setOnClickListener(this);
        this.f72493j.setOnClickListener(this);
        m77705g();
        setContentView(this.f72493j);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f72485b)) {
            dismiss();
            b bVar = this.f72492i;
            if (bVar != null) {
                bVar.mo76633b();
            }
        } else if (v11.equals(this.f72487d)) {
            dismiss();
            b bVar2 = this.f72492i;
            if (bVar2 != null) {
                bVar2.mo76634c();
            }
        } else if (v11.equals(this.f72491h)) {
            dismiss();
            b bVar3 = this.f72492i;
            if (bVar3 != null) {
                bVar3.mo76632a();
            }
        } else if (v11.equals(this.f72488e)) {
            dismiss();
            b bVar4 = this.f72492i;
            if (bVar4 != null) {
                bVar4.mo76635d();
            }
        } else if (v11.equals(this.f72489f)) {
            dismiss();
            b bVar5 = this.f72492i;
            if (bVar5 != null) {
                bVar5.mo76637f();
            }
        } else if (v11.equals(this.f72490g)) {
            dismiss();
            b bVar6 = this.f72492i;
            if (bVar6 != null) {
                bVar6.mo76636e();
            }
        } else if (v11.equals(this.f72493j)) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
