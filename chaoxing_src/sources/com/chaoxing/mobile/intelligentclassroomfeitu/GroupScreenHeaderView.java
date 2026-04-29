package com.chaoxing.mobile.intelligentclassroomfeitu;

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
    public EditText f57903a;

    /* renamed from: b */
    public TextView f57904b;

    /* renamed from: c */
    public InterfaceC16194a f57905c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.GroupScreenHeaderView$a */
    public interface InterfaceC16194a {
        /* renamed from: a */
        void m62634a();
    }

    public GroupScreenHeaderView(Context context) {
        this(context, null);
    }

    public void setNetWork(int resId) {
        this.f57904b.setText(resId);
    }

    public GroupScreenHeaderView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public CharSequence getIp() {
        return this.f57903a.getText();
    }

    public void setNetWork(CharSequence cs2) {
        this.f57904b.setText(cs2);
    }

    public void setNetworkVisibility(int visibility) {
        this.f57904b.setVisibility(visibility);
    }

    public void setOnGroupScreenListener(InterfaceC16194a onGroupScreenListener) {
        this.f57905c = onGroupScreenListener;
    }

    public GroupScreenHeaderView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m62633b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62632a(GroupScreenHeaderView groupScreenHeaderView, View view) {
        groupScreenHeaderView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC16194a interfaceC16194a = groupScreenHeaderView.f57905c;
        if (interfaceC16194a != null) {
            interfaceC16194a.m62634a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: b */
    public final void m62633b() {
        View.inflate(getContext(), C8207R.layout.view_feitu_group_screen_header, this);
        this.f57903a = (EditText) findViewById(C8207R.id.input_ip);
        ((TextView) findViewById(C8207R.id.scan)).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupScreenHeaderView.m62632a(this.f58339a, view);
            }
        });
        this.f57904b = (TextView) findViewById(C8207R.id.current_network);
    }
}
