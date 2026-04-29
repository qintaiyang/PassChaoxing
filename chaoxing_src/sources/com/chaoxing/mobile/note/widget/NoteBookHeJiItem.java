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
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.ShareNoteBook;
import com.chaoxing.mobile.note.dao.C17342n;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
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
public class NoteBookHeJiItem extends LinearLayout {

    /* renamed from: a */
    public TextView f68606a;

    /* renamed from: b */
    public NoteBook f68607b;

    /* renamed from: c */
    public TextView f68608c;

    /* renamed from: d */
    public TextView f68609d;

    /* renamed from: e */
    public TextView f68610e;

    /* renamed from: f */
    public TextView f68611f;

    /* renamed from: g */
    public TextView f68612g;

    /* renamed from: h */
    public TextView f68613h;

    /* renamed from: i */
    public ImageView f68614i;

    /* renamed from: j */
    public View f68615j;

    /* renamed from: k */
    public View f68616k;

    /* renamed from: l */
    public RoundedImageView f68617l;

    /* renamed from: m */
    public TextView f68618m;

    /* renamed from: n */
    public View f68619n;

    /* renamed from: o */
    public View f68620o;

    /* renamed from: p */
    public CheckBox f68621p;

    /* renamed from: q */
    public View f68622q;

    /* renamed from: r */
    public Context f68623r;

    /* renamed from: s */
    public C24207u f68624s;

    /* renamed from: t */
    public List<Group> f68625t;

    /* renamed from: u */
    public ImageView f68626u;

    /* renamed from: v */
    public C18578y0.a f68627v;

    /* renamed from: w */
    public TextView f68628w;

