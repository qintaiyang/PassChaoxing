package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.NotifyHistoryAdapter;
import com.chaoxing.mobile.notify.bean.SelChatGroupInfo;
import com.chaoxing.mobile.notify.widget.SelReceiverHeader;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24182a;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AddPersonGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.AttentionMemberActivity;
import com.chaoxing.study.contacts.p267ui.C24475h0;
import com.chaoxing.study.contacts.p267ui.ChooseContactsPersonnelActivity;
import com.chaoxing.study.contacts.p267ui.MyAttentionMember2OneFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.chaoxing.study.contacts.widget.SelSearchPersonView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import hk.C33653b;
import hk.C33665n;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p693js.C35187a;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverModuleActivity extends BaseActivity implements View.OnClickListener, NotifyHistoryAdapter.InterfaceC19017d, C24475h0.b {

    /* renamed from: X0 */
    public static String f71499X0 = "SelReceiverModuleActivity";

    /* renamed from: Y0 */
    public static final int f71500Y0 = 1;

    /* renamed from: Z0 */
    public static final int f71501Z0 = 2;

    /* renamed from: a1 */
    public static final int f71502a1 = 3;

    /* renamed from: b1 */
    public static final int f71503b1 = 4;

    /* renamed from: c1 */
    public static final int f71504c1 = 5;

    /* renamed from: d1 */
    public static final int f71505d1 = 6;

    /* renamed from: e1 */
    public static final int f71506e1 = 7;

    /* renamed from: f1 */
    public static final int f71507f1 = 8;

    /* renamed from: g1 */
    public static final int f71508g1 = 9;

    /* renamed from: h1 */
    public static final int f71509h1 = 10;

    /* renamed from: i1 */
    public static final int f71510i1 = 9816;

    /* renamed from: j1 */
    public static final int f71511j1 = 9817;

    /* renamed from: k1 */
    public static final int f71512k1 = 23;

    /* renamed from: A */
    public int f71513A;

    /* renamed from: B */
    public int f71514B;

    /* renamed from: C */
    public int f71515C;

    /* renamed from: C0 */
    public boolean f71516C0;

    /* renamed from: D */
    public int f71517D;

    /* renamed from: E */
    public int f71518E;

    /* renamed from: F */
    public String f71519F;

    /* renamed from: G */
    public String f71520G;

    /* renamed from: H */
    public String f71521H;

    /* renamed from: I */
    public JSONObject f71522I;

    /* renamed from: J */
    public String f71523J;

    /* renamed from: K */
    public String f71524K;

    /* renamed from: L */
    public String f71525L;

    /* renamed from: M */
    public String f71526M;

    /* renamed from: N */
    public int f71527N;

    /* renamed from: O */
    public int f71528O;

    /* renamed from: P */
    public int f71529P;

    /* renamed from: P0 */
    public int f71530P0;

    /* renamed from: Q */
    public int f71531Q;

    /* renamed from: R */
    public int f71532R;

    /* renamed from: S */
    public int f71533S;

    /* renamed from: T */
    public int f71534T;

    /* renamed from: U */
    public int f71535U;

    /* renamed from: V */
    public int f71536V;

    /* renamed from: V0 */
    public boolean f71537V0;

    /* renamed from: W */
    public int f71538W;

    /* renamed from: W0 */
    public LoaderManager f71539W0;

    /* renamed from: X */
    public ArrayList<ContactPersonInfo> f71540X;

    /* renamed from: Y */
    public ArrayList<ContactsDepartmentInfo> f71541Y;

    /* renamed from: Z */
    public ArrayList<Clazz> f71542Z;

    /* renamed from: a */
    public int f71543a;

    /* renamed from: a0 */
    public ArrayList<Group> f71544a0;

    /* renamed from: b */
    public SwipeListView f71545b;

    /* renamed from: b0 */
    public ArrayList<AttChatGroup> f71546b0;

    /* renamed from: c */
    public ArrayList f71547c;

    /* renamed from: c0 */
    public ArrayList<CommonReceiver> f71548c0;

    /* renamed from: d */
    public NotifyHistoryAdapter f71549d;

    /* renamed from: e */
    public C33653b f71550e;

    /* renamed from: f */
    public SelReceiverHeader f71551f;

    /* renamed from: g */
    public SearchBar f71552g;

    /* renamed from: i */
    public String f71554i;

    /* renamed from: j */
    public String f71555j;

    /* renamed from: k */
    public boolean f71556k;

    /* renamed from: l */
    public int f71557l;

    /* renamed from: n */
    public boolean f71559n;

    /* renamed from: o */
    public boolean f71560o;

    /* renamed from: p */
    public int f71561p;

    /* renamed from: q */
    public View f71562q;

    /* renamed from: s */
    public String f71564s;

    /* renamed from: t */
    public Button f71565t;

    /* renamed from: u */
    public SelSearchPersonView f71566u;

    /* renamed from: v */
    public C24475h0 f71567v;

    /* renamed from: w */
    public boolean f71568w;

    /* renamed from: x */
    public Context f71569x;

    /* renamed from: y */
    public int f71570y;

    /* renamed from: z */
    public int f71571z;

    /* renamed from: h */
    public Handler f71553h = new Handler();

    /* renamed from: m */
    public SelPersonInfo f71558m = new SelPersonInfo();

    /* renamed from: r */
    public List<String> f71563r = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$a */
    public class C19504a implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f71572a;

        public C19504a(final int val$notifyType) {
            this.f71572a = val$notifyType;
        }

        /* renamed from: a */
        public Boolean m76997a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NotifyHistory> listM136022d = SelReceiverModuleActivity.this.f71550e.m136022d(AccountManager.m97946E().m97969F().getUid(), this.f71572a);
            ArrayList arrayList = new ArrayList();
            List arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < listM136022d.size() - 1; i11++) {
                int i12 = 0;
                while (i12 < (listM136022d.size() - 1) - i11) {
                    NotifyHistory notifyHistory = listM136022d.get(i12);
                    int i13 = i12 + 1;
                    NotifyHistory notifyHistory2 = listM136022d.get(i13);
                    if (notifyHistory.getUpdateTime() < notifyHistory2.getUpdateTime()) {
                        listM136022d.set(i12, notifyHistory2);
                        listM136022d.set(i13, notifyHistory);
                    }
                    i12 = i13;
                }
            }
            for (int i14 = 0; i14 < listM136022d.size(); i14++) {
                NotifyHistory notifyHistory3 = listM136022d.get(i14);
                if (notifyHistory3.getTop() == 1) {
                    arrayList.add(notifyHistory3);
                } else {
                    arrayList2.add(notifyHistory3);
                }
            }
            if (arrayList.size() > 0) {
                SelReceiverModuleActivity.this.f71547c.add(SelReceiverModuleActivity.this.getString(C8207R.string.message_commonly_used));
                SelReceiverModuleActivity.this.f71547c.addAll(arrayList);
            }
            if (arrayList2.size() > 30) {
                arrayList2 = arrayList2.subList(0, 30);
            }
            if (arrayList2.size() > 0) {
                SelReceiverModuleActivity.this.f71547c.add(SelReceiverModuleActivity.this.getString(C8207R.string.mine_recentread));
                SelReceiverModuleActivity.this.f71547c.addAll(arrayList2);
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM76997a = m76997a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM76997a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$b */
    public class C19505b extends C2815a<List<ContactPersonInfo>> {
        public C19505b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$c */
    public class C19506c extends C2815a<List<ContactsDepartmentInfo>> {
        public C19506c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$d */
    public class C19507d extends C2815a<List<Clazz>> {
        public C19507d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$e */
    public class C19508e extends C2815a<List<Group>> {
        public C19508e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$f */
    public class C19509f extends C2815a<List<SelChatGroupInfo>> {
        public C19509f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$g */
    public class C19510g extends C2815a<List<CommonReceiver>> {
        public C19510g() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$h */
    public class ViewOnClickListenerC19511h implements View.OnClickListener {
        public ViewOnClickListenerC19511h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelReceiverModuleActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$i */
    public class C19512i implements SelReceiverHeader.InterfaceC19681d {
        public C19512i() {
        }

        @Override // com.chaoxing.mobile.notify.widget.SelReceiverHeader.InterfaceC19681d
        /* renamed from: a */
        public void mo76916a(String s11) {
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), s11) || C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.dynamic_my_topic), s11)) {
                SelReceiverModuleActivity.this.m76951E5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyContacts), s11)) {
                SelReceiverModuleActivity.this.m76957K5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass), s11)) {
                SelReceiverModuleActivity.this.m76984y5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyFriends), s11)) {
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat), s11)) {
                SelReceiverModuleActivity.this.m76950C5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_my_Persongroup), s11)) {
                SelReceiverModuleActivity.this.m76955I5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_my_attention), s11)) {
                SelReceiverModuleActivity.this.m76954H5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_attention_my), s11)) {
                SelReceiverModuleActivity.this.m76983x5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), s11)) {
                SelReceiverModuleActivity.this.m76953G5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_contents_myCourse), s11)) {
                SelReceiverModuleActivity.this.m76952F5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.pcenter_message_root_contacts), s11)) {
                SelReceiverModuleActivity.this.m76956J5();
                return;
            }
            if (C26117w.m106852d(SelReceiverModuleActivity.this.getString(C8207R.string.notice_recipient_organization), s11)) {
                if (SelReceiverModuleActivity.this.f71522I == null) {
                    SelReceiverModuleActivity.this.m76992W5(new JSONObject());
                    return;
                } else {
                    SelReceiverModuleActivity selReceiverModuleActivity = SelReceiverModuleActivity.this;
                    selReceiverModuleActivity.m76992W5(selReceiverModuleActivity.f71522I);
                    return;
                }
            }
            C6335d.m22919d().m23008u().mo22911w(SelReceiverModuleActivity.f71499X0, "setReceiverHeaderOnClick onHeaderClick s=" + s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$j */
    public class C19513j implements InterfaceC40499d<Boolean> {
        public C19513j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            SelReceiverModuleActivity.this.f71549d.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$k */
    public final class C19514k implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f71583a;

        public C19514k(HashMap<String, String> fieldsMap) {
            this.f71583a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            SelReceiverModuleActivity.this.f71539W0.destroyLoader(23);
            C6335d.m22919d().m23008u().mo22935D("submitAddCourseMember onLoadFinished");
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    if (C26117w.m106865q(strOptString)) {
                        return;
                    }
                    C6518a.m23606k(SelReceiverModuleActivity.this, strOptString).m23623s();
                    return;
                }
                String strOptString2 = jSONObject.optString("msg");
                if (!C26117w.m106865q(strOptString2)) {
                    C6518a.m23606k(SelReceiverModuleActivity.this, strOptString2).m23623s();
                }
                if (!SelReceiverModuleActivity.this.f71537V0) {
                    SelReceiverModuleActivity.this.setResult(-1);
                }
                SelReceiverModuleActivity.this.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                SelReceiverModuleActivity selReceiverModuleActivity = SelReceiverModuleActivity.this;
                C6518a.m23606k(selReceiverModuleActivity, C26119y.m106895L(selReceiverModuleActivity, e11)).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 23) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f71583a);
            return new DataLoader(SelReceiverModuleActivity.this, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverModuleActivity$l */
    public class C19515l implements AdapterView.OnItemClickListener {
        public C19515l() {
        }

        public /* synthetic */ C19515l(SelReceiverModuleActivity selReceiverModuleActivity, C19505b c19505b) {
            this();
        }

        /* renamed from: a */
        public final void m77000a(NotifyHistory history) {
            CommonReceiver commonReceiver;
            if (history == null) {
                return;
            }
            int targetType = history.getTargetType();
            if (targetType == 2) {
                String json = history.getJson();
                if (C26117w.m106867s(json)) {
                    return;
                }
                Group group = (Group) C41243d.m166798a().m107935r(json, Group.class);
                Iterator<Group> it = SelReceiverModuleActivity.this.f71558m.list_group.iterator();
                while (it.hasNext()) {
                    if (it.next().getId().equals(group.getId())) {
                        C6518a.m23606k(SelReceiverModuleActivity.this, "已添加过").m23623s();
                        return;
                    }
                }
                SelReceiverModuleActivity.this.f71558m.addItem(group);
                return;
            }
            if (targetType == 1) {
                String json2 = history.getJson();
                if (C26117w.m106867s(json2)) {
                    return;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(json2, ContactPersonInfo.class);
                Iterator<ContactPersonInfo> it2 = SelReceiverModuleActivity.this.f71558m.list_person.iterator();
                while (it2.hasNext()) {
                    if (contactPersonInfo.equals(it2.next())) {
                        C6518a.m23606k(SelReceiverModuleActivity.this, "已添加过").m23623s();
                        return;
                    }
                }
                SelReceiverModuleActivity.this.f71558m.addItem(contactPersonInfo);
                return;
            }
            if (targetType == 3) {
                String json3 = history.getJson();
                if (C26117w.m106867s(json3)) {
                    return;
                }
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(json3, ContactsDepartmentInfo.class);
                ContactsDepartmentInfo contactsDepartmentInfoM139821q = C35187a.m139803v(SelReceiverModuleActivity.this).m139821q(contactsDepartmentInfo.getId());
                Iterator<ContactsDepartmentInfo> it3 = SelReceiverModuleActivity.this.f71558m.list_dept.iterator();
                while (it3.hasNext()) {
                    if (it3.next().getId().equals(contactsDepartmentInfo.getId())) {
                        C6518a.m23606k(SelReceiverModuleActivity.this, "已添加过").m23623s();
                        return;
                    }
                }
                if (contactsDepartmentInfo.getNoticeReceiveType() == 1) {
                    SelReceiverModuleActivity.this.f71558m.addItem(contactsDepartmentInfo);
                    return;
                } else {
                    if (contactsDepartmentInfoM139821q != null) {
                        SelReceiverModuleActivity.this.f71558m.addItem(contactsDepartmentInfo);
                        return;
                    }
                    C6518a.m23606k(SelReceiverModuleActivity.this, "部门已被删除").m23623s();
                    SelReceiverModuleActivity.this.f71547c.clear();
                    SelReceiverModuleActivity.this.m76961V5();
                    return;
                }
            }
            if (targetType == 6) {
                String json4 = history.getJson();
                if (C26117w.m106867s(json4)) {
                    return;
                }
                AttChatGroup attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(json4, AttChatGroup.class);
                Iterator<AttChatGroup> it4 = SelReceiverModuleActivity.this.f71558m.list_chat_group.iterator();
                while (it4.hasNext()) {
                    if (it4.next().getGroupId().equals(attChatGroup.getGroupId())) {
                        C6518a.m23606k(SelReceiverModuleActivity.this, "已添加过").m23623s();
                        return;
                    }
                }
                SelReceiverModuleActivity.this.f71558m.addItem(attChatGroup);
                return;
            }
            if (targetType == 4) {
                String json5 = history.getJson();
                if (C26117w.m106867s(json5)) {
                    return;
                }
                Clazz clazz = (Clazz) C41243d.m166798a().m107935r(json5, Clazz.class);
                Iterator<Clazz> it5 = SelReceiverModuleActivity.this.f71558m.list_clazz.iterator();
                while (it5.hasNext()) {
                    if (it5.next().courseid.equals(clazz.courseid)) {
                        C6518a.m23606k(SelReceiverModuleActivity.this, "已添加过").m23623s();
                        return;
                    }
                }
                SelReceiverModuleActivity.this.f71558m.addItem(clazz);
                return;
            }
            if (targetType == 7) {
                if (C26117w.m106867s(history.getJson())) {
                    return;
                }
                Iterator<NotifyHistory> it6 = history.getListReceverGroup().iterator();
                while (it6.hasNext()) {
                    m77000a(it6.next());
                }
                return;
            }
            if (targetType == 14 || targetType == 15) {
                String json6 = history.getJson();
                if (C26117w.m106867s(json6) || (commonReceiver = (CommonReceiver) C41243d.m166798a().m107935r(json6, CommonReceiver.class)) == null) {
                    return;
                }
                SelReceiverModuleActivity.this.f71558m.addItem(commonReceiver);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            Object itemAtPosition = adapterView.getItemAtPosition(i11);
            if (itemAtPosition instanceof NotifyHistory) {
                m77000a((NotifyHistory) itemAtPosition);
                SelReceiverModuleActivity.this.m76986L5();
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: A5 */
    private void m76949A5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71558m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71558m.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m76950C5() {
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        ArrayList arrayList = new ArrayList();
        Iterator<AttChatGroup> it = this.f71558m.list_chat_group.iterator();
        while (it.hasNext()) {
            AttChatGroup next = it.next();
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(next.getGroupId());
            conversationInfo.setTitle(next.getGroupName());
            conversationInfo.setType(2);
            arrayList.add(conversationInfo);
        }
        if (this.f71531Q == 1) {
            intent.putExtra("choiceModel", true);
        } else {
            intent.putExtra("choiceModel", false);
        }
        if (this.f71543a == C10883e.f36870n0) {
            intent.putExtra("onlyChoicePerson", true);
        } else {
            intent.putExtra("onlyChoicePerson", false);
        }
        intent.putExtra("showSelectAll", true);
        intent.putExtra("selectedItems", arrayList);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f71558m.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m76951E5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        if (this.f71557l == C10883e.f36851e) {
            intent.putExtra("title", getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
            intent.putExtra("choiceModel", true);
            intent.putExtra("onlyChoiceGroup", this.f71560o);
            intent.putExtra("onlyChoicePerson", this.f71559n);
            if (this.f71559n) {
                intent.putParcelableArrayListExtra("selectedItems", this.f71558m.getPersonList(0));
            }
            if (this.f71560o) {
                intent.putParcelableArrayListExtra("selectedGroupItems", this.f71558m.list_group);
            }
        } else {
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71558m.list_group);
            intent.putParcelableArrayListExtra("selectedItems", this.f71558m.getPersonList(0));
            intent.putParcelableArrayListExtra("fixedSelGroupItems", this.f71544a0);
            intent.putExtra("isClientChoose", true);
            if (this.f71532R == 1) {
                intent.putExtra("choiceModel", true);
                intent.putExtra("onlyChoicePerson", false);
            } else {
                intent.putExtra("onlyChoicePerson", true);
                intent.putExtra("choiceModel", false);
            }
            if (this.f71533S == 1) {
                intent.putExtra("choosePersonisShow", true);
            } else {
                intent.putExtra("choosePersonisShow", false);
            }
            intent.putExtra(C10883e.f36843a, C10883e.f36822F);
            intent.putExtra(C10883e.f36845b, this.f71543a);
        }
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m76952F5() {
        Intent intent = new Intent(this, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtra("selectedClazzItems", this.f71558m.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71558m.getPersonList(0));
        if (this.f71529P == 1) {
            intent.putExtra("choiceMode", true);
        } else {
            intent.putExtra("choiceMode", false);
        }
        if (this.f71533S == 1) {
            intent.putExtra("choosePersonisShow", true);
        } else {
            intent.putExtra("choosePersonisShow", false);
        }
        startActivityForResult(intent, 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G5 */
    public void m76953G5() {
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71558m.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71558m.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(C10883e.f36845b, this.f71543a);
        startActivityForResult(intent, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m76954H5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("isfollower", 1);
        bundle.putInt("checkAll", 1);
        ArrayList<ContactPersonInfo> personList = this.f71558m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, MyAttentionMember2OneFragment.class, bundle, 9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m76955I5() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("isAddMember", true);
        bundle.putBoolean("showSearchHeader", true);
        ArrayList<ContactPersonInfo> personList = this.f71558m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, PersonGroupFragment.class, bundle, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m76956J5() {
        if (this.f71557l == C10883e.f36851e) {
            m76985z5();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        int i11 = C10883e.f36869n;
        if (this.f71522I.optInt("multiple", 0) == 0) {
            i11 = C10883e.f36871o;
        } else if (this.f71522I.optInt("chooseDept", 0) == 1) {
            i11 = C10883e.f36867m;
        }
        bundle.putInt(C10883e.f36843a, i11);
        bundle.putParcelableArrayList("selectedItems", this.f71558m.getPersonList(0));
        C38006a.m156581c(this.f71540X);
        bundle.putParcelableArrayList("selectedDeptItems", this.f71558m.list_dept);
        C24182a.m98419c(this.f71541Y);
        bundle.putParcelableArrayList("selectFixChatGroupList", this.f71546b0);
        if (this.f71543a == C10883e.f36870n0 || this.f71516C0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromType", 0);
        bundle.putInt("fromNewGenericType", 1);
        bundle.putInt("showTeam", this.f71570y);
        bundle.putInt("showChatGroup", this.f71571z);
        bundle.putInt("showMyFollower", this.f71513A);
        bundle.putInt("showFollowerMy", this.f71514B);
        bundle.putInt("chooseChatGroup", this.f71531Q);
        bundle.putInt("choosePerson", this.f71533S);
        bundle.putBoolean("classChat", this.f71568w);
        bundle.putParcelable(C33665n.f128666z, this.f71558m);
        bundle.putBoolean("isClientChoose", true);
        C8107h.m31048c(this, AllContactNewFragment.class, bundle, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m76957K5() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71558m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71558m.getDepartmentList(false));
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        intent.putExtras(bundle);
        startActivityForResult(intent, 4);
    }

    /* renamed from: U5 */
    public static void m76960U5(Activity activity, Bundle data, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) SelReceiverModuleActivity.class);
        intent.putExtras(data);
        activity.startActivityForResult(intent, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m76961V5() {
        C40496a.m164886b().mo31222a(new C19504a(!MessageService.MSG_DB_COMPLETE.equals(this.f71555j) ? 1 : 0)).mo31205b(new C19513j());
    }

    /* renamed from: Y5 */
    private void m76964Y5() {
        this.f71551f.setOnHeaderClickListener(new C19512i());
    }

    /* renamed from: c6 */
    private void m76968c6() {
        this.f71565t.setVisibility(0);
        C24475h0 c24475h0 = this.f71567v;
        if ((c24475h0 != null ? c24475h0.getCount() : 0) == 0) {
            this.f71566u.f93338a.setVisibility(8);
            this.f71565t.setText(getString(C25727R.string.comment_done));
            this.f71565t.setClickable(false);
            this.f71565t.setTextColor(getResources().getColor(C24133R.color.normal_gray));
            return;
        }
        this.f71566u.f93338a.setVisibility(0);
        this.f71565t.setText(getString(C25727R.string.comment_done));
        this.f71565t.setClickable(true);
        this.f71565t.setTextColor(getResources().getColor(C24133R.color.normal_blue));
    }

    private void injectViews() {
        this.f71566u = new SelSearchPersonView(this);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        button.setVisibility(0);
        button.setOnClickListener(new ViewOnClickListenerC19511h());
        textView.setText(getString(C8207R.string.myfriend_addmember));
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f71565t = button2;
        button2.setOnClickListener(this);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvHistory);
        this.f71545b = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f71551f = new SelReceiverHeader(this);
        m76964Y5();
        if (this.f71557l == C10883e.f36851e) {
            this.f71551f.setData2(this.f71563r);
        } else {
            this.f71551f.setData(this.f71563r);
        }
        this.f71552g.setOnClickListener(this);
        this.f71545b.addHeaderView(this.f71552g);
        this.f71545b.addHeaderView(this.f71566u);
        this.f71545b.addHeaderView(this.f71551f);
        this.f71547c = new ArrayList();
        NotifyHistoryAdapter notifyHistoryAdapter = new NotifyHistoryAdapter(this, this.f71547c, this);
        this.f71549d = notifyHistoryAdapter;
        this.f71545b.setAdapter((BaseAdapter) notifyHistoryAdapter);
        this.f71545b.setOnItemClickListener(new C19515l(this, null));
        int i11 = C10883e.f36870n0;
        C24475h0 c24475h0 = new C24475h0(this, this.f71558m);
        this.f71567v = c24475h0;
        c24475h0.m100094i(1);
        this.f71567v.m100092g(this);
        this.f71566u.f93338a.setAdapter((ListAdapter) this.f71567v);
        m76968c6();
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f71562q = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m76983x5() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 0);
        ArrayList<ContactPersonInfo> personList = this.f71558m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        intent.putParcelableArrayListExtra("selectedItems", personList);
        startActivityForResult(intent, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m76984y5() {
        Intent intent = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
        intent.putExtra("selectedClazzItems", this.f71558m.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71558m.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* renamed from: z5 */
    private void m76985z5() {
        if (this.f71559n) {
            Intent intent = new Intent(this, (Class<?>) AddPersonGroupMemberActivity.class);
            intent.putExtra("falg", 101);
            PersonGroup personGroup = new PersonGroup();
            personGroup.setId(0);
            personGroup.setName("111");
            intent.putExtra("personGroup", personGroup);
            intent.putExtra("addPerson", true);
            startActivityForResult(intent, 9816);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", false);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("pid", "");
        bundle.putString("from", "addGroupMember");
        bundle.putBoolean("onlyChoicePerson", this.f71559n);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("fromNote", 5);
        SelPersonInfo selPersonInfo = this.f71558m;
        ArrayList<? extends Parcelable> arrayList = selPersonInfo != null ? selPersonInfo.list_dept : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        bundle.putParcelableArrayList("selectedDeptItems", arrayList);
        C38006a.m156581c(new ArrayList());
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 9817);
    }

    /* renamed from: L5 */
    public final void m76986L5() {
        Intent intent = new Intent();
        C24475h0 c24475h0 = this.f71567v;
        ArrayList<Parcelable> arrayListM100089c = c24475h0 != null ? c24475h0.m100089c() : null;
        if (arrayListM100089c != null && !arrayListM100089c.isEmpty()) {
            for (int i11 = 0; i11 < arrayListM100089c.size(); i11++) {
                this.f71558m.addItem(arrayListM100089c.get(i11));
            }
        }
        intent.putExtra(C33665n.f128666z, this.f71558m);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: O5 */
    public final ArrayList<ContactsDepartmentInfo> m76987O5(ArrayList<ContactsDepartmentInfo> tempSelectedDeptItems) {
        ArrayList<ContactsDepartmentInfo> arrayList = new ArrayList<>();
        if (tempSelectedDeptItems != null && tempSelectedDeptItems.size() != 0) {
            ArrayList<ContactsDepartmentInfo> arrayList2 = this.f71541Y;
            if (arrayList2 == null || arrayList2.size() == 0) {
                return tempSelectedDeptItems;
            }
            Iterator<ContactsDepartmentInfo> it = tempSelectedDeptItems.iterator();
            while (it.hasNext()) {
                ContactsDepartmentInfo next = it.next();
                if (!this.f71541Y.contains(next)) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24475h0.b
    /* renamed from: P */
    public void mo76988P(Object item) {
        if (item == null) {
            return;
        }
        this.f71558m.removeItem(item);
        m76996b6();
        this.f71567v.m100091e(item);
        m76968c6();
    }

    /* renamed from: P5 */
    public final JSONObject m76989P5(ContactPersonInfo person) {
        if (person == null || C26117w.m106865q(person.getPuid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getPuid());
            jSONObject.put(C13436b.f46171h, person.getUname());
            jSONObject.put("name", person.getName());
            jSONObject.put("email", person.getEmail());
            jSONObject.put("phone", person.getPhone());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: R5 */
    public final ArrayList<Parcelable> m76990R5(boolean isPerson, boolean isDept, boolean isChatGroup, boolean isGroup) {
        ArrayList<Parcelable> arrayListM100089c = this.f71567v.m100089c();
        if (!C33960f.m137131g(arrayListM100089c)) {
            Iterator<Parcelable> it = arrayListM100089c.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if ((next instanceof ContactPersonInfo) && isPerson) {
                    it.remove();
                } else if ((next instanceof ContactsDepartmentInfo) && isDept) {
                    it.remove();
                } else if ((next instanceof AttChatGroup) && isChatGroup) {
                    it.remove();
                } else if ((next instanceof Group) && isGroup) {
                    it.remove();
                }
            }
        }
        return arrayListM100089c;
    }

    /* renamed from: T5 */
    public final void m76991T5() {
        if (TextUtils.isEmpty(this.f71564s)) {
            this.f71563r.add(getString(C8207R.string.pcenter_message_root_contacts));
            this.f71563r.add(getString(C8207R.string.notice_recipient_organization));
            this.f71563r.add(getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
            this.f71563r.add(getString(C8207R.string.pcenter_contents_myCourse));
        } else {
            try {
                JSONObject jSONObject = new JSONObject(this.f71564s);
                this.f71522I = jSONObject;
                this.f71538W = jSONObject.optInt("showContact", 0);
                this.f71536V = this.f71522I.optInt("showStructures", 0);
                this.f71570y = this.f71522I.optInt("showTeam", 0);
                this.f71535U = this.f71522I.optInt("showCourse", 0);
                this.f71534T = this.f71522I.optInt("showGroup", 0);
                this.f71571z = this.f71522I.optInt("showChatGroup", 0);
                this.f71513A = this.f71522I.optInt("showMyFollower", 0);
                this.f71514B = this.f71522I.optInt("showFollowerMy", 0);
                if (this.f71538W == 1) {
                    this.f71563r.add(getString(C8207R.string.pcenter_message_root_contacts));
                }
                if (this.f71536V == 1) {
                    this.f71563r.add(getString(C8207R.string.notice_recipient_organization));
                }
                if (this.f71535U == 1) {
                    this.f71563r.add(getString(C8207R.string.pcenter_contents_myCourse));
                }
                if (this.f71534T == 1) {
                    this.f71563r.add(getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
                }
                this.f71527N = this.f71522I.optInt("chooseUnit", 0);
                this.f71528O = this.f71522I.optInt("chooseDept", 0);
                this.f71529P = this.f71522I.optInt("chooseClazz", 0);
                this.f71531Q = this.f71522I.optInt("chooseChatGroup", 0);
                this.f71532R = this.f71522I.optInt("chooseGroup", 0);
                this.f71533S = this.f71522I.optInt("choosePerson", 0);
                this.f71515C = this.f71522I.optInt("multiple", 0);
                this.f71517D = this.f71522I.optInt("functionalDept", 0);
                this.f71518E = this.f71522I.optInt("isShowSelAll", 0);
                this.f71519F = this.f71522I.optString("fid", "");
                this.f71520G = this.f71522I.optString("name", "");
                this.f71521H = this.f71522I.optString(Constants.KEY_SERVICE_ID, "");
                this.f71523J = this.f71522I.optString("departmentId", "");
                this.f71524K = this.f71522I.optString("bbsid", "");
                this.f71525L = this.f71522I.optString("courseId", "");
                this.f71526M = this.f71522I.optString("classId", "");
                m76993X5();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        this.f71550e = new C33653b(this);
        injectViews();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0141  */
    /* renamed from: W5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76992W5(JSONObject jsonObject) {
        boolean z11;
        ArrayList arrayList;
        boolean z12;
        Intent intent;
        Intent intent2 = new Intent(this, (Class<?>) ChooseContactsPersonnelActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("NEWJSP", 1);
        int iOptInt = jsonObject.optInt("multiple", 0);
        int iOptInt2 = jsonObject.optInt("chooseDept", 0);
        int iOptInt3 = jsonObject.optInt("isShowSelAll", 0);
        boolean z13 = iOptInt == 1;
        boolean z14 = iOptInt2 == 1;
        int iOptInt4 = jsonObject.optInt("deptType", 0);
        int iOptInt5 = jsonObject.optInt("functionalDept", 0);
        bundle.putParcelableArrayList("selectedItems", this.f71558m.getPersonList(0));
        C38006a.m156581c(this.f71540X);
        bundle.putParcelableArrayList("selectedDeptItems", this.f71558m.list_dept);
        C24182a.m98419c(this.f71541Y);
        bundle.putBoolean("isClientChoose", true);
        JSONArray jSONArrayOptJSONArray = jsonObject.optJSONArray("chatIds");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList();
            int i11 = 0;
            while (i11 < jSONArrayOptJSONArray.length()) {
                int iOptInt6 = jSONArrayOptJSONArray.optInt(i11);
                boolean z15 = z13;
                ConversationInfo conversationInfo = new ConversationInfo();
                conversationInfo.setId(iOptInt6 + "");
                arrayList.add(conversationInfo);
                i11++;
                z13 = z15;
            }
            z11 = z13;
        } else {
            z11 = z13;
            arrayList = null;
        }
        int iOptInt7 = jsonObject.optInt("showChatGroup", 0);
        boolean z16 = z14;
        int iOptInt8 = jsonObject.optInt("chooseChatGroup", 0);
        int iOptInt9 = jsonObject.optInt("choosePerson", 1);
        ArrayList arrayList2 = arrayList;
        if (iOptInt4 != 2) {
            z12 = true;
            if (iOptInt4 != 1) {
                bundle.putBoolean("onlyChoicePerson", false);
            }
            int i12 = C10883e.f36869n;
            if (z11) {
                i12 = C10883e.f36871o;
            } else if (z16) {
                i12 = C10883e.f36867m;
            }
            bundle.putString("fid_mu", jsonObject.optString("fid", ""));
            bundle.putString("topTitle", jsonObject.optString("fidName", ""));
            bundle.putString(Constants.KEY_SERVICE_ID, jsonObject.optString(Constants.KEY_SERVICE_ID, ""));
            bundle.putInt("functionalDept", iOptInt5);
            bundle.putInt(C10883e.f36843a, i12);
            bundle.putInt("showChatGroup", iOptInt7);
            bundle.putInt("chooseChatGroup", iOptInt8);
            bundle.putInt("choosePerson", iOptInt9);
            bundle.putInt("isShowSelAll", iOptInt3);
            if (arrayList2 != null || arrayList2.isEmpty()) {
                intent = intent2;
            } else {
                intent = intent2;
                intent.putExtra("selectedChatItems", arrayList2);
            }
            intent.putExtras(bundle);
            startActivityForResult(intent, 2);
        }
        z12 = true;
        bundle.putBoolean("onlyChoicePerson", z12);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        int i122 = C10883e.f36869n;
        if (z11) {
        }
        bundle.putString("fid_mu", jsonObject.optString("fid", ""));
        bundle.putString("topTitle", jsonObject.optString("fidName", ""));
        bundle.putString(Constants.KEY_SERVICE_ID, jsonObject.optString(Constants.KEY_SERVICE_ID, ""));
        bundle.putInt("functionalDept", iOptInt5);
        bundle.putInt(C10883e.f36843a, i122);
        bundle.putInt("showChatGroup", iOptInt7);
        bundle.putInt("chooseChatGroup", iOptInt8);
        bundle.putInt("choosePerson", iOptInt9);
        bundle.putInt("isShowSelAll", iOptInt3);
        if (arrayList2 != null) {
            intent = intent2;
        }
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    /* renamed from: X5 */
    public final void m76993X5() {
        try {
            JSONObject jSONObject = new JSONObject(this.f71522I.optString("dataList", ""));
            if (jSONObject.has("personList")) {
                this.f71540X = (ArrayList) new Gson().m107936s(jSONObject.getString("personList"), new C19505b().m2969g());
            } else {
                this.f71540X = new ArrayList<>();
            }
            if (jSONObject.has("deptList")) {
                this.f71541Y = (ArrayList) new Gson().m107936s(jSONObject.getString("deptList"), new C19506c().m2969g());
            } else {
                this.f71541Y = new ArrayList<>();
            }
            if (jSONObject.has("clazzList")) {
                this.f71542Z = (ArrayList) new Gson().m107936s(jSONObject.getString("clazzList"), new C19507d().m2969g());
            } else {
                this.f71542Z = new ArrayList<>();
            }
            if (jSONObject.has("groupList")) {
                this.f71544a0 = (ArrayList) new Gson().m107936s(jSONObject.getString("groupList"), new C19508e().m2969g());
            } else {
                this.f71544a0 = new ArrayList<>();
            }
            if (jSONObject.has("chatGroupList")) {
                ArrayList arrayList = (ArrayList) new Gson().m107936s(jSONObject.getString("chatGroupList"), new C19509f().m2969g());
                if (!C33960f.m137131g(arrayList)) {
                    this.f71546b0 = new ArrayList<>();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        SelChatGroupInfo selChatGroupInfo = (SelChatGroupInfo) it.next();
                        AttChatGroup attChatGroup = new AttChatGroup();
                        attChatGroup.setGroupId(selChatGroupInfo.getId());
                        attChatGroup.setGroupName(selChatGroupInfo.getName());
                        attChatGroup.setListPic(selChatGroupInfo.getAvatar());
                        this.f71546b0.add(attChatGroup);
                    }
                }
            } else {
                this.f71546b0 = new ArrayList<>();
            }
            if (jSONObject.has("structureList")) {
                this.f71548c0 = (ArrayList) new Gson().m107936s(jSONObject.getString("structureList"), new C19510g().m2969g());
            } else {
                this.f71548c0 = new ArrayList<>();
            }
        } catch (Exception unused) {
            if (this.f71540X == null) {
                this.f71540X = new ArrayList<>();
            }
            if (this.f71541Y == null) {
                this.f71541Y = new ArrayList<>();
            }
            if (this.f71542Z == null) {
                this.f71542Z = new ArrayList<>();
            }
            if (this.f71544a0 == null) {
                this.f71544a0 = new ArrayList<>();
            }
            if (this.f71546b0 == null) {
                this.f71546b0 = new ArrayList<>();
            }
            if (this.f71548c0 == null) {
                this.f71548c0 = new ArrayList<>();
            }
        }
    }

    /* renamed from: Z5 */
    public final void m76994Z5(Intent data) {
        int size;
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
        ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedPersonItems");
        if (parcelableArrayListExtra2 == null || parcelableArrayListExtra2.size() <= 0) {
            size = 0;
        } else {
            this.f71558m.setPersonList(parcelableArrayListExtra2, 0);
            size = parcelableArrayListExtra2.size();
        }
        if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
            size = parcelableArrayListExtra.size();
            if (!C33960f.m137131g(this.f71558m.list_chat_group)) {
                this.f71558m.list_chat_group.clear();
            }
            Iterator it = parcelableArrayListExtra.iterator();
            while (it.hasNext()) {
                ConversationInfo conversationInfo = (ConversationInfo) it.next();
                AttChatGroup attChatGroup = new AttChatGroup();
                if (conversationInfo.getId() != null && conversationInfo.getId().length() != 0) {
                    attChatGroup.setGroupId(conversationInfo.getId());
                }
                if (conversationInfo.getTitle() != null && conversationInfo.getTitle().length() != 0) {
                    attChatGroup.setGroupName(conversationInfo.getTitle());
                }
                if (conversationInfo.getListPic() != null && !conversationInfo.getListPic().isEmpty()) {
                    attChatGroup.setListPic(new ArrayList<>(conversationInfo.getListPic()));
                }
                this.f71558m.addItem(attChatGroup);
            }
            this.f71567v.m100093h(m76990R5(false, false, true, false));
        }
        if (size != 0) {
            m76996b6();
        } else {
            this.f71551f.m77575e();
        }
    }

    /* renamed from: a6 */
    public final void m76995a6() {
        C6335d.m22919d().m23008u().mo22935D("submitAddCourseMember");
        SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = this.f71558m.list_person;
        if (arrayListObj == null || arrayListObj.isEmpty() || TextUtils.isEmpty(this.f71525L)) {
            return;
        }
        if (this.f71539W0 == null) {
            this.f71539W0 = getSupportLoaderManager();
        }
        this.f71539W0.destroyLoader(23);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<ContactPersonInfo> it = arrayListObj.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM76989P5 = m76989P5(it.next());
                if (jSONObjectM76989P5 != null) {
                    jSONArray.put(jSONObjectM76989P5);
                }
            }
            ContactPersonInfo contactPersonInfo = arrayListObj.get(0);
            if (contactPersonInfo.getCata() == 1 || contactPersonInfo.getCata() == 16) {
                this.f71537V0 = false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            String string = jSONObject.toString();
            HashMap map = new HashMap();
            map.put("classId", this.f71526M);
            map.put("courseId", this.f71525L);
            map.put("memberType", this.f71530P0 + "");
            map.put("needVerification", this.f71537V0 + "");
            map.put("memberInfo", string);
            String strM87060g = this.f71537V0 ? C21883s.m87060g() : C21883s.m87045f();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87060g);
            this.f71539W0.initLoader(23, bundle, new C19514k(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b6 */
    public final void m76996b6() {
        SelPersonInfo selPersonInfo = this.f71558m;
        if (selPersonInfo != null) {
            SelPersonInfo.ArrayListObj<ContactPersonInfo> arrayListObj = selPersonInfo.list_person;
            SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj2 = selPersonInfo.list_dept;
            SelPersonInfo.ArrayListObj<Clazz> arrayListObj3 = selPersonInfo.list_clazz;
            SelPersonInfo.ArrayListObj<Group> arrayListObj4 = selPersonInfo.list_group;
        }
        this.f71567v.notifyDataSetChanged();
        m76968c6();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: g2 */
    public void mo74801g2(NotifyHistory history) {
        this.f71545b.m107220N();
        this.f71550e.m136025g(history);
        this.f71547c.clear();
        m76961V5();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: i4 */
    public void mo74802i4(NotifyHistory notifyHistory) {
        this.f71545b.m107220N();
        this.f71547c.clear();
        m76961V5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int size;
        int size2;
        int size3;
        int size4;
        int size5;
        super.onActivityResult(requestCode, resultCode, data);
        int i11 = 1;
        int size6 = 0;
        if (requestCode == 2 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList<ContactsDepartmentInfo> arrayListM76987O5 = m76987O5(data.getParcelableArrayListExtra("selectedDeptItems"));
            if (parcelableArrayListExtra != null || arrayListM76987O5 != null) {
                if (parcelableArrayListExtra != null) {
                    this.f71558m.setPersonList(parcelableArrayListExtra, 0);
                    this.f71567v.m100093h(m76990R5(true, false, false, false));
                    size5 = parcelableArrayListExtra.size();
                } else {
                    size5 = 0;
                }
                if (arrayListM76987O5 != null) {
                    if (!C33960f.m137131g(this.f71558m.list_dept)) {
                        this.f71558m.list_dept.clear();
                    }
                    this.f71558m.setDepartmentInfoList(arrayListM76987O5, true);
                    this.f71567v.m100093h(m76990R5(false, true, false, false));
                    size5 += arrayListM76987O5.size();
                }
                if (size5 != 0) {
                    m76996b6();
                    return;
                } else {
                    this.f71551f.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 4 && data != null && resultCode == -1) {
            if (data.getIntExtra("requestSign", 0) == 1) {
                m76994Z5(data);
                return;
            }
            ArrayList<ContactPersonInfo> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra2 == null) {
                parcelableArrayListExtra2 = C38006a.m156580b(true);
            }
            ArrayList<ContactsDepartmentInfo> arrayListM76987O52 = m76987O5(data.getParcelableArrayListExtra("selectedDeptItems"));
            if (parcelableArrayListExtra2 != null || arrayListM76987O52 != null) {
                if (parcelableArrayListExtra2 != null) {
                    this.f71558m.setPersonList(parcelableArrayListExtra2, 0);
                    this.f71567v.m100093h(m76990R5(true, false, false, false));
                    size4 = parcelableArrayListExtra2.size();
                } else {
                    size4 = 0;
                }
                if (arrayListM76987O52 != null) {
                    if (!C33960f.m137131g(this.f71558m.list_dept)) {
                        this.f71558m.list_dept.clear();
                    }
                    this.f71558m.setDepartmentInfoList(arrayListM76987O52, false);
                    this.f71567v.m100093h(m76990R5(false, true, false, false));
                    size4 += arrayListM76987O52.size();
                }
                if (size4 != 0) {
                    m76996b6();
                    return;
                } else {
                    this.f71551f.m77575e();
                    return;
                }
            }
            return;
        }
        int i12 = 3;
        if (requestCode == 1 && data != null && resultCode == -1) {
            if (this.f71557l == C10883e.f36851e) {
                if (this.f71559n) {
                    i11 = 3;
                }
                data.putExtra("isFromGroup", i11);
                setResult(-1, data);
                finish();
                return;
            }
            ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra3 == null) {
                parcelableArrayListExtra3 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra4 != null) {
                this.f71558m.list_group.clear();
                this.f71558m.list_group.addAll(parcelableArrayListExtra4);
                this.f71567v.m100093h(m76990R5(false, false, false, true));
                size3 = parcelableArrayListExtra4.size();
            } else {
                size3 = 0;
            }
            if (parcelableArrayListExtra3 != null) {
                this.f71558m.setPersonList(parcelableArrayListExtra3, 0);
                size3 += parcelableArrayListExtra3.size();
            }
            if (size3 != 0) {
                m76996b6();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 3 && data != null) {
            ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedClazzItems");
            if (parcelableArrayListExtra6 != null) {
                this.f71558m.list_clazz.clear();
                this.f71558m.list_clazz.addAll(parcelableArrayListExtra6);
                size2 = parcelableArrayListExtra6.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra5 != null) {
                this.f71558m.setPersonList(parcelableArrayListExtra5, 0);
                size2 += parcelableArrayListExtra5.size();
            }
            if (size2 != 0) {
                m76996b6();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 5 && data != null) {
            ArrayList parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra7 != null) {
                this.f71558m.setPersonList(parcelableArrayListExtra7, 0);
                size6 = parcelableArrayListExtra7.size();
            }
            if (size6 != 0) {
                finish();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 6 && data != null && resultCode == -1) {
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra10 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (this.f71557l == C10883e.f36851e) {
                if (this.f71559n && parcelableArrayListExtra8 != null) {
                    C38006a.m156581c(parcelableArrayListExtra8);
                }
                if (this.f71560o) {
                    i12 = 5;
                }
                data.putExtra("isFromGroup", i12);
                setResult(-1, data);
                finish();
                return;
            }
            if (parcelableArrayListExtra8 != null || parcelableArrayListExtra10 != null) {
                if (parcelableArrayListExtra8 != null) {
                    this.f71558m.setPersonList(parcelableArrayListExtra8, 0);
                    size = parcelableArrayListExtra8.size();
                } else {
                    size = 0;
                }
                if (parcelableArrayListExtra9 != null) {
                    this.f71558m.setDepartmentInfoList(parcelableArrayListExtra9, false);
                    size += parcelableArrayListExtra9.size();
                }
                if (parcelableArrayListExtra10 != null) {
                    this.f71558m.list_group.clear();
                    this.f71558m.list_group.addAll(parcelableArrayListExtra10);
                    size += parcelableArrayListExtra10.size();
                }
                if (size != 0) {
                    m76996b6();
                    return;
                } else {
                    this.f71551f.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 7 && resultCode == -1 && data != null) {
            m76994Z5(data);
            return;
        }
        if (requestCode == 8 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f71558m.setPersonList(arrayListM156580b, 0);
                size6 = arrayListM156580b.size();
            }
            if (size6 != 0) {
                finish();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 9 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b2 = C38006a.m156580b(true);
            if (arrayListM156580b2 != null) {
                this.f71558m.setPersonList(arrayListM156580b2, 0);
                size6 = arrayListM156580b2.size();
            }
            if (size6 != 0) {
                finish();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 10 && data != null) {
            ArrayList parcelableArrayListExtra11 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra11 != null) {
                this.f71558m.setPersonList(parcelableArrayListExtra11, 0);
                size6 = parcelableArrayListExtra11.size();
            }
            if (size6 != 0) {
                finish();
                return;
            } else {
                this.f71551f.m77575e();
                return;
            }
        }
        if (requestCode == 9817) {
            if (resultCode == -1 && data != null) {
                data.putExtra("isFromGroup", 4);
                setResult(-1, data);
                finish();
                return;
            }
            return;
        }
        if (requestCode == 9816 && resultCode == -1) {
            Intent intent = new Intent();
            intent.putExtra("isFromGroup", 3);
            setResult(-1, intent);
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71552g) {
            Intent intent = new Intent(this, (Class<?>) SearchReceiverActivity.class);
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            ArrayList<ContactPersonInfo> personList = this.f71558m.getPersonList(0);
            extras.putInt("selCount", personList.size());
            C38006a.m156581c(personList);
            if (this.f71557l == C10883e.f36851e) {
                extras.putInt(C10883e.f36843a, C10883e.f36851e);
                extras.putInt("fromNote", 5);
            } else {
                extras.putInt(C10883e.f36843a, C10883e.f36825I);
                extras.putInt("mFrom", this.f71543a);
                extras.putInt("fromNotice", 1);
            }
            extras.putBoolean("isManagerGroup", this.f71556k);
            extras.putBoolean("showContacts", true);
            extras.putBoolean("choiceModel", true);
            intent.putExtras(extras);
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71558m.list_group);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f71558m.list_dept);
            startActivityForResult(intent, 6);
            C24169d.m98307S(this).m98365h0(null);
        } else if (v11 == this.f71565t) {
            if (this.f71516C0) {
                m76995a6();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            m76986L5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_sel_receiver);
        this.f71569x = this;
        Parcelable parcelableExtra = getIntent().getParcelableExtra(C33665n.f128666z);
        if (parcelableExtra != null) {
            this.f71558m = (SelPersonInfo) parcelableExtra;
        }
        this.f71552g = (SearchBar) getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71554i = C22775j0.m91367f(getBaseContext(), "rights", "500");
        this.f71555j = C22775j0.m91367f(getBaseContext(), "sendCandidate_xr", "0");
        if (getIntent() != null) {
            this.f71543a = getIntent().getIntExtra("mFrom", 0);
            this.f71557l = getIntent().getIntExtra(C10883e.f36843a, 0);
            this.f71559n = getIntent().getBooleanExtra("onlyChoicePerson", false);
            this.f71560o = getIntent().getBooleanExtra("onlyChoiceGroup", false);
            this.f71561p = getIntent().getIntExtra("noticeType", 0);
            this.f71564s = getIntent().getStringExtra("jsonValue");
            this.f71568w = getIntent().getBooleanExtra("classChat", false);
            boolean booleanExtra = getIntent().getBooleanExtra("fromCourseAddMember", false);
            this.f71516C0 = booleanExtra;
            if (booleanExtra) {
                this.f71530P0 = getIntent().getIntExtra("memberType", -1);
            }
        }
        m76991T5();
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
}
