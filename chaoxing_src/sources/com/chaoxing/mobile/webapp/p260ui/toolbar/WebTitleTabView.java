package com.chaoxing.mobile.webapp.p260ui.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebTitleTabView extends FrameLayout implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {

    /* renamed from: a */
    public RadioGroup f86156a;

    /* renamed from: b */
    public RadioButton f86157b;

    /* renamed from: c */
    public RadioButton f86158c;

    /* renamed from: d */
    public RadioButton f86159d;

    /* renamed from: e */
    public RadioButton f86160e;

    /* renamed from: f */
    public AbstractC23361a f86161f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.toolbar.WebTitleTabView$a */
    public static abstract class AbstractC23361a {
        /* renamed from: a */
        public abstract int mo93204a();

        /* renamed from: b */
        public abstract int mo93205b();

        /* renamed from: c */
        public abstract String mo93206c(int position);

        /* renamed from: d */
        public abstract void mo93207d(int position);
    }

    public WebTitleTabView(@NonNull Context context) {
        this(context, null);
    }

    public WebTitleTabView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m93639a() {
        this.f86156a.setOnCheckedChangeListener(this);
        this.f86157b.setOnClickListener(this);
        this.f86158c.setOnClickListener(this);
        this.f86159d.setOnClickListener(this);
        this.f86160e.setOnClickListener(this);
    }

    /* renamed from: c */
    public void m93641c() {
        if (this.f86161f != null) {
            int i11 = 0;
            while (i11 < this.f86161f.mo93204a()) {
                if (i11 == 0) {
                    this.f86157b.setVisibility(0);
                    this.f86157b.setText(this.f86161f.mo93206c(i11));
                    this.f86157b.setChecked(i11 == this.f86161f.mo93205b());
                } else if (i11 == 1) {
                    this.f86158c.setVisibility(0);
                    this.f86158c.setText(this.f86161f.mo93206c(i11));
                    this.f86158c.setChecked(i11 == this.f86161f.mo93205b());
                } else if (i11 == 2) {
                    this.f86159d.setVisibility(0);
                    this.f86159d.setText(this.f86161f.mo93206c(i11));
                    this.f86159d.setChecked(i11 == this.f86161f.mo93205b());
                } else if (i11 == 3) {
                    this.f86160e.setVisibility(0);
                    this.f86160e.setText(this.f86161f.mo93206c(i11));
                    this.f86160e.setChecked(i11 == this.f86161f.mo93205b());
                }
                i11++;
            }
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        AbstractC23361a abstractC23361a = this.f86161f;
        int iMo93204a = abstractC23361a == null ? 0 : abstractC23361a.mo93204a();
        if (iMo93204a == 1) {
            this.f86157b.setBackgroundResource(C25727R.drawable.blue_border_solid);
        } else if (iMo93204a == 2) {
            this.f86157b.setBackgroundResource(C25727R.drawable.blue_selector_left);
            this.f86158c.setBackgroundResource(C25727R.drawable.blue_selector_right);
        } else if (iMo93204a == 3) {
            this.f86157b.setBackgroundResource(C25727R.drawable.blue_selector_left);
            this.f86158c.setBackgroundResource(C25727R.drawable.blue_selector_middle);
            this.f86159d.setBackgroundResource(C25727R.drawable.blue_selector_right);
            this.f86160e.setBackgroundResource(C25727R.drawable.blue_selector_middle);
        } else if (iMo93204a == 4) {
            this.f86157b.setBackgroundResource(C25727R.drawable.blue_selector_left);
            this.f86158c.setBackgroundResource(C25727R.drawable.blue_selector_middle);
            this.f86159d.setBackgroundResource(C25727R.drawable.blue_selector_middle);
            this.f86160e.setBackgroundResource(C25727R.drawable.blue_selector_right);
        }
        if (checkedId == C8207R.id.rb_tab01) {
            this.f86157b.setTextColor(getResources().getColor(C8207R.color.white));
            this.f86158c.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86159d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86160e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            return;
        }
        if (checkedId == C8207R.id.rb_tab02) {
            this.f86157b.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86158c.setTextColor(getResources().getColor(C8207R.color.white));
            this.f86159d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86160e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            return;
        }
        if (checkedId == C8207R.id.rb_tab03) {
            this.f86157b.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86158c.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86159d.setTextColor(getResources().getColor(C8207R.color.white));
            this.f86160e.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            return;
        }
        if (checkedId == C8207R.id.rb_tab04) {
            this.f86157b.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86158c.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86159d.setTextColor(getResources().getColor(C8207R.color.normal_blue));
            this.f86160e.setTextColor(getResources().getColor(C8207R.color.white));
        }
    }

    public void setAdapter(AbstractC23361a adapter) {
        this.f86161f = adapter;
    }

    public WebTitleTabView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m93640b();
        m93639a();
    }

    /* renamed from: b */
    public final void m93640b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_web_toolbar_title_tab, (ViewGroup) null);
        this.f86156a = (RadioGroup) viewInflate.findViewById(C8207R.id.rgTabs);
        this.f86157b = (RadioButton) viewInflate.findViewById(C8207R.id.rb_tab01);
        this.f86158c = (RadioButton) viewInflate.findViewById(C8207R.id.rb_tab02);
        this.f86159d = (RadioButton) viewInflate.findViewById(C8207R.id.rb_tab03);
        this.f86160e = (RadioButton) viewInflate.findViewById(C8207R.id.rb_tab04);
        this.f86157b.setVisibility(8);
        this.f86158c.setVisibility(8);
        this.f86159d.setVisibility(8);
        this.f86160e.setVisibility(8);
        addView(viewInflate);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (this.f86161f != null) {
            int id2 = v11.getId();
            if (id2 == C8207R.id.rb_tab01) {
                this.f86161f.mo93207d(0);
            } else if (id2 == C8207R.id.rb_tab02) {
                this.f86161f.mo93207d(1);
            } else if (id2 == C8207R.id.rb_tab03) {
                this.f86161f.mo93207d(2);
            } else if (id2 == C8207R.id.rb_tab04) {
                this.f86161f.mo93207d(3);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
