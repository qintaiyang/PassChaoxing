package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.CommonLog;
import com.chaoxing.mobile.note.widget.DialogC18972b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommomLogListTitleBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f68253a;

    /* renamed from: b */
    public RadioGroup f68254b;

    /* renamed from: c */
    public RadioButton f68255c;

    /* renamed from: d */
    public RadioButton f68256d;

    /* renamed from: e */
    public RadioButton f68257e;

    /* renamed from: f */
    public TextView f68258f;

    /* renamed from: g */
    public CommonLog f68259g;

    /* renamed from: h */
    public InterfaceC18741c f68260h;

    /* renamed from: i */
    public List<CommonLog> f68261i;

    /* renamed from: j */
    public int f68262j;

    /* renamed from: k */
    public DialogC18972b f68263k;

    /* renamed from: l */
    public View f68264l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.CommomLogListTitleBar$a */
    public class C18739a implements DialogC18972b.c {
        public C18739a() {
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18972b.c
        /* renamed from: a */
        public void mo74040a(CommonLog commonLog) {
            if (CommomLogListTitleBar.this.f68259g == null || !CommomLogListTitleBar.this.f68259g.equals(commonLog)) {
                CommomLogListTitleBar.this.setSelCommonLog(commonLog);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.CommomLogListTitleBar$b */
    public class DialogInterfaceOnDismissListenerC18740b implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC18740b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            CommomLogListTitleBar.this.setFriendBtnDrawable(C8207R.drawable.white_ic_down);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.CommomLogListTitleBar$c */
    public interface InterfaceC18741c {
        /* renamed from: w3 */
        void mo69171w3(CommonLog commonLog);
    }

    public CommomLogListTitleBar(Context context) {
        super(context);
        this.f68262j = 0;
        m74034c();
    }

    private void setFriendBtnText(String text) {
        this.f68255c.setText(text);
        setFriendBtnDrawable(this.f68262j);
    }

    /* renamed from: b */
    public void m74033b() {
        this.f68253a.setVisibility(8);
        this.f68254b.check(C8207R.id.rbtnFriend);
        setFriendBtnDrawable(C8207R.drawable.white_ic_down);
    }

    /* renamed from: d */
    public void m74035d() {
        this.f68261i = new ArrayList();
    }

    /* renamed from: e */
    public void m74036e() {
        DialogC18972b dialogC18972b = new DialogC18972b(getContext(), C8207R.style.StudyTheme_Light_Dialog);
        this.f68263k = dialogC18972b;
        dialogC18972b.m74656g(this.f68261i);
        DialogC18972b dialogC18972b2 = this.f68263k;
        CommonLog commonLog = this.f68259g;
        dialogC18972b2.m74658i(commonLog == null ? "" : commonLog.getMark());
        this.f68263k.m74657h(new C18739a());
        this.f68263k.setCanceledOnTouchOutside(true);
        this.f68263k.setOnDismissListener(new DialogInterfaceOnDismissListenerC18740b());
        setFriendBtnDrawable(C8207R.drawable.white_ic_up);
        this.f68263k.show();
    }

    /* renamed from: f */
    public void m74037f(PopupWindow popupWindow) {
        m74038g(popupWindow, this.f68255c);
    }

    public CommonLog getSelCommonLog() {
        return this.f68259g;
    }

    /* renamed from: h */
    public void m74039h(String title) {
        this.f68253a.setVisibility(0);
        this.f68253a.setText(title);
        this.f68254b.setVisibility(8);
    }

    public void setFriendBtnDrawable(int drawable) {
        if (C8207R.drawable.white_ic_down == drawable) {
            drawable = C8207R.drawable.blue_ic_down;
        } else if (C8207R.drawable.white_ic_up == drawable) {
            drawable = C8207R.drawable.blue_ic_up;
        }
        this.f68262j = drawable;
        this.f68255c.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable, 0);
        this.f68255c.setCompoundDrawablePadding(20);
    }

    public void setGroupList(List<CommonLog> listGroup) {
        this.f68261i.clear();
        this.f68261i.addAll(listGroup);
        setFriendBtnText(this.f68261i.get(0).getName());
    }

    public void setNoteGroupListener(InterfaceC18741c noteGroupListener) {
        this.f68260h = noteGroupListener;
    }

    public void setSelCommonLog(CommonLog commonLog) {
        if (commonLog == null) {
            return;
        }
        if (this.f68255c.isChecked()) {
            setFriendBtnDrawable(C8207R.drawable.white_ic_down);
        } else {
            setFriendBtnDrawable(C8207R.drawable.blue_ic_down);
        }
        if (commonLog.equals(this.f68259g)) {
            return;
        }
        this.f68259g = commonLog;
        setFriendBtnText(commonLog.getName());
        InterfaceC18741c interfaceC18741c = this.f68260h;
        if (interfaceC18741c != null) {
            interfaceC18741c.mo69171w3(this.f68259g);
        }
    }

    public void setTitleBackgroundColor(int res) {
        this.f68264l.setBackgroundResource(res);
    }

    /* renamed from: c */
    public final void m74034c() {
        View layoutView = getLayoutView();
        this.f68253a = (TextView) C6783l.m24761k(layoutView, C8207R.id.tvTitle);
        this.f68258f = (TextView) C6783l.m24761k(layoutView, C8207R.id.btnAllSel);
        this.f68254b = (RadioGroup) C6783l.m24761k(layoutView, C8207R.id.rgContainer);
        this.f68255c = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnFriend);
        this.f68256d = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnGroups);
        this.f68257e = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnMy);
        this.f68264l = layoutView.findViewById(C8207R.id.container);
        this.f68255c.setOnClickListener(this);
        this.f68256d.setOnClickListener(this);
        this.f68257e.setOnClickListener(this);
        this.f68258f.setOnClickListener(this);
        m74035d();
    }

    /* renamed from: g */
    public void m74038g(PopupWindow popupWindow, View anchor) {
        popupWindow.showAsDropDown(anchor, (int) (-C6514d.m23592a(getContext(), 25.0f)), 0);
    }

    public View getLayoutView() {
        return LayoutInflater.from(getContext()).inflate(C8207R.layout.view_commonlog_list_title_bar, this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f68255c) {
            m74036e();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public CommomLogListTitleBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68262j = 0;
        m74034c();
    }
}
