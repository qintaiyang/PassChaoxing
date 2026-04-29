package com.chaoxing.study.contacts.p267ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.p267ui.C24471f0;
import com.chaoxing.study.contacts.widget.ItemPersonMember;
import com.chaoxing.study.contacts.widget.SelSearchPersonView;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.regex.Pattern;
import p584ft.C33147g;
import p693js.C35189c;
import p740le.C37442g;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SelPersonActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: F */
    public static final String f92597F = "addGroupMember";

    /* renamed from: G */
    public static final int f92598G = 1;

    /* renamed from: H */
    public static final int f92599H = 2;

    /* renamed from: I */
    public static final int f92600I = 3;

    /* renamed from: J */
    public static final int f92601J = 4;

    /* renamed from: K */
    public static final int f92602K = 1;

    /* renamed from: L */
    public static final int f92603L = 2;

    /* renamed from: M */
    public static final int f92604M = 4;

    /* renamed from: N */
    public static final int f92605N = 8;

    /* renamed from: O */
    public static final int f92606O = 16;

    /* renamed from: P */
    public static final int f92607P = 32;

    /* renamed from: Q */
    public static final int f92608Q = 64;

    /* renamed from: R */
    public static final int f92609R = 24;

    /* renamed from: S */
    public static final int f92610S = 127;

    /* renamed from: T */
    public static final int f92611T = 128;

    /* renamed from: U */
    public static final int f92612U = 256;

    /* renamed from: V */
    public static final int f92613V = 512;

    /* renamed from: W */
    public static final String f92614W = "addGroupMember";

    /* renamed from: X */
    public static final int f92615X = 7;

    /* renamed from: A */
    public C24471f0 f92616A;

    /* renamed from: E */
    public SearchBar f92620E;

    /* renamed from: a */
    public Context f92621a;

    /* renamed from: b */
    public TextView f92622b;

    /* renamed from: c */
    public Button f92623c;

    /* renamed from: d */
    public Button f92624d;

    /* renamed from: e */
    public View f92625e;

    /* renamed from: f */
    public TextView f92626f;

    /* renamed from: g */
    public LinearLayout f92627g;

    /* renamed from: h */
    public TextView f92628h;

    /* renamed from: i */
    public ItemPersonMember f92629i;

    /* renamed from: j */
    public ItemPersonMember f92630j;

    /* renamed from: k */
    public ItemPersonMember f92631k;

    /* renamed from: l */
    public ItemPersonMember f92632l;

    /* renamed from: m */
    public ItemPersonMember f92633m;

    /* renamed from: n */
    public ItemPersonMember f92634n;

    /* renamed from: o */
    public ItemPersonMember f92635o;

    /* renamed from: p */
    public ItemPersonMember f92636p;

    /* renamed from: q */
    public ItemPersonMember f92637q;

    /* renamed from: r */
    public SelSearchPersonView f92638r;

    /* renamed from: s */
    public C24473g0 f92639s;

    /* renamed from: t */
    public View f92640t;

    /* renamed from: v */
    public SwipeListView f92642v;

    /* renamed from: w */
    public LinearLayout f92643w;

    /* renamed from: x */
    public EditText f92644x;

    /* renamed from: y */
    public EditText f92645y;

    /* renamed from: z */
    public ImageView f92646z;

    /* renamed from: u */
    public int f92641u = 0;

    /* renamed from: B */
    public SelPersonInfo f92617B = new SelPersonInfo();

    /* renamed from: C */
    public boolean f92618C = false;

    /* renamed from: D */
    public int f92619D = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SelPersonActivity$a */
    public class C24436a implements C24471f0.c {
        public C24436a() {
        }

        @Override // com.chaoxing.study.contacts.p267ui.C24471f0.c
        /* renamed from: P */
        public void mo99925P(Object item) {
            SelPersonActivity.this.f92617B.removeItem(item);
            SelPersonActivity.this.m99917w5();
            SelPersonActivity.this.f92642v.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SelPersonActivity$b */
    public class C24437b extends C26058b {
        public C24437b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            SelPersonActivity.this.f92625e.setVisibility(8);
            if (((Integer) obj).intValue() == 1) {
                SelPersonActivity.this.setResult(-1);
                SelPersonActivity.this.finish();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            SelPersonActivity.this.f92625e.setVisibility(0);
            SelPersonActivity.this.f92626f.setText(C25727R.string.common_please_wait);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SelPersonActivity$c */
    public class C24438c implements TextWatcher {
        public C24438c() {
        }

        public /* synthetic */ C24438c(SelPersonActivity selPersonActivity, C24436a c24436a) {
            this();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            SelPersonActivity.this.f92618C = false;
            if (SelPersonActivity.this.m99923u5(8) || SelPersonActivity.this.m99923u5(16)) {
                if (SelPersonActivity.this.m99923u5(8) && Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", strTrim)) {
                    SelPersonActivity.this.f92618C = true;
                }
                if (SelPersonActivity.this.m99923u5(16) && Pattern.matches("^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$", strTrim)) {
                    SelPersonActivity.this.f92618C = true;
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* renamed from: i5 */
    private void m99913i5() {
        Intent intent = new Intent(this, (Class<?>) PersonGroupFragment.class);
        Bundle extras = getIntent().getExtras();
        extras.putParcelableArrayList("selectedItems", this.f92617B.list_person);
        if (this.f92619D == C10883e.f36857h) {
            extras.putBoolean("isAddMember", true);
        }
        intent.putExtra("showSearchHeader", true);
        intent.putExtras(extras);
        C37442g.m153805c(this, intent, 2);
        MobclickAgent.onEvent(this, "getIntoContacts");
    }

    private void initView() {
        this.f92622b = (TextView) findViewById(C24133R.id.tvTitle);
        this.f92625e = findViewById(C24133R.id.pbWait);
        this.f92626f = (TextView) findViewById(C25727R.id.tvLoading);
        this.f92625e.setVisibility(8);
        this.f92622b.setText(getString(C24133R.string.pcenter_notes_group_new_member));
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92624d = button;
        button.setVisibility(0);
        this.f92624d.setOnClickListener(this);
        SwipeListView swipeListView = (SwipeListView) findViewById(C24133R.id.lvAddMember);
        this.f92642v = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f92642v.m107073x(false);
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f92623c = button2;
        button2.setText(getString(C25727R.string.comment_finish));
        this.f92623c.setTextColor(getResources().getColor(C24133R.color.normal_blue));
        m99915n5();
        if (this.f92619D != C10883e.f36859i) {
            this.f92623c.setVisibility(0);
        }
        this.f92623c.setOnClickListener(this);
        int i11 = this.f92619D;
        if (i11 == C10883e.f36857h || i11 == C10883e.f36859i) {
            this.f92642v.addHeaderView(this.f92620E);
            this.f92620E.setOnClickListener(this);
        }
        View viewInflate = LayoutInflater.from(this).inflate(C24133R.layout.sel_person_header, (ViewGroup) null);
        this.f92627g = (LinearLayout) viewInflate.findViewById(C24133R.id.vg_add_members);
        this.f92640t = viewInflate.findViewById(C24133R.id.ll_add_phone_email);
        this.f92628h = (TextView) viewInflate.findViewById(C24133R.id.tv_invite);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C24133R.id.hasMember);
        this.f92643w = linearLayout;
        linearLayout.setOnTouchListener(null);
        EditText editText = (EditText) viewInflate.findViewById(C24133R.id.phone_or_email);
        this.f92644x = editText;
        editText.addTextChangedListener(new C24438c(this, null));
        this.f92645y = (EditText) viewInflate.findViewById(C24133R.id.add_name);
        ImageView imageView = (ImageView) viewInflate.findViewById(C24133R.id.img_add);
        this.f92646z = imageView;
        imageView.setOnClickListener(this);
        this.f92628h.setOnClickListener(this);
        this.f92642v.addHeaderView(this.f92638r);
        this.f92642v.addHeaderView(viewInflate);
        if ((this.f92641u & 128) == 128) {
            ItemPersonMember itemPersonMember = new ItemPersonMember(this);
            this.f92635o = itemPersonMember;
            itemPersonMember.setLabel(this.f92621a.getString(C25727R.string.pcenter_message_my_Persongroup));
            this.f92635o.f93262a.setOnClickListener(this);
            int i12 = this.f92619D;
            if (i12 == C10883e.f36859i || i12 == C10883e.f36857h) {
                this.f92635o.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 2) == 2 && C35189c.m139842N(this).m139869M(true) != 0) {
            ItemPersonMember itemPersonMember2 = new ItemPersonMember(this);
            this.f92632l = itemPersonMember2;
            itemPersonMember2.setLabel(this.f92621a.getString(C24133R.string.pcenter_message_SendWeChat_OrganizationContacts));
            this.f92632l.f93262a.setOnClickListener(this);
            int i13 = this.f92619D;
            if (i13 == C10883e.f36859i || i13 == C10883e.f36857h) {
                this.f92632l.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 64) == 64) {
            ItemPersonMember itemPersonMember3 = new ItemPersonMember(this);
            this.f92633m = itemPersonMember3;
            itemPersonMember3.setLabel(this.f92621a.getString(C25727R.string.pcenter_message_root_contacts));
            this.f92633m.f93262a.setOnClickListener(this);
            this.f92627g.addView(this.f92633m);
            int i14 = this.f92619D;
            if (i14 == C10883e.f36859i || i14 == C10883e.f36857h) {
                this.f92633m.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 1) == 1) {
            ItemPersonMember itemPersonMember4 = new ItemPersonMember(this);
            this.f92631k = itemPersonMember4;
            itemPersonMember4.setLabel(this.f92621a.getString(C24133R.string.pcenter_message_SendWeChat_SelectGroup));
            this.f92631k.f93262a.setOnClickListener(this);
            this.f92627g.addView(this.f92631k);
            int i15 = this.f92619D;
            if (i15 == C10883e.f36859i || i15 == C10883e.f36857h) {
                this.f92631k.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 32) == 32) {
            ItemPersonMember itemPersonMember5 = new ItemPersonMember(this);
            this.f92630j = itemPersonMember5;
            itemPersonMember5.setLabel(this.f92621a.getString(C25727R.string.pcenter_message_SendWeChat_GropChat));
            this.f92630j.f93262a.setOnClickListener(this);
            this.f92627g.addView(this.f92630j);
            int i16 = this.f92619D;
            if (i16 == C10883e.f36859i || i16 == C10883e.f36857h) {
                this.f92630j.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 4) == 4) {
            ItemPersonMember itemPersonMember6 = new ItemPersonMember(this);
            this.f92634n = itemPersonMember6;
            itemPersonMember6.setLabel(this.f92621a.getString(C24133R.string.pcenter_message_SendWeChat_PhoneContacts));
            this.f92634n.f93262a.setOnClickListener(this);
            int i17 = this.f92619D;
            if (i17 == C10883e.f36859i || i17 == C10883e.f36857h) {
                this.f92634n.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 256) == 256) {
            ItemPersonMember itemPersonMember7 = new ItemPersonMember(this);
            this.f92636p = itemPersonMember7;
            itemPersonMember7.setLabel(this.f92621a.getString(C24133R.string.pcenter_message_my_attention));
            this.f92636p.f93262a.setOnClickListener(this);
            int i18 = this.f92619D;
            if (i18 == C10883e.f36859i || i18 == C10883e.f36857h) {
                this.f92636p.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if ((this.f92641u & 512) == 512) {
            ItemPersonMember itemPersonMember8 = new ItemPersonMember(this);
            this.f92637q = itemPersonMember8;
            itemPersonMember8.setLabel(this.f92621a.getString(C24133R.string.pcenter_message_attention_my));
            this.f92637q.f93262a.setOnClickListener(this);
            int i19 = this.f92619D;
            if (i19 == C10883e.f36859i || i19 == C10883e.f36857h) {
                this.f92637q.f93265d.setImageResource(C24133R.drawable.book_source_next_level);
            }
        }
        if (m99923u5(8) || m99923u5(16)) {
            this.f92640t.setVisibility(8);
            if (!m99923u5(24)) {
                if (m99923u5(8)) {
                    this.f92644x.setHint(this.f92621a.getString(C25727R.string.pcenter_message_SendWeChat_inputphone));
                } else if (m99923u5(16)) {
                    this.f92644x.setHint(this.f92621a.getString(C25727R.string.pcenter_message_SendWeChat_email));
                }
            }
        } else {
            int childCount = this.f92627g.getChildCount();
            if (childCount > 0) {
                ((ItemPersonMember) this.f92627g.getChildAt(childCount - 1)).f93264c.setVisibility(8);
            }
        }
        this.f92646z.setVisibility(8);
        this.f92628h.setVisibility(0);
        this.f92645y.setVisibility(8);
    }

    /* renamed from: n5 */
    private void m99915n5() {
        SelPersonInfo selPersonInfo = this.f92617B;
        if ((selPersonInfo == null || selPersonInfo.getSize() == 0) && this.f92619D != C10883e.f36857h) {
            this.f92623c.setTextColor(getResources().getColor(C24133R.color.gray_999999));
            this.f92623c.setClickable(false);
            return;
        }
        this.f92623c.setText(this.f92621a.getString(C25727R.string.comment_ok) + "(" + this.f92617B.getSize() + ")");
        this.f92623c.setTextColor(getResources().getColor(C24133R.color.normal_blue));
        this.f92623c.setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m99917w5() {
        if (this.f92617B.getPersonList(3, 2).size() > 0) {
            this.f92643w.setVisibility(0);
        } else {
            this.f92643w.setVisibility(8);
        }
        this.f92616A.notifyDataSetChanged();
        if (this.f92617B.getPersonList(11).isEmpty()) {
            this.f92638r.f93338a.setVisibility(8);
        } else {
            this.f92638r.f93338a.setVisibility(0);
        }
        this.f92639s.notifyDataSetChanged();
        m99915n5();
    }

    /* renamed from: e5 */
    public final void m99918e5() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberFragment.class);
        Bundle extras = getIntent().getExtras();
        if (this.f92619D == C10883e.f36857h) {
            extras.putBoolean("choiceModel", true);
        }
        extras.putParcelableArrayList("selectedItems", this.f92617B.list_person);
        extras.putInt("isfollower", 0);
        intent.putExtras(extras);
        C37442g.m153805c(this, intent, 2);
        MobclickAgent.onEvent(this, "getIntoContacts");
    }

    /* renamed from: h5 */
    public final void m99919h5() {
        Intent intent = new Intent(this, (Class<?>) MyAttentionMember2OneFragment.class);
        Bundle extras = getIntent().getExtras();
        if (this.f92619D == C10883e.f36857h) {
            extras.putBoolean("choiceModel", true);
        }
        extras.putParcelableArrayList("selectedItems", this.f92617B.list_person);
        extras.putInt("isfollower", 1);
        intent.putExtras(extras);
        C37442g.m153805c(this, intent, 4);
        MobclickAgent.onEvent(this, "getIntoContacts");
    }

    /* renamed from: j5 */
    public final void m99920j5() {
        String strTrim = this.f92644x.getText().toString().trim();
        String strTrim2 = this.f92645y.getText().toString().trim();
        String str = "";
        if (this.f92618C) {
            ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
            contactPersonInfo.setName(strTrim2);
            contactPersonInfo.setUid("-1");
            if (Pattern.matches("^(1[3|4|5|7|8])[\\d]{9}$", strTrim)) {
                contactPersonInfo.setType(2);
                contactPersonInfo.setPhone(strTrim);
            } else {
                contactPersonInfo.setType(3);
                contactPersonInfo.setEmail(strTrim);
            }
            if (this.f92619D == C10883e.f36859i) {
                this.f92617B.clear();
                this.f92617B.addItem(contactPersonInfo);
                m99921q5();
            } else {
                this.f92617B.addItem(contactPersonInfo);
                m99917w5();
                this.f92644x.setText("");
                this.f92645y.setText("");
                this.f92645y.requestFocus();
            }
            this.f92618C = false;
            return;
        }
        if (strTrim.length() == 0) {
            C6518a.m23605j(this.f92621a, C24133R.string.message_create_group_name_null).m23623s();
            return;
        }
        if (!Pattern.matches("^[0-9]+$", strTrim) || !m99923u5(8)) {
            if (m99923u5(16)) {
                C6518a.m23605j(this.f92621a, C24133R.string.message_create_group_email_error).m23623s();
                return;
            } else {
                if (m99923u5(8)) {
                    C6518a.m23606k(this.f92621a, "亲，手机号出错啦╯﹏╰").m23623s();
                    return;
                }
                return;
            }
        }
        int length = strTrim.length();
        if (length < 11) {
            str = String.format(this.f92621a.getResources().getString(C24133R.string.message_create_group_phone_less), Integer.valueOf(length));
        } else if (length > 11) {
            str = String.format(this.f92621a.getResources().getString(C24133R.string.message_create_group_phone_more), Integer.valueOf(length));
        } else if (length == 11) {
            str = "亲，这个手机号不存在哦╯﹏╰";
        }
        C6518a.m23606k(this.f92621a, str).m23623s();
    }

    /* renamed from: s5 */
    public final int m99922s5() {
        return 1023;
    }

    /* renamed from: u5 */
    public final boolean m99923u5(int targetItem) {
        return (this.f92641u & targetItem) == targetItem;
    }

    /* renamed from: v5 */
    public final void m99924v5() {
        Intent intent = new Intent(this, (Class<?>) AllPersonSearchActivity.class);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        ArrayList<ContactPersonInfo> personList = this.f92617B.getPersonList(11);
        extras.putInt("selCount", personList.size());
        extras.putParcelableArrayList("selectedItems", personList);
        extras.putBoolean("showContacts", true);
        extras.putBoolean("choiceModel", true);
        intent.putExtras(extras);
        startActivityForResult(intent, 3);
    }

    /* renamed from: f5 */
    private void m99911f5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putInt(C10883e.f36843a, C10883e.f36857h);
        extras.putBoolean("choiceModel", true);
        extras.putBoolean("onlyChoicePerson", true);
        extras.putParcelableArrayList("selectedPersonItems", this.f92617B.list_person);
        C40307a.m163710d().mo63243d(this, null, extras, 7);
    }

    /* renamed from: g5 */
    private void m99912g5() {
        Bundle extras = getIntent().getExtras();
        extras.putParcelableArrayList("selectedItems", this.f92617B.list_person);
        if (this.f92619D == C10883e.f36857h) {
            extras.putBoolean("onlyChoicePerson", true);
        }
        extras.putParcelableArrayList("selectedGroupItems", this.f92617B.list_group);
        C40307a.m163717k().mo63312a(this, null, extras, 1);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    /* renamed from: l5 */
    private void m99914l5() {
        m99916t5();
        Intent intent = new Intent(this, (Class<?>) AllContactNewFragment.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f92617B.list_person);
        bundle.putParcelableArrayList("selectedDeptItems", this.f92617B.list_dept);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("chatSign", 2);
        C38006a.m156581c(new ArrayList());
        intent.putExtras(bundle);
        C37442g.m153805c(this, intent, 2);
        overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
    }

    /* renamed from: t5 */
    private void m99916t5() {
        C8162a.m31301a(getCurrentFocus());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && data != null) {
            if (this.f92619D == C10883e.f36859i && requestCode != 3) {
                setResult(-1);
                finish();
                return;
            }
            if (requestCode == 2) {
                ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra == null) {
                    parcelableArrayListExtra = C38006a.m156580b(true);
                }
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
                if (parcelableArrayListExtra != null) {
                    this.f92617B.list_person.clear();
                    this.f92617B.setPersonList(parcelableArrayListExtra, 11);
                    if (parcelableArrayListExtra2 != null) {
                        this.f92617B.list_dept.clear();
                        this.f92617B.list_dept.addAll(parcelableArrayListExtra2);
                    }
                }
            } else if (requestCode == 7) {
                ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra3 == null) {
                    parcelableArrayListExtra3 = C38006a.m156580b(true);
                }
                if (parcelableArrayListExtra3.size() == 0) {
                    parcelableArrayListExtra3 = C38006a.m156580b(true);
                }
                if (parcelableArrayListExtra3 != null) {
                    this.f92617B.list_person.clear();
                    this.f92617B.setPersonList(parcelableArrayListExtra3, 11);
                }
            } else if (requestCode == 4) {
                ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedDeptItems");
                if (arrayListM156580b != null) {
                    this.f92617B.list_person.clear();
                    this.f92617B.list_person.addAll(arrayListM156580b);
                    if (parcelableArrayListExtra4 != null) {
                        this.f92617B.list_dept.clear();
                        this.f92617B.list_dept.addAll(parcelableArrayListExtra4);
                    }
                }
            } else if (requestCode == 3) {
                ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedDeptItems");
                if (parcelableArrayListExtra5 != null) {
                    this.f92617B.setPersonList(parcelableArrayListExtra5, 11);
                    if (parcelableArrayListExtra6 != null) {
                        this.f92617B.list_dept.clear();
                        this.f92617B.list_dept.addAll(parcelableArrayListExtra6);
                    }
                    if (this.f92617B.list_person.size() > 0) {
                        this.f92623c.setTextColor(getResources().getColor(C24133R.color.normal_blue));
                        this.f92623c.setClickable(true);
                    }
                }
            } else if (requestCode == 1) {
                ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedGroupItems");
                ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra7 != null) {
                    this.f92617B.list_group.clear();
                    this.f92617B.list_group.addAll(parcelableArrayListExtra7);
                }
                if (parcelableArrayListExtra8 != null) {
                    this.f92617B.setPersonList(parcelableArrayListExtra8, 11);
                }
            }
            m99917w5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33147g.m134603d(v11, 500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C24133R.id.btnRight) {
            if (this.f92619D == C10883e.f36857h) {
                m99921q5();
            } else {
                Intent intent = new Intent();
                intent.putExtra("selectedItems", this.f92617B);
                setResult(-1, intent);
                finish();
            }
        } else {
            ItemPersonMember itemPersonMember = this.f92629i;
            if (itemPersonMember != null && v11 == itemPersonMember.f93262a) {
                m99916t5();
            } else {
                ItemPersonMember itemPersonMember2 = this.f92632l;
                if (itemPersonMember2 != null && v11 == itemPersonMember2.f93262a) {
                    m99916t5();
                    Bundle extras = getIntent().getExtras();
                    Intent intent2 = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
                    extras.putParcelableArrayList("selectedItems", this.f92617B.list_person);
                    extras.putParcelableArrayList("selectedDeptItems", this.f92617B.list_dept);
                    extras.putInt(C10883e.f36847c, C10883e.f36885v);
                    extras.putBoolean("onlyChoicePerson", true);
                    intent2.putExtras(extras);
                    startActivityForResult(intent2, 2);
                    overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
                    MobclickAgent.onEvent(this, "getIntoContacts");
                } else {
                    ItemPersonMember itemPersonMember3 = this.f92633m;
                    if (itemPersonMember3 != null && v11 == itemPersonMember3.f93262a) {
                        m99914l5();
                    } else {
                        ItemPersonMember itemPersonMember4 = this.f92634n;
                        if (itemPersonMember4 != null && v11 == itemPersonMember4.f93262a) {
                            m99916t5();
                            Bundle extras2 = getIntent().getExtras();
                            Intent intent3 = new Intent(this, (Class<?>) SystemContactsActivity.class);
                            if (this.f92619D == C10883e.f36857h) {
                                extras2.putBoolean("choiceModel", true);
                            }
                            extras2.putParcelableArrayList("selectedItems", this.f92617B.list_person);
                            intent3.putExtras(extras2);
                            startActivityForResult(intent3, 2);
                            overridePendingTransition(C6447R.anim.cx_empty, C25727R.anim.slide_alpha_in_right);
                        } else {
                            ItemPersonMember itemPersonMember5 = this.f92631k;
                            if (itemPersonMember5 != null && v11 == itemPersonMember5.f93262a) {
                                m99916t5();
                                m99912g5();
                            } else {
                                ItemPersonMember itemPersonMember6 = this.f92635o;
                                if (itemPersonMember6 != null && v11 == itemPersonMember6.f93262a) {
                                    m99916t5();
                                    m99913i5();
                                } else {
                                    ItemPersonMember itemPersonMember7 = this.f92636p;
                                    if (itemPersonMember7 != null && v11 == itemPersonMember7.f93262a) {
                                        m99916t5();
                                        m99919h5();
                                    } else {
                                        ItemPersonMember itemPersonMember8 = this.f92637q;
                                        if (itemPersonMember8 != null && v11 == itemPersonMember8.f93262a) {
                                            m99916t5();
                                            m99918e5();
                                        } else {
                                            ItemPersonMember itemPersonMember9 = this.f92630j;
                                            if (itemPersonMember9 != null && v11 == itemPersonMember9.f93262a) {
                                                m99916t5();
                                                m99911f5();
                                            } else if (id2 == C24133R.id.btnLeft) {
                                                onBackPressed();
                                            } else if (id2 != C24133R.id.img_add && id2 != C24133R.id.tv_invite) {
                                                if (v11 == this.f92620E) {
                                                    m99924v5();
                                                }
                                            } else {
                                                m99920j5();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.activity_sel_person);
        SearchBar searchBar = (SearchBar) getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f92620E = searchBar;
        searchBar.setSearchText(C24133R.string.chaoxing_finding_hint);
        this.f92638r = new SelSearchPersonView(this);
        this.f92621a = this;
        Intent intent = getIntent();
        this.f92641u = intent.getIntExtra("showItem", 0);
        getIntent().getExtras().getString("imGroupId");
        int intExtra = intent.getIntExtra(C10883e.f36843a, 0);
        this.f92619D = intExtra;
        if (intExtra == C10883e.f36859i || intExtra == C10883e.f36857h) {
            this.f92641u = m99922s5();
        }
        initView();
        int i11 = this.f92619D;
        if (i11 == C10883e.f36859i || i11 == C10883e.f36857h) {
            this.f92623c.setText(this.f92621a.getString(C25727R.string.comment_ok));
        }
        String stringExtra = intent.getStringExtra("title");
        SelPersonInfo selPersonInfo = (SelPersonInfo) intent.getParcelableExtra("selectedItems");
        if (selPersonInfo != null) {
            this.f92617B = selPersonInfo;
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f92622b.setText(stringExtra);
        }
        C24471f0 c24471f0 = new C24471f0(this, this.f92617B);
        this.f92616A = c24471f0;
        c24471f0.m100080c(new C24436a());
        C24473g0 c24473g0 = new C24473g0(this, this.f92617B);
        this.f92639s = c24473g0;
        this.f92638r.f93338a.setAdapter((ListAdapter) c24473g0);
        this.f92642v.setAdapter((BaseAdapter) this.f92616A);
        m99917w5();
        if (this.f92619D == C10883e.f36857h) {
            this.f92623c.setTextColor(getResources().getColor(C24133R.color.account_gray));
            this.f92623c.setClickable(false);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: q5 */
    public final void m99921q5() {
        String string;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            string = extras.getString("imGroupId");
        } else {
            string = null;
        }
        C40307a.m163710d().mo63247h(this, this.f92617B, string, false, null, new C24437b());
    }
}
