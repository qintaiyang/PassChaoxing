package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.bean.AuthorityKeyBean;
import com.chaoxing.mobile.group.bean.GroupAuthorityBean;
import com.chaoxing.mobile.group.bean.TGroupAuthority;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupManagePowerAllotActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: O */
    public static final String f51814O = "params";

    /* renamed from: A */
    public CheckBox f51815A;

    /* renamed from: B */
    public CheckBox f51816B;

    /* renamed from: C */
    public CheckBox f51817C;

    /* renamed from: D */
    public CheckBox f51818D;

    /* renamed from: E */
    public CheckBox f51819E;

    /* renamed from: F */
    public CheckBox f51820F;

    /* renamed from: G */
    public CheckBox f51821G;

    /* renamed from: H */
    public CheckBox f51822H;

    /* renamed from: I */
    public CheckBox f51823I;

    /* renamed from: J */
    public CheckBox f51824J;

    /* renamed from: K */
    public CheckBox f51825K;

    /* renamed from: L */
    public CheckBox f51826L;

    /* renamed from: M */
    public String f51827M;

    /* renamed from: N */
    public CToolbar.InterfaceC8173c f51828N = new C14882b();

    /* renamed from: a */
    public CToolbar f51829a;

    /* renamed from: b */
    public View f51830b;

    /* renamed from: c */
    public Group f51831c;

    /* renamed from: d */
    public TopicDetailViewModel f51832d;

    /* renamed from: e */
    public View f51833e;

    /* renamed from: f */
    public View f51834f;

    /* renamed from: g */
    public View f51835g;

    /* renamed from: h */
    public View f51836h;

    /* renamed from: i */
    public View f51837i;

    /* renamed from: j */
    public View f51838j;

    /* renamed from: k */
    public View f51839k;

    /* renamed from: l */
    public View f51840l;

    /* renamed from: m */
    public View f51841m;

    /* renamed from: n */
    public View f51842n;

    /* renamed from: o */
    public View f51843o;

    /* renamed from: p */
    public View f51844p;

    /* renamed from: q */
    public View f51845q;

    /* renamed from: r */
    public View f51846r;

    /* renamed from: s */
    public View f51847s;

    /* renamed from: t */
    public View f51848t;

    /* renamed from: u */
    public View f51849u;

    /* renamed from: v */
    public CheckBox f51850v;

    /* renamed from: w */
    public CheckBox f51851w;

    /* renamed from: x */
    public CheckBox f51852x;

    /* renamed from: y */
    public CheckBox f51853y;

    /* renamed from: z */
    public CheckBox f51854z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C14880a();
        public int from;
        public Group group;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupManagePowerAllotActivity$Params$a */
        public class C14880a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel source) {
                return new Params(source);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
            this.from = in2.readInt();
        }

        public void readFromParcel(Parcel source) {
            this.group = (Group) source.readParcelable(Group.class.getClassLoader());
            this.from = source.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.group, flags);
            dest.writeInt(this.from);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManagePowerAllotActivity$a */
    public class C14881a implements Observer<TData<TGroupAuthority<GroupAuthorityBean>>> {
        public C14881a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TGroupAuthority<GroupAuthorityBean>> tData) {
            GroupAuthorityBean list;
            AuthorityKeyBean authorityKeyBean;
            GroupManagePowerAllotActivity.this.f51830b.setVisibility(8);
            if (tData == null || tData.getResult() != 1) {
                if (tData == null || TextUtils.isEmpty(tData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(GroupManagePowerAllotActivity.this, tData.getErrorMsg()).m23623s();
                return;
            }
            if (tData.getData() == null || (list = tData.getData().getList()) == null) {
                return;
            }
            String authority = list.getAuthority();
            if (TextUtils.isEmpty(authority) || (authorityKeyBean = (AuthorityKeyBean) C41243d.m166798a().m107935r(authority, AuthorityKeyBean.class)) == null) {
                return;
            }
            if (authorityKeyBean.getShowBarcode() == 1) {
                GroupManagePowerAllotActivity.this.f51851w.setChecked(true);
            }
            if (authorityKeyBean.getShowLockAddSet() == 1) {
                GroupManagePowerAllotActivity.this.f51852x.setChecked(true);
            }
            if (authorityKeyBean.getShowOnlyMgrDeleteTopicSet() == 1) {
                GroupManagePowerAllotActivity.this.f51850v.setChecked(true);
            }
            if (authorityKeyBean.getShowOnlyManagerReplySet() == 1) {
                GroupManagePowerAllotActivity.this.f51853y.setChecked(true);
            }
            if (authorityKeyBean.getOnlyMgrScoreSet() == 1) {
                GroupManagePowerAllotActivity.this.f51854z.setChecked(true);
            }
            if (authorityKeyBean.getMemberShowRankSet() == 1) {
                GroupManagePowerAllotActivity.this.f51815A.setChecked(true);
            }
            if (authorityKeyBean.getModifyExpose() == 1) {
                GroupManagePowerAllotActivity.this.f51816B.setChecked(true);
            }
            if (authorityKeyBean.getShowTopicNeedCheck() == 1) {
                GroupManagePowerAllotActivity.this.f51817C.setChecked(true);
            }
            if (authorityKeyBean.getShowSignbanSet() == 1) {
                GroupManagePowerAllotActivity.this.f51818D.setChecked(true);
            }
            if (authorityKeyBean.getShowNeedDelReasonSet() == 1) {
                GroupManagePowerAllotActivity.this.f51819E.setChecked(true);
            }
            if (authorityKeyBean.getShowSpeechSet() == 1) {
                GroupManagePowerAllotActivity.this.f51820F.setChecked(true);
            }
            if (authorityKeyBean.getIsShowCircleCloudButton() == 1) {
                GroupManagePowerAllotActivity.this.f51821G.setChecked(true);
            }
            if (authorityKeyBean.getIsShowCircleChatButton() == 1) {
                GroupManagePowerAllotActivity.this.f51822H.setChecked(true);
            }
            if (authorityKeyBean.getShowGroupSquareSet() == 1) {
                GroupManagePowerAllotActivity.this.f51823I.setChecked(true);
            }
            authorityKeyBean.getModifyShowPic();
            if (authorityKeyBean.getShowOnlyMgrShareTopicSet() == 1) {
                GroupManagePowerAllotActivity.this.f51825K.setChecked(true);
            }
            if (authorityKeyBean.getShowReplyNeedCheck() == 1) {
                GroupManagePowerAllotActivity.this.f51826L.setChecked(true);
            }
            if (authorityKeyBean.getShowReplyListOrderType() == 1) {
                GroupManagePowerAllotActivity.this.f51824J.setChecked(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManagePowerAllotActivity$b */
    public class C14882b implements CToolbar.InterfaceC8173c {
        public C14882b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) throws UnsupportedEncodingException {
            if (actionView == GroupManagePowerAllotActivity.this.f51829a.getLeftAction()) {
                GroupManagePowerAllotActivity.this.onBackPressed();
                return;
            }
            if (actionView != GroupManagePowerAllotActivity.this.f51829a.getRightAction()) {
                if (actionView == GroupManagePowerAllotActivity.this.f51829a.getLeftAction2()) {
                    GroupManagePowerAllotActivity.this.m57612C5(0);
                }
            } else {
                if (C33147g.m134601b(1000L)) {
                    return;
                }
                GroupManagePowerAllotActivity.this.f51829a.getRightAction().setEnabled(false);
                GroupManagePowerAllotActivity.this.m57586E5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupManagePowerAllotActivity$c */
    public class C14883c implements Observer<TData<String>> {
        public C14883c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            GroupManagePowerAllotActivity.this.f51830b.setVisibility(8);
            if (stringTData != null && stringTData.getResult() == 1) {
                if (!TextUtils.isEmpty(stringTData.getMsg())) {
                    C6518a.m23606k(GroupManagePowerAllotActivity.this, stringTData.getMsg()).m23623s();
                }
                GroupManagePowerAllotActivity.this.finish();
            } else {
                GroupManagePowerAllotActivity.this.f51829a.getRightAction().setEnabled(true);
                if (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(GroupManagePowerAllotActivity.this, stringTData.getErrorMsg()).m23623s();
            }
        }
    }

    /* renamed from: A5 */
    private void m57585A5(boolean isUpload) {
        if (isUpload) {
            this.f51829a.getRightAction().setEnabled(true);
            this.f51829a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f51829a.getRightAction().setEnabled(false);
            this.f51829a.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m57586E5() throws UnsupportedEncodingException {
        if (this.f51831c == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            HashMap map = new HashMap();
            map.put("puid", this.f51827M);
            map.put("bbsid", this.f51831c.getBbsid());
            if (this.f51851w.isChecked()) {
                jSONObject.put("showBarcode", 1);
            }
            if (this.f51850v.isChecked()) {
                jSONObject.put("showOnlyMgrDeleteTopicSet", 1);
            }
            if (this.f51852x.isChecked()) {
                jSONObject.put("showLockAddSet", 1);
            }
            if (this.f51853y.isChecked()) {
                jSONObject.put("showOnlyManagerReplySet", 1);
            }
            if (this.f51854z.isChecked()) {
                jSONObject.put("onlyMgrScoreSet", 1);
            }
            if (this.f51815A.isChecked()) {
                jSONObject.put("memberShowRankSet", 1);
            }
            if (this.f51816B.isChecked()) {
                jSONObject.put("modifyExpose", 1);
            }
            if (this.f51817C.isChecked()) {
                jSONObject.put("showTopicNeedCheck", 1);
            }
            if (this.f51818D.isChecked()) {
                jSONObject.put("showSignbanSet", 1);
            }
            if (this.f51819E.isChecked()) {
                jSONObject.put("showNeedDelReasonSet", 1);
            }
            if (this.f51820F.isChecked()) {
                jSONObject.put("showSpeechSet", 1);
            }
            if (this.f51821G.isChecked()) {
                jSONObject.put("isShowCircleCloudButton", 1);
            }
            if (this.f51822H.isChecked()) {
                jSONObject.put("isShowCircleChatButton", 1);
            }
            if (this.f51823I.isChecked()) {
                jSONObject.put("showGroupSquareSet", 1);
            }
            if (this.f51824J.isChecked()) {
                jSONObject.put("showReplyListOrderType", 1);
            }
            if (this.f51825K.isChecked()) {
                jSONObject.put("showOnlyMgrShareTopicSet", 1);
            }
            if (this.f51826L.isChecked()) {
                jSONObject.put("showReplyNeedCheck", 1);
            }
            try {
                URLEncoder.encode(jSONObject.toString(), "utf-8");
                map.put("authority", jSONObject.toString());
                m57614I5(map);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: G5 */
    private void m57587G5() {
        this.f51833e.setOnClickListener(this);
        this.f51834f.setOnClickListener(this);
        this.f51835g.setOnClickListener(this);
        this.f51836h.setOnClickListener(this);
        this.f51837i.setOnClickListener(this);
        this.f51838j.setOnClickListener(this);
        this.f51839k.setOnClickListener(this);
        this.f51840l.setOnClickListener(this);
        this.f51841m.setOnClickListener(this);
        this.f51842n.setOnClickListener(this);
        this.f51844p.setOnClickListener(this);
        this.f51845q.setOnClickListener(this);
        this.f51846r.setOnClickListener(this);
        this.f51847s.setOnClickListener(this);
        this.f51848t.setOnClickListener(this);
        this.f51843o.setOnClickListener(this);
        this.f51849u.setOnClickListener(this);
    }

    /* renamed from: H5 */
    public static void m57588H5(Intent intent, Params params) {
        intent.putExtra("params", params);
    }

    private void init() {
        this.f51829a.getTitleView().setText(getString(C8207R.string.manage_permission_settings));
        this.f51829a.getRightAction().setVisibility(0);
        this.f51829a.getRightAction().setText(getResources().getString(C8207R.string.ok_button));
        this.f51829a.getLeftAction2().setVisibility(0);
        this.f51829a.getLeftAction2().setText(getResources().getString(C8207R.string.grouplist_SelectAll));
        this.f51829a.setOnActionClickListener(this.f51828N);
        m57585A5(true);
        m57587G5();
    }

    private void initView() {
        this.f51829a = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f51830b = findViewById(C8207R.id.pbWait);
        this.f51833e = findViewById(C8207R.id.rlQRCodeSwitch);
        CheckBox checkBox = (CheckBox) findViewById(C8207R.id.cb_selector1);
        this.f51851w = checkBox;
        checkBox.setClickable(false);
        this.f51834f = findViewById(C8207R.id.rlAdminBan);
        CheckBox checkBox2 = (CheckBox) findViewById(C8207R.id.cb_selector);
        this.f51850v = checkBox2;
        checkBox2.setClickable(false);
        this.f51835g = findViewById(C8207R.id.rlAdminBan_delect);
        CheckBox checkBox3 = (CheckBox) findViewById(C8207R.id.cb_selector2);
        this.f51852x = checkBox3;
        checkBox3.setClickable(false);
        this.f51837i = findViewById(C8207R.id.rlAdminBanComments);
        CheckBox checkBox4 = (CheckBox) findViewById(C8207R.id.cb_selector3);
        this.f51853y = checkBox4;
        checkBox4.setClickable(false);
        this.f51838j = findViewById(C8207R.id.rlAdminBan_pf);
        CheckBox checkBox5 = (CheckBox) findViewById(C8207R.id.cb_selector4);
        this.f51854z = checkBox5;
        checkBox5.setClickable(false);
        this.f51839k = findViewById(C8207R.id.rlCheckTopic_statistics);
        CheckBox checkBox6 = (CheckBox) findViewById(C8207R.id.cb_selector5);
        this.f51815A = checkBox6;
        checkBox6.setClickable(false);
        this.f51840l = findViewById(C8207R.id.rlValidate);
        CheckBox checkBox7 = (CheckBox) findViewById(C8207R.id.cb_selector6);
        this.f51816B = checkBox7;
        checkBox7.setClickable(false);
        this.f51841m = findViewById(C8207R.id.rlCheckTopic);
        CheckBox checkBox8 = (CheckBox) findViewById(C8207R.id.cb_selector7);
        this.f51817C = checkBox8;
        checkBox8.setClickable(false);
        this.f51842n = findViewById(C8207R.id.rlCheckTopic_browseMode);
        this.f51844p = findViewById(C8207R.id.rl_manage_delete_cause);
        this.f51845q = findViewById(C8207R.id.rl_speakers_set);
        CheckBox checkBox9 = (CheckBox) findViewById(C8207R.id.cb_selector8);
        this.f51818D = checkBox9;
        checkBox9.setClickable(false);
        CheckBox checkBox10 = (CheckBox) findViewById(C8207R.id.cb_selector9);
        this.f51819E = checkBox10;
        checkBox10.setClickable(false);
        CheckBox checkBox11 = (CheckBox) findViewById(C8207R.id.cb_selector10);
        this.f51820F = checkBox11;
        checkBox11.setClickable(false);
        this.f51846r = findViewById(C8207R.id.rl_group_cloudstorage);
        this.f51847s = findViewById(C8207R.id.rl_group_groupchat);
        this.f51848t = findViewById(C8207R.id.rlPublic);
        CheckBox checkBox12 = (CheckBox) findViewById(C8207R.id.cb_selector11);
        this.f51821G = checkBox12;
        checkBox12.setClickable(false);
        CheckBox checkBox13 = (CheckBox) findViewById(C8207R.id.cb_selector12);
        this.f51822H = checkBox13;
        checkBox13.setClickable(false);
        CheckBox checkBox14 = (CheckBox) findViewById(C8207R.id.cb_selector13);
        this.f51823I = checkBox14;
        checkBox14.setClickable(false);
        CheckBox checkBox15 = (CheckBox) findViewById(C8207R.id.cb_selector16);
        this.f51825K = checkBox15;
        checkBox15.setClickable(false);
        this.f51836h = findViewById(C8207R.id.rlAdminBan_share);
        CheckBox checkBox16 = (CheckBox) findViewById(C8207R.id.cb_selector17);
        this.f51826L = checkBox16;
        checkBox16.setClickable(false);
        this.f51843o = findViewById(C8207R.id.rlCheckTopic_pl);
        this.f51849u = findViewById(C8207R.id.rlReplySort);
        CheckBox checkBox17 = (CheckBox) findViewById(C8207R.id.cb_selector14);
        this.f51824J = checkBox17;
        checkBox17.setClickable(false);
    }

    /* renamed from: y5 */
    public static void m57610y5(Activity context, Bundle data, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) GroupManagePowerAllotActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: z5 */
    public static void m57611z5(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) GroupManagePowerAllotActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: C5 */
    public final void m57612C5(int type) {
        if (this.f51850v.isChecked() && this.f51851w.isChecked() && this.f51852x.isChecked() && this.f51853y.isChecked() && this.f51854z.isChecked() && this.f51815A.isChecked() && this.f51816B.isChecked() && this.f51817C.isChecked() && this.f51818D.isChecked() && this.f51819E.isChecked() && this.f51820F.isChecked() && this.f51821G.isChecked() && this.f51822H.isChecked() && this.f51823I.isChecked() && this.f51824J.isChecked() && this.f51825K.isChecked() && this.f51826L.isChecked()) {
            if (type != 0) {
                this.f51829a.getLeftAction2().setText(getResources().getString(C8207R.string.grouplist_CancelAll));
                return;
            } else {
                m57613F5(false);
                this.f51829a.getLeftAction2().setText(getResources().getString(C8207R.string.grouplist_SelectAll));
                return;
            }
        }
        if (type != 0) {
            this.f51829a.getLeftAction2().setText(getResources().getString(C8207R.string.grouplist_SelectAll));
        } else {
            m57613F5(true);
            this.f51829a.getLeftAction2().setText(getResources().getString(C8207R.string.grouplist_CancelAll));
        }
    }

    /* renamed from: F5 */
    public final void m57613F5(boolean isChecked) {
        this.f51850v.setChecked(isChecked);
        this.f51851w.setChecked(isChecked);
        this.f51852x.setChecked(isChecked);
        this.f51853y.setChecked(isChecked);
        this.f51854z.setChecked(isChecked);
        this.f51815A.setChecked(isChecked);
        this.f51816B.setChecked(isChecked);
        this.f51817C.setChecked(isChecked);
        this.f51818D.setChecked(isChecked);
        this.f51819E.setChecked(isChecked);
        this.f51820F.setChecked(isChecked);
        this.f51821G.setChecked(isChecked);
        this.f51822H.setChecked(isChecked);
        this.f51823I.setChecked(isChecked);
        this.f51824J.setChecked(isChecked);
        this.f51825K.setChecked(isChecked);
        this.f51826L.setChecked(isChecked);
    }

    /* renamed from: I5 */
    public final void m57614I5(Map<String, Object> paramMap) {
        this.f51830b.setVisibility(0);
        this.f51832d.m61641L(paramMap, this.f51831c.getBbsid()).observe(this, new C14883c());
    }

    /* renamed from: x5 */
    public final void m57615x5() {
        if (this.f51831c == null) {
            return;
        }
        this.f51830b.setVisibility(0);
        HashMap map = new HashMap();
        map.put("puid", this.f51827M);
        map.put("bbsid", this.f51831c.getBbsid());
        this.f51832d.m61630A(map, this.f51831c.getBbsid()).observe(this, new C14881a());
    }

    private void initData() {
        m57615x5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33147g.m134601b(200L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        int i11 = C8207R.id.rlQRCodeSwitch;
        if (id2 == i11 || id2 == C8207R.id.rlAdminBan || id2 == C8207R.id.rlAdminBan_delect || id2 == C8207R.id.rlAdminBanComments || id2 == C8207R.id.rlAdminBan_pf || id2 == C8207R.id.rlCheckTopic_statistics || id2 == C8207R.id.rlValidate || id2 == C8207R.id.rlCheckTopic || id2 == C8207R.id.rlCheckTopic_browseMode || id2 == C8207R.id.rl_manage_delete_cause || id2 == C8207R.id.rl_speakers_set || id2 == C8207R.id.rl_group_cloudstorage || id2 == C8207R.id.rl_group_groupchat || id2 == C8207R.id.rlPublic || id2 == C8207R.id.rlAdminBan_share || id2 == C8207R.id.rlCheckTopic_pl || id2 == C8207R.id.rlReplySort) {
            if (id2 == i11) {
                this.f51851w.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlAdminBan) {
                this.f51852x.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlAdminBan_delect) {
                this.f51850v.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlAdminBanComments) {
                this.f51853y.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlAdminBan_pf) {
                this.f51854z.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlCheckTopic_statistics) {
                this.f51815A.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlValidate) {
                this.f51816B.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlCheckTopic) {
                this.f51817C.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlCheckTopic_browseMode) {
                this.f51818D.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_manage_delete_cause) {
                this.f51819E.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set) {
                this.f51820F.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_group_cloudstorage) {
                this.f51821G.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_group_groupchat) {
                this.f51822H.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlPublic) {
                this.f51823I.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlAdminBan_share) {
                this.f51825K.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlCheckTopic_pl) {
                this.f51826L.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rlReplySort) {
                this.f51824J.setChecked(!r3.isChecked());
            }
            m57612C5(1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_group_profile_permission_setting);
        initView();
        this.f51832d = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f51831c = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f51827M = extras.getString("puid", "");
        }
        init();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
}
