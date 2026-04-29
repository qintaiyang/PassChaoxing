package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.ShareNoteBook;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.viewmodel.NoteListViewModel;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteBookItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68636a;

    /* renamed from: b */
    public NoteBook f68637b;

    /* renamed from: c */
    public TextView f68638c;

    /* renamed from: d */
    public TextView f68639d;

    /* renamed from: e */
    public TextView f68640e;

    /* renamed from: f */
    public TextView f68641f;

    /* renamed from: g */
    public TextView f68642g;

    /* renamed from: h */
    public TextView f68643h;

    /* renamed from: i */
    public ImageView f68644i;

    /* renamed from: j */
    public View f68645j;

    /* renamed from: k */
    public View f68646k;

    /* renamed from: l */
    public ImageView f68647l;

    /* renamed from: m */
    public TextView f68648m;

    /* renamed from: n */
    public View f68649n;

    /* renamed from: o */
    public View f68650o;

    /* renamed from: p */
    public CheckBox f68651p;

    /* renamed from: q */
    public View f68652q;

    /* renamed from: r */
    public Context f68653r;

    /* renamed from: s */
    public C24207u f68654s;

    /* renamed from: t */
    public List<Group> f68655t;

    /* renamed from: u */
    public ImageView f68656u;

    /* renamed from: v */
    public C18578y0.a f68657v;

    /* renamed from: w */
    public TextView f68658w;

    /* renamed from: x */
    public RelativeLayout f68659x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$a */
    public class ViewOnClickListenerC18822a implements View.OnClickListener {
        public ViewOnClickListenerC18822a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69669k2(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$b */
    public class ViewOnClickListenerC18823b implements View.OnClickListener {
        public ViewOnClickListenerC18823b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69675s3(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$c */
    public class ViewOnClickListenerC18824c implements View.OnClickListener {
        public ViewOnClickListenerC18824c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69673p3(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$d */
    public class ViewOnClickListenerC18825d implements View.OnClickListener {
        public ViewOnClickListenerC18825d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69650S2(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$e */
    public class ViewOnClickListenerC18826e implements View.OnClickListener {
        public ViewOnClickListenerC18826e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69639G3(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookItem$f */
    public class ViewOnClickListenerC18827f implements View.OnClickListener {
        public ViewOnClickListenerC18827f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookItem.this.f68657v != null) {
                NoteBookItem.this.f68657v.mo69642J(NoteBookItem.this.f68637b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NoteBookItem(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public void mo74213e() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_notebook, this);
        this.f68645j = findViewById(C8207R.id.itemContainer);
        this.f68646k = findViewById(C8207R.id.viewFront);
        this.f68647l = (ImageView) findViewById(C8207R.id.ivIcon);
        this.f68648m = (TextView) findViewById(C8207R.id.tvIntroduction);
        this.f68636a = (TextView) findViewById(C8207R.id.tvName);
        this.f68638c = (TextView) findViewById(C8207R.id.tvMove);
        this.f68639d = (TextView) findViewById(C8207R.id.tvStick);
        this.f68640e = (TextView) findViewById(C8207R.id.tvEdit);
        this.f68658w = (TextView) findViewById(C8207R.id.tvReBack);
        this.f68641f = (TextView) findViewById(C8207R.id.tvTag);
        this.f68643h = (TextView) findViewById(C8207R.id.tv_num_count);
        this.f68644i = (ImageView) findViewById(C8207R.id.icon_next);
        this.f68642g = (TextView) findViewById(C8207R.id.tvDelete);
        this.f68649n = findViewById(C8207R.id.line1);
        this.f68650o = findViewById(C8207R.id.line2);
        this.f68651p = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68659x = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
        this.f68652q = findViewById(C8207R.id.vCheckArea);
        this.f68656u = (ImageView) findViewById(C8207R.id.iv_sort);
        this.f68649n.setVisibility(0);
        this.f68650o.setVisibility(8);
    }

    public void setNoteBook(NoteBook noteBook) {
        Context context;
        int i11;
        this.f68637b = noteBook;
        C22796u.m91479f(this.f68636a, noteBook.getName());
        this.f68643h.setText(noteBook.getNumCount() + "");
        this.f68641f.setVisibility(noteBook.getTop() == 1 ? 0 : 8);
        TextView textView = this.f68639d;
        if (noteBook.getTop() == 1) {
            context = this.f68653r;
            i11 = C8207R.string.grouplist_Unpin;
        } else {
            context = this.f68653r;
            i11 = C8207R.string.grouplist_Top;
        }
        textView.setText(context.getString(i11));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68639d.getLayoutParams();
        if (noteBook.getTop() == 1) {
            marginLayoutParams.width = (int) C6514d.m23592a(this.f68653r, 86.0f);
            this.f68636a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 34.0f), 0);
        } else {
            marginLayoutParams.width = (int) C6514d.m23592a(this.f68653r, 56.0f);
            this.f68636a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 2.0f), 0);
        }
        this.f68646k.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        int i12 = C25727R.drawable.ic_folder_private;
        String string = this.f68653r.getString(C8207R.string.note_private);
        if (noteBook.getOpenedState() == 1) {
            i12 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f68653r.getString(C8207R.string.note_SharewithFriends);
        } else {
            String[] strArrSplit = null;
            if (noteBook.getOpenedState() == 2) {
                i12 = C25727R.drawable.ic_cloud_share_folder;
                string = this.f68653r.getString(C8207R.string.note_SharewithsomeFriends);
                String introduce = noteBook.getIntroduce();
                if (TextUtils.isEmpty(introduce)) {
                    String friendsGroupIds = noteBook.getFriendsGroupIds();
                    m74295d(noteBook.getGroupInfos());
                    if (friendsGroupIds != null && !TextUtils.isEmpty(friendsGroupIds)) {
                        strArrSplit = friendsGroupIds.split(",");
                    }
                    String strM98801S = this.f68654s.m98801S(strArrSplit, this.f68655t);
                    if (!TextUtils.isEmpty(strM98801S)) {
                        string = this.f68653r.getString(C8207R.string.note_Share_to) + strM98801S;
                    }
                } else {
                    string = this.f68653r.getString(C8207R.string.note_Share_to) + introduce;
                }
            } else if (noteBook.getOpenedState() == 3) {
                i12 = C25727R.drawable.ic_cloud_share_folder;
                string = this.f68653r.getString(C8207R.string.note_SharewithPublic);
            } else if (noteBook.getOpenedState() < 0) {
                string = null;
            }
        }
        if (TextUtils.equals(noteBook.getCid(), "-2")) {
            i12 = C8207R.drawable.ic_folder_draft;
        } else if (TextUtils.equals(noteBook.getCid(), "-3")) {
            i12 = C8207R.drawable.icon_recycle_note;
        } else if (TextUtils.equals(noteBook.getCid(), "-4")) {
            i12 = C8207R.drawable.icon_cooperate_note;
        } else if (TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y)) {
            i12 = C8207R.drawable.icon_subject_note;
        }
        if (noteBook.isShowIcon()) {
            this.f68647l.setVisibility(0);
            if (noteBook.getCategory() != 5) {
                this.f68647l.setImageResource(i12);
            } else {
                C26119y.m106942q(this.f68653r, noteBook.getLogo(), this.f68647l, C8207R.drawable.icon_note_heji_default_logo);
            }
        } else {
            this.f68647l.setVisibility(8);
        }
        if (TextUtils.isEmpty(string) || (!(TextUtils.isEmpty(noteBook.getCreaterPuid()) || TextUtils.equals(AccountManager.m97946E().m97969F().getPuid(), noteBook.getCreaterPuid())) || TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4") || TextUtils.equals(noteBook.getCid(), NoteListViewModel.f67886y) || noteBook.getCategory() == 5)) {
            this.f68648m.setVisibility(8);
        } else {
            this.f68648m.setText(string);
            this.f68648m.setVisibility(0);
        }
        m74297g();
    }

    public NoteBookItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68655t = new ArrayList();
        this.f68653r = context;
        this.f68654s = C24207u.m98746M(context);
        mo74213e();
    }

    /* renamed from: c */
    public void m74294c() {
        this.f68645j.setBackgroundResource(C16970h.m65785g(this.f68653r, C8207R.drawable.background));
        this.f68646k.setBackgroundResource(C16970h.m65785g(this.f68653r, C25727R.drawable.selector_list_item));
        this.f68643h.setTextColor(C16970h.m65782d(this.f68653r, C8207R.color.CommentTextColor2));
        this.f68636a.setTextColor(C16970h.m65782d(this.f68653r, C8207R.color.CommentTextColor));
        this.f68648m.setTextColor(C16970h.m65782d(this.f68653r, C8207R.color.CommentTextColor2));
    }

    /* renamed from: d */
    public void m74295d(String groupNames) {
        this.f68655t.clear();
        if (TextUtils.isEmpty(groupNames)) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(groupNames).optJSONArray("circleGroup");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                    if (jSONObject != null) {
                        Group group = new Group();
                        String strOptString = jSONObject.optString("groupId");
                        String strOptString2 = jSONObject.optString(C14164z.f48667f);
                        group.setId(strOptString);
                        group.setName(strOptString2);
                        this.f68655t.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m74296f() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68645j.getLayoutParams();
        this.f68639d.setVisibility(8);
        this.f68640e.setVisibility(8);
        this.f68642g.setVisibility(8);
        this.f68638c.setVisibility(8);
        this.f68658w.setVisibility(8);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), 0)) - 1.0f);
        this.f68645j.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: g */
    public final void m74297g() {
        this.f68639d.setOnClickListener(new ViewOnClickListenerC18822a());
        this.f68640e.setOnClickListener(new ViewOnClickListenerC18823b());
        this.f68642g.setOnClickListener(new ViewOnClickListenerC18824c());
        this.f68638c.setOnClickListener(new ViewOnClickListenerC18825d());
        this.f68658w.setOnClickListener(new ViewOnClickListenerC18826e());
        this.f68659x.setOnClickListener(new ViewOnClickListenerC18827f());
    }

    public NoteBook getNoteBook() {
        return this.f68637b;
    }

    /* renamed from: h */
    public void m74298h() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68645j.getLayoutParams();
        this.f68639d.setVisibility(8);
        this.f68640e.setVisibility(8);
        this.f68642g.setVisibility(0);
        this.f68638c.setVisibility(8);
        this.f68658w.setVisibility(0);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), 112)) - 1.0f);
        this.f68645j.setLayoutParams(marginLayoutParams);
        this.f68649n.setVisibility(8);
        this.f68650o.setVisibility(0);
    }

    /* renamed from: i */
    public void m74299i() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68645j.getLayoutParams();
        int i11 = 0;
        if (getContext() instanceof InterfaceC10884f) {
            this.f68639d.setVisibility(8);
        } else {
            int i12 = this.f68637b.getTop() == 1 ? 86 : 56;
            this.f68639d.setVisibility(0);
            i11 = i12;
        }
        this.f68640e.setVisibility(8);
        this.f68642g.setVisibility(8);
        this.f68638c.setVisibility(8);
        this.f68658w.setVisibility(8);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), i11)) - 1.0f);
        this.f68645j.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: j */
    public void m74300j(boolean show) {
        this.f68643h.setVisibility(show ? 0 : 8);
        this.f68644i.setVisibility(show ? 0 : 8);
    }

    /* renamed from: k */
    public void m74301k(boolean show) {
        this.f68656u.setVisibility(show ? 0 : 8);
    }

    public void setDeleteItemListener(C18578y0.a deleteItemListener) {
        this.f68657v = deleteItemListener;
    }

    public void setShowEditAndDelete(boolean show) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68645j.getLayoutParams();
        if (getContext() instanceof InterfaceC10884f) {
            this.f68639d.setVisibility(8);
            i11 = 0;
        } else {
            i11 = this.f68637b.getTop() == 1 ? 86 : 56;
            this.f68639d.setVisibility(0);
        }
        if (show) {
            this.f68640e.setVisibility(0);
            this.f68642g.setVisibility(0);
            this.f68638c.setVisibility(0);
            i11 += DateTimeConstants.HOURS_PER_WEEK;
        } else {
            this.f68640e.setVisibility(8);
            this.f68642g.setVisibility(8);
            this.f68638c.setVisibility(8);
        }
        this.f68658w.setVisibility(8);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), i11)) - 1.0f);
        this.f68645j.setLayoutParams(marginLayoutParams);
    }

    public void setNoteBook(ShareNoteBook noteBook) {
        C22796u.m91479f(this.f68636a, noteBook.getName());
        this.f68643h.setVisibility(8);
        this.f68641f.setVisibility(noteBook.getFtop() == 1 ? 0 : 8);
        if (noteBook.getFtop() == 1) {
            this.f68636a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 34.0f), 0);
        } else {
            this.f68636a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 2.0f), 0);
        }
        this.f68646k.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        this.f68647l.setVisibility(0);
        int i11 = C25727R.drawable.ic_folder_private;
        if (noteBook.getOpenedState() == 1 || noteBook.getOpenedState() == 2 || noteBook.getOpenedState() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
        }
        this.f68647l.setImageResource(i11);
        this.f68648m.setVisibility(8);
    }
}