    /* renamed from: x */
    public RelativeLayout f68629x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$a */
    public class ViewOnClickListenerC18816a implements View.OnClickListener {
        public ViewOnClickListenerC18816a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69669k2(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$b */
    public class ViewOnClickListenerC18817b implements View.OnClickListener {
        public ViewOnClickListenerC18817b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69675s3(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$c */
    public class ViewOnClickListenerC18818c implements View.OnClickListener {
        public ViewOnClickListenerC18818c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69673p3(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$d */
    public class ViewOnClickListenerC18819d implements View.OnClickListener {
        public ViewOnClickListenerC18819d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69650S2(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$e */
    public class ViewOnClickListenerC18820e implements View.OnClickListener {
        public ViewOnClickListenerC18820e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69639G3(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.NoteBookHeJiItem$f */
    public class ViewOnClickListenerC18821f implements View.OnClickListener {
        public ViewOnClickListenerC18821f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteBookHeJiItem.this.f68627v != null) {
                NoteBookHeJiItem.this.f68627v.mo69642J(NoteBookHeJiItem.this.f68607b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public NoteBookHeJiItem(Context context) {
        this(context, null);
    }

    /* renamed from: d */
    public void m74286d() {
        setOrientation(1);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_notebook_heji, this);
        this.f68615j = findViewById(C8207R.id.itemContainer);
        this.f68616k = findViewById(C8207R.id.viewFront);
        this.f68617l = (RoundedImageView) findViewById(C8207R.id.ivIcon);
        this.f68618m = (TextView) findViewById(C8207R.id.tvIntroduction);
        this.f68606a = (TextView) findViewById(C8207R.id.tvName);
        this.f68608c = (TextView) findViewById(C8207R.id.tvMove);
        this.f68609d = (TextView) findViewById(C8207R.id.tvStick);
        this.f68610e = (TextView) findViewById(C8207R.id.tvEdit);
        this.f68628w = (TextView) findViewById(C8207R.id.tvReBack);
        this.f68611f = (TextView) findViewById(C8207R.id.tvTag);
        this.f68613h = (TextView) findViewById(C8207R.id.tv_num_count);
        this.f68614i = (ImageView) findViewById(C8207R.id.icon_next);
        this.f68612g = (TextView) findViewById(C8207R.id.tvDelete);
        this.f68619n = findViewById(C8207R.id.line1);
        this.f68620o = findViewById(C8207R.id.line2);
        this.f68621p = (CheckBox) findViewById(C8207R.id.cb_selected);
        this.f68629x = (RelativeLayout) findViewById(C8207R.id.rlCheckContainer);
        this.f68622q = findViewById(C8207R.id.vCheckArea);
        this.f68626u = (ImageView) findViewById(C8207R.id.iv_sort);
        this.f68619n.setVisibility(0);
        this.f68620o.setVisibility(8);
    }

    public void setNoteBook(NoteBook noteBook) {
        Context context;
        int i11;
        this.f68607b = noteBook;
        C22796u.m91479f(this.f68606a, noteBook.getName());
        if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f68613h.setText(noteBook.getNumCount() + "");
        } else {
            this.f68613h.setText(noteBook.getNote_count() + "");
        }
        this.f68611f.setVisibility(noteBook.getTop() == 1 ? 0 : 8);
        TextView textView = this.f68609d;
        if (noteBook.getTop() == 1) {
            context = this.f68623r;
            i11 = C8207R.string.grouplist_Unpin;
        } else {
            context = this.f68623r;
            i11 = C8207R.string.grouplist_Top;
        }
        textView.setText(context.getString(i11));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68609d.getLayoutParams();
        if (noteBook.getTop() == 1) {
            marginLayoutParams.width = (int) C6514d.m23592a(this.f68623r, 86.0f);
            this.f68606a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 34.0f), 0);
        } else {
            marginLayoutParams.width = (int) C6514d.m23592a(this.f68623r, 56.0f);
            this.f68606a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 2.0f), 0);
        }
        this.f68616k.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        int i12 = C25727R.drawable.ic_folder_private;
        String string = this.f68623r.getString(C8207R.string.note_private);
        if (noteBook.getOpenedState() == 1) {
            i12 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f68623r.getString(C8207R.string.note_SharewithFriends);
        } else {
            String[] strArrSplit = null;
            if (noteBook.getOpenedState() == 2) {
                i12 = C25727R.drawable.ic_cloud_share_folder;
                string = this.f68623r.getString(C8207R.string.note_SharewithsomeFriends);
                String introduce = noteBook.getIntroduce();
                if (TextUtils.isEmpty(introduce)) {
                    String friendsGroupIds = noteBook.getFriendsGroupIds();
                    m74285c(noteBook.getGroupInfos());
                    if (friendsGroupIds != null && !TextUtils.isEmpty(friendsGroupIds)) {
                        strArrSplit = friendsGroupIds.split(",");
                    }
                    String strM98801S = this.f68624s.m98801S(strArrSplit, this.f68625t);
                    if (!TextUtils.isEmpty(strM98801S)) {
                        string = this.f68623r.getString(C8207R.string.note_Share_to) + strM98801S;
                    }
                } else {
                    string = this.f68623r.getString(C8207R.string.note_Share_to) + introduce;
                }
            } else if (noteBook.getOpenedState() == 3) {
                i12 = C25727R.drawable.ic_cloud_share_folder;
                string = this.f68623r.getString(C8207R.string.note_SharewithPublic);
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
        }
        if (noteBook.isShowIcon()) {
            this.f68617l.setVisibility(0);
            if (noteBook.getCategory() != 5) {
                this.f68617l.setImageResource(i12);
            } else {
                if (TextUtils.isEmpty(noteBook.getAuthorName()) && !TextUtils.isEmpty(noteBook.getTag())) {
                    try {
                        noteBook.setAuthorName(new JSONObject(noteBook.getTag()).optString(C17342n.f61919C, ""));
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
                if (!TextUtils.isEmpty(noteBook.getAuthorName())) {
                    string = noteBook.getAuthorName();
                } else if (TextUtils.equals(noteBook.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    string = AccountManager.m97946E().m97969F().getName();
                }
                if (TextUtils.isEmpty(noteBook.getLogo())) {
                    this.f68617l.setImageResource(C8207R.drawable.icon_note_heji_default_logo);
                } else {
                    C26119y.m106942q(this.f68623r, noteBook.getLogo(), this.f68617l, C8207R.drawable.icon_note_heji_default_logo);
                }
            }
        } else {
            this.f68617l.setVisibility(8);
        }
        if (TextUtils.isEmpty(string) || TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3")) {
            this.f68618m.setVisibility(8);
        } else {
            this.f68618m.setText(string);
            this.f68618m.setVisibility(0);
        }
        m74288f();
    }

    public NoteBookHeJiItem(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68625t = new ArrayList();
        this.f68623r = context;
        this.f68624s = C24207u.m98746M(context);
        m74286d();
    }

    /* renamed from: c */
    public void m74285c(String groupNames) {
        this.f68625t.clear();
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
                        this.f68625t.add(group);
                    }
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public void m74287e() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68615j.getLayoutParams();
        this.f68609d.setVisibility(8);
        this.f68610e.setVisibility(8);
        this.f68612g.setVisibility(8);
        this.f68608c.setVisibility(8);
        this.f68628w.setVisibility(8);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), 0)) - 1.0f);
        this.f68615j.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: f */
    public final void m74288f() {
        this.f68609d.setOnClickListener(new ViewOnClickListenerC18816a());
        this.f68610e.setOnClickListener(new ViewOnClickListenerC18817b());
        this.f68612g.setOnClickListener(new ViewOnClickListenerC18818c());
        this.f68608c.setOnClickListener(new ViewOnClickListenerC18819d());
        this.f68628w.setOnClickListener(new ViewOnClickListenerC18820e());
        this.f68629x.setOnClickListener(new ViewOnClickListenerC18821f());
    }

    /* renamed from: g */
    public void m74289g() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68615j.getLayoutParams();
        this.f68609d.setVisibility(8);
        this.f68610e.setVisibility(8);
        this.f68612g.setVisibility(0);
        this.f68608c.setVisibility(8);
        this.f68628w.setVisibility(0);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), 112)) - 1.0f);
        this.f68615j.setLayoutParams(marginLayoutParams);
        this.f68619n.setVisibility(8);
        this.f68620o.setVisibility(0);
    }

