package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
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
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.InterfaceC17382p;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.widget.DialogC18987i0;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26103i;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import dk.C32619q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListTitleBar extends LinearLayout implements View.OnClickListener {

    /* renamed from: t */
    public static final String f68840t = "NoteListTitleBar";

    /* renamed from: u */
    public static final int f68841u = 0;

    /* renamed from: v */
    public static final int f68842v = 1;

    /* renamed from: a */
    public TextView f68843a;

    /* renamed from: b */
    public RadioGroup f68844b;

    /* renamed from: c */
    public RadioButton f68845c;

    /* renamed from: d */
    public RadioButton f68846d;

    /* renamed from: e */
    public RadioButton f68847e;

    /* renamed from: f */
    public TextView f68848f;

    /* renamed from: g */
    public NoteGroup f68849g;

    /* renamed from: h */
    public InterfaceC18877j f68850h;

    /* renamed from: i */
    public Button f68851i;

    /* renamed from: j */
    public C18979e0 f68852j;

    /* renamed from: k */
    public boolean f68853k;

    /* renamed from: l */
    public InterfaceC17382p f68854l;

    /* renamed from: m */
    public int f68855m;

    /* renamed from: n */
    public List<NoteGroup> f68856n;

    /* renamed from: o */
    public int f68857o;

    /* renamed from: p */
    public DialogC18987i0 f68858p;

    /* renamed from: q */
    public NoteGroup f68859q;

    /* renamed from: r */
    public Button f68860r;

    /* renamed from: s */
    public ShareNotePageIndicator f68861s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$a */
    public class C18868a implements InterfaceC26057a {
        public C18868a() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            NoteListTitleBar noteListTitleBar;
            NoteGroup noteGroupM74422k;
            NoteListTitleBar.this.m74419g(C24207u.m98747O());
            if (NoteListTitleBar.this.f68850h != null) {
                NoteListTitleBar.this.f68850h.mo67959e5(NoteListTitleBar.this.f68856n);
            }
            if (NoteListTitleBar.this.f68849g == null || (noteGroupM74422k = (noteListTitleBar = NoteListTitleBar.this).m74422k(noteListTitleBar.f68849g.getId(), NoteListTitleBar.this.f68849g.getGroupId())) == null) {
                return;
            }
            NoteListTitleBar.this.setSelFriendGroupNew(noteGroupM74422k);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$b */
    public class C18869b implements InterfaceC26057a {
        public C18869b() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (NoteListTitleBar.this.f68858p != null) {
                NoteListTitleBar.this.m74418f(C24207u.m98747O());
                NoteListTitleBar noteListTitleBar = NoteListTitleBar.this;
                noteListTitleBar.f68858p.m74760m(noteListTitleBar.f68856n);
                if (NoteListTitleBar.this.f68849g == null) {
                    return;
                }
                NoteListTitleBar noteListTitleBar2 = NoteListTitleBar.this;
                NoteGroup noteGroupM74756i = noteListTitleBar2.f68858p.m74756i(noteListTitleBar2.f68849g.getId(), NoteListTitleBar.this.f68849g.getGroupId());
                if (noteGroupM74756i == null) {
                    return;
                }
                NoteListTitleBar.this.f68858p.m74764q(noteGroupM74756i.getId());
                NoteListTitleBar.this.f68858p.m74763p(noteGroupM74756i.getGroupId());
                NoteListTitleBar.this.setSelFriendGroupUp(noteGroupM74756i);
                NoteListTitleBar.this.f68858p.m74758k();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$c */
    public class C18870c implements DialogC18987i0.e {
        public C18870c() {
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: a */
        public void mo74434a(NoteGroup noteGroup) {
            if (NoteListTitleBar.this.f68849g.equals(noteGroup)) {
                return;
            }
            NoteListTitleBar.this.setSelFriendGroup(noteGroup);
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: c */
        public void mo74436c() {
            if (NoteListTitleBar.this.f68850h != null) {
                NoteListTitleBar.this.f68850h.mo67952U4();
            }
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: d */
        public void mo74437d(int type) {
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: b */
        public void mo74435b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$d */
    public class DialogInterfaceOnDismissListenerC18871d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC18871d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            NoteListTitleBar.this.setFriendBtnDrawable(C8207R.drawable.white_ic_down);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$e */
    public class C18872e implements InterfaceC26057a {
        public C18872e() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (NoteListTitleBar.this.f68858p != null) {
                NoteListTitleBar.this.m74419g(C24207u.m98747O());
                NoteListTitleBar noteListTitleBar = NoteListTitleBar.this;
                noteListTitleBar.f68858p.m74761n(noteListTitleBar.f68856n);
                if (NoteListTitleBar.this.f68850h != null) {
                    NoteListTitleBar.this.f68850h.mo67959e5(NoteListTitleBar.this.f68856n);
                }
                if (NoteListTitleBar.this.f68849g == null) {
                    return;
                }
                NoteListTitleBar noteListTitleBar2 = NoteListTitleBar.this;
                NoteGroup noteGroupM74756i = noteListTitleBar2.f68858p.m74756i(noteListTitleBar2.f68849g.getId(), NoteListTitleBar.this.f68849g.getGroupId());
                if (noteGroupM74756i == null) {
                    return;
                }
                NoteListTitleBar.this.f68858p.m74764q(noteGroupM74756i.getId());
                NoteListTitleBar.this.f68858p.m74763p(noteGroupM74756i.getGroupId());
                NoteListTitleBar.this.setSelFriendGroupNew(noteGroupM74756i);
                NoteListTitleBar.this.f68858p.m74758k();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$f */
    public class C18873f implements DialogC18987i0.e {
        public C18873f() {
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: a */
        public void mo74434a(NoteGroup noteGroup) {
            if (NoteListTitleBar.this.f68849g.equals(noteGroup)) {
                return;
            }
            NoteListTitleBar.this.setSelFriendGroupNew(noteGroup);
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: b */
        public void mo74435b() {
            if (NoteListTitleBar.this.f68850h != null) {
                NoteListTitleBar.this.f68850h.mo67967m3();
            }
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: c */
        public void mo74436c() {
            if (NoteListTitleBar.this.f68850h != null) {
                NoteListTitleBar.this.f68850h.mo67952U4();
            }
        }

        @Override // com.chaoxing.mobile.note.widget.DialogC18987i0.e
        /* renamed from: d */
        public void mo74437d(int type) {
            if (type == 21) {
                NoteListTitleBar.this.f68844b.check(C8207R.id.rbtnMy);
            } else {
                NoteListTitleBar.this.f68844b.check(C8207R.id.rbtnFriend);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$g */
    public class DialogInterfaceOnDismissListenerC18874g implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC18874g() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$h */
    public class C18875h implements InterfaceC26057a {
        public C18875h() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$i */
    public class C18876i implements Comparator<NoteGroup> {
        public C18876i() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(NoteGroup o12, NoteGroup o22) {
            if (C26117w.m106867s(o12.getGroupId()) && C26117w.m106867s(o22.getGroupId())) {
                return 0;
            }
            if (C26117w.m106867s(o12.getGroupId()) && !C26117w.m106867s(o22.getGroupId())) {
                return -1;
            }
            if (!C26117w.m106867s(o12.getGroupId()) && C26117w.m106867s(o22.getGroupId())) {
                return 1;
            }
            if (!C26117w.m106867s(o12.getGroupId()) && !C26117w.m106867s(o22.getGroupId()) && NoteListTitleBar.this.f68849g != null) {
                if (C26117w.m106852d(o12.getGroupId(), NoteListTitleBar.this.f68849g.getGroupId())) {
                    return -1;
                }
                if (C26117w.m106852d(o22.getGroupId(), NoteListTitleBar.this.f68849g.getGroupId())) {
                    return 1;
                }
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.NoteListTitleBar$j */
    public interface InterfaceC18877j {
        /* renamed from: U4 */
        void mo67952U4();

        /* renamed from: e5 */
        void mo67959e5(List<NoteGroup> noteGroups);

        /* renamed from: m3 */
        void mo67967m3();

        /* renamed from: z0 */
        void mo67972z0(NoteGroup noteGroup);
    }

    public NoteListTitleBar(Context context) {
        super(context);
        this.f68853k = false;
        this.f68855m = 0;
        this.f68856n = new ArrayList();
        this.f68857o = 0;
        mo74163l();
    }

    private void setFriendBtnText(int textRes) {
        this.f68845c.setText(textRes);
        setFriendBtnDrawable(this.f68857o);
    }

    /* renamed from: f */
    public final void m74418f(List<PersonGroup> listFriendGroup) {
        this.f68856n.clear();
        Iterator<PersonGroup> it = listFriendGroup.iterator();
        while (it.hasNext()) {
            this.f68856n.add(m74420i(it.next()));
        }
    }

    /* renamed from: g */
    public final void m74419g(List<PersonGroup> listFriendGroup) {
        this.f68856n.clear();
        m74424n();
        Iterator<PersonGroup> it = listFriendGroup.iterator();
        while (it.hasNext()) {
            this.f68856n.add(m74420i(it.next()));
        }
    }

    public NoteGroup getLastNoteGroup() {
        return this.f68859q;
    }

    public List<NoteGroup> getListGroup() {
        return this.f68856n;
    }

    public NoteGroup getSelNoteGroup() {
        if (this.f68849g == null) {
            this.f68849g = new NoteGroup(21, getResources().getString(C8207R.string.pcenter_notes_all_me));
        }
        return this.f68849g;
    }

    /* renamed from: h */
    public void mo74162h() {
        this.f68843a.setVisibility(8);
        this.f68844b.check(C8207R.id.rbtnFriend);
        this.f68851i = this.f68845c;
        setFriendBtnDrawable(C8207R.drawable.white_ic_down);
    }

    /* renamed from: i */
    public final NoteGroup m74420i(PersonGroup friendGroup) {
        NoteGroup noteGroup = new NoteGroup();
        noteGroup.setGroupId(friendGroup.getId() + "");
        noteGroup.setName(friendGroup.getName());
        noteGroup.setId(3);
        noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
        return noteGroup;
    }

    /* renamed from: k */
    public NoteGroup m74422k(int type, String groupId) {
        for (NoteGroup noteGroup : this.f68856n) {
            if (noteGroup.getId() == type && m74421j(noteGroup.getGroupId(), groupId)) {
                return noteGroup;
            }
        }
        if (this.f68856n.isEmpty()) {
            return null;
        }
        return this.f68844b.getCheckedRadioButtonId() == C8207R.id.rbtnMy ? this.f68856n.get(0) : this.f68856n.size() > 1 ? this.f68856n.get(1) : this.f68856n.get(0);
    }

    /* renamed from: m */
    public void m74423m() {
        this.f68849g = new NoteGroup(21, getResources().getString(C8207R.string.pcenter_notes_all_me));
    }

    /* renamed from: q */
    public final void m74427q() {
        ArrayList arrayList = new ArrayList();
        List<NoteGroup> list = this.f68856n;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (NoteGroup noteGroup : this.f68856n) {
            if (!C26117w.m106867s(noteGroup.getGroupId())) {
                PersonGroup personGroup = new PersonGroup();
                personGroup.setId(C26103i.m106649t(noteGroup.getGroupId()));
                personGroup.setName(noteGroup.getName());
                arrayList.add(personGroup);
            }
        }
        C24207u.m98746M(getContext()).m98795O0(arrayList, new C18875h());
    }

    /* renamed from: r */
    public void m74428r() {
        this.f68844b.setVisibility(8);
        this.f68843a.setText(C8207R.string.common_batch_edit);
        this.f68843a.setVisibility(0);
        this.f68860r.setVisibility(0);
    }

    public void setFriendBtnDrawable(int drawable) {
        this.f68857o = drawable;
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 1) {
            this.f68845c.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f68845c.setCompoundDrawablePadding(0);
        } else {
            this.f68845c.setCompoundDrawablesWithIntrinsicBounds(0, 0, drawable, 0);
            this.f68845c.setCompoundDrawablePadding(20);
        }
    }

    public void setNoteGroupListener(InterfaceC18877j noteGroupListener) {
        this.f68850h = noteGroupListener;
    }

    public void setOnSelectAllListener(InterfaceC17382p onSelectAllListener) {
        this.f68854l = onSelectAllListener;
    }

    public void setPageIndicator(ShareNotePageIndicator pageIndicator) {
        this.f68861s = pageIndicator;
    }

    public void setSelFriendGroup(NoteGroup selNoteGroup) {
        if (selNoteGroup == null || selNoteGroup.equals(this.f68849g)) {
            return;
        }
        this.f68859q = this.f68849g;
        this.f68849g = selNoteGroup;
        setFriendBtnText(selNoteGroup.getName());
        InterfaceC18877j interfaceC18877j = this.f68850h;
        if (interfaceC18877j != null) {
            interfaceC18877j.mo67972z0(selNoteGroup);
        }
    }

    public void setSelFriendGroupNew(NoteGroup selNoteGroup) {
        if (selNoteGroup == null || selNoteGroup.equals(this.f68849g)) {
            return;
        }
        this.f68859q = this.f68849g;
        this.f68849g = selNoteGroup;
        if (this.f68861s != null && selNoteGroup.getId() != 21) {
            this.f68861s.setCurrentNoteGroup(selNoteGroup);
        }
        InterfaceC18877j interfaceC18877j = this.f68850h;
        if (interfaceC18877j != null) {
            interfaceC18877j.mo67972z0(selNoteGroup);
        }
        if (C26117w.m106867s(selNoteGroup.getGroupId())) {
            return;
        }
        m74433x();
        m74427q();
    }

    public void setSelFriendGroupUp(NoteGroup selNoteGroup) {
        if (selNoteGroup == null) {
            return;
        }
        DialogC18987i0 dialogC18987i0 = this.f68858p;
        if (dialogC18987i0 != null && dialogC18987i0.isShowing()) {
            if (this.f68845c.isChecked()) {
                setFriendBtnDrawable(C8207R.drawable.white_ic_up);
            } else {
                setFriendBtnDrawable(C8207R.drawable.blue_ic_up);
            }
        }
        if (selNoteGroup.equals(this.f68849g)) {
            return;
        }
        this.f68859q = this.f68849g;
        this.f68849g = selNoteGroup;
        setFriendBtnText(selNoteGroup.getName());
        InterfaceC18877j interfaceC18877j = this.f68850h;
        if (interfaceC18877j != null) {
            interfaceC18877j.mo67972z0(selNoteGroup);
        }
    }

    public void setType(int type) {
        this.f68855m = type;
        m74426p();
    }

    /* renamed from: t */
    public void m74430t() {
        this.f68858p = new DialogC18987i0(getContext(), C8207R.style.StudyTheme_Light_Dialog);
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
            List<PersonGroup> listM98747O = C24207u.m98747O();
            C24207u.m98746M(getContext()).m98831r0(new C18869b());
            m74418f(listM98747O);
        } else {
            this.f68856n.clear();
        }
        this.f68858p.m74760m(this.f68856n);
        NoteGroup noteGroup = this.f68849g;
        if (noteGroup != null) {
            this.f68858p.m74764q(noteGroup.getId());
            this.f68858p.m74763p(this.f68849g.getGroupId());
        }
        this.f68858p.m74762o(new C18870c());
        this.f68858p.setCanceledOnTouchOutside(true);
        this.f68858p.setOnDismissListener(new DialogInterfaceOnDismissListenerC18871d());
        setFriendBtnDrawable(C8207R.drawable.white_ic_up);
        this.f68858p.show();
    }

    /* renamed from: u */
    public void m74431u() {
        this.f68858p = new DialogC18987i0(getContext(), C8207R.style.StudyTheme_Light_Dialog);
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
            List<PersonGroup> listM98747O = C24207u.m98747O();
            C24207u.m98746M(getContext()).m98831r0(new C18872e());
            m74419g(listM98747O);
            InterfaceC18877j interfaceC18877j = this.f68850h;
            if (interfaceC18877j != null) {
                interfaceC18877j.mo67959e5(this.f68856n);
            }
        } else {
            this.f68856n.clear();
            m74419g(new ArrayList());
            InterfaceC18877j interfaceC18877j2 = this.f68850h;
            if (interfaceC18877j2 != null) {
                interfaceC18877j2.mo67959e5(this.f68856n);
            }
        }
        this.f68858p.m74761n(this.f68856n);
        NoteGroup noteGroup = this.f68849g;
        if (noteGroup != null) {
            this.f68858p.m74764q(noteGroup.getId());
            this.f68858p.m74763p(this.f68849g.getGroupId());
        }
        this.f68858p.m74762o(new C18873f());
        this.f68858p.m74759l(this.f68844b.getCheckedRadioButtonId() == C8207R.id.rbtnMy ? 21 : 1);
        this.f68858p.setCanceledOnTouchOutside(false);
        this.f68858p.setOnDismissListener(new DialogInterfaceOnDismissListenerC18874g());
        this.f68858p.show();
    }

    /* renamed from: v */
    public void mo74164v(PopupWindow popupWindow) {
        m74432w(popupWindow, this.f68845c);
    }

    /* renamed from: x */
    public final void m74433x() {
        Collections.sort(this.f68856n, new C18876i());
    }

    public View getLayoutView() {
        return LayoutInflater.from(getContext()).inflate(C8207R.layout.view_note_list_title_bar, this);
    }

    /* renamed from: j */
    public final boolean m74421j(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    /* renamed from: l */
    public void mo74163l() {
        View layoutView = getLayoutView();
        this.f68843a = (TextView) C6783l.m24761k(layoutView, C8207R.id.tvTitle);
        this.f68848f = (TextView) C6783l.m24761k(layoutView, C8207R.id.btnAllSel);
        this.f68844b = (RadioGroup) C6783l.m24761k(layoutView, C8207R.id.rgContainer);
        this.f68845c = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnFriend);
        this.f68846d = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnGroups);
        this.f68847e = (RadioButton) C6783l.m24761k(layoutView, C8207R.id.rbtnMy);
        this.f68860r = (Button) layoutView.findViewById(C8207R.id.btnLeft);
        this.f68845c.setOnClickListener(this);
        this.f68846d.setOnClickListener(this);
        this.f68847e.setOnClickListener(this);
        this.f68860r.setOnClickListener(this);
        this.f68848f.setOnClickListener(this);
        m74423m();
    }

    /* renamed from: n */
    public void m74424n() {
        Resources resources = getContext().getResources();
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 1) {
            NoteGroup noteGroup = new NoteGroup(21, resources.getString(C8207R.string.pcenter_notes_all_me));
            noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68856n.add(noteGroup);
            return;
        }
        NoteGroup noteGroup2 = new NoteGroup(21, resources.getString(C8207R.string.pcenter_notes_all_me));
        noteGroup2.setPuid(AccountManager.m97946E().m97969F().getPuid());
        this.f68856n.add(noteGroup2);
        if (ServiceAppConfig.getCurConfig().getNoNoteAttention() == 0) {
            NoteGroup noteGroup3 = new NoteGroup(1, resources.getString(C8207R.string.pcenter_notes_all_all));
            noteGroup3.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68856n.add(noteGroup3);
        }
        if (AccountManager.m97946E().m97969F().getUnitConfigInfo() != null && AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate() != 1 && C39327a.f142998D) {
            NoteGroup noteGroup4 = new NoteGroup(12, resources.getString(C8207R.string.pcenter_notes_recommend));
            noteGroup4.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68856n.add(noteGroup4);
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (!TextUtils.equals(fid, DialogC18987i0.f69519q) && !TextUtils.equals(fid, DialogC18987i0.f69520r) && !TextUtils.equals(fid, DialogC18987i0.f69521s) && ServiceAppConfig.getCurConfig().getNoNoteUnit() == 0) {
            NoteGroup noteGroup5 = new NoteGroup(13, resources.getString(C8207R.string.pcenter_notes_same_unit));
            noteGroup5.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68856n.add(noteGroup5);
        }
        if (C39327a.f142997C) {
            NoteGroup noteGroup6 = new NoteGroup(10, resources.getString(C8207R.string.pcenter_notes_all));
            noteGroup6.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f68856n.add(noteGroup6);
        }
    }

    /* renamed from: o */
    public void m74425o() {
        m74424n();
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
            List<PersonGroup> listM98747O = C24207u.m98747O();
            C24207u.m98746M(getContext()).m98831r0(new C18868a());
            m74419g(listM98747O);
        }
        InterfaceC18877j interfaceC18877j = this.f68850h;
        if (interfaceC18877j != null) {
            interfaceC18877j.mo67959e5(this.f68856n);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        Button button = this.f68851i;
        if (v11 == button) {
            if (button == this.f68845c) {
                if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 1) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m74430t();
            }
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f68860r) {
            InterfaceC17382p interfaceC17382p = this.f68854l;
            if (interfaceC17382p != null) {
                interfaceC17382p.onFinish();
            }
        } else {
            TextView textView = this.f68848f;
            if (v11 == textView) {
                boolean z11 = this.f68853k;
                this.f68853k = !z11;
                if (!z11) {
                    textView.setText(C8207R.string.downloadres_unSelectAll);
                } else {
                    textView.setText(C8207R.string.downloadres_selectAll);
                }
                InterfaceC17382p interfaceC17382p2 = this.f68854l;
                if (interfaceC17382p2 != null) {
                    interfaceC17382p2.mo67680I2(this.f68853k);
                }
            } else {
                EventBus.getDefault().post(new C32619q(this.f68855m, v11.getId(), this.f68849g));
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p */
    public final void m74426p() {
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
            List<PersonGroup> listM98747O = C24207u.m98747O();
            if (listM98747O != null && !listM98747O.isEmpty()) {
                m74418f(listM98747O);
            } else {
                C24207u.m98746M(getContext()).m98833s0(null);
            }
        }
        this.f68844b.getLayoutParams().width = (int) C6514d.m23592a(getContext(), 178.0f);
    }

    /* renamed from: s */
    public void m74429s(int itemType, String groupId, String name) throws NumberFormatException {
        int i11;
        if (!C26117w.m106867s(groupId)) {
            itemType = 3;
        }
        if (this.f68858p == null) {
            this.f68858p = new DialogC18987i0(getContext(), C8207R.style.StudyTheme_Light_Dialog);
        }
        this.f68858p.m74760m(this.f68856n);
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
                setSelFriendGroup(noteGroup);
                return;
            }
        }
        NoteGroup noteGroupM74756i = this.f68858p.m74756i(itemType, groupId);
        if (noteGroupM74756i != null) {
            setSelFriendGroup(noteGroupM74756i);
            return;
        }
        NoteGroup noteGroupM74756i2 = this.f68858p.m74756i(itemType, null);
        if (noteGroupM74756i2 != null) {
            setSelFriendGroup(noteGroupM74756i2);
            return;
        }
        NoteGroup noteGroup2 = new NoteGroup(itemType, name);
        noteGroup2.setGroupId(groupId);
        setSelFriendGroup(noteGroup2);
    }

    public void setFriendBtnText(String text) {
        this.f68845c.setText(text);
        setFriendBtnDrawable(this.f68857o);
    }

    /* renamed from: w */
    public void m74432w(PopupWindow popupWindow, View anchor) {
        popupWindow.showAsDropDown(anchor, (int) (-C6514d.m23592a(getContext(), 25.0f)), 0);
    }

    public NoteListTitleBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68853k = false;
        this.f68855m = 0;
        this.f68856n = new ArrayList();
        this.f68857o = 0;
        mo74163l();
    }
}
