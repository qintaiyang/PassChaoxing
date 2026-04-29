package com.chaoxing.mobile.chat.p217ui;

import af.C0135b;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.chat.widget.ConversationInfoFooter;
import com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24192k;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33964j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import p693js.C35189c;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationNewGroupDetailActivity extends BaseActivity2 implements ConversationNewInfoHeader.InterfaceC10143g, ConversationInfoFooter.InterfaceC10129c {

    /* renamed from: A */
    public static final String f31439A = "ConversationNewGroupDetailActivity";

    /* renamed from: B */
    public static final int f31440B = 2;

    /* renamed from: C */
    public static final int f31441C = 22;

    /* renamed from: D */
    public static final int f31442D = 23;

    /* renamed from: E */
    public static final int f31443E = 65287;

    /* renamed from: F */
    public static final int f31444F = 20;

    /* renamed from: c */
    public SwipeListView f31445c;

    /* renamed from: d */
    public Button f31446d;

    /* renamed from: e */
    public View f31447e;

    /* renamed from: f */
    public String f31448f;

    /* renamed from: g */
    public EMGroup f31449g;

    /* renamed from: h */
    public TextView f31450h;

    /* renamed from: i */
    public Button f31451i;

    /* renamed from: j */
    public View f31452j;

    /* renamed from: k */
    public ArrayList<ContactPersonInfo> f31453k;

    /* renamed from: l */
    public ArrayList<ContactPersonInfo> f31454l;

    /* renamed from: n */
    public C35189c f31456n;

    /* renamed from: o */
    public ConversationNewInfoHeader f31457o;

    /* renamed from: p */
    public ConversationInfoFooter f31458p;

    /* renamed from: q */
    public C9885f3 f31459q;

    /* renamed from: v */
    public C24183b f31464v;

    /* renamed from: x */
    public ChatCourseInfo f31466x;

    /* renamed from: y */
    public boolean f31467y;

    /* renamed from: z */
    public LiveData<List<ContactPersonInfo>> f31468z;

    /* renamed from: m */
    public List<UserFlower> f31455m = null;

    /* renamed from: r */
    public boolean f31460r = false;

    /* renamed from: s */
    public boolean f31461s = false;

    /* renamed from: t */
    public int f31462t = 5;

    /* renamed from: u */
    public ExecutorService f31463u = Executors.newSingleThreadExecutor();

    /* renamed from: w */
    public Handler f31465w = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$a */
    public class DialogInterfaceOnClickListenerC9379a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31469a;

        public DialogInterfaceOnClickListenerC9379a(final CustomerDialog val$cd) {
            this.f31469a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31469a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$a0 */
    public class DialogInterfaceOnClickListenerC9380a0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31471a;

        public DialogInterfaceOnClickListenerC9380a0(final ContactPersonInfo val$member) {
            this.f31471a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupDetailActivity.this.m36262z5(this.f31471a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$b */
    public class DialogInterfaceOnClickListenerC9381b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31473a;

        public DialogInterfaceOnClickListenerC9381b(final ContactPersonInfo val$member) {
            this.f31473a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupDetailActivity.this.m36259w5(this.f31473a, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$c */
    public class C9382c implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31475a;

        public C9382c(final List val$list_uid_not_exist) {
            this.f31475a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ConversationNewGroupDetailActivity.this)) {
                return;
            }
            ConversationNewGroupDetailActivity.this.f31454l.clear();
            if (contactPersonInfos != null) {
                ConversationNewGroupDetailActivity.this.f31454l.addAll(contactPersonInfos);
            }
            if (!this.f31475a.isEmpty()) {
                ConversationNewGroupDetailActivity.this.m36239I5(this.f31475a);
            }
            ConversationNewGroupDetailActivity.this.m36242P5();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$d */
    public class C9383d implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31477a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31478b;

        /* renamed from: c */
        public final /* synthetic */ List f31479c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationNewGroupDetailActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!this.val$arrayList.isEmpty() && ConversationNewGroupDetailActivity.this.f31454l.size() < this.val$arrayList.size()) {
                    ConversationNewGroupDetailActivity.this.f31454l.clear();
                    ConversationNewGroupDetailActivity.this.f31454l.addAll(this.val$arrayList);
                    if (ConversationNewGroupDetailActivity.this.f31454l.size() <= ConversationNewGroupDetailActivity.this.f31462t) {
                        ConversationNewGroupDetailActivity.this.m36242P5();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9383d(final List val$list_uid, final boolean val$reLoadMemberFromWeb, final List val$list_uid_not_exist) {
            this.f31477a = val$list_uid;
            this.f31478b = val$reLoadMemberFromWeb;
            this.f31479c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m36270a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            if (ConversationNewGroupDetailActivity.this.f31449g != null) {
                List list = this.f31477a;
                if (list == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                if (list.size() <= 1) {
                    ConversationNewGroupDetailActivity.this.f31461s = false;
                }
                String owner = ConversationNewGroupDetailActivity.this.f31449g.getOwner();
                boolean z11 = false;
                int i11 = 0;
                for (String str : this.f31477a) {
                    try {
                        contactPersonInfoM139874Q = ConversationNewGroupDetailActivity.this.f31456n.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (C8717g0.m33269d1(ConversationNewGroupDetailActivity.this.f31449g, str)) {
                            contactPersonInfoM139874Q.setMute(1);
                        } else {
                            contactPersonInfoM139874Q.setMute(0);
                        }
                        if (str.equals(owner)) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else if (C8717g0.m33261Z0(ConversationNewGroupDetailActivity.this.f31449g, str)) {
                            contactPersonInfoM139874Q.setManager(1);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        if (!z11 && contactPersonInfoM139874Q.isSmartService()) {
                            z11 = true;
                        }
                        arrayList.add(contactPersonInfoM139874Q);
                        if (this.f31478b) {
                            this.f31479c.add(str);
                        }
                    } else {
                        arrayList.add(ConversationNewGroupDetailActivity.this.m36261y5(str));
                        this.f31479c.add(str);
                    }
                    i11++;
                    if (i11 % 5 == 0) {
                        ConversationNewGroupDetailActivity.this.runOnUiThread(new a(new ArrayList(arrayList)));
                    }
                }
                if (z11) {
                    C8768q1.m33722A2(arrayList);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM36270a = m36270a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM36270a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$e */
    public class RunnableC9384e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9384e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ConversationNewGroupDetailActivity.this.f31445c.getFirstVisiblePosition() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ConversationNewGroupDetailActivity.this.f31445c.getChildAt(0).getTop() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ConversationNewGroupDetailActivity.this.f31445c.m107074y();
            if (ConversationNewGroupDetailActivity.this.f31445c.getChildCount() >= ConversationNewGroupDetailActivity.this.f31445c.getCount() || ConversationNewGroupDetailActivity.this.f31445c.getChildCount() == 0) {
                ConversationNewGroupDetailActivity.this.f31458p.f33936i.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$f */
    public class DialogInterfaceOnClickListenerC9385f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31481a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31482b;

        public DialogInterfaceOnClickListenerC9385f(final EMGroup val$groupInfo, final boolean val$dismiss) {
            this.f31481a = val$groupInfo;
            this.f31482b = val$dismiss;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupDetailActivity.this.m36235C5(this.f31481a, this.f31482b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$g */
    public class DialogInterfaceOnClickListenerC9386g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31484a;

        public DialogInterfaceOnClickListenerC9386g(final EMGroup val$groupInfo) {
            this.f31484a = val$groupInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupDetailActivity.this.m36234A5(this.f31484a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$h */
    public class C9387h implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f31486a;

        public C9387h(final String val$groupId) {
            this.f31486a = val$groupId;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!ConversationNewGroupDetailActivity.this.isFinishing() && apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData == null) {
                    errorMsg = "操作失败";
                } else {
                    if (tData.getResult() == 1) {
                        ConversationFolderManager.m32731F(C6759c.m24570a()).m32757R(this.f31486a, null);
                        C6335d.m22919d().m23008u().mo22909i(ConversationNewGroupDetailActivity.f31439A, "deleteConversation dismissGroup");
                        EMClient.getInstance().chatManager().deleteConversation(this.f31486a, true);
                        EventBus.getDefault().post(new C0135b(1, this.f31486a));
                        C8794v2.m34189q(C6759c.m24570a()).m34194n(this.f31486a, null);
                        if (C26119y.m106919e0(ConversationNewGroupDetailActivity.this)) {
                            return;
                        }
                        ConversationNewGroupDetailActivity.this.setResult(2);
                        ConversationNewGroupDetailActivity.this.finish();
                        return;
                    }
                    if (!TextUtils.isEmpty(tData.getErrorMsg())) {
                        errorMsg = tData.getErrorMsg();
                    }
                }
                C6518a.m23606k(C6759c.m24570a(), errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$i */
    public class C9388i implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31488a;

        public C9388i(final ContactPersonInfo val$member) {
            this.f31488a = val$member;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            Iterator it = ConversationNewGroupDetailActivity.this.f31454l.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                if (this.f31488a.getUid().equals(contactPersonInfo.getUid())) {
                    ConversationNewGroupDetailActivity.this.f31454l.remove(contactPersonInfo);
                    break;
                }
            }
            ConversationNewGroupDetailActivity.this.m36265O5(false);
            ConversationNewGroupDetailActivity.this.setResult(1, null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$j */
    public class C9389j implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31490a;

        public C9389j(final ContactPersonInfo val$member) {
            this.f31490a = val$member;
        }

        /* renamed from: a */
        public Boolean m36273a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f31490a.getMute() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f31490a.getUid());
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupDetailActivity.this.f31448f, arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                ContactPersonInfo contactPersonInfoM139874Q = ConversationNewGroupDetailActivity.this.f31456n.m139874Q(this.f31490a.getUid());
                if (contactPersonInfoM139874Q != null && !TextUtils.isEmpty(contactPersonInfoM139874Q.getPuid())) {
                    arrayList2.add(contactPersonInfoM139874Q.getPuid());
                    if (ConversationNewGroupDetailActivity.this.f31467y) {
                        HashMap map = new HashMap();
                        map.put("chatId", ConversationNewGroupDetailActivity.this.f31448f + "");
                        String puid = contactPersonInfoM139874Q.getPuid();
                        map.put("userIds", puid);
                        map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                        map.put("enc", C33964j.m137169c(ConversationNewGroupDetailActivity.this.f31448f + puid + "uhZxJkJmck"));
                        C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168553P(map).execute();
                        if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                            try {
                                if (new JSONObject(c39533e0Execute2.m160413a()).optInt("result", 0) == 1) {
                                    c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168583k(ConversationNewGroupDetailActivity.this.f31448f, arrayList2.toString()).execute();
                                } else {
                                    Boolean bool = Boolean.FALSE;
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    return bool;
                                }
                            } catch (JSONException unused) {
                                Boolean bool2 = Boolean.FALSE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return bool2;
                            }
                        } else {
                            Boolean bool3 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool3;
                        }
                    } else {
                        c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationNewGroupDetailActivity.this.f31448f, arrayList2.toString()).execute();
                    }
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                        ConversationNewGroupDetailActivity conversationNewGroupDetailActivity = ConversationNewGroupDetailActivity.this;
                        conversationNewGroupDetailActivity.f31449g = C8717g0.m33303p0(conversationNewGroupDetailActivity.f31448f, true);
                        C8717g0.m33259Y(ConversationNewGroupDetailActivity.this.f31449g);
                        Boolean bool4 = Boolean.TRUE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool4;
                    }
                }
            } catch (HyphenateException e11) {
                e = e11;
                C6335d.m22919d().m23008u().mo22907e(ConversationNewGroupDetailActivity.f31439A, "delMember error:" + e.getMessage());
                Boolean bool5 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            } catch (IOException e12) {
                e = e12;
                C6335d.m22919d().m23008u().mo22907e(ConversationNewGroupDetailActivity.f31439A, "delMember error:" + e.getMessage());
                Boolean bool52 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool52;
            }
            Boolean bool522 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool522;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM36273a = m36273a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36273a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$k */
    public class C9390k implements C9885f3.i {
        public C9390k() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ConversationNewGroupDetailActivity.this.f31445c.m107220N();
            if (delMember == null) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36241K5(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.m36260x5(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.m36260x5(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.f31445c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36237F5(member, true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.f31445c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36259w5(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.f31445c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36237F5(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
            ConversationNewGroupDetailActivity.this.f31445c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36240J5(member);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$l */
    public class C9391l implements InterfaceC40499d<Boolean> {
        public C9391l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationNewGroupDetailActivity.this.m36265O5(false);
                ConversationNewGroupDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$m */
    public class C9392m implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31494a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31495b;

        public C9392m(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31494a = val$member;
            this.f31495b = val$add;
        }

        /* renamed from: a */
        public Boolean m36275a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f31494a.getUid());
                if (this.f31495b) {
                    EMClient.getInstance().groupManager().muteGroupMembers(ConversationNewGroupDetailActivity.this.f31448f, arrayList, 31104000000L);
                } else {
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupDetailActivity.this.f31448f, arrayList);
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM36275a = m36275a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36275a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$n */
    public class C9393n implements InterfaceC40499d<Boolean> {
        public C9393n() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationNewGroupDetailActivity.this.m36265O5(false);
                ConversationNewGroupDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$o */
    public class C9394o implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31498a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31499b;

        public C9394o(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31498a = val$member;
            this.f31499b = val$add;
        }

        /* renamed from: a */
        public Boolean m36277a() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (ConversationNewGroupDetailActivity.this.f31467y) {
                    HashMap map = new HashMap();
                    map.put("chatId", ConversationNewGroupDetailActivity.this.f31448f + "");
                    String puid = this.f31498a.getPuid();
                    map.put("userIds", puid);
                    map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                    if (this.f31499b) {
                        str = "1";
                    } else {
                        str = "3";
                    }
                    map.put("role", str);
                    map.put("enc", C33964j.m137169c(ConversationNewGroupDetailActivity.this.f31448f + puid + str + "uhZxJkJmck"));
                    C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168580i(map).execute();
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                        try {
                            if (new JSONObject(c39533e0Execute.m160413a()).optInt("result", 0) == 1) {
                                if (this.f31499b) {
                                    EMClient.getInstance().groupManager().addGroupAdmin(ConversationNewGroupDetailActivity.this.f31448f, this.f31498a.getUid());
                                    if (this.f31498a.getMute() == 1) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(this.f31498a.getUid());
                                        EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupDetailActivity.this.f31448f, arrayList);
                                    }
                                } else {
                                    EMClient.getInstance().groupManager().removeGroupAdmin(ConversationNewGroupDetailActivity.this.f31448f, this.f31498a.getUid());
                                }
                                ConversationNewGroupDetailActivity conversationNewGroupDetailActivity = ConversationNewGroupDetailActivity.this;
                                conversationNewGroupDetailActivity.f31449g = C8717g0.m33300o0(conversationNewGroupDetailActivity.f31448f);
                                C8717g0.m33259Y(ConversationNewGroupDetailActivity.this.f31449g);
                            } else {
                                Boolean bool = Boolean.FALSE;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                return bool;
                            }
                        } catch (JSONException unused) {
                            Boolean bool2 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool2;
                        }
                    } else {
                        Boolean bool3 = Boolean.FALSE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool3;
                    }
                } else {
                    if (this.f31499b) {
                        EMClient.getInstance().groupManager().addGroupAdmin(ConversationNewGroupDetailActivity.this.f31448f, this.f31498a.getUid());
                        if (this.f31498a.getMute() == 1) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(this.f31498a.getUid());
                            EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupDetailActivity.this.f31448f, arrayList2);
                        }
                    } else {
                        EMClient.getInstance().groupManager().removeGroupAdmin(ConversationNewGroupDetailActivity.this.f31448f, this.f31498a.getUid());
                    }
                    ConversationNewGroupDetailActivity conversationNewGroupDetailActivity2 = ConversationNewGroupDetailActivity.this;
                    conversationNewGroupDetailActivity2.f31449g = C8717g0.m33300o0(conversationNewGroupDetailActivity2.f31448f);
                    C8717g0.m33259Y(ConversationNewGroupDetailActivity.this.f31449g);
                }
                Boolean bool4 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool4;
            } catch (HyphenateException e11) {
                e = e11;
                e.printStackTrace();
                Boolean bool5 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            } catch (IOException e12) {
                e = e12;
                e.printStackTrace();
                Boolean bool52 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool52;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM36277a = m36277a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36277a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$p */
    public class C9395p implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31501a;

        public C9395p(final EMGroup val$groupInfo) {
            this.f31501a = val$groupInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            ConversationFolderManager.m32731F(ConversationNewGroupDetailActivity.this).m32757R(this.f31501a.getGroupId(), null);
            EventBus.getDefault().post(new C0135b(1, this.f31501a.getGroupId()));
            ConversationNewGroupDetailActivity.this.setResult(2);
            C8794v2.m34189q(ConversationNewGroupDetailActivity.this).m34194n(this.f31501a.getGroupId(), null);
            ConversationNewGroupDetailActivity.this.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationNewGroupDetailActivity.this.f31447e.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$q */
    public class C9396q implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31503a;

        /* renamed from: b */
        public final /* synthetic */ EMGroup f31504b;

        public C9396q(final boolean val$dismiss, final EMGroup val$groupInfo) {
            this.f31503a = val$dismiss;
            this.f31504b = val$groupInfo;
        }

        /* renamed from: a */
        public Boolean m36279a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (HyphenateException | IOException e11) {
                e11.printStackTrace();
            }
            if (this.f31503a) {
                EMClient.getInstance().groupManager().destroyGroup(this.f31504b.getGroupId());
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(AccountManager.m97946E().m97969F().getPuid());
            if (ConversationNewGroupDetailActivity.this.f31467y) {
                HashMap map = new HashMap();
                map.put("chatId", ConversationNewGroupDetailActivity.this.f31448f + "");
                String puid = AccountManager.m97946E().m97969F().getPuid();
                map.put("userIds", puid);
                map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                map.put("enc", C33964j.m137169c(ConversationNewGroupDetailActivity.this.f31448f + puid + "uhZxJkJmck"));
                C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168553P(map).execute();
                if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                    try {
                        if (new JSONObject(c39533e0Execute2.m160413a()).optInt("result", 0) == 1) {
                            c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168583k(ConversationNewGroupDetailActivity.this.f31448f, arrayList.toString()).execute();
                        } else {
                            Boolean bool2 = Boolean.FALSE;
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bool2;
                        }
                    } catch (JSONException unused) {
                        Boolean bool3 = Boolean.FALSE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool3;
                    }
                } else {
                    Boolean bool4 = Boolean.FALSE;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return bool4;
                }
            } else {
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationNewGroupDetailActivity.this.f31448f, arrayList.toString()).execute();
            }
            if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                Boolean bool5 = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            }
            Boolean bool6 = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool6;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM36279a = m36279a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36279a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$r */
    public class ViewOnClickListenerC9397r implements View.OnClickListener {
        public ViewOnClickListenerC9397r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupDetailActivity.this.m36264L5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$s */
    public class C9398s implements Observer<List<ContactPersonInfo>> {
        public C9398s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (contactPersonInfos == null || contactPersonInfos.isEmpty()) {
                return;
            }
            ConversationNewGroupDetailActivity.this.m36265O5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$t */
    public class C9399t implements AdapterView.OnItemClickListener {
        public C9399t() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo == null) {
                NBSActionInstrumentation.onItemClickExit();
            } else if (contactPersonInfo.getMemberType() != 0) {
                NBSActionInstrumentation.onItemClickExit();
            } else {
                ConversationNewGroupDetailActivity.this.m36268j8(contactPersonInfo.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$u */
    public class ViewOnClickListenerC9400u implements View.OnClickListener {
        public ViewOnClickListenerC9400u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupDetailActivity.this.f31445c.smoothScrollToPosition(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$v */
    public class ViewOnClickListenerC9401v implements View.OnClickListener {
        public ViewOnClickListenerC9401v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupDetailActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$w */
    public class ViewOnClickListenerC9402w implements View.OnClickListener {
        public ViewOnClickListenerC9402w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupDetailActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$x */
    public class C9403x implements InterfaceC40499d<Void> {
        public C9403x() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ConversationNewGroupDetailActivity conversationNewGroupDetailActivity = ConversationNewGroupDetailActivity.this;
            conversationNewGroupDetailActivity.f31449g = C8717g0.m33298n0(conversationNewGroupDetailActivity.f31448f);
            ConversationNewGroupDetailActivity.this.m36265O5(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$y */
    public class C9404y implements InterfaceC40498c<Void> {
        public C9404y() {
        }

        /* renamed from: a */
        public Void m36282a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33303p0(ConversationNewGroupDetailActivity.this.f31448f, true);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22908e(ConversationNewGroupDetailActivity.f31439A, "delMember error", e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36282a = m36282a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36282a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupDetailActivity$z */
    public class DialogInterfaceOnClickListenerC9405z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31514a;

        public DialogInterfaceOnClickListenerC9405z(final CustomerDialog val$cd) {
            this.f31514a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31514a.dismiss();
        }
    }

    /* renamed from: j8 */
    public void m36268j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(this, null, uId);
        intentM101055b.putExtra("extroInfo", m36236E5());
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", this.f31466x);
        startActivityForResult(intentM101055b, 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m36235C5(final EMGroup groupInfo, final boolean dismiss) {
        this.f31447e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9396q(dismiss, groupInfo)).mo31205b(new C9395p(groupInfo));
    }

    /* renamed from: E5 */
    private String m36236E5() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f31449g.getGroupId());
            jSONObject.put("chatName", C8717g0.m33260Y0(this.f31449g) ? "未命名" : this.f31449g.getGroupName());
            ContactPersonInfo contactPersonInfoM139874Q = this.f31456n.m139874Q(this.f31449g.getOwner());
            if (contactPersonInfoM139874Q != null) {
                jSONObject.put("groupOwner", contactPersonInfoM139874Q.getShowName());
                jSONObject.put("groupOwnerPuid", contactPersonInfoM139874Q.getPuid());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F5 */
    public void m36237F5(ContactPersonInfo member, boolean add) {
        this.f31447e.setBackgroundColor(0);
        this.f31447e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9392m(member, add)).mo31205b(new C9391l());
    }

    /* renamed from: G5 */
    private void m36238G5() {
        this.f31445c = (SwipeListView) findViewById(C8207R.id.lvGroupUser);
        this.f31450h = (TextView) findViewById(C8207R.id.tvTitle);
        this.f31451i = (Button) findViewById(C8207R.id.btnRight);
        this.f31447e = findViewById(C8207R.id.viewLoading);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f31446d = button;
        button.setVisibility(8);
        this.f31446d.setOnClickListener(new ViewOnClickListenerC9401v());
        this.f31451i.setText(C8207R.string.f26861ok);
        this.f31451i.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f31451i.setVisibility(0);
        this.f31451i.setOnClickListener(new ViewOnClickListenerC9402w());
        this.f31452j = findViewById(C8207R.id.viewTitleBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m36239I5(List<String> uids) {
        LiveData<List<ContactPersonInfo>> liveData = this.f31468z;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<List<ContactPersonInfo>> liveDataM98534o = C24192k.m98527i(this).m98534o(uids);
        this.f31468z = liveDataM98534o;
        liveDataM98534o.observe(this, new C9398s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m36240J5(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f31467y) {
            customerDialog.m24858C("确定要把" + member.getShowName() + "设为教师吗");
        } else {
            customerDialog.m24858C(getString(C8207R.string.message_chat_group_add_admin, member.getShowName()));
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9379a(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9381b(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m36241K5(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.something_delete_resource);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9405z(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC9380a0(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P5 */
    public void m36242P5() {
        this.f31453k.clear();
        if (this.f31462t >= this.f31449g.getAdminList().size() + this.f31449g.getMembers().size() + 1) {
            this.f31453k.addAll(this.f31454l);
            this.f31458p.f33935h.setVisibility(8);
            this.f31458p.f33936i.setVisibility(0);
        } else {
            this.f31458p.f33935h.setVisibility(0);
            this.f31458p.f33936i.setVisibility(8);
            if (this.f31462t < this.f31454l.size()) {
                this.f31453k.addAll(this.f31454l.subList(0, this.f31462t));
            } else {
                this.f31453k.addAll(this.f31454l);
            }
        }
        if (this.f31449g.getAdminList().size() + this.f31449g.getMembers().size() < 5) {
            this.f31465w.postDelayed(new RunnableC9384e(), 50L);
        }
        C9885f3 c9885f3 = this.f31459q;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w5 */
    public void m36259w5(final ContactPersonInfo member, boolean add) {
        this.f31447e.setBackgroundColor(0);
        this.f31447e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9394o(member, add)).mo31205b(new C9393n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m36260x5(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this, 65287, uid, !add);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m36262z5(final ContactPersonInfo member) {
        this.f31447e.setBackgroundColor(0);
        this.f31447e.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9389j(member)).mo31205b(new C9388i(member));
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationInfoFooter.InterfaceC10129c
    /* renamed from: G */
    public void mo35857G(final EMGroup groupInfo, final boolean dismiss) {
        String string = getString(C8207R.string.exit_chat_message);
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (dismiss) {
            string = getString(C8207R.string.dismiss_chat_message);
        }
        customerDialog.m24858C(string).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.m24869N(getString(dismiss ? C8207R.string.grouplist_Dismiss : C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC9385f(groupInfo, dismiss));
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: L5 */
    public void m36264L5() {
        this.f31462t += 20;
        m36242P5();
    }

    /* renamed from: O5 */
    public void m36265O5(final boolean reLoadMemberFromWeb) {
        if (this.f31449g == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f31449g.getAdminList());
        arrayList.addAll(this.f31449g.getMembers());
        EMGroup eMGroup = this.f31449g;
        if (eMGroup != null) {
            String owner = eMGroup.getOwner();
            arrayList.remove(owner);
            arrayList.add(0, owner);
        }
        this.f31457o.f33981f.setVisibility(0);
        this.f31457o.f33982g.setText(getString(C8207R.string.pcenter_contents_member) + "(" + arrayList.size() + "人)");
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().m31224b(new C9383d(arrayList, reLoadMemberFromWeb, arrayList2), this.f31463u).mo31205b(new C9382c(arrayList2));
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationInfoFooter.InterfaceC10129c
    /* renamed from: R */
    public void mo35862R(EMGroup groupInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.dismiss_chat_message).m24864I(getString(C8207R.string.comment_cancle), null).m24867L(C8207R.string.grouplist_Dismiss, new DialogInterfaceOnClickListenerC9386g(groupInfo));
        customerDialog.show();
    }

    public void initData() {
        ChatCourseInfo chatCourseInfo;
        EMGroup eMGroup = this.f31449g;
        if (eMGroup != null) {
            this.f31460r = eMGroup.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
            if (this.f31457o == null) {
                ConversationNewInfoHeader conversationNewInfoHeader = new ConversationNewInfoHeader(this);
                this.f31457o = conversationNewInfoHeader;
                this.f31445c.addHeaderView(conversationNewInfoHeader);
            }
            this.f31457o.setGroupInfoHeaderListener(this);
            if (this.f31467y && (chatCourseInfo = this.f31466x) != null) {
                this.f31457o.setChatCourseInfo(chatCourseInfo);
            }
            this.f31457o.setGroupData(this.f31449g);
            try {
                this.f31450h.setText(C8717g0.m33260Y0(this.f31449g) ? "新建群聊" : this.f31449g.getGroupName());
                ContactPersonInfo contactPersonInfoM139874Q = this.f31456n.m139874Q(this.f31449g.getOwner());
                if (contactPersonInfoM139874Q != null) {
                    this.f31454l.add(contactPersonInfoM139874Q);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: j2 */
    public void m36267j2() {
        if (this.f31449g != null) {
            Intent intent = new Intent(this, (Class<?>) AllContactNewFragment2.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("classChat", this.f31467y);
            bundle.putBoolean("showDeptList", true);
            bundle.putBoolean("showSearchHeader", true);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
            bundle.putInt("newTeamDept", 2);
            bundle.putString("from", "addGroupMember");
            bundle.putBoolean("showSelectMessage", false);
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putInt("chatSign", 2);
            bundle.putString("imGroupId", this.f31449g.getGroupId());
            C38006a.m156581c(this.f31454l);
            intent.putExtras(bundle);
            startFragmentForResult(intent, 22);
            if (this.f31467y) {
                return;
            }
            C24204b.m98717g();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f31461s) {
            super.onBackPressed();
        } else {
            this.f31461s = false;
            m36265O5(false);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f31464v.m98438q();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m36234A5(EMGroup emGroup) {
        ((InterfaceC41629a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC41629a.class)).m168592t(emGroup.getGroupId()).observeForever(new C9387h(emGroup.getGroupId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public ContactPersonInfo m36261y5(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* renamed from: H5 */
    public void m36263H5() {
        C40496a.m164887c().m31224b(new C9404y(), this.f31463u).mo31205b(new C9403x());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationNewInfoHeader.InterfaceC10143g
    /* renamed from: h */
    public void mo36266h() {
        m36267j2();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 22) {
            if (resultCode == -1) {
                if (this.f31458p == null) {
                    ConversationInfoFooter conversationInfoFooter = new ConversationInfoFooter(this);
                    this.f31458p = conversationInfoFooter;
                    this.f31445c.addFooterView(conversationInfoFooter);
                    this.f31458p.f33935h.setOnClickListener(new ViewOnClickListenerC9397r());
                }
                m36265O5(false);
                C9885f3 c9885f3 = this.f31459q;
                if (c9885f3 != null && c9885f3.getCount() > 0) {
                    this.f31457o.f33981f.setVisibility(0);
                }
                m36263H5();
                return;
            }
            return;
        }
        if (requestCode == 65287) {
            if (resultCode == -1) {
                this.f31459q.notifyDataSetChanged();
            }
        } else if (requestCode == 23) {
            m36265O5(false);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_conversation_detail);
        this.f31456n = C35189c.m139842N(this);
        m36238G5();
        this.f31464v = new C24183b(this);
        this.f31455m = new ArrayList();
        this.f31450h.setText(getString(C8207R.string.pcenter_wechat_GroupChatInfo));
        this.f31453k = new ArrayList<>();
        this.f31454l = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("imGroupName");
        this.f31448f = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f31449g = C8717g0.m33298n0(this.f31448f);
        }
        if (this.f31449g == null) {
            C6518a.m23606k(this, "获取群聊详情失败!").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f31466x = (ChatCourseInfo) getIntent().getParcelableExtra("courseInfo");
        GroupAuth groupAuth = new GroupAuth();
        String uid = AccountManager.m97946E().m97969F().getUid();
        this.f31467y = C8768q1.m33757l1(this.f31449g);
        boolean zM33775t1 = C8768q1.m33775t1(this.f31449g);
        if (this.f31449g.getOwner().equals(uid) || C8717g0.m33261Z0(this.f31449g, uid)) {
            groupAuth.setShowSignbanSet(1);
            if (!zM33775t1) {
                groupAuth.setDelMem(1);
            }
            if (this.f31449g.getOwner().equals(uid) && !zM33775t1) {
                groupAuth.setAddManager(1);
            }
            this.f31445c.m107217F(SwipeListView.f100641V0);
        }
        C9885f3 c9885f3 = new C9885f3(this, this.f31453k, groupAuth, this.f31455m, this.f31467y);
        this.f31459q = c9885f3;
        c9885f3.m37979j(this.f31464v);
        this.f31459q.m37981l(new C9390k());
        initData();
        this.f31445c.setAdapter((BaseAdapter) this.f31459q);
        this.f31445c.m107073x(false);
        this.f31445c.setOnItemClickListener(new C9399t());
        this.f31447e.setBackgroundColor(0);
        this.f31452j.setOnClickListener(new ViewOnClickListenerC9400u());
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
        C9885f3 c9885f3 = this.f31459q;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
