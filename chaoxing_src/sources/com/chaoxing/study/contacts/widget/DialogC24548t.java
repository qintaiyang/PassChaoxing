package com.chaoxing.study.contacts.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import bi.C2980e;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CircleProgressBar;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.p230ui.GroupScanInstructionsActivity;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.widget.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC24548t extends Dialog {

    /* renamed from: a */
    public Context f93467a;

    /* renamed from: b */
    public TextView f93468b;

    /* renamed from: c */
    public ImageView f93469c;

    /* renamed from: d */
    public CircleProgressBar f93470d;

    /* renamed from: e */
    public TextView f93471e;

    /* renamed from: f */
    public UserProfile f93472f;

    /* renamed from: g */
    public f f93473g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.t$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DialogC24548t.this.f93473g != null) {
                DialogC24548t.this.f93473g.m100423a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.t$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DialogC24548t.this.f93472f != null) {
                DialogC24548t.this.m100417h();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.t$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC24548t.this.m100417h();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.t$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC24548t.this.m100418i();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.widget.t$e */
    public class e implements View.OnLongClickListener {
        public e() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            C26117w.m106850b(DialogC24548t.this.f93467a, DialogC24548t.this.f93472f.getInviteCode());
            C6518a.m23606k(DialogC24548t.this.f93467a, "邀请码已复制到粘贴板").m23623s();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.t$f */
    public interface f {
        /* renamed from: a */
        void m100423a();
    }

    public DialogC24548t(Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f93467a = context;
        m100421l();
    }

    /* renamed from: f */
    public void m100415f(boolean canGotoUserInfoActivity) {
        if (canGotoUserInfoActivity) {
            this.f93471e.setVisibility(0);
        } else {
            this.f93471e.setVisibility(8);
        }
    }

    /* renamed from: g */
    public final void m100416g() {
        UserProfile userProfile = this.f93472f;
        if (userProfile != null && !C26117w.m106865q(userProfile.getInviteCode())) {
            this.f93468b.setText(this.f93472f.getInviteCode());
        }
        UserProfile userProfile2 = this.f93472f;
        if (userProfile2 == null || C26117w.m106865q(userProfile2.getInviteCodeUrl())) {
            C6518a.m23606k(getContext(), "邀请码获取失败了").m23623s();
            return;
        }
        this.f93470d.setVisibility(0);
        Bitmap bitmapM4418e = C2980e.m4418e(this.f93472f.getInviteCodeUrl(), (int) C6514d.m23592a(getContext(), 182.0f));
        if (bitmapM4418e != null) {
            this.f93469c.setImageBitmap(bitmapM4418e);
        }
        m100420k();
        this.f93470d.setVisibility(8);
    }

    /* renamed from: h */
    public final void m100417h() {
        if (this.f93472f != null) {
            C40307a.m163716j().mo63301m(this.f93467a, this.f93472f);
        }
    }

    /* renamed from: i */
    public final void m100418i() {
        getContext().startActivity(new Intent(this.f93467a, (Class<?>) GroupScanInstructionsActivity.class));
    }

    /* renamed from: j */
    public void m100419j(UserProfile qrCodeInfo) {
        this.f93472f = qrCodeInfo;
        m100416g();
    }

    /* renamed from: k */
    public final void m100420k() {
        ((Button) findViewById(C24133R.id.btnShare)).setOnClickListener(new c());
        ((TextView) findViewById(C24133R.id.tvScanHint)).setOnClickListener(new d());
        this.f93468b.setOnLongClickListener(new e());
    }

    /* renamed from: l */
    public final void m100421l() {
        super.setContentView(C24133R.layout.dialog_team_qrcode_view);
        this.f93468b = (TextView) findViewById(C24133R.id.tvInvitCode);
        this.f93469c = (ImageView) findViewById(C24133R.id.ivQRCode);
        this.f93470d = (CircleProgressBar) findViewById(C24133R.id.pbLoading);
        TextView textView = (TextView) findViewById(C24133R.id.tvShowUserInfo);
        this.f93471e = textView;
        textView.setOnClickListener(new a());
        findViewById(C24133R.id.ivShare).setOnClickListener(new b());
    }

    /* renamed from: m */
    public void m100422m(f callBack) {
        this.f93473g = callBack;
    }
}
