package com.chaoxing.mobile.chat.p217ui;

import af.C0135b;
import af.C0139f;
import am.InterfaceC0162b;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.fragment.app.FragmentActivity;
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
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ShareToChatActivity;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.widget.GropChatItemView;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33665n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p1063wv.C41240a;
import p509d9.InterfaceC32467c;
import p514df.C32573r0;
import p514df.C32584x;
import p578fh.C33064b;
import p740le.C37442g;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MyChatGroupsFragment extends DefaultListFragment implements InterfaceC32467c, ConversationAdapter.InterfaceC9209c {

    /* renamed from: G */
    public static final int f32536G = 1;

    /* renamed from: H */
    public static final int f32537H = 5;

    /* renamed from: I */
    public static final int f32538I = 8;

    /* renamed from: J */
    public static final int f32539J = 1;

    /* renamed from: K */
    public static boolean f32540K = true;

    /* renamed from: L */
    public static final int f32541L = 65316;

    /* renamed from: F */
    public int f32547F;

    /* renamed from: o */
    public List<C0139f> f32548o;

    /* renamed from: p */
    public List<ConversationInfo> f32549p;

    /* renamed from: q */
    public C8768q1 f32550q;

    /* renamed from: r */
    public C9962s3 f32551r;

    /* renamed from: t */
    public String f32553t;

    /* renamed from: u */
    public int f32554u;

    /* renamed from: v */
    public Handler f32555v;

    /* renamed from: x */
    public ConversationInfo f32557x;

    /* renamed from: s */
    public ExecutorService f32552s = Executors.newSingleThreadExecutor();

    /* renamed from: w */
    public boolean f32556w = false;

    /* renamed from: y */
    public ArrayList<ConversationInfo> f32558y = new ArrayList<>();

    /* renamed from: z */
    public ArrayList<ContactPersonInfo> f32559z = new ArrayList<>();

    /* renamed from: A */
    public boolean f32542A = false;

    /* renamed from: B */
    public boolean f32543B = false;

    /* renamed from: C */
    public int f32544C = 30;

    /* renamed from: D */
    public long f32545D = 0;

    /* renamed from: E */
    public String f32546E = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$a */
    public class C9740a implements InterfaceC40498c<List<ConversationInfo>> {
        public C9740a() {
        }

        /* renamed from: a */
        public List<ConversationInfo> m37538a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (MyChatGroupsFragment.this.f32548o == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            List<ConversationInfo> listM33872e0 = MyChatGroupsFragment.this.f32550q.m33872e0(new ArrayList(MyChatGroupsFragment.this.f32548o));
            if (listM33872e0 == null) {
                listM33872e0 = new ArrayList<>();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33872e0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM37538a = m37538a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM37538a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$b */
    public class C9741b implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f32561a;

        public C9741b(final String val$groupId) {
            this.f32561a = val$groupId;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "操作失败！").m23623s();
            } else {
                MyChatGroupsFragment.this.m37487Xa(this.f32561a);
                MyChatGroupsFragment.this.m37489Ya();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
            C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$c */
    public class C9742c implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f32563a;

        /* renamed from: b */
        public final /* synthetic */ String f32564b;

        public C9742c(final boolean val$dismiss, final String val$groupId) {
            this.f32563a = val$dismiss;
            this.f32564b = val$groupId;
        }

        /* renamed from: a */
        public Boolean m37540a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f32563a) {
                    EMClient.getInstance().groupManager().destroyGroup(this.f32564b);
                } else {
                    EMClient.getInstance().groupManager().leaveGroup(this.f32564b);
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
            Boolean boolM37540a = m37540a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37540a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$d */
    public class DialogInterfaceOnClickListenerC9743d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ConversationInfo f32566a;

        public DialogInterfaceOnClickListenerC9743d(final ConversationInfo val$conversationInfo) {
            this.f32566a = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MyChatGroupsFragment.this.m37467La(this.f32566a.getId(), this.f32566a.isMyGroup());
            MyChatGroupsFragment.this.f36737f.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$e */
    public class DialogInterfaceOnClickListenerC9744e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9744e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            MyChatGroupsFragment.this.f36737f.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$f */
    public class DialogInterfaceOnClickListenerC9745f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32569a;

        public DialogInterfaceOnClickListenerC9745f(final CustomerDialog val$cd) {
            this.f32569a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32569a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$g */
    public class DialogInterfaceOnClickListenerC9746g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32571a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f32572b;

        public DialogInterfaceOnClickListenerC9746g(final CustomerDialog val$cd, final ConversationInfo val$conversationInfo) {
            this.f32571a = val$cd;
            this.f32572b = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32571a.dismiss();
            MyChatGroupsFragment.this.m37469Ma(this.f32572b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$h */
    public class C9747h extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32574a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32574a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "该群聊已禁言").m23623s();
            } else if (obj.equals(7)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "不能跟自己聊天").m23623s();
            }
            MyChatGroupsFragment.this.f36745n.setResult(-1);
            MyChatGroupsFragment.this.f36745n.finish();
        }

        public C9747h(final List val$list_selected) {
            this.f32574a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$i */
    public class C9748i extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32576a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32576a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyChatGroupsFragment.this.f36745n.setResult(-1);
            MyChatGroupsFragment.this.f36745n.finish();
        }

        public C9748i(final List val$list_selected) {
            this.f32576a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$j */
    public class C9749j extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ List f32578a;

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj.equals(1)) {
                C15932u c15932u = new C15932u();
                Iterator it = this.f32578a.iterator();
                while (it.hasNext()) {
                    c15932u.m61537e(MyChatGroupsFragment.this.f36745n, (ConversationInfo) it.next());
                }
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_successful)).m23623s();
            } else if (obj.equals(2)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, MyChatGroupsFragment.this.f36745n.getString(C8207R.string.forward_failed)).m23623s();
            } else if (obj.equals(6)) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "该群聊已禁言").m23623s();
            }
            MyChatGroupsFragment.this.f36745n.setResult(-1);
            MyChatGroupsFragment.this.f36745n.finish();
        }

        public C9749j(final List val$list_selected) {
            this.f32578a = val$list_selected;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$k */
    public class HandlerC9750k extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9750k() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                MyChatGroupsFragment.this.m37489Ya();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$l */
    public class ViewOnClickListenerC9751l implements View.OnClickListener {
        public ViewOnClickListenerC9751l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyChatGroupsFragment.this.f36739h.setVisibility(8);
            MyChatGroupsFragment myChatGroupsFragment = MyChatGroupsFragment.this;
            myChatGroupsFragment.m37477Qa(myChatGroupsFragment.f32553t);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$m */
    public class ViewOnClickListenerC9752m implements View.OnClickListener {
        public ViewOnClickListenerC9752m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyChatGroupsFragment.this.f36745n, (Class<?>) MyChatGroupSearchActivity.class);
            Bundle arguments = MyChatGroupsFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            intent.putExtras(arguments);
            MyChatGroupsFragment.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$n */
    public class C9753n implements AdapterView.OnItemClickListener {
        public C9753n() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ConversationInfo conversationInfo = (ConversationInfo) parent.getItemAtPosition(position);
            if (MyChatGroupsFragment.this.f32542A) {
                if (MyChatGroupsFragment.this.f32554u == C10883e.f36879s) {
                    if (conversationInfo != null) {
                        GropChatItemView gropChatItemView = (GropChatItemView) view;
                        gropChatItemView.f93253a.setChecked(!r3.isChecked());
                        MyChatGroupsFragment.this.m37534Ra(conversationInfo, gropChatItemView);
                    }
                } else {
                    for (int i11 = 0; i11 < MyChatGroupsFragment.this.f32558y.size(); i11++) {
                        if (conversationInfo.getId().equals(((ConversationInfo) MyChatGroupsFragment.this.f32558y.get(i11)).getId())) {
                            GropChatItemView gropChatItemView2 = (GropChatItemView) view;
                            gropChatItemView2.f93253a.setChecked(!r3.isChecked());
                            MyChatGroupsFragment.this.m37534Ra(conversationInfo, gropChatItemView2);
                            NBSActionInstrumentation.onItemClickExit();
                            return;
                        }
                    }
                    Intent intent = new Intent(MyChatGroupsFragment.this.f36745n, (Class<?>) MyGroupChatDetailFragment.class);
                    Bundle arguments = MyChatGroupsFragment.this.getArguments();
                    arguments.putString("imGroupName", conversationInfo.getId());
                    intent.putExtras(arguments);
                    C37442g.m153806d(MyChatGroupsFragment.this, intent, 65316);
                }
            } else if (conversationInfo != null) {
                MyChatGroupsFragment.this.m37535Sa(conversationInfo);
                EventBus.getDefault().post(new C33064b(MyChatGroupsFragment.this.getContext()));
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$o */
    public class C9754o implements C9962s3.c {
        @Override // com.chaoxing.mobile.chat.p217ui.C9962s3.c
        /* renamed from: a */
        public boolean mo37541a(ConversationInfo item) {
            return false;
        }

        public C9754o() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9962s3.c
        /* renamed from: b */
        public void mo37542b(ConversationInfo conversationInfo, GropChatItemView itemView) {
            MyChatGroupsFragment.this.m37534Ra(conversationInfo, itemView);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$p */
    public class ViewOnClickListenerC9755p implements View.OnClickListener {
        public ViewOnClickListenerC9755p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            MyChatGroupsFragment.this.m37481Ta();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$q */
    public class C9756q implements InterfaceC40499d<Boolean> {
        public C9756q() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean value) {
            if (C26119y.m106919e0(MyChatGroupsFragment.this.getActivity())) {
                return;
            }
            if (value.booleanValue()) {
                MyChatGroupsFragment.this.m37489Ya();
                return;
            }
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
            if (MyChatGroupsFragment.this.f32548o == null || MyChatGroupsFragment.this.f32548o.isEmpty()) {
                C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "获取群聊失败").m23623s();
            }
            MyChatGroupsFragment.this.f36739h.setVisibility(0);
            C8717g0.m33312u0(MyChatGroupsFragment.this.f36745n.getApplicationContext()).m33363q1();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
            C6518a.m23606k(MyChatGroupsFragment.this.f36745n, "获取群聊失败").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$r */
    public class C9757r implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f32586a;

        public C9757r(final String val$kw) {
            this.f32586a = val$kw;
        }

        /* renamed from: a */
        public Boolean m37544a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (TextUtils.isEmpty(this.f32586a)) {
                MyChatGroupsFragment.this.f32548o = C8724h2.m33450d().m33451b();
            } else {
                List<C0139f> listM33451b = C8724h2.m33450d().m33451b();
                MyChatGroupsFragment myChatGroupsFragment = MyChatGroupsFragment.this;
                myChatGroupsFragment.f32548o = myChatGroupsFragment.f32550q.m33902r2(listM33451b, this.f32586a);
            }
            MyChatGroupsFragment.this.m37537Wa();
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37544a = m37544a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37544a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$s */
    public class C9758s implements InterfaceC40499d<List<ConversationInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyChatGroupsFragment.this.f36737f.m107074y();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.ui.MyChatGroupsFragment$s$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                MyChatGroupsFragment.this.f36737f.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C9758s() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> list) {
            MyChatGroupsFragment myChatGroupsFragment;
            int i11;
            MyChatGroupsFragment.this.f32556w = false;
            if (C26119y.m106919e0(MyChatGroupsFragment.this.getActivity())) {
                return;
            }
            MyChatGroupsFragment.this.f32545D = System.currentTimeMillis();
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
            if (list != null) {
                MyChatGroupsFragment.this.f32549p.clear();
                MyChatGroupsFragment.this.f32549p.addAll(list);
                if (MyChatGroupsFragment.this.f32549p.isEmpty()) {
                    NoDataTipView noDataTipView = MyChatGroupsFragment.this.f36740i;
                    if (TextUtils.isEmpty(MyChatGroupsFragment.this.f32553t)) {
                        myChatGroupsFragment = MyChatGroupsFragment.this;
                        i11 = C8207R.string.has_no_data;
                    } else {
                        myChatGroupsFragment = MyChatGroupsFragment.this;
                        i11 = C25727R.string.common_no_search_result;
                    }
                    noDataTipView.setTipText(myChatGroupsFragment.getString(i11));
                    MyChatGroupsFragment.this.f36740i.setVisibility(0);
                    MyChatGroupsFragment.this.f36737f.postDelayed(new a(), 600L);
                } else {
                    MyChatGroupsFragment.this.f36740i.setVisibility(8);
                    MyChatGroupsFragment.this.f36737f.postDelayed(new b(), 600L);
                }
                MyChatGroupsFragment.this.f32551r.notifyDataSetChanged();
                if (!TextUtils.isEmpty(MyChatGroupsFragment.this.f32546E)) {
                    MyChatGroupsFragment.this.f36736e.f36798c.setText(MyChatGroupsFragment.this.f32546E);
                    return;
                }
                MyChatGroupsFragment.this.f36736e.f36798c.setText(MyChatGroupsFragment.this.f36745n.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat) + "(" + list.size() + ")");
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            MyChatGroupsFragment.this.f32556w = false;
            MyChatGroupsFragment.this.f36738g.setVisibility(8);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 1) {
            int i11 = this.f32554u;
            if ((i11 == C10883e.f36861j || i11 == C10883e.f36879s) && resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            if (!this.f32542A) {
                this.f32548o = C8724h2.m33450d().m33451b();
                m37537Wa();
                m37489Ya();
                return;
            } else {
                if (resultCode == -1) {
                    this.f36745n.setResult(resultCode, data);
                    this.f36745n.finish();
                    return;
                }
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedPersonItems");
                this.f32558y.clear();
                this.f32558y.addAll(parcelableArrayListExtra);
                this.f32559z.clear();
                this.f32559z.addAll(parcelableArrayListExtra2);
                this.f32551r.notifyDataSetChanged();
                m37491Za();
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
                m37471Na((ConversationInfo) data.getParcelableExtra("conversationInfo"), data.getParcelableArrayListExtra("content"), data.getParcelableArrayListExtra(C41240a.f149751n));
                return;
            }
            return;
        }
        if (resultCode == -1) {
            this.f36745n.setResult(resultCode, data);
            this.f36745n.finish();
            return;
        }
        if (data == null) {
            return;
        }
        ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
        ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedPersonItems");
        if (parcelableArrayListExtra3 != null) {
            this.f32558y.clear();
            this.f32558y.addAll(parcelableArrayListExtra3);
        }
        if (parcelableArrayListExtra4 != null) {
            this.f32559z.clear();
            this.f32559z.addAll(parcelableArrayListExtra4);
            this.f32559z = data.getParcelableArrayListExtra("selectedPersonItems");
        }
        m37491Za();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m37467La(final String groupId, final boolean dismiss) {
        this.f36738g.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9742c(dismiss, groupId)).mo31205b(new C9741b(groupId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ma */
    public void m37469Ma(final ConversationInfo conversationInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37473Oa(arrayList);
    }

    /* renamed from: Na */
    private void m37471Na(final ConversationInfo conversationInfo, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversationInfo);
        m37475Pa(arrayList, content, listPic);
    }

    /* renamed from: Oa */
    private void m37473Oa(final List<ConversationInfo> list_selected) {
        this.f36738g.setVisibility(0);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        ArrayList parcelableArrayList = arguments.getParcelableArrayList("chatMessageBodyList");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            C8739k2 c8739k2 = new C8739k2(this.f36745n);
            c8739k2.m33499e(list_selected);
            c8739k2.m33507m(parcelableArrayList, new C9748i(list_selected));
        }
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachmentList");
        if (parcelableArrayList2 == null || parcelableArrayList2.isEmpty()) {
            return;
        }
        C8739k2 c8739k22 = new C8739k2(this.f36745n);
        c8739k22.m33499e(list_selected);
        c8739k22.m33503i(parcelableArrayList2, new C9749j(list_selected));
    }

    /* renamed from: Pa */
    private void m37475Pa(final List<ConversationInfo> list_selected, List<SourceData.ContentInfo> content, List<AlbumItem> listPic) {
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
            c8739k2.m33504j(parcelableArrayList, arrayList, m37536Va(list_selected));
        } else if (arrayList.size() > 0) {
            C8739k2 c8739k22 = new C8739k2(this.f36745n);
            c8739k22.m33499e(list_selected);
            c8739k22.m33507m(arrayList, m37536Va(list_selected));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m37477Qa(final String kw2) {
        if (this.f36742k == null || !TextUtils.isEmpty(kw2)) {
            if (this.f32548o == null || !TextUtils.isEmpty(kw2)) {
                this.f36738g.setVisibility(0);
                C40496a.m164887c().m31224b(new C9757r(kw2), this.f32552s).mo31205b(new C9756q());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m37481Ta() {
        if (this.f32558y.isEmpty() && this.f32559z.isEmpty()) {
            return;
        }
        if (this.f32554u != C10883e.f36857h) {
            Intent intent = new Intent();
            if (getArguments() != null) {
                intent.putExtras(getArguments());
            }
            if (this.f32554u == C10883e.f36879s) {
                intent.putExtra("selectedItems", this.f32558y);
            }
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < this.f32558y.size(); i11++) {
            EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f32558y.get(i11).getId());
            if (eMGroupM33298n0 != null) {
                ArrayList arrayList = new ArrayList(eMGroupM33298n0.getAdminList());
                arrayList.addAll(eMGroupM33298n0.getMembers());
                if (arrayList.size() > 0) {
                    for (int i12 = 0; i12 < arrayList.size(); i12++) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setUid((String) arrayList.get(i12));
                        hashSet.add(contactPersonInfo);
                    }
                }
            }
        }
        hashSet.addAll(this.f32559z);
        m37533Ka(new ArrayList<>(hashSet));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m37487Xa(String groupId) {
        if (this.f32548o == null || TextUtils.isEmpty(groupId)) {
            return;
        }
        for (int i11 = 0; i11 < this.f32548o.size(); i11++) {
            if (groupId.equals(this.f32548o.get(i11).m693e())) {
                this.f32548o.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m37489Ya() {
        if (C26119y.m106919e0(this.f36745n)) {
            return;
        }
        if (this.f32556w) {
            this.f32555v.removeMessages(1);
            this.f32555v.sendEmptyMessageDelayed(1, 500L);
        } else {
            this.f32556w = true;
            C40496a.m164887c().m31224b(new C9740a(), this.f32552s).mo31205b(new C9758s());
        }
    }

    /* renamed from: Za */
    private void m37491Za() {
        if (this.f32542A) {
            int size = this.f32558y.size() + this.f32559z.size();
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

    /* renamed from: Ka */
    public final void m37533Ka(ArrayList<ContactPersonInfo> list_PersonInfo) {
        m37532Ja("", null, list_PersonInfo);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f32553t = keyword;
        m37477Qa(keyword);
    }

    /* renamed from: Sa */
    public final void m37535Sa(ConversationInfo conversationInfo) {
        int i11 = this.f32554u;
        if (i11 == C10883e.f36861j) {
            m37483Ua(conversationInfo);
            return;
        }
        if (i11 == C10883e.f36879s) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(conversationInfo);
            Intent intent = new Intent();
            intent.putExtra("selectedItems", arrayList);
            this.f36745n.setResult(-1, intent);
            this.f36745n.finish();
            return;
        }
        if (conversationInfo.getType() != 2) {
            if (this.f32544C == 1) {
                this.f32558y.clear();
                this.f32558y.add(conversationInfo);
                m37481Ta();
                return;
            }
            return;
        }
        if (this.f32547F == C10883e.f36889x) {
            m37531Ia(conversationInfo);
            return;
        }
        Intent intent2 = new Intent(this.f36745n, (Class<?>) ChattingActivity.class);
        intent2.putExtra("imGroupName", conversationInfo.getId());
        intent2.putExtra(C10883e.f36843a, C10883e.f36883u);
        startActivity(intent2);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f36742k = listener;
    }

    /* renamed from: Va */
    public final C26058b m37536Va(final List<ConversationInfo> list_selected) {
        return new C9747h(list_selected);
    }

    /* renamed from: Wa */
    public final void m37537Wa() {
        List<C0139f> list = this.f32548o;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0139f c0139f = this.f32548o.get(size);
                if (C8768q1.m33765o1(c0139f) || C8768q1.m33755k1(c0139f)) {
                    this.f32548o.remove(size);
                }
            }
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        FragmentActivity fragmentActivity = this.f36745n;
        fragmentActivity.setResult(0, fragmentActivity.getIntent());
        this.f36745n.finish();
        return true;
    }

    @Subscribe
    public void onLoadPersonFinished(C32584x event) {
        this.f32555v.removeMessages(1);
        if (System.currentTimeMillis() - this.f32545D > 500) {
            m37489Ya();
        } else {
            this.f32555v.sendEmptyMessageDelayed(1, 500L);
        }
    }

    @Subscribe(priority = 10, threadMode = ThreadMode.MAIN)
    public void updateConversation(C32573r0 updateConversationEvent) {
        this.f32555v.removeMessages(1);
        if (System.currentTimeMillis() - this.f32545D > C23470c.f86893b) {
            m37489Ya();
        } else {
            this.f32555v.sendEmptyMessageDelayed(1, C23470c.f86893b);
        }
    }

    /* renamed from: Ua */
    private void m37483Ua(final ConversationInfo conversationInfo) {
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
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9745f(customerDialog));
            customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9746g(customerDialog, conversationInfo));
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

    /* renamed from: Ia */
    public final void m37531Ia(ConversationInfo conversationInfo) {
        Bundle arguments = getArguments();
        arguments.putString("imGroupName", conversationInfo.getId());
        arguments.putString("topTitle", conversationInfo.getTitle());
        C8107h.m31050e(this, MyGroupChatDetailFragment.class, arguments, 65316);
    }

    /* renamed from: Ja */
    public final void m37532Ja(String msg, List<AlbumItem> listPic, ArrayList<ContactPersonInfo> list_PersonInfo) {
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
        if (this.f32554u == C10883e.f36861j) {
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

    /* renamed from: Ra */
    public final void m37534Ra(ConversationInfo conversationInfo, GropChatItemView itemView) {
        int i11 = 0;
        if (!itemView.m100276b()) {
            while (true) {
                if (i11 >= this.f32558y.size()) {
                    break;
                }
                if (conversationInfo.getId().equals(this.f32558y.get(i11).getId())) {
                    this.f32558y.remove(i11);
                    break;
                }
                i11++;
            }
        } else {
            if (this.f32558y.size() >= this.f32544C) {
                C6518a.m23606k(this.f36745n, "目前最多只支持" + this.f32544C + "个选项哦").m23623s();
                itemView.f93253a.setChecked(false);
                return;
            }
            this.f32558y.add(conversationInfo);
        }
        m37491Za();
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
        new CustomerDialog(this.f36745n).m24858C(str).m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9744e()).m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9743d(conversationInfo)).show();
    }

    @Subscribe
    public void loadChatGropData(C0135b isExit) {
        int iM660b = isExit.m660b();
        String strM659a = isExit.m659a();
        if (iM660b == 1 && !TextUtils.isEmpty(strM659a)) {
            m37487Xa(strM659a);
            m37489Ya();
        }
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (!TextUtils.isEmpty(this.f32546E)) {
            this.f36736e.f36798c.setText(this.f32546E);
        } else {
            this.f36736e.f36798c.setText(this.f36745n.getString(C25727R.string.pcenter_notes_group_addmember_MyGrouChat));
        }
        if (this.f32542A) {
            if (this.f32543B) {
                this.f36736e.f36801f.setVisibility(8);
            } else {
                this.f36736e.f36801f.setVisibility(0);
            }
            m37491Za();
        }
        this.f36739h.setOnClickListener(new ViewOnClickListenerC9751l());
        if (this.f36742k == null) {
            m41443j9();
            this.f36741j.setOnClickListener(new ViewOnClickListenerC9752m());
            m37477Qa(null);
        } else {
            this.f36736e.setVisibility(8);
        }
        int i11 = this.f32554u;
        if (i11 != C10883e.f36861j && i11 != C10883e.f36879s && !this.f32542A) {
            this.f36737f.m107217F(SwipeListView.f100641V0);
        }
        this.f36737f.setAdapter((BaseAdapter) this.f32551r);
        this.f36737f.setOnItemClickListener(new C9753n());
        this.f32551r.m38073b(new C9754o());
        this.f36736e.f36801f.setOnClickListener(new ViewOnClickListenerC9755p());
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        EventBus.getDefault().register(this);
        this.f32550q = C8768q1.m33733O0(this.f36745n);
        this.f32549p = new ArrayList();
        Bundle arguments = getArguments();
        boolean z11 = true;
        if (arguments != null) {
            this.f32554u = arguments.getInt(C10883e.f36843a);
            this.f32542A = arguments.getBoolean("choiceModel", false);
            this.f32543B = arguments.getBoolean("onlyChoicePerson", false);
            this.f32546E = arguments.getString("title", "");
            this.f32547F = arguments.getInt(C10883e.f36847c, 0);
            this.f32558y = arguments.getParcelableArrayList("selectedItems");
            this.f32559z = arguments.getParcelableArrayList("selectedPersonItems");
            if (this.f32558y == null) {
                ArrayList<ConversationInfo> arrayList = new ArrayList<>();
                this.f32558y = arrayList;
                arguments.putParcelableArrayList("selectedItems", arrayList);
            }
            if (this.f32559z == null) {
                ArrayList<ContactPersonInfo> arrayList2 = new ArrayList<>();
                this.f32559z = arrayList2;
                arguments.putParcelableArrayList("selectedPersonItems", arrayList2);
            }
            int i11 = arguments.getInt("maxcount");
            if (i11 > 0) {
                this.f32544C = i11;
            }
            if (this.f32544C == 1) {
                this.f32542A = false;
            }
        }
        this.f32555v = new HandlerC9750k();
        C9962s3 c9962s3 = new C9962s3(activity, this.f32549p);
        this.f32551r = c9962s3;
        if (!this.f32542A || this.f32543B) {
            z11 = false;
        }
        c9962s3.m38077f(z11);
        this.f32551r.m38078g(this.f32558y);
        this.f32551r.m38075d(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C8768q1.m33733O0(getActivity()).m33832O();
        this.f32552s.shutdownNow();
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m37481Ta();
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
