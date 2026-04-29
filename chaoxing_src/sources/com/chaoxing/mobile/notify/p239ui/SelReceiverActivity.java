package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.p217ui.MyChatGroupsActivity;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.p229ui.SelClazzReceiverActivity;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.C19071k;
import com.chaoxing.mobile.notify.InterfaceC19019a;
import com.chaoxing.mobile.notify.NotifyHistory;
import com.chaoxing.mobile.notify.NotifyHistoryAdapter;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverDataInfo;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverInfo;
import com.chaoxing.mobile.notify.bean.NoticeRecentlyHistoryInfo;
import com.chaoxing.mobile.notify.viewmodel.NoticeViewModel;
import com.chaoxing.mobile.notify.widget.SelReceiverHeader;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24157d;
import com.chaoxing.study.contacts.bean.C24158e;
import com.chaoxing.study.contacts.bean.ContactRoleInfo;
import com.chaoxing.study.contacts.bean.RoleGroupInfo;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.p267ui.AddGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AddPersonGroupMemberActivity;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.AttentionMemberActivity;
import com.chaoxing.study.contacts.p267ui.ChooseAllContactPersonnelFragment;
import com.chaoxing.study.contacts.p267ui.ChooseContactsPersonnelActivity;
import com.chaoxing.study.contacts.p267ui.MyAttentionMember2OneFragment;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.google.gson.JsonSyntaxException;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33653b;
import hk.C33665n;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.message.MessageService;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p693js.C35187a;
import p740le.C37446k;
import p790ns.C38006a;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelReceiverActivity extends BaseActivity implements View.OnClickListener, NotifyHistoryAdapter.InterfaceC19017d {

    /* renamed from: J */
    public static final int f71395J = 1;

    /* renamed from: K */
    public static final int f71396K = 2;

    /* renamed from: L */
    public static final int f71397L = 3;

    /* renamed from: M */
    public static final int f71398M = 4;

    /* renamed from: N */
    public static final int f71399N = 5;

    /* renamed from: O */
    public static final int f71400O = 6;

    /* renamed from: P */
    public static final int f71401P = 7;

    /* renamed from: Q */
    public static final int f71402Q = 8;

    /* renamed from: R */
    public static final int f71403R = 9;

    /* renamed from: S */
    public static final int f71404S = 10;

    /* renamed from: T */
    public static final int f71405T = 9816;

    /* renamed from: U */
    public static final int f71406U = 9817;

    /* renamed from: V */
    public static final int f71407V = 65299;

    /* renamed from: A */
    public int f71408A;

    /* renamed from: B */
    public int f71409B;

    /* renamed from: C */
    public int f71410C;

    /* renamed from: D */
    public Context f71411D;

    /* renamed from: F */
    public View f71413F;

    /* renamed from: G */
    public NoticeViewModel f71414G;

    /* renamed from: H */
    public int f71415H;

    /* renamed from: a */
    public int f71417a;

    /* renamed from: b */
    public String[] f71418b;

    /* renamed from: c */
    public SwipeListView f71419c;

    /* renamed from: d */
    public ArrayList f71420d;

    /* renamed from: e */
    public NotifyHistoryAdapter f71421e;

    /* renamed from: f */
    public C33653b f71422f;

    /* renamed from: g */
    public SelReceiverHeader f71423g;

    /* renamed from: h */
    public SearchBar f71424h;

    /* renamed from: i */
    public String f71425i;

    /* renamed from: j */
    public String f71426j;

    /* renamed from: k */
    public boolean f71427k;

    /* renamed from: l */
    public int f71428l;

    /* renamed from: n */
    public boolean f71430n;

    /* renamed from: o */
    public boolean f71431o;

    /* renamed from: p */
    public boolean f71432p;

    /* renamed from: q */
    public boolean f71433q;

    /* renamed from: r */
    public boolean f71434r;

    /* renamed from: s */
    public boolean f71435s;

    /* renamed from: t */
    public String f71436t;

    /* renamed from: u */
    public String f71437u;

    /* renamed from: v */
    public String f71438v;

    /* renamed from: w */
    public String f71439w;

    /* renamed from: x */
    public int f71440x;

    /* renamed from: y */
    public int f71441y;

    /* renamed from: z */
    public int f71442z;

    /* renamed from: m */
    public SelPersonInfo f71429m = new SelPersonInfo();

    /* renamed from: E */
    public final Handler f71412E = new Handler(Looper.getMainLooper());

    /* renamed from: I */
    public final String f71416I = getClass().getSimpleName();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$a */
    public class C19484a extends C2815a<ArrayList<NotifyHistory>> {
        public C19484a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$b */
    public class C19485b implements InterfaceC40499d<Boolean> {
        public C19485b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean isFinish) {
            if (isFinish.booleanValue()) {
                SelReceiverActivity.this.finish();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22909i(SelReceiverActivity.this.f71416I, " tr== " + tr2.getMessage());
            SelReceiverActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$c */
    public class C19486c implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f71445a;

        /* renamed from: b */
        public final /* synthetic */ List f71446b;

        public C19486c(final NotifyHistory val$history, final List val$recentReceivers) {
            this.f71445a = val$history;
            this.f71446b = val$recentReceivers;
        }

        /* renamed from: a */
        public Boolean m76906a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(SelReceiverActivity.this.m76891m6(this.f71445a, (NoticeRecentReceiverInfo) this.f71446b.get(0), false));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM76906a = m76906a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM76906a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$d */
    public class C19487d implements InterfaceC40499d<NoticeRecentlyHistoryInfo> {

        /* renamed from: a */
        public final /* synthetic */ List f71448a;

        /* renamed from: b */
        public final /* synthetic */ NotifyHistory f71449b;

        public C19487d(final List val$recentReceivers, final NotifyHistory val$notifyHistory) {
            this.f71448a = val$recentReceivers;
            this.f71449b = val$notifyHistory;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeRecentlyHistoryInfo historyInfo) {
            if (historyInfo == null) {
                return;
            }
            List<NoticeRecentReceiverInfo> listExist = historyInfo.getListExist();
            List<NoticeRecentReceiverInfo> listAbsent = historyInfo.getListAbsent();
            if (listAbsent.isEmpty()) {
                SelReceiverActivity.this.finish();
                return;
            }
            if (listAbsent.size() == this.f71448a.size()) {
                SelReceiverActivity.this.m76898t6(this.f71449b);
                SelReceiverActivity.this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.e1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6518a.m23606k(C6759c.m24570a(), "当前部门不存在或人数为0").m23623s();
                    }
                }, 100L);
                return;
            }
            SelReceiverActivity.this.m76898t6(this.f71449b);
            SelReceiverActivity.this.m76892n6(this.f71449b, C19071k.m75059a(SelReceiverActivity.this.f71411D).m75061c(listExist));
            SelReceiverActivity.this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.f1
                @Override // java.lang.Runnable
                public final void run() {
                    C6518a.m23606k(C6759c.m24570a(), "当前部门不存在或人数为0").m23623s();
                }
            }, 100L);
            SelReceiverActivity.this.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6335d.m22919d().m23008u().mo22909i(SelReceiverActivity.this.f71416I, " tr== " + tr2.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$e */
    public class C19488e implements InterfaceC40498c<NoticeRecentlyHistoryInfo> {

        /* renamed from: a */
        public final /* synthetic */ List f71451a;

        /* renamed from: b */
        public final /* synthetic */ NotifyHistory f71452b;

        public C19488e(final List val$recentReceivers, final NotifyHistory val$notifyHistory) {
            this.f71451a = val$recentReceivers;
            this.f71452b = val$notifyHistory;
        }

        /* renamed from: a */
        public NoticeRecentlyHistoryInfo m76910a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            NoticeRecentlyHistoryInfo noticeRecentlyHistoryInfo = new NoticeRecentlyHistoryInfo();
            for (NoticeRecentReceiverInfo noticeRecentReceiverInfo : this.f71451a) {
                if (SelReceiverActivity.this.m76891m6(this.f71452b, noticeRecentReceiverInfo, true)) {
                    arrayList.add(noticeRecentReceiverInfo);
                } else {
                    arrayList2.add(noticeRecentReceiverInfo);
                }
            }
            noticeRecentlyHistoryInfo.setListExist(arrayList);
            noticeRecentlyHistoryInfo.setListAbsent(arrayList2);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeRecentlyHistoryInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeRecentlyHistoryInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeRecentlyHistoryInfo noticeRecentlyHistoryInfoM76910a = m76910a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeRecentlyHistoryInfoM76910a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$f */
    public class C19489f implements Observer<C32518b<TData<NoticeRecentReceiverDataInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f71454a;

        public C19489f(final NotifyHistory val$history) {
            this.f71454a = val$history;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoticeRecentReceiverDataInfo>> response) {
            TData<NoticeRecentReceiverDataInfo> tData;
            if (response.m132376g() && (tData = response.f125855c) != null) {
                if (tData.getResult() == 1) {
                    NoticeRecentReceiverDataInfo data = tData.getData();
                    List<NotifyHistory> addResult = data.getAddResult();
                    List<NotifyHistory> delResult = data.getDelResult();
                    if (!C33960f.m137131g(addResult)) {
                        Iterator<NotifyHistory> it = addResult.iterator();
                        while (it.hasNext()) {
                            SelReceiverActivity.this.f71422f.m136025g(it.next());
                        }
                    }
                    if (!C33960f.m137131g(delResult)) {
                        for (NotifyHistory notifyHistory : delResult) {
                            SelReceiverActivity.this.f71422f.m136020b(this.f71454a.getPuid(), notifyHistory.getId(), notifyHistory.getUuid(), this.f71454a.getSourceType());
                        }
                    }
                    SelReceiverActivity.this.f71420d.clear();
                    if (SelReceiverActivity.this.f71428l != C10883e.f36851e) {
                        SelReceiverActivity.this.m76833A6();
                        return;
                    }
                    return;
                }
                if (tData.getResult() == 0) {
                    C6335d.m22919d().m23008u().mo22909i(SelReceiverActivity.this.f71416I, " getResult() == 0 " + tData.getErrorMsg());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$g */
    public class C19490g implements Observer<C32518b<TData<List<NotifyHistory>>>> {
        public C19490g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<List<NotifyHistory>>> response) {
            TData<List<NotifyHistory>> tData;
            if (response.m132376g() && (tData = response.f125855c) != null) {
                if (tData.getResult() == 1) {
                    List<NotifyHistory> data = tData.getData();
                    if (!C33960f.m137131g(data)) {
                        SelReceiverActivity.this.m76897s6(data);
                        return;
                    } else {
                        SelReceiverActivity.this.f71421e.notifyDataSetChanged();
                        return;
                    }
                }
                if (tData.getResult() == 0) {
                    C6335d.m22919d().m23008u().mo22909i(SelReceiverActivity.this.f71416I, " getResult() == 0 " + tData.getErrorMsg());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$h */
    public class C19491h implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ List f71457a;

        public C19491h(final List val$notifyHistoryList) {
            this.f71457a = val$notifyHistoryList;
        }

        /* renamed from: a */
        public Void m76913a() {
            int i11;
            NBSRunnableInstrumentation.preRunMethod(this);
            String puid = AccountManager.m97946E().m97969F().getPuid();
            C33653b c33653b = SelReceiverActivity.this.f71422f;
            if ("0".equals(SelReceiverActivity.this.f71426j)) {
                i11 = 0;
            } else {
                i11 = 1000;
            }
            c33653b.m136019a(puid, i11);
            Iterator it = this.f71457a.iterator();
            while (it.hasNext()) {
                SelReceiverActivity.this.f71422f.m136025g((NotifyHistory) it.next());
            }
            SelReceiverActivity.this.m76833A6();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM76913a = m76913a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM76913a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$i */
    public class C19492i implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NotifyHistory f71459a;

        public C19492i(final NotifyHistory val$notifyHistory) {
            this.f71459a = val$notifyHistory;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> response) {
            TData<String> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                SelReceiverActivity.this.f71422f.m136020b(this.f71459a.getPuid(), this.f71459a.getId(), this.f71459a.getUuid(), this.f71459a.getSourceType());
                SelReceiverActivity.this.f71420d.clear();
                if (SelReceiverActivity.this.f71428l != C10883e.f36851e) {
                    SelReceiverActivity.this.m76833A6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$j */
    public class C19493j implements Observer<C32518b<TData<NoticeRecentReceiverDataInfo>>> {
        public C19493j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<NoticeRecentReceiverDataInfo>> response) {
            TData<NoticeRecentReceiverDataInfo> tData;
            if (response.m132376g() && (tData = response.f125855c) != null && tData.getResult() == 1) {
                List<NotifyHistory> addResult = tData.getData().getAddResult();
                if (!C33960f.m137131g(addResult)) {
                    Iterator<NotifyHistory> it = addResult.iterator();
                    while (it.hasNext()) {
                        SelReceiverActivity.this.f71422f.m136025g(it.next());
                    }
                }
                if (SelReceiverActivity.this.f71428l != C10883e.f36851e) {
                    SelReceiverActivity.this.f71420d.clear();
                    SelReceiverActivity.this.m76833A6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$k */
    public class ViewOnClickListenerC19494k implements View.OnClickListener {
        public ViewOnClickListenerC19494k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelReceiverActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$l */
    public class C19495l implements SelReceiverHeader.InterfaceC19681d {
        public C19495l() {
        }

        @Override // com.chaoxing.mobile.notify.widget.SelReceiverHeader.InterfaceC19681d
        /* renamed from: a */
        public void mo76916a(String s11) {
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), s11) || C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.dynamic_my_topic), s11) || (C26117w.m106852d(s11, SelReceiverActivity.this.f71438v) && SelReceiverActivity.this.f71442z == 1)) {
                SelReceiverActivity.this.m76886e6();
                return;
            }
            if (C26117w.m106852d(C37446k.m153821h(SelReceiverActivity.this.f71411D, C8207R.string.notice_recipient_organization), s11)) {
                SelReceiverActivity.this.m76894p6(0);
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyContacts), s11)) {
                SelReceiverActivity.this.m76895q6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass), s11)) {
                SelReceiverActivity.this.m76883a6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_MyFriends), s11)) {
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_contents_myChat), s11) || C26117w.m106852d(SelReceiverActivity.this.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat), s11) || (C26117w.m106852d(s11, SelReceiverActivity.this.f71437u) && SelReceiverActivity.this.f71441y == 1)) {
                SelReceiverActivity.this.m76860d6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_my_Persongroup), s11)) {
                SelReceiverActivity.this.m76893o6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_my_attention), s11)) {
                SelReceiverActivity.this.m76890k6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_attention_my), s11)) {
                SelReceiverActivity.this.m76882Z5();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), s11) || (C26117w.m106852d(s11, SelReceiverActivity.this.f71438v) && SelReceiverActivity.this.f71442z == 2)) {
                SelReceiverActivity.this.m76889j6();
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl), s11) || C26117w.m106852d(s11, SelReceiverActivity.this.f71439w)) {
                SelReceiverActivity.this.m76888i6();
                return;
            }
            if (C26117w.m106852d(C37446k.m153821h(SelReceiverActivity.this.f71411D, C8207R.string.pcenter_message_root_contacts), s11)) {
                SelReceiverActivity.this.m76894p6(0);
                return;
            }
            if (C26117w.m106852d(SelReceiverActivity.this.getString(C8207R.string.pcenter_message_root_jointeam), s11)) {
                SelReceiverActivity.this.m76894p6(1);
                return;
            }
            C6335d.m22919d().m23008u().mo22911w(SelReceiverActivity.this.f71416I, "setReceiverHeaderOnClick onHeaderClick s=" + s11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$m */
    public class C19496m implements InterfaceC40499d<Boolean> {
        public C19496m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            SelReceiverActivity.this.f71421e.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$n */
    public class C19497n implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ int f71465a;

        public C19497n(final int val$notifyType) {
            this.f71465a = val$notifyType;
        }

        /* renamed from: a */
        public Boolean m76918a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NotifyHistory> listM136022d = SelReceiverActivity.this.f71422f.m136022d(AccountManager.m97946E().m97969F().getPuid(), this.f71465a);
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
            if (arrayList2.size() > 30) {
                arrayList2 = arrayList2.subList(0, 30);
            }
            if (arrayList2.size() > 0 || arrayList.size() > 0) {
                SelReceiverActivity.this.f71420d.add(SelReceiverActivity.this.getString(C8207R.string.mine_recentread));
                if (arrayList.size() > 0) {
                    SelReceiverActivity.this.f71420d.addAll(arrayList);
                }
                if (arrayList2.size() > 0) {
                    SelReceiverActivity.this.f71420d.addAll(arrayList2);
                }
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM76918a = m76918a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM76918a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$o */
    public class C19498o implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.SelReceiverActivity$o$a */
        public class a extends C2815a<List<NoticeRecentReceiverInfo>> {
            public a() {
            }
        }

        public C19498o() {
        }

        public /* synthetic */ C19498o(SelReceiverActivity selReceiverActivity, C19489f c19489f) {
            this();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int position, long l11) {
            List list;
            NBSActionInstrumentation.onItemClickEnter(view, position);
            Object itemAtPosition = adapterView.getItemAtPosition(position);
            if (itemAtPosition instanceof NotifyHistory) {
                NotifyHistory notifyHistory = (NotifyHistory) itemAtPosition;
                if (C26117w.m106867s(notifyHistory.getReceiverJson())) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                try {
                    list = (List) C40262a.m163449b(notifyHistory.getReceiverJson(), new a().m2969g());
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22908e("setRecentReceiverUI", "setRecentReceiverUI", e11);
                    list = null;
                }
                if (C33960f.m137131g(list)) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                } else if (list.size() > 1) {
                    SelReceiverActivity.this.m76904z6(notifyHistory, position, list);
                } else {
                    SelReceiverActivity.this.m76903y6(notifyHistory, list);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* renamed from: E6 */
    public final void m76880E6(List<NotifyHistory> histories) {
        for (int i11 = 0; i11 < histories.size(); i11++) {
            try {
                NotifyHistory notifyHistory = histories.get(i11);
                String json = notifyHistory.getJson();
                C6335d.m22919d().m23008u().mo22909i(this.f71416I, "tempFixRepeatUnit historyJson=" + json);
                List list = (List) C41243d.m166798a().m107936s(json, new C19484a().m2969g());
                HashMap map = new HashMap();
                if (list != null && !list.isEmpty()) {
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        NotifyHistory notifyHistory2 = (NotifyHistory) list.get(i12);
                        if (notifyHistory2 != null && map.get(notifyHistory2.getId()) == null) {
                            map.put(notifyHistory2.getId(), notifyHistory2);
                        }
                    }
                }
                if (map.size() != 0 && map.size() < list.size()) {
                    String strM107913D = C41243d.m166798a().m107913D(new ArrayList(map.values()));
                    C6335d.m22919d().m23008u().mo22909i(this.f71416I, "tempFixRepeatUnit reljsn=" + strM107913D);
                    notifyHistory.setJson(strM107913D);
                    this.f71422f.m136025g(notifyHistory);
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22907e(this.f71416I, "tempFixRepeatUnit ex" + e11);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f3  */
    /* renamed from: m6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m76891m6(final NotifyHistory history, NoticeRecentReceiverInfo receiverInfo, boolean isReceiverGroup) {
        CommonReceiver commonReceiver;
        CommonReceiver commonReceiver2;
        AttChatGroup attChatGroup;
        boolean z11;
        if (history != null && receiverInfo != null) {
            int type = receiverInfo.getType();
            if (type == 2) {
                String strM107913D = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D)) {
                    Group group = (Group) C41243d.m166798a().m107935r(strM107913D, Group.class);
                    if (group != null) {
                        group.setPhotoList(receiverInfo.getPic());
                    }
                    Iterator<Group> it = GroupManager.m53092I(this).m53112F().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        }
                        Group next = it.next();
                        if (group != null && C26117w.m106852d(next.getId(), group.getId())) {
                            z11 = true;
                            break;
                        }
                    }
                    if (group == null || !z11) {
                        if (isReceiverGroup) {
                            this.f71429m.removeItem(group);
                        } else {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.r0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SelReceiverActivity.m76864h5(this.f72061a, history);
                                }
                            }, 100L);
                        }
                        return false;
                    }
                    Iterator<Group> it2 = this.f71429m.list_group.iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getId().equals(group.getId())) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.v0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    this.f71429m.addItem(group);
                }
            } else if (type == 1) {
                String strM107913D2 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D2)) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(strM107913D2, ContactPersonInfo.class);
                    if (contactPersonInfo != null) {
                        contactPersonInfo.setPuid(receiverInfo.getId());
                        String strM74972g = C19065e.m74966a().m74972g(contactPersonInfo.getPuid());
                        if (!C26117w.m106867s(strM74972g)) {
                            contactPersonInfo.setName(strM74972g);
                        }
                        if (!C33960f.m137131g(receiverInfo.getPic())) {
                            contactPersonInfo.setPic(receiverInfo.getPic().get(0));
                        }
                    }
                    Iterator<ContactPersonInfo> it3 = this.f71429m.list_person.iterator();
                    while (it3.hasNext()) {
                        ContactPersonInfo next2 = it3.next();
                        if (contactPersonInfo != null && contactPersonInfo.equals(next2)) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.w0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    this.f71429m.addItem(contactPersonInfo);
                }
            } else if (type == 3) {
                String strM107913D3 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D3)) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(strM107913D3, ContactsDepartmentInfo.class);
                    ContactsDepartmentInfo contactsDepartmentInfoM139821q = C35187a.m139803v(this).m139821q(contactsDepartmentInfo.getId());
                    contactsDepartmentInfo.setOpen(C26117w.m106852d(receiverInfo.getFunDept(), "1") ? 2 : 0);
                    Iterator<ContactsDepartmentInfo> it4 = this.f71429m.list_dept.iterator();
                    while (it4.hasNext()) {
                        if (it4.next().getId().equals(contactsDepartmentInfo.getId())) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.x0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    if (contactsDepartmentInfoM139821q == null) {
                        if (isReceiverGroup) {
                            this.f71429m.removeItem(contactsDepartmentInfo);
                        } else {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.y0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SelReceiverActivity.m76861e5(this.f72078a, history);
                                }
                            }, 100L);
                        }
                        return false;
                    }
                    this.f71429m.addItem(contactsDepartmentInfo);
                }
            } else if (type == 16) {
                String strM107913D4 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D4)) {
                    ContactsDepartmentInfo contactsDepartmentInfo2 = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(strM107913D4, ContactsDepartmentInfo.class);
                    contactsDepartmentInfo2.setId(receiverInfo.getExt() + "");
                    contactsDepartmentInfo2.setFid(receiverInfo.getId());
                    contactsDepartmentInfo2.setNoticeReceiveType(1);
                    contactsDepartmentInfo2.setOpen(C26117w.m106852d(receiverInfo.getFunDept(), "1") ? 2 : 1);
                    Iterator<ContactsDepartmentInfo> it5 = this.f71429m.list_dept.iterator();
                    while (it5.hasNext()) {
                        if (it5.next().getId().equals(contactsDepartmentInfo2.getId())) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.z0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    if (!m76902x6(m76900v6(contactsDepartmentInfo2.getId()))) {
                        if (isReceiverGroup) {
                            this.f71429m.removeItem(contactsDepartmentInfo2);
                        } else {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.a1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SelReceiverActivity.m76865i5(this.f71886a, history);
                                }
                            }, 100L);
                        }
                        return false;
                    }
                    this.f71429m.addItem(contactsDepartmentInfo2);
                }
            } else if (type == 6) {
                String strM107913D5 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D5)) {
                    try {
                        attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(strM107913D5, AttChatGroup.class);
                        try {
                            attChatGroup.setGroupId(receiverInfo.getId());
                            attChatGroup.setListPic(new ArrayList<>(receiverInfo.getPic()));
                            attChatGroup.setGroupName(receiverInfo.getName());
                        } catch (JsonSyntaxException e11) {
                            e = e11;
                            e.printStackTrace();
                            if (C26117w.m106867s(receiverInfo.getId())) {
                            }
                            if (attChatGroup != null) {
                            }
                            if (isReceiverGroup) {
                            }
                            return false;
                        }
                    } catch (JsonSyntaxException e12) {
                        e = e12;
                        attChatGroup = null;
                    }
                    EMGroup group2 = C26117w.m106867s(receiverInfo.getId()) ? null : EMClient.getInstance().groupManager().getGroup(receiverInfo.getId());
                    if (attChatGroup != null || group2 == null) {
                        if (isReceiverGroup) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.b1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SelReceiverActivity.m76866j5(this.f71891a, history);
                                }
                            }, 100L);
                        } else {
                            this.f71429m.removeItem(attChatGroup);
                        }
                        return false;
                    }
                    Iterator<AttChatGroup> it6 = this.f71429m.list_chat_group.iterator();
                    while (it6.hasNext()) {
                        if (it6.next().getGroupId().equals(receiverInfo.getId())) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.c1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    this.f71429m.addItem(attChatGroup);
                }
            } else if (type == 4) {
                String strM107913D6 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D6)) {
                    Clazz clazz = (Clazz) C41243d.m166798a().m107935r(strM107913D6, Clazz.class);
                    Iterator<Clazz> it7 = this.f71429m.list_clazz.iterator();
                    while (it7.hasNext()) {
                        if (it7.next().f23564id.equals(clazz.f23564id)) {
                            this.f71412E.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.d1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C6518a.m23606k(C6759c.m24570a(), "已添加过").m23623s();
                                }
                            }, 100L);
                            return true;
                        }
                    }
                    this.f71429m.addItem(clazz);
                }
            } else if (type == 14 || type == 15 || type == 17 || type == 18) {
                String strM107913D7 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D7) && (commonReceiver = (CommonReceiver) C41243d.m166798a().m107935r(strM107913D7, CommonReceiver.class)) != null) {
                    this.f71429m.addItem(commonReceiver);
                }
            } else {
                String strM107913D8 = C41243d.m166798a().m107913D(receiverInfo);
                if (!C26117w.m106867s(strM107913D8) && (commonReceiver2 = (CommonReceiver) C41243d.m166798a().m107935r(strM107913D8, CommonReceiver.class)) != null) {
                    this.f71429m.addItem(commonReceiver2);
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A6 */
    public void m76833A6() {
        C40496a.m164886b().mo31222a(new C19497n(MessageService.MSG_DB_COMPLETE.equals(this.f71426j) ? 1000 : 0)).mo31205b(new C19496m());
    }

    /* renamed from: B6 */
    private void m76834B6() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f71429m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71429m.getDepartmentList(false));
        if (this.f71417a == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            bundle.putBoolean("onlyChoicePerson", false);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putInt("fromType", 0);
        bundle.putInt("fromNotice", 1);
        bundle.putInt("fromNoticeRouting", 0);
        bundle.putParcelable(C33665n.f128666z, this.f71429m);
        bundle.putParcelableArrayList("selectedCommonReceiver", this.f71429m.list_common);
        bundle.putInt("mFrom", this.f71417a);
        bundle.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        bundle.putBoolean("isChooseOrganization", true);
        bundle.putInt("fromNoticeReceiver", 1);
        C8107h.m31048c(this, ChooseAllContactPersonnelFragment.class, bundle, 65299);
    }

    private void injectViews() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        button.setVisibility(0);
        button.setOnClickListener(new ViewOnClickListenerC19494k());
        if (this.f71428l != C10883e.f36851e) {
            textView.setText(getString(C8207R.string.pcenter_contents_selectReceiver));
        } else if (this.f71430n) {
            textView.setText(getString(C8207R.string.pcenter_notes_share_to_person));
        } else if (this.f71431o) {
            textView.setText(getString(C8207R.string.pcenter_notes_share_to_group));
        }
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.lvHistory);
        this.f71419c = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f71423g = new SelReceiverHeader(this);
        m76879D6();
        if (this.f71428l == C10883e.f36851e) {
            this.f71423g.setData2(this.f71418b);
        } else {
            this.f71423g.setData(this.f71418b);
        }
        this.f71423g.m77576f(this.f71438v, this.f71442z, this.f71437u, this.f71441y, this.f71439w);
        this.f71424h.setOnClickListener(this);
        this.f71419c.addHeaderView(this.f71424h);
        this.f71419c.addHeaderView(this.f71423g);
        this.f71420d = new ArrayList();
        NotifyHistoryAdapter notifyHistoryAdapter = new NotifyHistoryAdapter(this, this.f71420d, this);
        this.f71421e = notifyHistoryAdapter;
        this.f71419c.setAdapter((BaseAdapter) notifyHistoryAdapter);
        this.f71419c.setOnItemClickListener(new C19498o(this, null));
        if (this.f71417a != C10883e.f36870n0 && this.f71428l != C10883e.f36851e) {
            if (this.f71415H == 0) {
                m76901w6();
                this.f71415H = 1;
            } else {
                m76833A6();
            }
        }
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f71413F = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: C6 */
    public final List<String> m76878C6(List<ContactsDepartmentInfo> contactsDepartmentInfos) {
        ArrayList arrayList = new ArrayList();
        for (int size = contactsDepartmentInfos.size() - 1; size >= 0; size--) {
            arrayList.add(contactsDepartmentInfos.get(size).toString());
        }
        return arrayList;
    }

    /* renamed from: D6 */
    public final void m76879D6() {
        this.f71423g.setOnHeaderClickListener(new C19495l());
    }

    /* renamed from: F6 */
    public final void m76881F6(String uuid, int operateType, int sourceType) {
        this.f71414G.m77466S(uuid, operateType, sourceType).observe(this, new C19493j());
    }

    /* renamed from: Z5 */
    public final void m76882Z5() {
        Intent intent = new Intent(this, (Class<?>) AttentionMemberActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra("choiceModel", true);
        intent.putExtra("isfollower", 0);
        ArrayList<ContactPersonInfo> personList = this.f71429m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        intent.putParcelableArrayListExtra("selectedItems", personList);
        startActivityForResult(intent, 10);
    }

    /* renamed from: a6 */
    public final void m76883a6() {
        Intent intent = new Intent(this, (Class<?>) SelClazzReceiverActivity.class);
        intent.putExtra("selectedClazzItems", this.f71429m.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71429m.getPersonList(0));
        startActivityForResult(intent, 3);
    }

    /* renamed from: b6 */
    public final void m76884b6() {
        if (this.f71430n) {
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
        bundle.putBoolean("onlyChoicePerson", this.f71430n);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("fromNote", 5);
        SelPersonInfo selPersonInfo = this.f71429m;
        ArrayList<? extends Parcelable> arrayList = selPersonInfo != null ? selPersonInfo.list_dept : null;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        bundle.putParcelableArrayList("selectedDeptItems", arrayList);
        C38006a.m156581c(new ArrayList());
        C8107h.m31048c(this, AllContactNewFragment2.class, bundle, 9817);
    }

    /* renamed from: c6 */
    public final void m76885c6() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71429m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71429m.getDepartmentList(true));
        bundle.putBoolean("onlyChoicePerson", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 2);
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        if (this.f71428l != C10883e.f36851e) {
            Intent intent = new Intent();
            if (this.f71409B == 1) {
                intent.putExtra(C33665n.f128625A, this.f71429m);
            } else {
                intent.putExtra(C33665n.f128666z, this.f71429m);
            }
            intent.putExtra("isFirstOpen", this.f71415H);
            setResult(-1, intent);
        }
        super.finish();
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: g2 */
    public void mo74801g2(NotifyHistory history) {
        this.f71419c.m107220N();
        m76881F6(history.getUuid(), history.getTop() == 0 ? 1 : 0, history.getSourceType());
    }

    /* renamed from: g6 */
    public final List<String> m76887g6() {
        ArrayList arrayList = new ArrayList();
        if (this.f71432p && !C26117w.m106867s(this.f71436t)) {
            arrayList.add(this.f71436t);
        }
        if (this.f71435s && !C26117w.m106867s(this.f71438v)) {
            arrayList.add(this.f71438v);
        }
        if (this.f71433q && !C26117w.m106867s(this.f71437u)) {
            arrayList.add(this.f71437u);
        }
        if (this.f71434r && !C26117w.m106867s(this.f71439w)) {
            arrayList.add(this.f71439w);
        }
        return arrayList;
    }

    @Override // com.chaoxing.mobile.notify.NotifyHistoryAdapter.InterfaceC19017d
    /* renamed from: i4 */
    public void mo74802i4(NotifyHistory notifyHistory) {
        this.f71419c.m107220N();
        m76898t6(notifyHistory);
    }

    /* renamed from: k6 */
    public final void m76890k6() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("choiceModel", true);
        bundle.putInt("isfollower", 1);
        bundle.putInt("checkAll", 1);
        ArrayList<ContactPersonInfo> personList = this.f71429m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, MyAttentionMember2OneFragment.class, bundle, 9);
    }

    /* renamed from: n6 */
    public final void m76892n6(NotifyHistory history, String recentReceiver) {
        if (history == null) {
            return;
        }
        NoticeViewModel noticeViewModel = this.f71414G;
        String str = history.getSourceType() + "";
        int i11 = this.f71409B;
        String str2 = i11 == 0 ? recentReceiver : "";
        if (i11 != 1) {
            recentReceiver = "";
        }
        noticeViewModel.m77471f(str, str2, recentReceiver).observe(this, new C19489f(history));
    }

    /* renamed from: o6 */
    public final void m76893o6() {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36822F);
        bundle.putBoolean("isAddMember", true);
        bundle.putBoolean("showSearchHeader", true);
        ArrayList<ContactPersonInfo> personList = this.f71429m.getPersonList(0);
        Iterator<ContactPersonInfo> it = personList.iterator();
        while (it.hasNext()) {
            it.next().setType(0);
        }
        bundle.putParcelableArrayList("selectedItems", personList);
        C8107h.m31048c(this, PersonGroupFragment.class, bundle, 8);
    }

    /* renamed from: q6 */
    public final void m76895q6() {
        Intent intent = new Intent(this, (Class<?>) AddGroupMemberActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f71429m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71429m.getDepartmentList(false));
        bundle.putBoolean("onlyChoicePerson", false);
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        intent.putExtras(bundle);
        startActivityForResult(intent, 4);
    }

    /* renamed from: r6 */
    public final void m76896r6() {
        new ArrayList();
        List<String> listM76887g6 = m76887g6();
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "configReceiverHeaderItems size=" + listM76887g6.size());
        if (listM76887g6.size() > 0) {
            this.f71418b = (String[]) listM76887g6.toArray(new String[listM76887g6.size()]);
        } else {
            this.f71418b = m76899u6();
        }
    }

    /* renamed from: t6 */
    public final void m76898t6(NotifyHistory notifyHistory) {
        this.f71414G.m77475j(notifyHistory.getUuid()).observe(this, new C19492i(notifyHistory));
    }

    /* renamed from: u6 */
    public final String[] m76899u6() {
        ArrayList arrayList = new ArrayList();
        if (C26117w.m106852d(AccountManager.m97946E().m97969F().getFid(), C10882d.f36811a)) {
            arrayList.add(getString(C8207R.string.notice_recipient_organization));
            arrayList.add(getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
            arrayList.add(getString(C8207R.string.pcenter_message_SendWeChat_GropChat));
        } else {
            arrayList.add(getString(C8207R.string.notice_recipient_organization));
            arrayList.add(getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl));
            arrayList.add(getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* renamed from: v6 */
    public final String m76900v6(String deptid) {
        try {
            this.f71412E.post(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f72064a.f71413F.setVisibility(0);
                }
            });
            C39533e0<String> c39533e0Execute = ((InterfaceC19019a) C32535s.m132434f("https://structureyd.chaoxing.com/").m160426g(InterfaceC19019a.class)).m74856x(deptid, "", "0").execute();
            if (c39533e0Execute.m160417g() && !C26117w.m106867s(c39533e0Execute.m160413a())) {
                this.f71412E.post(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.t0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f72066a.f71413F.setVisibility(8);
                    }
                });
                return c39533e0Execute.m160413a();
            }
        } catch (IOException e11) {
            this.f71412E.post(new Runnable() { // from class: com.chaoxing.mobile.notify.ui.u0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f72069a.f71413F.setVisibility(8);
                }
            });
            e11.printStackTrace();
        }
        return "";
    }

    /* renamed from: w6 */
    public final void m76901w6() {
        this.f71414G.m77491z("0".equals(this.f71426j) ? 0 : 1000).observe(this, new C19490g());
    }

    /* renamed from: y6 */
    public final void m76903y6(NotifyHistory history, List<NoticeRecentReceiverInfo> recentReceivers) {
        if (history == null || C33960f.m137131g(recentReceivers)) {
            return;
        }
        C40496a.m164887c().mo31222a(new C19486c(history, recentReceivers)).mo31205b(new C19485b());
    }

    /* renamed from: z6 */
    public final void m76904z6(NotifyHistory notifyHistory, int position, List<NoticeRecentReceiverInfo> recentReceivers) {
        if (notifyHistory == null || C33960f.m137131g(recentReceivers)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C19488e(recentReceivers, notifyHistory)).mo31204a(this, new C19487d(recentReceivers, notifyHistory));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d6 */
    public void m76860d6() {
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "addGroupChatReceiver from=" + this.f71417a);
        Intent intent = new Intent(this, (Class<?>) MyChatGroupsActivity.class);
        ArrayList arrayList = new ArrayList();
        Iterator<AttChatGroup> it = this.f71429m.list_chat_group.iterator();
        while (it.hasNext()) {
            AttChatGroup next = it.next();
            ConversationInfo conversationInfo = new ConversationInfo();
            conversationInfo.setId(next.getGroupId());
            conversationInfo.setTitle(next.getGroupName());
            conversationInfo.setType(2);
            arrayList.add(conversationInfo);
        }
        intent.putExtra("choiceModel", true);
        intent.putExtra("choosePersonisShow", true);
        if (this.f71417a == C10883e.f36870n0) {
            intent.putExtra("onlyChoicePerson", true);
        } else {
            intent.putExtra("onlyChoicePerson", !C24158e.f90895s);
        }
        intent.putExtra("showSelectAll", true);
        intent.putExtra("selectedItems", arrayList);
        intent.putParcelableArrayListExtra("selectedPersonItems", this.f71429m.getPersonList(0));
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        startActivityForResult(intent, 7);
    }

    /* renamed from: e5 */
    public static /* synthetic */ void m76861e5(SelReceiverActivity selReceiverActivity, NotifyHistory notifyHistory) {
        selReceiverActivity.m76898t6(notifyHistory);
        C6518a.m23606k(selReceiverActivity, "当前部门不存在或人数为0").m23623s();
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m76864h5(SelReceiverActivity selReceiverActivity, NotifyHistory notifyHistory) {
        selReceiverActivity.m76898t6(notifyHistory);
        C6518a.m23606k(C6759c.m24570a(), "当前小组不存在或人数为0").m23623s();
    }

    /* renamed from: i5 */
    public static /* synthetic */ void m76865i5(SelReceiverActivity selReceiverActivity, NotifyHistory notifyHistory) {
        selReceiverActivity.m76898t6(notifyHistory);
        C6518a.m23606k(selReceiverActivity, "当前部门不存在或人数为0").m23623s();
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m76866j5(SelReceiverActivity selReceiverActivity, NotifyHistory notifyHistory) {
        selReceiverActivity.m76898t6(notifyHistory);
        C6518a.m23606k(C6759c.m24570a(), "当前群聊不存在或人数为0").m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e6 */
    public final void m76886e6() {
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "addGroupReceiver extra_from=" + this.f71428l);
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        if (this.f71428l == C10883e.f36851e) {
            intent.putExtra("title", getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup));
            intent.putExtra("choiceModel", true);
            intent.putExtra("onlyChoiceGroup", this.f71431o);
            intent.putExtra("onlyChoicePerson", this.f71430n);
            if (this.f71430n) {
                intent.putParcelableArrayListExtra("selectedItems", this.f71429m.getPersonList(0));
            }
            if (this.f71431o) {
                intent.putParcelableArrayListExtra("selectedGroupItems", this.f71429m.list_group);
            }
        } else {
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71429m.list_group);
            intent.putParcelableArrayListExtra("selectedItems", this.f71429m.getPersonList(0));
            intent.putExtra("choiceModel", true);
            intent.putExtra("onlyChoicePerson", !C24158e.f90901y);
            intent.putExtra("choosePersonisShow", true);
            intent.putExtra(C10883e.f36843a, C10883e.f36822F);
            intent.putExtra(C10883e.f36845b, this.f71417a);
        }
        startActivityForResult(intent, 1);
    }

    /* renamed from: i6 */
    public final void m76888i6() {
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "addManageCourse ...");
        Intent intent = new Intent(this, (Class<?>) SelMyCoursesActivity.class);
        intent.putExtra("selectedClazzItems", this.f71429m.list_clazz);
        intent.putParcelableArrayListExtra("selectedItems", this.f71429m.getPersonList(0));
        intent.putExtra("choiceModel", true);
        intent.putExtra("choosePersonisShow", true);
        startActivityForResult(intent, 3);
    }

    /* renamed from: j6 */
    public final void m76889j6() {
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "addManageGroupReceiver ...");
        Intent intent = new Intent(this, (Class<?>) SelGroupReceiverActivity.class);
        intent.putParcelableArrayListExtra("selectedGroupItems", this.f71429m.list_group);
        intent.putParcelableArrayListExtra("selectedItems", this.f71429m.getPersonList(0));
        intent.putExtra("choiceModel", true);
        intent.putExtra("choosePersonisShow", true);
        intent.putExtra(C10883e.f36843a, C10883e.f36822F);
        intent.putExtra(C10883e.f36845b, this.f71417a);
        startActivityForResult(intent, 1);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        int size;
        int size2;
        int size3;
        int size4;
        AllowConfig allowConfigM98474t;
        super.onActivityResult(requestCode, resultCode, data);
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "onActivityResult = " + requestCode);
        int i11 = 1;
        int size5 = 0;
        if (requestCode == 2 && data != null && resultCode == -1) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra != null || parcelableArrayListExtra2 != null) {
                if (parcelableArrayListExtra != null) {
                    this.f71429m.setPersonList(parcelableArrayListExtra, 0);
                    size5 = parcelableArrayListExtra.size();
                }
                if (parcelableArrayListExtra2 != null) {
                    this.f71429m.setDepartmentInfoList(parcelableArrayListExtra2, true);
                    size5 += parcelableArrayListExtra2.size();
                }
                if (size5 != 0) {
                    finish();
                    return;
                } else {
                    this.f71423g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 4 && data != null && resultCode == -1) {
            C6335d.m22919d().m23008u().mo22909i(this.f71416I, "onActivityResult..REQUEST_CODE_SELF_CONTACT");
            ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectRoleGroupList");
            ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectRoleInfoList");
            if (parcelableArrayListExtra3 == null) {
                parcelableArrayListExtra3 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra3 == null && parcelableArrayListExtra6 == null) {
                Parcelable parcelableExtra = data.getParcelableExtra(C33665n.f128666z);
                if (parcelableExtra != null && (parcelableExtra instanceof SelPersonInfo)) {
                    this.f71429m = (SelPersonInfo) parcelableExtra;
                    finish();
                    return;
                }
                return;
            }
            if (parcelableArrayListExtra3 != null) {
                this.f71429m.setPersonList(parcelableArrayListExtra3, 0);
                size4 = parcelableArrayListExtra3.size();
            } else {
                size4 = 0;
            }
            if (parcelableArrayListExtra6 != null) {
                int i12 = 0;
                while (i12 < parcelableArrayListExtra6.size()) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) parcelableArrayListExtra6.get(i12);
                    if (contactsDepartmentInfo.isUnit()) {
                        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "isUnit departmentInfo = " + contactsDepartmentInfo.getFid());
                        CommonReceiver commonReceiver = new CommonReceiver();
                        commonReceiver.setId(contactsDepartmentInfo.getFid());
                        commonReceiver.setName(contactsDepartmentInfo.getName());
                        if (!TextUtils.isEmpty(contactsDepartmentInfo.getFid()) && TextUtils.isEmpty(contactsDepartmentInfo.getServiceId())) {
                            commonReceiver.setType(14);
                        } else {
                            commonReceiver.setType(15);
                        }
                        if (C26117w.m106852d(contactsDepartmentInfo.getId(), contactsDepartmentInfo.getFid()) && (allowConfigM98474t = C24184c.m98451m(this).m98474t(contactsDepartmentInfo.getFid(), this.f71410C)) != null) {
                            if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                                commonReceiver.setType(18);
                            } else if (allowConfigM98474t.getContacts() == 1) {
                                commonReceiver.setType(17);
                            } else if (allowConfigM98474t.getStructure() == 1) {
                                commonReceiver.setType(14);
                            }
                        }
                        commonReceiver.setExt(contactsDepartmentInfo.getServiceId());
                        this.f71429m.list_common.add((SelPersonInfo.ArrayListObj<CommonReceiver>) commonReceiver);
                        parcelableArrayListExtra6.remove(contactsDepartmentInfo);
                        i12--;
                        size4++;
                    }
                    i12++;
                }
                this.f71429m.setDepartmentInfoList(parcelableArrayListExtra6, false);
                C6335d.m22919d().m23008u().mo22909i(this.f71416I, "select departmentInfo = " + Arrays.toString(m76878C6(parcelableArrayListExtra6).toArray()) + "结果size为" + parcelableArrayListExtra6.size());
                size4 += parcelableArrayListExtra6.size();
            }
            if (!C33960f.m137131g(parcelableArrayListExtra4)) {
                Iterator it = parcelableArrayListExtra4.iterator();
                while (it.hasNext()) {
                    RoleGroupInfo roleGroupInfo = (RoleGroupInfo) it.next();
                    CommonReceiver commonReceiver2 = new CommonReceiver();
                    commonReceiver2.setId(roleGroupInfo.getFid());
                    commonReceiver2.setType(19);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("roleGroupId", roleGroupInfo.getId());
                        commonReceiver2.setExt(jSONObject.toString());
                    } catch (JSONException unused) {
                    }
                    commonReceiver2.setName(roleGroupInfo.getGroupName());
                    this.f71429m.list_common.add((SelPersonInfo.ArrayListObj<CommonReceiver>) commonReceiver2);
                    size4++;
                }
            }
            if (!C33960f.m137131g(parcelableArrayListExtra5)) {
                Iterator it2 = parcelableArrayListExtra5.iterator();
                while (it2.hasNext()) {
                    ContactRoleInfo contactRoleInfo = (ContactRoleInfo) it2.next();
                    CommonReceiver commonReceiver3 = new CommonReceiver();
                    commonReceiver3.setId(contactRoleInfo.getFid());
                    commonReceiver3.setType(20);
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(C40304w.f146831k, contactRoleInfo.getRole());
                        jSONObject2.put("dataId", contactRoleInfo.getId());
                        commonReceiver3.setExt(jSONObject2.toString());
                    } catch (JSONException unused2) {
                    }
                    commonReceiver3.setName(contactRoleInfo.getRoleName());
                    this.f71429m.list_common.add((SelPersonInfo.ArrayListObj<CommonReceiver>) commonReceiver3);
                    size4++;
                }
            }
            if (size4 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 65299 && data != null && resultCode == -1) {
            Parcelable parcelableExtra2 = data.getParcelableExtra(C33665n.f128666z);
            if (parcelableExtra2 != null && (parcelableExtra2 instanceof SelPersonInfo)) {
                this.f71429m = (SelPersonInfo) parcelableExtra2;
                finish();
                return;
            }
            return;
        }
        int i13 = 3;
        if (requestCode == 1 && data != null && resultCode == -1) {
            if (this.f71428l == C10883e.f36851e) {
                if (this.f71430n) {
                    i11 = 3;
                }
                data.putExtra("isFromGroup", i11);
                setResult(-1, data);
                finish();
                return;
            }
            ArrayList<ContactPersonInfo> parcelableArrayListExtra7 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra7 == null) {
                parcelableArrayListExtra7 = C38006a.m156580b(true);
            }
            ArrayList parcelableArrayListExtra8 = data.getParcelableArrayListExtra("selectedGroupItems");
            if (parcelableArrayListExtra8 != null) {
                this.f71429m.list_group.clear();
                this.f71429m.list_group.addAll(parcelableArrayListExtra8);
                size3 = parcelableArrayListExtra8.size();
            } else {
                size3 = 0;
            }
            if (parcelableArrayListExtra7 != null) {
                this.f71429m.setPersonList(parcelableArrayListExtra7, 0);
                size3 += parcelableArrayListExtra7.size();
            }
            if (size3 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 3 && data != null) {
            ArrayList parcelableArrayListExtra9 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra10 = data.getParcelableArrayListExtra("selectedClazzItems");
            if (parcelableArrayListExtra10 != null) {
                this.f71429m.list_clazz.clear();
                this.f71429m.list_clazz.addAll(parcelableArrayListExtra10);
                size2 = parcelableArrayListExtra10.size();
            } else {
                size2 = 0;
            }
            if (parcelableArrayListExtra9 != null) {
                this.f71429m.setPersonList(parcelableArrayListExtra9, 0);
                size2 += parcelableArrayListExtra9.size();
            }
            if (size2 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 5 && data != null) {
            ArrayList parcelableArrayListExtra11 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra11 != null) {
                this.f71429m.setPersonList(parcelableArrayListExtra11, 0);
                size5 = parcelableArrayListExtra11.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 6 && data != null && resultCode == -1) {
            ArrayList parcelableArrayListExtra12 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra13 = data.getParcelableArrayListExtra("selectedDeptItems");
            ArrayList parcelableArrayListExtra14 = data.getParcelableArrayListExtra("selectedGroupItems");
            ArrayList parcelableArrayListExtra15 = data.getParcelableArrayListExtra("selectedCommonItems");
            if (this.f71428l == C10883e.f36851e) {
                if (this.f71430n && parcelableArrayListExtra12 != null) {
                    C38006a.m156581c(parcelableArrayListExtra12);
                }
                if (this.f71431o) {
                    i13 = 5;
                }
                data.putExtra("isFromGroup", i13);
                setResult(-1, data);
                finish();
                return;
            }
            if (parcelableArrayListExtra12 != null || parcelableArrayListExtra14 != null) {
                if (parcelableArrayListExtra12 != null) {
                    this.f71429m.setPersonList(parcelableArrayListExtra12, 0);
                    size = parcelableArrayListExtra12.size();
                } else {
                    size = 0;
                }
                if (parcelableArrayListExtra13 != null) {
                    this.f71429m.setDepartmentInfoList(parcelableArrayListExtra13, false);
                    size += parcelableArrayListExtra13.size();
                }
                if (parcelableArrayListExtra14 != null) {
                    this.f71429m.list_group.clear();
                    this.f71429m.list_group.addAll(parcelableArrayListExtra14);
                    size += parcelableArrayListExtra14.size();
                }
                if (parcelableArrayListExtra15 != null) {
                    this.f71429m.list_common.clear();
                    this.f71429m.list_common.addAll(parcelableArrayListExtra15);
                    size += parcelableArrayListExtra15.size();
                }
                if (size != 0) {
                    finish();
                    return;
                } else {
                    this.f71423g.m77575e();
                    return;
                }
            }
            return;
        }
        if (requestCode == 7 && resultCode == -1 && data != null) {
            ArrayList parcelableArrayListExtra16 = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra17 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra17 != null && parcelableArrayListExtra17.size() > 0) {
                this.f71429m.setPersonList(parcelableArrayListExtra17, 0);
                size5 = parcelableArrayListExtra17.size();
            }
            if (parcelableArrayListExtra16 != null && parcelableArrayListExtra16.size() > 0) {
                size5 = parcelableArrayListExtra16.size();
                Iterator it3 = parcelableArrayListExtra16.iterator();
                while (it3.hasNext()) {
                    ConversationInfo conversationInfo = (ConversationInfo) it3.next();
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
                    this.f71429m.addItem(attChatGroup);
                }
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 8 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            if (arrayListM156580b != null) {
                this.f71429m.setPersonList(arrayListM156580b, 0);
                size5 = arrayListM156580b.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 9 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b2 = C38006a.m156580b(true);
            if (arrayListM156580b2 != null) {
                this.f71429m.setPersonList(arrayListM156580b2, 0);
                size5 = arrayListM156580b2.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
                return;
            }
        }
        if (requestCode == 10 && data != null) {
            ArrayList parcelableArrayListExtra18 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra18 != null) {
                this.f71429m.setPersonList(parcelableArrayListExtra18, 0);
                size5 = parcelableArrayListExtra18.size();
            }
            if (size5 != 0) {
                finish();
                return;
            } else {
                this.f71423g.m77575e();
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
        if (v11 == this.f71424h) {
            Intent intent = new Intent(this, (Class<?>) SearchReceiverActivity.class);
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                extras = new Bundle();
            }
            ArrayList<ContactPersonInfo> personList = this.f71429m.getPersonList(0);
            extras.putInt("selCount", personList.size());
            extras.putInt("fromPick", this.f71410C);
            C38006a.m156581c(personList);
            if (this.f71428l == C10883e.f36851e) {
                extras.putInt(C10883e.f36843a, C10883e.f36851e);
                extras.putInt("fromNote", 5);
            } else {
                extras.putInt(C10883e.f36843a, C10883e.f36825I);
                extras.putInt("mFrom", this.f71417a);
                extras.putInt("fromNotice", 1);
            }
            extras.putBoolean("isManagerGroup", this.f71427k);
            extras.putBoolean("showContacts", true);
            extras.putBoolean("choiceModel", true);
            intent.putExtras(extras);
            intent.putParcelableArrayListExtra("selectedGroupItems", this.f71429m.list_group);
            intent.putParcelableArrayListExtra("selectedDeptItems", this.f71429m.list_dept);
            intent.putParcelableArrayListExtra("selectedCommonItems", this.f71429m.list_common);
            startActivityForResult(intent, 6);
            C24169d.m98307S(this).m98365h0(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_sel_receiver);
        this.f71411D = this;
        Parcelable parcelableExtra = getIntent().getParcelableExtra(C33665n.f128666z);
        if (parcelableExtra != null) {
            this.f71429m = (SelPersonInfo) parcelableExtra;
        }
        this.f71424h = (SearchBar) getLayoutInflater().inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71417a = getIntent().getIntExtra("mFrom", 0);
        this.f71428l = getIntent().getIntExtra(C10883e.f36843a, 0);
        this.f71430n = getIntent().getBooleanExtra("onlyChoicePerson", false);
        this.f71431o = getIntent().getBooleanExtra("onlyChoiceGroup", false);
        this.f71432p = getIntent().getBooleanExtra("showContactsAuth", false);
        this.f71433q = getIntent().getBooleanExtra("showChatAuth", false);
        this.f71434r = getIntent().getBooleanExtra("showCourseAuth", false);
        this.f71435s = getIntent().getBooleanExtra("showGroupAuth", false);
        this.f71436t = getIntent().getStringExtra("contactTitle");
        this.f71437u = getIntent().getStringExtra("chatTitle");
        this.f71438v = getIntent().getStringExtra("groupTitle");
        this.f71439w = getIntent().getStringExtra("courseTitle");
        this.f71440x = getIntent().getIntExtra("contactManageRange", 1);
        this.f71441y = getIntent().getIntExtra("chatManageRange", 1);
        this.f71442z = getIntent().getIntExtra("groupManageRange", 1);
        this.f71408A = getIntent().getIntExtra("courseManageRange", 1);
        this.f71409B = getIntent().getIntExtra("noticeType", 0);
        this.f71425i = C22775j0.m91367f(getBaseContext(), "rights", "500");
        this.f71426j = C22775j0.m91367f(getBaseContext(), "sendCandidate_xr", "0");
        this.f71410C = getIntent().getIntExtra("fromPick", 0);
        this.f71415H = getIntent().getIntExtra("isFirstOpen", 0);
        if (this.f71428l == C10883e.f36851e) {
            this.f71418b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.dynamic_my_topic)};
        } else if (this.f71417a == 1) {
            if (MessageService.MSG_DB_COMPLETE.equals(this.f71426j)) {
                this.f71418b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            } else {
                this.f71418b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup), getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat)};
            }
        } else {
            int i11 = this.f71410C;
            if (i11 != 1 && i11 != 2) {
                this.f71418b = new String[]{getString(C8207R.string.pcenter_message_root_contacts), getString(C8207R.string.pcenter_message_SendWeChat_SelectGroup_gl), getString(C8207R.string.pcenter_message_SendWeChat_myclass_gl)};
            } else {
                m76896r6();
            }
            this.f71427k = true;
        }
        this.f71422f = new C33653b(this);
        this.f71414G = (NoticeViewModel) new ViewModelProvider(this).get(NoticeViewModel.class);
        injectViews();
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

    /* renamed from: p6 */
    public final void m76894p6(int joinTeam) {
        boolean z11;
        boolean z12;
        C6335d.m22919d().m23008u().mo22909i(this.f71416I, "addRootContacts ...fromPick=" + this.f71410C);
        if (this.f71428l == C10883e.f36851e) {
            m76884b6();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        C38006a.m156581c(this.f71429m.getPersonList(0));
        bundle.putParcelableArrayList("selectedDeptItems", this.f71429m.getDepartmentList(false));
        if (this.f71417a == C10883e.f36870n0) {
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("functionalDept", 0);
        } else {
            int i11 = this.f71410C;
            if (i11 == 1) {
                z12 = C24158e.f90887k;
            } else if (i11 == 2) {
                z12 = C24157d.f90850k;
            } else {
                z11 = true;
                bundle.putBoolean("onlyChoicePerson", z11);
                bundle.putInt("functionalDept", 1);
            }
            z11 = !z12;
            bundle.putBoolean("onlyChoicePerson", z11);
            bundle.putInt("functionalDept", 1);
        }
        bundle.putParcelableArrayList("selectedCommonReceiver", this.f71429m.list_common);
        bundle.putInt("fromNotice", 1);
        if (AccountManager.m97946E().m97969F().getFid().equals(C10882d.f36811a)) {
            bundle.putInt("fromType", 0);
        } else {
            bundle.putInt("fromType", 0);
        }
        if (joinTeam == 1) {
            bundle.putInt("showJoinTeam", 3);
        }
        bundle.putParcelable(C33665n.f128666z, this.f71429m);
        int i12 = this.f71410C;
        if (i12 == 1) {
            bundle.putBoolean("isChooseOrganization", C24158e.f90886j);
            bundle.putBoolean("showTeam", C24158e.f90883g);
            bundle.putBoolean("isNoticeSelAll", C24158e.f90890n);
        } else if (i12 == 2) {
            bundle.putBoolean("isChooseOrganization", C24157d.f90849j);
            bundle.putBoolean("showTeam", C24157d.f90846g);
            bundle.putBoolean("isNoticeSelAll", C24157d.f90853n);
        } else {
            bundle.putBoolean("isChooseOrganization", false);
            bundle.putBoolean("showTeam", true);
        }
        bundle.putInt("fromPick", this.f71410C);
        C8107h.m31048c(this, AllContactNewFragment.class, bundle, 4);
    }

    /* renamed from: s6 */
    public final void m76897s6(List<NotifyHistory> notifyHistoryList) {
        C40496a.m164886b().mo31222a(new C19491h(notifyHistoryList)).execute();
    }

    /* renamed from: x6 */
    public final boolean m76902x6(String response) {
        try {
            if (!C26117w.m106867s(response)) {
                String string = new JSONObject(response).getString("result");
                C6335d.m22919d().m23008u().mo22909i(this.f71416I, "updateStuShowRecord result " + string);
                return C26117w.m106852d(string, "1");
            }
            return true;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return true;
        }
    }
}
