package com.chaoxing.mobile.chat.p217ui;

import am.C0164d;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.widget.LoadListView;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24190i;
import com.chaoxing.study.contacts.p267ui.SelPersonActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1063wv.C41240a;
import p514df.C32582w;
import p693js.C35189c;
import p740le.C37442g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40308b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelectChatFragment extends BaseSearchFragment implements ConversationAdapter.InterfaceC9209c {

    /* renamed from: J */
    public static final String f32789J = "SelectChatFragment";

    /* renamed from: K */
    public static final int f32790K = 56;

    /* renamed from: L */
    public static final int f32791L = 57;

    /* renamed from: M */
    public static final int f32792M = 58;

    /* renamed from: N */
    public static final int f32793N = 79;

    /* renamed from: O */
    public static final int f32794O = 20;

    /* renamed from: P */
    public static final int f32795P = 1;

    /* renamed from: D */
    public Handler f32799D;

    /* renamed from: F */
    public ArrayList<ForwardHistory> f32801F;

    /* renamed from: G */
    public boolean f32802G;

    /* renamed from: H */
    public FragmentActivity f32803H;

    /* renamed from: I */
    public View f32804I;

    /* renamed from: h */
    public TitleBarView f32805h;

    /* renamed from: i */
    public LoadListView f32806i;

    /* renamed from: j */
    public String f32807j;

    /* renamed from: k */
    public C9880e4 f32808k;

    /* renamed from: l */
    public List<ConversationInfo> f32809l;

    /* renamed from: m */
    public ArrayList<ConversationInfo> f32810m;

    /* renamed from: n */
    public Button f32811n;

    /* renamed from: o */
    public View f32812o;

    /* renamed from: p */
    public View f32813p;

    /* renamed from: q */
    public C8768q1 f32814q;

    /* renamed from: r */
    public C35189c f32815r;

    /* renamed from: s */
    public int f32816s;

    /* renamed from: t */
    public int f32817t;

    /* renamed from: x */
    public View f32821x;

    /* renamed from: y */
    public LoaderManager f32822y;

    /* renamed from: z */
    public int f32823z;

    /* renamed from: u */
    public int f32818u = 0;

    /* renamed from: v */
    public ExecutorService f32819v = Executors.newSingleThreadExecutor();

    /* renamed from: w */
    public boolean f32820w = false;

    /* renamed from: A */
    public List<ContactPersonInfo> f32796A = new ArrayList();

    /* renamed from: B */
    public boolean f32797B = true;

    /* renamed from: C */
    public boolean f32798C = false;

    /* renamed from: E */
    public int f32800E = 30;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$a */
    public class DialogInterfaceOnClickListenerC9815a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32824a;

        public DialogInterfaceOnClickListenerC9815a(final CustomerDialog val$cd) {
            this.f32824a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32824a.dismiss();
            SelectChatFragment selectChatFragment = SelectChatFragment.this;
            selectChatFragment.m37846P9(selectChatFragment.f32810m);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$b */
    public class C9816b extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32826a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32826a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(SelectChatFragment.this.f32803H, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "该群聊已禁言").m23623s();
            }
            SelectChatFragment.this.f32803H.setResult(-1);
            SelectChatFragment.this.f32803H.finish();
        }

        public C9816b(final List val$list_selected) {
            this.f32826a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$c */
    public class C9817c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32828a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32828a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(SelectChatFragment.this.f32803H, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "该群聊已禁言").m23623s();
            }
            SelectChatFragment.this.f32803H.setResult(-1);
            SelectChatFragment.this.f32803H.finish();
        }

        public C9817c(final List val$list_selected) {
            this.f32828a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$d */
    public class C9818d extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32830a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                for (ConversationInfo conversationInfo : this.f32830a) {
                    if (conversationInfo.getType() == 11) {
                        conversationInfo.setTitle(conversationInfo.getTitle() + "(" + (TextUtils.isEmpty(conversationInfo.getContent()) ? "默认班级" : conversationInfo.getContent().toString()) + ")");
                    }
                    c15932u.m61537e(SelectChatFragment.this.f32803H, conversationInfo);
                }
                FragmentActivity fragmentActivity = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "不能跟自己聊天").m23623s();
            }
            SelectChatFragment.this.f32803H.setResult(-1);
            SelectChatFragment.this.f32803H.finish();
        }

        public C9818d(final List val$list_selected) {
            this.f32830a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$e */
    public class C9819e extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32832a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32832a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(SelectChatFragment.this.f32803H, (ConversationInfo) it.next());
                }
                FragmentActivity fragmentActivity = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity, fragmentActivity.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                FragmentActivity fragmentActivity2 = SelectChatFragment.this.f32803H;
                C6518a.m23606k(fragmentActivity2, fragmentActivity2.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(SelectChatFragment.this.f32803H, "不能跟自己聊天").m23623s();
            }
            SelectChatFragment.this.f32803H.setResult(-1);
            SelectChatFragment.this.f32803H.finish();
        }

        public C9819e(final List val$list_selected) {
            this.f32832a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$f */
    public class C9820f implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C9820f() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            SelectChatFragment.this.m37850W9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$g */
    public class HandlerC9821g extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9821g() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                SelectChatFragment.this.mo37858ha();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$h */
    public class ViewOnClickListenerC9822h implements View.OnClickListener {
        public ViewOnClickListenerC9822h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectChatFragment.this.m37845O9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$i */
    public class ViewOnClickListenerC9823i implements View.OnClickListener {
        public ViewOnClickListenerC9823i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            Bundle bundle;
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(SelectChatFragment.this.getActivity(), (Class<?>) SelectChatSearchActivity.class);
            Bundle arguments = SelectChatFragment.this.getArguments();
            if (arguments == null) {
                bundle = new Bundle();
            } else {
                bundle = new Bundle(arguments);
            }
            bundle.putInt("selCount", SelectChatFragment.this.f32810m.size());
            bundle.putParcelableArrayList("selectedItems", SelectChatFragment.this.f32810m);
            bundle.remove("kw");
            bundle.putBoolean("selectModel", true);
            bundle.putInt(C0164d.f697c, 70);
            intent.putExtras(bundle);
            SelectChatFragment.this.startActivityForResult(intent, 57);
            C24169d.m98307S(SelectChatFragment.this.f32803H).m98365h0(null);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$j */
    public class C9824j implements AdapterView.OnItemClickListener {
        public C9824j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ConversationInfo conversationInfo = (ConversationInfo) parent.getItemAtPosition(position);
            if (conversationInfo != null) {
                SelectChatFragment.this.m37844N9(conversationInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$k */
    public class ViewOnClickListenerC9825k implements View.OnClickListener {
        public ViewOnClickListenerC9825k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (SelectChatFragment.this.f32816s == C10883e.f36861j) {
                SelectChatFragment.this.m37824X9();
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            SelectChatFragment selectChatFragment = SelectChatFragment.this;
            if (selectChatFragment.f32797B) {
                selectChatFragment.m37856fa();
            } else {
                selectChatFragment.f32797B = true;
                selectChatFragment.m37857ga();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$l */
    public class ViewOnClickListenerC9826l implements View.OnClickListener {
        public ViewOnClickListenerC9826l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SelectChatFragment.this.m37854ca();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$m */
    public class C9827m implements InterfaceC40499d<List<ConversationInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelectChatFragment.this.f32806i.getListView().m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$m$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SelectChatFragment.this.f32806i.getListView().m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9827m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> conversationInfos) {
            SelectChatFragment.this.f32798C = false;
            if (C26119y.m106919e0(SelectChatFragment.this.getActivity())) {
                return;
            }
            SelectChatFragment.this.f32804I.setVisibility(8);
            SelectChatFragment.this.f32809l.clear();
            SelectChatFragment.this.f32809l.addAll(conversationInfos);
            SelectChatFragment.this.f32806i.m38802g(SelectChatFragment.this.f32808k);
            if (SelectChatFragment.this.f32818u != 0 || TextUtils.isEmpty(SelectChatFragment.this.f32807j)) {
                if (SelectChatFragment.this.f32820w) {
                    SelectChatFragment.this.f32799D.postDelayed(new b(), 300L);
                }
            } else {
                if (!SelectChatFragment.this.f32820w) {
                    SelectChatFragment.this.m37854ca();
                    return;
                }
                if (!SelectChatFragment.this.f32809l.isEmpty() || SelectChatFragment.this.f32806i.getListView().m107071v()) {
                    SelectChatFragment.this.f32799D.postDelayed(new a(), 300L);
                    return;
                }
                SelectChatFragment.this.f32806i.m38799d(false, null);
                SelectChatFragment.this.f32806i.getListView().m107075z(false, null);
                SelectChatFragment.this.f32806i.m38802g(SelectChatFragment.this.f32808k);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            SelectChatFragment.this.f32798C = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$n */
    public class C9828n implements InterfaceC40498c<List<ConversationInfo>> {
        public C9828n() {
        }

        /* renamed from: a */
        public List<ConversationInfo> m37863a() {
            ConversationInfo conversationInfoM33880h0;
            ConversationInfo conversationInfoM33880h02;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            if (SelectChatFragment.this.f32818u == 2) {
                SelectChatFragment selectChatFragment = SelectChatFragment.this;
                selectChatFragment.f32814q.m33834O2(listSynchronizedList, selectChatFragment.f32807j);
                SelectChatFragment.this.f32814q.m33915y2(listSynchronizedList);
            } else if (SelectChatFragment.this.f32818u == 1) {
                SelectChatFragment selectChatFragment2 = SelectChatFragment.this;
                selectChatFragment2.f32814q.m33826L2(listSynchronizedList, selectChatFragment2.f32807j);
                SelectChatFragment.this.f32814q.m33915y2(listSynchronizedList);
            } else {
                SelectChatFragment selectChatFragment3 = SelectChatFragment.this;
                selectChatFragment3.f32814q.m33808G2(listSynchronizedList, selectChatFragment3.f32807j);
                SelectChatFragment.this.f32814q.m33915y2(listSynchronizedList);
                if (SelectChatFragment.this.f32818u == 0 && !TextUtils.isEmpty(SelectChatFragment.this.f32807j)) {
                    List listM37847R9 = SelectChatFragment.this.m37847R9(listSynchronizedList);
                    List<ContactPersonInfo> listM98509h = C24190i.m98503i(SelectChatFragment.this.f32803H).m98509h(SelectChatFragment.this.f32815r.m139892h0(SelectChatFragment.this.f32807j));
                    if (listM98509h != null) {
                        ArrayList arrayList = new ArrayList();
                        for (ContactPersonInfo contactPersonInfo : listM98509h) {
                            if (!SelectChatFragment.this.m37848T9(listM37847R9, contactPersonInfo.getUid()) && (conversationInfoM33880h02 = SelectChatFragment.this.f32814q.m33880h0(contactPersonInfo)) != null) {
                                listSynchronizedList.add(conversationInfoM33880h02);
                                arrayList.add(conversationInfoM33880h02);
                            }
                        }
                        listM37847R9.addAll(arrayList);
                    }
                    for (int i11 = 0; i11 < SelectChatFragment.this.f32796A.size(); i11++) {
                        ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) SelectChatFragment.this.f32796A.get(i11);
                        if (!SelectChatFragment.this.m37848T9(listM37847R9, contactPersonInfo2.getUid()) && (conversationInfoM33880h0 = SelectChatFragment.this.f32814q.m33880h0(contactPersonInfo2)) != null) {
                            listSynchronizedList.add(conversationInfoM33880h0);
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listSynchronizedList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM37863a = m37863a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM37863a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$o */
    public class DialogInterfaceOnClickListenerC9829o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32842a;

        public DialogInterfaceOnClickListenerC9829o(final CustomerDialog val$cd) {
            this.f32842a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32842a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectChatFragment$p */
    public final class C9830p implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {
        public C9830p() {
        }

        public /* synthetic */ C9830p(SelectChatFragment selectChatFragment, HandlerC9821g handlerC9821g) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            SelectChatFragment.this.f32822y.destroyLoader(79);
            if (data.getResult() == 1) {
                SelectChatFragment.this.f32823z = data.getData().getAllCount();
                SelectChatFragment.this.m37842K9(data.getData().getList());
                SelectChatFragment.this.mo37858ha();
                if (SelectChatFragment.this.f32796A.size() >= SelectChatFragment.this.f32823z) {
                    SelectChatFragment.this.f32806i.getListView().setHasMoreData(false);
                } else {
                    SelectChatFragment.this.f32806i.getListView().setHasMoreData(true);
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 79) {
                return new DataListLoader(SelectChatFragment.this.f32803H, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* renamed from: M9 */
    private void m37820M9() {
        this.f32797B = false;
        this.f32810m.clear();
        this.f32808k.m37966s(this.f32797B);
        this.f32808k.notifyDataSetChanged();
        m37826ea();
    }

    /* renamed from: U9 */
    public boolean mo37849U9() {
        return false;
    }

    /* renamed from: ca */
    public final void m37854ca() {
        this.f32820w = true;
        m37850W9();
        this.f32806i.getListView().removeFooterView(this.f32821x);
        this.f32806i.getListView().m107073x(true);
        this.f32806i.getListView().setHasMoreData(true);
        this.f32806i.getListView().m107075z(true, null);
        this.f32806i.getListView().setLoadNextPageListener(new C9820f());
    }

    /* renamed from: da */
    public final void m37855da(ConversationInfo selConversationInfo) {
        int i11 = 0;
        while (true) {
            if (i11 < this.f32810m.size()) {
                if (this.f32810m.get(i11).getId().equals(selConversationInfo.getId())) {
                    this.f32810m.remove(i11);
                    break;
                }
                i11++;
            } else if (this.f32810m.size() == this.f32800E) {
                C6518a.m23606k(this.f32803H, "最多只能选择" + this.f32800E + "个会话").m23623s();
            } else {
                this.f32810m.add(selConversationInfo);
            }
        }
        m37861ka();
    }

    /* renamed from: Q9 */
    private void m37821Q9(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        this.f32806i.m38801f(getString(C8207R.string.common_please_wait));
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList arrayList = new ArrayList();
        if (content != null && !content.isEmpty()) {
            for (SourceData.ContentInfo contentInfo : content) {
                ChatMessageBody chatMessageBodyM51819I = C13449m.m51819I(contentInfo);
                chatMessageBodyM51819I.setTextMixings(contentInfo.getTextMixings());
                arrayList.add(chatMessageBodyM51819I);
            }
        }
        if (listPic != null && !listPic.isEmpty()) {
            Iterator<AlbumItem> it = listPic.iterator();
            while (it.hasNext()) {
                ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it.next());
                if (chatMessageBodyM51817G != null) {
                    arrayList.add(chatMessageBodyM51817G);
                }
            }
        }
        if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
            if (arrayList.isEmpty()) {
                return;
            }
            C8739k2 c8739k2 = new C8739k2(this.f32803H);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(arrayList, new C9819e(list_selected));
        } else {
            C8739k2 c8739k22 = new C8739k2(this.f32803H);
            c8739k22.m33499e(list_selected);
            c8739k22.m33504j(parcelableArrayList, arrayList, new C9818d(list_selected));
        }
    }

    /* renamed from: S9 */
    private void m37822S9(View view) {
        this.f32805h = (TitleBarView) view.findViewById(C8207R.id.v_title_bar);
        this.f32806i = (LoadListView) view.findViewById(C8207R.id.v_load_list);
        this.f32813p = this.f32812o.findViewById(C8207R.id.v_create_new_chat);
        Button button = (Button) view.findViewById(C8207R.id.btnRight);
        this.f32811n = button;
        button.setVisibility(0);
        this.f32804I = view.findViewById(C8207R.id.view_loading);
    }

    /* renamed from: ba */
    private void m37825ba(ConversationInfo conversationInfo) {
        if (this.f32810m == null) {
            this.f32810m = new ArrayList<>();
        }
        this.f32810m.clear();
        this.f32810m.add(conversationInfo);
        m37853aa();
    }

    /* renamed from: L9 */
    public void m37843L9() {
        this.f32806i.m38796a();
    }

    /* renamed from: O9 */
    public void m37845O9() {
        Intent intent = new Intent(this.f32803H, (Class<?>) SelPersonActivity.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt(C10883e.f36843a, C10883e.f36857h);
        arguments.putInt(C10883e.f36845b, C10883e.f36861j);
        arguments.putParcelable("selectedItems", new SelPersonInfo());
        arguments.putString("title", "选择联系人");
        intent.putExtras(arguments);
        startActivityForResult(intent, 56);
    }

    /* renamed from: P9 */
    public final void m37846P9(final List<ConversationInfo> list_selected) {
        this.f32806i.m38801f(getString(C8207R.string.common_please_wait));
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f32803H);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C9816b(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f32803H);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C9817c(list_selected));
    }

    /* renamed from: R9 */
    public final List<ConversationInfo> m37847R9(List<ConversationInfo> list_conversation_temp) {
        ArrayList arrayList = new ArrayList();
        for (ConversationInfo conversationInfo : list_conversation_temp) {
            if (conversationInfo.getType() == 1) {
                arrayList.add(conversationInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: Y9 */
    public final void m37851Y9() {
        Intent intent = new Intent();
        intent.putExtra("selectedItems", this.f32810m);
        this.f32803H.setResult(-1, intent);
        this.f32803H.finish();
    }

    /* renamed from: Z9 */
    public final void m37852Z9(ConversationInfo conversationInfo) {
        this.f32810m.add(conversationInfo);
        Intent intent = new Intent();
        intent.putExtra("selectedItems", this.f32810m);
        this.f32803H.setResult(-1, intent);
        this.f32803H.finish();
    }

    /* renamed from: aa */
    public final void m37853aa() {
        Bundle arguments;
        if (this.f32810m == null || (arguments = getArguments()) == null) {
            return;
        }
        ArrayList<? extends Parcelable> parcelableArrayList = arguments.getParcelableArrayList("attachmentList");
        ArrayList<? extends Parcelable> parcelableArrayList2 = arguments.getParcelableArrayList("pictureList");
        ArrayList<? extends Parcelable> parcelableArrayList3 = arguments.getParcelableArrayList("textContent");
        if (parcelableArrayList != null || parcelableArrayList2 != null || parcelableArrayList3 != null) {
            Intent intent = new Intent(this.f32803H, (Class<?>) ShareToChatActivity.class);
            intent.putParcelableArrayListExtra("listSelected", this.f32810m);
            intent.putExtra("title", getString(C8207R.string.comment_send_to));
            intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
            intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
            intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
            startActivityForResult(intent, 58);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f32803H);
        if (this.f32810m.size() == 1) {
            ConversationInfo conversationInfo = this.f32810m.get(0);
            String title = conversationInfo.getTitle();
            if (conversationInfo.getType() == 2) {
                EMGroup group = EMClient.getInstance().groupManager().getGroup(conversationInfo.getId());
                int iM33289k0 = C8717g0.m33289k0(group);
                if (group == null || iM33289k0 <= 0) {
                    title = title + "(群聊)";
                } else {
                    title = title + "(" + iM33289k0 + "人)";
                }
            }
            customerDialog.m24858C("确定转发给：\n\n" + title);
        } else {
            customerDialog.m24858C("发送");
        }
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9829o(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9815a(customerDialog));
        customerDialog.show();
    }

    /* renamed from: fa */
    public void m37856fa() {
        if (this.f32810m.isEmpty()) {
            return;
        }
        if (this.f32816s != C10883e.f36861j) {
            m37851Y9();
        } else {
            m37853aa();
        }
    }

    /* renamed from: ga */
    public final void m37857ga() {
        if (this.f32797B || this.f32816s == C10883e.f36861j) {
            m37859ia();
        } else {
            this.f32811n.setText("批量");
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            setArguments(arguments);
        }
        arguments.putBoolean("choiceModel", this.f32797B);
        this.f32808k.m37966s(this.f32797B);
        this.f32808k.notifyDataSetChanged();
    }

    /* renamed from: ha */
    public void mo37858ha() {
        if (this.f32798C) {
            this.f32799D.removeMessages(1);
            this.f32799D.sendEmptyMessageDelayed(1, 500L);
        } else {
            if (this.f27009e && TextUtils.isEmpty(this.f32807j)) {
                return;
            }
            this.f32798C = true;
            C40496a.m164887c().m31224b(new C9828n(), this.f32819v).mo31205b(new C9827m());
        }
    }

    /* renamed from: ia */
    public void m37859ia() {
        if (this.f32816s == C10883e.f36861j) {
            m37860ja();
        } else {
            mo31676j9(this.f32811n, this.f32810m.size());
        }
    }

    /* renamed from: ka */
    public void m37861ka() {
        this.f32806i.m38802g(this.f32808k);
        m37859ia();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f32819v.shutdownNow();
        super.onDestroy();
    }

    @Subscribe
    public void onLoadPersonFinished(C32582w event) {
        this.f32799D.removeMessages(1);
        this.f32799D.sendEmptyMessage(1);
    }

    /* renamed from: V9 */
    private void m37823V9() {
        mo37858ha();
        if (this.f32818u == 0 && !TextUtils.isEmpty(this.f32807j)) {
            this.f32806i.getListView().m107073x(false);
            this.f32806i.getListView().addFooterView(this.f32821x);
            this.f32821x.setOnClickListener(new ViewOnClickListenerC9826l());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m37824X9() {
        C6335d.m22919d().m23008u().mo22909i(f32789J, "onClickRightBtn = " + this.f32797B);
        if (this.f32797B) {
            if (this.f32810m.isEmpty()) {
                this.f32797B = false;
                this.f32808k.m37966s(false);
                this.f32808k.notifyDataSetChanged();
            } else {
                m37853aa();
            }
        } else {
            this.f32797B = true;
            this.f32810m.clear();
            this.f32808k.m37966s(this.f32797B);
            this.f32808k.notifyDataSetChanged();
        }
        m37826ea();
    }

    /* renamed from: ea */
    private void m37826ea() {
        C6335d.m22919d().mo22905d(f32789J, "setRightBtn = " + this.f32797B + " = " + this.f32810m.size());
        this.f32811n.setTextSize(2, 15.0f);
        int i11 = 8;
        if (this.f32797B) {
            if (this.f32810m.isEmpty()) {
                C6784m.m24777m(this.f32811n, "取消多选");
                Button button = this.f32811n;
                if (!mo37849U9()) {
                    i11 = 0;
                }
                button.setVisibility(i11);
                this.f32811n.setTextColor(getResources().getColor(C8207R.color.color_b2e0ff));
                return;
            }
            this.f32811n.setVisibility(0);
            C6784m.m24777m(this.f32811n, "确定(" + this.f32810m.size() + ")");
            this.f32811n.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
            return;
        }
        Button button2 = this.f32811n;
        if (!mo37849U9()) {
            i11 = 0;
        }
        button2.setVisibility(i11);
        C6784m.m24777m(this.f32811n, getString(C8207R.string.multi_select));
        this.f32811n.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m37827l9(SelectChatFragment selectChatFragment, View view) {
        selectChatFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (selectChatFragment.f32797B) {
            selectChatFragment.m37820M9();
        } else if (selectChatFragment.getActivity() != null) {
            selectChatFragment.getActivity().finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A5 */
    public void mo35766A5(ConversationInfo conversationInfo) {
        m37855da(conversationInfo);
    }

    /* renamed from: K9 */
    public final void m37842K9(List<ContactPersonInfo> list) {
        for (ContactPersonInfo contactPersonInfo : list) {
            Iterator<ContactPersonInfo> it = this.f32796A.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                        break;
                    }
                } else {
                    contactPersonInfo.setType(11);
                    this.f32796A.add(contactPersonInfo);
                    break;
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f32820w = false;
        this.f32807j = keyword;
        this.f32796A.clear();
        if (TextUtils.isEmpty(keyword)) {
            this.f32809l.clear();
            this.f32808k.notifyDataSetChanged();
        }
        this.f32804I.setVisibility(0);
        mo37858ha();
    }

    /* renamed from: N9 */
    public final void m37844N9(ConversationInfo item) {
        Bundle bundle;
        if (item.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) item.getTagObj();
            if (folderCache != null) {
                Intent intent = new Intent(this.f32803H, (Class<?>) SelectChatInFolderFragment.class);
                Bundle arguments = getArguments();
                if (arguments == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(arguments);
                }
                bundle.remove("kw");
                bundle.putParcelable("folderCache", folderCache);
                bundle.putBoolean("choiceModel", this.f32797B);
                bundle.putInt("selCount", this.f32810m.size());
                bundle.putParcelableArrayList("selectedItems", this.f32810m);
                intent.putExtras(bundle);
                C37442g.m153806d(this, intent, 57);
                return;
            }
            return;
        }
        if (this.f32816s == C10883e.f36861j) {
            if (this.f32797B) {
                if (this.f32810m.size() == 0) {
                    m37855da(item);
                    return;
                } else {
                    m37855da(item);
                    return;
                }
            }
            m37825ba(item);
            return;
        }
        if (this.f32800E == 1) {
            ArrayList<ConversationInfo> arrayList = new ArrayList<>();
            this.f32810m = arrayList;
            arrayList.add(item);
            m37856fa();
            return;
        }
        m37855da(item);
    }

    /* renamed from: T9 */
    public final boolean m37848T9(List<ConversationInfo> list_conversation_temp, String uid) {
        if (TextUtils.isEmpty(uid)) {
            return true;
        }
        for (ConversationInfo conversationInfo : list_conversation_temp) {
            if (conversationInfo.getType() == 1 || conversationInfo.getType() == 16 || conversationInfo.getType() == 28 || conversationInfo.getType() == 29 || conversationInfo.getType() == 8) {
                if (uid.equals(conversationInfo.getId())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: W9 */
    public final void m37850W9() {
        if (!C40308b.m163733a().m163734b(this.f32807j)) {
            mo37858ha();
            this.f32806i.getListView().setHasMoreData(false);
            return;
        }
        this.f32822y.destroyLoader(79);
        String strM86727Ib = C21883s.m86727Ib(this.f32807j, (this.f32796A.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86727Ib);
        this.f32822y.initLoader(79, bundle, new C9830p(this, null));
    }

    /* renamed from: ja */
    public final void m37860ja() {
        m37826ea();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f32806i.m38799d(false, getString(C8207R.string.no_cotent));
        if (!this.f27009e) {
            m37843L9();
            this.f32813p.setOnClickListener(new ViewOnClickListenerC9822h());
            this.f32806i.f34194i.setOnClickListener(new ViewOnClickListenerC9823i());
        } else {
            this.f32805h.setVisibility(8);
        }
        int i11 = this.f32816s;
        if (i11 == C10883e.f36861j) {
            this.f32818u = 0;
            this.f32805h.f36798c.setText(C8207R.string.forward_shard);
        } else if (i11 == C10883e.f36822F) {
            this.f32818u = 1;
            this.f32805h.f36798c.setText("选择群聊");
        } else {
            this.f32818u = 1;
            this.f32805h.f36798c.setText("选择群聊");
        }
        this.f32808k.m37966s(this.f32797B);
        this.f32808k.m35763p(this.f32802G);
        this.f32805h.f36796a.setVisibility(0);
        this.f32805h.f36796a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.ui.f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectChatFragment.m37827l9(this.f33090a, view);
            }
        });
        this.f32806i.getListView().setAdapter((BaseAdapter) this.f32808k);
        this.f32806i.getListView().setOnItemClickListener(new C9824j());
        m37823V9();
        this.f32806i.getListView().setHasMoreData(false);
        this.f32806i.getListView().m107074y();
        this.f32811n.setOnClickListener(new ViewOnClickListenerC9825k());
        this.f32808k.m35758k(this);
        m37857ga();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 56 && resultCode == -1) {
            this.f32803H.setResult(resultCode);
            this.f32803H.finish();
            return;
        }
        if (requestCode == 57) {
            if (resultCode == -1) {
                this.f32803H.setResult(resultCode, data);
                this.f32803H.finish();
                return;
            } else {
                if (data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems")) != null) {
                    this.f32810m.clear();
                    this.f32810m.addAll(parcelableArrayListExtra);
                    m37861ka();
                    return;
                }
                return;
            }
        }
        if (requestCode == 58 && resultCode == -1 && data != null) {
            m37821Q9(this.f32810m, data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32803H = getActivity();
        this.f32822y = getLoaderManager();
        this.f32809l = new ArrayList();
        this.f32810m = new ArrayList<>();
        this.f32808k = new C9880e4(this.f32803H, this.f32809l);
        this.f32814q = C8768q1.m33733O0(this.f32803H);
        this.f32815r = C35189c.m139842N(this.f32803H);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f32816s = arguments.getInt(C10883e.f36843a);
            this.f32817t = arguments.getInt(C10883e.f36847c);
            this.f32797B = arguments.getBoolean("choiceModel", true);
            this.f32802G = arguments.getBoolean("selectModel", false);
            ArrayList<ConversationInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            if (parcelableArrayList != null) {
                this.f32810m = parcelableArrayList;
            }
            this.f32801F = arguments.getParcelableArrayList("histories");
            if (this.f32816s == C10883e.f36879s) {
                this.f32800E = 10;
            }
            int i11 = arguments.getInt("maxcount");
            if (i11 > 0) {
                this.f32800E = i11;
            }
            if (this.f32800E == 1) {
                this.f32797B = false;
            }
        }
        this.f32808k.m37967t(this.f32810m);
        this.f32799D = new HandlerC9821g();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.layout_common_list_page, (ViewGroup) null);
        this.f32821x = inflater.inflate(C25727R.layout.item_footer_conversation_search, (ViewGroup) null);
        this.f32812o = inflater.inflate(C8207R.layout.header_select_chat, (ViewGroup) null);
        m37822S9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        EventBus.getDefault().register(this);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        EventBus.getDefault().unregister(this);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m37856fa();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t3 */
    public void mo35773t3(ConversationInfo conversationInfo) {
        startActivity(C24702w.m101055b(getContext(), null, conversationInfo.getId()));
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A2 */
    public void mo35765A2(ConversationFolder folder) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: E7 */
    public void mo35767E7(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: L3 */
    public void mo35768L3(Parcelable parcelable) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: Q3 */
    public void mo35769Q3(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: d6 */
    public void mo35770d6(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: m2 */
    public void mo35771m2(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t6 */
    public void mo35774t6(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: n6 */
    public void mo35772n6(ConversationInfo conversationInfo, boolean isMark) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: z6 */
    public void mo35775z6(ConversationInfo conversationInfo, boolean add) {
    }
}
