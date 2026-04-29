package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.common.utils.CommonUtils;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11330m;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonOnlineControlDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: b */
    public Context f38586b;

    /* renamed from: c */
    public LinearLayout f38587c;

    /* renamed from: d */
    public int f38588d;

    /* renamed from: e */
    public CheckBox f38589e;

    /* renamed from: f */
    public TextView f38590f;

    /* renamed from: g */
    public CheckBox f38591g;

    /* renamed from: h */
    public TextView f38592h;

    /* renamed from: i */
    public LinearLayout f38593i;

    /* renamed from: j */
    public LinearLayout f38594j;

    /* renamed from: k */
    public int f38595k;

    /* renamed from: l */
    public InterfaceC24110v f38596l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.LessonOnlineControlDialog$a */
    public class C11362a implements InterfaceC24110v {
        public C11362a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (LessonOnlineControlDialog.this.isShowing()) {
                LessonOnlineControlDialog lessonOnlineControlDialog = LessonOnlineControlDialog.this;
                lessonOnlineControlDialog.m43646g(lessonOnlineControlDialog.f38588d);
            }
        }
    }

    public LessonOnlineControlDialog(@NonNull Context context) {
        super(context, C25727R.style.customer_dialog);
        this.f38588d = 1;
        this.f38595k = 0;
        this.f38596l = new C11362a();
        this.f38586b = context;
        m43644f();
    }

    /* renamed from: f */
    private void m43644f() {
        setContentView(C8207R.layout.lesson_online_control_dialog);
        this.f38587c = (LinearLayout) findViewById(C8207R.id.ll_container);
        this.f38589e = (CheckBox) findViewById(C8207R.id.cbSelf);
        this.f38590f = (TextView) findViewById(C8207R.id.tvSelf);
        this.f38591g = (CheckBox) findViewById(C8207R.id.cbApply);
        this.f38592h = (TextView) findViewById(C8207R.id.tvApply);
        this.f38593i = (LinearLayout) findViewById(C8207R.id.ll_self);
        this.f38594j = (LinearLayout) findViewById(C8207R.id.ll_apply);
        this.f38593i.setOnClickListener(this);
        this.f38594j.setOnClickListener(this);
    }

    /* renamed from: e */
    public final int m43645e() {
        LinearLayout linearLayout;
        if (this.f38595k == 0 && (linearLayout = this.f38594j) != null) {
            linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f38595k = this.f38594j.getMeasuredHeight();
        }
        return this.f38595k;
    }

    /* renamed from: g */
    public void m43646g(int type) {
        this.f38588d = type;
        if (type == 1) {
            this.f38590f.setText(C8207R.string.course_online_mute_voice_lock);
            this.f38592h.setText(C8207R.string.course_online_mute_voice_apply);
            if (C11330m.m43457g() == 1) {
                this.f38589e.setChecked(true);
                if (this.f38594j.getVisibility() == 0) {
                    WindowManager.LayoutParams attributes = getWindow().getAttributes();
                    attributes.y += m43645e();
                    getWindow().setAttributes(attributes);
                    this.f38594j.setVisibility(8);
                    return;
                }
                return;
            }
            this.f38589e.setChecked(false);
            if (this.f38594j.getVisibility() == 8) {
                WindowManager.LayoutParams attributes2 = getWindow().getAttributes();
                attributes2.y -= m43645e();
                getWindow().setAttributes(attributes2);
                this.f38594j.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.view.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38898a.f38594j.setVisibility(0);
                    }
                }, 15L);
            }
            if (C11330m.m43455e() == 1) {
                this.f38591g.setChecked(true);
                return;
            } else {
                this.f38591g.setChecked(false);
                return;
            }
        }
        if (type == 2) {
            this.f38590f.setText(C8207R.string.course_online_mute_vidio_self_unmute);
            this.f38592h.setText(C8207R.string.course_online_mute_vidio_apply_unmute);
            if (C11330m.m43458h() == 1) {
                this.f38589e.setChecked(true);
                if (this.f38594j.getVisibility() == 0) {
                    WindowManager.LayoutParams attributes3 = getWindow().getAttributes();
                    attributes3.y += m43645e();
                    getWindow().setAttributes(attributes3);
                    this.f38594j.setVisibility(8);
                    return;
                }
                return;
            }
            this.f38589e.setChecked(false);
            if (this.f38594j.getVisibility() == 8) {
                WindowManager.LayoutParams attributes4 = getWindow().getAttributes();
                attributes4.y -= m43645e();
                getWindow().setAttributes(attributes4);
                this.f38594j.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.view.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f38899a.f38594j.setVisibility(0);
                    }
                }, 15L);
            }
            if (C11330m.m43456f() == 1) {
                this.f38591g.setChecked(true);
            } else {
                this.f38591g.setChecked(false);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f38593i) {
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int i11 = this.f38588d;
            if (i11 == 1) {
                if (C11330m.m43457g() == 1) {
                    LessonOnlineManager.m41732W3(getContext()).m42081f6(false, this.f38596l);
                } else {
                    LessonOnlineManager.m41732W3(getContext()).m42081f6(true, this.f38596l);
                }
            } else if (i11 == 2) {
                if (C11330m.m43458h() == 1) {
                    LessonOnlineManager.m41732W3(getContext()).m42055c6(false, this.f38596l);
                } else {
                    LessonOnlineManager.m41732W3(getContext()).m42055c6(true, this.f38596l);
                }
            }
        } else if (v11 == this.f38594j) {
            int i12 = this.f38588d;
            if (i12 == 1) {
                if (C11330m.m43455e() == 1) {
                    LessonOnlineManager.m41732W3(getContext()).m42072e6(false, this.f38596l);
                } else {
                    LessonOnlineManager.m41732W3(getContext()).m42072e6(true, this.f38596l);
                }
            } else if (i12 == 2) {
                if (C11330m.m43456f() == 1) {
                    LessonOnlineManager.m41732W3(getContext()).m42046b6(false, this.f38596l);
                } else {
                    LessonOnlineManager.m41732W3(getContext()).m42046b6(true, this.f38596l);
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