    public NoteBook getNoteBook() {
        return this.f68607b;
    }

    /* renamed from: h */
    public void m74290h(boolean show) {
        this.f68613h.setVisibility(show ? 0 : 8);
        this.f68614i.setVisibility(show ? 0 : 8);
    }

    /* renamed from: i */
    public void m74291i(boolean show) {
        this.f68626u.setVisibility(show ? 0 : 8);
    }

    public void setDeleteItemListener(C18578y0.a deleteItemListener) {
        this.f68627v = deleteItemListener;
    }

    public void setShowEditAndDelete(boolean show) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f68615j.getLayoutParams();
        this.f68609d.setVisibility(8);
        int i11 = 0;
        if (show) {
            this.f68610e.setVisibility(0);
            this.f68612g.setVisibility(0);
            this.f68608c.setVisibility(0);
            i11 = DateTimeConstants.HOURS_PER_WEEK;
        } else {
            this.f68610e.setVisibility(8);
            this.f68612g.setVisibility(8);
            this.f68608c.setVisibility(8);
        }
        this.f68628w.setVisibility(8);
        marginLayoutParams.rightMargin = (int) ((-C6514d.m23592a(getContext(), i11)) - 1.0f);
        this.f68615j.setLayoutParams(marginLayoutParams);
    }

    public void setNoteBook(ShareNoteBook noteBook) {
        C22796u.m91479f(this.f68606a, noteBook.getName());
        this.f68613h.setVisibility(8);
        this.f68611f.setVisibility(noteBook.getFtop() == 1 ? 0 : 8);
        if (noteBook.getFtop() == 1) {
            this.f68606a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 34.0f), 0);
        } else {
            this.f68606a.setPadding(0, 0, (int) C6514d.m23592a(getContext(), 2.0f), 0);
        }
        this.f68616k.setBackgroundResource(C25727R.drawable.selector_list_note_item);
        this.f68617l.setVisibility(0);
        int i11 = C25727R.drawable.ic_folder_private;
        if (noteBook.getOpenedState() == 1 || noteBook.getOpenedState() == 2 || noteBook.getOpenedState() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
        }
        this.f68617l.setImageResource(i11);
        this.f68618m.setVisibility(8);
    }
}
