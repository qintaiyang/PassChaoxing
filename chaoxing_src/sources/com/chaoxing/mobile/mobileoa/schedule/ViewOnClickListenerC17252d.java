package com.chaoxing.mobile.mobileoa.schedule;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import rw.C39620a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.mobileoa.schedule.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC17252d extends PopupWindow implements View.OnClickListener, RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public Context f61636a;

    /* renamed from: b */
    public Activity f61637b;

    /* renamed from: c */
    public a f61638c;

    /* renamed from: d */
    public RadioGroup f61639d;

    /* renamed from: e */
    public Button f61640e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.mobileoa.schedule.d$a */
    public interface a {
        /* renamed from: a */
        void mo66755a(int sortFlag);
    }

    /* renamed from: a */
    public void m66781a(a sortTypeCallbackListener) {
        this.f61638c = sortTypeCallbackListener;
    }

    /* renamed from: b */
    public void m66782b(View v11) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 24) {
            showAsDropDown(v11, 0, 0);
            return;
        }
        int[] iArr = new int[2];
        v11.getLocationOnScreen(iArr);
        int height = iArr[1] + v11.getHeight();
        if (i11 >= 25) {
            setHeight(((WindowManager) this.f61637b.getSystemService("window")).getDefaultDisplay().getHeight() - (height / 2));
        }
        showAtLocation(v11, 0, 0, height);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        a aVar;
        if (checkedId == C8207R.id.rb_default_sort) {
            a aVar2 = this.f61638c;
            if (aVar2 != null) {
                aVar2.mo66755a(0);
                return;
            }
            return;
        }
        if (checkedId == C8207R.id.rb_happentiem_sort) {
            a aVar3 = this.f61638c;
            if (aVar3 != null) {
                aVar3.mo66755a(1);
                return;
            }
            return;
        }
        if (checkedId == C8207R.id.rb_label_sort) {
            a aVar4 = this.f61638c;
            if (aVar4 != null) {
                aVar4.mo66755a(2);
                return;
            }
            return;
        }
        if (checkedId != C8207R.id.rb_priority_sort || (aVar = this.f61638c) == null) {
            return;
        }
        aVar.mo66755a(3);
    }

    public ViewOnClickListenerC17252d(Activity activity) {
        this.f61636a = activity;
        this.f61637b = activity;
        View viewInflate = LayoutInflater.from(activity).inflate(C8207R.layout.layout_schedule_sort_data_pop, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C8207R.id.sort_close_zone);
        this.f61640e = (Button) viewInflate.findViewById(C8207R.id.btnSortCancle);
        this.f61639d = (RadioGroup) viewInflate.findViewById(C8207R.id.schedule_sort_rg);
        int iM91364c = C22775j0.m91364c(this.f61636a, "ScheduleSortFlag", 0);
        if (iM91364c == 0) {
            this.f61639d.check(C8207R.id.rb_default_sort);
        } else if (iM91364c == 1) {
            this.f61639d.check(C8207R.id.rb_happentiem_sort);
        } else if (iM91364c == 2) {
            this.f61639d.check(C8207R.id.rb_label_sort);
        } else if (iM91364c == 3) {
            this.f61639d.check(C8207R.id.rb_priority_sort);
        }
        this.f61639d.setOnCheckedChangeListener(this);
        linearLayout.setOnClickListener(this);
        setOutsideTouchable(true);
        setContentView(viewInflate);
        setHeight(-2);
        setWidth(-1);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(1929379840));
    }

    /* renamed from: c */
    public void m66783c(View v11) {
        C39620a.m160853a(this, v11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.sort_close_zone || v11.getId() == C8207R.id.btnSortCancle) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
