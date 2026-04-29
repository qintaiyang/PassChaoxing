package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticePopupRemindType extends LinearLayout {

    /* renamed from: a */
    public View f72201a;

    /* renamed from: b */
    public CheckBox f72202b;

    /* renamed from: c */
    public CheckBox f72203c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticePopupRemindType$a */
    public class ViewOnClickListenerC19673a implements View.OnClickListener {
        public ViewOnClickListenerC19673a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticePopupRemindType.this.f72202b.setChecked(true);
            if (NoticePopupRemindType.this.f72203c.isChecked()) {
                NoticePopupRemindType.this.f72203c.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticePopupRemindType$b */
    public class ViewOnClickListenerC19674b implements View.OnClickListener {
        public ViewOnClickListenerC19674b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoticePopupRemindType.this.f72203c.setChecked(true);
            if (NoticePopupRemindType.this.f72202b.isChecked()) {
                NoticePopupRemindType.this.f72202b.setChecked(false);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticePopupRemindType$c */
    public class C19675c implements CompoundButton.OnCheckedChangeListener {
        public C19675c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int i11 = !z11 ? 1 : 0;
            C22775j0.m91369h(NoticePopupRemindType.this.getContext(), "notice_floationg_window" + AccountManager.m97946E().m97969F().getUid(), i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.widget.NoticePopupRemindType$d */
    public class C19676d implements CompoundButton.OnCheckedChangeListener {
        public C19676d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            C22775j0.m91369h(NoticePopupRemindType.this.getContext(), "notice_floationg_window" + AccountManager.m97946E().m97969F().getUid(), z11 ? 1 : 0);
        }
    }

    public NoticePopupRemindType(Context context) {
        super(context);
        m77555c(context);
    }

    public NoticePopupRemindType(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m77555c(context);
    }

    /* renamed from: c */
    public final void m77555c(Context context) {
        this.f72201a = LayoutInflater.from(context).inflate(C8207R.layout.view_notice_window_type, this);
        int iM91364c = C22775j0.m91364c(getContext(), "notice_floationg_window" + AccountManager.m97946E().m97969F().getUid(), 0);
        this.f72202b = (CheckBox) findViewById(C8207R.id.cb_selected_dialog);
        this.f72203c = (CheckBox) findViewById(C8207R.id.cb_selected_window);
        this.f72202b.setOnClickListener(new ViewOnClickListenerC19673a());
        this.f72203c.setOnClickListener(new ViewOnClickListenerC19674b());
        this.f72202b.setOnCheckedChangeListener(new C19675c());
        this.f72203c.setOnCheckedChangeListener(new C19676d());
        if (iM91364c == 0) {
            this.f72202b.setChecked(true);
        } else {
            this.f72203c.setChecked(true);
        }
    }
}
