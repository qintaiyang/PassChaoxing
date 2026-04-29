package com.chaoxing.mobile.group.topic;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bi.C2978c;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.C10889k;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.InvitationBean;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.TopicFolderAndTopic;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicRecycleInfo;
import com.chaoxing.mobile.group.TopicReplyOrder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter;
import com.chaoxing.mobile.group.viewmodel.TopicRecycleViewModel;
import com.chaoxing.mobile.group.widget.C16007e;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33961g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1017vh.C40753p;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleBinOverallFragment extends BaseFragment implements InterfaceC32467c, DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: V */
    public static String f49846V = "批量编辑";

    /* renamed from: W */
    public static String f49847W = "清空回收站";

    /* renamed from: X */
    public static final int f49848X = 2;

    /* renamed from: A */
    public int f49849A;

    /* renamed from: B */
    public ArrayList<Parcelable> f49850B;

    /* renamed from: C */
    public boolean f49851C;

    /* renamed from: D */
    public RelativeLayout f49852D;

    /* renamed from: E */
    public Button f49853E;

    /* renamed from: F */
    public Button f49854F;

    /* renamed from: G */
    public CourseGroupClassItem f49855G;

    /* renamed from: J */
    public Activity f49858J;

    /* renamed from: Q */
    public C21127j f49865Q;

    /* renamed from: T */
    public PopupWindow f49868T;

    /* renamed from: U */
    public InterfaceC14458m0 f49869U;

    /* renamed from: e */
    public View f49870e;

    /* renamed from: f */
    public Button f49871f;

    /* renamed from: g */
    public Button f49872g;

    /* renamed from: h */
    public Button f49873h;

    /* renamed from: i */
    public SwipeListView f49874i;

    /* renamed from: j */
    public Group f49875j;

    /* renamed from: k */
    public View f49876k;

    /* renamed from: p */
    public TextView f49881p;

    /* renamed from: q */
    public TextView f49882q;

    /* renamed from: u */
    public TopicRootRecycleNewAdapter f49886u;

    /* renamed from: w */
    public TopicRecycleViewModel f49888w;

    /* renamed from: x */
    public LiveData<C32518b<TData<TopicRecycleList>>> f49889x;

    /* renamed from: y */
    public LiveData<TData<String>> f49890y;

    /* renamed from: z */
    public int f49891z;

    /* renamed from: l */
    public int f49877l = 0;

    /* renamed from: m */
    public Handler f49878m = new Handler();

    /* renamed from: n */
    public int f49879n = 100;

    /* renamed from: o */
    public String f49880o = "";

    /* renamed from: r */
    public boolean f49883r = false;

    /* renamed from: s */
    public ArrayList<TopicFolder> f49884s = new ArrayList<>();

    /* renamed from: t */
    public List<Topic> f49885t = new ArrayList();

    /* renamed from: v */
    public List<TopicRecycleInfo> f49887v = new ArrayList();

    /* renamed from: H */
    public int f49856H = 0;

    /* renamed from: I */
    public int f49857I = 0;

    /* renamed from: K */
    public ArrayList<TopicFolder> f49859K = new ArrayList<>();

    /* renamed from: L */
    public ArrayList<Topic> f49860L = new ArrayList<>();

    /* renamed from: M */
    public String f49861M = "";

    /* renamed from: N */
    public boolean f49862N = false;

    /* renamed from: O */
    public Observer f49863O = new C14450i0();

    /* renamed from: P */
    public Observer f49864P = new C14452j0();

    /* renamed from: R */
    public TopicRootRecycleNewAdapter.InterfaceC14043t f49866R = new C14435b();

    /* renamed from: S */
    public TopicReplyOrder f49867S = new TopicReplyOrder();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$a */
    public class C14433a implements C21127j.b {
        public C14433a() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$a0 */
    public class DialogInterfaceOnClickListenerC14434a0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f49893a;

        /* renamed from: b */
        public final /* synthetic */ String f49894b;

        public DialogInterfaceOnClickListenerC14434a0(final String val$topicResourceid, final String val$resourceId) {
            this.f49893a = val$topicResourceid;
            this.f49894b = val$resourceId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55716Aa(this.f49893a, this.f49894b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$b */
    public class C14435b implements TopicRootRecycleNewAdapter.InterfaceC14043t {
        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: a */
        public CourseGroupClassItem mo53972a() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: f */
        public boolean mo53977f() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: p */
        public boolean mo53987p() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: r */
        public boolean mo53989r(View itemView, TopicFolder folder) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: s */
        public boolean mo53990s(Topic topic, TopicFolder folder) {
            return false;
        }

        public C14435b() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: b */
        public void mo53973b(Topic topic) {
            if (TopicRecycleBinOverallFragment.this.f49849A == 1 || CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0.m54197h().m54219r(TopicRecycleBinOverallFragment.this.f49858J, TopicRecycleBinOverallFragment.this.f49875j, topic, TopicRecycleBinOverallFragment.this.f49884s, 0, true, 18, TopicRecycleBinOverallFragment.this.f49855G, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: c */
        public void mo53974c(Topic topic) {
            if (TopicRecycleBinOverallFragment.this.f49849A == 1 || CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0.m54197h().m54219r(TopicRecycleBinOverallFragment.this.f49858J, TopicRecycleBinOverallFragment.this.f49875j, topic, TopicRecycleBinOverallFragment.this.f49884s, 0, true, 18, TopicRecycleBinOverallFragment.this.f49855G, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: d */
        public boolean mo53975d(Topic item) {
            return TopicRecycleBinOverallFragment.this.m55724Ea(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: e */
        public boolean mo53976e() {
            TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
            return topicRecycleBinOverallFragment.m55827Ua(topicRecycleBinOverallFragment.f49875j);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: g */
        public void mo53978g(Topic topic, boolean isTopTopic, View pView) {
            if (CommonUtils.isFastClick(1000L) || TopicRecycleBinOverallFragment.this.f49891z == 2 || TopicRecycleBinOverallFragment.this.f49849A == 1) {
                return;
            }
            C14108f0.m54197h().m54219r(TopicRecycleBinOverallFragment.this.f49858J, TopicRecycleBinOverallFragment.this.f49875j, topic, TopicRecycleBinOverallFragment.this.f49884s, 0, true, C10883e.f36888w0, TopicRecycleBinOverallFragment.this.f49855G, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: i */
        public boolean mo53980i(TopicFolder item) {
            return TopicRecycleBinOverallFragment.this.m55722Da(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: k */
        public void mo53982k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
            if (TopicRecycleBinOverallFragment.this.f49851C || TopicRecycleBinOverallFragment.this.f49891z == 2) {
                return;
            }
            TopicRecycleBinOverallFragment.this.m55815ub(contentCover, contentCover, attachmentCover, topic, attachment);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: l */
        public void mo53983l(Topic topic) {
            if (TopicRecycleBinOverallFragment.this.f49849A == 1 || CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0.m54197h().m54219r(TopicRecycleBinOverallFragment.this.f49858J, TopicRecycleBinOverallFragment.this.f49875j, topic, TopicRecycleBinOverallFragment.this.f49884s, 0, true, 18, TopicRecycleBinOverallFragment.this.f49855G, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: n */
        public boolean mo53985n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            if (TopicRecycleBinOverallFragment.this.f49891z == 2 || TopicRecycleBinOverallFragment.this.f49851C) {
                return false;
            }
            return TopicRecycleBinOverallFragment.this.m55815ub(mItemView, contentCover, attachmentCover, topic, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: o */
        public void mo53986o(String userId) {
            TopicRecycleBinOverallFragment.this.m55830j8(userId);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        @SuppressLint({"StringFormatInvalid"})
        /* renamed from: q */
        public void mo53988q(Topic topic, TopicFolder topicFolder, boolean checked) {
            if (!checked) {
                if (topic != null) {
                    TopicRecycleBinOverallFragment.this.m55793mb(topic);
                }
                if (topicFolder != null) {
                    TopicRecycleBinOverallFragment.this.m55796nb(topicFolder);
                }
            } else if (TopicRecycleBinOverallFragment.this.f49860L.size() + TopicRecycleBinOverallFragment.this.f49859K.size() >= TopicRecycleBinOverallFragment.this.f49879n) {
                Activity activity = TopicRecycleBinOverallFragment.this.f49858J;
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                C6518a.m23606k(activity, topicRecycleBinOverallFragment.getString(C8207R.string.group_choose_max_count, Integer.valueOf(topicRecycleBinOverallFragment.f49879n))).m23623s();
                return;
            } else {
                if (topic != null) {
                    TopicRecycleBinOverallFragment.this.f49860L.add(topic);
                }
                if (topicFolder != null) {
                    TopicRecycleBinOverallFragment.this.f49859K.add(topicFolder);
                }
            }
            TopicRecycleBinOverallFragment topicRecycleBinOverallFragment2 = TopicRecycleBinOverallFragment.this;
            topicRecycleBinOverallFragment2.f49857I = topicRecycleBinOverallFragment2.f49860L.size() + TopicRecycleBinOverallFragment.this.f49859K.size();
            TopicRecycleBinOverallFragment.this.m55784jb();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: u */
        public void mo53992u(TopicFolder folder, View pView) {
            if (TopicRecycleBinOverallFragment.this.f49891z == 2 || TopicRecycleBinOverallFragment.this.f49849A == 1) {
                return;
            }
            TopicRecycleBinOverallFragment.this.m55818vb(folder);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: x */
        public UserFlower mo53995x(Topic topic) {
            return TopicRecycleBinOverallFragment.this.m55750Ra(topic.getCreate_puid());
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: y */
        public void mo53996y(Topic topic) {
            int i11;
            if (topic.getIsAttachmentFold() == 0) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            topic.setIsAttachmentFold(i11);
            TopicRecycleBinOverallFragment.this.notifyDataSetChanged();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: h */
        public void mo53979h(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: m */
        public void mo53984m(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: t */
        public void mo53991t(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: v */
        public void mo53993v(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: w */
        public void mo53994w(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: j */
        public void mo53981j(Topic topic, boolean isTopTopic) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$b0 */
    public class C14436b0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f49897a;

        public C14436b0(final String val$resourceFolderId) {
            this.f49897a = val$resourceFolderId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                for (int i11 = 0; i11 < TopicRecycleBinOverallFragment.this.f49850B.size(); i11++) {
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (!TopicRecycleBinOverallFragment.this.f49860L.isEmpty()) {
                            for (int i12 = 0; i12 < TopicRecycleBinOverallFragment.this.f49860L.size(); i12++) {
                                if (((Topic) TopicRecycleBinOverallFragment.this.f49860L.get(i12)).getId() == topic.getId()) {
                                    TopicRecycleBinOverallFragment.this.f49850B.remove(topic);
                                }
                            }
                        }
                    }
                }
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                if (TextUtils.isEmpty(this.f49897a)) {
                    TopicRecycleBinOverallFragment.this.f49883r = true;
                    TopicRecycleBinOverallFragment.this.m55763Ya();
                    TopicRecycleBinOverallFragment.this.m55736Ka();
                    EventBus.getDefault().post(new C40753p("all"));
                    TopicRecycleBinOverallFragment.this.m55787kb(500);
                    EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                    if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                        TopicRecycleBinOverallFragment.this.f49856H = 0;
                    } else {
                        TopicRecycleBinOverallFragment.this.f49856H -= TopicRecycleBinOverallFragment.this.f49857I;
                    }
                    TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                    topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                    C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                    return;
                }
                TopicRecycleBinOverallFragment.this.m55720Ca(this.f49897a);
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$c */
    public class C14437c extends C16007e.e {

        /* renamed from: e */
        public final /* synthetic */ TopicFolder f49899e;

        public C14437c(final TopicFolder val$folder) {
            this.f49899e = val$folder;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.grouplist_Delete;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicRecycleBinOverallFragment.this.f49867S.setOrders(0);
            TopicRecycleBinOverallFragment.this.m55767ab(this.f49899e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$c0 */
    public class C14438c0 implements Observer<TData<String>> {
        public C14438c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                for (int i11 = 0; i11 < TopicRecycleBinOverallFragment.this.f49850B.size(); i11++) {
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (!TopicRecycleBinOverallFragment.this.f49859K.isEmpty()) {
                            for (int i12 = 0; i12 < TopicRecycleBinOverallFragment.this.f49859K.size(); i12++) {
                                if (((TopicFolder) TopicRecycleBinOverallFragment.this.f49859K.get(i12)).getId() == topicFolder.getId()) {
                                    TopicRecycleBinOverallFragment.this.f49850B.remove(topicFolder);
                                }
                            }
                        }
                    }
                }
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                TopicRecycleBinOverallFragment.this.f49883r = true;
                TopicRecycleBinOverallFragment.this.m55763Ya();
                TopicRecycleBinOverallFragment.this.m55736Ka();
                EventBus.getDefault().post(new C40753p("all"));
                TopicRecycleBinOverallFragment.this.m55787kb(500);
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.this.f49856H -= TopicRecycleBinOverallFragment.this.f49857I;
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$d */
    public class C14439d extends C16007e.e {

        /* renamed from: e */
        public final /* synthetic */ TopicFolder f49902e;

        public C14439d(final TopicFolder val$folder) {
            this.f49902e = val$folder;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.common_reback;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicRecycleBinOverallFragment.this.f49867S.setOrders(0);
            TopicRecycleBinOverallFragment.this.m55826za(this.f49902e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$d0 */
    public class RunnableC14440d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14440d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C40753p(C40753p.f148410i));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$e */
    public class DialogInterfaceOnClickListenerC14441e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49904a;

        public DialogInterfaceOnClickListenerC14441e(final CustomerDialog val$cd) {
            this.f49904a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49904a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$e0 */
    public class C14442e0 implements PullToRefreshListView.InterfaceC26152c {
        public C14442e0() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
            topicRecycleBinOverallFragment.m55790lb(topicRecycleBinOverallFragment.f49875j.getBbsid(), "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$f */
    public class DialogInterfaceOnClickListenerC14443f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49907a;

        public DialogInterfaceOnClickListenerC14443f(final TopicFolder val$folder) {
            this.f49907a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55781ib(this.f49907a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$f0 */
    public class C14444f0 implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f49909a;

        public C14444f0(final C2978c val$pwMenu) {
            this.f49909a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f49909a.m4401f();
            TopicRecycleBinOverallFragment.this.m55773db(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$g */
    public class DialogInterfaceOnClickListenerC14445g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49911a;

        public DialogInterfaceOnClickListenerC14445g(final CustomerDialog val$cd) {
            this.f49911a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49911a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$g0 */
    public class DialogInterfaceOnClickListenerC14446g0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14446g0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55728Ga();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$h */
    public class DialogInterfaceOnClickListenerC14447h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49914a;

        public DialogInterfaceOnClickListenerC14447h(final TopicFolder val$folder) {
            this.f49914a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55730Ha(this.f49914a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$h0 */
    public class C14448h0 implements Observer<TData<String>> {
        public C14448h0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                if (TopicRecycleBinOverallFragment.this.f49850B != null) {
                    TopicRecycleBinOverallFragment.this.f49850B.clear();
                }
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                if (TopicRecycleBinOverallFragment.this.f49874i != null) {
                    TopicRecycleBinOverallFragment.this.f49874i.m107125i();
                    TopicRecycleBinOverallFragment.this.f49874i.m107074y();
                }
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycleCount", 0, TopicRecycleBinOverallFragment.this.f49856H - TopicRecycleBinOverallFragment.this.f49850B.size()));
                TopicRecycleBinOverallFragment.this.f49873h.setVisibility(8);
                TopicRecycleBinOverallFragment.this.f49876k.setVisibility(8);
                TopicRecycleBinOverallFragment.this.f49882q.setVisibility(0);
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$i */
    public class C14449i implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49917a;

        public C14449i(final TopicFolder val$folder) {
            this.f49917a = val$folder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinOverallFragment.this.f49850B.size()) {
                        break;
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (this.f49917a.getId() == topicFolder.getId()) {
                            TopicRecycleBinOverallFragment.this.f49850B.remove(topicFolder);
                            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinOverallFragment.this.m55763Ya();
                EventBus.getDefault().post(new C40753p("all"));
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.m55810t9(TopicRecycleBinOverallFragment.this);
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$i0 */
    public class C14450i0 implements Observer<C32518b<TData<TopicRecycleList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$i0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRecycleBinOverallFragment.this.f49874i.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14450i0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicRecycleList>> topicListTData) {
            boolean z11;
            String[] strArrSplit;
            if (!topicListTData.m132375f() && topicListTData.f125855c != null) {
                TopicRecycleBinOverallFragment.this.f49876k.setVisibility(8);
                TopicRecycleBinOverallFragment.this.f49874i.m107125i();
                if (topicListTData.f125855c.getResult() != 1) {
                    C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, topicListTData.f125855c.getErrorMsg() + "").m23623s();
                    return;
                }
                TopicRecycleList data = topicListTData.f125855c.getData();
                if (C26117w.m106867s(TopicRecycleBinOverallFragment.this.f49861M)) {
                    if (TopicRecycleBinOverallFragment.this.f49887v != null && TopicRecycleBinOverallFragment.this.f49887v.size() > 0) {
                        TopicRecycleBinOverallFragment.this.f49887v.clear();
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B != null && TopicRecycleBinOverallFragment.this.f49850B.size() > 0) {
                        TopicRecycleBinOverallFragment.this.f49850B.clear();
                    }
                }
                TopicRecycleBinOverallFragment.this.f49887v = data.getList();
                if (TopicRecycleBinOverallFragment.this.f49887v != null && TopicRecycleBinOverallFragment.this.f49887v.size() > 0) {
                    TopicRecycleBinOverallFragment.this.f49882q.setVisibility(8);
                    if (TopicRecycleBinOverallFragment.this.f49869U != null) {
                        TopicRecycleBinOverallFragment.this.f49869U.mo55839a(false);
                    }
                    for (int i11 = 0; i11 < TopicRecycleBinOverallFragment.this.f49887v.size(); i11++) {
                        TopicRecycleInfo topicRecycleInfo = (TopicRecycleInfo) TopicRecycleBinOverallFragment.this.f49887v.get(i11);
                        TopicFolderAndTopic content = topicRecycleInfo.getContent();
                        String dataType = topicRecycleInfo.getDataType();
                        if (TextUtils.equals(dataType, "folder")) {
                            TopicFolder topicFolder = new TopicFolder();
                            topicFolder.setCircleId(content.getCircleId());
                            topicFolder.setCount(content.getCount());
                            topicFolder.setCreateTime(content.getCreateTime());
                            topicFolder.setId(Integer.valueOf(content.getId() + "").intValue());
                            topicFolder.setName(content.getName());
                            topicFolder.setTop(content.getTop());
                            topicFolder.setUid(content.getUid());
                            topicFolder.setLastUpdateTime(content.getLastUpdateTime());
                            topicFolder.setLastTopic(content.getLastTopic());
                            topicFolder.setPid(content.getPid());
                            topicFolder.setFolder_uuid(content.getFolder_uuid());
                            topicFolder.setdId(topicRecycleInfo.getId().longValue());
                            TopicRecycleBinOverallFragment.this.f49884s.add(topicFolder);
                            TopicRecycleBinOverallFragment.this.f49850B.add(topicFolder);
                        } else if (TextUtils.equals(dataType, "topic") || TextUtils.equals(dataType, "invitation")) {
                            Topic topic = new Topic();
                            if (TopicRecycleBinOverallFragment.this.f49891z == 2 && TextUtils.equals(topicRecycleInfo.getDataType(), "topic")) {
                                topic.setClickable(true);
                            } else {
                                topic.setClickable(false);
                            }
                            topic.setGroup(TopicRecycleBinOverallFragment.this.f49875j);
                            topic.setReason(topicRecycleInfo.getReason());
                            topic.setChoice(content.getChoice());
                            topic.setContent(content.getContent());
                            String content_imgs = content.getContent_imgs();
                            if (!TextUtils.isEmpty(content_imgs) && (strArrSplit = content_imgs.split(";")) != null) {
                                ArrayList arrayList = new ArrayList();
                                for (String str : strArrSplit) {
                                    TopicImage topicImage = new TopicImage();
                                    topicImage.setImgUrl(str);
                                    arrayList.add(topicImage);
                                }
                                topic.setContent_imgs(arrayList);
                            }
                            topic.setCreaterId(content.getCreaterId());
                            topic.setCreaterName(content.getCreaterName());
                            topic.setCreate_time(content.getCreate_time());
                            topic.setId(content.getId());
                            topic.setIsPraise(content.getIsPraise());
                            topic.setLastReply(content.getLastReply());
                            topic.setPhoto(topicRecycleInfo.getPhoto());
                            topic.setPraise_count(content.getPraise_count());
                            topic.setS_praisecount(content.getS_praisecount());
                            topic.setReply_count(content.getReply_count());
                            topic.setS_replycount(content.getS_replycount());
                            topic.setTitle(content.getTitle());
                            topic.setUpdate_time(content.getUpdate_time());
                            topic.setCreaterFacility(content.getCreaterFacility());
                            topic.setFolderId(content.getFolderId());
                            topic.setTop(content.getTop());
                            topic.setIsRepost(content.getIsRepost());
                            topic.setType(content.getType());
                            topic.setAttachment(content.getAttachment());
                            topic.setReadPersonCount(content.getReadPersonCount());
                            topic.setShareUrl(content.getShareUrl());
                            topic.setAlreadlyRead(content.getAlreadlyRead());
                            topic.setUuid(content.getUuid());
                            topic.setBbsid(content.getBbsid());
                            topic.setCreate_puid(topicRecycleInfo.getCreaterPuid());
                            topic.setRemind(content.getRemind());
                            topic.setTags(content.getTags());
                            topic.setdId(topicRecycleInfo.getId().longValue());
                            topic.setLabel(content.getLabel());
                            TopicRecycleBinOverallFragment.this.f49885t.add(topic);
                            TopicRecycleBinOverallFragment.this.f49850B.add(topic);
                        }
                    }
                    if (TopicRecycleBinOverallFragment.this.f49851C) {
                        TopicRecycleBinOverallFragment.this.m55784jb();
                    }
                    TopicRecycleBinOverallFragment.this.f49877l = data.getLastPage();
                    TopicRecycleBinOverallFragment.this.f49861M = data.getLastValue();
                    TopicRecycleBinOverallFragment.this.m55765Za();
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                    TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                    if (topicRecycleBinOverallFragment.f49877l == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    topicRecycleBinOverallFragment.f49862N = z11;
                    if (TopicRecycleBinOverallFragment.this.f49862N) {
                        TopicRecycleBinOverallFragment.this.f49874i.setHasMoreData(false);
                    } else {
                        TopicRecycleBinOverallFragment.this.f49874i.setHasMoreData(true);
                    }
                    if (!TopicRecycleBinOverallFragment.this.f49850B.isEmpty()) {
                        TopicRecycleBinOverallFragment.this.f49878m.postDelayed(new a(), 1000L);
                        return;
                    } else {
                        TopicRecycleBinOverallFragment.this.f49874i.m107074y();
                        return;
                    }
                }
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                TopicRecycleBinOverallFragment.this.f49874i.m107074y();
                TopicRecycleBinOverallFragment.this.f49873h.setVisibility(8);
                if (TopicRecycleBinOverallFragment.this.f49850B != null && !TopicRecycleBinOverallFragment.this.f49850B.isEmpty()) {
                    TopicRecycleBinOverallFragment.this.f49882q.setVisibility(8);
                } else {
                    TopicRecycleBinOverallFragment.this.f49882q.setVisibility(0);
                }
                if (TopicRecycleBinOverallFragment.this.f49869U != null) {
                    TopicRecycleBinOverallFragment.this.f49869U.mo55839a(true);
                }
                if (TopicRecycleBinOverallFragment.this.f49851C) {
                    TopicRecycleBinOverallFragment.this.onBackPressed();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$j */
    public class C14451j implements C10889k.b {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49920a;

        /* renamed from: b */
        public final /* synthetic */ Topic f49921b;

        public C14451j(final Attachment val$finalAttachment, final Topic val$topic) {
            this.f49920a = val$finalAttachment;
            this.f49921b = val$topic;
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) {
            pw2.dismiss();
            if (C26117w.m106852d(TopicRecycleBinOverallFragment.this.getString(C8207R.string.grouplist_forward), option)) {
                TopicRecycleBinOverallFragment.this.m55812tb(this.f49920a, this.f49921b);
            }
            if (C26117w.m106852d(TopicRecycleBinOverallFragment.this.getString(C8207R.string.save_to_cloud), option)) {
                TopicRecycleBinOverallFragment.this.m55799ob(this.f49920a);
            } else if (C26117w.m106852d(option, TopicRecycleBinOverallFragment.this.getString(C8207R.string.grouplist_Delete))) {
                TopicRecycleBinOverallFragment.this.m55769bb(this.f49921b);
            } else if (C26117w.m106852d(option, TopicRecycleBinOverallFragment.this.getString(C8207R.string.common_reback))) {
                TopicRecycleBinOverallFragment.this.m55824ya(this.f49921b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$j0 */
    public class C14452j0 implements Observer<C32518b<TData<TopicRecycleList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRecycleBinOverallFragment.this.f49874i.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14452j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicRecycleList>> topicListTData) {
            InvitationBean firstInvitation;
            TopicFolderAndTopic topic;
            InvitationBean invitation;
            String[] strArrSplit;
            String[] strArrSplit2;
            if (topicListTData.m132375f() || topicListTData.f125855c == null) {
                return;
            }
            TopicRecycleBinOverallFragment.this.f49876k.setVisibility(8);
            TopicRecycleBinOverallFragment.this.f49874i.m107125i();
            if (topicListTData.f125855c.getResult() != 1) {
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, topicListTData.f125855c.getErrorMsg() + "").m23623s();
                return;
            }
            TopicRecycleList data = topicListTData.f125855c.getData();
            if (C26117w.m106867s(TopicRecycleBinOverallFragment.this.f49861M)) {
                if (TopicRecycleBinOverallFragment.this.f49887v != null && TopicRecycleBinOverallFragment.this.f49887v.size() > 0) {
                    TopicRecycleBinOverallFragment.this.f49887v.clear();
                }
                if (TopicRecycleBinOverallFragment.this.f49850B != null && TopicRecycleBinOverallFragment.this.f49850B.size() > 0) {
                    TopicRecycleBinOverallFragment.this.f49850B.clear();
                }
            }
            TopicRecycleBinOverallFragment.this.f49887v = data.getList();
            boolean z11 = false;
            if (TopicRecycleBinOverallFragment.this.f49887v == null || TopicRecycleBinOverallFragment.this.f49887v.size() <= 0) {
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                TopicRecycleBinOverallFragment.this.f49874i.m107074y();
                TopicRecycleBinOverallFragment.this.f49873h.setVisibility(8);
                TopicRecycleBinOverallFragment.this.f49882q.setVisibility(0);
                if (TopicRecycleBinOverallFragment.this.f49869U != null) {
                    TopicRecycleBinOverallFragment.this.f49869U.mo55839a(true);
                }
                if (TopicRecycleBinOverallFragment.this.f49851C) {
                    TopicRecycleBinOverallFragment.this.onBackPressed();
                    return;
                }
                return;
            }
            TopicRecycleBinOverallFragment.this.f49882q.setVisibility(8);
            if (TopicRecycleBinOverallFragment.this.f49869U != null) {
                TopicRecycleBinOverallFragment.this.f49869U.mo55839a(false);
            }
            int i11 = 0;
            while (i11 < TopicRecycleBinOverallFragment.this.f49887v.size()) {
                TopicRecycleInfo topicRecycleInfo = (TopicRecycleInfo) TopicRecycleBinOverallFragment.this.f49887v.get(i11);
                TopicFolderAndTopic content = topicRecycleInfo.getContent();
                if (content != null) {
                    firstInvitation = content.getFirstInvitation();
                    invitation = content.getInvitation();
                    topic = content.getTopic();
                } else {
                    firstInvitation = null;
                    topic = null;
                    invitation = null;
                }
                if (TextUtils.equals(topicRecycleInfo.getDataType(), "invitation")) {
                    Topic topic2 = new Topic();
                    if (TopicRecycleBinOverallFragment.this.f49891z == 2 && TextUtils.equals(topicRecycleInfo.getDataType(), "topic")) {
                        topic2.setClickable(true);
                    } else {
                        topic2.setClickable(z11);
                    }
                    topic2.setGroup(TopicRecycleBinOverallFragment.this.f49875j);
                    topic2.setReason(topicRecycleInfo.getReason());
                    topic2.setChoice(topic.getChoice());
                    if (firstInvitation == null || C26117w.m106867s(firstInvitation.getContent())) {
                        topic2.setContent(topic.getContent());
                    } else {
                        topic2.setContent(firstInvitation.getContent());
                    }
                    String content_imgs = topic.getContent_imgs();
                    if (!TextUtils.isEmpty(content_imgs) && (strArrSplit2 = content_imgs.split(";")) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (String str : strArrSplit2) {
                            TopicImage topicImage = new TopicImage();
                            topicImage.setImgUrl(str);
                            arrayList.add(topicImage);
                        }
                        topic2.setContent_imgs(arrayList);
                    }
                    topic2.setCreaterId(topic.getCreaterId());
                    if (firstInvitation == null || C26117w.m106867s(firstInvitation.getCreaterName())) {
                        topic2.setCreaterName(topic.getCreaterName());
                    } else {
                        topic2.setCreaterName(firstInvitation.getCreaterName());
                    }
                    topic2.setCreate_time(topic.getCreate_time());
                    topic2.setId(topic.getId());
                    topic2.setIsPraise(topic.getIsPraise());
                    topic2.setLastReply(topic.getLastReply());
                    topic2.setPhoto(topicRecycleInfo.getPhoto());
                    topic2.setPraise_count(topic.getPraise_count());
                    topic2.setReply_count(topic.getReply_count());
                    topic2.setTitle(topic.getTitle());
                    topic2.setUpdate_time(topic.getUpdate_time());
                    topic2.setCreaterFacility(topic.getCreaterFacility());
                    topic2.setFolderId(topic.getFolderId());
                    topic2.setTop(topic.getTop());
                    topic2.setIsRepost(topic.getIsRepost());
                    topic2.setType(topic.getType());
                    topic2.setAttachment(topic.getAttachment());
                    topic2.setReadPersonCount(topic.getReadPersonCount());
                    topic2.setShareUrl(topic.getShareUrl());
                    topic2.setAlreadlyRead(topic.getAlreadlyRead());
                    topic2.setUuid(topic.getUuid());
                    topic2.setBbsid(topic.getBbsid());
                    if (firstInvitation != null) {
                        topic2.setCreate_puid(firstInvitation.getCreaterPuid() + "");
                        topic2.setReplySign(1);
                    } else {
                        topic2.setCreate_puid(topicRecycleInfo.getCreaterPuid());
                        topic2.setReplySign(0);
                    }
                    topic2.setRemind(topic.getRemind());
                    topic2.setTags(topic.getTags());
                    topic2.setdId(topicRecycleInfo.getId().longValue());
                    topic2.setLabel(topic.getLabel());
                    if (topic2.getGroup() != null) {
                        if (invitation.getAttachment() != null && invitation.getAttachment().size() > 0) {
                            topic2.setAttachment(invitation.getAttachment());
                        }
                        Attachment attachmentM51853n = C13449m.m51853n(topic2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(attachmentM51853n);
                        topic2.setTransitionAttachment(arrayList2);
                    }
                    if (invitation != null) {
                        topic2.setTitle("");
                        topic2.setContent(invitation.getContent());
                        String content_imgs2 = invitation.getContent_imgs();
                        if (!TextUtils.isEmpty(content_imgs2) && (strArrSplit = content_imgs2.split(";")) != null) {
                            ArrayList arrayList3 = new ArrayList();
                            for (String str2 : strArrSplit) {
                                TopicImage topicImage2 = new TopicImage();
                                topicImage2.setImgUrl(str2);
                                arrayList3.add(topicImage2);
                            }
                            topic2.setContent_imgs(arrayList3);
                        }
                        topic2.setCreate_time(invitation.getCreate_time());
                        topic2.setId(invitation.getId());
                        topic2.setCreaterName(invitation.getCreaterName());
                        topic2.setCreate_puid(invitation.getCreaterPuid() + "");
                        topic2.setCreaterId(invitation.getCreater_id());
                    }
                    TopicRecycleBinOverallFragment.this.f49885t.add(topic2);
                    TopicRecycleBinOverallFragment.this.f49850B.add(topic2);
                }
                i11++;
                z11 = false;
            }
            if (TopicRecycleBinOverallFragment.this.f49851C) {
                TopicRecycleBinOverallFragment.this.m55784jb();
            }
            TopicRecycleBinOverallFragment.this.f49877l = data.getLastPage();
            TopicRecycleBinOverallFragment.this.f49861M = data.getLastValue();
            TopicRecycleBinOverallFragment.this.m55765Za();
            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
            TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
            topicRecycleBinOverallFragment.f49862N = topicRecycleBinOverallFragment.f49877l == 1;
            if (TopicRecycleBinOverallFragment.this.f49862N) {
                TopicRecycleBinOverallFragment.this.f49874i.setHasMoreData(false);
            } else {
                TopicRecycleBinOverallFragment.this.f49874i.setHasMoreData(true);
            }
            if (TopicRecycleBinOverallFragment.this.f49850B.isEmpty()) {
                TopicRecycleBinOverallFragment.this.f49874i.m107074y();
            } else {
                TopicRecycleBinOverallFragment.this.f49878m.postDelayed(new a(), 1000L);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$k */
    public class C14453k implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C14453k() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
            topicRecycleBinOverallFragment.m55746Pa(topicRecycleBinOverallFragment.f49875j.getBbsid(), TopicRecycleBinOverallFragment.this.f49861M);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$k0 */
    public class RunnableC14454k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14454k0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicRecycleBinOverallFragment.this.f49874i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$l */
    public class C14455l implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f49925a;

        public C14455l(final View val$cover) {
            this.f49925a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f49925a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$l0 */
    public class ViewOnClickListenerC14456l0 implements View.OnClickListener {
        public ViewOnClickListenerC14456l0() {
        }

        public /* synthetic */ ViewOnClickListenerC14456l0(TopicRecycleBinOverallFragment topicRecycleBinOverallFragment, C14453k c14453k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft2) {
                TopicRecycleBinOverallFragment.this.m55831pb();
            } else if (id2 == C8207R.id.btnLeft) {
                TopicRecycleBinOverallFragment.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55828eb(topicRecycleBinOverallFragment.f49873h);
            } else if (id2 != C8207R.id.viewReload) {
                String strSubstring = "";
                if (id2 == C8207R.id.btn_move) {
                    String strSubstring2 = "";
                    if (!TopicRecycleBinOverallFragment.this.f49859K.isEmpty()) {
                        for (int i11 = 0; i11 < TopicRecycleBinOverallFragment.this.f49859K.size(); i11++) {
                            strSubstring2 = strSubstring2 + ((TopicFolder) TopicRecycleBinOverallFragment.this.f49859K.get(i11)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                    }
                    if (!TopicRecycleBinOverallFragment.this.f49860L.isEmpty()) {
                        for (int i12 = 0; i12 < TopicRecycleBinOverallFragment.this.f49860L.size(); i12++) {
                            strSubstring = strSubstring + ((Topic) TopicRecycleBinOverallFragment.this.f49860L.get(i12)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    TopicRecycleBinOverallFragment.this.m55718Ba(strSubstring2, strSubstring);
                } else if (id2 == C8207R.id.btn_delete) {
                    if (!TopicRecycleBinOverallFragment.this.f49859K.isEmpty()) {
                        for (int i13 = 0; i13 < TopicRecycleBinOverallFragment.this.f49859K.size(); i13++) {
                            strSubstring = strSubstring + ((TopicFolder) TopicRecycleBinOverallFragment.this.f49859K.get(i13)).getdId() + ",";
                        }
                    }
                    if (!TopicRecycleBinOverallFragment.this.f49860L.isEmpty()) {
                        for (int i14 = 0; i14 < TopicRecycleBinOverallFragment.this.f49860L.size(); i14++) {
                            strSubstring = strSubstring + ((Topic) TopicRecycleBinOverallFragment.this.f49860L.get(i14)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    TopicRecycleBinOverallFragment.this.m55771cb(strSubstring);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$m */
    public class DialogInterfaceOnClickListenerC14457m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49928a;

        public DialogInterfaceOnClickListenerC14457m(final CustomerDialog val$cd) {
            this.f49928a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49928a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$m0 */
    public interface InterfaceC14458m0 {
        /* renamed from: a */
        void mo55839a(boolean isShow);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$n */
    public class DialogInterfaceOnClickListenerC14459n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49930a;

        public DialogInterfaceOnClickListenerC14459n(final Topic val$topic) {
            this.f49930a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (TopicRecycleBinOverallFragment.this.f49849A == 1) {
                TopicRecycleBinOverallFragment.this.m55829gb(this.f49930a);
            } else {
                TopicRecycleBinOverallFragment.this.m55779hb(this.f49930a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$o */
    public class C14460o implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49932a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$o$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, message).m23623s();
            }
        }

        public C14460o(final Attachment val$attachment) {
            this.f49932a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(TopicRecycleBinOverallFragment.this.f49858J).m39680s(TopicRecycleBinOverallFragment.this.f49858J, this.f49932a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$p */
    public class DialogInterfaceOnClickListenerC14461p implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49935a;

        public DialogInterfaceOnClickListenerC14461p(final CustomerDialog val$cd) {
            this.f49935a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49935a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$q */
    public class DialogInterfaceOnClickListenerC14462q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49937a;

        public DialogInterfaceOnClickListenerC14462q(final Topic val$topic) {
            this.f49937a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55732Ia(this.f49937a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$r */
    public class C14463r implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f49939a;

        public C14463r(final Topic val$topic) {
            this.f49939a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinOverallFragment.this.f49850B.size()) {
                        break;
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (this.f49939a.getId() == topic.getId()) {
                            TopicRecycleBinOverallFragment.this.f49850B.remove(topic);
                            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinOverallFragment.this.m55763Ya();
                EventBus.getDefault().post(new C40753p("all"));
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.m55810t9(TopicRecycleBinOverallFragment.this);
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$s */
    public class DialogInterfaceOnClickListenerC14464s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49941a;

        public DialogInterfaceOnClickListenerC14464s(final CustomerDialog val$cd) {
            this.f49941a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49941a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$t */
    public class DialogInterfaceOnClickListenerC14465t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f49943a;

        public DialogInterfaceOnClickListenerC14465t(final String val$resourceId) {
            this.f49943a = val$resourceId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinOverallFragment.this.m55734Ja(this.f49943a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$u */
    public class C14466u implements Observer<TData<String>> {
        public C14466u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                for (int i11 = 0; i11 < TopicRecycleBinOverallFragment.this.f49850B.size(); i11++) {
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (!TopicRecycleBinOverallFragment.this.f49860L.isEmpty()) {
                            for (int i12 = 0; i12 < TopicRecycleBinOverallFragment.this.f49860L.size(); i12++) {
                                if (((Topic) TopicRecycleBinOverallFragment.this.f49860L.get(i12)).getId() == topic.getId()) {
                                    TopicRecycleBinOverallFragment.this.f49850B.remove(topic);
                                }
                            }
                        }
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (!TopicRecycleBinOverallFragment.this.f49859K.isEmpty()) {
                            for (int i13 = 0; i13 < TopicRecycleBinOverallFragment.this.f49859K.size(); i13++) {
                                if (((TopicFolder) TopicRecycleBinOverallFragment.this.f49859K.get(i13)).getId() == topicFolder.getId()) {
                                    TopicRecycleBinOverallFragment.this.f49850B.remove(topicFolder);
                                }
                            }
                        }
                    }
                }
                TopicRecycleBinOverallFragment.this.f49883r = true;
                TopicRecycleBinOverallFragment.this.m55736Ka();
                if (TopicRecycleBinOverallFragment.this.f49886u != null) {
                    TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                }
                TopicRecycleBinOverallFragment.this.m55787kb(500);
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.this.f49856H -= TopicRecycleBinOverallFragment.this.f49857I;
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$v */
    public class C14467v implements AbsListView.OnScrollListener {
        public C14467v() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$w */
    public class C14468w implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f49947a;

        public C14468w(final Topic val$topic) {
            this.f49947a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinOverallFragment.this.f49850B.size()) {
                        break;
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (this.f49947a.getId() == topic.getId()) {
                            TopicRecycleBinOverallFragment.this.f49850B.remove(topic);
                            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinOverallFragment.this.m55763Ya();
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.m55810t9(TopicRecycleBinOverallFragment.this);
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$x */
    public class C14469x implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f49949a;

        public C14469x(final Topic val$topic) {
            this.f49949a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinOverallFragment.this.f49850B.size()) {
                        break;
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (this.f49949a.getId() == topic.getId()) {
                            TopicRecycleBinOverallFragment.this.f49850B.remove(topic);
                            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinOverallFragment.this.m55763Ya();
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$y */
    public class C14470y implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49951a;

        public C14470y(final TopicFolder val$topic) {
            this.f49951a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinOverallFragment.this.f49850B.size()) {
                        break;
                    }
                    if (TopicRecycleBinOverallFragment.this.f49850B.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinOverallFragment.this.f49850B.get(i11);
                        if (this.f49951a.getId() == topicFolder.getId()) {
                            TopicRecycleBinOverallFragment.this.f49850B.remove(topicFolder);
                            TopicRecycleBinOverallFragment.this.f49886u.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinOverallFragment.this.m55763Ya();
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinOverallFragment.this.f49856H <= 0) {
                    TopicRecycleBinOverallFragment.this.f49856H = 0;
                } else {
                    TopicRecycleBinOverallFragment.m55810t9(TopicRecycleBinOverallFragment.this);
                }
                TopicRecycleBinOverallFragment topicRecycleBinOverallFragment = TopicRecycleBinOverallFragment.this;
                topicRecycleBinOverallFragment.m55776fb(topicRecycleBinOverallFragment.f49856H);
                C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinOverallFragment.this.f49858J, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinOverallFragment$z */
    public class DialogInterfaceOnClickListenerC14471z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49953a;

        public DialogInterfaceOnClickListenerC14471z(final CustomerDialog val$cd) {
            this.f49953a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49953a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m55793mb(Topic topic) {
        Topic topic2;
        for (int i11 = 0; i11 < this.f49860L.size() && (topic2 = this.f49860L.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topic2.getUuid(), topic.getUuid())) {
                this.f49860L.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nb */
    public void m55796nb(TopicFolder topicFolder) {
        TopicFolder topicFolder2;
        for (int i11 = 0; i11 < this.f49859K.size() && (topicFolder2 = this.f49859K.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topicFolder2.getFolder_uuid(), topicFolder.getFolder_uuid())) {
                this.f49859K.remove(i11);
                return;
            }
        }
    }

    /* renamed from: Ua */
    public boolean m55827Ua(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m55718Ba(String resourceId, String topicResourceid) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14471z(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14434a0(topicResourceid, resourceId));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public boolean m55722Da(TopicFolder topicFolder) {
        Iterator<TopicFolder> it = this.f49859K.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (!C26117w.m106867s(next.getFolder_uuid()) && C26117w.m106852d(topicFolder.getFolder_uuid(), next.getFolder_uuid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public boolean m55724Ea(Topic selectTopic) {
        Iterator<Topic> it = this.f49860L.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (!C26117w.m106867s(selectTopic.getUuid()) && C26117w.m106852d(selectTopic.getUuid(), next.getUuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Fa */
    private void m55726Fa() {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getString(C8207R.string.note_recyclebin_clear_notice));
        customerDialog.m24869N(getString(C25727R.string.note_clear), new DialogInterfaceOnClickListenerC14446g0()).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ga */
    public void m55728Ga() {
        if (this.f49849A == 1) {
            this.f49890y = this.f49888w.m61690a(this.f49875j.getBbsid());
        } else {
            this.f49890y = this.f49888w.m61692c(this.f49875j.getBbsid());
        }
        this.f49890y.observe(this, new C14448h0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m55730Ha(TopicFolder folder) {
        LiveData<TData<String>> liveDataM61696g = this.f49888w.m61696g(this.f49875j.getBbsid(), folder.getdId() + "");
        this.f49890y = liveDataM61696g;
        liveDataM61696g.observe(this, new C14449i(folder));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m55732Ia(Topic topic) {
        LiveData<TData<String>> liveDataM61696g = this.f49888w.m61696g(this.f49875j.getBbsid(), topic.getdId() + "");
        this.f49890y = liveDataM61696g;
        liveDataM61696g.observe(this, new C14463r(topic));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ja */
    public void m55734Ja(String resourceId) {
        LiveData<TData<String>> liveDataM61696g = this.f49888w.m61696g(this.f49875j.getBbsid(), resourceId + "");
        this.f49890y = liveDataM61696g;
        liveDataM61696g.observe(this, new C14466u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m55736Ka() {
        ArrayList<Topic> arrayList = this.f49860L;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<TopicFolder> arrayList2 = this.f49859K;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m55784jb();
    }

    /* renamed from: Ma */
    private void m55740Ma(String bbsid, String lastValue) {
        LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61697h = this.f49888w.m61697h(bbsid, lastValue);
        this.f49889x = liveDataM61697h;
        liveDataM61697h.observe(getViewLifecycleOwner(), this.f49863O);
    }

    /* renamed from: Oa */
    private List<String> m55744Oa() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f49846V);
        arrayList.add(f49847W);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m55746Pa(String bbsid, String lastValue) {
        if (this.f49849A == 1) {
            m55748Qa(bbsid, lastValue);
        } else {
            if (this.f49891z == 2) {
                m55740Ma(bbsid, lastValue);
                return;
            }
            LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61701l = this.f49888w.m61701l(bbsid, lastValue);
            this.f49889x = liveDataM61701l;
            liveDataM61701l.observe(getViewLifecycleOwner(), this.f49863O);
        }
    }

    /* renamed from: Qa */
    private void m55748Qa(String bbsid, String lastValue) {
        LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61702m = this.f49888w.m61702m(bbsid, lastValue);
        this.f49889x = liveDataM61702m;
        liveDataM61702m.observe(getViewLifecycleOwner(), this.f49864P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public UserFlower m55750Ra(String puid) {
        C21127j c21127j = this.f49865Q;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* renamed from: Sa */
    private void m55752Sa() {
        this.f49874i.setOnItemClickListener(this);
        C14453k c14453k = null;
        this.f49871f.setOnClickListener(new ViewOnClickListenerC14456l0(this, c14453k));
        this.f49873h.setOnClickListener(new ViewOnClickListenerC14456l0(this, c14453k));
        this.f49872g.setOnClickListener(new ViewOnClickListenerC14456l0(this, c14453k));
        this.f49853E.setOnClickListener(new ViewOnClickListenerC14456l0(this, c14453k));
        this.f49854F.setOnClickListener(new ViewOnClickListenerC14456l0(this, c14453k));
        this.f49874i.setOnScrollListener(new C14467v());
        this.f49874i.setOnRefreshListener(new C14442e0());
    }

    /* renamed from: Wa */
    private boolean m55759Wa() {
        return this.f49860L.size() + this.f49859K.size() == this.f49850B.size();
    }

    /* renamed from: Xa */
    public static void m55761Xa(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) TopicRecycleBinOverallFragment.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m55763Ya() {
        this.f49874i.m107074y();
        if (!this.f49850B.isEmpty()) {
            this.f49882q.setVisibility(8);
            this.f49878m.postDelayed(new RunnableC14454k0(), 1000L);
        } else {
            this.f49874i.m107074y();
            this.f49873h.setVisibility(8);
            this.f49882q.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m55765Za() {
        if (this.f49865Q == null) {
            C21127j c21127j = new C21127j(this.f49858J, getActivity().getSupportLoaderManager());
            this.f49865Q = c21127j;
            c21127j.m83501h(new C14433a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m55767ab(TopicFolder folder) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14445g(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14447h(folder));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m55769bb(Topic topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14461p(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14462q(topic));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cb */
    public void m55771cb(String resourceId) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14464s(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14465t(resourceId));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: db */
    public void m55773db(String item) {
        if (!C26117w.m106852d(item, f49846V)) {
            if (C26117w.m106852d(item, f49847W)) {
                m55726Fa();
                return;
            }
            return;
        }
        Group group = this.f49875j;
        if (group != null) {
            group.setRecycleCount(this.f49856H);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f49875j);
        bundle.putString("topTitleText", getString(C8207R.string.common_batch_edit));
        if (this.f49849A == 1) {
            bundle.putInt("recycleType", 5);
        } else {
            bundle.putInt("recycleType", 1);
        }
        bundle.putBoolean("choiceModel", true);
        TopicRecycleBinActivity.m55633c7(this.f49858J, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m55779hb(Topic topic) {
        Group group = this.f49875j;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61705p = this.f49888w.m61705p(group.getBbsid(), topic.getdId() + "");
        this.f49890y = liveDataM61705p;
        liveDataM61705p.observe(this, new C14468w(topic));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ib */
    public void m55781ib(TopicFolder topic) {
        Group group = this.f49875j;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61706q = this.f49888w.m61706q(group.getBbsid(), topic.getdId() + "");
        this.f49890y = liveDataM61706q;
        liveDataM61706q.observe(this, new C14470y(topic));
    }

    private void initView(View view) {
        View viewFindViewById = view.findViewById(C8207R.id.titleBar);
        this.f49870e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49871f = (Button) view.findViewById(C8207R.id.btnLeft);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft2);
        this.f49872g = button;
        button.setTextColor(Color.parseColor("#0099ff"));
        if (this.f49851C) {
            this.f49872g.setVisibility(0);
        } else {
            this.f49872g.setVisibility(8);
        }
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f49873h = button2;
        button2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f49873h.setText("");
        this.f49873h.setBackgroundResource(C8207R.color.transparent);
        if (this.f49891z == 2 || this.f49851C) {
            this.f49873h.setVisibility(8);
        } else {
            this.f49873h.setVisibility(0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.operation_toolbar);
        this.f49852D = relativeLayout;
        if (this.f49851C) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
        this.f49853E = (Button) view.findViewById(C8207R.id.btn_delete);
        this.f49854F = (Button) view.findViewById(C8207R.id.btn_move);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.rvTopicFolder);
        this.f49874i = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f49874i.setFooterPaddingBottom((int) C6514d.m23592a(this.f49858J, 8.0f));
        this.f49874i.mo107119c();
        this.f49876k = view.findViewById(C8207R.id.pbWait);
        this.f49881p = (TextView) view.findViewById(C8207R.id.tvTitle);
        if (TextUtils.isEmpty(this.f49880o)) {
            this.f49881p.setText(getString(C8207R.string.common_batch_edit));
        } else {
            this.f49881p.setText(this.f49880o);
        }
        this.f49882q = (TextView) view.findViewById(C8207R.id.tv_clear_hint);
        this.f49850B = new ArrayList<>();
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = new TopicRootRecycleNewAdapter(this.f49858J);
        this.f49886u = topicRootRecycleNewAdapter;
        topicRootRecycleNewAdapter.m53964t(this.f49850B);
        this.f49886u.m53959o(this.f49851C);
        this.f49886u.m53966v(this.f49891z);
        this.f49886u.m53941B(this.f49849A);
        this.f49886u.m53965u(this.f49866R);
        this.f49886u.m53945F(this.f49860L);
        this.f49886u.m53944E(this.f49859K);
        this.f49874i.setAdapter((BaseAdapter) this.f49886u);
        m55784jb();
        this.f49874i.m107073x(true);
        this.f49874i.setLoadNextPageListener(new C14453k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public void m55784jb() {
        if (this.f49859K.isEmpty() && this.f49860L.isEmpty()) {
            this.f49854F.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f49854F.setBackgroundColor(0);
            this.f49853E.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f49853E.setBackgroundColor(0);
            m55807rb();
        } else {
            this.f49854F.setTextColor(-1);
            this.f49854F.setBackgroundColor(getResources().getColor(C8207R.color.color_3e9cfa));
            this.f49853E.setTextColor(-1);
            this.f49853E.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            m55804qb();
        }
        if (m55759Wa()) {
            this.f49872g.setText(getString(C8207R.string.ocr_clear));
        } else {
            this.f49872g.setText(getString(C8207R.string.ocr_select_all));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kb */
    public void m55787kb(int time) {
        this.f49878m.postDelayed(new RunnableC14440d0(), time);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lb */
    public void m55790lb(String bbsid, String lastValue) {
        this.f49861M = "";
        this.f49862N = false;
        ArrayList<Parcelable> arrayList = this.f49850B;
        if (arrayList != null && arrayList.size() > 0) {
            this.f49850B.clear();
        }
        this.f49874i.m107074y();
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = this.f49886u;
        if (topicRootRecycleNewAdapter != null) {
            topicRootRecycleNewAdapter.notifyDataSetChanged();
        }
        m55746Pa(bbsid, lastValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ob */
    public void m55799ob(final Attachment attachment) {
        C10365p.m39541a(this.f49858J, new C14460o(attachment));
    }

    /* renamed from: qb */
    private void m55804qb() {
        this.f49854F.setClickable(true);
        this.f49853E.setClickable(true);
    }

    /* renamed from: rb */
    private void m55807rb() {
        this.f49854F.setClickable(false);
        this.f49853E.setClickable(false);
    }

    /* renamed from: t9 */
    public static /* synthetic */ int m55810t9(TopicRecycleBinOverallFragment topicRecycleBinOverallFragment) {
        int i11 = topicRecycleBinOverallFragment.f49856H;
        topicRecycleBinOverallFragment.f49856H = i11 - 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m55818vb(TopicFolder folder) {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f49867S.getOrders());
        c16007e.m61921b(new C14437c(folder)).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_commen_del)).m61932i(getResources().getColor(C8207R.color.color_commen_del));
        c16007e.m61921b(new C14439d(folder)).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.color_333333));
        c16007e.m61925f(this.f49858J, this.f49874i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m55824ya(Topic topic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14457m(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14459n(topic));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m55826za(TopicFolder folder) {
        CustomerDialog customerDialog = new CustomerDialog(this.f49858J);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14441e(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14443f(folder));
        customerDialog.show();
    }

    /* renamed from: gb */
    public final void m55829gb(Topic topic) {
        Group group = this.f49875j;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61704o = this.f49888w.m61704o(group.getBbsid(), topic.getdId() + "");
        this.f49890y = liveDataM61704o;
        liveDataM61704o.observe(this, new C14469x(topic));
    }

    /* renamed from: j8 */
    public void m55830j8(String userPuId) {
        startActivityForResult(C24702w.m101054a(this.f49858J, userPuId), 65027);
    }

    public void notifyDataSetChanged() {
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = this.f49886u;
        if (topicRootRecycleNewAdapter != null) {
            topicRootRecycleNewAdapter.notifyDataSetChanged();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (!this.f49883r) {
            return true;
        }
        m55787kb(1200);
        return true;
    }

    /* renamed from: sb */
    public void m55832sb(InterfaceC14458m0 showMenuListener) {
        this.f49869U = showMenuListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m55716Aa(String resourceId, String resourceFolderId) {
        if (!TextUtils.isEmpty(resourceId)) {
            LiveData<TData<String>> liveDataM61705p = this.f49888w.m61705p(this.f49875j.getBbsid(), resourceId + "");
            this.f49890y = liveDataM61705p;
            liveDataM61705p.observe(this, new C14436b0(resourceFolderId));
            return;
        }
        m55720Ca(resourceFolderId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m55720Ca(String resourceId) {
        Group group;
        if (!TextUtils.isEmpty(resourceId) && (group = this.f49875j) != null) {
            LiveData<TData<String>> liveDataM61706q = this.f49888w.m61706q(group.getBbsid(), resourceId + "");
            this.f49890y = liveDataM61706q;
            liveDataM61706q.observe(this, new C14438c0());
        }
    }

    /* renamed from: La */
    private void m55738La(List<String> menus, Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType != 29 && attachmentType != 18 && attachmentType != 38 && attachmentType != 26) {
            return;
        }
        menus.add(getString(C8207R.string.save_to_cloud));
    }

    /* renamed from: Na */
    private boolean m55742Na() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49875j = (Group) arguments.getParcelable("group");
        this.f49855G = (CourseGroupClassItem) arguments.getParcelable("courseGroupClassInfo");
        this.f49880o = arguments.getString("topTitleText", "");
        this.f49891z = arguments.getInt("recycleType", 0);
        this.f49851C = arguments.getBoolean("choiceModel", false);
        this.f49849A = arguments.getInt("typeValue", 0);
        if (this.f49875j == null) {
            return false;
        }
        return true;
    }

    /* renamed from: Ta */
    private void m55754Ta() {
        Resources resources = getResources();
        f49846V = resources.getString(C8207R.string.menu_group_list_edit);
        f49847W = resources.getString(C8207R.string.pcenter_notes_clear_recyclebin);
    }

    /* renamed from: Va */
    private boolean m55757Va(Topic topic) {
        boolean z11;
        boolean z12;
        boolean zM106865q = C26117w.m106865q(topic.getTitle());
        boolean zM106865q2 = C26117w.m106865q(topic.getContent());
        if (topic.getContent_imgs() != null && !topic.getContent_imgs().isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (topic.getAttachment() != null && !topic.getAttachment().isEmpty()) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (zM106865q && zM106865q2 && z11 && !z12) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m55776fb(int count) {
        EventBus.getDefault().post(new C40753p("recycleCount", 0, count));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m55812tb(Attachment attachment, Topic topic) {
        if (topic.getGroup() == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this.f49858J, 1, sourceData, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public boolean m55815ub(View mItemView, View contentCover, View attachmentCover, final Topic topic, Attachment attachment) {
        OperationAuth operationAuth;
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        if (topic.getUserAuth() != null) {
            operationAuth = topic.getUserAuth().getOperationAuth();
        } else {
            operationAuth = null;
        }
        if (operationAuth == null) {
            operationAuth = new OperationAuth();
        }
        operationAuth.getTopSet();
        if (operationAuth.getAddTopicToFolder() == 1) {
            topic.isActiveTopic();
        }
        if (operationAuth.getAddTopicToFolder() == 1) {
            topic.isActiveTopic();
        }
        boolean zM55757Va = m55757Va(topic);
        ArrayList arrayList = new ArrayList();
        if (attachment == null) {
            arrayList.add(getString(C8207R.string.grouplist_Delete));
            arrayList.add(getString(C8207R.string.common_reback));
        } else {
            m55738La(arrayList, attachment);
            arrayList.add(getString(C8207R.string.grouplist_forward));
            contentCover = attachmentCover;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (attachment == null) {
            if (zM55757Va) {
                attachment = topic.getAttachment().get(0);
            } else if (topic.getGroup() != null) {
                attachment = C13449m.m51853n(topic);
            }
        }
        C10889k c10889k = new C10889k();
        c10889k.m41503c(this.f49858J, arrayList, new C14451j(attachment, topic));
        PopupWindow popupWindowM41502b = c10889k.m41502b();
        this.f49868T = popupWindowM41502b;
        popupWindowM41502b.setOnDismissListener(new C14455l(contentCover));
        contentCover.setVisibility(0);
        c10889k.m41505e(this.f49858J, mItemView);
        return true;
    }

    /* renamed from: eb */
    public void m55828eb(View pview) {
        List<String> listM55744Oa = m55744Oa();
        C2978c c2978c = new C2978c();
        c2978c.m4397b(this.f49858J, listM55744Oa);
        c2978c.m4409n(pview, 8388693, -C33961g.m137143a(getContext(), 4.0f), -C33961g.m137143a(getContext(), 12.0f));
        c2978c.m4405j(new C14444f0(c2978c));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f49858J = getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.activity_topic_recyclebin, container, false);
        EventBus.getDefault().register(this);
        this.f49888w = (TopicRecycleViewModel) new ViewModelProvider(this).get(TopicRecycleViewModel.class);
        if (!m55742Na()) {
            getActivity().finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        initView(viewInflate);
        m55752Sa();
        Group group = this.f49875j;
        if (group != null) {
            this.f49856H = group.getRecycleCount();
            m55746Pa(this.f49875j.getBbsid(), "");
        }
        m55754Ta();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
        NBSActionInstrumentation.onItemClickEnter(view, i11);
        NBSActionInstrumentation.onItemClickExit();
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        if (event.m165598a().equals(C40753p.f148410i)) {
            View view = this.f49876k;
            if (view != null) {
                view.setVisibility(0);
            }
            m55790lb(this.f49875j.getBbsid(), "");
        }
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

    /* renamed from: pb */
    public void m55831pb() {
        if (m55759Wa()) {
            this.f49860L.clear();
            this.f49859K.clear();
        } else if (this.f49850B.size() >= this.f49879n) {
            if (this.f49884s.size() >= this.f49879n) {
                this.f49859K.clear();
                for (int i11 = 0; i11 < this.f49884s.size(); i11++) {
                    if (i11 <= this.f49879n) {
                        this.f49859K.add(this.f49884s.get(i11));
                    }
                }
            } else {
                this.f49859K.clear();
                for (int i12 = 0; i12 < this.f49884s.size(); i12++) {
                    this.f49859K.add(this.f49884s.get(i12));
                }
                int size = this.f49879n - this.f49884s.size();
                this.f49860L.clear();
                for (int i13 = 0; i13 < this.f49885t.size(); i13++) {
                    if (i13 < size) {
                        this.f49860L.add(this.f49885t.get(i13));
                    }
                }
            }
            C6518a.m23606k(this.f49858J, getString(C8207R.string.group_choose_max_count, Integer.valueOf(this.f49879n))).m23623s();
        } else {
            this.f49860L.clear();
            this.f49859K.clear();
            this.f49860L.addAll(this.f49885t);
            this.f49859K.addAll(this.f49884s);
        }
        this.f49857I = this.f49860L.size() + this.f49859K.size();
        m55784jb();
        this.f49886u.notifyDataSetChanged();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
    }
}
