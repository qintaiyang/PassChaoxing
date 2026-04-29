package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.RadioGroup;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DynamicListTitleBar extends NoteListTitleBar implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: w */
    public View f68407w;

    /* renamed from: x */
    public View f68408x;

    /* renamed from: y */
    public View f68409y;

    /* renamed from: z */
    public InterfaceC18782a f68410z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicListTitleBar$a */
    public interface InterfaceC18782a {
        /* renamed from: D8 */
        void mo71242D8(int noteGroupType);

        /* renamed from: h3 */
        void mo71269h3(int noteGroupType);
    }

    public DynamicListTitleBar(Context context) {
        super(context);
    }

    public DynamicListTitleBar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    /* renamed from: h */
    public void mo74162h() {
        this.f68843a.setVisibility(8);
        setFriendBtnDrawable(C8207R.drawable.white_ic_down);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
        int i11 = checkedId == C8207R.id.rbtnMy ? 21 : 1;
        m74165y(i11);
        InterfaceC18782a interfaceC18782a = this.f68410z;
        if (interfaceC18782a != null) {
            interfaceC18782a.mo71242D8(i11);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    public void setFriendBtnText(String text) {
        this.f68845c.setText(text);
    }

    public void setRadioGroupCheckedListener(InterfaceC18782a radioGroupCheckedListener) {
        this.f68410z = radioGroupCheckedListener;
    }

    public void setTitleBackgroundColor(int res) {
        this.f68407w.setBackgroundResource(res);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    public void setType(int type) {
        this.f68855m = type;
        m74425o();
    }

    /* renamed from: y */
    public void m74165y(int type) {
        if (type == 21) {
            this.f68847e.setTypeface(Typeface.defaultFromStyle(1));
            this.f68847e.setTextColor(getContext().getResources().getColor(C8207R.color.color_333333));
            this.f68847e.setTextSize(18.0f);
            this.f68845c.setTypeface(Typeface.defaultFromStyle(0));
            this.f68845c.setTextColor(getContext().getResources().getColor(C25727R.color.color_999999));
            this.f68845c.setTextSize(17.0f);
            return;
        }
        this.f68847e.setTypeface(Typeface.defaultFromStyle(0));
        this.f68847e.setTextColor(getContext().getResources().getColor(C25727R.color.color_999999));
        this.f68847e.setTextSize(17.0f);
        this.f68845c.setTypeface(Typeface.defaultFromStyle(1));
        this.f68845c.setTextColor(getContext().getResources().getColor(C8207R.color.color_333333));
        this.f68845c.setTextSize(18.0f);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    public View getLayoutView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_dynamic_list_title_bar, this);
        this.f68407w = viewInflate.findViewById(C8207R.id.container);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    /* renamed from: l */
    public void mo74163l() {
        super.mo74163l();
        this.f68408x = getLayoutView().findViewById(C8207R.id.line1);
        this.f68409y = getLayoutView().findViewById(C8207R.id.line2);
        this.f68845c.setOnClickListener(null);
        this.f68846d.setOnClickListener(null);
        this.f68845c.setTextSize(17.0f);
        this.f68846d.setTextSize(17.0f);
        this.f68847e.setTextSize(17.0f);
        this.f68847e.setOnClickListener(null);
        this.f68846d.setVisibility(8);
        this.f68409y.setVisibility(8);
        this.f68844b.setOnCheckedChangeListener(this);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    public void setFriendBtnDrawable(int drawable) {
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 1) {
            this.f68847e.setVisibility(0);
            this.f68408x.setVisibility(8);
            this.f68845c.setVisibility(8);
        } else {
            this.f68847e.setVisibility(0);
            this.f68408x.setVisibility(0);
            this.f68845c.setVisibility(0);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar
    /* renamed from: v */
    public void mo74164v(PopupWindow popupWindow) {
        popupWindow.showAtLocation(this, 49, 0, (int) C6514d.m23592a(getContext(), 62.0f));
    }

    /* renamed from: z */
    public void m74166z(int itemType, String groupId, String name) throws NumberFormatException {
        int i11;
        C6335d.m22919d().m23008u().mo22909i(NoteListTitleBar.f68840t, "--setSelNoteTypeNew---itemType=" + itemType + "--groupId==" + groupId + "---name==" + name);
        if (!C26117w.m106867s(groupId)) {
            itemType = 3;
        }
        String string = null;
        if (!C26117w.m106867s(groupId)) {
            try {
                i11 = Integer.parseInt(groupId);
            } catch (Exception unused) {
                i11 = 0;
            }
            if (i11 > 0) {
                NoteGroup noteGroup = new NoteGroup();
                noteGroup.setId(itemType);
                noteGroup.setGroupId(groupId);
                noteGroup.setName(name);
                noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
                setSelFriendGroupNew(noteGroup);
                this.f68845c.setChecked(true);
                this.f68847e.setChecked(false);
                this.f68851i = this.f68845c;
                m74165y(1);
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                if (("--setSelNoteTypeNew---noteGroup1111==" + noteGroup) != null) {
                    string = noteGroup.toString();
                }
                abstractC6346oM23008u.mo22909i(NoteListTitleBar.f68840t, string);
                InterfaceC18782a interfaceC18782a = this.f68410z;
                if (interfaceC18782a != null) {
                    interfaceC18782a.mo71269h3(1);
                    return;
                }
                return;
            }
        }
        NoteGroup noteGroupM74422k = m74422k(itemType, groupId);
        if (noteGroupM74422k == null && (noteGroupM74422k = m74422k(itemType, null)) == null) {
            noteGroupM74422k = new NoteGroup(itemType, name);
            noteGroupM74422k.setGroupId(groupId);
        }
        if (noteGroupM74422k.getId() == 21) {
            AbstractC6346o abstractC6346oM23008u2 = C6335d.m22919d().m23008u();
            if (("--setSelNoteTypeNew---noteGroup2222==" + noteGroupM74422k) != null) {
                string = noteGroupM74422k.toString();
            }
            abstractC6346oM23008u2.mo22909i(NoteListTitleBar.f68840t, string);
            setSelFriendGroupNew(noteGroupM74422k);
            this.f68845c.setChecked(false);
            this.f68847e.setChecked(true);
            this.f68851i = this.f68847e;
            m74165y(21);
            InterfaceC18782a interfaceC18782a2 = this.f68410z;
            if (interfaceC18782a2 != null) {
                interfaceC18782a2.mo71269h3(21);
                return;
            }
            return;
        }
        setSelFriendGroupNew(noteGroupM74422k);
        this.f68845c.setChecked(true);
        this.f68847e.setChecked(false);
        this.f68851i = this.f68845c;
        m74165y(1);
        AbstractC6346o abstractC6346oM23008u3 = C6335d.m22919d().m23008u();
        if (("--setSelNoteTypeNew---noteGroup333==" + noteGroupM74422k) != null) {
            string = noteGroupM74422k.toString();
        }
        abstractC6346oM23008u3.mo22909i(NoteListTitleBar.f68840t, string);
        InterfaceC18782a interfaceC18782a3 = this.f68410z;
        if (interfaceC18782a3 != null) {
            interfaceC18782a3.mo71269h3(1);
        }
    }
}
