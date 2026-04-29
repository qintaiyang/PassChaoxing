package com.chaoxing.mobile.note.widget;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.i0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC18987i0 extends Dialog implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: q */
    public static String f69519q = "9136";

    /* renamed from: r */
    public static String f69520r = "22166";

    /* renamed from: s */
    public static String f69521s = "0";

    /* renamed from: a */
    public Handler f69522a;

    /* renamed from: b */
    public List<NoteGroup> f69523b;

    /* renamed from: c */
    public int f69524c;

    /* renamed from: d */
    public String f69525d;

    /* renamed from: e */
    public e f69526e;

    /* renamed from: f */
    public Context f69527f;

    /* renamed from: g */
    public GridView f69528g;

    /* renamed from: h */
    public TextView f69529h;

    /* renamed from: i */
    public View f69530i;

    /* renamed from: j */
    public View f69531j;

    /* renamed from: k */
    public View f69532k;

    /* renamed from: l */
    public RadioGroup f69533l;

    /* renamed from: m */
    public RadioButton f69534m;

    /* renamed from: n */
    public RadioButton f69535n;

    /* renamed from: o */
    public RadioButton f69536o;

    /* renamed from: p */
    public int f69537p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.i0$a */
    public class a implements Comparator<NoteGroup> {
        public a() {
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
            if (!C26117w.m106867s(o12.getGroupId()) && !C26117w.m106867s(o22.getGroupId())) {
                if (o12.getId() == DialogC18987i0.this.f69524c && TextUtils.equals(o12.getGroupId(), DialogC18987i0.this.f69525d)) {
                    return -1;
                }
                if (o22.getId() == DialogC18987i0.this.f69524c && TextUtils.equals(o22.getGroupId(), DialogC18987i0.this.f69525d)) {
                    return 1;
                }
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.i0$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            DialogC18987i0.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.i0$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (DialogC18987i0.this.f69526e != null) {
                DialogC18987i0.this.f69526e.mo74435b();
            }
            DialogC18987i0.this.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.i0$d */
    public class d extends BaseAdapter {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.i0$d$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ NoteGroup f69542a;

            public a(final NoteGroup val$friendGroup) {
                this.f69542a = val$friendGroup;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (DialogC18987i0.this.f69526e != null) {
                    DialogC18987i0.this.f69526e.mo74434a(this.f69542a);
                }
                DialogC18987i0.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.widget.i0$d$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (DialogC18987i0.this.f69526e != null) {
                    DialogC18987i0.this.f69526e.mo74436c();
                }
                DialogC18987i0.this.dismiss();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public d() {
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        public /* synthetic */ d(DialogC18987i0 dialogC18987i0, a aVar) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return DialogC18987i0.this.f69523b.size() + 1;
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            if (position >= DialogC18987i0.this.f69523b.size()) {
                return null;
            }
            return DialogC18987i0.this.f69523b.get(position);
        }

        @Override // android.widget.Adapter
        public View getView(final int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(parent.getContext()).inflate(C8207R.layout.popupwindow_item_dynamic, (ViewGroup) null);
            }
            TextView textView = (TextView) convertView.findViewById(C8207R.id.tv_item);
            View viewFindViewById = convertView.findViewById(C8207R.id.ll_container);
            textView.setTextColor(C16970h.m65782d(DialogC18987i0.this.f69527f, C8207R.color.CommentTextColor));
            if (position >= DialogC18987i0.this.f69523b.size()) {
                textView.setText(DialogC18987i0.this.f69527f.getString(C8207R.string.pcenter_message_my_Persongroup));
                textView.setTextColor(DialogC18987i0.this.f69527f.getResources().getColor(C8207R.color.blue_0099ff));
                viewFindViewById.setBackgroundResource(C8207R.drawable.dynamic_title_item_blue_bg);
                viewFindViewById.setOnClickListener(new b());
                return convertView;
            }
            NoteGroup noteGroup = (NoteGroup) DialogC18987i0.this.f69523b.get(position);
            textView.setText(noteGroup.getName());
            viewFindViewById.setBackgroundResource(C8207R.drawable.dynamic_title_item_gray_bg);
            viewFindViewById.setOnClickListener(new a(noteGroup));
            if (noteGroup.getId() == DialogC18987i0.this.f69524c && DialogC18987i0.this.m74755h(noteGroup.getGroupId(), DialogC18987i0.this.f69525d)) {
                textView.setTextColor(DialogC18987i0.this.f69527f.getResources().getColor(C8207R.color.blue_0099ff));
                return convertView;
            }
            textView.setTextColor(DialogC18987i0.this.f69527f.getResources().getColor(C8207R.color.color_333333));
            return convertView;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.i0$e */
    public interface e {
        /* renamed from: a */
        void mo74434a(NoteGroup noteGroup);

        /* renamed from: b */
        void mo74435b();

        /* renamed from: c */
        void mo74436c();

        /* renamed from: d */
        void mo74437d(int type);
    }

    public DialogC18987i0(Context context) {
        super(context);
        this.f69537p = 21;
        this.f69527f = context;
    }

    /* renamed from: g */
    public void m74754g() {
        this.f69528g.setBackgroundResource(C16970h.m65785g(this.f69527f, C8207R.color.background));
    }

    /* renamed from: i */
    public NoteGroup m74756i(int type, String groupId) {
        for (NoteGroup noteGroup : this.f69523b) {
            if (noteGroup.getId() == type && m74755h(noteGroup.getGroupId(), groupId)) {
                return noteGroup;
            }
        }
        if (this.f69523b.isEmpty()) {
            return null;
        }
        return this.f69523b.get(0);
    }

    /* renamed from: j */
    public final void m74757j() {
        this.f69523b = new ArrayList();
        Resources resources = this.f69527f.getResources();
        if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 1) {
            NoteGroup noteGroup = new NoteGroup(21, resources.getString(C8207R.string.pcenter_notes_all_me));
            noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f69523b.add(noteGroup);
            return;
        }
        NoteGroup noteGroup2 = new NoteGroup(21, resources.getString(C8207R.string.pcenter_notes_all_me));
        noteGroup2.setPuid(AccountManager.m97946E().m97969F().getPuid());
        this.f69523b.add(noteGroup2);
        if (ServiceAppConfig.getCurConfig().getNoNoteAttention() == 0) {
            NoteGroup noteGroup3 = new NoteGroup(1, resources.getString(C8207R.string.pcenter_notes_all_all));
            noteGroup3.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f69523b.add(noteGroup3);
        }
        if (AccountManager.m97946E().m97969F().getUnitConfigInfo() != null && AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate() != 1 && C39327a.f142998D) {
            NoteGroup noteGroup4 = new NoteGroup(12, resources.getString(C8207R.string.pcenter_notes_recommend));
            noteGroup4.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f69523b.add(noteGroup4);
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (!TextUtils.equals(fid, f69519q) && !TextUtils.equals(fid, f69520r) && !TextUtils.equals(fid, f69521s) && ServiceAppConfig.getCurConfig().getNoNoteUnit() == 0) {
            NoteGroup noteGroup5 = new NoteGroup(13, resources.getString(C8207R.string.pcenter_notes_same_unit));
            noteGroup5.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f69523b.add(noteGroup5);
        }
        if (C39327a.f142997C) {
            NoteGroup noteGroup6 = new NoteGroup(10, resources.getString(C8207R.string.pcenter_notes_all));
            noteGroup6.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f69523b.add(noteGroup6);
        }
    }

    /* renamed from: k */
    public void m74758k() {
        GridView gridView = this.f69528g;
        if (gridView == null || gridView.getAdapter() == null) {
            return;
        }
        ((d) this.f69528g.getAdapter()).notifyDataSetChanged();
    }

    /* renamed from: l */
    public void m74759l(int checkedType) {
        this.f69537p = checkedType;
    }

    /* renamed from: n */
    public void m74761n(List<NoteGroup> listGroup) {
        List<NoteGroup> list = this.f69523b;
        if (list != null) {
            list.clear();
        } else {
            this.f69523b = new ArrayList();
        }
        if (listGroup != null && !listGroup.isEmpty()) {
            for (NoteGroup noteGroup : listGroup) {
                if (noteGroup.getId() != 21) {
                    this.f69523b.add(noteGroup);
                }
            }
        }
        m74765r();
    }

    /* renamed from: o */
    public void m74762o(e listener) {
        this.f69526e = listener;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int checkedId) {
        int i11 = checkedId == C8207R.id.rbtnMy ? 21 : 1;
        e eVar = this.f69526e;
        if (eVar != null) {
            eVar.mo74437d(i11);
        }
        dismiss();
    }

    /* renamed from: p */
    public void m74763p(String selGroupId) {
        this.f69525d = selGroupId;
    }

    /* renamed from: q */
    public void m74764q(int selectId) {
        this.f69524c = selectId;
    }

    /* renamed from: r */
    public final void m74765r() {
        Collections.sort(this.f69523b, new a());
    }

    /* renamed from: h */
    public final boolean m74755h(String str1, String str2) {
        if (TextUtils.isEmpty(str1) && TextUtils.isEmpty(str2)) {
            return true;
        }
        return TextUtils.equals(str1, str2);
    }

    /* renamed from: m */
    public void m74760m(List<NoteGroup> listGroup) {
        m74757j();
        this.f69523b.addAll(listGroup);
        m74765r();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.dialog_note_group);
        findViewById(C8207R.id.rlcontainer).setOnClickListener(new b());
        this.f69529h = (TextView) findViewById(C8207R.id.btnRight);
        this.f69528g = (GridView) findViewById(C8207R.id.gridView);
        this.f69534m = (RadioButton) findViewById(C8207R.id.rbtnFriend);
        this.f69535n = (RadioButton) findViewById(C8207R.id.rbtnGroups);
        this.f69536o = (RadioButton) findViewById(C8207R.id.rbtnMy);
        this.f69533l = (RadioGroup) findViewById(C8207R.id.rgContainer);
        this.f69531j = findViewById(C8207R.id.line1);
        this.f69532k = findViewById(C8207R.id.line2);
        a aVar = null;
        this.f69534m.setOnClickListener(null);
        this.f69535n.setOnClickListener(null);
        this.f69536o.setOnClickListener(null);
        this.f69535n.setVisibility(8);
        this.f69532k.setVisibility(8);
        if (this.f69537p == 21) {
            this.f69536o.setChecked(true);
            this.f69534m.setChecked(false);
        } else {
            this.f69536o.setChecked(false);
            this.f69534m.setChecked(true);
        }
        this.f69529h.setOnClickListener(new c());
        this.f69533l.setOnCheckedChangeListener(this);
        this.f69528g.setAdapter((ListAdapter) new d(this, aVar));
        m74754g();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        C8163b.m31314g(getWindow());
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getWindow(), -1, true);
        }
    }

    public DialogC18987i0(Context context, int themeResId) {
        super(context, themeResId);
        this.f69537p = 21;
        this.f69527f = context;
    }

    public DialogC18987i0(Context context, int themeResId, Handler handler) {
        super(context, themeResId);
        this.f69537p = 21;
        this.f69522a = handler;
        this.f69527f = context;
    }
}
