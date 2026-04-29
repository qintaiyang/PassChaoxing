package com.chaoxing.mobile.group.module;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.module.C14195a;
import com.chaoxing.mobile.note.NoteGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1122yh.C41635b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupTitleBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public TextView f48966a;

    /* renamed from: b */
    public RadioGroup f48967b;

    /* renamed from: c */
    public RadioButton f48968c;

    /* renamed from: d */
    public RadioButton f48969d;

    /* renamed from: e */
    public NoteGroup f48970e;

    /* renamed from: f */
    public InterfaceC14189c f48971f;

    /* renamed from: g */
    public List<NoteGroup> f48972g;

    /* renamed from: h */
    public Button f48973h;

    /* renamed from: i */
    public C14195a f48974i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.GroupTitleBar$a */
    public class C14187a implements C14195a.c {
        public C14187a() {
        }

        @Override // com.chaoxing.mobile.group.module.C14195a.c
        /* renamed from: a */
        public void mo54811a(NoteGroup noteGroup) {
            if (GroupTitleBar.this.f48970e.equals(noteGroup)) {
                return;
            }
            GroupTitleBar.this.setSelFriendGroup(noteGroup);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.GroupTitleBar$b */
    public class C14188b implements PopupWindow.OnDismissListener {
        public C14188b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            GroupTitleBar.this.f48968c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.white_ic_down, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.module.GroupTitleBar$c */
    public interface InterfaceC14189c {
        /* renamed from: z0 */
        void m54812z0(NoteGroup noteGroup);
    }

    public GroupTitleBar(Context context) {
        super(context);
        m54808d();
    }

    /* renamed from: b */
    public void m54806b() {
        this.f48967b.check(C8207R.id.rbtnFriend);
        RadioButton radioButton = this.f48968c;
        this.f48973h = radioButton;
        radioButton.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    /* renamed from: c */
    public void m54807c() {
        this.f48967b.check(C8207R.id.rbtnGroups);
        this.f48973h = this.f48969d;
        this.f48968c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    /* renamed from: e */
    public void m54809e() {
        if (this.f48974i == null) {
            this.f48974i = new C14195a(getContext());
        }
        this.f48974i.m54828f(new C14187a());
        PopupWindow popupWindowM54826d = this.f48974i.m54826d(getContext(), this.f48970e.getId());
        popupWindowM54826d.setOnDismissListener(new C14188b());
        popupWindowM54826d.showAsDropDown(this.f48968c, (int) (-C6514d.m23592a(getContext(), 20.0f)), 0);
        C6778g.m24682d().m24684b(popupWindowM54826d);
        this.f48968c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.white_ic_up, 0);
    }

    /* renamed from: f */
    public void m54810f(String title) {
        this.f48967b.setVisibility(8);
        this.f48966a.setText(title);
        this.f48966a.setVisibility(0);
    }

    public NoteGroup getSelNoteGroup() {
        return this.f48970e;
    }

    public void setNoteGroupListener(InterfaceC14189c noteGroupListener) {
        this.f48971f = noteGroupListener;
    }

    public void setSelFriendGroup(NoteGroup selNoteGroup) {
        if (selNoteGroup == null || selNoteGroup.equals(this.f48970e)) {
            return;
        }
        this.f48970e = selNoteGroup;
        if (8 == selNoteGroup.getId()) {
            this.f48968c.setText(C8207R.string.pcenter_notes_all_particular);
        } else {
            this.f48968c.setText(selNoteGroup.getName());
        }
        InterfaceC14189c interfaceC14189c = this.f48971f;
        if (interfaceC14189c != null) {
            interfaceC14189c.m54812z0(selNoteGroup);
        }
    }

    public GroupTitleBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        m54808d();
    }

    /* renamed from: d */
    public final void m54808d() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_group_title_bar, this);
        this.f48966a = (TextView) C6783l.m24761k(this, C8207R.id.tvTitle);
        this.f48967b = (RadioGroup) C6783l.m24761k(this, C8207R.id.rgContainer);
        this.f48968c = (RadioButton) C6783l.m24761k(this, C8207R.id.rbtnFriend);
        this.f48969d = (RadioButton) C6783l.m24761k(this, C8207R.id.rbtnGroups);
        this.f48968c.setOnClickListener(this);
        this.f48969d.setOnClickListener(this);
        this.f48970e = new NoteGroup(4, getResources().getString(C8207R.string.pcenter_notes_all_all));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f48973h) {
            NBSActionInstrumentation.onClickEventExit();
        } else {
            EventBus.getDefault().post(new C41635b(v11.getId(), this.f48970e));
            NBSActionInstrumentation.onClickEventExit();
        }
    }
}
