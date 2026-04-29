package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import bi.C2978c;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicTagsInfo;
import com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback;
import com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.TopicListFooter;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import p1017vh.C40746i;
import p1017vh.C40752o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicTagsInfoFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: K */
    public static final int f55339K = 4065;

    /* renamed from: L */
    public static final int f55340L = 28931;

    /* renamed from: B */
    public ItemTouchHelper f55342B;

    /* renamed from: C */
    public DefaultItemTouchHelpCallback f55343C;

    /* renamed from: D */
    public RelativeLayout f55344D;

    /* renamed from: E */
    public SwitchButton f55345E;

    /* renamed from: F */
    public boolean f55346F;

    /* renamed from: e */
    public Activity f55351e;

    /* renamed from: f */
    public SwipeRecyclerView f55352f;

    /* renamed from: g */
    public View f55353g;

    /* renamed from: h */
    public TextView f55354h;

    /* renamed from: i */
    public TextView f55355i;

    /* renamed from: j */
    public View f55356j;

    /* renamed from: k */
    public TextView f55357k;

    /* renamed from: l */
    public Button f55358l;

    /* renamed from: m */
    public Button f55359m;

    /* renamed from: n */
    public Button f55360n;

    /* renamed from: o */
    public Button f55361o;

    /* renamed from: p */
    public Button f55362p;

    /* renamed from: q */
    public TopicListFooter f55363q;

    /* renamed from: r */
    public TopicDetailViewModel f55364r;

    /* renamed from: t */
    public TopicTagInfoAdapter f55366t;

    /* renamed from: u */
    public boolean f55367u;

    /* renamed from: v */
    public int f55368v;

    /* renamed from: w */
    public Group f55369w;

    /* renamed from: y */
    public List<TopicTagsInfo> f55371y;

    /* renamed from: z */
    public boolean f55372z;

    /* renamed from: s */
    public List<TopicTagsInfo> f55365s = new ArrayList();

    /* renamed from: x */
    public List<TopicTagsInfo> f55370x = new ArrayList();

    /* renamed from: A */
    public Handler f55341A = new Handler();

    /* renamed from: G */
    public TopicTagInfoAdapter.InterfaceC15736i f55347G = new C15750l();

    /* renamed from: H */
    public TopicTagInfoAdapter.InterfaceC15738k f55348H = new C15751m();

    /* renamed from: I */
    public TopicTagInfoAdapter.InterfaceC15737j f55349I = new C15741c();

    /* renamed from: J */
    public DefaultItemTouchHelpCallback.InterfaceC14186a f55350J = new C15742d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$a */
    public class C15739a implements TextView.OnEditorActionListener {
        public C15739a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$b */
    public class C15740b implements CompoundButton.OnCheckedChangeListener {
        public C15740b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            TopicTagsInfoFragment.this.m60897U9("onCheckedChanged:" + isChecked + "");
            TopicTagsInfoFragment.this.f55346F = isChecked;
            TopicTagsInfoFragment.this.m60925ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$c */
    public class C15741c implements TopicTagInfoAdapter.InterfaceC15737j {
        public C15741c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15737j
        /* renamed from: a */
        public void mo60875a(TopicTagInfoAdapter.C15735h holder) {
            TopicTagsInfoFragment.this.f55342B.startDrag(holder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$d */
    public class C15742d implements DefaultItemTouchHelpCallback.InterfaceC14186a {
        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        public boolean onMove(int srcPosition, int targetPosition) {
            if (srcPosition == targetPosition || targetPosition >= TopicTagsInfoFragment.this.f55365s.size()) {
                return true;
            }
            TopicTagsInfoFragment.this.f55360n.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            TopicTagsInfoFragment.this.f55360n.setText(TopicTagsInfoFragment.this.getString(C8207R.string.topiclist_code_Sure));
            TopicTagsInfoFragment.this.f55360n.setTextColor(Color.parseColor("#0099ff"));
            TopicTagsInfoFragment.this.f55360n.setVisibility(0);
            TopicTagsInfoFragment.this.f55360n.setClickable(true);
            TopicTagsInfoFragment.this.f55372z = true;
            Collections.swap(TopicTagsInfoFragment.this.f55365s, srcPosition, targetPosition);
            TopicTagsInfoFragment.this.f55366t.notifyItemMoved(srcPosition, targetPosition);
            return true;
        }

        public C15742d() {
        }

        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        /* renamed from: a */
        public void mo54804a(int adapterPosition) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$e */
    public class C15743e implements Observer<TData<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventBus.getDefault().post(new C40752o(1));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15743e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            TopicTagsInfoFragment.this.f55356j.setVisibility(8);
            if (pStringTData == null || pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, pStringTData.getErrorMsg()).m23623s();
            } else {
                if (!TextUtils.isEmpty(pStringTData.getMsg())) {
                    C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, pStringTData.getMsg()).m23623s();
                }
                TopicTagsInfoFragment.this.f55341A.postDelayed(new a(), 50L);
                TopicTagsInfoFragment.this.getActivity().setResult(-1);
                TopicTagsInfoFragment.this.getActivity().finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$f */
    public class C15744f implements Observer<TData<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TData val$stringTData;

            public a(final TData val$stringTData) {
                this.val$stringTData = val$stringTData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicTagsInfoFragment.this.m60924Z9(null, 1);
                EventBus.getDefault().post(new C40752o(1));
                C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, "" + this.val$stringTData.getMsg()).m23623s();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15744f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            TopicTagsInfoFragment.this.f55356j.setVisibility(8);
            if (stringTData != null && stringTData.getResult() == 1) {
                TopicTagsInfoFragment.this.f55369w.setShowChoiceButton(1);
                TopicTagsInfoFragment.this.m60897U9("setParamsGroupEssence..." + stringTData.getResult());
                TopicTagsInfoFragment.this.f55341A.postDelayed(new a(stringTData), 300L);
                return;
            }
            TopicTagsInfoFragment.this.f55369w.setShowChoiceButton(0);
            TopicTagsInfoFragment.this.f55345E.setChecked(false);
            if (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) {
                C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, "操作失败").m23623s();
                return;
            }
            C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, "" + stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$g */
    public class RunnableC15745g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15745g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicTagsInfoFragment.this.m60902aa();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$h */
    public class C15746h implements Observer<TDataListNew<TopicTagsInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicTagsInfoFragment.this.m60902aa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15746h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataListNew<TopicTagsInfo> pStringTData) {
            TopicTagsInfoFragment.this.f55356j.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                TopicTagsInfoFragment.this.f55361o.setVisibility(8);
                TopicTagsInfoFragment.this.f55353g.setVisibility(0);
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, "获取标签失败").m23623s();
                    return;
                } else {
                    C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, pStringTData.getErrorMsg()).m23623s();
                    return;
                }
            }
            if (pStringTData.getData() != null) {
                TopicTagsInfoFragment.this.f55371y = pStringTData.getData();
                TopicTagsInfoFragment.this.f55365s.clear();
                if (TopicTagsInfoFragment.this.f55371y == null || TopicTagsInfoFragment.this.f55371y.isEmpty()) {
                    TopicTagsInfoFragment.this.f55361o.setVisibility(8);
                    TopicTagsInfoFragment.this.f55353g.setVisibility(0);
                } else {
                    if (!TopicTagsInfoFragment.this.f55367u) {
                        TopicTagsInfoFragment.this.f55361o.setVisibility(0);
                    }
                    TopicTagsInfoFragment.this.f55353g.setVisibility(8);
                    TopicTagsInfoFragment.this.f55365s.addAll(TopicTagsInfoFragment.this.f55371y);
                }
                if (TopicTagsInfoFragment.this.f55366t != null) {
                    TopicTagsInfoFragment.this.f55366t.notifyDataSetChanged();
                }
                TopicTagsInfoFragment topicTagsInfoFragment = TopicTagsInfoFragment.this;
                topicTagsInfoFragment.m60924Z9(topicTagsInfoFragment.f55365s, 0);
                TopicTagsInfoFragment.this.f55341A.postDelayed(new a(), 100L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$i */
    public class DialogInterfaceOnClickListenerC15747i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f55380a;

        public DialogInterfaceOnClickListenerC15747i(final CustomerDialog val$cd) {
            this.f55380a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f55380a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$j */
    public class DialogInterfaceOnClickListenerC15748j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f55382a;

        public DialogInterfaceOnClickListenerC15748j(final String val$uuids) {
            this.f55382a = val$uuids;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicTagsInfoFragment.this.m60889M9(this.f55382a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$k */
    public class C15749k implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f55384a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$k$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicTagsInfoFragment.this.m60902aa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15749k(final String val$uuids) {
            this.f55384a = val$uuids;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            TopicTagsInfoFragment.this.f55356j.setVisibility(8);
            if (pStringTData.getResult() != 1) {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, pStringTData.getErrorMsg()).m23623s();
                return;
            }
            if (TopicTagsInfoFragment.this.f55365s != null && !TopicTagsInfoFragment.this.f55365s.isEmpty()) {
                for (int size = TopicTagsInfoFragment.this.f55365s.size() - 1; size >= 0; size--) {
                    TopicTagsInfo topicTagsInfo = (TopicTagsInfo) TopicTagsInfoFragment.this.f55365s.get(size);
                    if (!TopicTagsInfoFragment.this.f55370x.isEmpty()) {
                        for (int i11 = 0; i11 < TopicTagsInfoFragment.this.f55370x.size(); i11++) {
                            if (TextUtils.equals(((TopicTagsInfo) TopicTagsInfoFragment.this.f55370x.get(i11)).getUuid(), topicTagsInfo.getUuid())) {
                                TopicTagsInfoFragment.this.f55365s.remove(topicTagsInfo);
                            }
                        }
                    } else if (TextUtils.equals(this.f55384a, topicTagsInfo.getUuid())) {
                        TopicTagsInfoFragment.this.f55365s.remove(topicTagsInfo);
                    }
                }
            }
            if (TopicTagsInfoFragment.this.f55366t != null) {
                TopicTagsInfoFragment.this.f55366t.notifyDataSetChanged();
            }
            C6518a.m23606k(TopicTagsInfoFragment.this.f55351e, pStringTData.getMsg()).m23623s();
            TopicTagsInfoFragment.this.m60903ba();
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("listLabelArray", (ArrayList) TopicTagsInfoFragment.this.f55365s);
            TopicTagsInfoFragment.this.getActivity().setResult(-1, intent);
            if (TopicTagsInfoFragment.this.f55367u) {
                TopicTagsInfoFragment.this.getActivity().finish();
            } else if (TopicTagsInfoFragment.this.f55365s == null || TopicTagsInfoFragment.this.f55365s.isEmpty()) {
                TopicTagsInfoFragment.this.f55361o.setVisibility(8);
                TopicTagsInfoFragment.this.f55353g.setVisibility(0);
            } else {
                TopicTagsInfoFragment.this.f55361o.setVisibility(0);
                TopicTagsInfoFragment.this.f55353g.setVisibility(8);
            }
            TopicTagsInfoFragment.this.f55341A.postDelayed(new a(), 100L);
            EventBus.getDefault().post(new C40752o(1));
            TopicTagsInfoFragment topicTagsInfoFragment = TopicTagsInfoFragment.this;
            topicTagsInfoFragment.m60924Z9(topicTagsInfoFragment.f55365s, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$l */
    public class C15750l implements TopicTagInfoAdapter.InterfaceC15736i {
        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: b */
        public void mo60869b(TopicFolderListItem itemView, TopicTagsInfo folder) {
            itemView.m60119g(true);
            if (folder == null) {
                return;
            }
            TopicTagsInfoFragment.this.m60898V9(folder.getUuid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: c */
        public boolean mo60870c(TopicTagsInfo item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: e */
        public void mo60872e(TopicFolderListItem itemView, TopicTagsInfo folder) {
            itemView.m60119g(true);
            TopicTagsInfoFragment.this.m60923L9(folder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: f */
        public boolean mo60873f(TopicTagsInfo item) {
            return false;
        }

        public C15750l() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: a */
        public void mo60868a(TopicTagsInfo item, View pView) {
            TopicTagsInfoFragment.this.m60890N9(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: d */
        public void mo60871d(TopicFolderListItem itemView, TopicTagsInfo folder) {
            TopicTagsInfoFragment.this.m60900X9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15736i
        /* renamed from: g */
        public void mo60874g(TopicTagsInfo folder, boolean checked) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$m */
    public class C15751m implements TopicTagInfoAdapter.InterfaceC15738k {
        public C15751m() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15738k
        /* renamed from: a */
        public void mo60876a(boolean selected, TopicTagsInfo resource) {
            if (!selected) {
                Iterator it = TopicTagsInfoFragment.this.f55370x.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (C26117w.m106852d(((TopicTagsInfo) it.next()).getUuid() + "", resource.getUuid() + "")) {
                        it.remove();
                        break;
                    }
                }
            } else {
                TopicTagsInfoFragment.this.f55370x.add(resource);
            }
            TopicTagsInfoFragment.this.m60904ca();
            TopicTagsInfoFragment.this.m60903ba();
        }

        @Override // com.chaoxing.mobile.group.p230ui.TopicTagInfoAdapter.InterfaceC15738k
        /* renamed from: b */
        public boolean mo60877b(TopicTagsInfo resource) {
            Iterator it = TopicTagsInfoFragment.this.f55370x.iterator();
            while (it.hasNext()) {
                if (C26117w.m106852d(((TopicTagsInfo) it.next()).getUuid() + "", resource.getUuid() + "")) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$n */
    public class C15752n implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f55388a;

        public C15752n(final C2978c val$pwMenu) {
            this.f55388a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f55388a.m4401f();
            TopicTagsInfoFragment.this.m60899W9(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicTagsInfoFragment$o */
    public class C15753o implements ListFooter.InterfaceC26135b {
        public C15753o() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
        }
    }

    /* renamed from: Z9 */
    public final void m60924Z9(List<TopicTagsInfo> list, int i11) {
        if (i11 != 1) {
            EventBus.getDefault().post(new C40746i(list));
            return;
        }
        boolean zIsChecked = this.f55345E.isChecked();
        C40746i c40746i = new C40746i();
        c40746i.m165595f(1);
        c40746i.m165594e(zIsChecked ? 1 : 0);
        EventBus.getDefault().post(c40746i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m60890N9(TopicTagsInfo pItem) {
        if (this.f55367u) {
            return;
        }
        m60923L9(pItem);
    }

    /* renamed from: O9 */
    private List<String> m60891O9() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getString(C8207R.string.pcenter_topic_no_tag_result_add));
        arrayList.add(getString(C8207R.string.menu_group_list_edit));
        return arrayList;
    }

    /* renamed from: Q9 */
    private void m60893Q9(List<TopicTagsInfo> pTagInfoList) {
        if (pTagInfoList == null || pTagInfoList.isEmpty()) {
            return;
        }
        this.f55353g.setVisibility(8);
        this.f55365s.addAll(pTagInfoList);
        this.f55366t.notifyDataSetChanged();
        this.f55341A.postDelayed(new RunnableC15745g(), 100L);
    }

    /* renamed from: R9 */
    private void m60894R9() {
        if (this.f55367u) {
            DefaultItemTouchHelpCallback defaultItemTouchHelpCallback = new DefaultItemTouchHelpCallback(this.f55350J);
            this.f55343C = defaultItemTouchHelpCallback;
            defaultItemTouchHelpCallback.m54801a(true);
            ItemTouchHelper itemTouchHelper = new ItemTouchHelper(this.f55343C);
            this.f55342B = itemTouchHelper;
            itemTouchHelper.attachToRecyclerView(this.f55352f);
        }
        this.f55363q.setOnLoadMoreListener(new C15753o());
        this.f55345E.setOnEditorActionListener(new C15739a());
        this.f55345E.setOnCheckedChangeListener(new C15740b());
    }

    /* renamed from: S9 */
    private boolean m60895S9() {
        List<TopicTagsInfo> list = this.f55365s;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (TopicTagsInfo topicTagsInfo : this.f55365s) {
            for (TopicTagsInfo topicTagsInfo2 : this.f55370x) {
                if (C26117w.m106852d(topicTagsInfo.getUuid() + "", topicTagsInfo2.getUuid() + "")) {
                    if (C26117w.m106852d(topicTagsInfo.getUuid() + "", topicTagsInfo2.getUuid() + "")) {
                        break;
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: T9 */
    private void m60896T9() {
        if (this.f55369w == null) {
            return;
        }
        this.f55356j.setVisibility(0);
        this.f55364r.m61640K(this.f55369w.getBbsid()).observe(getViewLifecycleOwner(), new C15746h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m60898V9(String uuids) {
        CustomerDialog customerDialog = new CustomerDialog(this.f55351e);
        customerDialog.m24858C("确认删除？");
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC15747i(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC15748j(uuids));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m60899W9(String item) {
        if (C26117w.m106852d(item, getString(C8207R.string.pcenter_topic_no_tag_result_add))) {
            m60923L9(null);
        } else if (C26117w.m106852d(item, getString(C8207R.string.menu_group_list_edit))) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("choiceModel", true);
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55369w);
            C8107h.m31046a(this.f55351e, TopicTagsInfoFragment.class, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X9 */
    public void m60900X9() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f55369w);
        bundle.putParcelableArrayList("listTopicTag", (ArrayList) this.f55365s);
        C8107h.m31048c(this.f55351e, TopicTagsInfoFragment.class, bundle, 4065);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m60902aa() {
        if (this.f55363q.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f55352f.getLayoutManager();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if ((this.f55352f.getAdapter().getItemCount() - this.f55352f.getHeaderCount()) - this.f55352f.getFooterCount() <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                this.f55363q.setLoadEnable(false);
            } else {
                this.f55363q.setLoadEnable(true);
                this.f55363q.m61888f();
            }
            this.f55366t.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m60903ba() {
        if (!this.f55367u) {
            this.f55362p.setVisibility(8);
            return;
        }
        if (this.f55370x.isEmpty()) {
            this.f55362p.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f55362p.setBackgroundColor(0);
        } else {
            this.f55362p.setTextColor(-1);
            this.f55362p.setBackgroundColor(Color.parseColor("#3E9CFA"));
        }
        this.f55362p.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m60904ca() {
        if (!this.f55367u) {
            this.f55359m.setVisibility(8);
            return;
        }
        if (m60895S9()) {
            this.f55359m.setText(C8207R.string.grouplist_CancelAll);
        } else {
            this.f55359m.setText(C8207R.string.grouplist_SelectAll);
        }
        this.f55359m.setTextColor(Color.parseColor(WheelView.f45509w));
        this.f55359m.setVisibility(0);
    }

    /* renamed from: da */
    private void m60905da() {
        if (this.f55365s == null) {
            return;
        }
        if (m60895S9()) {
            this.f55370x.clear();
        } else {
            this.f55370x.clear();
            this.f55370x.addAll(this.f55365s);
        }
        this.f55366t.notifyDataSetChanged();
        m60904ca();
        m60903ba();
    }

    private void initView(View pView) {
        this.f55344D = (RelativeLayout) pView.findViewById(C8207R.id.rl_essence_label);
        this.f55345E = (SwitchButton) pView.findViewById(C8207R.id.cb_essence_label);
        if (this.f55369w.getShowChoiceButton() == 1) {
            this.f55345E.setChecked(true);
        } else {
            this.f55345E.setChecked(false);
        }
        this.f55357k = (TextView) pView.findViewById(C8207R.id.tvTitle);
        Button button = (Button) pView.findViewById(C8207R.id.btnLeft);
        this.f55358l = button;
        button.setOnClickListener(this);
        Button button2 = (Button) pView.findViewById(C8207R.id.btnLeft2);
        this.f55359m = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) pView.findViewById(C8207R.id.btnRight);
        this.f55360n = button3;
        button3.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
        this.f55360n.setOnClickListener(this);
        Button button4 = (Button) pView.findViewById(C8207R.id.btnRight2);
        this.f55361o = button4;
        button4.setText(C8207R.string.common_edit);
        this.f55361o.setOnClickListener(this);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) pView.findViewById(C8207R.id.lvTopic);
        this.f55352f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this.f55351e));
        View viewFindViewById = pView.findViewById(C8207R.id.pbWait);
        this.f55356j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = pView.findViewById(C8207R.id.ll_no_tag_view);
        this.f55353g = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f55354h = (TextView) pView.findViewById(C8207R.id.tv_nodatahint);
        TextView textView = (TextView) pView.findViewById(C8207R.id.tv_no_data_tip);
        this.f55355i = textView;
        textView.setOnClickListener(this);
        Button button5 = (Button) pView.findViewById(C8207R.id.btn_delete);
        this.f55362p = button5;
        button5.setOnClickListener(this);
        if (this.f55367u) {
            this.f55357k.setText(C8207R.string.common_batch_edit);
            this.f55344D.setVisibility(8);
        } else {
            Group group = this.f55369w;
            if (group == null || group.getDeptId() != 10000) {
                this.f55357k.setText(C8207R.string.pcenter_group_topic_groupsetting_tag);
                this.f55354h.setText(C8207R.string.pcenter_topic_no_tag_result);
                this.f55355i.setText(C8207R.string.pcenter_topic_no_tag_result_add);
                this.f55344D.setVisibility(0);
            } else {
                this.f55357k.setText(C8207R.string.pcenter_group_topic_groupsetting_classtag);
                this.f55354h.setText(C8207R.string.pcenter_topic_no_tag_classresult);
                this.f55355i.setText(C8207R.string.pcenter_topic_no_tag_result_addclass);
                this.f55344D.setVisibility(8);
            }
        }
        TopicTagInfoAdapter topicTagInfoAdapter = new TopicTagInfoAdapter(this.f55351e, this.f55365s);
        this.f55366t = topicTagInfoAdapter;
        topicTagInfoAdapter.m60863v(this.f55367u);
        if (this.f55367u) {
            this.f55366t.m60867z(this.f55348H);
        }
        this.f55366t.m60865x(this.f55347G);
        this.f55366t.m60866y(this.f55349I);
        this.f55352f.setAdapter(this.f55366t);
        TopicListFooter topicListFooter = new TopicListFooter(getActivity());
        this.f55363q = topicListFooter;
        this.f55352f.m131409b(topicListFooter);
        this.f55363q.setLoadEnable(false);
        this.f55361o.setVisibility(8);
        if (this.f55367u) {
            this.f55360n.setVisibility(8);
        } else {
            this.f55360n.setVisibility(0);
        }
        m60904ca();
        m60903ba();
        m60894R9();
    }

    /* renamed from: L9 */
    public void m60923L9(TopicTagsInfo folder) {
        Intent intent = new Intent(this.f55351e, (Class<?>) BuildNewTagActivity.class);
        intent.putExtra(CreateTopicActivityNew.f51311b1, this.f55369w);
        intent.putExtra("folder", folder);
        intent.putExtra("bbsid", this.f55369w.getBbsid());
        startActivityForResult(intent, 28931);
    }

    /* renamed from: ea */
    public final void m60925ea() {
        if (this.f55369w == null) {
            return;
        }
        m60897U9("setParamsGroupEssence...");
        this.f55356j.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f55369w.getBbsid());
        if (this.f55346F) {
            map.put("showChoiceButton", "1");
        } else {
            map.put("showChoiceButton", "0");
        }
        this.f55364r.m61644O(map, this.f55369w.getBbsid()).observe(this, new C15744f());
    }

    /* renamed from: fa */
    public final void m60926fa() {
        List<TopicTagsInfo> list = this.f55365s;
        if (list == null && list.isEmpty()) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f55365s.size(); i11++) {
            TopicTagsInfo topicTagsInfo = this.f55365s.get(i11);
            if (topicTagsInfo != null) {
                sb2.append(topicTagsInfo.getUuid() + ",");
            }
        }
        if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(",")) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        this.f55356j.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f55369w.getBbsid());
        map.put("sortArray", sb2.toString());
        this.f55364r.m61652W(map, this.f55369w.getBbsid()).observe(this, new C15743e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m60889M9(String uuids) {
        if (TextUtils.isEmpty(uuids)) {
            return;
        }
        this.f55356j.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f55369w.getBbsid());
        map.put("labelUuids", uuids);
        this.f55364r.m61673s(map, this.f55369w.getBbsid()).observe(this, new C15749k(uuids));
    }

    /* renamed from: P9 */
    private void m60892P9() {
        m60896T9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m60897U9(String log) {
        C6335d.m22919d().m23008u().mo22909i(getClass().getSimpleName(), log);
    }

    /* renamed from: Y9 */
    private void m60901Y9() {
        List<String> listM60891O9 = m60891O9();
        C2978c c2978c = new C2978c();
        c2978c.m4397b(getActivity(), listM60891O9);
        c2978c.m4409n(this.f55360n, 8388693, (int) C6514d.m23592a(getContext(), 2.0f), (int) (-C6514d.m23592a(getContext(), 2.0f)));
        c2978c.m4405j(new C15752n(c2978c));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 28931 || requestCode == 4065) {
                m60896T9();
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("listLabelArray", (ArrayList) this.f55365s);
                getActivity().setResult(-1, intent);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f55351e = getActivity();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            this.f55351e.onBackPressed();
        } else if (v11.getId() != C8207R.id.btnRight && v11.getId() != C8207R.id.tv_no_data_tip) {
            if (v11.getId() == C8207R.id.btnRight2) {
                m60900X9();
            } else if (v11.getId() == C8207R.id.btn_delete) {
                List<TopicTagsInfo> list = this.f55370x;
                if (list != null && !list.isEmpty()) {
                    String strSubstring = "";
                    for (int i11 = 0; i11 < this.f55370x.size(); i11++) {
                        strSubstring = strSubstring + this.f55370x.get(i11).getUuid() + ",";
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    m60898V9(strSubstring);
                }
            } else if (v11.getId() == C8207R.id.btnLeft2) {
                m60905da();
            }
        } else if (this.f55372z && v11.getId() == C8207R.id.btnRight) {
            m60926fa();
        } else {
            m60923L9(null);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_tag_list, (ViewGroup) null);
        this.f55364r = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle arguments = getArguments();
        this.f55367u = arguments.getBoolean("choiceModel", false);
        this.f55368v = arguments.getInt("from", 0);
        this.f55369w = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        initView(viewInflate);
        if (this.f55367u) {
            m60893Q9(arguments.getParcelableArrayList("listTopicTag"));
        } else {
            m60892P9();
        }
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
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
