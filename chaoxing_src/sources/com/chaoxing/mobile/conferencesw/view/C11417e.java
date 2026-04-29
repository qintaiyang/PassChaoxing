package com.chaoxing.mobile.conferencesw.view;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LiveCallApplyAdapter;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.conferencesw.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11417e extends PopupWindow {

    /* renamed from: a */
    public int f38907a;

    /* renamed from: b */
    public int f38908b;

    /* renamed from: c */
    public View f38909c;

    /* renamed from: d */
    public Context f38910d;

    /* renamed from: e */
    public LiveCallApplyAdapter f38911e;

    /* renamed from: f */
    public TextView f38912f;

    /* renamed from: d */
    public final void m43847d() {
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        new ColorDrawable(this.f38910d.getResources().getColor(R.color.white));
        setBackgroundDrawable(null);
        setOutsideTouchable(true);
        this.f38909c.measure(0, 0);
        this.f38908b = this.f38909c.getMeasuredHeight();
        this.f38907a = this.f38909c.getMeasuredWidth();
    }

    /* renamed from: e */
    public void m43848e(View v11) {
        int[] iArr = new int[2];
        v11.getLocationOnScreen(iArr);
        showAtLocation(v11, 0, iArr[0] - (this.f38907a / 2), iArr[1] - this.f38908b);
    }

    /* renamed from: b */
    public final void m43845b(LiveCallApplyAdapter.InterfaceC11179b listener) {
        View viewInflate = View.inflate(this.f38910d, C8207R.layout.popup_lesson_call_apply, null);
        this.f38909c = viewInflate;
        setContentView(viewInflate);
        this.f38912f = (TextView) this.f38909c.findViewById(C8207R.id.tv_apply_count);
        RecyclerView recyclerView = (RecyclerView) this.f38909c.findViewById(C8207R.id.rv_apply_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f38910d));
        LiveCallApplyAdapter liveCallApplyAdapter = new LiveCallApplyAdapter(this.f38910d);
        this.f38911e = liveCallApplyAdapter;
        liveCallApplyAdapter.m42783D(listener);
        recyclerView.setAdapter(this.f38911e);
        this.f38909c.findViewById(C8207R.id.iv_close).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11417e.m43844a(this.f38906a, view);
            }
        });
    }

    /* renamed from: c */
    public void m43846c(List<ContactPersonInfo> data) {
        LiveCallApplyAdapter liveCallApplyAdapter = this.f38911e;
        if (liveCallApplyAdapter != null) {
            liveCallApplyAdapter.m42782C(data);
        }
        if (data == null || data.size() <= 0) {
            this.f38912f.setText("");
            return;
        }
        this.f38912f.setText("(" + data.size() + ")");
    }

    public C11417e(Context context, LiveCallApplyAdapter.InterfaceC11179b listener) {
        super(context);
        this.f38910d = context;
        m43845b(listener);
        m43847d();
    }

    /* renamed from: a */
    public static /* synthetic */ void m43844a(C11417e c11417e, View view) {
        c11417e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c11417e.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }
}
