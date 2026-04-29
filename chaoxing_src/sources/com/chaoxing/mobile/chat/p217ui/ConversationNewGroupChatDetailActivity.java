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
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.chat.widget.ConversationInfoFooter;
import com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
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
import com.fanzhou.C25727R;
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
public class ConversationNewGroupChatDetailActivity extends BaseActivity2 implements ConversationNewGroupChatHeader.InterfaceC10136g, ConversationInfoFooter.InterfaceC10129c {

    /* renamed from: B */
    public static final String f31360B = "ConversationNewGroupChatDetailActivity";

    /* renamed from: C */
    public static final int f31361C = 2;

    /* renamed from: D */
    public static final int f31362D = 22;

    /* renamed from: E */
    public static final int f31363E = 23;

    /* renamed from: F */
    public static final int f31364F = 65287;

    /* renamed from: G */
    public static final int f31365G = 20;

    /* renamed from: A */
    public LiveData<List<ContactPersonInfo>> f31366A;

    /* renamed from: c */
    public SwipeListView f31367c;

    /* renamed from: d */
    public Button f31368d;

    /* renamed from: e */
    public Button f31369e;

    /* renamed from: f */
    public View f31370f;

    /* renamed from: g */
    public String f31371g;

    /* renamed from: h */
    public EMGroup f31372h;

    /* renamed from: i */
    public TextView f31373i;

    /* renamed from: j */
    public Button f31374j;

    /* renamed from: k */
    public View f31375k;

    /* renamed from: l */
    public ArrayList<ContactPersonInfo> f31376l;

    /* renamed from: m */
    public ArrayList<ContactPersonInfo> f31377m;

    /* renamed from: o */
    public C35189c f31379o;

    /* renamed from: p */
    public ConversationNewGroupChatHeader f31380p;

    /* renamed from: q */
    public ConversationInfoFooter f31381q;

    /* renamed from: r */
    public C9885f3 f31382r;

    /* renamed from: w */
    public C24183b f31387w;

    /* renamed from: y */
    public ChatCourseInfo f31389y;

    /* renamed from: z */
    public boolean f31390z;

    /* renamed from: n */
    public List<UserFlower> f31378n = null;

    /* renamed from: s */
    public boolean f31383s = false;

    /* renamed from: t */
    public boolean f31384t = false;

    /* renamed from: u */
    public int f31385u = 5;

    /* renamed from: v */
    public ExecutorService f31386v = Executors.newSingleThreadExecutor();

    /* renamed from: x */
    public Handler f31388x = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$a */
    public class DialogInterfaceOnClickListenerC9351a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31391a;

