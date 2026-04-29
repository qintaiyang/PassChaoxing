package com.chaoxing.mobile.login.personalInfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AboutHisFooter extends LinearLayout {

    /* renamed from: a */
    public Context f59689a;

    /* renamed from: b */
    public View f59690b;

    /* renamed from: c */
    public Switch f59691c;

    /* renamed from: d */
    public View f59692d;

    /* renamed from: e */
    public InterfaceC16782b f59693e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.login.personalInfo.AboutHisFooter$a */
    public class ViewOnClickListenerC16781a implements View.OnClickListener {
        public ViewOnClickListenerC16781a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (AboutHisFooter.this.f59693e != null) {
                AboutHisFooter.this.f59693e.m65041a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.AboutHisFooter$b */
    public interface InterfaceC16782b {
        /* renamed from: a */
        void m65041a();

        /* renamed from: b */
        void m65042b(boolean isHideHim);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.personalInfo.AboutHisFooter$c */
    public class C16783c implements CompoundButton.OnCheckedChangeListener {
        public C16783c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (AboutHisFooter.this.f59693e != null) {
                AboutHisFooter.this.f59693e.m65042b(isChecked);
            }
        }
    }

    public AboutHisFooter(Context context) {
        super(context);
        m65038c(context);
    }

    /* renamed from: b */
    public void m65037b(UserProfile mUserProfile) {
        this.f59691c.setOnCheckedChangeListener(null);
        this.f59691c.setChecked(mUserProfile.getIsShield() == 1);
        this.f59691c.setOnCheckedChangeListener(new C16783c());
    }

    /* renamed from: c */
    public final void m65038c(Context context) {
        this.f59689a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.footer_abouthis, (ViewGroup) null);
        addView(viewInflate, new RelativeLayout.LayoutParams(-1, -2));
        this.f59690b = viewInflate.findViewById(C8207R.id.rlHideHim);
        this.f59691c = (Switch) viewInflate.findViewById(C8207R.id.cbHideHim);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlReport);
        this.f59692d = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC16781a());
    }

    public void setmFooterItemClickListener(InterfaceC16782b mFooterItemClickListener) {
        this.f59693e = mFooterItemClickListener;
    }

    public AboutHisFooter(Context context, AttributeSet attrs) {
        super(context, attrs);
        m65038c(context);
    }

    /* renamed from: d */
    public void m65039d(UserProfile mUserProfile) {
        if (!m65040e(mUserProfile)) {
            this.f59692d.setVisibility(0);
            this.f59690b.setVisibility(0);
            m65037b(mUserProfile);
        }
    }

    /* renamed from: e */
    public final boolean m65040e(UserProfile user) {
        if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), user.getUid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), user.getPuid())) {
            return false;
        }
        return true;
    }
}
