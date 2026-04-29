package com.chaoxing.mobile.messagecenter;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.messagecenter.C17164c;
import com.chaoxing.mobile.messagecenter.C17167f;
import com.chaoxing.mobile.widget.ExtListView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mm.C37784b;
import org.json.JSONArray;
import org.json.JSONObject;
import p624he.C33627c;
import tg.C40282a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MessageListFragment extends Fragment {

    /* renamed from: t */
    public static final String f61289t = "MessageListFragment";

    /* renamed from: u */
    public static final int f61290u = 65281;

    /* renamed from: v */
    public static final String f61291v = "message_center_last_refresh_time";

    /* renamed from: w */
    public static final int f61292w = 20;

    /* renamed from: d */
    public Handler f61293d;

    /* renamed from: e */
    public C17163b f61294e;

    /* renamed from: f */
    public MessageCategory f61295f;

    /* renamed from: g */
    public Activity f61296g;

    /* renamed from: h */
    public View f61297h;

    /* renamed from: i */
    public ExtListView f61298i;

    /* renamed from: j */
    public Button f61299j;

    /* renamed from: k */
    public View f61300k;

    /* renamed from: l */
    public List<MessageProfile> f61301l;

    /* renamed from: m */
    public C17166e f61302m;

    /* renamed from: o */
    public boolean f61304o;

    /* renamed from: p */
    public int f61305p;

    /* renamed from: q */
    public String f61306q;

    /* renamed from: s */
    public C17167f f61308s;

    /* renamed from: n */
    public int f61303n = 1;

    /* renamed from: r */
    public String f61307r = C37784b.m155439e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$a */
    public class C17154a implements C17167f.b {
        public C17154a() {
        }

        @Override // com.chaoxing.mobile.messagecenter.C17167f.b
        /* renamed from: a */
        public void mo66541a() {
            MessageListFragment.this.m66509N9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$b */
    public class ViewOnClickListenerC17155b implements View.OnClickListener {
        public ViewOnClickListenerC17155b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MessageListFragment.this.m66537R9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$c */
    public class C17156c implements AbsListView.OnScrollListener {
        public C17156c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            MessageListFragment.this.f61305p = firstVisibleItem;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$d */
    public class C17157d implements ExtListView.InterfaceC23380c {
        public C17157d() {
        }

        @Override // com.chaoxing.mobile.widget.ExtListView.InterfaceC23380c
        /* renamed from: a */
        public void mo66542a(TextView tvTime) {
            tvTime.setText(MessageListFragment.this.m66533J9());
        }

        @Override // com.chaoxing.mobile.widget.ExtListView.InterfaceC23380c
        /* renamed from: b */
        public void mo66543b() {
            MessageListFragment.this.f61298i.setPullRefreshEnable(false);
            if (MessageListFragment.this.f61301l == null || MessageListFragment.this.f61301l.isEmpty()) {
                MessageListFragment.this.f61303n = 1;
            } else {
                MessageListFragment messageListFragment = MessageListFragment.this;
                messageListFragment.f61303n = (messageListFragment.f61301l.size() / 20) + 1;
            }
            MessageListFragment messageListFragment2 = MessageListFragment.this;
            messageListFragment2.m66536Q9(messageListFragment2.f61303n);
        }

        @Override // com.chaoxing.mobile.widget.ExtListView.InterfaceC23380c
        public void onRefresh() {
            MessageListFragment.this.f61298i.setPullLoadEnable(false);
            MessageListFragment.this.f61304o = true;
            MessageListFragment.this.f61303n = 1;
            MessageListFragment messageListFragment = MessageListFragment.this;
            messageListFragment.m66536Q9(messageListFragment.f61303n);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$e */
    public class RunnableC17158e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$page;

        public RunnableC17158e(final int val$page) {
            this.val$page = val$page;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM66535L9;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                MessageListFragment messageListFragment = MessageListFragment.this;
                strM66535L9 = messageListFragment.m66535L9(messageListFragment.f61295f.getId(), this.val$page, MessageListFragment.this.m66531H9());
            } catch (Exception e11) {
                e11.printStackTrace();
                MessageListFragment.this.f61293d.obtainMessage(2, MessageListFragment.this.getActivity().getString(C25727R.string.loading_failed)).sendToTarget();
            }
            if (strM66535L9 != null && !strM66535L9.trim().equals("")) {
                String strM135959g = C33627c.m135959g(strM66535L9);
                if (strM135959g != null && !strM135959g.trim().equals("")) {
                    JSONObject jSONObject = new JSONObject(strM135959g);
                    if (jSONObject.optInt("result", 0) == 0) {
                        MessageListFragment.this.f61293d.obtainMessage(2, jSONObject.optString("errorMsg", MessageListFragment.this.getActivity().getString(C25727R.string.loading_failed))).sendToTarget();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msg");
                    if (jSONObjectOptJSONObject.optInt("totalCount", 0) <= 0) {
                        MessageListFragment.this.f61293d.obtainMessage(1).sendToTarget();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("results");
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                        if (jSONObjectOptJSONObject2 != null) {
                            MessageProfile messageProfile = new MessageProfile();
                            messageProfile.setCategory(MessageListFragment.this.f61295f);
                            messageProfile.setUid(MessageListFragment.this.m66508M9());
                            messageProfile.setId(jSONObjectOptJSONObject2.optString("id"));
                            messageProfile.setCataid(jSONObjectOptJSONObject2.optInt("cataid"));
                            messageProfile.setTypeid(jSONObjectOptJSONObject2.optInt(SocialConstants.PARAM_TYPE_ID));
                            messageProfile.setTypename(jSONObjectOptJSONObject2.optString("typename"));
                            messageProfile.setTitle(jSONObjectOptJSONObject2.optString("title"));
                            messageProfile.setSender(jSONObjectOptJSONObject2.optString("sender"));
                            messageProfile.setSendername(jSONObjectOptJSONObject2.optString("sendername"));
                            messageProfile.setSendtime(jSONObjectOptJSONObject2.optLong("sendtime"));
                            messageProfile.setEndtime(jSONObjectOptJSONObject2.optLong("endtime"));
                            messageProfile.setUpdatetime(jSONObjectOptJSONObject2.optLong(C14138b0.f48540v));
                            messageProfile.setDescription(jSONObjectOptJSONObject2.optString("description"));
                            messageProfile.setBody(jSONObjectOptJSONObject2.optString("body"));
                            messageProfile.setLogoimg(jSONObjectOptJSONObject2.optString("logoimg"));
                            messageProfile.setInvaild(jSONObjectOptJSONObject2.optInt("invaild"));
                            messageProfile.setUnread(jSONObjectOptJSONObject2.optInt(C17164c.c.f61356q));
                            arrayList.add(messageProfile);
                        }
                    }
                    MessageListFragment.this.f61293d.obtainMessage(1, arrayList).sendToTarget();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                MessageListFragment.this.f61293d.obtainMessage(2, MessageListFragment.this.getActivity().getString(C25727R.string.loading_failed)).sendToTarget();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            MessageListFragment.this.f61293d.obtainMessage(2, MessageListFragment.this.getActivity().getString(C25727R.string.loading_failed)).sendToTarget();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$f */
    public class RunnableC17159f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$msgId;

        public RunnableC17159f(final String val$msgId) {
            this.val$msgId = val$msgId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C33627c.m135959g(C21883s.m87306w5(MessageListFragment.this.getActivity(), MessageListFragment.this.f61307r, this.val$msgId));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$g */
    public class C17160g implements AdapterView.OnItemClickListener {
        public C17160g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) throws Throwable {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (!MessageProfile.class.isInstance(parent.getItemAtPosition(position))) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            MessageProfile messageProfile = (MessageProfile) parent.getItemAtPosition(position);
            if (messageProfile.getId() == MessageListFragment.this.f61306q) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            MessageListFragment.this.f61306q = messageProfile.getId();
            MessageListFragment.this.m66538S9(messageProfile.getId());
            if (messageProfile.getUnread() != 0) {
                messageProfile.setUnread(0);
                MessageListFragment.this.f61294e.m66567o(messageProfile);
                MessageListFragment.this.f61302m.notifyDataSetChanged();
            }
            int typeid = messageProfile.getTypeid();
            switch (typeid) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    MessageListFragment.this.m66512U9();
                    MessageListFragment.this.f61308s.m66584i(messageProfile);
                    MessageListFragment.this.f61306q = null;
                    break;
                default:
                    MessageListFragment.this.f61306q = null;
                    C6518a.m23606k(MessageListFragment.this.getActivity(), "亲，此类信息(TYPE_ID = " + typeid + ")暂且无法打开").m23623s();
                    break;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.messagecenter.MessageListFragment$h */
    public class HandlerC17161h extends Handler {
        public static final int WHAT_LOAD_MESSAGE_LIST_FAILED = 2;
        public static final int WHAT_LOAD_MESSAGE_LIST_SUCCESS = 1;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private HandlerC17161h() {
        }

        public /* synthetic */ HandlerC17161h(MessageListFragment messageListFragment, C17154a c17154a) {
            this();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            FragmentActivity activity = MessageListFragment.this.getActivity();
            if (activity == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    MessageListFragment.this.f61298i.m93745k();
                    MessageListFragment.this.f61298i.m93744j();
                    Object obj = msg.obj;
                    if (obj != null) {
                        C6518a.m23606k(activity, (String) obj).m23623s();
                    }
                }
            } else {
                MessageListFragment.this.f61298i.m93745k();
                MessageListFragment.this.f61298i.m93744j();
                MessageListFragment.this.f61298i.setPullRefreshEnable(true);
                List<MessageProfile> list = (List) msg.obj;
                if (list != null && !list.isEmpty()) {
                    for (MessageProfile messageProfile : list) {
                        if (MessageListFragment.this.f61294e.m66561i(messageProfile.getId(), messageProfile.getUid()) != null) {
                            MessageListFragment.this.f61294e.m66567o(messageProfile);
                        } else {
                            MessageListFragment.this.f61294e.m66565m(messageProfile);
                        }
                    }
                }
                if (MessageListFragment.this.f61304o) {
                    MessageListFragment.this.m66539T9(System.currentTimeMillis());
                    MessageListFragment.this.f61304o = false;
                    if (list != null && !list.isEmpty()) {
                        if (list.size() < ((MessageProfile) list.get(0)).getTotalCount()) {
                            MessageListFragment.this.f61301l.clear();
                            MessageListFragment.this.f61301l.addAll(list);
                            MessageListFragment.this.f61302m.notifyDataSetChanged();
                            MessageListFragment.this.f61298i.setPullLoadEnable(true);
                        } else {
                            MessageListFragment.this.f61298i.setPullLoadEnable(false);
                            MessageListFragment.this.m66511P9();
                        }
                    }
                } else if (list != null && !list.isEmpty()) {
                    int size = MessageListFragment.this.f61301l.size() + list.size();
                    if (MessageListFragment.this.f61301l.size() > 0 && ((MessageProfile) MessageListFragment.this.f61301l.get(0)).getTotalCount() < size) {
                        MessageListFragment.this.f61301l.addAll(list);
                        MessageListFragment.this.f61302m.notifyDataSetChanged();
                        MessageListFragment.this.f61298i.setPullLoadEnable(true);
                    } else {
                        MessageListFragment.this.f61298i.setPullLoadEnable(false);
                        MessageListFragment.this.m66511P9();
                    }
                } else {
                    MessageListFragment.this.f61298i.setPullLoadEnable(false);
                    MessageListFragment.this.m66511P9();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: O9 */
    private void m66510O9() {
        this.f61300k = this.f61297h.findViewById(C8207R.id.unloginView);
        Button button = (Button) this.f61297h.findViewById(C8207R.id.btnLogin);
        this.f61299j = button;
        button.setOnClickListener(new ViewOnClickListenerC17155b());
        ExtListView extListView = (ExtListView) this.f61297h.findViewById(C8207R.id.elvMessage);
        this.f61298i = extListView;
        extListView.setOnItemClickListener(new C17160g());
        this.f61298i.setPullRefreshEnable(true);
        this.f61298i.setPullLoadEnable(false);
        this.f61298i.setOnScrollListener(new C17156c());
        this.f61298i.setListViewListener(new C17157d());
    }

    /* renamed from: L9 */
    public final String m66535L9(int categoryId, int page, long firstInstallTime) throws Exception {
        if (firstInstallTime <= 0) {
            return null;
        }
        return C21883s.m87276u5(getActivity(), categoryId, this.f61307r, firstInstallTime, page, 20);
    }

    /* renamed from: Q9 */
    public final void m66536Q9(final int page) {
        this.f61297h.findViewById(C8207R.id.unloginView).setVisibility(8);
        new Thread(new RunnableC17158e(page)).start();
    }

    /* renamed from: V9 */
    public final void m66540V9() {
        this.f61301l = new ArrayList();
        C17166e c17166e = new C17166e(getActivity(), this.f61301l);
        this.f61302m = c17166e;
        this.f61298i.setAdapter((ListAdapter) c17166e);
        m66511P9();
        this.f61298i.m93743i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public String m66508M9() {
        return AccountManager.m97946E().m97969F().getUid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m66509N9() {
        MessageCenterActivity messageCenterActivityM66534K9 = m66534K9();
        if (messageCenterActivityM66534K9 == null) {
            return;
        }
        messageCenterActivityM66534K9.m66499y5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m66511P9() {
        List<MessageProfile> listM66558f = this.f61294e.m66558f(this.f61295f.getId(), m66508M9());
        if (listM66558f != null && !listM66558f.isEmpty()) {
            Iterator<MessageProfile> it = listM66558f.iterator();
            while (it.hasNext()) {
                it.next().setCategory(this.f61295f);
            }
            this.f61301l.clear();
            this.f61301l.addAll(listM66558f);
            this.f61302m.notifyDataSetChanged();
        }
        this.f61298i.setPullLoadEnable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m66512U9() {
        MessageCenterActivity messageCenterActivityM66534K9 = m66534K9();
        if (messageCenterActivityM66534K9 == null) {
            return;
        }
        messageCenterActivityM66534K9.m66496H5();
    }

    /* renamed from: H9 */
    public final long m66531H9() {
        try {
            return getContext().getPackageManager().getPackageInfo(getContext().getPackageName(), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: I9 */
    public final long m66532I9() {
        return C40282a.m163626c(getActivity(), "message_center_last_refresh_time_category_id_" + this.f61295f.getId());
    }

    /* renamed from: J9 */
    public final String m66533J9() {
        long jM66532I9 = m66532I9();
        if (jM66532I9 <= 0) {
            return "未加载";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jM66532I9;
        if (jCurrentTimeMillis < 120000) {
            return getString(C8207R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < 3600000) {
            return ((int) (jCurrentTimeMillis / 60000)) + getString(C8207R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis < 86400000) {
            int i11 = (int) (jCurrentTimeMillis / 3600000);
            if (i11 == 1) {
                return i11 + getString(C8207R.string.comment_hrs_agaio);
            }
            return i11 + getString(C8207R.string.pcenter_replyme_hoursago);
        }
        return ((int) (jCurrentTimeMillis / 86400000)) + "天前";
    }

    /* renamed from: K9 */
    public final MessageCenterActivity m66534K9() {
        return (MessageCenterActivity) getActivity();
    }

    /* renamed from: R9 */
    public void m66537R9() {
        AccountManager.m97946E().m97988O0();
    }

    /* renamed from: S9 */
    public final void m66538S9(final String msgId) {
        if (C26117w.m106865q(msgId)) {
            return;
        }
        new Thread(new RunnableC17159f(msgId)).start();
    }

    /* renamed from: T9 */
    public final void m66539T9(long time) {
        C40282a.m163631h(getActivity(), "message_center_last_refresh_time_category_id_" + this.f61295f.getId(), time);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f61293d = new HandlerC17161h(this, null);
        this.f61294e = new C17163b(getActivity());
        this.f61295f = (MessageCategory) getArguments().getSerializable("category");
        m66510O9();
        if (this.f61295f.getNeedLogin() == 1 && AccountManager.m97946E().m98012c0()) {
            this.f61300k.setVisibility(0);
            return;
        }
        C17166e c17166e = this.f61302m;
        if (c17166e == null) {
            m66540V9();
        } else {
            this.f61298i.setAdapter((ListAdapter) c17166e);
            this.f61298i.setSelection(this.f61305p);
            if (this.f61301l.size() > 0) {
                if (this.f61301l.size() < this.f61301l.get(0).getTotalCount()) {
                    this.f61298i.setPullLoadEnable(true);
                } else {
                    this.f61298i.setPullLoadEnable(false);
                }
            }
        }
        C17167f c17167f = new C17167f(m66534K9());
        this.f61308s = c17167f;
        c17167f.m66593r(new C17154a());
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f61296g = activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_message_list, container, false);
        this.f61297h = viewInflate;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        MessageCategory messageCategory = this.f61295f;
        if (messageCategory == null) {
            NBSFragmentSession.fragmentResumeEnd(this);
            return;
        }
        if (messageCategory.getNeedLogin() == 1 && AccountManager.m97946E().m98012c0()) {
            this.f61300k.setVisibility(0);
            NBSFragmentSession.fragmentResumeEnd(this);
        } else if (this.f61302m == null) {
            m66540V9();
            NBSFragmentSession.fragmentResumeEnd(this);
        } else {
            NBSFragmentSession.fragmentResumeEnd(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