        public DialogInterfaceOnClickListenerC9351a(final ContactPersonInfo val$member) {
            this.f31391a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupChatDetailActivity.this.m36183A5(this.f31391a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$a0 */
    public class C9352a0 implements InterfaceC40498c<Void> {
        public C9352a0() {
        }

        /* renamed from: a */
        public Void m36220a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C8717g0.m33303p0(ConversationNewGroupChatDetailActivity.this.f31371g, true);
            } catch (HyphenateException e11) {
                C6335d.m22919d().m23008u().mo22907e(ConversationNewGroupChatDetailActivity.f31360B, "loadGroupInfo error:" + e11.getMessage());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM36220a = m36220a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM36220a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$b */
    public class DialogInterfaceOnClickListenerC9353b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31394a;

        public DialogInterfaceOnClickListenerC9353b(final CustomerDialog val$cd) {
            this.f31394a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31394a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$b0 */
    public class DialogInterfaceOnClickListenerC9354b0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f31396a;

        public DialogInterfaceOnClickListenerC9354b0(final CustomerDialog val$cd) {
            this.f31396a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f31396a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$c */
    public class DialogInterfaceOnClickListenerC9355c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31398a;

        public DialogInterfaceOnClickListenerC9355c(final ContactPersonInfo val$member) {
            this.f31398a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupChatDetailActivity.this.m36210x5(this.f31398a, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$d */
    public class C9356d implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31400a;

        public C9356d(final List val$list_uid_not_exist) {
            this.f31400a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ConversationNewGroupChatDetailActivity.this)) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.f31377m.clear();
            if (contactPersonInfos != null) {
                ConversationNewGroupChatDetailActivity.this.f31377m.addAll(contactPersonInfos);
            }
            if (!this.f31400a.isEmpty()) {
                ConversationNewGroupChatDetailActivity.this.m36189J5(this.f31400a);
            }
            ConversationNewGroupChatDetailActivity.this.m36192T5();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$e */
    public class C9357e implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f31402a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31403b;

        /* renamed from: c */
        public final /* synthetic */ List f31404c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ConversationNewGroupChatDetailActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!this.val$arrayList.isEmpty() && ConversationNewGroupChatDetailActivity.this.f31377m.size() < this.val$arrayList.size()) {
                    ConversationNewGroupChatDetailActivity.this.f31377m.clear();
                    ConversationNewGroupChatDetailActivity.this.f31377m.addAll(this.val$arrayList);
                    if (ConversationNewGroupChatDetailActivity.this.f31377m.size() <= ConversationNewGroupChatDetailActivity.this.f31385u) {
                        ConversationNewGroupChatDetailActivity.this.m36192T5();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9357e(final List val$list_uid, final boolean val$reLoadMemberFromWeb, final List val$list_uid_not_exist) {
            this.f31402a = val$list_uid;
            this.f31403b = val$reLoadMemberFromWeb;
            this.f31404c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m36222a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            if (ConversationNewGroupChatDetailActivity.this.f31372h != null) {
                List list = this.f31402a;
                if (list == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                if (list.size() <= 1) {
                    ConversationNewGroupChatDetailActivity.this.f31384t = false;
                }
                String owner = ConversationNewGroupChatDetailActivity.this.f31372h.getOwner();
                boolean z11 = false;
                int i11 = 0;
                for (String str : this.f31402a) {
                    try {
                        contactPersonInfoM139874Q = ConversationNewGroupChatDetailActivity.this.f31379o.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (C8717g0.m33269d1(ConversationNewGroupChatDetailActivity.this.f31372h, str)) {
                            contactPersonInfoM139874Q.setMute(1);
                        } else {
                            contactPersonInfoM139874Q.setMute(0);
                        }
                        if (str.equals(owner)) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else if (C8717g0.m33261Z0(ConversationNewGroupChatDetailActivity.this.f31372h, str)) {
                            contactPersonInfoM139874Q.setManager(1);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        if (!z11 && contactPersonInfoM139874Q.isSmartService()) {
                            z11 = true;
                        }
                        arrayList.add(contactPersonInfoM139874Q);
                        if (this.f31403b) {
                            this.f31404c.add(str);
                        }
                    } else {
                        arrayList.add(ConversationNewGroupChatDetailActivity.this.m36212z5(str));
                        this.f31404c.add(str);
                    }
                    i11++;
                    if (i11 % 5 == 0) {
                        ConversationNewGroupChatDetailActivity.this.runOnUiThread(new a(new ArrayList(arrayList)));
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
            ArrayList<ContactPersonInfo> arrayListM36222a = m36222a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM36222a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$f */
    public class RunnableC9358f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9358f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ConversationNewGroupChatDetailActivity.this.f31367c.getFirstVisiblePosition() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ConversationNewGroupChatDetailActivity.this.f31367c.getChildAt(0).getTop() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ConversationNewGroupChatDetailActivity.this.f31367c.m107074y();
            if (ConversationNewGroupChatDetailActivity.this.f31367c.getChildCount() >= ConversationNewGroupChatDetailActivity.this.f31367c.getCount() || ConversationNewGroupChatDetailActivity.this.f31367c.getChildCount() == 0) {
                ConversationNewGroupChatDetailActivity.this.f31381q.f33936i.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$g */
    public class DialogInterfaceOnClickListenerC9359g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31406a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31407b;

        public DialogInterfaceOnClickListenerC9359g(final EMGroup val$groupInfo, final boolean val$dismiss) {
            this.f31406a = val$groupInfo;
            this.f31407b = val$dismiss;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupChatDetailActivity.this.m36185E5(this.f31406a, this.f31407b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$h */
    public class DialogInterfaceOnClickListenerC9360h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31409a;

        public DialogInterfaceOnClickListenerC9360h(final EMGroup val$groupInfo) {
            this.f31409a = val$groupInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationNewGroupChatDetailActivity.this.m36184C5(this.f31409a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$i */
    public class C9361i implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f31411a;

        public C9361i(final String val$groupId) {
            this.f31411a = val$groupId;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!ConversationNewGroupChatDetailActivity.this.isFinishing() && apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData == null) {
                    errorMsg = "操作失败";
                } else {
                    if (tData.getResult() == 1) {
                        ConversationFolderManager.m32731F(C6759c.m24570a()).m32757R(this.f31411a, null);
                        C6335d.m22919d().m23008u().mo22909i(ConversationNewGroupChatDetailActivity.f31360B, "deleteConversation dismissGroup");
                        EMClient.getInstance().chatManager().deleteConversation(this.f31411a, true);
                        EventBus.getDefault().post(new C0135b(1, this.f31411a));
                        C8794v2.m34189q(C6759c.m24570a()).m34194n(this.f31411a, null);
                        if (C26119y.m106919e0(ConversationNewGroupChatDetailActivity.this)) {
                            return;
                        }
                        ConversationNewGroupChatDetailActivity.this.setResult(2);
                        ConversationNewGroupChatDetailActivity.this.finish();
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
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$j */
    public class C9362j implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31413a;

        public C9362j(final ContactPersonInfo val$member) {
            this.f31413a = val$member;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            Iterator it = ConversationNewGroupChatDetailActivity.this.f31377m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                if (this.f31413a.getUid().equals(contactPersonInfo.getUid())) {
                    ConversationNewGroupChatDetailActivity.this.f31377m.remove(contactPersonInfo);
                    break;
                }
            }
            ConversationNewGroupChatDetailActivity.this.m36216R5(false);
            ConversationNewGroupChatDetailActivity.this.setResult(1, null);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$k */
    public class C9363k implements C9885f3.i {
        public C9363k() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ConversationNewGroupChatDetailActivity.this.f31367c.m107220N();
            if (delMember == null) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36191O5(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.m36211y5(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.m36211y5(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.f31367c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36187G5(member, true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.f31367c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36210x5(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.f31367c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36187G5(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
            ConversationNewGroupChatDetailActivity.this.f31367c.m107220N();
            if (member == null) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36190L5(member);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$l */
    public class C9364l implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31416a;

        public C9364l(final ContactPersonInfo val$member) {
            this.f31416a = val$member;
        }

        /* renamed from: a */
        public Boolean m36225a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f31416a.getMute() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f31416a.getUid());
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                ContactPersonInfo contactPersonInfoM139874Q = ConversationNewGroupChatDetailActivity.this.f31379o.m139874Q(this.f31416a.getUid());
                if (contactPersonInfoM139874Q != null && !TextUtils.isEmpty(contactPersonInfoM139874Q.getPuid())) {
                    arrayList2.add(contactPersonInfoM139874Q.getPuid());
                    if (ConversationNewGroupChatDetailActivity.this.f31390z) {
                        HashMap map = new HashMap();
                        map.put("chatId", ConversationNewGroupChatDetailActivity.this.f31371g + "");
                        String puid = contactPersonInfoM139874Q.getPuid();
                        map.put("userIds", puid);
                        map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                        map.put("enc", C33964j.m137169c(ConversationNewGroupChatDetailActivity.this.f31371g + puid + "uhZxJkJmck"));
                        C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168553P(map).execute();
                        if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                            try {
                                if (new JSONObject(c39533e0Execute2.m160413a()).optInt("result", 0) == 1) {
                                    c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168583k(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList2.toString()).execute();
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
                        c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList2.toString()).execute();
                    }
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null && c39533e0Execute.m160413a().getResult() == 1) {
                        ConversationNewGroupChatDetailActivity conversationNewGroupChatDetailActivity = ConversationNewGroupChatDetailActivity.this;
                        conversationNewGroupChatDetailActivity.f31372h = C8717g0.m33303p0(conversationNewGroupChatDetailActivity.f31371g, true);
                        C8717g0.m33259Y(ConversationNewGroupChatDetailActivity.this.f31372h);
                        Boolean bool4 = Boolean.TRUE;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return bool4;
                    }
                }
            } catch (HyphenateException e11) {
                e = e11;
                C6335d.m22919d().m23008u().mo22908e(ConversationNewGroupChatDetailActivity.f31360B, "delMember error", e);
                Boolean bool5 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool5;
            } catch (IOException e12) {
                e = e12;
                C6335d.m22919d().m23008u().mo22908e(ConversationNewGroupChatDetailActivity.f31360B, "delMember error", e);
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
            Boolean boolM36225a = m36225a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36225a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$m */
    public class C9365m implements InterfaceC40499d<Boolean> {
        public C9365m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationNewGroupChatDetailActivity.this.m36216R5(false);
                ConversationNewGroupChatDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$n */
    public class C9366n implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31419a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31420b;

        public C9366n(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31419a = val$member;
            this.f31420b = val$add;
        }

        /* renamed from: a */
        public Boolean m36227a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f31419a.getUid());
                if (this.f31420b) {
                    EMClient.getInstance().groupManager().muteGroupMembers(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList, 31104000000L);
                } else {
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList);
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
            Boolean boolM36227a = m36227a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36227a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$o */
    public class C9367o implements InterfaceC40499d<Boolean> {
        public C9367o() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
            } else {
                ConversationNewGroupChatDetailActivity.this.m36216R5(false);
                ConversationNewGroupChatDetailActivity.this.setResult(1, null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$p */
    public class C9368p implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f31423a;

        /* renamed from: b */
        public final /* synthetic */ boolean f31424b;

        public C9368p(final ContactPersonInfo val$member, final boolean val$add) {
            this.f31423a = val$member;
            this.f31424b = val$add;
        }

        /* renamed from: a */
        public Boolean m36229a() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (ConversationNewGroupChatDetailActivity.this.f31390z) {
                    HashMap map = new HashMap();
                    map.put("chatId", ConversationNewGroupChatDetailActivity.this.f31371g + "");
                    String puid = this.f31423a.getPuid();
                    map.put("userIds", puid);
                    map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                    if (this.f31424b) {
                        str = "1";
                    } else {
                        str = "3";
                    }
                    map.put("role", str);
                    map.put("enc", C33964j.m137169c(ConversationNewGroupChatDetailActivity.this.f31371g + puid + str + "uhZxJkJmck"));
                    C39533e0<String> c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168580i(map).execute();
                    if (c39533e0Execute != null && c39533e0Execute.m160413a() != null) {
                        try {
                            if (new JSONObject(c39533e0Execute.m160413a()).optInt("result", 0) == 1) {
                                if (this.f31424b) {
                                    EMClient.getInstance().groupManager().addGroupAdmin(ConversationNewGroupChatDetailActivity.this.f31371g, this.f31423a.getUid());
                                    if (this.f31423a.getMute() == 1) {
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(this.f31423a.getUid());
                                        EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList);
                                    }
                                } else {
                                    EMClient.getInstance().groupManager().removeGroupAdmin(ConversationNewGroupChatDetailActivity.this.f31371g, this.f31423a.getUid());
                                }
                                ConversationNewGroupChatDetailActivity conversationNewGroupChatDetailActivity = ConversationNewGroupChatDetailActivity.this;
                                conversationNewGroupChatDetailActivity.f31372h = C8717g0.m33300o0(conversationNewGroupChatDetailActivity.f31371g);
                                C8717g0.m33259Y(ConversationNewGroupChatDetailActivity.this.f31372h);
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
                    if (this.f31424b) {
                        EMClient.getInstance().groupManager().addGroupAdmin(ConversationNewGroupChatDetailActivity.this.f31371g, this.f31423a.getUid());
                        if (this.f31423a.getMute() == 1) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(this.f31423a.getUid());
                            EMClient.getInstance().groupManager().unMuteGroupMembers(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList2);
                        }
                    } else {
                        EMClient.getInstance().groupManager().removeGroupAdmin(ConversationNewGroupChatDetailActivity.this.f31371g, this.f31423a.getUid());
                    }
                    ConversationNewGroupChatDetailActivity conversationNewGroupChatDetailActivity2 = ConversationNewGroupChatDetailActivity.this;
                    conversationNewGroupChatDetailActivity2.f31372h = C8717g0.m33300o0(conversationNewGroupChatDetailActivity2.f31371g);
                    C8717g0.m33259Y(ConversationNewGroupChatDetailActivity.this.f31372h);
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
            Boolean boolM36229a = m36229a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36229a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$q */
    public class C9369q implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f31426a;

        public C9369q(final EMGroup val$groupInfo) {
            this.f31426a = val$groupInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
                return;
            }
            ConversationFolderManager.m32731F(ConversationNewGroupChatDetailActivity.this).m32757R(this.f31426a.getGroupId(), null);
            EventBus.getDefault().post(new C0135b(1, this.f31426a.getGroupId()));
            ConversationNewGroupChatDetailActivity.this.setResult(2);
            C8794v2.m34189q(ConversationNewGroupChatDetailActivity.this).m34194n(this.f31426a.getGroupId(), null);
            ConversationNewGroupChatDetailActivity.this.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            ConversationNewGroupChatDetailActivity.this.f31370f.setVisibility(8);
            C6518a.m23606k(ConversationNewGroupChatDetailActivity.this, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$r */
    public class C9370r implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f31428a;

        /* renamed from: b */
        public final /* synthetic */ EMGroup f31429b;

        public C9370r(final boolean val$dismiss, final EMGroup val$groupInfo) {
            this.f31428a = val$dismiss;
            this.f31429b = val$groupInfo;
        }

        /* renamed from: a */
        public Boolean m36231a() {
            C39533e0<TData<String>> c39533e0Execute;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
            } catch (HyphenateException | IOException e11) {
                e11.printStackTrace();
            }
            if (this.f31428a) {
                EMClient.getInstance().groupManager().destroyGroup(this.f31429b.getGroupId());
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(AccountManager.m97946E().m97969F().getPuid());
            if (ConversationNewGroupChatDetailActivity.this.f31390z) {
                HashMap map = new HashMap();
                map.put("chatId", ConversationNewGroupChatDetailActivity.this.f31371g + "");
                String puid = AccountManager.m97946E().m97969F().getPuid();
                map.put("userIds", puid);
                map.put("opUser", AccountManager.m97946E().m97969F().getPuid());
                map.put("enc", C33964j.m137169c(ConversationNewGroupChatDetailActivity.this.f31371g + puid + "uhZxJkJmck"));
                C39533e0<String> c39533e0Execute2 = ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168553P(map).execute();
                if (c39533e0Execute2 != null && c39533e0Execute2.m160413a() != null) {
                    try {
                        if (new JSONObject(c39533e0Execute2.m160413a()).optInt("result", 0) == 1) {
                            c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168583k(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList.toString()).execute();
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
                c39533e0Execute = ((InterfaceC41629a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168576g(ConversationNewGroupChatDetailActivity.this.f31371g, arrayList.toString()).execute();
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
            Boolean boolM36231a = m36231a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36231a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$s */
    public class ViewOnClickListenerC9371s implements View.OnClickListener {
        public ViewOnClickListenerC9371s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupChatDetailActivity.this.m36215P5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$t */
    public class C9372t implements Observer<List<ContactPersonInfo>> {
        public C9372t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ContactPersonInfo> contactPersonInfos) {
            if (contactPersonInfos == null || contactPersonInfos.isEmpty()) {
                return;
            }
            ConversationNewGroupChatDetailActivity.this.m36216R5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$u */
    public class C9373u implements AdapterView.OnItemClickListener {
        public C9373u() {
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
                ConversationNewGroupChatDetailActivity.this.m36219j8(contactPersonInfo.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$v */
    public class ViewOnClickListenerC9374v implements View.OnClickListener {
        public ViewOnClickListenerC9374v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupChatDetailActivity.this.f31367c.smoothScrollToPosition(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$w */
    public class ViewOnClickListenerC9375w implements View.OnClickListener {
        public ViewOnClickListenerC9375w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupChatDetailActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$x */
    public class ViewOnClickListenerC9376x implements View.OnClickListener {
        public ViewOnClickListenerC9376x() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupChatDetailActivity.this.m36214K5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$y */
    public class ViewOnClickListenerC9377y implements View.OnClickListener {
        public ViewOnClickListenerC9377y() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationNewGroupChatDetailActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationNewGroupChatDetailActivity$z */
    public class C9378z implements InterfaceC40499d<Void> {
        public C9378z() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ConversationNewGroupChatDetailActivity conversationNewGroupChatDetailActivity = ConversationNewGroupChatDetailActivity.this;
            conversationNewGroupChatDetailActivity.f31372h = C8717g0.m33298n0(conversationNewGroupChatDetailActivity.f31371g);
            ConversationNewGroupChatDetailActivity.this.m36216R5(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: j8 */
    public void m36219j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(this, null, uId);
        intentM101055b.putExtra("extroInfo", m36186F5());
        intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
        intentM101055b.putExtra("clazzData", this.f31389y);
        startActivityForResult(intentM101055b, 23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m36183A5(final ContactPersonInfo member) {
        this.f31370f.setBackgroundColor(0);
        this.f31370f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9364l(member)).mo31205b(new C9362j(member));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E5 */
    public void m36185E5(final EMGroup groupInfo, final boolean dismiss) {
        this.f31370f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9370r(dismiss, groupInfo)).mo31205b(new C9369q(groupInfo));
    }

    /* renamed from: F5 */
    private String m36186F5() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("chatId", this.f31372h.getGroupId());
            jSONObject.put("chatName", C8717g0.m33260Y0(this.f31372h) ? "未命名" : this.f31372h.getGroupName());
            ContactPersonInfo contactPersonInfoM139874Q = this.f31379o.m139874Q(this.f31372h.getOwner());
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
    /* renamed from: G5 */
    public void m36187G5(ContactPersonInfo member, boolean add) {
        this.f31370f.setBackgroundColor(0);
        this.f31370f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9366n(member, add)).mo31205b(new C9365m());
    }

    /* renamed from: H5 */
    private void m36188H5() {
        this.f31367c = (SwipeListView) findViewById(C8207R.id.lvGroupUser);
        this.f31373i = (TextView) findViewById(C8207R.id.tvTitle);
        this.f31374j = (Button) findViewById(C8207R.id.btnRight);
        this.f31369e = (Button) findViewById(C8207R.id.f26740ok);
        this.f31370f = findViewById(C8207R.id.viewLoading);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f31368d = button;
        button.setVisibility(8);
        this.f31368d.setOnClickListener(new ViewOnClickListenerC9375w());
        this.f31374j.setBackgroundDrawable(getDrawable(C25727R.drawable.group_transfer));
        this.f31374j.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f31374j.setVisibility(0);
        this.f31374j.setOnClickListener(new ViewOnClickListenerC9376x());
        this.f31369e.setOnClickListener(new ViewOnClickListenerC9377y());
        this.f31375k = findViewById(C8207R.id.viewTitleBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m36189J5(List<String> uids) {
        LiveData<List<ContactPersonInfo>> liveData = this.f31366A;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<List<ContactPersonInfo>> liveDataM98534o = C24192k.m98527i(this).m98534o(uids);
        this.f31366A = liveDataM98534o;
        liveDataM98534o.observe(this, new C9372t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m36190L5(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (this.f31390z) {
            customerDialog.m24858C("确定要把" + member.getShowName() + "设为教师吗");
        } else {
            customerDialog.m24858C(getString(C8207R.string.message_chat_group_add_admin, member.getShowName()));
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9353b(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9355c(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m36191O5(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.something_delete_resource);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9354b0(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC9351a(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m36192T5() {
        this.f31376l.clear();
        if (this.f31385u >= this.f31372h.getAdminList().size() + this.f31372h.getMembers().size() + 1) {
            this.f31376l.addAll(this.f31377m);
            this.f31381q.f33935h.setVisibility(8);
            this.f31381q.f33936i.setVisibility(0);
        } else {
            this.f31381q.f33935h.setVisibility(0);
            this.f31381q.f33936i.setVisibility(8);
            if (this.f31385u < this.f31377m.size()) {
                this.f31376l.addAll(this.f31377m.subList(0, this.f31385u));
            } else {
                this.f31376l.addAll(this.f31377m);
            }
        }
        if (this.f31372h.getAdminList().size() + this.f31372h.getMembers().size() < 5) {
            this.f31388x.postDelayed(new RunnableC9358f(), 50L);
        }
        C9885f3 c9885f3 = this.f31382r;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m36210x5(final ContactPersonInfo member, boolean add) {
        this.f31370f.setBackgroundColor(0);
        this.f31370f.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9368p(member, add)).mo31205b(new C9367o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m36211y5(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this, 65287, uid, !add);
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
        customerDialog.m24869N(getString(dismiss ? C8207R.string.grouplist_Dismiss : C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC9359g(groupInfo, dismiss));
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: P5 */
    public void m36215P5() {
        this.f31385u += 20;
        m36192T5();
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationInfoFooter.InterfaceC10129c
    /* renamed from: R */
    public void mo35862R(EMGroup groupInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.dismiss_chat_message).m24864I(getString(C8207R.string.comment_cancle), null).m24867L(C8207R.string.grouplist_Dismiss, new DialogInterfaceOnClickListenerC9360h(groupInfo));
        customerDialog.show();
    }

    /* renamed from: R5 */
    public void m36216R5(final boolean reLoadMemberFromWeb) {
        if (this.f31372h == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f31372h.getAdminList());
        arrayList.addAll(this.f31372h.getMembers());
        EMGroup eMGroup = this.f31372h;
        if (eMGroup != null) {
            String owner = eMGroup.getOwner();
            arrayList.remove(owner);
            arrayList.add(0, owner);
        }
        this.f31380p.f33950f.setVisibility(0);
        this.f31380p.f33951g.setText(getString(C8207R.string.pcenter_contents_member) + "(" + arrayList.size() + "人)");
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().m31224b(new C9357e(arrayList, reLoadMemberFromWeb, arrayList2), this.f31386v).mo31205b(new C9356d(arrayList2));
    }

    public void initData() {
        ChatCourseInfo chatCourseInfo;
        EMGroup eMGroup = this.f31372h;
        if (eMGroup != null) {
            this.f31383s = eMGroup.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
            if (this.f31380p == null) {
                ConversationNewGroupChatHeader conversationNewGroupChatHeader = new ConversationNewGroupChatHeader(this);
                this.f31380p = conversationNewGroupChatHeader;
                this.f31367c.addHeaderView(conversationNewGroupChatHeader);
                this.f31369e.setVisibility(0);
            }
            this.f31380p.setGroupInfoHeaderListener(this);
            if (this.f31390z && (chatCourseInfo = this.f31389y) != null) {
                this.f31380p.setChatCourseInfo(chatCourseInfo);
            }
            this.f31380p.setGroupData(this.f31372h);
            try {
                this.f31373i.setText(C8717g0.m33260Y0(this.f31372h) ? "新建群聊" : this.f31372h.getGroupName());
                ContactPersonInfo contactPersonInfoM139874Q = this.f31379o.m139874Q(this.f31372h.getOwner());
                if (contactPersonInfoM139874Q != null) {
                    this.f31377m.add(contactPersonInfoM139874Q);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: j2 */
    public void m36218j2() {
        if (this.f31372h != null) {
            Intent intent = new Intent(this, (Class<?>) AllContactNewFragment2.class);
            Bundle bundle = new Bundle();
            bundle.putBoolean("classChat", this.f31390z);
            bundle.putBoolean("showDeptList", true);
            bundle.putBoolean("showSearchHeader", true);
            bundle.putInt(C10883e.f36847c, C10883e.f36889x);
            bundle.putInt("newTeamDept", 2);
            bundle.putString("from", "addGroupMember");
            bundle.putBoolean("onlyChoicePerson", true);
            bundle.putBoolean("showSelectMessage", false);
            bundle.putInt("chatSign", 2);
            bundle.putString("imGroupId", this.f31372h.getGroupId());
            C38006a.m156581c(this.f31377m);
            intent.putExtras(bundle);
            startFragmentForResult(intent, 22);
            if (this.f31390z) {
                return;
            }
            C24204b.m98717g();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f31384t) {
            super.onBackPressed();
        } else {
            this.f31384t = false;
            m36216R5(false);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f31387w.m98438q();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m36184C5(EMGroup emGroup) {
        ((InterfaceC41629a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC41629a.class)).m168592t(emGroup.getGroupId()).observeForever(new C9361i(emGroup.getGroupId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public ContactPersonInfo m36212z5(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* renamed from: I5 */
    public void m36213I5() {
        C6335d.m22919d().m23008u().mo22909i(f31360B, "loadGroupInfo...");
        C40496a.m164887c().m31224b(new C9352a0(), this.f31386v).mo31205b(new C9378z());
    }

    /* renamed from: K5 */
    public final void m36214K5() {
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(this);
        AttChatGroup attChatGroup = new AttChatGroup();
        EMGroup eMGroup = this.f31372h;
        if (eMGroup != null) {
            attChatGroup.setGroupId(eMGroup.getGroupId());
        }
        attChatGroup.setGroupName(c8768q1M33733O0.m33806G0(this.f31372h));
        attChatGroup.setInviteCode(this.f31380p.getInviteCode());
        attChatGroup.setListPic((ArrayList) c8768q1M33733O0.m33821K0(this.f31372h, new ArrayList()));
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(23);
        sourceData.setAttChatGroup(attChatGroup);
        C13449m.m51823M(this, sourceData);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.chat.widget.ConversationNewGroupChatHeader.InterfaceC10136g
    /* renamed from: h */
    public void mo36217h() {
        m36218j2();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 22) {
            if (resultCode == -1) {
                C6335d.m22919d().m23008u().mo22909i(f31360B, "onActivityResult REQUEST_ADD_GROUP_MEMBER");
                if (this.f31381q == null) {
                    ConversationInfoFooter conversationInfoFooter = new ConversationInfoFooter(this);
                    this.f31381q = conversationInfoFooter;
                    this.f31367c.addFooterView(conversationInfoFooter);
                    this.f31381q.f33935h.setOnClickListener(new ViewOnClickListenerC9371s());
                }
                m36216R5(false);
                C9885f3 c9885f3 = this.f31382r;
                if (c9885f3 != null && c9885f3.getCount() > 0) {
                    this.f31380p.f33950f.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65287) {
            if (resultCode == -1) {
                this.f31382r.notifyDataSetChanged();
            }
        } else if (requestCode == 23) {
            m36216R5(false);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_conversation_new_group_chat);
        this.f31379o = C35189c.m139842N(this);
        m36188H5();
        this.f31387w = new C24183b(this);
        this.f31378n = new ArrayList();
        this.f31373i.setText(getString(C8207R.string.pcenter_wechat_GroupChatInfo));
        this.f31376l = new ArrayList<>();
        this.f31377m = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("imGroupName");
        this.f31371g = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f31372h = C8717g0.m33298n0(this.f31371g);
        }
        if (this.f31372h == null) {
            C6518a.m23606k(this, "获取群聊详情失败!").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f31389y = (ChatCourseInfo) getIntent().getParcelableExtra("courseInfo");
        GroupAuth groupAuth = new GroupAuth();
        String uid = AccountManager.m97946E().m97969F().getUid();
        this.f31390z = C8768q1.m33757l1(this.f31372h);
        boolean zM33775t1 = C8768q1.m33775t1(this.f31372h);
        if (this.f31372h.getOwner().equals(uid) || C8717g0.m33261Z0(this.f31372h, uid)) {
            groupAuth.setShowSignbanSet(1);
            if (!zM33775t1) {
                groupAuth.setDelMem(1);
            }
            if (this.f31372h.getOwner().equals(uid) && !zM33775t1) {
                groupAuth.setAddManager(1);
            }
            this.f31367c.m107217F(SwipeListView.f100641V0);
        }
        C9885f3 c9885f3 = new C9885f3(this, this.f31376l, groupAuth, this.f31378n, this.f31390z);
        this.f31382r = c9885f3;
        c9885f3.m37979j(this.f31387w);
        this.f31382r.m37981l(new C9363k());
        initData();
        this.f31367c.setAdapter((BaseAdapter) this.f31382r);
        this.f31367c.m107073x(false);
        this.f31367c.setOnItemClickListener(new C9373u());
        this.f31370f.setBackgroundColor(0);
        this.f31375k.setOnClickListener(new ViewOnClickListenerC9374v());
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
        C9885f3 c9885f3 = this.f31382r;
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
