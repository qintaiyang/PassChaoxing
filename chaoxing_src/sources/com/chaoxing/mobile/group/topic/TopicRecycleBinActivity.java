package com.chaoxing.mobile.group.topic;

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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bi.C2978c;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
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
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1017vh.C40753p;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleBinActivity extends BaseActivity implements DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: N */
    public static final int f49741N = 20;

    /* renamed from: O */
    public static String f49742O = "批量编辑";

    /* renamed from: P */
    public static String f49743P = "清空回收站";

    /* renamed from: Q */
    public static final int f49744Q = 2;

    /* renamed from: A */
    public CourseGroupClassItem f49745A;

    /* renamed from: J */
    public C21127j f49754J;

    /* renamed from: M */
    public PopupWindow f49757M;

    /* renamed from: a */
    public Button f49758a;

    /* renamed from: b */
    public Button f49759b;

    /* renamed from: c */
    public Button f49760c;

    /* renamed from: d */
    public SwipeListView f49761d;

    /* renamed from: e */
    public Group f49762e;

    /* renamed from: f */
    public View f49763f;

    /* renamed from: k */
    public TextView f49768k;

    /* renamed from: l */
    public TextView f49769l;

    /* renamed from: p */
    public TopicRootRecycleNewAdapter f49773p;

    /* renamed from: r */
    public TopicRecycleViewModel f49775r;

    /* renamed from: s */
    public LiveData<C32518b<TData<TopicRecycleList>>> f49776s;

    /* renamed from: t */
    public LiveData<TData<String>> f49777t;

    /* renamed from: u */
    public int f49778u;

    /* renamed from: v */
    public ArrayList<Parcelable> f49779v;

    /* renamed from: w */
    public boolean f49780w;

    /* renamed from: x */
    public RelativeLayout f49781x;

    /* renamed from: y */
    public Button f49782y;

    /* renamed from: z */
    public Button f49783z;

    /* renamed from: g */
    public int f49764g = 0;

    /* renamed from: h */
    public Handler f49765h = new Handler();

    /* renamed from: i */
    public int f49766i = 100;

    /* renamed from: j */
    public String f49767j = "";

    /* renamed from: m */
    public boolean f49770m = false;

    /* renamed from: n */
    public ArrayList<TopicFolder> f49771n = new ArrayList<>();

    /* renamed from: o */
    public List<Topic> f49772o = new ArrayList();

    /* renamed from: q */
    public List<TopicRecycleInfo> f49774q = new ArrayList();

    /* renamed from: B */
    public int f49746B = 0;

    /* renamed from: C */
    public int f49747C = 0;

    /* renamed from: D */
    public ArrayList<TopicFolder> f49748D = new ArrayList<>();

    /* renamed from: E */
    public ArrayList<Topic> f49749E = new ArrayList<>();

    /* renamed from: F */
    public String f49750F = "";

    /* renamed from: G */
    public boolean f49751G = false;

    /* renamed from: H */
    public Observer f49752H = new C14413j0();

    /* renamed from: I */
    public Observer f49753I = new C14415k0();

    /* renamed from: K */
    public TopicRootRecycleNewAdapter.InterfaceC14043t f49755K = new C14398c();

    /* renamed from: L */
    public TopicReplyOrder f49756L = new TopicReplyOrder();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$a */
    public class RunnableC14394a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14394a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicRecycleBinActivity.this.f49761d.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$a0 */
    public class DialogInterfaceOnClickListenerC14395a0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f49784a;

        /* renamed from: b */
        public final /* synthetic */ String f49785b;

        public DialogInterfaceOnClickListenerC14395a0(final String val$topicResourceid, final String val$resourceId) {
            this.f49784a = val$topicResourceid;
            this.f49785b = val$resourceId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            if (TopicRecycleBinActivity.this.f49778u == 5) {
                TopicRecycleBinActivity.this.m55696o7(this.f49784a);
            } else {
                TopicRecycleBinActivity.this.m55703z6(this.f49784a, this.f49785b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$b */
    public class C14396b implements C21127j.b {
        public C14396b() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$b0 */
    public class C14397b0 implements Observer<TData<String>> {
        public C14397b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                TopicRecycleBinActivity.this.f49770m = true;
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.this.f49746B -= TopicRecycleBinActivity.this.f49747C;
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                TopicRecycleBinActivity.this.finish();
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$c */
    public class C14398c implements TopicRootRecycleNewAdapter.InterfaceC14043t {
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

        public C14398c() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: b */
        public void mo53973b(Topic topic) {
            if (CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0 c14108f0M54197h = C14108f0.m54197h();
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            c14108f0M54197h.m54219r(topicRecycleBinActivity, topicRecycleBinActivity.f49762e, topic, TopicRecycleBinActivity.this.f49771n, 0, true, 18, TopicRecycleBinActivity.this.f49745A, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: c */
        public void mo53974c(Topic topic) {
            if (CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0 c14108f0M54197h = C14108f0.m54197h();
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            c14108f0M54197h.m54219r(topicRecycleBinActivity, topicRecycleBinActivity.f49762e, topic, TopicRecycleBinActivity.this.f49771n, 0, true, 18, TopicRecycleBinActivity.this.f49745A, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: d */
        public boolean mo53975d(Topic item) {
            return TopicRecycleBinActivity.this.m55592D6(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: e */
        public boolean mo53976e() {
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            return topicRecycleBinActivity.m55688X6(topicRecycleBinActivity.f49762e);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: g */
        public void mo53978g(Topic topic, boolean isTopTopic, View pView) {
            if (CommonUtils.isFastClick(1000L) || TopicRecycleBinActivity.this.f49778u == 2) {
                return;
            }
            C14108f0 c14108f0M54197h = C14108f0.m54197h();
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            c14108f0M54197h.m54219r(topicRecycleBinActivity, topicRecycleBinActivity.f49762e, topic, TopicRecycleBinActivity.this.f49771n, 0, true, 18, TopicRecycleBinActivity.this.f49745A, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: i */
        public boolean mo53980i(TopicFolder item) {
            return TopicRecycleBinActivity.this.m55591C6(item);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: k */
        public void mo53982k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
            if (TopicRecycleBinActivity.this.f49780w || TopicRecycleBinActivity.this.f49778u == 2) {
                return;
            }
            TopicRecycleBinActivity.this.m55680K7(contentCover, contentCover, attachmentCover, topic, attachment);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: l */
        public void mo53983l(Topic topic) {
            if (CommonUtils.isFastClick(1000L)) {
                return;
            }
            C14108f0 c14108f0M54197h = C14108f0.m54197h();
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            c14108f0M54197h.m54219r(topicRecycleBinActivity, topicRecycleBinActivity.f49762e, topic, TopicRecycleBinActivity.this.f49771n, 0, true, 18, TopicRecycleBinActivity.this.f49745A, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: n */
        public boolean mo53985n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            if (TopicRecycleBinActivity.this.f49778u == 2 || TopicRecycleBinActivity.this.f49780w) {
                return false;
            }
            return TopicRecycleBinActivity.this.m55680K7(mItemView, contentCover, attachmentCover, topic, null);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: o */
        public void mo53986o(String userId) {
            TopicRecycleBinActivity.this.m55694j8(userId);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: q */
        public void mo53988q(Topic topic, TopicFolder topicFolder, boolean checked) {
            if (!checked) {
                if (topic != null) {
                    TopicRecycleBinActivity.this.m55671y7(topic);
                }
                if (topicFolder != null) {
                    TopicRecycleBinActivity.this.m55593D7(topicFolder);
                }
            } else if (TopicRecycleBinActivity.this.f49749E.size() + TopicRecycleBinActivity.this.f49748D.size() >= TopicRecycleBinActivity.this.f49766i) {
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                C6518a.m23606k(topicRecycleBinActivity, topicRecycleBinActivity.getString(C8207R.string.group_choose_max_count, Integer.valueOf(topicRecycleBinActivity.f49766i))).m23623s();
                return;
            } else {
                if (topic != null) {
                    TopicRecycleBinActivity.this.f49749E.add(topic);
                }
                if (topicFolder != null) {
                    TopicRecycleBinActivity.this.f49748D.add(topicFolder);
                }
            }
            TopicRecycleBinActivity topicRecycleBinActivity2 = TopicRecycleBinActivity.this;
            topicRecycleBinActivity2.f49747C = topicRecycleBinActivity2.f49749E.size() + TopicRecycleBinActivity.this.f49748D.size();
            TopicRecycleBinActivity.this.m55664u7();
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: u */
        public void mo53992u(TopicFolder folder, View pView) {
            if (TopicRecycleBinActivity.this.f49778u == 2) {
                return;
            }
            TopicRecycleBinActivity.this.m55681L7(folder);
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootRecycleNewAdapter.InterfaceC14043t
        /* renamed from: x */
        public UserFlower mo53995x(Topic topic) {
            return TopicRecycleBinActivity.this.m55687U6(topic.getCreate_puid());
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
            TopicRecycleBinActivity.this.notifyDataSetChanged();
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
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$c0 */
    public class C14399c0 implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f49790a;

        public C14399c0(final String val$resourceFolderId) {
            this.f49790a = val$resourceFolderId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                if (TextUtils.isEmpty(this.f49790a)) {
                    TopicRecycleBinActivity.this.f49770m = true;
                    EventBus.getDefault().post(new C40753p("all"));
                    EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                    if (TopicRecycleBinActivity.this.f49746B <= 0) {
                        TopicRecycleBinActivity.this.f49746B = 0;
                    } else {
                        TopicRecycleBinActivity.this.f49746B -= TopicRecycleBinActivity.this.f49747C;
                    }
                    TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                    topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                    TopicRecycleBinActivity.this.finish();
                    C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                    return;
                }
                TopicRecycleBinActivity.this.m55674B6(this.f49790a);
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$d */
    public class C14400d extends C16007e.e {

        /* renamed from: e */
        public final /* synthetic */ TopicFolder f49792e;

        public C14400d(final TopicFolder val$folder) {
            this.f49792e = val$folder;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.grouplist_Delete;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicRecycleBinActivity.this.f49756L.setOrders(0);
            TopicRecycleBinActivity.this.m55691g7(this.f49792e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$d0 */
    public class C14401d0 implements Observer<TData<String>> {
        public C14401d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                TopicRecycleBinActivity.this.f49770m = true;
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.this.f49746B -= TopicRecycleBinActivity.this.f49747C;
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                TopicRecycleBinActivity.this.finish();
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$e */
    public class C14402e extends C16007e.e {

        /* renamed from: e */
        public final /* synthetic */ TopicFolder f49795e;

        public C14402e(final TopicFolder val$folder) {
            this.f49795e = val$folder;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: d */
        public int mo53584d() {
            return C8207R.string.common_reback;
        }

        @Override // com.chaoxing.mobile.group.widget.C16007e.e
        /* renamed from: g */
        public void mo53585g(int id2, int type) {
            TopicRecycleBinActivity.this.f49756L.setOrders(0);
            TopicRecycleBinActivity.this.m55702y6(this.f49795e);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$e0 */
    public class RunnableC14403e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14403e0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EventBus.getDefault().post(new C40753p(C40753p.f148410i));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$f */
    public class DialogInterfaceOnClickListenerC14404f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49797a;

        public DialogInterfaceOnClickListenerC14404f(final CustomerDialog val$cd) {
            this.f49797a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49797a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$f0 */
    public class C14405f0 implements PullToRefreshListView.InterfaceC26152c {
        public C14405f0() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            topicRecycleBinActivity.m55701x7(topicRecycleBinActivity.f49762e.getBbsid(), "");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$g */
    public class DialogInterfaceOnClickListenerC14406g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49800a;

        public DialogInterfaceOnClickListenerC14406g(final TopicFolder val$folder) {
            this.f49800a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55698r7(this.f49800a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$g0 */
    public class C14407g0 implements C2978c.c {

        /* renamed from: a */
        public final /* synthetic */ C2978c f49802a;

        public C14407g0(final C2978c val$pwMenu) {
            this.f49802a = val$pwMenu;
        }

        @Override // bi.C2978c.c
        public void onClickItem(String item) {
            this.f49802a.m4401f();
            TopicRecycleBinActivity.this.m55646j7(item);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$h */
    public class DialogInterfaceOnClickListenerC14408h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49804a;

        public DialogInterfaceOnClickListenerC14408h(final CustomerDialog val$cd) {
            this.f49804a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49804a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$h0 */
    public class DialogInterfaceOnClickListenerC14409h0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14409h0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55597F6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$i */
    public class DialogInterfaceOnClickListenerC14410i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49807a;

        public DialogInterfaceOnClickListenerC14410i(final TopicFolder val$folder) {
            this.f49807a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55676G6(this.f49807a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$i0 */
    public class C14411i0 implements Observer<TData<String>> {
        public C14411i0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                if (TopicRecycleBinActivity.this.f49779v != null) {
                    TopicRecycleBinActivity.this.f49779v.clear();
                }
                if (TopicRecycleBinActivity.this.f49773p != null) {
                    TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                }
                if (TopicRecycleBinActivity.this.f49761d != null) {
                    TopicRecycleBinActivity.this.f49761d.m107125i();
                    TopicRecycleBinActivity.this.f49761d.m107074y();
                }
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycleCount", 0, 0));
                TopicRecycleBinActivity.this.f49760c.setVisibility(8);
                TopicRecycleBinActivity.this.f49763f.setVisibility(8);
                TopicRecycleBinActivity.this.f49769l.setVisibility(0);
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$j */
    public class C14412j implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49810a;

        public C14412j(final TopicFolder val$folder) {
            this.f49810a = val$folder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinActivity.this.f49779v.size()) {
                        break;
                    }
                    if (TopicRecycleBinActivity.this.f49779v.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinActivity.this.f49779v.get(i11);
                        if (this.f49810a.getId() == topicFolder.getId()) {
                            TopicRecycleBinActivity.this.f49779v.remove(topicFolder);
                            TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinActivity.this.m55690e7();
                EventBus.getDefault().post(new C40753p("all"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.m55632c6(TopicRecycleBinActivity.this);
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$j0 */
    public class C14413j0 implements Observer<C32518b<TData<TopicRecycleList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRecycleBinActivity.this.f49761d.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14413j0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicRecycleList>> topicListTData) {
            boolean z11;
            String[] strArrSplit;
            if (!topicListTData.m132375f() && topicListTData.f125855c != null) {
                TopicRecycleBinActivity.this.f49763f.setVisibility(8);
                TopicRecycleBinActivity.this.f49761d.m107125i();
                if (topicListTData.f125855c.getResult() == 1) {
                    TopicRecycleList data = topicListTData.f125855c.getData();
                    if (C26117w.m106867s(TopicRecycleBinActivity.this.f49750F)) {
                        if (TopicRecycleBinActivity.this.f49774q != null && TopicRecycleBinActivity.this.f49774q.size() > 0) {
                            TopicRecycleBinActivity.this.f49774q.clear();
                        }
                        if (TopicRecycleBinActivity.this.f49779v != null && TopicRecycleBinActivity.this.f49779v.size() > 0) {
                            TopicRecycleBinActivity.this.f49779v.clear();
                        }
                    }
                    TopicRecycleBinActivity.this.f49774q = data.getList();
                    if (TopicRecycleBinActivity.this.f49774q != null && TopicRecycleBinActivity.this.f49774q.size() > 0) {
                        TopicRecycleBinActivity.this.f49769l.setVisibility(8);
                        for (int i11 = 0; i11 < TopicRecycleBinActivity.this.f49774q.size(); i11++) {
                            TopicRecycleInfo topicRecycleInfo = (TopicRecycleInfo) TopicRecycleBinActivity.this.f49774q.get(i11);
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
                                TopicRecycleBinActivity.this.f49771n.add(topicFolder);
                                TopicRecycleBinActivity.this.f49779v.add(topicFolder);
                            } else if (TextUtils.equals(dataType, "topic") || TextUtils.equals(dataType, "invitation")) {
                                Topic topic = new Topic();
                                if (TopicRecycleBinActivity.this.f49778u == 2 && TextUtils.equals(topicRecycleInfo.getDataType(), "topic")) {
                                    topic.setClickable(true);
                                } else {
                                    topic.setClickable(false);
                                }
                                topic.setGroup(TopicRecycleBinActivity.this.f49762e);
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
                                TopicRecycleBinActivity.this.f49772o.add(topic);
                                TopicRecycleBinActivity.this.f49779v.add(topic);
                            }
                        }
                        if (TopicRecycleBinActivity.this.f49780w) {
                            TopicRecycleBinActivity.this.m55664u7();
                        }
                        TopicRecycleBinActivity.this.f49764g = data.getLastPage();
                        TopicRecycleBinActivity.this.f49750F = data.getLastValue();
                        TopicRecycleBinActivity.this.m55638f7();
                        TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                        TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                        if (topicRecycleBinActivity.f49764g == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        topicRecycleBinActivity.f49751G = z11;
                        if (TopicRecycleBinActivity.this.f49751G) {
                            TopicRecycleBinActivity.this.f49761d.setHasMoreData(false);
                        } else {
                            TopicRecycleBinActivity.this.f49761d.setHasMoreData(true);
                        }
                        if (!TopicRecycleBinActivity.this.f49779v.isEmpty()) {
                            TopicRecycleBinActivity.this.f49765h.postDelayed(new a(), 1000L);
                            return;
                        } else {
                            TopicRecycleBinActivity.this.f49761d.m107074y();
                            return;
                        }
                    }
                    if (TopicRecycleBinActivity.this.f49773p != null) {
                        TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                    }
                    TopicRecycleBinActivity.this.f49761d.m107074y();
                    TopicRecycleBinActivity.this.f49760c.setVisibility(8);
                    TopicRecycleBinActivity.this.f49769l.setVisibility(0);
                    if (TopicRecycleBinActivity.this.f49780w) {
                        TopicRecycleBinActivity.this.onBackPressed();
                        return;
                    }
                    return;
                }
                C6518a.m23606k(TopicRecycleBinActivity.this, topicListTData.f125855c.getErrorMsg() + "").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$k */
    public class C14414k implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C14414k() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
            topicRecycleBinActivity.m55685S6(topicRecycleBinActivity.f49762e.getBbsid(), TopicRecycleBinActivity.this.f49750F);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$k0 */
    public class C14415k0 implements Observer<C32518b<TData<TopicRecycleList>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$k0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicRecycleBinActivity.this.f49761d.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14415k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<TopicRecycleList>> topicListTData) {
            boolean z11;
            InvitationBean invitation;
            TopicFolderAndTopic topic;
            String[] strArrSplit;
            String[] strArrSplit2;
            if (!topicListTData.m132375f() && topicListTData.f125855c != null) {
                TopicRecycleBinActivity.this.f49763f.setVisibility(8);
                TopicRecycleBinActivity.this.f49761d.m107125i();
                if (topicListTData.f125855c.getResult() == 1) {
                    TopicRecycleList data = topicListTData.f125855c.getData();
                    if (C26117w.m106867s(TopicRecycleBinActivity.this.f49750F)) {
                        if (TopicRecycleBinActivity.this.f49774q != null && TopicRecycleBinActivity.this.f49774q.size() > 0) {
                            TopicRecycleBinActivity.this.f49774q.clear();
                        }
                        if (TopicRecycleBinActivity.this.f49779v != null && TopicRecycleBinActivity.this.f49779v.size() > 0) {
                            TopicRecycleBinActivity.this.f49779v.clear();
                        }
                    }
                    TopicRecycleBinActivity.this.f49774q = data.getList();
                    if (TopicRecycleBinActivity.this.f49774q != null && TopicRecycleBinActivity.this.f49774q.size() > 0) {
                        TopicRecycleBinActivity.this.f49769l.setVisibility(8);
                        for (int i11 = 0; i11 < TopicRecycleBinActivity.this.f49774q.size(); i11++) {
                            TopicRecycleInfo topicRecycleInfo = (TopicRecycleInfo) TopicRecycleBinActivity.this.f49774q.get(i11);
                            TopicFolderAndTopic content = topicRecycleInfo.getContent();
                            if (content != null) {
                                invitation = content.getInvitation();
                                topic = content.getTopic();
                            } else {
                                invitation = null;
                                topic = null;
                            }
                            if (TextUtils.equals(topicRecycleInfo.getDataType(), "invitation")) {
                                Topic topic2 = new Topic();
                                if (TopicRecycleBinActivity.this.f49778u == 2 && TextUtils.equals(topicRecycleInfo.getDataType(), "topic")) {
                                    topic2.setClickable(true);
                                } else {
                                    topic2.setClickable(false);
                                }
                                topic2.setGroup(TopicRecycleBinActivity.this.f49762e);
                                topic2.setReason(topicRecycleInfo.getReason());
                                topic2.setChoice(topic.getChoice());
                                topic2.setContent(topic.getContent());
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
                                topic2.setCreaterName(topic.getCreaterName());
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
                                topic2.setCreate_puid(topicRecycleInfo.getCreaterPuid());
                                topic2.setRemind(topic.getRemind());
                                topic2.setTags(topic.getTags());
                                topic2.setdId(topicRecycleInfo.getId().longValue());
                                topic2.setLabel(topic.getLabel());
                                if (topic2.getGroup() != null) {
                                    Attachment attachmentM51853n = C13449m.m51853n(topic2);
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(attachmentM51853n);
                                    topic2.setAttachment(arrayList2);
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
                                TopicRecycleBinActivity.this.f49772o.add(topic2);
                                TopicRecycleBinActivity.this.f49779v.add(topic2);
                            }
                        }
                        if (TopicRecycleBinActivity.this.f49780w) {
                            TopicRecycleBinActivity.this.m55664u7();
                        }
                        TopicRecycleBinActivity.this.f49764g = data.getLastPage();
                        TopicRecycleBinActivity.this.f49750F = data.getLastValue();
                        TopicRecycleBinActivity.this.m55638f7();
                        TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                        TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                        if (topicRecycleBinActivity.f49764g == 1) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        topicRecycleBinActivity.f49751G = z11;
                        if (TopicRecycleBinActivity.this.f49751G) {
                            TopicRecycleBinActivity.this.f49761d.setHasMoreData(false);
                        } else {
                            TopicRecycleBinActivity.this.f49761d.setHasMoreData(true);
                        }
                        if (!TopicRecycleBinActivity.this.f49779v.isEmpty()) {
                            TopicRecycleBinActivity.this.f49765h.postDelayed(new a(), 1000L);
                            return;
                        } else {
                            TopicRecycleBinActivity.this.f49761d.m107074y();
                            return;
                        }
                    }
                    if (TopicRecycleBinActivity.this.f49773p != null) {
                        TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                    }
                    TopicRecycleBinActivity.this.f49761d.m107074y();
                    TopicRecycleBinActivity.this.f49760c.setVisibility(8);
                    TopicRecycleBinActivity.this.f49769l.setVisibility(0);
                    if (TopicRecycleBinActivity.this.f49780w) {
                        TopicRecycleBinActivity.this.onBackPressed();
                        return;
                    }
                    return;
                }
                C6518a.m23606k(TopicRecycleBinActivity.this, topicListTData.f125855c.getErrorMsg() + "").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$l */
    public class C14416l implements C10889k.b {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49815a;

        /* renamed from: b */
        public final /* synthetic */ Topic f49816b;

        public C14416l(final Attachment val$finalAttachment, final Topic val$topic) {
            this.f49815a = val$finalAttachment;
            this.f49816b = val$topic;
        }

        @Override // com.chaoxing.mobile.common.C10889k.b
        /* renamed from: a */
        public void mo41506a(PopupWindow pw2, String option) {
            pw2.dismiss();
            if (C26117w.m106852d(TopicRecycleBinActivity.this.getString(C8207R.string.grouplist_forward), option)) {
                TopicRecycleBinActivity.this.m55678J7(this.f49815a, this.f49816b);
            }
            if (C26117w.m106852d(TopicRecycleBinActivity.this.getString(C8207R.string.save_to_cloud), option)) {
                TopicRecycleBinActivity.this.m55595E7(this.f49815a);
            } else if (C26117w.m106852d(option, TopicRecycleBinActivity.this.getString(C8207R.string.grouplist_Delete))) {
                TopicRecycleBinActivity.this.m55692h7(this.f49816b);
            } else if (C26117w.m106852d(option, TopicRecycleBinActivity.this.getString(C8207R.string.common_reback))) {
                TopicRecycleBinActivity.this.m55700x6(this.f49816b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$l0 */
    public class RunnableC14417l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14417l0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicRecycleBinActivity.this.f49761d.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$m */
    public class C14418m implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f49818a;

        public C14418m(final View val$cover) {
            this.f49818a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f49818a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$m0 */
    public class ViewOnClickListenerC14419m0 implements View.OnClickListener {
        public ViewOnClickListenerC14419m0() {
        }

        public /* synthetic */ ViewOnClickListenerC14419m0(TopicRecycleBinActivity topicRecycleBinActivity, C14414k c14414k) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft2) {
                TopicRecycleBinActivity.this.m55598F7();
            } else if (id2 == C8207R.id.btnLeft) {
                TopicRecycleBinActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                TopicRecycleBinActivity.this.m55648k7();
            } else if (id2 != C8207R.id.viewReload) {
                String strSubstring = "";
                if (id2 == C8207R.id.btn_move) {
                    String strSubstring2 = "";
                    if (!TopicRecycleBinActivity.this.f49748D.isEmpty()) {
                        for (int i11 = 0; i11 < TopicRecycleBinActivity.this.f49748D.size(); i11++) {
                            strSubstring2 = strSubstring2 + ((TopicFolder) TopicRecycleBinActivity.this.f49748D.get(i11)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring2)) {
                        strSubstring2 = strSubstring2.substring(0, strSubstring2.length() - 1);
                    }
                    if (!TopicRecycleBinActivity.this.f49749E.isEmpty()) {
                        for (int i12 = 0; i12 < TopicRecycleBinActivity.this.f49749E.size(); i12++) {
                            strSubstring = strSubstring + ((Topic) TopicRecycleBinActivity.this.f49749E.get(i12)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    TopicRecycleBinActivity.this.m55673A6(strSubstring2, strSubstring);
                } else if (id2 == C8207R.id.btn_delete) {
                    if (!TopicRecycleBinActivity.this.f49748D.isEmpty()) {
                        for (int i13 = 0; i13 < TopicRecycleBinActivity.this.f49748D.size(); i13++) {
                            strSubstring = strSubstring + ((TopicFolder) TopicRecycleBinActivity.this.f49748D.get(i13)).getdId() + ",";
                        }
                    }
                    if (!TopicRecycleBinActivity.this.f49749E.isEmpty()) {
                        for (int i14 = 0; i14 < TopicRecycleBinActivity.this.f49749E.size(); i14++) {
                            strSubstring = strSubstring + ((Topic) TopicRecycleBinActivity.this.f49749E.get(i14)).getdId() + ",";
                        }
                    }
                    if (!TextUtils.isEmpty(strSubstring)) {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    TopicRecycleBinActivity.this.m55693i7(strSubstring);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$n */
    public class DialogInterfaceOnClickListenerC14420n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49821a;

        public DialogInterfaceOnClickListenerC14420n(final CustomerDialog val$cd) {
            this.f49821a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49821a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$o */
    public class DialogInterfaceOnClickListenerC14421o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49823a;

        public DialogInterfaceOnClickListenerC14421o(final Topic val$topic) {
            this.f49823a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55697p7(this.f49823a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$p */
    public class C14422p implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Attachment f49825a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$p$a */
        public class a implements C10400s.h0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
            /* renamed from: a */
            public void mo34947a(int code, String message) {
                C6518a.m23606k(TopicRecycleBinActivity.this, message).m23623s();
            }
        }

        public C14422p(final Attachment val$attachment) {
            this.f49825a = val$attachment;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C10400s.m39658n(TopicRecycleBinActivity.this).m39680s(TopicRecycleBinActivity.this, this.f49825a, chooseFolder, rootFolder, new a());
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$q */
    public class DialogInterfaceOnClickListenerC14423q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49828a;

        public DialogInterfaceOnClickListenerC14423q(final CustomerDialog val$cd) {
            this.f49828a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49828a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$r */
    public class DialogInterfaceOnClickListenerC14424r implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic f49830a;

        public DialogInterfaceOnClickListenerC14424r(final Topic val$topic) {
            this.f49830a = val$topic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55677H6(this.f49830a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$s */
    public class C14425s implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f49832a;

        public C14425s(final Topic val$topic) {
            this.f49832a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinActivity.this.f49779v.size()) {
                        break;
                    }
                    if (TopicRecycleBinActivity.this.f49779v.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinActivity.this.f49779v.get(i11);
                        if (this.f49832a.getId() == topic.getId()) {
                            TopicRecycleBinActivity.this.f49779v.remove(topic);
                            TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinActivity.this.m55690e7();
                EventBus.getDefault().post(new C40753p("all"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.m55632c6(TopicRecycleBinActivity.this);
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$t */
    public class DialogInterfaceOnClickListenerC14426t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49834a;

        public DialogInterfaceOnClickListenerC14426t(final CustomerDialog val$cd) {
            this.f49834a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49834a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$u */
    public class DialogInterfaceOnClickListenerC14427u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f49836a;

        public DialogInterfaceOnClickListenerC14427u(final String val$resourceId) {
            this.f49836a = val$resourceId;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicRecycleBinActivity.this.m55679K6(this.f49836a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$v */
    public class C14428v implements AbsListView.OnScrollListener {
        public C14428v() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$w */
    public class C14429w implements Observer<TData<String>> {
        public C14429w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                TopicRecycleBinActivity.this.f49770m = true;
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.this.f49746B -= TopicRecycleBinActivity.this.f49747C;
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                TopicRecycleBinActivity.this.finish();
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$x */
    public class C14430x implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ Topic f49840a;

        public C14430x(final Topic val$topic) {
            this.f49840a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinActivity.this.f49779v.size()) {
                        break;
                    }
                    if (TopicRecycleBinActivity.this.f49779v.get(i11) instanceof Topic) {
                        Topic topic = (Topic) TopicRecycleBinActivity.this.f49779v.get(i11);
                        if (this.f49840a.getId() == topic.getId()) {
                            TopicRecycleBinActivity.this.f49779v.remove(topic);
                            TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinActivity.this.m55690e7();
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.m55632c6(TopicRecycleBinActivity.this);
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$y */
    public class C14431y implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49842a;

        public C14431y(final TopicFolder val$topic) {
            this.f49842a = val$topic;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= TopicRecycleBinActivity.this.f49779v.size()) {
                        break;
                    }
                    if (TopicRecycleBinActivity.this.f49779v.get(i11) instanceof TopicFolder) {
                        TopicFolder topicFolder = (TopicFolder) TopicRecycleBinActivity.this.f49779v.get(i11);
                        if (this.f49842a.getId() == topicFolder.getId()) {
                            TopicRecycleBinActivity.this.f49779v.remove(topicFolder);
                            TopicRecycleBinActivity.this.f49773p.notifyDataSetChanged();
                            break;
                        }
                    }
                    i11++;
                }
                TopicRecycleBinActivity.this.m55690e7();
                EventBus.getDefault().post(new C40753p("all"));
                EventBus.getDefault().post(new C40753p("recycle_recovery_list"));
                if (TopicRecycleBinActivity.this.f49746B <= 0) {
                    TopicRecycleBinActivity.this.f49746B = 0;
                } else {
                    TopicRecycleBinActivity.m55632c6(TopicRecycleBinActivity.this);
                }
                TopicRecycleBinActivity topicRecycleBinActivity = TopicRecycleBinActivity.this;
                topicRecycleBinActivity.m55695m7(topicRecycleBinActivity.f49746B);
                C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getMsg()).m23623s();
                return;
            }
            C6518a.m23606k(TopicRecycleBinActivity.this, stringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.TopicRecycleBinActivity$z */
    public class DialogInterfaceOnClickListenerC14432z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49844a;

        public DialogInterfaceOnClickListenerC14432z(final CustomerDialog val$cd) {
            this.f49844a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49844a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D7 */
    public void m55593D7(TopicFolder topicFolder) {
        TopicFolder topicFolder2;
        for (int i11 = 0; i11 < this.f49748D.size() && (topicFolder2 = this.f49748D.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topicFolder2.getFolder_uuid(), topicFolder.getFolder_uuid())) {
                this.f49748D.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y7 */
    public void m55671y7(Topic topic) {
        Topic topic2;
        for (int i11 = 0; i11 < this.f49749E.size() && (topic2 = this.f49749E.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topic2.getUuid(), topic.getUuid())) {
                this.f49749E.remove(i11);
                return;
            }
        }
    }

    /* renamed from: M6 */
    public final void m55682M6(long id2, int type) {
        int i11 = 0;
        if (type == 1) {
            List<Topic> list = this.f49772o;
            if (list == null || list.isEmpty()) {
                return;
            }
            while (i11 < this.f49772o.size()) {
                Topic topic = this.f49772o.get(i11);
                if (id2 == topic.getId()) {
                    this.f49772o.remove(topic);
                    return;
                }
                i11++;
            }
            return;
        }
        ArrayList<TopicFolder> arrayList = this.f49771n;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        while (i11 < this.f49771n.size()) {
            TopicFolder topicFolder = this.f49771n.get(i11);
            if (id2 == topicFolder.getId()) {
                this.f49771n.remove(topicFolder);
                return;
            }
            i11++;
        }
    }

    /* renamed from: X6 */
    public boolean m55688X6(Group group) {
        return group != null && group.getDeptId() == 10000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C6 */
    public boolean m55591C6(TopicFolder topicFolder) {
        Iterator<TopicFolder> it = this.f49748D.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (!C26117w.m106867s(next.getFolder_uuid()) && C26117w.m106852d(topicFolder.getFolder_uuid(), next.getFolder_uuid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D6 */
    public boolean m55592D6(Topic selectTopic) {
        Iterator<Topic> it = this.f49749E.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (!C26117w.m106867s(selectTopic.getUuid()) && C26117w.m106852d(selectTopic.getUuid(), next.getUuid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m55595E7(final Attachment attachment) {
        C10365p.m39541a(this, new C14422p(attachment));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F6 */
    public void m55597F6() {
        if (this.f49778u == 5) {
            this.f49777t = this.f49775r.m61690a(this.f49762e.getBbsid());
        } else {
            this.f49777t = this.f49775r.m61692c(this.f49762e.getBbsid());
        }
        this.f49777t.observe(this, new C14411i0());
    }

    /* renamed from: G7 */
    private void m55600G7() {
        this.f49783z.setClickable(true);
        this.f49782y.setClickable(true);
    }

    /* renamed from: I7 */
    private void m55603I7() {
        this.f49783z.setClickable(false);
        this.f49782y.setClickable(false);
    }

    /* renamed from: L6 */
    private void m55607L6() {
        ArrayList<Topic> arrayList = this.f49749E;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<TopicFolder> arrayList2 = this.f49748D;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        m55664u7();
    }

    /* renamed from: R6 */
    private List<String> m55612R6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(f49742O);
        arrayList.add(f49743P);
        return arrayList;
    }

    /* renamed from: V6 */
    private void m55618V6() {
        this.f49761d.setOnItemClickListener(this);
        C14414k c14414k = null;
        this.f49758a.setOnClickListener(new ViewOnClickListenerC14419m0(this, c14414k));
        this.f49760c.setOnClickListener(new ViewOnClickListenerC14419m0(this, c14414k));
        this.f49759b.setOnClickListener(new ViewOnClickListenerC14419m0(this, c14414k));
        this.f49782y.setOnClickListener(new ViewOnClickListenerC14419m0(this, c14414k));
        this.f49783z.setOnClickListener(new ViewOnClickListenerC14419m0(this, c14414k));
        this.f49761d.setOnScrollListener(new C14428v());
        this.f49761d.setOnRefreshListener(new C14405f0());
    }

    /* renamed from: Z6 */
    private boolean m55626Z6() {
        return this.f49749E.size() + this.f49748D.size() == this.f49779v.size();
    }

    /* renamed from: c6 */
    public static /* synthetic */ int m55632c6(TopicRecycleBinActivity topicRecycleBinActivity) {
        int i11 = topicRecycleBinActivity.f49746B;
        topicRecycleBinActivity.f49746B = i11 - 1;
        return i11;
    }

    /* renamed from: c7 */
    public static void m55633c7(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) TopicRecycleBinActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f7 */
    public void m55638f7() {
        if (this.f49754J == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f49754J = c21127j;
            c21127j.m83501h(new C14396b());
        }
    }

    private void initView() {
        this.f49758a = (Button) findViewById(C8207R.id.btnLeft);
        Button button = (Button) findViewById(C8207R.id.btnLeft2);
        this.f49759b = button;
        button.setTextColor(Color.parseColor("#0099ff"));
        if (this.f49780w) {
            this.f49759b.setVisibility(0);
        } else {
            this.f49759b.setVisibility(8);
        }
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f49760c = button2;
        button2.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f49760c.setText("");
        this.f49760c.setBackgroundResource(C8207R.color.transparent);
        if (this.f49778u == 2 || this.f49780w) {
            this.f49760c.setVisibility(8);
        } else {
            this.f49760c.setVisibility(0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.operation_toolbar);
        this.f49781x = relativeLayout;
        if (this.f49780w) {
            relativeLayout.setVisibility(0);
        } else {
            relativeLayout.setVisibility(8);
        }
        this.f49782y = (Button) findViewById(C8207R.id.btn_delete);
        this.f49783z = (Button) findViewById(C8207R.id.btn_move);
        SwipeListView swipeListView = (SwipeListView) findViewById(C8207R.id.rvTopicFolder);
        this.f49761d = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f49761d.setFooterPaddingBottom((int) C6514d.m23592a(this, 8.0f));
        this.f49761d.mo107119c();
        this.f49763f = findViewById(C8207R.id.pbWait);
        this.f49768k = (TextView) findViewById(C8207R.id.tvTitle);
        if (TextUtils.isEmpty(this.f49767j)) {
            this.f49768k.setText(getString(C8207R.string.common_batch_edit));
        } else {
            this.f49768k.setText(this.f49767j);
        }
        this.f49769l = (TextView) findViewById(C8207R.id.tv_clear_hint);
        this.f49779v = new ArrayList<>();
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = new TopicRootRecycleNewAdapter(this);
        this.f49773p = topicRootRecycleNewAdapter;
        topicRootRecycleNewAdapter.m53964t(this.f49779v);
        this.f49773p.m53959o(this.f49780w);
        this.f49773p.m53966v(this.f49778u);
        this.f49773p.m53965u(this.f49755K);
        this.f49773p.m53945F(this.f49749E);
        this.f49773p.m53944E(this.f49748D);
        this.f49761d.setAdapter((BaseAdapter) this.f49773p);
        m55664u7();
        this.f49761d.m107073x(true);
        this.f49761d.setLoadNextPageListener(new C14414k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j7 */
    public void m55646j7(String item) {
        if (!C26117w.m106852d(item, f49742O)) {
            if (C26117w.m106852d(item, f49743P)) {
                m55675E6();
                return;
            }
            return;
        }
        Group group = this.f49762e;
        if (group != null) {
            group.setRecycleCount(this.f49746B);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", this.f49762e);
        bundle.putString("topTitleText", getString(C8207R.string.common_batch_edit));
        bundle.putInt("recycleType", 1);
        bundle.putBoolean("choiceModel", true);
        m55633c7(this, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u7 */
    public void m55664u7() {
        if (this.f49748D.isEmpty() && this.f49749E.isEmpty()) {
            this.f49783z.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f49783z.setBackgroundColor(0);
            this.f49782y.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f49782y.setBackgroundColor(0);
            m55603I7();
        } else {
            this.f49783z.setTextColor(-1);
            this.f49783z.setBackgroundColor(getResources().getColor(C8207R.color.color_3e9cfa));
            this.f49782y.setTextColor(-1);
            this.f49782y.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            m55600G7();
        }
        if (m55626Z6()) {
            this.f49759b.setText(getString(C8207R.string.ocr_clear));
        } else {
            this.f49759b.setText(getString(C8207R.string.ocr_select_all));
        }
    }

    /* renamed from: A6 */
    public final void m55673A6(String resourceId, String topicResourceid) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14432z(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14395a0(topicResourceid, resourceId));
        customerDialog.show();
    }

    /* renamed from: E6 */
    public final void m55675E6() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getString(C8207R.string.note_recyclebin_clear_notice));
        customerDialog.m24869N(getString(C25727R.string.note_clear), new DialogInterfaceOnClickListenerC14409h0()).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: G6 */
    public final void m55676G6(TopicFolder folder) {
        LiveData<TData<String>> liveDataM61696g = this.f49775r.m61696g(this.f49762e.getBbsid(), folder.getdId() + "");
        this.f49777t = liveDataM61696g;
        liveDataM61696g.observe(this, new C14412j(folder));
    }

    /* renamed from: H6 */
    public final void m55677H6(Topic topic) {
        LiveData<TData<String>> liveDataM61696g = this.f49775r.m61696g(this.f49762e.getBbsid(), topic.getdId() + "");
        this.f49777t = liveDataM61696g;
        liveDataM61696g.observe(this, new C14425s(topic));
    }

    /* renamed from: K6 */
    public final void m55679K6(String resourceId) {
        LiveData<TData<String>> liveDataM61696g = this.f49775r.m61696g(this.f49762e.getBbsid(), resourceId + "");
        this.f49777t = liveDataM61696g;
        liveDataM61696g.observe(this, new C14429w());
    }

    /* renamed from: L7 */
    public final void m55681L7(TopicFolder folder) {
        C16007e c16007e = new C16007e();
        c16007e.m61922c(this.f49756L.getOrders());
        c16007e.m61921b(new C14400d(folder)).m61926a(0).m61931h(getResources().getColor(C8207R.color.color_commen_del)).m61932i(getResources().getColor(C8207R.color.color_commen_del));
        c16007e.m61921b(new C14402e(folder)).m61926a(1).m61931h(getResources().getColor(C8207R.color.color_333333)).m61932i(getResources().getColor(C8207R.color.color_333333));
        c16007e.m61925f(this, this.f49761d);
    }

    /* renamed from: P6 */
    public final void m55684P6(String bbsid, String lastValue) {
        LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61697h = this.f49775r.m61697h(bbsid, lastValue);
        this.f49776s = liveDataM61697h;
        liveDataM61697h.observe(this, this.f49752H);
    }

    /* renamed from: S6 */
    public final void m55685S6(String bbsid, String lastValue) {
        int i11 = this.f49778u;
        if (i11 == 5) {
            m55686T6(bbsid, lastValue);
        } else {
            if (i11 == 2) {
                m55684P6(bbsid, lastValue);
                return;
            }
            LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61701l = this.f49775r.m61701l(bbsid, lastValue);
            this.f49776s = liveDataM61701l;
            liveDataM61701l.observe(this, this.f49752H);
        }
    }

    /* renamed from: T6 */
    public final void m55686T6(String bbsid, String lastValue) {
        LiveData<C32518b<TData<TopicRecycleList>>> liveDataM61702m = this.f49775r.m61702m(bbsid, lastValue);
        this.f49776s = liveDataM61702m;
        liveDataM61702m.observe(this, this.f49753I);
    }

    /* renamed from: U6 */
    public final UserFlower m55687U6(String puid) {
        C21127j c21127j = this.f49754J;
        if (c21127j == null) {
            return null;
        }
        return c21127j.m83497d(puid);
    }

    /* renamed from: e7 */
    public final void m55690e7() {
        this.f49761d.m107074y();
        if (!this.f49779v.isEmpty()) {
            this.f49769l.setVisibility(8);
            this.f49765h.postDelayed(new RunnableC14417l0(), 1000L);
        } else {
            this.f49765h.postDelayed(new RunnableC14394a(), 1000L);
            this.f49760c.setVisibility(8);
            this.f49769l.setVisibility(0);
        }
    }

    /* renamed from: g7 */
    public final void m55691g7(TopicFolder folder) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14408h(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14410i(folder));
        customerDialog.show();
    }

    /* renamed from: h7 */
    public final void m55692h7(Topic topic) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14423q(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14424r(topic));
        customerDialog.show();
    }

    /* renamed from: i7 */
    public final void m55693i7(String resourceId) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_delete_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14426t(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.topiclist_code_Delete), new DialogInterfaceOnClickListenerC14427u(resourceId));
        customerDialog.show();
    }

    public void notifyDataSetChanged() {
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = this.f49773p;
        if (topicRootRecycleNewAdapter != null) {
            topicRootRecycleNewAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: o7 */
    public final void m55696o7(String resIds) {
        Group group = this.f49762e;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61704o = this.f49775r.m61704o(group.getBbsid(), resIds + "");
        this.f49777t = liveDataM61704o;
        liveDataM61704o.observe(this, new C14397b0());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f49770m) {
            m55699v7(210);
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /* renamed from: p7 */
    public final void m55697p7(Topic topic) {
        Group group = this.f49762e;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61705p = this.f49775r.m61705p(group.getBbsid(), topic.getdId() + "");
        this.f49777t = liveDataM61705p;
        liveDataM61705p.observe(this, new C14430x(topic));
    }

    /* renamed from: r7 */
    public final void m55698r7(TopicFolder topic) {
        Group group = this.f49762e;
        if (group == null) {
            return;
        }
        LiveData<TData<String>> liveDataM61706q = this.f49775r.m61706q(group.getBbsid(), topic.getdId() + "");
        this.f49777t = liveDataM61706q;
        liveDataM61706q.observe(this, new C14431y(topic));
    }

    /* renamed from: v7 */
    public final void m55699v7(int time) {
        this.f49765h.postDelayed(new RunnableC14403e0(), time);
    }

    /* renamed from: x6 */
    public final void m55700x6(Topic topic) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14420n(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14421o(topic));
        customerDialog.show();
    }

    /* renamed from: x7 */
    public final void m55701x7(String bbsid, String lastValue) {
        this.f49750F = "";
        this.f49751G = false;
        ArrayList<Parcelable> arrayList = this.f49779v;
        if (arrayList != null && arrayList.size() > 0) {
            this.f49779v.clear();
        }
        this.f49761d.m107074y();
        TopicRootRecycleNewAdapter topicRootRecycleNewAdapter = this.f49773p;
        if (topicRootRecycleNewAdapter != null) {
            topicRootRecycleNewAdapter.notifyDataSetChanged();
        }
        m55685S6(bbsid, lastValue);
    }

    /* renamed from: y6 */
    public final void m55702y6(TopicFolder folder) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.topic_recover_remind_));
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14404f(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.common_reback), new DialogInterfaceOnClickListenerC14406g(folder));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F7 */
    public void m55598F7() {
        if (m55626Z6()) {
            this.f49749E.clear();
            this.f49748D.clear();
        } else if (this.f49779v.size() >= this.f49766i) {
            if (this.f49771n.size() >= this.f49766i) {
                this.f49748D.clear();
                for (int i11 = 0; i11 < this.f49771n.size(); i11++) {
                    if (i11 <= this.f49766i) {
                        this.f49748D.add(this.f49771n.get(i11));
                    }
                }
            } else {
                this.f49748D.clear();
                for (int i12 = 0; i12 < this.f49771n.size(); i12++) {
                    this.f49748D.add(this.f49771n.get(i12));
                }
                int size = this.f49766i - this.f49771n.size();
                this.f49749E.clear();
                for (int i13 = 0; i13 < this.f49772o.size(); i13++) {
                    if (i13 < size) {
                        this.f49749E.add(this.f49772o.get(i13));
                    }
                }
            }
            C6518a.m23606k(this, getString(C8207R.string.group_choose_max_count, Integer.valueOf(this.f49766i))).m23623s();
        } else {
            this.f49749E.clear();
            this.f49748D.clear();
            this.f49749E.addAll(this.f49772o);
            this.f49748D.addAll(this.f49771n);
        }
        this.f49747C = this.f49749E.size() + this.f49748D.size();
        m55664u7();
        this.f49773p.notifyDataSetChanged();
    }

    /* renamed from: Q6 */
    private boolean m55610Q6() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f49762e = (Group) extras.getParcelable("group");
        this.f49745A = (CourseGroupClassItem) extras.getParcelable("courseGroupClassInfo");
        this.f49767j = extras.getString("topTitleText", "");
        this.f49778u = extras.getInt("recycleType", 0);
        this.f49780w = extras.getBoolean("choiceModel", false);
        if (this.f49762e == null) {
            return false;
        }
        return true;
    }

    /* renamed from: W6 */
    private void m55621W6() {
        Resources resources = getResources();
        f49742O = resources.getString(C8207R.string.menu_group_list_edit);
        f49743P = resources.getString(C8207R.string.pcenter_notes_clear_recyclebin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k7 */
    public void m55648k7() {
        List<String> listM55612R6 = m55612R6();
        C2978c c2978c = new C2978c();
        c2978c.m4397b(this, listM55612R6);
        c2978c.m4407l(this.f49760c, 53);
        c2978c.m4405j(new C14407g0(c2978c));
    }

    /* renamed from: B6 */
    public final void m55674B6(String resourceId) {
        Group group;
        if (!TextUtils.isEmpty(resourceId) && (group = this.f49762e) != null) {
            LiveData<TData<String>> liveDataM61706q = this.f49775r.m61706q(group.getBbsid(), resourceId + "");
            this.f49777t = liveDataM61706q;
            liveDataM61706q.observe(this, new C14401d0());
        }
    }

    /* renamed from: J7 */
    public final void m55678J7(Attachment attachment, Topic topic) {
        if (topic.getGroup() == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(topic);
        ArrayList arrayList = new ArrayList();
        arrayList.add(attachment);
        C13449m.m51820J(this, 1, sourceData, arrayList);
    }

    /* renamed from: K7 */
    public final boolean m55680K7(View mItemView, View contentCover, View attachmentCover, final Topic topic, Attachment attachment) {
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
        boolean zM55689Y6 = m55689Y6(topic);
        ArrayList arrayList = new ArrayList();
        if (attachment == null) {
            arrayList.add(getString(C8207R.string.grouplist_Delete));
            arrayList.add(getString(C8207R.string.common_reback));
        } else {
            m55683N6(arrayList, attachment);
            arrayList.add(getString(C8207R.string.grouplist_forward));
            contentCover = attachmentCover;
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (attachment == null) {
            if (zM55689Y6) {
                attachment = topic.getAttachment().get(0);
            } else if (topic.getGroup() != null) {
                attachment = C13449m.m51853n(topic);
            }
        }
        C10889k c10889k = new C10889k();
        c10889k.m41503c(this, arrayList, new C14416l(attachment, topic));
        PopupWindow popupWindowM41502b = c10889k.m41502b();
        this.f49757M = popupWindowM41502b;
        popupWindowM41502b.setOnDismissListener(new C14418m(contentCover));
        contentCover.setVisibility(0);
        c10889k.m41505e(this, mItemView);
        return true;
    }

    /* renamed from: N6 */
    public final void m55683N6(List<String> menus, Attachment attachment) {
        int attachmentType = attachment.getAttachmentType();
        if (!C39327a.f143039q) {
            if (attachmentType == 29 || attachmentType == 18 || attachmentType == 38 || attachmentType == 26) {
                menus.add(getString(C8207R.string.save_to_cloud));
            }
        }
    }

    /* renamed from: Y6 */
    public final boolean m55689Y6(Topic topic) {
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

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j8 */
    public void m55694j8(String userPuId) {
        startActivityForResult(C24702w.m101054a(this, userPuId), 65027);
    }

    /* renamed from: m7 */
    public final void m55695m7(int count) {
        EventBus.getDefault().post(new C40753p("recycleCount", 0, count));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topic_recyclebin);
        EventBus.getDefault().register(this);
        this.f49775r = (TopicRecycleViewModel) new ViewModelProvider(this).get(TopicRecycleViewModel.class);
        if (!m55610Q6()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        m55618V6();
        Group group = this.f49762e;
        if (group != null) {
            this.f49746B = group.getRecycleCount();
            m55685S6(this.f49762e.getBbsid(), "");
        }
        m55621W6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
        NBSActionInstrumentation.onItemClickEnter(view, i11);
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        if (event.m165598a().equals(C40753p.f148410i)) {
            View view = this.f49763f;
            if (view != null) {
                view.setVisibility(0);
            }
            m55701x7(this.f49762e.getBbsid(), "");
        }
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
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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

    /* renamed from: z6 */
    public final void m55703z6(String resourceId, String resourceFolderId) {
        if (!TextUtils.isEmpty(resourceId)) {
            LiveData<TData<String>> liveDataM61705p = this.f49775r.m61705p(this.f49762e.getBbsid(), resourceId + "");
            this.f49777t = liveDataM61705p;
            liveDataM61705p.observe(this, new C14399c0(resourceFolderId));
            return;
        }
        m55674B6(resourceFolderId);
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
    }
}
