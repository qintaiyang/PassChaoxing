package com.chaoxing.study.contacts.widget;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.mobile.resource.flower.StatisUserDataView;
import com.chaoxing.mobile.util.C22796u;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PersonItemView extends LinearLayout implements View.OnClickListener {

    /* renamed from: B */
    public static boolean f93300B = true;

    /* renamed from: A */
    public int f93301A;

    /* renamed from: a */
    public ImageView f93302a;

    /* renamed from: b */
    public TextView f93303b;

    /* renamed from: c */
    public ViewGroup f93304c;

    /* renamed from: d */
    public CheckBox f93305d;

    /* renamed from: e */
    public TextView f93306e;

    /* renamed from: f */
    public TextView f93307f;

    /* renamed from: g */
    public View f93308g;

    /* renamed from: h */
    public TextView f93309h;

    /* renamed from: i */
    public ImageView f93310i;

    /* renamed from: j */
    public ImageView f93311j;

    /* renamed from: k */
    public TextView f93312k;

    /* renamed from: l */
    public TextView f93313l;

    /* renamed from: m */
    public LinearLayout f93314m;

    /* renamed from: n */
    public View f93315n;

    /* renamed from: o */
    public View f93316o;

    /* renamed from: p */
    public View f93317p;

    /* renamed from: q */
    public boolean f93318q;

    /* renamed from: r */
    public boolean f93319r;

    /* renamed from: s */
    public ContactPersonInfo f93320s;

    /* renamed from: t */
    public C25836a f93321t;

    /* renamed from: u */
    public InterfaceC24527a f93322u;

    /* renamed from: v */
    public TextView f93323v;

    /* renamed from: w */
    public TextView f93324w;

    /* renamed from: x */
    public StatisUserDataView f93325x;

    /* renamed from: y */
    public int f93326y;

    /* renamed from: z */
    public Context f93327z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.widget.PersonItemView$a */
    public interface InterfaceC24527a {
        /* renamed from: a */
        void mo100157a(ContactPersonInfo item, boolean selected);
    }

    public PersonItemView(Context context) {
        this(context, null);
    }

    public PersonItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f93318q = false;
        this.f93319r = false;
        this.f93321t = C25836a.m105597h();
        this.f93327z = context;
    }

    /* renamed from: a */
    public final void m100289a(String mphone) {
        getContext().startActivity(new Intent("android.intent.action.CALL", Uri.parse("tel:" + mphone)));
    }

    /* renamed from: b */
    public void m100290b() {
        if (!this.f93318q) {
            this.f93320s.getType();
            return;
        }
        if (this.f93305d.isChecked()) {
            this.f93305d.setChecked(false);
            this.f93305d.setButtonDrawable(C25727R.drawable.state_unchecked);
        } else {
            this.f93305d.setChecked(true);
            this.f93305d.setButtonDrawable(C25727R.drawable.group_member_checked);
        }
        InterfaceC24527a interfaceC24527a = this.f93322u;
        if (interfaceC24527a != null) {
            interfaceC24527a.mo100157a(this.f93320s, this.f93305d.isChecked());
        }
    }

    /* renamed from: d */
    public void m100292d(boolean select) {
        this.f93305d.setChecked(select);
    }

    /* renamed from: e */
    public final void m100293e(String mphone) {
        getContext().startActivity(new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + mphone)));
    }

    /* renamed from: f */
    public final void m100294f() {
        if (this.f93301A == 1) {
            this.f93312k.setVisibility(8);
            return;
        }
        if (!this.f93319r) {
            String description = this.f93320s.getDescription();
            if (TextUtils.isEmpty(description)) {
                this.f93312k.setVisibility(8);
                return;
            } else {
                this.f93312k.setVisibility(0);
                this.f93312k.setText(description);
                return;
            }
        }
        String description2 = this.f93320s.getDescription();
        if (!TextUtils.isEmpty(description2)) {
            this.f93312k.setVisibility(0);
            this.f93312k.setText(description2);
        } else if (TextUtils.isEmpty(this.f93320s.getDeptDesc())) {
            this.f93312k.setVisibility(8);
        } else {
            this.f93312k.setText(this.f93320s.getDeptDesc());
            this.f93312k.setVisibility(0);
        }
    }

    /* renamed from: g */
    public void m100295g(ContactPersonInfo pInfo, int isFriend) {
        boolean z11;
        this.f93320s = pInfo;
        String showName = pInfo.getShowName(this.f93327z);
        if (getContext() instanceof InterfaceC10884f) {
            this.f93303b.setText(C22796u.m91476c(showName, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93303b.setText(showName);
        }
        int cata = this.f93320s.getCata();
        boolean z12 = true;
        if (cata == 2 || cata == 6 || this.f93320s.getShowType() == 2) {
            this.f93306e.setText(this.f93327z.getString(C25727R.string.bookCollections_Own));
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f93320s.getShowType() == 3) {
            this.f93306e.setText(C25727R.string.message_owner);
        } else if (this.f93320s.getShowType() == 1) {
            z12 = false;
        } else if (this.f93320s.getShowType() == 4) {
            this.f93306e.setText("超星用户");
        } else {
            z12 = z11;
        }
        if (this.f93320s.getStatus() == 2) {
            this.f93307f.setVisibility(0);
            this.f93325x.setVisibility(8);
            z12 = false;
        } else {
            this.f93307f.setVisibility(8);
            this.f93325x.setVisibility(8);
        }
        if (z12) {
            this.f93306e.setVisibility(0);
        } else {
            this.f93306e.setVisibility(8);
        }
        this.f93325x.setVisibility(8);
        if (f93300B) {
            C26119y.m106942q(getContext(), this.f93320s.getPic(), this.f93302a, C25727R.drawable.icon_user_head_portrait);
        } else {
            this.f93302a.setImageResource(C25727R.drawable.icon_user_head_portrait);
        }
        m100294f();
    }

    public ContactPersonInfo getPersonInfo() {
        return this.f93320s;
    }

    /* renamed from: h */
    public void m100296h(ContactPersonInfo pInfo, int isFriend, int id2, boolean haveDept) {
        boolean z11;
        this.f93320s = pInfo;
        String strM100291c = m100291c(pInfo.getPuid());
        if (TextUtils.isEmpty(strM100291c)) {
            strM100291c = this.f93320s.getShowName(this.f93327z);
        }
        if (getContext() instanceof InterfaceC10884f) {
            this.f93303b.setText(C22796u.m91476c(strM100291c, ((InterfaceC10884f) getContext()).mo31697D5()));
        } else {
            this.f93303b.setText(strM100291c);
        }
        int cata = this.f93320s.getCata();
        boolean z12 = true;
        if (cata == 2 || cata == 6 || this.f93320s.getShowType() == 2) {
            this.f93306e.setText(this.f93327z.getString(C25727R.string.bookCollections_Own));
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f93320s.getShowType() == 3) {
            this.f93306e.setText(C25727R.string.message_owner);
            if (haveDept) {
                this.f93315n.setVisibility(0);
            } else {
                this.f93315n.setVisibility(8);
            }
        } else if (this.f93320s.getShowType() == 1) {
            z12 = false;
        } else if (this.f93320s.getShowType() == 4) {
            this.f93306e.setText("超星用户");
        } else {
            z12 = z11;
        }
        if (this.f93320s.getStatus() == 2) {
            this.f93307f.setVisibility(0);
            this.f93325x.setVisibility(8);
            z12 = false;
        } else {
            this.f93307f.setVisibility(8);
            this.f93325x.setVisibility(8);
        }
        if (z12 && !this.f93306e.getText().toString().trim().equals(this.f93327z.getString(C25727R.string.bookCollections_Own))) {
            this.f93306e.setVisibility(0);
        } else {
            this.f93306e.setVisibility(8);
        }
        this.f93325x.setVisibility(8);
        if (f93300B) {
            C26119y.m106942q(getContext(), this.f93320s.getPic(), this.f93302a, C25727R.drawable.icon_user_head_portrait);
        } else {
            this.f93302a.setImageResource(C25727R.drawable.icon_user_head_portrait);
        }
        m100294f();
    }

    /* renamed from: i */
    public void m100297i(boolean showInviteButton, boolean showDeleteButton) {
        int i11;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f93308g.getLayoutParams();
        if (showInviteButton) {
            this.f93324w.setVisibility(0);
            i11 = 60;
        } else {
            this.f93324w.setVisibility(8);
            i11 = 0;
        }
        if (showDeleteButton) {
            this.f93323v.setVisibility(0);
            i11 += 56;
        } else {
            this.f93323v.setVisibility(8);
        }
        marginLayoutParams.rightMargin = (int) (-C6514d.m23592a(getContext(), i11));
        this.f93308g.setLayoutParams(marginLayoutParams);
    }

    public void setContactMark(int contactMark) {
        this.f93301A = contactMark;
    }

    public void setFrom(int from) {
        this.f93326y = from;
    }

    public void setHasSearch(boolean hasSearch) {
        this.f93319r = hasSearch;
    }

    public void setPersonItemListener(InterfaceC24527a personItemListener) {
        this.f93322u = personItemListener;
    }

    public void setSelect(boolean select) {
        this.f93318q = select;
        if (select) {
            this.f93305d.setVisibility(0);
        } else {
            this.f93305d.setVisibility(8);
        }
    }

    /* renamed from: c */
    public final String m100291c(String puid) {
        ContactPersonInfo contactPersonInfoM98784I;
        if (!TextUtils.isEmpty(puid) && (contactPersonInfoM98784I = C24207u.m98746M(C6759c.m24570a()).m98784I(puid)) != null && !TextUtils.isEmpty(contactPersonInfoM98784I.getAlias())) {
            return contactPersonInfoM98784I.getAlias();
        }
        return "";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f93304c) {
            if (this.f93318q) {
                if (this.f93305d.isChecked()) {
                    this.f93305d.setChecked(false);
                } else {
                    this.f93305d.setChecked(true);
                }
                InterfaceC24527a interfaceC24527a = this.f93322u;
                if (interfaceC24527a != null) {
                    interfaceC24527a.mo100157a(this.f93320s, this.f93305d.isChecked());
                }
            }
        } else if (v11.equals(this.f93310i)) {
            m100289a(this.f93320s.getPhone());
        } else if (v11.equals(this.f93311j)) {
            m100293e(this.f93320s.getPhone());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f93308g = findViewById(C24133R.id.itemContainer);
        this.f93302a = (ImageView) findViewById(C24133R.id.ivPhoto);
        this.f93303b = (TextView) findViewById(C24133R.id.tv_name);
        this.f93304c = (ViewGroup) findViewById(C24133R.id.vg_name);
        this.f93315n = findViewById(C24133R.id.v_line0);
        this.f93316o = findViewById(C24133R.id.v_search_line);
        this.f93317p = findViewById(C24133R.id.v_line);
        this.f93306e = (TextView) findViewById(C24133R.id.tv_self_create);
        this.f93307f = (TextView) findViewById(C24133R.id.tv_not_active);
        CheckBox checkBox = (CheckBox) findViewById(C24133R.id.cb_selected);
        this.f93305d = checkBox;
        checkBox.setClickable(false);
        this.f93324w = (TextView) findViewById(C24133R.id.tvInvite);
        this.f93323v = (TextView) findViewById(C24133R.id.tvDelete);
        this.f93309h = (TextView) findViewById(C24133R.id.tv_attention);
        this.f93314m = (LinearLayout) findViewById(C24133R.id.linearl_attention);
        this.f93313l = (TextView) findViewById(C24133R.id.tvAttentionMe);
        this.f93325x = (StatisUserDataView) findViewById(C24133R.id.userFlower);
        this.f93312k = (TextView) findViewById(C24133R.id.tv_desc);
        this.f93310i = (ImageView) C6783l.m24761k(this, C24133R.id.btnPhoneCall);
        this.f93311j = (ImageView) C6783l.m24761k(this, C24133R.id.btnPhoneMessage);
        this.f93310i.setOnClickListener(this);
        this.f93311j.setOnClickListener(this);
    }
}
