package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.C8692b2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ConversationAdapter;
import com.chaoxing.mobile.chat.widget.LoadSortListView;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.widget.NoticeBatchEditingHeader;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.mobeta.android.dslv.DragSortListView;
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
import p514df.C32582w;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationListEditFragment extends BaseFragment implements ConversationAdapter.InterfaceC9209c, DragSortListView.InterfaceC29071j {

    /* renamed from: A */
    public static final int f31126A = 1;

    /* renamed from: B */
    public static final int f31127B = 9;

    /* renamed from: z */
    public static final String f31128z = "ConversationListEditFragment";

    /* renamed from: e */
    public TitleBarView f31129e;

    /* renamed from: f */
    public LoadSortListView f31130f;

    /* renamed from: g */
    public C9966t1 f31131g;

    /* renamed from: h */
    public List<ConversationInfo> f31132h;

    /* renamed from: i */
    public ArrayList<ConversationInfo> f31133i;

    /* renamed from: j */
    public C8768q1 f31134j;

    /* renamed from: l */
    public View f31136l;

    /* renamed from: o */
    public Handler f31139o;

    /* renamed from: p */
    public FragmentActivity f31140p;

    /* renamed from: q */
    public TextView f31141q;

    /* renamed from: r */
    public TextView f31142r;

    /* renamed from: t */
    public ConversationFolderManager f31144t;

    /* renamed from: u */
    public View f31145u;

    /* renamed from: w */
    public NoticeBatchEditingHeader f31147w;

    /* renamed from: x */
    public ConversationInfo f31148x;

    /* renamed from: k */
    public ExecutorService f31135k = Executors.newSingleThreadExecutor();

    /* renamed from: m */
    public boolean f31137m = true;

    /* renamed from: n */
    public boolean f31138n = false;

    /* renamed from: s */
    public boolean f31143s = false;

    /* renamed from: v */
    public int f31146v = 0;

    /* renamed from: y */
    public boolean f31149y = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$a */
    public class RunnableC9271a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ StringBuilder val$stbFolders;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$a$a */
        public class a extends C26058b {
            public a() {
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                if (C26119y.m106919e0(ConversationListEditFragment.this.f31140p)) {
                    return;
                }
                ConversationListEditFragment.this.f31145u.setVisibility(8);
                if (obj == null) {
                    return;
                }
                TData tData = (TData) obj;
                if (tData.getResult() == 1) {
                    ConversationListEditFragment.this.f31133i.clear();
                    ConversationListEditFragment.this.mo35993N9();
                    ConversationListEditFragment.this.m35999T9();
                } else {
                    String errorMsg = tData.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = ConversationListEditFragment.this.getString(C8207R.string.message_unknown_error);
                    }
                    C6518a.m23606k(ConversationListEditFragment.this.f31140p, errorMsg).m23623s();
                }
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPreExecute() {
                ConversationListEditFragment.this.f31145u.setVisibility(0);
            }
        }

        public RunnableC9271a(final StringBuilder val$stbFolders) {
            this.val$stbFolders = val$stbFolders;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ConversationListEditFragment.this.f31144t.m32786v(this.val$stbFolders.toString(), new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$b */
    public class C9272b implements InterfaceC40499d<List<ConversationInfo>> {
        public C9272b() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ConversationInfo> conversationInfos) {
            ConversationListEditFragment.this.f31138n = false;
            if (C26119y.m106919e0(ConversationListEditFragment.this.getActivity())) {
                return;
            }
            ConversationListEditFragment.this.f31132h.clear();
            ConversationListEditFragment.this.f31132h.addAll(conversationInfos);
            if (ConversationListEditFragment.this.f31132h.size() > 0) {
                ConversationListEditFragment.this.f31129e.f36797b.setVisibility(0);
            } else {
                ConversationListEditFragment.this.f31143s = false;
                ConversationListEditFragment.this.f31129e.f36797b.setVisibility(8);
            }
            ConversationListEditFragment.this.f31130f.m38809g(ConversationListEditFragment.this.f31131g);
            ConversationListEditFragment.this.m36001x9();
            ConversationListEditFragment conversationListEditFragment = ConversationListEditFragment.this;
            if (conversationListEditFragment.f31146v == 0) {
                conversationListEditFragment.m35996Q9(true);
                ConversationListEditFragment.this.f31147w.m77523a();
            } else {
                conversationListEditFragment.f31147w.m77525c();
            }
            ConversationListEditFragment.this.m35991H9();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationListEditFragment.this.f31138n = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$c */
    public class C9273c implements InterfaceC40498c<List<ConversationInfo>> {
        public C9273c() {
        }

        /* renamed from: a */
        public List<ConversationInfo> m36004a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
            ConversationListEditFragment.this.m35994O9(listSynchronizedList, null);
            int i11 = 0;
            while (true) {
                if (i11 >= listSynchronizedList.size()) {
                    break;
                }
                if (listSynchronizedList.get(i11).getType() == 3) {
                    listSynchronizedList.remove(i11);
                    break;
                }
                i11++;
            }
            ConversationListEditFragment.this.f31134j.m33808G2(listSynchronizedList, null);
            ConversationListEditFragment.this.f31134j.m33915y2(listSynchronizedList);
            int i12 = 0;
            for (int i13 = 0; i13 < listSynchronizedList.size(); i13++) {
                if (listSynchronizedList.get(i13).getTop() >= 0) {
                    i12++;
                }
            }
            ConversationListEditFragment.this.f31146v = i12;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listSynchronizedList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ConversationInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ConversationInfo> listM36004a = m36004a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM36004a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$d */
    public class ViewTreeObserverOnGlobalLayoutListenerC9274d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final /* synthetic */ int f31153a;

        public ViewTreeObserverOnGlobalLayoutListenerC9274d(final int val$finalTargetPosition) {
            this.f31153a = val$finalTargetPosition;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ConversationListEditFragment.this.f31130f.getListView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            ConversationListEditFragment.this.m35990G9(this.f31153a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$e */
    public class HandlerC9275e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC9275e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                ConversationListEditFragment.this.mo35993N9();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$f */
    public class C9276f implements AdapterView.OnItemClickListener {
        public C9276f() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ConversationInfo conversationInfo = (ConversationInfo) parent.getItemAtPosition(position);
            if (conversationInfo != null) {
                ConversationListEditFragment.this.m35985y9(conversationInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$g */
    public class ViewOnClickListenerC9277g implements View.OnClickListener {
        public ViewOnClickListenerC9277g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListEditFragment conversationListEditFragment = ConversationListEditFragment.this;
            if (conversationListEditFragment.f31133i == null) {
                conversationListEditFragment.f31133i = new ArrayList<>();
            }
            ConversationListEditFragment.this.f31143s = !r2.f31143s;
            ConversationListEditFragment.this.f31133i.clear();
            if (ConversationListEditFragment.this.f31143s) {
                ConversationListEditFragment conversationListEditFragment2 = ConversationListEditFragment.this;
                conversationListEditFragment2.f31133i.addAll(conversationListEditFragment2.f31132h);
            }
            ConversationListEditFragment.this.m35999T9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$h */
    public class ViewOnClickListenerC9278h implements View.OnClickListener {
        public ViewOnClickListenerC9278h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!CommonUtils.isFastClick(v11.hashCode() + "", 500L)) {
                ConversationListEditFragment.this.m35971L9();
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$i */
    public class ViewOnClickListenerC9279i implements View.OnClickListener {
        public ViewOnClickListenerC9279i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListEditFragment.this.mo35989F9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$j */
    public class ViewOnClickListenerC9280j implements View.OnClickListener {
        public ViewOnClickListenerC9280j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ConversationListEditFragment.this.m35970K9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$k */
    public class DialogInterfaceOnClickListenerC9281k implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9281k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ConversationListEditFragment conversationListEditFragment = ConversationListEditFragment.this;
            conversationListEditFragment.m36002z9(conversationListEditFragment.f31133i);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$l */
    public class C9282l implements InterfaceC40499d<Boolean> {
        public C9282l() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ConversationListEditFragment.this.f31145u.setVisibility(8);
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            if (aBoolean.booleanValue()) {
                ConversationListEditFragment.this.f31145u.setVisibility(8);
                if (ConversationListEditFragment.this.getActivity() != null) {
                    ConversationListEditFragment.this.getActivity().finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListEditFragment$m */
    public class C9283m implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ List f31162a;

        public C9283m(final List val$listConversationInfo) {
            this.f31162a = val$listConversationInfo;
        }

        /* renamed from: a */
        public Boolean m36006a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(ConversationListEditFragment.this.m35986A9(this.f31162a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM36006a = m36006a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM36006a;
        }
    }

    /* renamed from: A9 */
    public boolean m35986A9(List<ConversationInfo> listConversationInfo) {
        if (listConversationInfo == null) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        while (i11 < listConversationInfo.size()) {
            ConversationInfo conversationInfo = listConversationInfo.get(i11);
            if (conversationInfo.getType() == 1 || conversationInfo.getType() == 2 || conversationInfo.getType() == 11) {
                C6335d.m22919d().m23008u().mo22909i(f31128z, "deleteConversation delConversationsInThread");
                C8717g0.m33263a0(getContext(), conversationInfo.getId());
                listConversationInfo.remove(i11);
                i11--;
            } else if (conversationInfo.getType() == 21) {
                sb2.append(conversationInfo.getId());
                sb2.append(",");
            }
            i11++;
        }
        if (sb2.length() <= 0) {
            return true;
        }
        this.f31139o.post(new RunnableC9271a(sb2));
        return false;
    }

    /* renamed from: B9 */
    private void m35966B9(View view) {
        this.f31129e = (TitleBarView) view.findViewById(C8207R.id.v_title_bar);
        this.f31130f = (LoadSortListView) view.findViewById(C8207R.id.v_load_list);
        this.f31141q = (TextView) view.findViewById(C8207R.id.tvDelete);
        this.f31142r = (TextView) view.findViewById(C8207R.id.tvMove);
        this.f31136l = view.findViewById(C8207R.id.viewDivider);
        this.f31145u = view.findViewById(C8207R.id.viewLoading);
    }

    /* renamed from: I9 */
    private void m35968I9(ConversationInfo selConversationInfo) {
        if (this.f31133i == null) {
            this.f31133i = new ArrayList<>();
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f31133i.size()) {
                this.f31133i.add(selConversationInfo);
                break;
            } else {
                if (this.f31133i.get(i11).getId().equals(selConversationInfo.getId())) {
                    this.f31133i.remove(i11);
                    break;
                }
                i11++;
            }
        }
        m35999T9();
    }

    /* renamed from: J9 */
    private void m35969J9() {
        this.f31130f.getListView().setOnItemClickListener(new C9276f());
        this.f31129e.f36797b.setOnClickListener(new ViewOnClickListenerC9277g());
        this.f31129e.f36802g.setOnClickListener(new ViewOnClickListenerC9278h());
        this.f31142r.setOnClickListener(new ViewOnClickListenerC9279i());
        this.f31141q.setOnClickListener(new ViewOnClickListenerC9280j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m35970K9() {
        new CustomerDialog(this.f31140p).m24858C(getString(C8207R.string.topiclist_resourcelist_delete_resource)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC9281k()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m35971L9() {
        ArrayList arrayList = new ArrayList();
        for (ConversationInfo conversationInfo : this.f31132h) {
            if (conversationInfo.getTop() >= 0) {
                arrayList.add(conversationInfo);
            }
        }
        C8692b2.m32942s(getContext()).m32945B(arrayList);
        C6518a.m23605j(getContext(), C8207R.string.save_success).m23623s();
        m35996Q9(true);
    }

    /* renamed from: C9 */
    public final boolean m35987C9(ConversationInfo info1, ConversationInfo info2) {
        if (info1 == null || info2 == null) {
            return false;
        }
        return TextUtils.equals(info1.getId(), info2.getId());
    }

    /* renamed from: F9 */
    public void mo35989F9() {
        Intent intent = new Intent(this.f31140p, (Class<?>) MoveConversationFolderActivity.class);
        intent.putParcelableArrayListExtra("listConversation", this.f31133i);
        intent.putExtra("curFolderId", "0");
        startActivityForResult(intent, 9);
    }

    /* renamed from: G9 */
    public final void m35990G9(int targetPosition) {
        try {
            this.f31130f.getListView().smoothScrollToPosition(targetPosition + this.f31130f.getListView().getHeaderViewsCount());
            m35968I9(this.f31148x);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f31128z, "performScroll: 滚动异常", e11);
        }
    }

    /* renamed from: H9 */
    public final void m35991H9() {
        List<ConversationInfo> list;
        if (this.f31149y || this.f31148x == null || (list = this.f31132h) == null || list.isEmpty()) {
            return;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= this.f31132h.size()) {
                i11 = -1;
                break;
            } else if (m35987C9(this.f31148x, this.f31132h.get(i11))) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            this.f31149y = true;
            this.f31130f.getListView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC9274d(i11));
        }
    }

    /* renamed from: M9 */
    public final void m35992M9(boolean disable) {
        if (disable) {
            this.f31141q.setBackgroundColor(Color.parseColor("#f5f6f8"));
            this.f31141q.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f31141q.setClickable(false);
        } else {
            this.f31141q.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            this.f31141q.setTextColor(-1);
            this.f31141q.setClickable(true);
        }
    }

    /* renamed from: N9 */
    public void mo35993N9() {
        if (this.f31138n) {
            this.f31139o.removeMessages(1);
            this.f31139o.sendEmptyMessageDelayed(1, 500L);
        } else if (this.f31135k.isShutdown() || this.f31135k.isTerminated()) {
            C6335d.m22919d().m23008u().mo22909i(f31128z, "updateMessage isShutdown");
        } else {
            this.f31138n = true;
            C40496a.m164887c().m31224b(new C9273c(), this.f31135k).mo31205b(new C9272b());
        }
    }

    /* renamed from: O9 */
    public final void m35994O9(List<ConversationInfo> list_conversation_temp, String kw2) {
        List<ConversationInfo> listM33869c1 = this.f31134j.m33869c1();
        if (listM33869c1.isEmpty()) {
            return;
        }
        this.f31144t.m32747H(listM33869c1, true);
        Iterator<ConversationInfo> it = listM33869c1.iterator();
        while (it.hasNext()) {
            m36000w9(list_conversation_temp, it.next(), kw2);
        }
    }

    /* renamed from: P9 */
    public final void m35995P9(boolean disable) {
        if (disable) {
            this.f31142r.setBackgroundColor(Color.parseColor("#f5f6f8"));
            this.f31142r.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f31142r.setClickable(false);
        } else {
            this.f31142r.setBackgroundColor(getResources().getColor(C8207R.color.color_3e9cfa));
            this.f31142r.setTextColor(-1);
            this.f31142r.setClickable(true);
        }
    }

    /* renamed from: Q9 */
    public void m35996Q9(boolean disable) {
        this.f31129e.f36802g.setVisibility(disable ? 8 : 0);
    }

    /* renamed from: R9 */
    public final void m35997R9() {
        if (this.f31143s) {
            this.f31129e.f36797b.setText(getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f31129e.f36797b.setText(getString(C25727R.string.public_select_all));
        }
    }

    /* renamed from: S9 */
    public void m35998S9() {
        if (this.f31133i.isEmpty()) {
            m35995P9(true);
            m35992M9(true);
            this.f31136l.setVisibility(0);
            this.f31136l.setBackgroundColor(Color.parseColor(WheelView.f45512z));
            return;
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (int i11 = 0; i11 < this.f31133i.size(); i11++) {
            ConversationInfo conversationInfo = this.f31133i.get(i11);
            if (conversationInfo.getType() == 21) {
                z11 = true;
            } else if (conversationInfo.getType() == 1 || conversationInfo.getType() == 11 || conversationInfo.getType() == 2) {
                z12 = true;
            } else {
                z13 = true;
            }
            if (z11 && z12 && z13) {
                break;
            }
        }
        this.f31136l.setVisibility(8);
        if (z11) {
            m35995P9(true);
        } else if (z12 || z13) {
            m35995P9(false);
        }
        if ((z11 || z12) && !z13) {
            m35992M9(false);
        } else {
            m35992M9(true);
        }
    }

    /* renamed from: T9 */
    public void m35999T9() {
        this.f31130f.m38809g(this.f31131g);
        m35998S9();
        m36001x9();
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        int i11 = this.f31146v;
        if (to2 >= i11) {
            to2 = i11 - 1;
        }
        this.f31132h.add(to2, this.f31132h.remove(from));
        this.f31131g.notifyDataSetChanged();
        m35996Q9(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f31139o.removeMessages(1);
        this.f31135k.shutdownNow();
        super.onDestroy();
    }

    @Subscribe
    public void onLoadPersonFinished(C32582w event) {
        this.f31139o.removeMessages(1);
        this.f31139o.sendEmptyMessage(1);
    }

    /* renamed from: w9 */
    public final void m36000w9(List<ConversationInfo> list, ConversationInfo conversationInfo, String kw2) {
        if (conversationInfo != null && m35988D9(conversationInfo, kw2)) {
            list.add(conversationInfo);
        }
    }

    /* renamed from: x9 */
    public final void m36001x9() {
        if (this.f31132h.size() <= 0 || this.f31132h.size() != this.f31133i.size()) {
            this.f31143s = false;
        } else {
            this.f31143s = true;
        }
        m35997R9();
    }

    /* renamed from: z9 */
    public void m36002z9(List<ConversationInfo> listConversationInfo) {
        this.f31145u.setVisibility(0);
        C40496a.m164887c().m31224b(new C9283m(listConversationInfo), this.f31135k).mo31205b(new C9282l());
    }

    /* renamed from: E9 */
    private void m35967E9() {
        mo35993N9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y9 */
    public void m35985y9(ConversationInfo item) {
        m35968I9(item);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: A5 */
    public void mo35766A5(ConversationInfo conversationInfo) {
        m35968I9(conversationInfo);
    }

    /* renamed from: D9 */
    public final boolean m35988D9(ConversationInfo conversationInfo, String kw2) {
        if (!TextUtils.isEmpty(kw2)) {
            if (conversationInfo.getTitle() == null || !conversationInfo.getTitle().contains(kw2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31147w = new NoticeBatchEditingHeader(getContext());
        this.f31130f.getListView().addHeaderView(this.f31147w);
        this.f31147w.m77523a();
        this.f31130f.m38806d(false, null);
        this.f31129e.f36798c.setText(getString(C8207R.string.common_batch_edit));
        this.f31131g.m38091s(this.f31137m);
        this.f31129e.f36796a.setVisibility(0);
        this.f31129e.f36797b.setVisibility(0);
        this.f31129e.f36797b.setText(getString(C25727R.string.public_select_all));
        this.f31129e.f36797b.setTextColor(-16737793);
        this.f31130f.getListView().setAdapter((ListAdapter) this.f31131g);
        m35969J9();
        this.f31129e.f36802g.setText(C8207R.string.ok_button);
        this.f31131g.m35758k(this);
        m35998S9();
        this.f31130f.getListView().setDropListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 9 && resultCode == -1 && getActivity() != null) {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f31140p = getActivity();
        this.f31132h = new ArrayList();
        this.f31133i = new ArrayList<>();
        this.f31131g = new C9966t1(this.f31140p, this.f31132h);
        this.f31134j = C8768q1.m33733O0(this.f31140p);
        this.f31144t = ConversationFolderManager.m32731F(this.f31140p);
        this.f31131g.m38092t(this.f31133i);
        this.f31139o = new HandlerC9275e();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intent intent;
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_conversation_list_edit, (ViewGroup) null);
        m35966B9(viewInflate);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f31148x = (ConversationInfo) arguments.getParcelable("selected_conversation_info");
        }
        if (this.f31148x == null && getActivity() != null && (intent = getActivity().getIntent()) != null) {
            this.f31148x = (ConversationInfo) intent.getParcelableExtra("selected_conversation_info");
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        mo35993N9();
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
