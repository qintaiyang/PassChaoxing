package com.chaoxing.mobile.intelligentclassroom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupScreenHeaderView extends LinearLayout {

    /* renamed from: a */
    public EditText f57589a;

    /* renamed from: b */
    public TextView f57590b;

    /* renamed from: c */
    public InterfaceC16089a f57591c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.GroupScreenHeaderView$a */
    public interface InterfaceC16089a {
        /* renamed from: a */
        void mo62339a();
    }

    public GroupScreenHeaderView(Context context) {
        this(context, null);
    }

    public void setNetWork(int resId) {
        this.f57590b.setText(resId);
    }

    public GroupScreenHeaderView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CharSequence getIp() {
        return this.f57589a.getText();
    }

    public void setNetWork(CharSequence cs2) {
        this.f57590b.setText(cs2);
    }

    public void setNetworkVisibility(int visibility) {
        this.f57590b.setVisibility(visibility);
    }

    public void setOnGroupScreenListener(InterfaceC16089a onGroupScreenListener) {
        this.f57591c = onGroupScreenListener;
    }

    public GroupScreenHeaderView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m62338b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62337a(GroupScreenHeaderView groupScreenHeaderView, View view) {
        groupScreenHeaderView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC16089a interfaceC16089a = groupScreenHeaderView.f57591c;
        if (interfaceC16089a != null) {
            interfaceC16089a.mo62339a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public final void m62338b() {
        View.inflate(getContext(), C8207R.layout.view_group_screen_header, this);
        this.f57589a = (EditText) findViewById(C8207R.id.input_ip);
        ((TextView) findViewById(C8207R.id.scan)).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupScreenHeaderView.m62337a(this.f57647a, view);
            }
        });
        this.f57590b = (TextView) findViewById(C8207R.id.current_network);
    }
}
