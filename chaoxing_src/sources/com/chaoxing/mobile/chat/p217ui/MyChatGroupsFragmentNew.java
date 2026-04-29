package com.chaoxing.mobile.chat.p217ui;

import af.C0135b;
import af.C0139f;
import am.InterfaceC0162b;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ChatMessageBody;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8724h2;
import com.chaoxing.mobile.chat.manager.C8739k2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9962s3;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.viewmodel.MyChatGroupsViewModel;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.widget.GropChatItemView;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33665n;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1063wv.C41240a;
import p509d9.InterfaceC32467c;
import p578fh.C33064b;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyChatGroupsFragmentNew extends DefaultListFragment implements InterfaceC32467c, ConversationAdapter.InterfaceC9209c {

    /* renamed from: I */
    public static final String f32589I = "MyChatGroupsFragmentNew";

    /* renamed from: J */
    public static final int f32590J = 1;

    /* renamed from: K */
    public static final int f32591K = 5;

    /* renamed from: L */
    public static final int f32592L = 8;

    /* renamed from: M */
    public static final int f32593M = 65316;

    /* renamed from: A */
    public int f32594A;

    /* renamed from: B */
    public int f32595B;

    /* renamed from: C */
    public String f32596C;

    /* renamed from: D */
    public String f32597D;

    /* renamed from: E */
    public int f32598E;

    /* renamed from: F */
    public boolean f32599F;

    /* renamed from: H */
    public InterfaceC40497b<EMGroup> f32601H;

    /* renamed from: o */
    public List<ConversationInfo> f32602o;

    /* renamed from: p */
    public C9962s3 f32603p;

    /* renamed from: q */
    public int f32604q;

    /* renamed from: r */
    public ConversationInfo f32605r;

    /* renamed from: y */
    public MyChatGroupsViewModel f32612y;

    /* renamed from: s */
    public ArrayList<ConversationInfo> f32606s = new ArrayList<>();

    /* renamed from: t */
    public ArrayList<ConversationInfo> f32607t = new ArrayList<>();

    /* renamed from: u */
    public ArrayList<ContactPersonInfo> f32608u = new ArrayList<>();

    /* renamed from: v */
    public boolean f32609v = false;

    /* renamed from: w */
    public boolean f32610w = false;

    /* renamed from: x */
    public int f32611x = 30;

    /* renamed from: z */
    public String f32613z = "";

    /* renamed from: G */
    public Executor f32600G = C10881c.m41487g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$a */
    public class C9759a implements C9962s3.c {
        public C9759a() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9962s3.c
        /* renamed from: a */
        public boolean mo37541a(ConversationInfo item) {
            if (MyChatGroupsFragmentNew.this.f32607t == null) {
                return false;
            }
            for (int i11 = 0; i11 < MyChatGroupsFragmentNew.this.f32607t.size(); i11++) {
                if (C26117w.m106852d(((ConversationInfo) MyChatGroupsFragmentNew.this.f32607t.get(i11)).getId(), item.getId())) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9962s3.c
        /* renamed from: b */
        public void mo37542b(ConversationInfo conversationInfo, GropChatItemView itemView) {
            MyChatGroupsFragmentNew.this.m37547Aa(conversationInfo, itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$b */
    public class ViewOnClickListenerC9760b implements View.OnClickListener {
        public ViewOnClickListenerC9760b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            MyChatGroupsFragmentNew.this.m37552Da();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$c */
    public class ViewOnClickListenerC9761c implements View.OnClickListener {
        public ViewOnClickListenerC9761c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyChatGroupsFragmentNew.this.f36745n, (Class<?>) MyChatGroupSearchActivity.class);
            Bundle arguments = MyChatGroupsFragmentNew.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            intent.putExtras(arguments);
            MyChatGroupsFragmentNew.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$d */
    public class C9762d implements Observer<List<ConversationInfo>> {
        public C9762d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ConversationInfo> conversationInfos) {
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsFragmentNew.f32589I, "subscribeUi.onChanged.");
            if (conversationInfos != null) {
                MyChatGroupsFragmentNew.this.m37620Ha(conversationInfos);
            } else {
                MyChatGroupsFragmentNew.this.f36738g.setVisibility(8);
                C8717g0.m33312u0(MyChatGroupsFragmentNew.this.f36745n.getApplicationContext()).m33363q1();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$e */
    public class C9763e implements Observer<Result<String>> {
        public C9763e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<String> stringResult) {
            MyChatGroupsFragmentNew.this.f36738g.setVisibility(8);
            C6518a.m23606k(MyChatGroupsFragmentNew.this.getContext(), stringResult.getMessage()).m23623s();
            C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, "获取群聊失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$f */
    public class C9764f implements InterfaceC40498c<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ List f32619a;

        public C9764f(final List val$conversationInfos) {
            this.f32619a = val$conversationInfos;
        }

        /* renamed from: a */
        public EMGroup m37624a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsFragmentNew.f32589I, "doInBackground..");
            for (int size = this.f32619a.size() - 1; size >= 0; size--) {
                ConversationInfo conversationInfo = (ConversationInfo) this.f32619a.get(size);
                C0139f c0139fM33452c = C8724h2.m33450d().m33452c(conversationInfo.getId());
                if (C8768q1.m33773s1(c0139fM33452c)) {
                    this.f32619a.remove(conversationInfo);
                } else if (!TextUtils.isEmpty(conversationInfo.getTitle()) && conversationInfo.getTitle().startsWith("分组讨论")) {
                    this.f32619a.remove(conversationInfo);
                }
                if (c0139fM33452c != null) {
                    c0139fM33452c.m694f();
                }
            }
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsFragmentNew.f32589I, "doInBackground..success");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM37624a = m37624a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM37624a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$g */
    public class C9765g implements InterfaceC40499d<EMGroup> {

        /* renamed from: a */
        public final /* synthetic */ List f32621a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyChatGroupsFragmentNew.this.f36737f.m107074y();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9765g(final List val$conversationInfos) {
            this.f32621a = val$conversationInfos;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup group) {
            MyChatGroupsFragmentNew myChatGroupsFragmentNew;
            int i11;
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsFragmentNew.f32589I, "onComplete..");
            MyChatGroupsFragmentNew.this.f36738g.setVisibility(8);
            MyChatGroupsFragmentNew.this.f32602o.clear();
            if (this.f32621a.isEmpty()) {
                NoDataTipView noDataTipView = MyChatGroupsFragmentNew.this.f36740i;
                if (TextUtils.isEmpty(MyChatGroupsFragmentNew.this.f36744m)) {
                    myChatGroupsFragmentNew = MyChatGroupsFragmentNew.this;
                    i11 = C8207R.string.has_no_data;
                } else {
                    myChatGroupsFragmentNew = MyChatGroupsFragmentNew.this;
                    i11 = C25727R.string.common_no_search_result;
                }
                noDataTipView.setTipText(myChatGroupsFragmentNew.getString(i11));
                MyChatGroupsFragmentNew.this.f36740i.setVisibility(0);
            } else {
                MyChatGroupsFragmentNew.this.f32602o.addAll(this.f32621a);
                MyChatGroupsFragmentNew.this.f36740i.setVisibility(8);
            }
            MyChatGroupsFragmentNew.this.f32603p.notifyDataSetChanged();
            MyChatGroupsFragmentNew.this.f36737f.postDelayed(new a(), 600L);
            if (!TextUtils.isEmpty(MyChatGroupsFragmentNew.this.f32613z)) {
                MyChatGroupsFragmentNew.this.f36736e.f36798c.setText(MyChatGroupsFragmentNew.this.f32613z + "(" + MyChatGroupsFragmentNew.this.f32602o.size() + ")");
                return;
            }
            MyChatGroupsFragmentNew.this.f36736e.f36798c.setText(MyChatGroupsFragmentNew.this.f36745n.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat) + "(" + MyChatGroupsFragmentNew.this.f32602o.size() + ")");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            C6335d.m22919d().m23008u().mo22909i(MyChatGroupsFragmentNew.f32589I, "onError throwable.." + throwable.getMessage());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$h */
    public class DialogInterfaceOnClickListenerC9766h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f32623a;

        public DialogInterfaceOnClickListenerC9766h(final ConversationInfo val$conversationInfo) {
            this.f32623a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyChatGroupsFragmentNew.this.m37607ta(this.f32623a.getId(), this.f32623a.isMyGroup());
            MyChatGroupsFragmentNew.this.f36737f.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$i */
    public class DialogInterfaceOnClickListenerC9767i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9767i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            MyChatGroupsFragmentNew.this.f36737f.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$j */
    public class DialogInterfaceOnClickListenerC9768j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32626a;

        public DialogInterfaceOnClickListenerC9768j(final CustomerDialog val$cd) {
            this.f32626a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32626a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$k */
    public class DialogInterfaceOnClickListenerC9769k implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32628a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f32629b;

        public DialogInterfaceOnClickListenerC9769k(final CustomerDialog val$cd, final ConversationInfo val$conversationInfo) {
            this.f32628a = val$cd;
            this.f32629b = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32628a.dismiss();
            MyChatGroupsFragmentNew.this.m37609ua(this.f32629b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$l */
    public class C9770l extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32631a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32631a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragmentNew.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, "不能跟自己聊天").m23623s();
            }
            MyChatGroupsFragmentNew.this.f36745n.setResult(-1);
            MyChatGroupsFragmentNew.this.f36745n.finish();
        }

        public C9770l(final List val$list_selected) {
            this.f32631a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$m */
    public class C9771m extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32633a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32633a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragmentNew.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyChatGroupsFragmentNew.this.f36745n.setResult(-1);
            MyChatGroupsFragmentNew.this.f36745n.finish();
        }

        public C9771m(final List val$list_selected) {
            this.f32633a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$n */
    public class C9772n extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32635a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32635a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragmentNew.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, MyChatGroupsFragmentNew.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragmentNew.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyChatGroupsFragmentNew.this.f36745n.setResult(-1);
            MyChatGroupsFragmentNew.this.f36745n.finish();
        }

        public C9772n(final List val$list_selected) {
            this.f32635a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$o */
    public class C9773o implements AdapterView.OnItemClickListener {
        public C9773o() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MyChatGroupsFragmentNew.this.m37619Ca((ConversationInfo) parent.getItemAtPosition(position), (GropChatItemView) view);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragmentNew$p */
    public class ViewOnClickListenerC9774p implements View.OnClickListener {
        public ViewOnClickListenerC9774p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyChatGroupsFragmentNew.this.f36739h.setVisibility(8);
            MyChatGroupsFragmentNew myChatGroupsFragmentNew = MyChatGroupsFragmentNew.this;
            myChatGroupsFragmentNew.m37618za(myChatGroupsFragmentNew.f36744m);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: Ha */
    public final synchronized void m37620Ha(List<ConversationInfo> conversationInfos) {
        try {
            C6335d.m22919d().m23008u().mo22909i(f32589I, "removeMeetingChatGroup..");
            InterfaceC40497b<EMGroup> interfaceC40497b = this.f32601H;
            if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
                this.f32601H.cancel();
            }
            InterfaceC40497b<EMGroup> interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C9764f(conversationInfos));
            this.f32601H = interfaceC40497bMo31222a;
            interfaceC40497bMo31222a.mo31204a(this, new C9765g(conversationInfos));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            int i11 = this.f32604q;
            if ((i11 == C10883e.f36861j || i11 == C10883e.f36879s || i11 == C10883e.f36866l0) && resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            if (!this.f32609v) {
                m37618za(null);
                return;
            }
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            } else {
                if (data != null) {
                    ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                    ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedPersonItems");
                    this.f32606s.clear();
                    this.f32606s.addAll(parcelableArrayListExtra);
                    this.f32608u.clear();
                    this.f32608u.addAll(parcelableArrayListExtra2);
                    this.f32603p.notifyDataSetChanged();
                    m37565Ka();
                    return;
                }
                return;
            }
        }
        if (requestCode != 65316) {
            if (requestCode == 5) {
                if (resultCode == -1) {
                    this.f36745n.setResult(-1, new Intent());
                    this.f36745n.finish();
                    return;
                }
                return;
            }
            if (requestCode == 8 && resultCode == -1 && data != null) {
                m37611va((ConversationInfo) data.getParcelableExtra("conversationInfo"), data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
                return;
            }
            return;
        }
        if (resultCode == -1) {
            if (this.f32604q == C10883e.f36822F) {
                data.putExtra("selectedItems", this.f32606s);
            }
            this.f36745n.setResult(resultCode, data);
            this.f36745n.finish();
            return;
        }
        if (data == null) {
            return;
        }
        ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
        ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedPersonItems");
        int i12 = 0;
        int intExtra = data.getIntExtra("chatPersonCount", 0);
        String stringExtra = data.getStringExtra("chatGroupId");
        if (this.f32602o != null) {
            while (true) {
                if (i12 < this.f32602o.size()) {
                    ConversationInfo conversationInfo = this.f32602o.get(i12);
                    if (conversationInfo != null && TextUtils.equals(stringExtra, conversationInfo.getId())) {
                        conversationInfo.setShowNum(intExtra);
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
        }
        if (parcelableArrayListExtra3 != null) {
            this.f32606s.clear();
            this.f32606s.addAll(parcelableArrayListExtra3);
        }
        if (parcelableArrayListExtra4 != null) {
            this.f32608u.clear();
            this.f32608u.addAll(parcelableArrayListExtra4);
            this.f32608u = data.getParcelableArrayListExtra("selectedPersonItems");
        }
        C9962s3 c9962s3 = this.f32603p;
        if (c9962s3 != null) {
            c9962s3.notifyDataSetChanged();
        }
        m37565Ka();
    }

    /* renamed from: ya */
    public final boolean m37621ya(ConversationInfo conversationInfo) {
        C0139f c0139fM33295m0;
        if (conversationInfo == null || (c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId())) == null) {
            return false;
        }
        return conversationInfo.getType() == 11 ? C8717g0.m33290k1(c0139fM33295m0.m692d()) && !conversationInfo.getChatCourseInfo().isTeacher() : C8717g0.m33290k1(c0139fM33295m0.m692d()) && !TextUtils.equals(c0139fM33295m0.m698j(), AccountManager.m97946E().m97969F().getUid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m37547Aa(ConversationInfo conversationInfo, GropChatItemView itemView) {
        ArrayList<ConversationInfo> arrayList;
        ArrayList<ConversationInfo> arrayList2;
        int i11 = 0;
        if (this.f32607t != null) {
            for (int i12 = 0; i12 < this.f32607t.size(); i12++) {
                if (C26117w.m106852d(this.f32607t.get(i12).getId(), conversationInfo.getId())) {
                    return;
                }
            }
        }
        if (!itemView.m100276b()) {
            while (true) {
                if (i11 >= this.f32606s.size()) {
                    break;
                }
                if (conversationInfo.getId().equals(this.f32606s.get(i11).getId())) {
                    itemView.f93253a.setChecked(true);
                    itemView.f93253a.setButtonDrawable(C25727R.drawable.state_unchecked);
                    this.f32606s.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            if (conversationInfo.getType() != 11 && (conversationInfo.getListPic() == null || conversationInfo.getListPic().isEmpty())) {
                C6518a.m23606k(this.f36745n, "数据加载中，请稍后再试").m23623s();
                itemView.f93253a.setChecked(false);
                return;
            }
            if (this.f32606s.size() >= this.f32611x) {
                C6518a.m23606k(this.f36745n, "目前最多只支持" + this.f32611x + "个选项哦").m23623s();
                itemView.f93253a.setChecked(false);
                return;
            }
            if (this.f32595B >= 0 && (arrayList2 = this.f32606s) != null && arrayList2.size() >= this.f32595B) {
                C6518a.m23606k(this.f36745n, "" + this.f32596C).m23623s();
                itemView.f93253a.setChecked(false);
                return;
            }
            if (this.f32597D.equals("contrast") && (arrayList = this.f32606s) != null && arrayList.size() > 0) {
                this.f32606s.clear();
                this.f32603p.notifyDataSetChanged();
            }
            itemView.f93253a.setChecked(true);
            itemView.f93253a.setButtonDrawable(C25727R.drawable.group_member_checked);
            this.f32606s.add(conversationInfo);
        }
        m37565Ka();
    }

    /* renamed from: Ba */
    private void m37549Ba(ConversationInfo conversationInfo) {
        int i11 = this.f32604q;
        if (i11 == C10883e.f36861j) {
            m37554Ea(conversationInfo);
            return;
        }
        if (i11 == C10883e.f36879s || i11 == C10883e.f36866l0) {
            if (i11 == C10883e.f36866l0) {
                if (m37621ya(conversationInfo)) {
                    C6518a.m23606k(this.f36745n, "该群聊已禁言").m23623s();
                    return;
                } else if (!C16758f.m64957a(this.f36745n, false)) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationInfo);
            Intent intent = new Intent();
            intent.putExtra("selectedItems", arrayList);
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
            return;
        }
        if (conversationInfo.getType() == 2 || conversationInfo.getType() == 11) {
            C0139f c0139fM33295m0 = C8717g0.m33295m0(conversationInfo.getId());
            Intent intent2 = (C8768q1.m33755k1(c0139fM33295m0) || C8768q1.m33765o1(c0139fM33295m0)) ? new Intent(this.f36745n, (Class<?>) CourseChatActivity.class) : new Intent(this.f36745n, (Class<?>) ChattingActivity.class);
            intent2.putExtra("imGroupName", conversationInfo.getId());
            intent2.putExtra(C10883e.f36843a, C10883e.f36883u);
            startActivity(intent2);
            return;
        }
        if (this.f32611x == 1) {
            this.f32606s.clear();
            this.f32606s.add(conversationInfo);
            m37552Da();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"StringFormatMatches"})
    /* renamed from: Da */
    public void m37552Da() {
        if (this.f32606s.isEmpty() && this.f32608u.isEmpty()) {
            return;
        }
        if (this.f32604q != C10883e.f36857h) {
            if (this.f32597D.equals("contrast")) {
                ArrayList<ConversationInfo> arrayList = this.f32606s;
                if (((arrayList == null || arrayList.size() <= 0) ? 0 : this.f32606s.get(0).getShowNum()) > this.f32598E) {
                    C6518a.m23606k(getActivity(), getResources().getString(C8207R.string.pcenter_contents_contrasthint, Integer.valueOf(this.f32598E), "群聊")).m23623s();
                    return;
                }
            }
            Intent intent = new Intent();
            if (getArguments() != null) {
                intent.putExtras(getArguments());
            }
            if (this.f32604q == C10883e.f36879s) {
                intent.putExtra("selectedItems", this.f32606s);
            } else {
                intent.putExtra("selectedItems", this.f32606s);
            }
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < this.f32606s.size(); i11++) {
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f32606s.get(i11).getId());
            if (eMGroupM33298n0 != null) {
                ArrayList arrayList2 = new ArrayList(eMGroupM33298n0.getAdminList());
                arrayList2.addAll(eMGroupM33298n0.getMembers());
                if (arrayList2.size() > 0) {
                    for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setUid((String) arrayList2.get(i12));
                        hashSet.add(contactPersonInfo);
                    }
                }
            }
        }
        hashSet.addAll(this.f32608u);
        m37605sa(new ArrayList<>(hashSet));
    }

    /* renamed from: Fa */
    private C26058b m37556Fa(final List<ConversationInfo> list_selected) {
        return new C9770l(list_selected);
    }

    /* renamed from: Ga */
    private void m37558Ga(String groupId) {
        this.f32612y.m38377i(groupId);
    }

    /* renamed from: Ia */
    private void m37561Ia() {
        this.f36737f.setOnItemClickListener(new C9773o());
        this.f36739h.setOnClickListener(new ViewOnClickListenerC9774p());
        this.f32603p.m38073b(new C9759a());
        this.f36736e.f36801f.setOnClickListener(new ViewOnClickListenerC9760b());
        if (this.f36742k == null) {
            this.f36741j.setOnClickListener(new ViewOnClickListenerC9761c());
        }
    }

    /* renamed from: Ka */
    private void m37565Ka() {
        if (this.f32609v) {
            int size = this.f32606s.size();
            InterfaceC0162b interfaceC0162b = this.f36742k;
            if (interfaceC0162b != null) {
                interfaceC0162b.mo913k4(size);
                return;
            }
            if (size == 0) {
                this.f36736e.f36801f.setText(getString(C8207R.string.comment_done));
                this.f36736e.f36801f.setClickable(false);
                this.f36736e.f36801f.setTextColor(getResources().getColor(C8207R.color.normal_gray));
                return;
            }
            this.f36736e.f36801f.setText(getString(C8207R.string.comment_done) + "(" + size + ")");
            this.f36736e.f36801f.setClickable(true);
            this.f36736e.f36801f.setTextColor(getResources().getColor(C8207R.color.normal_blue));
        }
    }

    /* renamed from: sa */
    private void m37605sa(ArrayList<ContactPersonInfo> list_PersonInfo) {
        m37603ra("", null, list_PersonInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m37607ta(final String groupId, final boolean dismiss) {
        this.f36738g.setVisibility(0);
        this.f32612y.m38371c(groupId, dismiss);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m37609ua(final ConversationInfo conversationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37613wa(arrayList);
    }

    /* renamed from: va */
    private void m37611va(final ConversationInfo conversationInfo, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37615xa(arrayList, content, listPic);
    }

    /* renamed from: wa */
    private void m37613wa(final List<ConversationInfo> list_selected) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C9771m(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f36745n);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C9772n(list_selected));
    }

    /* renamed from: xa */
    private void m37615xa(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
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
            c8739k2.m33504j(parcelableArrayList, arrayList, m37556Fa(list_selected));
        } else if (arrayList.size() > 0) {
            C8739k2 c8739k22 = new C8739k2(this.f36745n);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, m37556Fa(list_selected));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m37618za(final String kw2) {
        if (this.f36742k == null || !TextUtils.isEmpty(kw2)) {
            if (this.f32594A == C10883e.f36889x) {
                this.f32612y.m38375g(kw2, false);
            } else {
                this.f32612y.m38375g(kw2, this.f32604q != C10883e.f36866l0);
            }
        }
    }

    /* renamed from: Ca */
    public final void m37619Ca(ConversationInfo item, GropChatItemView gropChatItemView) {
        if (!this.f32609v && !this.f32599F) {
            if (item != null) {
                m37549Ba(item);
                EventBus.getDefault().post(new C33064b(getContext()));
                return;
            }
            return;
        }
        if (this.f32604q == C10883e.f36879s) {
            if (item != null) {
                gropChatItemView.f93253a.setChecked(!r0.isChecked());
                m37547Aa(item, gropChatItemView);
                return;
            }
            return;
        }
        for (int i11 = 0; i11 < this.f32606s.size(); i11++) {
            if (item.getId().equals(this.f32606s.get(i11).getId())) {
                if (this.f32597D.equals("contrast")) {
                    m37601qa(item);
                    return;
                }
                gropChatItemView.f93253a.setChecked(!r0.isChecked());
                m37547Aa(item, gropChatItemView);
                return;
            }
        }
        Bundle arguments = getArguments();
        arguments.putString("imGroupName", item.getId());
        C8107h.m31050e(this, MyGroupChatDetailFragment.class, arguments, 65316);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f36744m = keyword;
        this.f32603p.m38076e(keyword);
        m37618za(keyword);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f36742k = listener;
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = this.f36745n.getIntent();
        intent.putExtras(getArguments());
        this.f36745n.setResult(0, intent);
        this.f36745n.finish();
        return true;
    }

    /* renamed from: Ea */
    private void m37554Ea(final ConversationInfo conversationInfo) {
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
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9768j(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9769k(customerDialog, conversationInfo));
            customerDialog.show();
            return;
        }
        Intent intent = new Intent(this.f36745n, (Class<?>) ShareToChatActivity.class);
        intent.putExtra("title", getString(C8207R.string.comment_send_to) + title);
        intent.putExtra("conversationInfo", conversationInfo);
        intent.putParcelableArrayListExtra("attachment", parcelableArrayList);
        intent.putParcelableArrayListExtra("pictureList", parcelableArrayList2);
        intent.putParcelableArrayListExtra("textContent", parcelableArrayList3);
        startActivityForResult(intent, 8);
    }

    /* renamed from: Ja */
    private void m37563Ja() {
        C6335d.m22919d().m23008u().mo22909i(f32589I, "subscribeUi..");
        this.f32612y.m38373e().observe(this, new C9762d());
        this.f32612y.m38374f().observe(this, new C9763e());
    }

    /* renamed from: qa */
    private void m37601qa(ConversationInfo conversationInfo) {
        Bundle arguments = getArguments();
        arguments.putString("imGroupName", conversationInfo.getId());
        arguments.putString("topTitle", conversationInfo.getTitle());
        arguments.putParcelable("conversationInfo", conversationInfo);
        arguments.putBoolean("choiceModel", this.f32599F);
        C8107h.m31050e(this, MyGroupChatDetailFragment.class, arguments, 65316);
    }

    /* renamed from: ra */
    private void m37603ra(String msg, List<AlbumItem> listPic, ArrayList<ContactPersonInfo> list_PersonInfo) {
        if (list_PersonInfo.isEmpty()) {
            C6518a.m23606k(getActivity(), "请选择联系人").m23623s();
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
        if (this.f32604q == C10883e.f36861j) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (listPic != null && !listPic.isEmpty()) {
                Iterator<AlbumItem> it = listPic.iterator();
                while (it.hasNext()) {
                    ChatMessageBody chatMessageBodyM51817G = C13449m.m51817G(it.next());
                    if (chatMessageBodyM51817G != null) {
                        arrayList.add(chatMessageBodyM51817G);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                arguments.putParcelableArrayList("chatMessageBodyList", arrayList);
            }
        }
        intent.putExtras(arguments);
        startActivityForResult(intent, 5);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: d6 */
    public void mo35770d6(final ConversationInfo conversationInfo) {
        String str;
        if (conversationInfo.isMyGroup()) {
            str = "您确定要解散该群聊？";
        } else {
            str = "您确定要退出该群聊？";
        }
        new CustomerDialog(this.f36745n).m24858C(str).m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9767i()).m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9766h(conversationInfo)).show();
    }

    @Subscribe
    public void loadChatGropData(C0135b isExit) {
        int iM660b = isExit.m660b();
        String strM659a = isExit.m659a();
        if (iM660b == 1 && !TextUtils.isEmpty(strM659a)) {
            m37558Ga(strM659a);
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m37563Ja();
        if (!TextUtils.isEmpty(this.f32613z)) {
            this.f36736e.f36798c.setText(this.f32613z);
        } else {
            this.f36736e.f36798c.setText(this.f36745n.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat));
        }
        if (this.f32609v) {
            if (this.f32610w) {
                this.f36736e.f36801f.setVisibility(8);
            } else {
                this.f36736e.f36801f.setVisibility(0);
            }
            m37565Ka();
        }
        if (this.f36742k == null) {
            m41443j9();
            m37618za(null);
        } else {
            this.f36736e.setVisibility(8);
        }
        if (this.f32594A == C10883e.f36889x) {
            this.f36737f.m107217F(SwipeListView.f100639C0);
        } else {
            int i11 = this.f32604q;
            if (i11 != C10883e.f36861j && i11 != C10883e.f36879s && i11 != C10883e.f36866l0 && !this.f32609v) {
                this.f36737f.m107217F(SwipeListView.f100641V0);
            }
        }
        this.f36737f.setAdapter((BaseAdapter) this.f32603p);
        m37561Ia();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        EventBus.getDefault().register(this);
        this.f32602o = new ArrayList();
        this.f32612y = (MyChatGroupsViewModel) new ViewModelProvider(this).get(MyChatGroupsViewModel.class);
        Bundle arguments = getArguments();
        boolean z11 = true;
        if (arguments != null) {
            this.f32604q = arguments.getInt(C10883e.f36843a);
            this.f32594A = arguments.getInt(C10883e.f36847c, 0);
            this.f32613z = arguments.getString("title", "");
            this.f32609v = arguments.getBoolean("choiceModel", false);
            this.f32599F = arguments.getBoolean("choosePersonisShow", false);
            this.f32610w = arguments.getBoolean("onlyChoicePerson", false);
            ArrayList<ConversationInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedItems");
            this.f32608u = arguments.getParcelableArrayList("selectedPersonItems");
            ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("selectedCompleteList");
            boolean z12 = arguments.getBoolean("isClientChoose", false);
            if (parcelableArrayList == null) {
                ArrayList<ConversationInfo> arrayList = new ArrayList<>();
                this.f32606s = arrayList;
                arguments.putParcelableArrayList("selectedItems", arrayList);
            } else {
                if (z12) {
                    this.f32606s = parcelableArrayList;
                }
                if (!z12) {
                    this.f32607t.addAll(parcelableArrayList);
                }
            }
            if (z12 && !C33960f.m137131g(parcelableArrayList2)) {
                this.f32607t.addAll(parcelableArrayList2);
            }
            if (this.f32608u == null) {
                ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
                this.f32608u = arrayList2;
                arguments.putParcelableArrayList("selectedPersonItems", arrayList2);
            }
            int i11 = arguments.getInt("maxcount");
            if (i11 > 0) {
                this.f32611x = i11;
            }
            if (this.f32611x == 1) {
                this.f32609v = false;
            }
            this.f32595B = arguments.getInt("selectmaxCount", -1);
            this.f32596C = arguments.getString("selectmaxCountTips", "");
            this.f32597D = arguments.getString("contrastFrom", "");
            this.f32598E = arguments.getInt("maxPerson", 0);
        }
        C9962s3 c9962s3 = new C9962s3(activity, this.f32602o);
        this.f32603p = c9962s3;
        if (!this.f32609v || this.f32610w) {
            z11 = false;
        }
        c9962s3.m38077f(z11);
        this.f32603p.m38078g(this.f32606s);
        this.f32603p.m38075d(this);
        this.f32603p.m38074c(this.f32604q);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C8768q1.m33733O0(getActivity()).m33832O();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m37552Da();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A2 */
    public void mo35765A2(ConversationFolder folder) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A5 */
    public void mo35766A5(ConversationInfo conversationInfo) {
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
    /* renamed from: m2 */
    public void mo35771m2(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: t3 */
    public void mo35773t3(ConversationInfo conversationInfo) {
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
