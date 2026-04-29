package com.chaoxing.mobile.chat.p217ui;

import af.C0135b;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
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
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseActivity2;
import com.chaoxing.mobile.chat.manager.C8794v2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.C9866c2;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter;
import com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMChatRoom;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCursorResult;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRoomDetailActivity extends BaseActivity2 implements ChatRoomDetailHeader.InterfaceC10110p, ChatRoomDetailFooter.InterfaceC10094c, C9866c2.i, View.OnClickListener {

    /* renamed from: A */
    public static final int f29907A = 21;

    /* renamed from: B */
    public static final int f29908B = 22;

    /* renamed from: C */
    public static final int f29909C = 23;

    /* renamed from: D */
    public static final int f29910D = 24;

    /* renamed from: E */
    public static final int f29911E = 26;

    /* renamed from: F */
    public static final int f29912F = 65287;

    /* renamed from: G */
    public static final int f29913G = 20;

    /* renamed from: H */
    public static final int f29914H = 3;

    /* renamed from: y */
    public static final String f29915y = "ChatRoomDetailActivity";

    /* renamed from: z */
    public static final int f29916z = 2;

    /* renamed from: c */
    public SwipeListView f29917c;

    /* renamed from: d */
    public Button f29918d;

    /* renamed from: e */
    public View f29919e;

    /* renamed from: f */
    public String f29920f;

    /* renamed from: g */
    public String f29921g;

    /* renamed from: h */
    public EMChatRoom f29922h;

    /* renamed from: i */
    public TextView f29923i;

    /* renamed from: j */
    public Button f29924j;

    /* renamed from: k */
    public View f29925k;

    /* renamed from: l */
    public ArrayList<ContactPersonInfo> f29926l;

    /* renamed from: m */
    public ArrayList<ContactPersonInfo> f29927m;

    /* renamed from: o */
    public C35189c f29929o;

    /* renamed from: p */
    public ChatRoomDetailHeader f29930p;

    /* renamed from: q */
    public ChatRoomDetailFooter f29931q;

    /* renamed from: r */
    public C9885f3 f29932r;

    /* renamed from: w */
    public C24183b f29937w;

    /* renamed from: n */
    public List<UserFlower> f29928n = null;

    /* renamed from: s */
    public boolean f29933s = false;

    /* renamed from: t */
    public boolean f29934t = false;

    /* renamed from: u */
    public int f29935u = 20;

    /* renamed from: v */
    public ExecutorService f29936v = Executors.newSingleThreadExecutor();

    /* renamed from: x */
    public Handler f29938x = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$a */
    public class C8872a implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f29939a;

        public C8872a(final List val$list_uid_not_exist) {
            this.f29939a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ChatRoomDetailActivity.this)) {
                return;
            }
            ChatRoomDetailActivity.this.f29927m.clear();
            if (contactPersonInfos != null) {
                ChatRoomDetailActivity.this.f29927m.addAll(contactPersonInfos);
            }
            if (!this.f29939a.isEmpty()) {
                ChatRoomDetailActivity.this.m34757C5(this.f29939a);
            }
            ChatRoomDetailActivity.this.m34742H5();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$b */
    public class C8873b implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f29941a;

        /* renamed from: b */
        public final /* synthetic */ boolean f29942b;

        /* renamed from: c */
        public final /* synthetic */ List f29943c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26119y.m106919e0(ChatRoomDetailActivity.this)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!this.val$arrayList.isEmpty() && ChatRoomDetailActivity.this.f29927m.size() < this.val$arrayList.size()) {
                    ChatRoomDetailActivity.this.f29927m.clear();
                    ChatRoomDetailActivity.this.f29927m.addAll(this.val$arrayList);
                    if (ChatRoomDetailActivity.this.f29927m.size() <= ChatRoomDetailActivity.this.f29935u) {
                        ChatRoomDetailActivity.this.m34742H5();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C8873b(final List val$list_uid, final boolean val$reLoadMemberFromWeb, final List val$list_uid_not_exist) {
            this.f29941a = val$list_uid;
            this.f29942b = val$reLoadMemberFromWeb;
            this.f29943c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m34781a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            if (ChatRoomDetailActivity.this.f29922h != null) {
                List list = this.f29941a;
                if (list == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                if (list.size() <= 1) {
                    ChatRoomDetailActivity.this.f29934t = false;
                }
                String owner = ChatRoomDetailActivity.this.f29922h.getOwner();
                int i11 = 0;
                for (String str : this.f29941a) {
                    try {
                        contactPersonInfoM139874Q = ChatRoomDetailActivity.this.f29929o.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (str.equals(owner)) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        arrayList.add(contactPersonInfoM139874Q);
                        if (this.f29942b) {
                            this.f29943c.add(str);
                        }
                    } else {
                        arrayList.add(ChatRoomDetailActivity.this.m34774t5(str));
                        this.f29943c.add(str);
                    }
                    i11++;
                    if (i11 % 20 == 0) {
                        ChatRoomDetailActivity.this.runOnUiThread(new a(new ArrayList(arrayList)));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM34781a = m34781a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM34781a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$c */
    public class RunnableC8874c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8874c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChatRoomDetailActivity.this.f29917c.getFirstVisiblePosition() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (ChatRoomDetailActivity.this.f29917c.getChildAt(0).getTop() > 0) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            ChatRoomDetailActivity.this.f29917c.m107074y();
            if (ChatRoomDetailActivity.this.f29917c.getChildCount() >= ChatRoomDetailActivity.this.f29917c.getCount() || ChatRoomDetailActivity.this.f29917c.getChildCount() == 0) {
                ChatRoomDetailActivity.this.f29931q.f33779i.setVisibility(8);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$d */
    public class DialogInterfaceOnClickListenerC8875d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f29945a;

        /* renamed from: b */
        public final /* synthetic */ boolean f29946b;

        public DialogInterfaceOnClickListenerC8875d(final EMGroup val$groupInfo, final boolean val$dismiss) {
            this.f29945a = val$groupInfo;
            this.f29946b = val$dismiss;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomDetailActivity.this.m34777w5(this.f29945a, this.f29946b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$e */
    public class DialogInterfaceOnClickListenerC8876e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMGroup f29948a;

        public DialogInterfaceOnClickListenerC8876e(final EMGroup val$groupInfo) {
            this.f29948a = val$groupInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomDetailActivity.this.m34776v5(this.f29948a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$f */
    public class C8877f implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ String f29950a;

        public C8877f(final String val$groupId) {
            this.f29950a = val$groupId;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            String errorMsg;
            if (!ChatRoomDetailActivity.this.isFinishing() && apiResponse.m132376g()) {
                TData<String> tData = apiResponse.f125855c;
                if (tData == null) {
                    errorMsg = "操作失败";
                } else {
                    if (tData.getResult() == 1) {
                        ConversationFolderManager.m32731F(C6759c.m24570a()).m32757R(this.f29950a, null);
                        C6335d.m22919d().m23008u().mo22909i("ChatRoomDetailActivity", "deleteConversation dismissGroup");
                        EMClient.getInstance().chatManager().deleteConversation(this.f29950a, true);
                        EventBus.getDefault().post(new C0135b(1, this.f29950a));
                        C8794v2.m34189q(C6759c.m24570a()).m34194n(this.f29950a, null);
                        if (C26119y.m106919e0(ChatRoomDetailActivity.this)) {
                            return;
                        }
                        ChatRoomDetailActivity.this.setResult(2);
                        ChatRoomDetailActivity.this.finish();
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
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$g */
    public class C8878g extends C26058b {
        public C8878g() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(ChatRoomDetailActivity.this) || obj == null) {
                return;
            }
            ChatRoomDetailActivity.this.m34761G5(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$h */
    public class C8879h implements C9885f3.i {
        public C8879h() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ChatRoomDetailActivity.this.f29917c.m107220N();
            if (delMember == null) {
                return;
            }
            ChatRoomDetailActivity.this.m34758E5(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ChatRoomDetailActivity.this.m34773s5(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ChatRoomDetailActivity.this.m34773s5(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$i */
    public class C8880i implements AdapterView.OnItemClickListener {
        public C8880i() {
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
                ChatRoomDetailActivity.this.m34770j8(contactPersonInfo.getUid());
                NBSActionInstrumentation.onItemClickExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$j */
    public class ViewOnClickListenerC8881j implements View.OnClickListener {
        public ViewOnClickListenerC8881j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomDetailActivity.this.f29917c.smoothScrollToPosition(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$k */
    public class ViewOnClickListenerC8882k implements View.OnClickListener {
        public ViewOnClickListenerC8882k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomDetailActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$l */
    public class C8883l implements InterfaceC40499d<Void> {
        public C8883l() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            ChatRoomDetailActivity.this.m34761G5(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$m */
    public class C8884m implements InterfaceC40498c<Void> {
        public C8884m() {
        }

        /* renamed from: a */
        public Void m34791a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.isEmpty(ChatRoomDetailActivity.this.f29921g)) {
                try {
                    EMClient.getInstance().chatroomManager().fetchChatRoomFromServer(ChatRoomDetailActivity.this.f29921g);
                    EMCursorResult<String> eMCursorResult = new EMCursorResult<>();
                    do {
                        eMCursorResult = EMClient.getInstance().chatroomManager().fetchChatRoomMembers(ChatRoomDetailActivity.this.f29921g, eMCursorResult.getCursor(), 1000);
                        if (eMCursorResult.getCursor() == null) {
                            break;
                        }
                    } while (!eMCursorResult.getCursor().isEmpty());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM34791a = m34791a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM34791a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$n */
    public class ViewOnClickListenerC8885n implements View.OnClickListener {
        public ViewOnClickListenerC8885n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRoomDetailActivity.this.m34759F5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$o */
    public class DialogInterfaceOnClickListenerC8886o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f29960a;

        public DialogInterfaceOnClickListenerC8886o(final CustomerDialog val$cd) {
            this.f29960a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f29960a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ChatRoomDetailActivity$p */
    public class DialogInterfaceOnClickListenerC8887p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f29962a;

        public DialogInterfaceOnClickListenerC8887p(final ContactPersonInfo val$member) {
            this.f29962a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ChatRoomDetailActivity.this.m34775u5(this.f29962a);
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: L3 */
    public void mo34764L3(String uid) {
        ValidateFriendActivity.m100022q5(this, 3, uid, false);
    }

    /* renamed from: j8 */
    public void m34770j8(String uId) {
        startActivityForResult(C24702w.m101055b(this, null, uId), 23);
    }

    /* renamed from: y5 */
    public boolean m34778y5() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public void m34742H5() {
        this.f29926l.clear();
        if (this.f29935u >= this.f29922h.getMemberList().size() + 1) {
            this.f29926l.addAll(this.f29927m);
            this.f29931q.f33778h.setVisibility(8);
            this.f29931q.f33779i.setVisibility(0);
        } else {
            this.f29931q.f33778h.setVisibility(0);
            this.f29931q.f33779i.setVisibility(8);
            if (this.f29935u < this.f29927m.size()) {
                this.f29926l.addAll(this.f29927m.subList(0, this.f29935u));
            } else {
                this.f29926l.addAll(this.f29927m);
            }
        }
        if (this.f29922h.getMemberList().size() < 20) {
            this.f29938x.postDelayed(new RunnableC8874c(), 50L);
        }
        C9885f3 c9885f3 = this.f29932r;
        if (c9885f3 != null) {
            c9885f3.notifyDataSetChanged();
        }
    }

    /* renamed from: x5 */
    private void m34755x5() {
        this.f29917c = (SwipeListView) findViewById(C8207R.id.lvGroupUser);
        this.f29923i = (TextView) findViewById(C8207R.id.tvTitle);
        this.f29924j = (Button) findViewById(C8207R.id.btnRight);
        this.f29919e = findViewById(C8207R.id.viewLoading);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f29918d = button;
        button.setVisibility(0);
        this.f29918d.setOnClickListener(new ViewOnClickListenerC8882k());
        this.f29924j.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f29924j.setVisibility(8);
        this.f29925k = findViewById(C8207R.id.viewTitleBar);
    }

    /* renamed from: E5 */
    public final void m34758E5(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.something_delete_resource);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC8886o(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_delete), new DialogInterfaceOnClickListenerC8887p(member));
        customerDialog.show();
    }

    /* renamed from: F5 */
    public void m34759F5() {
        this.f29935u += 20;
        m34742H5();
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter.InterfaceC10094c
    /* renamed from: G */
    public void mo34760G(final EMGroup groupInfo, final boolean dismiss) {
        String string = getString(C8207R.string.exit_chat_message);
        CustomerDialog customerDialog = new CustomerDialog(this);
        if (dismiss) {
            string = getString(C8207R.string.dismiss_chat_message);
        }
        customerDialog.m24858C(string).m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.m24869N(getString(dismiss ? C8207R.string.grouplist_Dismiss : C8207R.string.grouplist_Quit), new DialogInterfaceOnClickListenerC8875d(groupInfo, dismiss));
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: G5 */
    public void m34761G5(final boolean reLoadMemberFromWeb) {
        if (this.f29922h == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f29922h.getMemberList());
        EMChatRoom eMChatRoom = this.f29922h;
        if (eMChatRoom != null) {
            String owner = eMChatRoom.getOwner();
            if (!TextUtils.isEmpty(owner)) {
                if (arrayList.contains(owner)) {
                    arrayList.remove(owner);
                }
                arrayList.add(0, owner);
            }
            if (arrayList.contains("系统管理员")) {
                arrayList.remove("系统管理员");
            }
        }
        this.f29930p.f33810j.setVisibility(0);
        this.f29930p.f33811k.setText(getString(C8207R.string.pcenter_contents_member) + "(" + arrayList.size() + "人)");
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().m31224b(new C8873b(arrayList, reLoadMemberFromWeb, arrayList2), this.f29936v).mo31205b(new C8872a(arrayList2));
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader.InterfaceC10110p
    /* renamed from: I */
    public void mo34762I() {
        Intent intent = new Intent(this, (Class<?>) ConversationGroupManageFragment.class);
        intent.putExtra("imGroupId", this.f29920f);
        startFragmentForResult(intent, 26);
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailFooter.InterfaceC10094c
    /* renamed from: R */
    public void mo34766R(EMGroup groupInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24883z(C8207R.string.dismiss_chat_message).m24864I(getString(C8207R.string.comment_cancle), null).m24867L(C8207R.string.grouplist_Dismiss, new DialogInterfaceOnClickListenerC8876e(groupInfo));
        customerDialog.show();
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader.InterfaceC10110p
    /* renamed from: S */
    public void mo34767S(EMGroup groupInfo) {
        if (this.f29933s) {
            Intent intent = new Intent(this, (Class<?>) GroupNameEditActivity.class);
            intent.putExtra("imGroupId", groupInfo.getGroupId());
            intent.putExtra("imGroupName", groupInfo.getGroupName());
            startActivityForResult(intent, 21);
        }
    }

    public void initData() {
        EMChatRoom eMChatRoom = this.f29922h;
        if (eMChatRoom != null) {
            this.f29933s = eMChatRoom.getOwner().equals(AccountManager.m97946E().m97969F().getUid());
            if (this.f29930p == null) {
                ChatRoomDetailHeader chatRoomDetailHeader = new ChatRoomDetailHeader(this);
                this.f29930p = chatRoomDetailHeader;
                this.f29917c.addHeaderView(chatRoomDetailHeader);
            }
            if (this.f29931q == null) {
                ChatRoomDetailFooter chatRoomDetailFooter = new ChatRoomDetailFooter(this);
                this.f29931q = chatRoomDetailFooter;
                this.f29917c.addFooterView(chatRoomDetailFooter);
                this.f29931q.f33778h.setOnClickListener(new ViewOnClickListenerC8885n());
            }
            this.f29930p.setGroupInfoHeaderListener(this);
            m34761G5(false);
            this.f29924j.setOnClickListener(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f29934t) {
            super.onBackPressed();
        } else {
            this.f29934t = false;
            m34761G5(false);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f29937w.m98438q();
        this.f29936v.shutdownNow();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: q */
    public void mo34771q() {
        if (this.f29933s) {
            this.f29934t = !this.f29934t;
            m34761G5(false);
        }
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader.InterfaceC10110p
    /* renamed from: s */
    public void mo34772s() {
        Intent intent = new Intent(this, (Class<?>) SearchChatRoomMemberActivity.class);
        intent.putExtra("chatRoomId", this.f29921g);
        startActivityForResult(intent, 22);
    }

    /* renamed from: s5 */
    public final void m34773s5(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this, 65287, uid, !add);
    }

    /* renamed from: A5 */
    public void m34756A5() {
        C40496a.m164887c().mo31222a(new C8884m()).mo31205b(new C8883l());
    }

    /* renamed from: C5 */
    public final void m34757C5(List<String> uids) {
        C24197p.m98584k(this).m98591p("ChatRoomDetailActivity", uids, new C8878g());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader.InterfaceC10110p
    /* renamed from: h */
    public void mo34768h() {
        mo34769j2();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f29924j) {
            mo34769j2();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_conversation_detail);
        this.f29929o = C35189c.m139842N(this);
        m34755x5();
        this.f29937w = new C24183b(this);
        this.f29928n = new ArrayList();
        this.f29923i.setText(getString(C8207R.string.pcenter_wechat_ChatRoomInfo));
        this.f29926l = new ArrayList<>();
        this.f29927m = new ArrayList<>();
        String stringExtra = getIntent().getStringExtra("chatRoomId");
        this.f29921g = stringExtra;
        if (!TextUtils.isEmpty(stringExtra)) {
            this.f29922h = EMClient.getInstance().chatroomManager().getChatRoom(this.f29921g);
        }
        if (this.f29922h == null) {
            C6518a.m23606k(this, "获取聊天室详情失败!").m23623s();
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        GroupAuth groupAuth = new GroupAuth();
        if (this.f29922h.getOwner().equals(AccountManager.m97946E().m97969F().getUid()) && !m34778y5()) {
            groupAuth.setDelMem(0);
        }
        C9885f3 c9885f3 = new C9885f3(this, this.f29926l, groupAuth, this.f29928n);
        this.f29932r = c9885f3;
        c9885f3.m37979j(this.f29937w);
        this.f29932r.m37981l(new C8879h());
        initData();
        m34756A5();
        this.f29917c.setAdapter((BaseAdapter) this.f29932r);
        this.f29917c.m107073x(false);
        this.f29917c.setOnItemClickListener(new C8880i());
        this.f29919e.setBackgroundColor(0);
        this.f29925k.setOnClickListener(new ViewOnClickListenerC8881j());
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
        C9885f3 c9885f3 = this.f29932r;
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

    /* renamed from: t5 */
    public final ContactPersonInfo m34774t5(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* renamed from: v5 */
    public final void m34776v5(EMGroup emGroup) {
        ((InterfaceC41629a) C32535s.m132432d("https://learn.chaoxing.com/", true).m160426g(InterfaceC41629a.class)).m168592t(emGroup.getGroupId()).observeForever(new C8877f(emGroup.getGroupId()));
    }

    /* renamed from: u5 */
    public final void m34775u5(final ContactPersonInfo member) {
    }

    @Override // com.chaoxing.mobile.chat.widget.ChatRoomDetailHeader.InterfaceC10110p
    /* renamed from: L */
    public void mo34763L() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: j2 */
    public void mo34769j2() {
    }

    /* renamed from: z5 */
    public final void m34779z5() {
    }

    /* renamed from: w5 */
    public final void m34777w5(final EMGroup groupInfo, final boolean dismiss) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.C9866c2.i
    /* renamed from: N */
    public void mo34765N(String delMemberId, int position, int delCount) {
    }
}
