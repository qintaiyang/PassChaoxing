package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.k1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18530k1 extends PopupWindow implements View.OnClickListener {

    /* renamed from: l */
    public static final String f66960l = "RecordArrowPopupWindow";

    /* renamed from: a */
    public View f66961a;

    /* renamed from: b */
    public LinearLayout f66962b;

    /* renamed from: c */
    public LinearLayout f66963c;

    /* renamed from: d */
    public ImageView f66964d;

    /* renamed from: e */
    public ImageView f66965e;

    /* renamed from: f */
    public TextView f66966f;

    /* renamed from: g */
    public TextView f66967g;

    /* renamed from: h */
    public LessonOnlineManager f66968h;

    /* renamed from: i */
    public a f66969i;

    /* renamed from: j */
    public boolean f66970j;

    /* renamed from: k */
    public Context f66971k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.k1$a */
    public interface a {
        /* renamed from: Z */
        void mo42739Z();

        /* renamed from: a0 */
        void mo42740a0();

        /* renamed from: b0 */
        void mo42741b0();
    }

    /* renamed from: a */
    public final void m72782a() {
        this.f66962b = (LinearLayout) this.f66961a.findViewById(C8207R.id.record_pause);
        this.f66963c = (LinearLayout) this.f66961a.findViewById(C8207R.id.record_end);
        this.f66964d = (ImageView) this.f66961a.findViewById(C8207R.id.record_pause_img);
        this.f66966f = (TextView) this.f66961a.findViewById(C8207R.id.record_pause_text);
        this.f66965e = (ImageView) this.f66961a.findViewById(C8207R.id.img_end_record);
        this.f66967g = (TextView) this.f66961a.findViewById(C8207R.id.text_end_record);
        this.f66962b.setOnClickListener(this);
        this.f66963c.setOnClickListener(this);
    }

    /* renamed from: b */
    public void m72783b(boolean showContiRecord) {
        this.f66970j = showContiRecord;
    }

    /* renamed from: c */
    public void m72784c(a onItemClickListener) {
        this.f66969i = onItemClickListener;
    }

    public ViewOnClickListenerC18530k1(Context context) {
        super(context);
        this.f66970j = false;
        this.f66971k = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f66968h = LessonOnlineManager.m41732W3(context);
        this.f66961a = layoutInflaterFrom.inflate(C8207R.layout.arrow_record_popwindow, (ViewGroup) null);
        m72782a();
        setContentView(this.f66961a);
        setHeight((int) C6514d.m23592a(context, 86.0f));
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
        setOutsideTouchable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (this.f66969i == null) {
            C6335d.m22919d().mo22911w(f66960l, "onItemClickListener is null");
            dismiss();
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = view.getId();
        if (id2 == C8207R.id.record_pause) {
            dismiss();
            if (this.f66970j) {
                if (LessonOnlineManager.m41729V3().f37212R0 == 1) {
                    C6518a.m23606k(this.f66971k, "单位管理员已设置不允许继续录制").m23618n(17, 0, 0).m23623s();
                } else {
                    this.f66969i.mo42741b0();
                }
            } else if (LessonOnlineManager.m41729V3().f37212R0 == 1) {
                C6518a.m23606k(this.f66971k, "单位管理员已设置不允许暂停录制").m23618n(17, 0, 0).m23623s();
            } else {
                this.f66969i.mo42739Z();
            }
        } else if (id2 == C8207R.id.record_end) {
            dismiss();
            this.f66969i.mo42740a0();
        } else {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View anchor, int xoff, int yoff) {
        if (LessonOnlineManager.m41729V3().f37212R0 == 1) {
            if (this.f66970j) {
                this.f66964d.setImageResource(C8207R.drawable.record_continue_icon_disabled);
                this.f66966f.setText(C8207R.string.text_continue);
                this.f66966f.setTextColor(-7829368);
            } else {
                this.f66964d.setImageResource(C8207R.drawable.record_pause_icon_disabled);
                this.f66966f.setText(C8207R.string.text_stop);
                this.f66966f.setTextColor(-7829368);
            }
            this.f66965e.setImageResource(C8207R.drawable.record_end_icon_disabled);
            this.f66967g.setTextColor(-7829368);
            super.showAsDropDown(anchor, xoff, yoff);
            return;
        }
        this.f66966f.setTextColor(-1);
        this.f66967g.setTextColor(-1);
        if (this.f66970j) {
            this.f66964d.setImageResource(C8207R.drawable.record_continue_icon);
            this.f66966f.setText(C8207R.string.text_continue);
        } else {
            this.f66964d.setImageResource(C8207R.drawable.record_pause_icon);
            this.f66966f.setText(C8207R.string.text_stop);
        }
        this.f66965e.setImageResource(C8207R.drawable.record_end_icon);
        super.showAsDropDown(anchor, xoff, yoff);
    }
}
