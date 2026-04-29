package com.chaoxing.mobile.chat.p217ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.C8280a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8738k1;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9983w3;
import com.chaoxing.mobile.chat.p217ui.picker.DatePickerDialog;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.notify.widget.SearchChatPersonMessageHeader;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24197p;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.contacts.widget.ViewGropChatSwipeListItem;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import de.C32535s;
import hk.C33665n;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;
import p1063wv.C41240a;
import p509d9.InterfaceC32467c;
import p693js.C35189c;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyGroupChatDetailFragment extends DefaultListFragment implements InterfaceC32467c, View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: Q */
    public static final String f32639Q = "MyGroupChatDetailFragment";

    /* renamed from: R */
    public static final int f32640R = 5;

    /* renamed from: S */
    public static final int f32641S = 3;

    /* renamed from: T */
    public static final int f32642T = 1;

    /* renamed from: U */
    public static int f32643U = 66;

    /* renamed from: V */
    public static final int f32644V = 3;

    /* renamed from: W */
    public static final int f32645W = 6;

    /* renamed from: X */
    public static final int f32646X = 65281;

    /* renamed from: Y */
    public static final int f32647Y = 58;

    /* renamed from: B */
    public C24183b f32649B;

    /* renamed from: F */
    public String f32653F;

    /* renamed from: G */
    public boolean f32654G;

    /* renamed from: H */
    public ConversationInfo f32655H;

    /* renamed from: I */
    public boolean f32656I;

    /* renamed from: K */
    public boolean f32658K;

    /* renamed from: M */
    public long f32660M;

    /* renamed from: N */
    public long f32661N;

    /* renamed from: O */
    public DatePickerDialog f32662O;

    /* renamed from: P */
    public SearchChatPersonMessageHeader f32663P;

    /* renamed from: o */
    public String f32664o;

    /* renamed from: p */
    public String f32665p;

    /* renamed from: q */
    public EMGroup f32666q;

    /* renamed from: r */
    public CopyOnWriteArrayList<ContactPersonInfo> f32667r;

    /* renamed from: s */
    public CopyOnWriteArrayList<ContactPersonInfo> f32668s;

    /* renamed from: t */
    public C35189c f32669t;

    /* renamed from: u */
    public C9983w3 f32670u;

    /* renamed from: w */
    public String f32672w;

    /* renamed from: v */
    public ExecutorService f32671v = Executors.newSingleThreadExecutor();

    /* renamed from: x */
    public ArrayList<ConversationInfo> f32673x = new ArrayList<>();

    /* renamed from: y */
    public ArrayList<ContactPersonInfo> f32674y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<ContactPersonInfo> f32675z = new ArrayList<>();

    /* renamed from: A */
    public List<UserFlower> f32648A = new ArrayList();

    /* renamed from: C */
    public int f32650C = 0;

    /* renamed from: D */
    public int f32651D = 0;

    /* renamed from: E */
    public boolean f32652E = true;

    /* renamed from: J */
    public boolean f32657J = false;

    /* renamed from: L */
    public boolean f32659L = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$a */
    public class C9775a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32676a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32676a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyGroupChatDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyGroupChatDetailFragment.this.f36745n.setResult(-1);
            MyGroupChatDetailFragment.this.f36745n.finish();
        }

        public C9775a(final List val$list_selected) {
            this.f32676a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$b */
    public class C9776b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32678a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32678a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyGroupChatDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyGroupChatDetailFragment.this.f36745n.setResult(-1);
            MyGroupChatDetailFragment.this.f36745n.finish();
        }

        public C9776b(final List val$list_selected) {
            this.f32678a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$c */
    public class C9777c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32680a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32680a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyGroupChatDetailFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, MyGroupChatDetailFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "不能跟自己聊天").m23623s();
            }
            MyGroupChatDetailFragment.this.f36745n.setResult(-1);
            MyGroupChatDetailFragment.this.f36745n.finish();
        }

        public C9777c(final List val$list_selected) {
            this.f32680a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$d */
    public class DialogInterfaceOnClickListenerC9778d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9778d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$e */
    public class DialogInterfaceOnClickListenerC9779e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32683a;

        public DialogInterfaceOnClickListenerC9779e(final ContactPersonInfo val$member) {
            this.f32683a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (MyGroupChatDetailFragment.this.f32656I) {
                MyGroupChatDetailFragment.this.m37736qb(this.f32683a);
            } else {
                MyGroupChatDetailFragment.this.m37704rb(this.f32683a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$f */
    public class C9780f implements Observer<C32518b<TData<String>>> {
        public C9780f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) {
            if (response.m132375f()) {
                MyGroupChatDetailFragment.this.f36738g.setVisibility(0);
                return;
            }
            String str = "操作失败";
            if (response.m132376g()) {
                MyGroupChatDetailFragment.this.f36738g.setVisibility(8);
                TData<String> tData = response.f125855c;
                if (tData == null) {
                    C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "操作失败").m23623s();
                    return;
                }
                if (tData.getResult() == 1) {
                    String msg = tData.getMsg();
                    if (!TextUtils.isEmpty(msg)) {
                        C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, msg).m23623s();
                    }
                    MyGroupChatDetailFragment.this.f36745n.setResult(-1);
                    MyGroupChatDetailFragment.this.f36745n.finish();
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, str).m23623s();
                return;
            }
            if (response.m132373d()) {
                MyGroupChatDetailFragment.this.f36738g.setVisibility(8);
                C6518a.m23606k(MyGroupChatDetailFragment.this.f36745n, "操作失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$g */
    public class C9781g implements InterfaceC40499d<Void> {
        public C9781g() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(MyGroupChatDetailFragment.this.getContext())) {
                return;
            }
            MyGroupChatDetailFragment.this.f36745n.setResult(-1);
            MyGroupChatDetailFragment.this.f36745n.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$h */
    public class C9782h implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32687a;

        public C9782h(final ContactPersonInfo val$member) {
            this.f32687a = val$member;
        }

        /* renamed from: a */
        public Void m37740a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().changeOwner(MyGroupChatDetailFragment.this.f32664o, this.f32687a.getUid());
                C8717g0.m33300o0(MyGroupChatDetailFragment.this.f32664o);
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                C6335d.m22919d().m23008u().mo22909i("MyGroupChatDetailFragment", "transferGroup...e= " + e11);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM37740a = m37740a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM37740a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$i */
    public class C9783i implements C9983w3.a {
        public C9783i() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9983w3.a
        /* renamed from: c */
        public void mo37741c(ContactPersonInfo personInfo, boolean add) {
            ValidateFriendActivity.m100022q5(MyGroupChatDetailFragment.this.f36745n, 3, personInfo.getUid(), !add);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$j */
    public class C9784j implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C9784j() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            MyGroupChatDetailFragment myGroupChatDetailFragment = MyGroupChatDetailFragment.this;
            myGroupChatDetailFragment.m37733lb(myGroupChatDetailFragment.f32670u.getCount());
            MyGroupChatDetailFragment.this.f36737f.m107074y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$k */
    public class ViewOnClickListenerC9785k implements View.OnClickListener {
        public ViewOnClickListenerC9785k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyGroupChatDetailFragment.this.f36745n, (Class<?>) MyGroupChatDetailSearchActivity.class);
            Bundle arguments = MyGroupChatDetailFragment.this.getArguments();
            arguments.putLong(ChatRecordSearchResultFragment.f29885z, MyGroupChatDetailFragment.this.f32660M);
            arguments.putLong(ChatRecordSearchResultFragment.f29882A, MyGroupChatDetailFragment.this.f32661N);
            intent.putExtras(arguments);
            MyGroupChatDetailFragment.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$l */
    public class C9786l implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32692a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyGroupChatDetailFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9786l(final List val$list_uid_not_exist) {
            this.f32692a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(MyGroupChatDetailFragment.this.getActivity())) {
                return;
            }
            MyGroupChatDetailFragment.this.f36738g.setVisibility(8);
            MyGroupChatDetailFragment.this.f32668s.clear();
            if (contactPersonInfos != null) {
                MyGroupChatDetailFragment.this.f32668s.addAll(contactPersonInfos);
            }
            if (!this.f32692a.isEmpty()) {
                MyGroupChatDetailFragment.this.m37670Za(this.f32692a);
            }
            MyGroupChatDetailFragment.this.f36737f.setHasMoreData(false);
            MyGroupChatDetailFragment.this.m37712ub();
            MyGroupChatDetailFragment.this.f36737f.postDelayed(new a(), 1000L);
            if (MyGroupChatDetailFragment.this.f32651D == C10883e.f36889x && !TextUtils.isEmpty(MyGroupChatDetailFragment.this.f32665p)) {
                MyGroupChatDetailFragment.this.f36736e.f36798c.setText(MyGroupChatDetailFragment.this.f32665p + "(" + MyGroupChatDetailFragment.this.f32668s.size() + ")");
            }
            MyGroupChatDetailFragment myGroupChatDetailFragment = MyGroupChatDetailFragment.this;
            myGroupChatDetailFragment.m37728Xa(myGroupChatDetailFragment.f32668s);
            if (!MyGroupChatDetailFragment.this.f32654G || MyGroupChatDetailFragment.this.f32667r.isEmpty()) {
                return;
            }
            Iterator it = MyGroupChatDetailFragment.this.f32675z.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (MyGroupChatDetailFragment.this.f32667r.contains((ContactPersonInfo) it.next())) {
                    i11++;
                }
            }
            if (MyGroupChatDetailFragment.this.f32667r.size() > i11) {
                MyGroupChatDetailFragment.this.f36736e.f36803h.setVisibility(0);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MyGroupChatDetailFragment.this.f36738g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$m */
    public class C9787m implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32694a;

        /* renamed from: b */
        public final /* synthetic */ String f32695b;

        /* renamed from: c */
        public final /* synthetic */ List f32696c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ ArrayList val$arrayList;

            public a(final ArrayList val$arrayList) {
                this.val$arrayList = val$arrayList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!this.val$arrayList.isEmpty()) {
                    if (MyGroupChatDetailFragment.this.f32668s.size() < this.val$arrayList.size()) {
                        MyGroupChatDetailFragment.this.f32668s.clear();
                        MyGroupChatDetailFragment.this.f32668s.addAll(this.val$arrayList);
                    }
                    MyGroupChatDetailFragment.this.m37712ub();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9787m(final List val$list_uid, final String val$kw, final List val$list_uid_not_exist) {
            this.f32694a = val$list_uid;
            this.f32695b = val$kw;
            this.f32696c = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m37743a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            MyGroupChatDetailFragment myGroupChatDetailFragment = MyGroupChatDetailFragment.this;
            if (myGroupChatDetailFragment.f32666q != null) {
                if (this.f32694a == null) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
                try {
                    C8717g0.m33303p0(myGroupChatDetailFragment.f32664o, true);
                    this.f32694a.clear();
                    this.f32694a.addAll(MyGroupChatDetailFragment.this.f32666q.getAdminList());
                    if (!MyGroupChatDetailFragment.this.f32659L) {
                        this.f32694a.addAll(MyGroupChatDetailFragment.this.f32666q.getMembers());
                    }
                } catch (HyphenateException e11) {
                    C6335d.m22919d().m23008u().mo22907e("MyGroupChatDetailFragment", "getGroupFromServer error:" + e11.getMessage());
                }
                this.f32694a.remove(MyGroupChatDetailFragment.this.f32666q.getOwner());
                if (MyGroupChatDetailFragment.this.f32650C != C10883e.f36835S) {
                    this.f32694a.add(0, MyGroupChatDetailFragment.this.f32666q.getOwner());
                }
                if (!TextUtils.isEmpty(this.f32695b)) {
                    ArrayList<ContactPersonInfo> arrayListM37724Ra = MyGroupChatDetailFragment.this.m37724Ra(this.f32695b, this.f32694a);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return arrayListM37724Ra;
                }
                int i11 = 0;
                for (String str : this.f32694a) {
                    try {
                        contactPersonInfoM139874Q = MyGroupChatDetailFragment.this.f32669t.m139874Q(str);
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                        contactPersonInfoM139874Q = null;
                    }
                    if (contactPersonInfoM139874Q != null) {
                        if (str.equals(MyGroupChatDetailFragment.this.f32666q.getOwner())) {
                            contactPersonInfoM139874Q.setManager(5);
                        } else if (C8717g0.m33261Z0(MyGroupChatDetailFragment.this.f32666q, str)) {
                            contactPersonInfoM139874Q.setManager(1);
                        } else {
                            contactPersonInfoM139874Q.setManager(0);
                        }
                        if (!contactPersonInfoM139874Q.isSmartService()) {
                            arrayList.add(contactPersonInfoM139874Q);
                        }
                    } else {
                        arrayList.add(MyGroupChatDetailFragment.this.m37647Ka(str));
                        this.f32696c.add(str);
                    }
                    i11++;
                    if (i11 % 20 == 0 && MyGroupChatDetailFragment.this.f36742k == null) {
                        MyGroupChatDetailFragment.this.m22178i9().post(new a(new ArrayList(arrayList)));
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM37743a = m37743a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM37743a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$n */
    public class C9788n implements InterfaceC40499d<Object> {
        public C9788n() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            if (C26119y.m106919e0(MyGroupChatDetailFragment.this.getContext())) {
                return;
            }
            MyGroupChatDetailFragment.this.f32670u.m38108k(true);
            MyGroupChatDetailFragment.this.f32670u.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MyGroupChatDetailFragment.this.f32670u.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$o */
    public class C9789o extends C26058b {
        public C9789o() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(MyGroupChatDetailFragment.this.getActivity()) || obj == null) {
                return;
            }
            MyGroupChatDetailFragment myGroupChatDetailFragment = MyGroupChatDetailFragment.this;
            myGroupChatDetailFragment.m37737sb(myGroupChatDetailFragment.f36743l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$p */
    public class DialogInterfaceOnClickListenerC9790p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32700a;

        public DialogInterfaceOnClickListenerC9790p(final CustomerDialog val$cd) {
            this.f32700a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32700a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyGroupChatDetailFragment$q */
    public class DialogInterfaceOnClickListenerC9791q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32702a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f32703b;

        public DialogInterfaceOnClickListenerC9791q(final CustomerDialog val$cd, final ConversationInfo val$conversationInfo) {
            this.f32702a = val$cd;
            this.f32703b = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32702a.dismiss();
            MyGroupChatDetailFragment.this.m37651Ma(this.f32703b);
        }
    }

    /* renamed from: Xa */
    public void m37728Xa(List<ContactPersonInfo> lists) {
        if (lists == null || lists.size() != 0) {
            this.f36740i.setVisibility(8);
        } else {
            this.f36740i.setTipText(getString(TextUtils.isEmpty(this.f32672w) ? C8207R.string.has_no_data : C25727R.string.common_no_search_result));
            this.f36740i.setVisibility(0);
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < lists.size(); i11++) {
            ContactPersonInfo contactPersonInfo = lists.get(i11);
            Iterator<UserFlower> it = this.f32648A.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (TextUtils.equals(contactPersonInfo.getPuid(), it.next().getPuid())) {
                        break;
                    }
                } else {
                    arrayList.add(contactPersonInfo);
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        m37729Ya(arrayList);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* renamed from: hb */
    public final int m37732hb(EMConversation emConversation, ContactPersonInfo personInfo, long start, long end) {
        int i11 = 0;
        if (emConversation != null && personInfo != null) {
            long msgTime = end;
            while (true) {
                EMConversation eMConversation = emConversation;
                List<EMMessage> listSearchMsgFromDB = eMConversation.searchMsgFromDB("", msgTime, 200, personInfo.getUid(), EMConversation.EMSearchDirection.UP);
                if (listSearchMsgFromDB != null && !listSearchMsgFromDB.isEmpty()) {
                    int size = listSearchMsgFromDB.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        EMMessage eMMessage = listSearchMsgFromDB.get(size);
                        if (msgTime > eMMessage.getMsgTime()) {
                            msgTime = eMMessage.getMsgTime();
                        }
                        if (msgTime >= start) {
                            if (m37727Wa(eMMessage)) {
                                continue;
                            } else {
                                i11++;
                            }
                        }
                        if (i11 >= 200) {
                            break;
                        }
                    }
                    msgTime--;
                    if (listSearchMsgFromDB.size() < 200 || msgTime <= start) {
                        break;
                    }
                    emConversation = eMConversation;
                } else {
                    break;
                }
            }
            return i11;
        }
        return i11;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        C9983w3 c9983w3;
        if (requestCode == 1) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            int i11 = this.f32650C;
            if (i11 == C10883e.f36835S || i11 == C10883e.f36874p0) {
                return;
            }
            ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedPersonItems");
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                this.f32673x.clear();
                this.f32673x.addAll(parcelableArrayListExtra);
            }
            if (parcelableArrayListExtra2 != null && parcelableArrayListExtra2.size() > 0) {
                this.f32674y.clear();
                this.f32674y.addAll(parcelableArrayListExtra2);
            }
            this.f32670u.notifyDataSetChanged();
            m37709tb();
            return;
        }
        if (requestCode == 5) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            if (resultCode == 2) {
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            if (resultCode != -1 || (c9983w3 = this.f32670u) == null) {
                return;
            }
            c9983w3.notifyDataSetChanged();
            return;
        }
        if (requestCode == f32643U) {
            C9983w3 c9983w32 = this.f32670u;
            if (c9983w32 != null) {
                c9983w32.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 6) {
            if (resultCode == -1) {
                this.f36745n.setResult(-1, new Intent());
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 65281) {
            if (resultCode == -1) {
                C40307a.m163716j().mo63289a(requestCode, resultCode, data);
            }
        } else if (requestCode == 58 && resultCode == -1 && data != null) {
            m37653Na(this.f32655H, data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
        }
    }

    /* renamed from: Ja */
    private void m37645Ja() {
        SearchChatPersonMessageHeader searchChatPersonMessageHeader = new SearchChatPersonMessageHeader(getContext());
        this.f32663P = searchChatPersonMessageHeader;
        searchChatPersonMessageHeader.setOnCloseClick(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.t3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyGroupChatDetailFragment.m37695o9(this.f33336a, view);
            }
        });
        this.f32663P.m77567a();
        this.f36737f.addHeaderView(this.f32663P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m37651Ma(final ConversationInfo conversationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37655Oa(arrayList);
    }

    /* renamed from: Na */
    private void m37653Na(final ConversationInfo conversationInfo, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37657Pa(arrayList, content, listPic);
    }

    /* renamed from: Oa */
    private void m37655Oa(final List<ConversationInfo> list_selected) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C9775a(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f36745n);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C9776b(list_selected));
    }

    /* renamed from: Pa */
    private void m37657Pa(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList arrayList = new ArrayList();
        if (content != null && !content.isEmpty()) {
            Iterator<SourceData.ContentInfo> it = content.iterator();
            while (it.hasNext()) {
                arrayList.add(C13449m.m51819I(it.next()));
            }
        }
        if (listPic != null && !listPic.isEmpty()) {
            Iterator<AlbumItem> it2 = listPic.iterator();
            while (it2.hasNext()) {
                ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it2.next());
                if (chatMessageBodyM51817G != null) {
                    arrayList.add(chatMessageBodyM51817G);
                }
            }
        }
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33504j(parcelableArrayList, arrayList, m37681fb(list_selected));
        } else if (arrayList.size() > 0) {
            C8739k2 c8739k22 = new C8739k2(this.f36745n);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, m37681fb(list_selected));
        }
    }

    /* renamed from: Va */
    private void m37665Va(ContactPersonInfo personInfo) {
        for (UserFlower userFlower : new ArrayList(this.f32648A)) {
            if (TextUtils.equals(userFlower.getPuid(), personInfo.getPuid())) {
                personInfo.setUserFlowerData(userFlower.getCount());
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m37670Za(List<String> uids) {
        C24197p.m98584k(this.f36745n).m98591p("MyGroupChatDetailFragment", uids, new C9789o());
    }

    /* renamed from: ab */
    private void m37672ab(DatePickerDialog dialog) {
        if (dialog == null) {
            return;
        }
        long jM38064d = dialog.m38064d();
        long jM38063c = dialog.m38063c();
        this.f32660M = jM38064d;
        this.f32661N = jM38063c;
    }

    /* renamed from: bb */
    private void m37674bb() {
        if (this.f32673x.isEmpty() && this.f32674y.isEmpty()) {
            return;
        }
        if (this.f32650C != C10883e.f36857h) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtras(getArguments());
        C38006a.m156581c(this.f32674y);
        this.f36745n.setResult(-1, intent2);
        this.f36745n.finish();
    }

    /* renamed from: fb */
    private C26058b m37681fb(final List<ConversationInfo> list_selected) {
        return new C9777c(list_selected);
    }

    /* renamed from: ib */
    private void m37685ib() {
        if (this.f36736e.f36803h.isChecked()) {
            Iterator<ContactPersonInfo> it = this.f32667r.iterator();
            while (it.hasNext()) {
                ContactPersonInfo next = it.next();
                if (!this.f32675z.contains(next)) {
                    this.f32674y.remove(next);
                }
            }
            m37687jb(true);
        } else {
            Iterator<ContactPersonInfo> it2 = this.f32667r.iterator();
            while (it2.hasNext()) {
                ContactPersonInfo next2 = it2.next();
                if (!this.f32674y.contains(next2)) {
                    this.f32674y.add(next2);
                }
            }
            m37687jb(false);
        }
        m37709tb();
        this.f32670u.notifyDataSetChanged();
    }

    /* renamed from: jb */
    private void m37687jb(boolean selAll) {
        if (selAll) {
            this.f36736e.f36803h.setChecked(true);
            this.f36736e.f36803h.setText(getString(C8207R.string.bookCollections_SelectAll));
        } else {
            this.f36736e.f36803h.setChecked(false);
            this.f36736e.f36803h.setText(getString(C8207R.string.bookCollections_canselSelectAll));
        }
    }

    /* renamed from: kb */
    private void m37689kb() {
        SearchChatPersonMessageHeader searchChatPersonMessageHeader = this.f32663P;
        if (searchChatPersonMessageHeader == null) {
            return;
        }
        long j11 = this.f32660M;
        if (j11 <= 0) {
            long j12 = this.f32661N;
            if (j12 <= 0 && j12 <= j11) {
                searchChatPersonMessageHeader.m77567a();
                return;
            }
        }
        searchChatPersonMessageHeader.m77570d();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
        if (C10025l.m38280m(this.f32660M, this.f32661N)) {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("dd日");
            this.f32663P.setDate(simpleDateFormat.format(Long.valueOf(this.f32660M)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat2.format(Long.valueOf(this.f32661N)));
            return;
        }
        if (C10025l.m38281n(this.f32660M, this.f32661N)) {
            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("MM月dd日");
            this.f32663P.setDate(simpleDateFormat.format(Long.valueOf(this.f32660M)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat3.format(Long.valueOf(this.f32661N)));
            return;
        }
        if (this.f32660M == 0) {
            this.f32663P.setDate(simpleDateFormat.format(Long.valueOf(this.f32661N)) + "之前");
            return;
        }
        if (this.f32661N == 0) {
            this.f32663P.setDate(simpleDateFormat.format(Long.valueOf(this.f32660M)) + "之后");
            return;
        }
        this.f32663P.setDate(simpleDateFormat.format(Long.valueOf(this.f32660M)) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + simpleDateFormat.format(Long.valueOf(this.f32661N)));
    }

    /* renamed from: mb */
    private void m37692mb() {
        List<EMMessage> listSearchMsgFromDB;
        if (this.f32662O == null) {
            EMConversation eMConversationM37723Qa = m37723Qa(this.f32664o);
            if (eMConversationM37723Qa == null || (listSearchMsgFromDB = eMConversationM37723Qa.searchMsgFromDB(1L, 2, EMConversation.EMSearchDirection.DOWN)) == null || listSearchMsgFromDB.size() == 0) {
                return;
            } else {
                this.f32662O = new DatePickerDialog(getContext()).m38068h(new Date(listSearchMsgFromDB.get(0).getMsgTime()), new Date()).m38067g(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.v3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MyGroupChatDetailFragment.m37693n9(this.f33364a, view);
                    }
                });
            }
        }
        this.f32662O.show();
    }

    /* renamed from: p9 */
    public static /* synthetic */ Object m37697p9(MyGroupChatDetailFragment myGroupChatDetailFragment, long j11, long j12, List list) {
        List<EMMessage> listSearchMsgFromDB;
        MyGroupChatDetailFragment myGroupChatDetailFragment2 = myGroupChatDetailFragment;
        if (!C26119y.m106919e0(myGroupChatDetailFragment2.getContext())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            EMConversation eMConversationM37723Qa = myGroupChatDetailFragment2.m37723Qa(myGroupChatDetailFragment2.f32664o);
            if (eMConversationM37723Qa != null) {
                long msgTime = (j11 != 0 || (listSearchMsgFromDB = eMConversationM37723Qa.searchMsgFromDB(1L, 2, EMConversation.EMSearchDirection.DOWN)) == null || listSearchMsgFromDB.size() <= 0) ? j11 : listSearchMsgFromDB.get(0).getMsgTime();
                long jCurrentTimeMillis2 = j12 == 0 ? System.currentTimeMillis() + 10000 : j12;
                C6335d.m22919d().mo22905d("MyGroupChatDetailFragment", " =search= " + j11 + " = " + j12 + " = " + msgTime + " = " + j12);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (!C26119y.m106919e0(myGroupChatDetailFragment2.getContext())) {
                        EMConversation eMConversation = eMConversationM37723Qa;
                        long j13 = jCurrentTimeMillis2;
                        contactPersonInfo.setMessageCount(myGroupChatDetailFragment2.m37732hb(eMConversation, contactPersonInfo, msgTime, j13));
                        myGroupChatDetailFragment2 = myGroupChatDetailFragment;
                        jCurrentTimeMillis2 = j13;
                        eMConversationM37723Qa = eMConversation;
                    }
                }
                C6335d.m22919d().mo22907e("MyGroupChatDetailFragment", " =search end= " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return null;
            }
        }
        return null;
    }

    /* renamed from: pb */
    private void m37699pb(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f36745n);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        if (this.f32656I) {
            customerDialog.m24858C("选择" + name + "为新的创建者后，你将立即失去创建者身份和权限");
        } else if (this.f32659L) {
            customerDialog.m24858C(name + "将成为该群群主，确定后你将立即失去群主身份");
        } else {
            customerDialog.m24858C(getString(C8207R.string.message_chatinfo_select_new_tag1) + name + getString(C8207R.string.message_chatinfo_select_new_tag2));
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9778d());
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC9779e(member));
        customerDialog.show();
    }

    /* renamed from: tb */
    private void m37709tb() {
        int i11 = this.f32650C;
        if (i11 == C10883e.f36835S || i11 == C10883e.f36874p0 || this.f32651D == C10883e.f36889x) {
            return;
        }
        int size = this.f32673x.size() + this.f32674y.size();
        ArrayList<ContactPersonInfo> arrayList = this.f32675z;
        if (arrayList == null || arrayList.size() <= 0) {
            m41444k4(size);
        } else {
            m41444k4(size - this.f32675z.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m37712ub() {
        if (this.f32650C == C10883e.f36874p0) {
            m37733lb(0);
            return;
        }
        this.f32667r.clear();
        this.f32667r.addAll(this.f32668s);
        C9983w3 c9983w3 = this.f32670u;
        if (c9983w3 != null) {
            c9983w3.notifyDataSetChanged();
        }
    }

    /* renamed from: Qa */
    public final EMConversation m37723Qa(String imGroupId) {
        ConversationInfo conversationInfo = this.f32655H;
        EMConversation eMConversationM682b = (conversationInfo == null || conversationInfo.getEmConversation() == null) ? null : this.f32655H.getEmConversation().m682b();
        return eMConversationM682b == null ? EMClient.getInstance().chatManager().getConversation(imGroupId) : eMConversationM682b;
    }

    /* renamed from: Ra */
    public final ArrayList<ContactPersonInfo> m37724Ra(String kw2, List<String> listMemeber) {
        List<ContactPersonInfo> listM139849C = this.f32669t.m139849C(kw2);
        ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
        for (ContactPersonInfo contactPersonInfo : listM139849C) {
            if (listMemeber.contains(contactPersonInfo.getUid())) {
                arrayList.add(contactPersonInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: Ua */
    public void m37726Ua() {
        if (this.f36742k == null) {
            m37737sb(null);
        }
        if (this.f32651D == C10883e.f36889x) {
            if (TextUtils.isEmpty(this.f32665p)) {
                this.f36736e.f36798c.setText("群聊成员");
            } else {
                this.f36736e.f36798c.setText(this.f32665p);
            }
            this.f36736e.f36801f.setTextColor(Color.parseColor("#0099ff"));
            this.f36736e.f36801f.setText(C8207R.string.message_enter_chat_group);
        } else {
            int i11 = this.f32650C;
            if (i11 == C10883e.f36835S) {
                if (this.f32659L) {
                    this.f36736e.f36798c.setText(C8207R.string.pcenter_wechat_TransferGroup);
                } else if (this.f32656I) {
                    this.f36736e.f36798c.setText(C8207R.string.pcenter_title_group_topic_groupzr);
                } else {
                    this.f36736e.f36798c.setText(C8207R.string.message_chatinfo_select_new);
                }
            } else if (i11 == C10883e.f36874p0) {
                this.f36736e.f36798c.setText(getString(C8207R.string.message_search_by_member));
                this.f36736e.f36801f.setBackgroundResource(C8207R.drawable.ic_chat_search_person_sort);
                this.f36736e.f36801f.setWidth((int) C6514d.m23592a(getContext(), 24.0f));
                this.f36736e.f36801f.setHeight((int) C6514d.m23592a(getContext(), 24.0f));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f36736e.f36801f.getLayoutParams();
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = (int) C6514d.m23592a(getContext(), 8.0f);
                }
                m37689kb();
            } else {
                this.f36736e.f36798c.setText("群聊成员");
            }
        }
        this.f36736e.f36801f.setOnClickListener(this);
    }

    /* renamed from: Wa */
    public final boolean m37727Wa(EMMessage emMessage) {
        String message;
        if (emMessage.getBooleanAttribute(C10041z.f33584a, false) || !TextUtils.isEmpty(emMessage.getStringAttribute(C8560b.f28090a, null))) {
            return true;
        }
        String stringAttribute = emMessage.getStringAttribute("attachment", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            message = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(stringAttribute);
                message = "[" + C8280a.m31749d(jSONObject.optInt("attachmentType"), jSONObject) + "]";
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22936H("convertMessage...", e11);
                message = "[附件]";
            }
        }
        if (emMessage.getBooleanAttribute(C8560b.f28094c, false)) {
            message = "[语音通话]";
        }
        String stringAttribute2 = emMessage.getStringAttribute("expression_id", null);
        if (!TextUtils.isEmpty(stringAttribute2)) {
            message = stringAttribute2.equals("chaoxing_1") ? "[笑]" : stringAttribute2.equals("chaoxing_2") ? "[怒]" : stringAttribute2.equals("chaoxing_3") ? "[帅]" : stringAttribute2.equals("chaoxing_4") ? "[吃惊]" : stringAttribute2.equals("chaoxing_5") ? "[哭泣]" : stringAttribute2.equals("chaoxing_6") ? "[喜欢]" : stringAttribute2.equals("chaoxing_7") ? "[糟糕]" : stringAttribute2.equals("chaoxing_8") ? "[困倦]" : stringAttribute2.equals("chaoxing_9") ? "[天啊]" : stringAttribute2.equals("chaoxing_11") ? "[怪笑]" : stringAttribute2.equals("chaoxing_12") ? "[晕厥]" : stringAttribute2.equals("chaoxing_13") ? "[求关注]" : stringAttribute2.equals("chaoxing_14") ? "[难堪]" : stringAttribute2.equals("chaoxing_15") ? "[学习]" : stringAttribute2.equals("chaoxing_16") ? "[加油]" : stringAttribute2.equals("chaoxing_17") ? "[抱歉]" : stringAttribute2.equals("chaoxing_18") ? "[感谢学习通]" : stringAttribute2.equals("chaoxing_19") ? "[感谢]" : stringAttribute2.equals("chaoxing_20") ? "[馋]" : stringAttribute2.equals("chaoxing_21") ? "[生日快乐]" : stringAttribute2.equals("chaoxing_22") ? "[亲]" : stringAttribute2.equals("chaoxing_23") ? "[撅嘴]" : stringAttribute2.equals("chaoxing_24") ? "[吃瓜]" : stringAttribute2.equals("chaoxing_25") ? "[拍手]" : stringAttribute2.equals("chaoxing_26") ? "[比心]" : "[笑脸]";
        }
        if (emMessage.getType() == EMMessage.Type.IMAGE) {
            message = "[图片]";
        } else if (emMessage.getType() == EMMessage.Type.LOCATION) {
            message = "[位置]";
        } else if (emMessage.getType() == EMMessage.Type.FILE) {
            message = "[文件]";
        } else if (emMessage.getType() != EMMessage.Type.CMD) {
            if (emMessage.getType() == EMMessage.Type.CUSTOM) {
                message = "[自定义消息]";
            } else if (emMessage.getType() == EMMessage.Type.VOICE) {
                message = "[语音]";
            } else if (emMessage.getType() == EMMessage.Type.VIDEO) {
                message = "[视频]";
            }
        }
        if (emMessage.getType() == EMMessage.Type.TXT && C26115u.m106829l(stringAttribute2)) {
            EMTextMessageBody eMTextMessageBody = (EMTextMessageBody) emMessage.getBody();
            if (!C26115u.m106829l(eMTextMessageBody.getMessage())) {
                message = eMTextMessageBody.getMessage();
            }
        }
        return C26115u.m106829l(message);
    }

    /* renamed from: cb */
    public final void m37730cb() {
        Intent intent = new Intent(this.f36745n, (Class<?>) CourseChatActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36883u);
        intent.putExtra("imGroupName", this.f32655H.getId() + "");
        startActivityForResult(intent, 3);
    }

    /* renamed from: gb */
    public final void m37731gb(final List<ContactPersonInfo> infoList, final long startDate, final long endDate) {
        if (infoList != null && infoList.size() > 0 && (startDate > 0 || endDate > 0 || endDate > startDate)) {
            C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.ui.u3
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return MyGroupChatDetailFragment.m37697p9(this.f33342a, startDate, endDate, infoList);
                }
            }).mo31204a(getViewLifecycleOwner(), new C9788n());
            return;
        }
        C6335d.m22919d().mo22907e("MyGroupChatDetailFragment", " no=search= " + startDate + Constants.ACCEPT_TIME_SEPARATOR_SERVER + endDate);
    }

    /* renamed from: lb */
    public final void m37733lb(int start) {
        if (this.f32670u == null || this.f36737f == null) {
            return;
        }
        if (start == 0) {
            this.f32667r.clear();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f32668s.size() <= 20) {
            arrayList.addAll(this.f32668s);
        } else {
            int i11 = start + 20;
            if (this.f32668s.size() > i11) {
                arrayList.addAll(this.f32668s.subList(start, i11));
            } else {
                CopyOnWriteArrayList<ContactPersonInfo> copyOnWriteArrayList = this.f32668s;
                arrayList.addAll(copyOnWriteArrayList.subList(start, copyOnWriteArrayList.size()));
            }
        }
        this.f32667r.addAll(arrayList);
        m37731gb(arrayList, this.f32660M, this.f32661N);
        this.f32670u.notifyDataSetChanged();
        this.f36737f.setHasMoreData(this.f32667r.size() < this.f32668s.size());
    }

    /* renamed from: nb */
    public final void m37734nb(ContactPersonInfo member) {
        Bundle bundle = new Bundle();
        bundle.putString("conversationId", this.f32664o);
        bundle.putParcelable("personInfo", member);
        bundle.putInt(C10883e.f36843a, C10883e.f36874p0);
        C8107h.m31046a(this.f36745n, ChatRecordSearchResultFragment.class, bundle);
    }

    /* renamed from: ob */
    public final void m37735ob(ContactPersonInfo member, long start, long end) {
        Bundle bundle = new Bundle();
        bundle.putString("conversationId", this.f32664o);
        bundle.putParcelable("personInfo", member);
        bundle.putLong(ChatRecordSearchResultFragment.f29885z, start);
        bundle.putLong(ChatRecordSearchResultFragment.f29882A, end);
        bundle.putInt(C10883e.f36843a, C10883e.f36874p0);
        C8107h.m31046a(this.f36745n, ChatRecordSearchResultFragment.class, bundle);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        if (this.f32668s != null) {
            intent.putExtra("chatGroupId", this.f32664o);
            intent.putExtra("chatPersonCount", this.f32668s.size());
        }
        this.f36745n.setResult(0, intent);
        this.f36745n.finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f32671v.shutdownNow();
        super.onDestroy();
    }

    /* renamed from: qb */
    public final void m37736qb(final ContactPersonInfo member) {
        ((InterfaceC41629a) C32535s.m132434f("https://cv-p.chaoxing.com/").m160426g(InterfaceC41629a.class)).m168568c(this.f32664o, member.getPuid()).observe(this, new C9780f());
    }

    /* renamed from: sb */
    public final void m37737sb(final String kw2) {
        if (this.f36742k == null || !TextUtils.isEmpty(kw2)) {
            ArrayList arrayList = new ArrayList(this.f32666q.getAdminList());
            if (!this.f32659L) {
                arrayList.addAll(this.f32666q.getMembers());
            }
            ArrayList arrayList2 = new ArrayList();
            C40496a.m164887c().m31224b(new C9787m(arrayList, kw2, arrayList2), this.f32671v).mo31205b(new C9786l(arrayList2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public ContactPersonInfo m37647Ka(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    /* renamed from: La */
    private void m37649La(ArrayList<ContactPersonInfo> list_PersonInfo) {
        if (list_PersonInfo.isEmpty()) {
            C6518a.m23606k(this.f36745n, "请选择联系人").m23623s();
            return;
        }
        Intent intent = new Intent(this.f36745n, (Class<?>) CreateChatOrAddMemberActivity.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.setStaticPersonData(list_PersonInfo);
        arguments.putParcelable(C33665n.f128666z, selPersonInfo);
        intent.putExtras(arguments);
        startActivityForResult(intent, 5);
    }

    /* renamed from: Ta */
    private void m37662Ta() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32664o = arguments.getString("imGroupName");
            this.f32665p = arguments.getString("topTitle", "");
            this.f32655H = (ConversationInfo) arguments.getParcelable("conversationInfo");
            this.f32653F = arguments.getString("contrastFrom", "");
            this.f32654G = arguments.getBoolean("showSelectAll");
            this.f32657J = arguments.getBoolean("choiceModel", false);
            this.f32658K = arguments.getBoolean("choosePersonisShow", false);
            this.f32659L = arguments.getBoolean(CourseClassManagerActivity.f31947w, false);
            this.f32673x = arguments.getParcelableArrayList("selectedItems");
            this.f32674y = arguments.getParcelableArrayList("selectedPersonItems");
            this.f32650C = arguments.getInt(C10883e.f36843a, 0);
            this.f32651D = arguments.getInt(C10883e.f36847c, 0);
            this.f32660M = arguments.getLong(ChatRecordSearchResultFragment.f29885z, 0L);
            this.f32661N = arguments.getLong(ChatRecordSearchResultFragment.f29882A, 0L);
        }
    }

    /* renamed from: db */
    private void m37677db(final ConversationInfo conversationInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        String title = conversationInfo.getTitle();
        ArrayList<? extends Parcelable> parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList<? extends Parcelable> parcelableArrayList2 = arguments.getParcelableArrayList("pictureList");
        ArrayList<? extends Parcelable> parcelableArrayList3 = arguments.getParcelableArrayList("textContent");
        if (parcelableArrayList == null && parcelableArrayList2 == null && parcelableArrayList3 == null) {
            CustomerDialog customerDialog = new CustomerDialog(this.f36745n);
            if (conversationInfo.getType() == 2) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationInfo.getId());
                int iM33289k0 = C8717g0.m33289k0(group);
                if (group != null && iM33289k0 > 0) {
                    title = title + "(" + iM33289k0 + "人)";
                } else {
                    title = title + "(群聊)";
                }
            }
            customerDialog.m24858C("确定转发给：\n\n" + title);
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9790p(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9791q(customerDialog, conversationInfo));
            customerDialog.show();
            return;
        }
        Intent intent = new Intent(this.f36745n, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", getString(C8207R.string.comment_send_to) + title);
        intent.putExtra("conversationInfo", conversationInfo);
        intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
        intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
        intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
        startActivityForResult(intent, 58);
    }

    /* renamed from: eb */
    private void m37679eb(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 6);
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m37693n9(MyGroupChatDetailFragment myGroupChatDetailFragment, View view) {
        myGroupChatDetailFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        myGroupChatDetailFragment.m37672ab(myGroupChatDetailFragment.f32662O);
        myGroupChatDetailFragment.m37689kb();
        myGroupChatDetailFragment.m37731gb(myGroupChatDetailFragment.f32667r, myGroupChatDetailFragment.f32660M, myGroupChatDetailFragment.f32661N);
        myGroupChatDetailFragment.f32662O.dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m37695o9(MyGroupChatDetailFragment myGroupChatDetailFragment, View view) {
        myGroupChatDetailFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        myGroupChatDetailFragment.f32660M = 0L;
        myGroupChatDetailFragment.f32661N = 0L;
        myGroupChatDetailFragment.f32663P.m77567a();
        myGroupChatDetailFragment.f32670u.m38108k(false);
        myGroupChatDetailFragment.f32670u.notifyDataSetChanged();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rb */
    public void m37704rb(final ContactPersonInfo member) {
        C6335d.m22919d().m23008u().mo22909i("MyGroupChatDetailFragment", "transferGroup...");
        C40496a.m164887c().m31224b(new C9782h(member), this.f32671v).mo31205b(new C9781g());
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f32672w = keyword;
        m37737sb(keyword);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32649B = new C24183b(getActivity());
        this.f32669t = C35189c.m139842N(this.f36745n);
        this.f36736e.f36798c.setText(getString(C8207R.string.pcenter_message_addfirend_MemberList));
        this.f32667r = new CopyOnWriteArrayList<>();
        this.f32668s = new CopyOnWriteArrayList<>();
        m37662Ta();
        if (!TextUtils.isEmpty(this.f32664o)) {
            this.f32666q = C8717g0.m33298n0(this.f32664o);
            if (this.f32655H == null) {
                this.f32655H = C8738k1.m33490d().m33493c(this.f32664o, false);
            }
        }
        if (this.f32666q == null) {
            C6518a.m23606k(this.f36745n, "获取群聊详情失败!").m23623s();
            this.f36745n.finish();
            return;
        }
        if (this.f32653F.equals("contrast")) {
            this.f36736e.f36801f.setVisibility(8);
        } else {
            this.f36736e.f36801f.setVisibility(0);
        }
        if (this.f32673x == null) {
            this.f32673x = new ArrayList<>();
        }
        if (this.f32674y == null) {
            this.f32674y = new ArrayList<>();
        }
        ArrayList<ContactPersonInfo> arrayList = this.f32674y;
        if (arrayList != null && arrayList.size() > 0) {
            this.f32675z.addAll(this.f32674y);
        }
        m37709tb();
        this.f32656I = C8768q1.m33757l1(this.f32666q);
        C9983w3 c9983w3 = new C9983w3(this.f36745n, this.f32667r, this.f32656I);
        this.f32670u = c9983w3;
        c9983w3.m38109l(this.f32674y);
        this.f32670u.m38107j(this.f32675z);
        this.f36736e.f36803h.setOnClickListener(this);
        m37687jb(true);
        if (this.f32653F.equals("contrast")) {
            this.f32670u.m38102e(false);
        }
        int i11 = this.f32650C;
        if (i11 == C10883e.f36835S || i11 == C10883e.f36874p0 || this.f32651D == C10883e.f36889x || i11 == C10883e.f36822F) {
            this.f32670u.m38102e(this.f32658K);
        }
        this.f32670u.m38103f(this.f32649B);
        this.f32670u.m38104g(this.f32650C);
        this.f32670u.m38105h(this.f32651D);
        this.f32670u.m38106i(new C9783i());
        this.f36737f.setOnItemClickListener(this);
        m37726Ua();
        this.f36737f.setAdapter((BaseAdapter) this.f32670u);
        if (this.f32650C == C10883e.f36874p0) {
            this.f36737f.setLoadNextPageListener(new C9784j());
        }
        if (this.f36742k == null) {
            m37645Ja();
            m41443j9();
            this.f36741j.setOnClickListener(new ViewOnClickListenerC9785k());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        TitleBarView titleBarView = this.f36736e;
        if (v11 == titleBarView.f36801f) {
            if (this.f32651D == C10883e.f36889x) {
                if (this.f32650C == C10883e.f36861j) {
                    m37677db(this.f32655H);
                } else if (this.f32655H.getType() == 11) {
                    m37730cb();
                } else if (C8768q1.m33773s1(C8717g0.m33295m0(this.f32655H.getId()))) {
                    m37730cb();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                } else {
                    Intent intent = new Intent(this.f36745n, (Class<?>) ChattingActivity.class);
                    intent.putExtra("imGroupName", this.f32664o);
                    intent.putExtra(C10883e.f36843a, C10883e.f36883u);
                    startActivityForResult(intent, 3);
                }
            } else if (this.f32650C == C10883e.f36874p0) {
                m37692mb();
            } else {
                m37674bb();
            }
        } else if (v11 == titleBarView.f36803h) {
            m37685ib();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        ContactPersonInfo contactPersonInfo;
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (view instanceof ViewGropChatSwipeListItem) {
            ViewGropChatSwipeListItem viewGropChatSwipeListItem = (ViewGropChatSwipeListItem) view;
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof ContactPersonInfo) {
                contactPersonInfo = (ContactPersonInfo) itemAtPosition;
            } else {
                contactPersonInfo = null;
            }
            ContactPersonInfo contactPersonInfo2 = contactPersonInfo;
            if (contactPersonInfo2 == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (this.f32651D == C10883e.f36889x) {
                if (this.f32650C == C10883e.f36861j) {
                    m37679eb(contactPersonInfo2);
                } else {
                    C40307a.m163727u().mo63344b(getActivity(), this, contactPersonInfo2.getUid(), contactPersonInfo2.getPuid(), f32643U);
                }
            } else {
                int i11 = this.f32650C;
                if (i11 == C10883e.f36835S) {
                    m37699pb(contactPersonInfo2);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (i11 == C10883e.f36874p0) {
                    m37735ob(contactPersonInfo2, this.f32660M, this.f32661N);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                ArrayList<ContactPersonInfo> arrayList = this.f32675z;
                if (arrayList != null && arrayList.size() > 0) {
                    Iterator<ContactPersonInfo> it = this.f32675z.iterator();
                    while (it.hasNext()) {
                        if (TextUtils.equals(it.next().getPuid(), contactPersonInfo2.getPuid())) {
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    }
                }
                boolean z11 = false;
                if (!viewGropChatSwipeListItem.m100305b()) {
                    this.f32674y.add(contactPersonInfo2);
                } else {
                    int i12 = 0;
                    while (true) {
                        if (i12 >= this.f32674y.size()) {
                            break;
                        }
                        if (TextUtils.equals(this.f32674y.get(i12).getPuid(), contactPersonInfo2.getPuid())) {
                            this.f32674y.remove(i12);
                            break;
                        }
                        i12++;
                    }
                }
                if (viewGropChatSwipeListItem.f93339a.isChecked()) {
                    viewGropChatSwipeListItem.f93339a.setChecked(false);
                    viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.state_unchecked);
                } else {
                    viewGropChatSwipeListItem.f93339a.setChecked(true);
                    viewGropChatSwipeListItem.f93339a.setButtonDrawable(C25727R.drawable.group_member_checked);
                }
                Iterator<ContactPersonInfo> it2 = this.f32667r.iterator();
                int i13 = 0;
                while (it2.hasNext()) {
                    if (this.f32674y.contains(it2.next())) {
                        i13++;
                    }
                }
                if (this.f32667r.size() > i13) {
                    z11 = true;
                }
                m37687jb(z11);
                m37709tb();
            }
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m37674bb();
    }

    /* renamed from: Sa */
    public final void m37725Sa(String puids) {
    }

    /* renamed from: Ya */
    public void m37729Ya(List<ContactPersonInfo> loadList) {
    }
}
