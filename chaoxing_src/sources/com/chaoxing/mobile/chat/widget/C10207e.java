package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.chat.widget.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10207e extends PopupWindow {

    /* renamed from: d */
    public static final String f34482d = "ChatMeetFeedbackPopWindow";

    /* renamed from: a */
    public View f34483a;

    /* renamed from: b */
    public LinearLayout f34484b;

    /* renamed from: c */
    public LinearLayout f34485c;

    public C10207e(Context context) {
        super((View) null, -1, -1, true);
        View viewInflate = LayoutInflater.from(context).inflate(C8207R.layout.pw_chat_meet_feedback, (ViewGroup) null);
        this.f34483a = viewInflate;
        this.f34484b = (LinearLayout) viewInflate.findViewById(C8207R.id.ll_bottom);
        this.f34485c = (LinearLayout) this.f34483a.findViewById(C8207R.id.rlContent);
        setContentView(this.f34483a);
        this.f34485c.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C10207e.m38963a(this.f34472a, view);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m38963a(C10207e c10207e, View view) {
        c10207e.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        c10207e.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public void m38964b(View anchor) {
        C6335d.m22919d().m23008u().mo22909i(f34482d, "showPopupWindow...");
        int height = C6515e.m23597b(C6515e.m23600e(anchor.getContext())).getHeight();
        int iM23599d = C6515e.m23599d(anchor.getContext());
        int[] iArr = new int[2];
        anchor.getLocationOnScreen(iArr);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f34484b.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, ((height + iM23599d) - iArr[1]) - anchor.getMeasuredHeight());
        this.f34484b.setLayoutParams(layoutParams);
        showAsDropDown(anchor);
    }
}
