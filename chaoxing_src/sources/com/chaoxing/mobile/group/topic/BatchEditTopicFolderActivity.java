package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.chaoxing.mobile.group.bean.SortTopicFolderBean;
import com.chaoxing.mobile.group.branch.TopicList;
import com.chaoxing.mobile.group.branch.TopicRootAdapter;
import com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.TopicCreateFolderActivity;
import com.chaoxing.mobile.group.p230ui.TopicTagsInfoFragment;
import com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter;
import com.chaoxing.mobile.group.viewmodel.GroupModel;
import com.chaoxing.mobile.group.viewmodel.TopicListViewModel;
import com.chaoxing.mobile.resource.flower.C21127j;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import jm.C35164d;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p047bk.C2989d;
import p1017vh.C40746i;
import p1017vh.C40753p;
import p1063wv.C41243d;
import p1157zh.InterfaceC41941b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BatchEditTopicFolderActivity extends BaseActivity implements DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: C0 */
    public static final int f49149C0 = 13809;

    /* renamed from: P0 */
    public static final int f49150P0 = 65448;

    /* renamed from: U */
    public static final String f49151U = "BatchEditTopicFolderActivity";

    /* renamed from: V */
    public static final int f49152V = 240;

    /* renamed from: W */
    public static final int f49153W = 241;

    /* renamed from: X */
    public static final int f49154X = 240;

    /* renamed from: Y */
    public static final int f49155Y = 20;

    /* renamed from: Z */
    public static final String f49156Z = "flagAttributeValue";

    /* renamed from: a0 */
    public static final int f49157a0 = 1;

    /* renamed from: b0 */
    public static final int f49158b0 = 2;

    /* renamed from: c0 */
    public static final int f49159c0 = 3;

    /* renamed from: C */
    public ListFooter f49162C;

    /* renamed from: E */
    public GroupModel f49164E;

    /* renamed from: I */
    public View f49168I;

    /* renamed from: J */
    public int f49169J;

    /* renamed from: K */
    public View f49170K;

    /* renamed from: L */
    public TextView f49171L;

    /* renamed from: M */
    public TextView f49172M;

    /* renamed from: T */
    public C21127j f49179T;

    /* renamed from: a */
    public Button f49180a;

    /* renamed from: b */
    public Button f49181b;

    /* renamed from: c */
    public Button f49182c;

    /* renamed from: d */
    public RecyclerView f49183d;

    /* renamed from: e */
    public TopicFolder f49184e;

    /* renamed from: f */
    public Group f49185f;

    /* renamed from: g */
    public View f49186g;

    /* renamed from: l */
    public BatchEditTopicFolderAdapter f49191l;

    /* renamed from: m */
    public View f49192m;

    /* renamed from: n */
    public TextView f49193n;

    /* renamed from: o */
    public ItemTouchHelper f49194o;

    /* renamed from: p */
    public DefaultItemTouchHelpCallback f49195p;

    /* renamed from: q */
    public CourseGroupClassItem f49196q;

    /* renamed from: r */
    public TextView f49197r;

    /* renamed from: s */
    public Button f49198s;

    /* renamed from: t */
    public View f49199t;

    /* renamed from: v */
    public TopicListViewModel f49201v;

    /* renamed from: w */
    public HashMap<String, Object> f49202w;

    /* renamed from: y */
    public Observer f49204y;

    /* renamed from: h */
    public List<TopicFolder> f49187h = new ArrayList();

    /* renamed from: i */
    public List<Topic> f49188i = new ArrayList();

    /* renamed from: j */
    public ArrayList<TopicFolder> f49189j = new ArrayList<>();

    /* renamed from: k */
    public ArrayList<Topic> f49190k = new ArrayList<>();

    /* renamed from: u */
    public boolean f49200u = false;

    /* renamed from: x */
    public String f49203x = "";

    /* renamed from: z */
    public boolean f49205z = false;

    /* renamed from: A */
    public int f49160A = 0;

    /* renamed from: B */
    public Handler f49161B = new Handler();

    /* renamed from: D */
    public int f49163D = 100;

    /* renamed from: F */
    public String f49165F = "";

    /* renamed from: G */
    public int f49166G = 0;

    /* renamed from: H */
    public int f49167H = 0;

    /* renamed from: N */
    public Observer f49173N = new C14256h();

    /* renamed from: O */
    public Observer f49174O = new Observer() { // from class: com.chaoxing.mobile.group.topic.a
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            BatchEditTopicFolderActivity.m55049T4(this.f50184a, (TData) obj);
        }
    };

    /* renamed from: P */
    public boolean f49175P = false;

    /* renamed from: Q */
    public BatchEditTopicFolderAdapter.InterfaceC14287u f49176Q = new C14259k();

    /* renamed from: R */
    public DefaultItemTouchHelpCallback.InterfaceC14186a f49177R = new C14260l();

    /* renamed from: S */
    public TopicRootAdapter.InterfaceC13957c0 f49178S = new C14252d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$a */
    public class C14249a implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49206a;

        public C14249a(final TopicFolder val$selectFolder) {
            this.f49206a = val$selectFolder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
            if (stringTData.getResult() == 1) {
                BatchEditTopicFolderActivity.this.f49190k.clear();
                BatchEditTopicFolderActivity.this.m55100L6(this.f49206a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$b */
    public class C14250b implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f49208a;

        public C14250b(final TopicFolder val$selectFolder) {
            this.f49208a = val$selectFolder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result.getStatus() == 1) {
                    BatchEditTopicFolderActivity.this.f49189j.clear();
                    if (!BatchEditTopicFolderActivity.this.f49190k.isEmpty()) {
                        BatchEditTopicFolderActivity.this.m55101M6(this.f49208a);
                    } else {
                        BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
                        BatchEditTopicFolderActivity.this.m55100L6(this.f49208a);
                    }
                }
                BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
                C6518a.m23606k(BatchEditTopicFolderActivity.this, result.getMessage()).m23623s();
                return;
            }
            BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$c */
    public class C14251c extends AbstractC33340c<Result> {
        public C14251c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            String strString = responseBody.string();
            if (C26117w.m106867s(strString)) {
                return result;
            }
            result.setRawData(strString);
            DataParser.parseResultStatus(BatchEditTopicFolderActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$d */
    public class C14252d implements TopicRootAdapter.InterfaceC13957c0 {
        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: a */
        public CourseGroupClassItem mo53745a() {
            return null;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: d */
        public boolean mo53748d(Topic item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: e */
        public boolean mo53749e() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: f */
        public boolean mo53750f() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: i */
        public boolean mo53753i(TopicFolder item) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: n */
        public boolean mo53758n(View mItemView, View contentCover, View attachmentCover, Topic topic) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: p */
        public boolean mo53760p() {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: r */
        public boolean mo53762r(View itemView, TopicFolder folder) {
            return false;
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: s */
        public boolean mo53763s(Topic topic, TopicFolder folder) {
            return false;
        }

        public C14252d() {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: b */
        public void mo53746b(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: c */
        public void mo53747c(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: h */
        public void mo53752h(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: l */
        public void mo53756l(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: m */
        public void mo53757m(Topic topic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: o */
        public void mo53759o(String userId) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: t */
        public void mo53764t(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: v */
        public void mo53766v(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: w */
        public void mo53767w(TopicFolder folder) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: j */
        public void mo53754j(Topic topic, boolean isTopTopic) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: u */
        public void mo53765u(TopicFolder folder, View pView) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: g */
        public void mo53751g(Topic topic, boolean isTopTopic, View pView) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: q */
        public void mo53761q(Topic topic, TopicFolder folder, boolean checked) {
        }

        @Override // com.chaoxing.mobile.group.branch.TopicRootAdapter.InterfaceC13957c0
        /* renamed from: k */
        public void mo53755k(View contentCover, View attachmentCover, Topic topic, Attachment attachment) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$e */
    public class C14253e implements C21127j.b {
        public C14253e() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21127j.b
        /* renamed from: a */
        public void mo26400a() {
            BatchEditTopicFolderActivity.this.m55102N6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$f */
    public class RunnableC14254f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14254f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BatchEditTopicFolderActivity.this.m55037D6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$g */
    public class RunnableC14255g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14255g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BatchEditTopicFolderActivity.this.m55117n6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$h */
    public class C14256h implements Observer<C32518b<TData<Group>>> {
        public C14256h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Group>> apiResponse) {
            if (apiResponse.m132376g()) {
                C6335d.m22919d().m23008u().mo22909i(BatchEditTopicFolderActivity.f49151U, "mGroupInfoObserver isSuccessful");
                TData<Group> tData = apiResponse.f125855c;
                if (tData != null && tData.getResult() == 1) {
                    BatchEditTopicFolderActivity.this.f49185f = apiResponse.f125855c.getData();
                    if (BatchEditTopicFolderActivity.this.f49185f != null) {
                        BatchEditTopicFolderActivity batchEditTopicFolderActivity = BatchEditTopicFolderActivity.this;
                        batchEditTopicFolderActivity.f49166G = batchEditTopicFolderActivity.f49185f.getRecycleCount();
                        BatchEditTopicFolderActivity.this.f49191l.m55172T(BatchEditTopicFolderActivity.this.f49185f);
                        BatchEditTopicFolderActivity.this.m55102N6();
                        return;
                    }
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                BatchEditTopicFolderActivity batchEditTopicFolderActivity2 = BatchEditTopicFolderActivity.this;
                C6518a.m23606k(batchEditTopicFolderActivity2, batchEditTopicFolderActivity2.getString(C8207R.string.error_network)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$i */
    public class RunnableC14257i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14257i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BatchEditTopicFolderActivity.this.m55051T6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$j */
    public class C14258j implements ListFooter.InterfaceC26135b {
        public C14258j() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            C6335d.m22919d().m23008u().mo22909i(BatchEditTopicFolderActivity.f49151U, "onLoadMore..start");
            BatchEditTopicFolderActivity.this.m55097G6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$k */
    public class C14259k implements BatchEditTopicFolderAdapter.InterfaceC14287u {
        public C14259k() {
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: a */
        public void mo55131a(TopicFolder topicFolder, boolean select) {
            if (topicFolder == null) {
                return;
            }
            if (!select) {
                BatchEditTopicFolderActivity.this.m55108W6(topicFolder);
            } else {
                if (BatchEditTopicFolderActivity.this.f49190k.size() + BatchEditTopicFolderActivity.this.f49189j.size() >= BatchEditTopicFolderActivity.this.f49163D) {
                    BatchEditTopicFolderActivity batchEditTopicFolderActivity = BatchEditTopicFolderActivity.this;
                    C6518a.m23606k(batchEditTopicFolderActivity, batchEditTopicFolderActivity.getString(C8207R.string.group_choose_max_count, Integer.valueOf(batchEditTopicFolderActivity.f49163D))).m23623s();
                    return;
                }
                BatchEditTopicFolderActivity.this.f49189j.add(topicFolder);
            }
            if (BatchEditTopicFolderActivity.this.f49185f != null) {
                BatchEditTopicFolderActivity batchEditTopicFolderActivity2 = BatchEditTopicFolderActivity.this;
                batchEditTopicFolderActivity2.f49167H = batchEditTopicFolderActivity2.f49190k.size() + BatchEditTopicFolderActivity.this.f49189j.size();
            }
            BatchEditTopicFolderActivity.this.m55054U6();
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: b */
        public void mo55132b(Topic topic, boolean select) {
            if (topic == null) {
                return;
            }
            if (!select) {
                BatchEditTopicFolderActivity.this.m55107V6(topic);
            } else if (BatchEditTopicFolderActivity.this.f49190k.size() + BatchEditTopicFolderActivity.this.f49189j.size() >= BatchEditTopicFolderActivity.this.f49163D) {
                BatchEditTopicFolderActivity batchEditTopicFolderActivity = BatchEditTopicFolderActivity.this;
                C6518a.m23606k(batchEditTopicFolderActivity, batchEditTopicFolderActivity.getString(C8207R.string.group_choose_max_count, Integer.valueOf(batchEditTopicFolderActivity.f49163D))).m23623s();
                return;
            } else {
                C35164d.m139656f(2);
                BatchEditTopicFolderActivity.this.f49190k.add(topic);
            }
            if (BatchEditTopicFolderActivity.this.f49185f != null) {
                BatchEditTopicFolderActivity batchEditTopicFolderActivity2 = BatchEditTopicFolderActivity.this;
                batchEditTopicFolderActivity2.f49167H = batchEditTopicFolderActivity2.f49190k.size() + BatchEditTopicFolderActivity.this.f49189j.size();
            }
            BatchEditTopicFolderActivity.this.m55054U6();
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: c */
        public boolean mo55133c(TopicFolder topicFolder) {
            if (topicFolder == null) {
                return false;
            }
            return BatchEditTopicFolderActivity.this.m55114g6(topicFolder);
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: d */
        public void mo55134d(BatchEditTopicFolderAdapter.C14285s holder) {
            BatchEditTopicFolderActivity.this.f49194o.startDrag(holder);
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: e */
        public void mo55135e(Topic topic) {
            BatchEditTopicFolderActivity.this.f49195p.m54801a(false);
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: f */
        public void mo55136f(int type, int routingType) {
            if (type == 1) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("group", BatchEditTopicFolderActivity.this.f49185f);
                bundle.putInt("routingType", routingType);
                if (routingType == 0) {
                    TopicCheckListActivity.m55481T4(BatchEditTopicFolderActivity.this, bundle);
                    return;
                } else {
                    TopicCheckAndReplyTabActivity.m55434b5(BatchEditTopicFolderActivity.this, bundle);
                    return;
                }
            }
            if (type == 2) {
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("group", BatchEditTopicFolderActivity.this.f49185f);
                bundle2.putParcelable("courseGroupClassInfo", BatchEditTopicFolderActivity.this.f49196q);
                bundle2.putString("topTitleText", BatchEditTopicFolderActivity.this.getString(C8207R.string.comment_rubish));
                bundle2.putInt("recycleType", 1);
                bundle2.putBoolean("choiceModel", false);
                TopicRecycleBinTabActivity.m55846W4(BatchEditTopicFolderActivity.this, bundle2);
                return;
            }
            if (type == 3) {
                Bundle bundle3 = new Bundle();
                bundle3.putParcelable(CreateTopicActivityNew.f51311b1, BatchEditTopicFolderActivity.this.f49185f);
                C8107h.m31046a(BatchEditTopicFolderActivity.this, TopicTagsInfoFragment.class, bundle3);
            } else if (type == 4) {
                BatchEditTopicFolderActivity.this.m55106S6();
            }
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: h */
        public void mo55138h() {
            BatchEditTopicFolderActivity.this.f49195p.m54801a(false);
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: i */
        public boolean mo55139i(Topic topic) {
            if (topic == null) {
                return false;
            }
            return BatchEditTopicFolderActivity.this.m55115i6(topic);
        }

        @Override // com.chaoxing.mobile.group.topic.BatchEditTopicFolderAdapter.InterfaceC14287u
        /* renamed from: g */
        public void mo55137g(TopicFolder topicFolder) {
            C6335d.m22919d().m23008u().mo22909i(BatchEditTopicFolderActivity.f49151U, "onBatchEditClickFolder...");
            if (topicFolder != null) {
                BatchEditTopicFolderActivity.this.m55104Q6(topicFolder);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$l */
    public class C14260l implements DefaultItemTouchHelpCallback.InterfaceC14186a {
        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        public boolean onMove(int srcPosition, int targetPosition) {
            if (srcPosition == targetPosition) {
                return true;
            }
            if (BatchEditTopicFolderActivity.this.f49169J == 3) {
                if (targetPosition < 0 || targetPosition >= BatchEditTopicFolderActivity.this.f49187h.size()) {
                    return true;
                }
                BatchEditTopicFolderActivity.this.f49182c.setVisibility(0);
                BatchEditTopicFolderActivity.this.f49182c.setText(C8207R.string.comment_done);
                BatchEditTopicFolderActivity.this.f49175P = true;
                BatchEditTopicFolderActivity.this.f49191l.notifyItemMoved(srcPosition, targetPosition);
                try {
                    Collections.swap(BatchEditTopicFolderActivity.this.f49187h, srcPosition, targetPosition);
                } catch (Exception e11) {
                    C6335d.m22919d().m23008u().mo22909i(BatchEditTopicFolderActivity.f49151U, "onMove e = " + e11);
                }
            } else if (targetPosition >= 1 && targetPosition <= BatchEditTopicFolderActivity.this.f49187h.size()) {
                BatchEditTopicFolderActivity.this.f49182c.setVisibility(0);
                BatchEditTopicFolderActivity.this.f49182c.setText(C8207R.string.comment_done);
                BatchEditTopicFolderActivity.this.f49175P = true;
                BatchEditTopicFolderActivity.this.f49191l.notifyItemMoved(srcPosition, targetPosition);
                try {
                    Collections.swap(BatchEditTopicFolderActivity.this.f49187h, srcPosition - 1, targetPosition - 1);
                } catch (Exception e12) {
                    C6335d.m22919d().m23008u().mo22909i(BatchEditTopicFolderActivity.f49151U, "onMove1 e = " + e12);
                }
            }
            return true;
        }

        public C14260l() {
        }

        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        /* renamed from: a */
        public void mo54804a(int adapterPosition) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$m */
    public class DialogInterfaceOnClickListenerC14261m implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14261m() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BatchEditTopicFolderActivity.this.m55078k6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$n */
    public class C14262n implements Observer<TData<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
                BatchEditTopicFolderActivity.this.f49190k.clear();
                BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
                C6518a.m23606k(BatchEditTopicFolderActivity.this, "删除成功").m23623s();
                BatchEditTopicFolderActivity.this.m55117n6();
                if (BatchEditTopicFolderActivity.this.f49185f != null) {
                    BatchEditTopicFolderActivity.this.f49185f.setRecycleCount(BatchEditTopicFolderActivity.this.f49166G + BatchEditTopicFolderActivity.this.f49167H);
                    BatchEditTopicFolderActivity.this.f49191l.m55172T(BatchEditTopicFolderActivity.this.f49185f);
                    BatchEditTopicFolderActivity.this.m55102N6();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14262n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            if (stringTData.getResult() == 1) {
                BatchEditTopicFolderActivity.this.f49161B.postDelayed(new a(), 1000L);
            } else {
                BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$o */
    public class C14263o implements Observer<C32518b<Result>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
                BatchEditTopicFolderActivity.this.m55117n6();
                if (BatchEditTopicFolderActivity.this.f49185f != null) {
                    BatchEditTopicFolderActivity.this.f49185f.setRecycleCount(BatchEditTopicFolderActivity.this.f49166G + BatchEditTopicFolderActivity.this.f49167H);
                    BatchEditTopicFolderActivity.this.f49191l.m55172T(BatchEditTopicFolderActivity.this.f49185f);
                    BatchEditTopicFolderActivity.this.m55102N6();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14263o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                return;
            }
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result.getStatus() == 1) {
                    if (!BatchEditTopicFolderActivity.this.f49190k.isEmpty()) {
                        BatchEditTopicFolderActivity.this.m55118o6();
                    } else {
                        BatchEditTopicFolderActivity.this.f49161B.postDelayed(new a(), 1000L);
                    }
                }
                C6518a.m23606k(BatchEditTopicFolderActivity.this, result.getMessage()).m23623s();
                return;
            }
            BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$p */
    public class C14264p extends AbstractC33340c<Result> {
        public C14264p() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            Result result = new Result();
            String strString = responseBody.string();
            if (C26117w.m106867s(strString)) {
                return result;
            }
            result.setRawData(strString);
            DataParser.parseResultStatus(BatchEditTopicFolderActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$q */
    public class ViewOnClickListenerC14265q implements View.OnClickListener {
        public ViewOnClickListenerC14265q() {
        }

        public /* synthetic */ ViewOnClickListenerC14265q(BatchEditTopicFolderActivity batchEditTopicFolderActivity, C14256h c14256h) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft2) {
                BatchEditTopicFolderActivity.this.m55060X6();
            } else if (id2 == C8207R.id.btnLeft) {
                BatchEditTopicFolderActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                if (BatchEditTopicFolderActivity.this.f49175P) {
                    BatchEditTopicFolderActivity.this.m55113f7();
                } else if (!BatchEditTopicFolderActivity.this.f49205z) {
                    BatchEditTopicFolderActivity.this.m55077j6();
                } else {
                    BatchEditTopicFolderActivity batchEditTopicFolderActivity = BatchEditTopicFolderActivity.this;
                    batchEditTopicFolderActivity.m55119p6(true, batchEditTopicFolderActivity.f49184e);
                }
            } else if (id2 == C8207R.id.viewReload) {
                BatchEditTopicFolderActivity.this.m55094C6();
            } else if (id2 == C8207R.id.btn_move) {
                C35164d.m139656f(4);
                BatchEditTopicFolderActivity.this.m55109Y6();
            } else if (id2 == C8207R.id.btn_delete) {
                C35164d.m139656f(3);
                BatchEditTopicFolderActivity.this.m55071e7();
            } else if (id2 == C8207R.id.tv_add_folder) {
                BatchEditTopicFolderActivity.this.m55077j6();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.BatchEditTopicFolderActivity$r */
    public class C14266r implements LoaderManager.LoaderCallbacks<Result> {
        public C14266r() {
        }

        public /* synthetic */ C14266r(BatchEditTopicFolderActivity batchEditTopicFolderActivity, C14256h c14256h) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            BatchEditTopicFolderActivity.this.f49186g.setVisibility(8);
            int id2 = loader.getId();
            BatchEditTopicFolderActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 == 240) {
                BatchEditTopicFolderActivity.this.m55125v6(data);
            } else {
                if (id2 != 241) {
                    return;
                }
                BatchEditTopicFolderActivity.this.m55126w6(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 240 && id2 != 241) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(BatchEditTopicFolderActivity.this, args);
            dataLoader.setOnCompleteListener(BatchEditTopicFolderActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: B6 */
    public static void m55035B6(Activity activity, Bundle data) {
        C35164d.m139656f(0);
        Intent intent = new Intent(activity, (Class<?>) BatchEditTopicFolderActivity.class);
        intent.putExtras(data);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m55077j6() {
        C35164d.m139656f(1);
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        bundle.putParcelable("courseGroupClassInfo", this.f49196q);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f49185f);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 13809);
    }

    /* renamed from: L6 */
    public final void m55100L6(TopicFolder selectFolder) {
        this.f49200u = true;
        C14536h.m56046t().m56062w(this.f49184e);
        C14536h.m56046t().m56062w(selectFolder);
        finish();
    }

    /* renamed from: V6 */
    public final void m55107V6(Topic topic) {
        Topic topic2;
        for (int i11 = 0; i11 < this.f49190k.size() && (topic2 = this.f49190k.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topic2.getUuid(), topic.getUuid())) {
                this.f49190k.remove(i11);
                return;
            }
        }
    }

    /* renamed from: W6 */
    public final void m55108W6(TopicFolder topicFolder) {
        TopicFolder topicFolder2;
        for (int i11 = 0; i11 < this.f49189j.size() && (topicFolder2 = this.f49189j.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topicFolder2.getFolder_uuid(), topicFolder.getFolder_uuid())) {
                this.f49189j.remove(i11);
                return;
            }
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m55049T4(BatchEditTopicFolderActivity batchEditTopicFolderActivity, TData tData) {
        batchEditTopicFolderActivity.f49186g.setVisibility(8);
        if (tData.getResult() != 1) {
            C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList..success else");
            C6518a.m23606k(batchEditTopicFolderActivity, tData.getErrorMsg()).m23623s();
            batchEditTopicFolderActivity.f49192m.setVisibility(0);
            batchEditTopicFolderActivity.f49162C.m107021g();
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList..success");
        TopicList topicList = (TopicList) tData.getData();
        if (C26117w.m106867s(batchEditTopicFolderActivity.f49203x)) {
            batchEditTopicFolderActivity.f49188i.clear();
        }
        if (batchEditTopicFolderActivity.f49169J == 3) {
            batchEditTopicFolderActivity.m55093A6(true);
        } else {
            List<Topic> list = topicList.getList();
            if (list == null || list.isEmpty()) {
                batchEditTopicFolderActivity.m55093A6(false);
            } else {
                batchEditTopicFolderActivity.f49188i.addAll(list);
            }
        }
        batchEditTopicFolderActivity.f49160A = topicList.getLastPage();
        batchEditTopicFolderActivity.f49203x = topicList.getLastValue();
        List<TopicFolder> folder_list = topicList.getFolder_list();
        if (folder_list != null) {
            batchEditTopicFolderActivity.f49187h.clear();
            batchEditTopicFolderActivity.f49187h.addAll(folder_list);
            batchEditTopicFolderActivity.m55054U6();
            batchEditTopicFolderActivity.f49191l.m55166M(true);
        }
        List<TopicFolder> list2 = batchEditTopicFolderActivity.f49187h;
        if ((list2 == null || list2.isEmpty()) && batchEditTopicFolderActivity.f49169J == 3) {
            batchEditTopicFolderActivity.f49170K.setVisibility(0);
        } else {
            batchEditTopicFolderActivity.f49170K.setVisibility(8);
        }
        C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList..success2");
        batchEditTopicFolderActivity.m55102N6();
        if (batchEditTopicFolderActivity.f49169J == 3) {
            batchEditTopicFolderActivity.f49160A = 1;
        }
        if (batchEditTopicFolderActivity.f49160A == 1) {
            batchEditTopicFolderActivity.f49161B.postDelayed(batchEditTopicFolderActivity.new RunnableC14257i(), 100L);
        } else {
            batchEditTopicFolderActivity.f49162C.setLoadEnable(true);
            batchEditTopicFolderActivity.f49162C.m107021g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T6 */
    public void m55051T6() {
        if (this.f49162C.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f49183d.getLayoutManager();
            if (this.f49183d.getAdapter().getItemCount() - this.f49191l.m55174w().size() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f49162C.setLoadEnable(true);
                this.f49162C.m107019e();
                this.f49191l.m55159F(true);
            } else {
                this.f49191l.m55159F(false);
                this.f49162C.setLoadEnable(false);
            }
            m55102N6();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U6 */
    public void m55054U6() {
        if (this.f49189j.isEmpty() && this.f49190k.isEmpty()) {
            this.f49168I.setVisibility(8);
            this.f49198s.setVisibility(8);
            this.f49197r.setVisibility(8);
            this.f49199t.setVisibility(8);
        } else if (!this.f49187h.isEmpty() && this.f49187h.size() == 1 && this.f49190k.isEmpty()) {
            this.f49168I.setVisibility(0);
            this.f49198s.setVisibility(0);
            this.f49197r.setVisibility(0);
            this.f49198s.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f49198s.setBackgroundColor(0);
            this.f49197r.setTextColor(-1);
            this.f49197r.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            this.f49199t.setVisibility(8);
            this.f49198s.setClickable(false);
            this.f49197r.setClickable(true);
        } else {
            this.f49168I.setVisibility(0);
            this.f49198s.setVisibility(0);
            this.f49197r.setVisibility(0);
            this.f49198s.setTextColor(-1);
            this.f49198s.setBackgroundColor(getResources().getColor(C8207R.color.color_3e9cfa));
            this.f49197r.setTextColor(-1);
            this.f49197r.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            this.f49199t.setVisibility(8);
            m55110Z6();
        }
        if (m55092z6()) {
            this.f49181b.setText(getString(C8207R.string.ocr_clear));
        } else {
            this.f49181b.setText(getString(C8207R.string.ocr_select_all));
        }
        BatchEditTopicFolderAdapter batchEditTopicFolderAdapter = this.f49191l;
        if (batchEditTopicFolderAdapter != null) {
            batchEditTopicFolderAdapter.m55163J(m55092z6());
            m55102N6();
        }
        m55112e6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e7 */
    public void m55071e7() {
        if (this.f49189j.isEmpty() && this.f49190k.isEmpty()) {
            return;
        }
        Group group = this.f49185f;
        new CustomerDialog(this).m24858C((group == null || group.getGroupAuth() == null || this.f49185f.getGroupAuth().getAddMem() != 1) ? getResources().getString(C8207R.string.group_list_delete_folder_message) : getResources().getString(C8207R.string.comment__delete_message3)).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC14261m()).show();
    }

    private void initView() {
        this.f49180a = (Button) findViewById(C8207R.id.btnLeft);
        this.f49181b = (Button) findViewById(C8207R.id.btnLeft2);
        m55093A6(true);
        this.f49181b.setTextColor(Color.parseColor("#0099ff"));
        this.f49197r = (TextView) findViewById(C8207R.id.btn_delete);
        this.f49198s = (Button) findViewById(C8207R.id.btn_move);
        this.f49199t = findViewById(C8207R.id.split_line);
        this.f49168I = findViewById(C8207R.id.operation_toolbar);
        this.f49170K = findViewById(C8207R.id.ll_add_emptyprompt);
        this.f49171L = (TextView) findViewById(C8207R.id.tv_add_folder);
        this.f49172M = (TextView) findViewById(C8207R.id.tv_empty_tip);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f49182c = button;
        if (this.f49196q != null) {
            button.setVisibility(8);
        } else {
            button.setVisibility(0);
            this.f49182c.setText(getString(C8207R.string.menu_group_list_new_folder));
        }
        this.f49182c.setTextColor(Color.parseColor("#0099ff"));
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rvTopicFolder);
        this.f49183d = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f49186g = findViewById(C8207R.id.pbWait);
        View viewFindViewById = findViewById(C8207R.id.viewReload);
        this.f49192m = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f49193n = (TextView) findViewById(C8207R.id.tvTitle);
        if (TextUtils.isEmpty(this.f49165F)) {
            this.f49193n.setText(getString(C8207R.string.common_batch_edit));
        } else {
            this.f49193n.setText(Locale.getDefault().getLanguage().equals(SocializeProtocolConstants.PROTOCOL_KEY_EN) ? "" : this.f49165F);
        }
        BatchEditTopicFolderAdapter batchEditTopicFolderAdapter = new BatchEditTopicFolderAdapter(this, this.f49187h, this.f49188i);
        this.f49191l = batchEditTopicFolderAdapter;
        batchEditTopicFolderAdapter.m55162I(this.f49178S);
        this.f49191l.m55161H(this.f49176Q);
        this.f49191l.m55165L(this.f49190k);
        this.f49191l.m55164K(this.f49189j);
        this.f49191l.m55163J(false);
        this.f49191l.m55167N(this.f49169J);
        ListFooter listFooter = new ListFooter(this);
        this.f49162C = listFooter;
        listFooter.setOnLoadMoreListener(new C14258j());
        this.f49162C.setLoadEnable(false);
        this.f49191l.m55173v(this.f49162C);
        this.f49183d.setAdapter(this.f49191l);
        m55054U6();
        int i11 = this.f49169J;
        if (i11 == 2 || i11 == 1) {
            this.f49182c.setVisibility(8);
        }
        if (this.f49169J == 2) {
            this.f49168I.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m55078k6() {
        this.f49186g.setVisibility(0);
        ArrayList<TopicFolder> arrayList = this.f49189j;
        if (arrayList == null || arrayList.isEmpty()) {
            m55118o6();
        } else {
            m55116m6();
        }
    }

    /* renamed from: x6 */
    private void m55088x6() {
        C14256h c14256h = null;
        this.f49180a.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        this.f49181b.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        this.f49182c.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        this.f49192m.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        this.f49198s.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        this.f49197r.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
        DefaultItemTouchHelpCallback defaultItemTouchHelpCallback = new DefaultItemTouchHelpCallback(this.f49177R);
        this.f49195p = defaultItemTouchHelpCallback;
        defaultItemTouchHelpCallback.m54801a(true);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(this.f49195p);
        this.f49194o = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f49183d);
        this.f49171L.setOnClickListener(new ViewOnClickListenerC14265q(this, c14256h));
    }

    /* renamed from: z6 */
    private boolean m55092z6() {
        return this.f49169J == 3 ? !this.f49189j.isEmpty() && this.f49189j.size() == this.f49187h.size() : !this.f49188i.isEmpty() && this.f49190k.size() == this.f49188i.size();
    }

    /* renamed from: E6 */
    public final void m55095E6() {
        if (this.f49179T == null) {
            C21127j c21127j = new C21127j(this, getSupportLoaderManager());
            this.f49179T = c21127j;
            c21127j.m83501h(new C14253e());
        }
    }

    /* renamed from: F6 */
    public void m55096F6() {
        String str;
        this.f49186g.setVisibility(0);
        this.f49192m.setVisibility(8);
        getSupportLoaderManager().destroyLoader(240);
        Bundle bundle = new Bundle();
        if (this.f49184e == null) {
            str = "0";
        } else {
            str = this.f49184e.getId() + "";
        }
        bundle.putString("apiUrl", C21883s.m86668Ec(Integer.parseInt(this.f49185f.getId()), AccountManager.m97946E().m97969F().getUid(), "", 0, 0, 1, 1, str, ""));
        getSupportLoaderManager().initLoader(240, bundle, new C14266r(this, null));
    }

    /* renamed from: H6 */
    public final void m55098H6(TopicFolder selectFolder) {
        this.f49186g.setVisibility(0);
        if (this.f49189j.isEmpty()) {
            m55101M6(selectFolder);
        } else {
            m55099K6(selectFolder);
        }
    }

    /* renamed from: M6 */
    public final void m55101M6(TopicFolder selectFolder) {
        if (this.f49190k.isEmpty()) {
            return;
        }
        String strM55124u6 = m55124u6();
        if (this.f49204y == null) {
            this.f49204y = new C14249a(selectFolder);
        }
        this.f49201v.m61685e(this.f49185f.getBbsid(), strM55124u6, selectFolder.getFolder_uuid()).observe(this, this.f49204y);
    }

    /* renamed from: N6 */
    public final void m55102N6() {
        BatchEditTopicFolderAdapter batchEditTopicFolderAdapter = this.f49191l;
        if (batchEditTopicFolderAdapter != null) {
            batchEditTopicFolderAdapter.notifyDataSetChanged();
        }
        m55105R6();
    }

    /* renamed from: P6 */
    public final boolean m55103P6() {
        List<TopicFolder> list = this.f49187h;
        if (list != null && list.size() != 0) {
            return false;
        }
        List<Topic> list2 = this.f49188i;
        return list2 == null || list2.size() == 0;
    }

    /* renamed from: Y6 */
    public final void m55109Y6() {
        if (this.f49189j.isEmpty() && this.f49190k.isEmpty()) {
            return;
        }
        int size = this.f49189j.size() + this.f49190k.size();
        int i11 = this.f49163D;
        if (size >= i11) {
            C6518a.m23606k(this, getString(C8207R.string.group_choose_max_count, Integer.valueOf(i11))).m23623s();
        } else {
            C14536h.m56044o(this, this.f49184e, this.f49185f, this.f49189j, this.f49190k, this.f49196q, 240);
        }
    }

    /* renamed from: Z6 */
    public final void m55110Z6() {
        this.f49198s.setClickable(true);
        this.f49197r.setClickable(true);
    }

    /* renamed from: c7 */
    public final void m55111c7() {
        this.f49198s.setClickable(false);
        this.f49197r.setClickable(false);
    }

    /* renamed from: e6 */
    public final void m55112e6() {
        if (this.f49200u && this.f49187h.isEmpty() && this.f49188i.isEmpty()) {
            finish();
        }
        this.f49200u = false;
    }

    /* renamed from: f7 */
    public final void m55113f7() {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        for (TopicFolder topicFolder : this.f49187h) {
            SortTopicFolderBean sortTopicFolderBean = new SortTopicFolderBean();
            String folder_uuid = topicFolder.getFolder_uuid();
            if (C26117w.m106867s(folder_uuid)) {
                sortTopicFolderBean.setId(topicFolder.getId());
            } else {
                sortTopicFolderBean.setFolder_uuid(folder_uuid);
            }
            sortTopicFolderBean.setSort(i11);
            arrayList.add(sortTopicFolderBean);
            i11++;
        }
        HashMap<String, String> mapM55121r6 = m55121r6(C41243d.m166798a().m107913D(arrayList));
        if (mapM55121r6 == null) {
            return;
        }
        String strM86937X8 = C21883s.m86937X8();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86937X8);
        bundle.putSerializable("fieldsMap", mapM55121r6);
        getSupportLoaderManager().initLoader(241, bundle, new C14266r(this, null));
    }

    /* renamed from: g6 */
    public final boolean m55114g6(TopicFolder topicFolder) {
        Iterator<TopicFolder> it = this.f49189j.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (!C26117w.m106867s(next.getFolder_uuid()) && C26117w.m106852d(topicFolder.getFolder_uuid(), next.getFolder_uuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i6 */
    public final boolean m55115i6(Topic selectTopic) {
        Iterator<Topic> it = this.f49190k.iterator();
        while (it.hasNext()) {
            Topic next = it.next();
            if (!C26117w.m106867s(selectTopic.getUuid()) && C26117w.m106852d(selectTopic.getUuid(), next.getUuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: o6 */
    public final void m55118o6() {
        ArrayList<Topic> arrayList = this.f49190k;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        String strM55124u6 = m55124u6();
        this.f49201v.m61682b(this.f49185f.getBbsid() + "", strM55124u6).observe(this, new C14262n());
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId == 240) {
            DataParser.parseObject(context, result, TopicList.class);
        } else if (loaderId == 241) {
            DataParser.parseResultStatus(context, result);
        }
    }

    @Subscribe
    public void onRefreshLabelData(C40746i event) {
        if (event != null) {
            if (event.m165592c() == 1) {
                this.f49185f.setShowChoiceButton(event.m165591b());
            } else {
                m55102N6();
            }
        }
    }

    /* renamed from: p6 */
    public final void m55119p6(boolean isCreate, TopicFolder folder) {
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", isCreate);
        bundle.putInt("from", 61217);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f49185f);
        bundle.putBoolean("isResFolder", false);
        bundle.putParcelable("courseGroupClassInfo", this.f49196q);
        if (!isCreate) {
            bundle.putParcelable("folder", folder);
            intent.putExtras(bundle);
            startActivityForResult(intent, 65448);
        } else {
            TopicFolder topicFolder = this.f49184e;
            bundle.putInt("rootFolderId", topicFolder != null ? topicFolder.getId() : 0);
            intent.putExtras(bundle);
            startActivityForResult(intent, 13809);
        }
    }

    /* renamed from: s6 */
    public final List<String> m55122s6() {
        ArrayList arrayList = new ArrayList();
        Iterator<Topic> it = this.f49188i.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCreate_puid());
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: t6 */
    public final String m55123t6() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49189j.get(0).getId());
        for (int i11 = 1; i11 < this.f49189j.size(); i11++) {
            TopicFolder topicFolder = this.f49189j.get(i11);
            if (topicFolder != null) {
                sb2.append(",");
                sb2.append(topicFolder.getId());
            }
        }
        return sb2.toString();
    }

    @NonNull
    /* renamed from: u6 */
    public final String m55124u6() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f49190k.get(0).getUuid());
        for (int i11 = 1; i11 < this.f49190k.size(); i11++) {
            Topic topic = this.f49190k.get(i11);
            if (topic != null) {
                sb2.append(",");
                sb2.append(topic.getUuid());
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D6 */
    public void m55037D6() {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "loadGroup...");
        if (!NetworkUtils.isNetworkAvailable(this)) {
            return;
        }
        this.f49164E.m61617b(this.f49185f.getBbsid(), this.f49185f.getId(), 256, new HashMap()).observe(this, this.f49173N);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X6 */
    public void m55060X6() {
        if (m55092z6()) {
            this.f49190k.clear();
            this.f49189j.clear();
        } else if (this.f49188i.size() >= this.f49163D) {
            this.f49187h.size();
            int i11 = this.f49163D;
            this.f49190k.clear();
            for (int i12 = 0; i12 < this.f49188i.size(); i12++) {
                if (i12 < i11) {
                    this.f49190k.add(this.f49188i.get(i12));
                }
            }
            C6518a.m23606k(this, getString(C8207R.string.group_choose_max_count, Integer.valueOf(this.f49163D))).m23623s();
        } else {
            this.f49190k.clear();
            if (this.f49169J == 3) {
                this.f49189j.addAll(this.f49187h);
            } else {
                this.f49190k.addAll(this.f49188i);
            }
        }
        if (this.f49185f != null) {
            this.f49167H = this.f49190k.size() + this.f49189j.size();
        }
        m55054U6();
        if (this.f49191l != null) {
            m55102N6();
        }
    }

    /* renamed from: y6 */
    private void m55090y6() {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "initReceiveData");
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        ArrayList parcelableArrayList = (ArrayList) C12265d.m47318b().m47321d("topicList");
        if (parcelableArrayList == null) {
            parcelableArrayList = extras.getParcelableArrayList("topicList");
        } else {
            C12265d.m47318b().m47320c("topicList");
        }
        if (parcelableArrayList != null) {
            this.f49188i.clear();
            this.f49188i.addAll(parcelableArrayList);
        }
        m55097G6();
    }

    /* renamed from: A6 */
    public final void m55093A6(boolean isShow) {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "isShowSeleftAll..isShow = " + isShow + this.f49169J);
        if (this.f49169J == 2) {
            isShow = false;
        }
        if (isShow) {
            this.f49181b.setVisibility(0);
        } else {
            this.f49181b.setVisibility(8);
        }
    }

    /* renamed from: C6 */
    public final void m55094C6() {
        m55097G6();
    }

    /* renamed from: G6 */
    public final void m55097G6() {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList..");
        if (this.f49169J == 2) {
            C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList ATTRIBUTEVALUE_TOPIC_MANAGE..");
            this.f49186g.setVisibility(8);
            this.f49187h.clear();
            this.f49188i.clear();
            m55093A6(false);
            this.f49191l.m55166M(true);
            m55102N6();
            this.f49162C.setLoadEnable(false);
            this.f49162C.m107019e();
            return;
        }
        int width = (int) ((C6515e.m23596a(this).getWidth() - C6514d.m23592a(this, 36.0f)) / 2.0f);
        if (this.f49202w == null) {
            this.f49202w = new HashMap<>();
        }
        this.f49202w.put("lastValue", this.f49203x);
        if (this.f49205z) {
            C6335d.m22919d().m23008u().mo22909i(f49151U, "loadTopicList isTopicFolder..");
            TopicFolder topicFolder = this.f49184e;
            if (topicFolder != null && topicFolder.getId() != 0) {
                if (!TextUtils.isEmpty(this.f49184e.getFolder_uuid())) {
                    this.f49202w.put("folder_uuid", this.f49184e.getFolder_uuid() + "");
                } else {
                    this.f49202w.put("folderId", this.f49184e.getId() + "");
                }
            } else {
                this.f49202w.put("folder_uuid", "");
            }
        } else {
            this.f49202w.put("folder_uuid", "");
        }
        if (this.f49184e.getId() != 0) {
            this.f49202w.put("folder_uuid", this.f49184e.getFolder_uuid() + "");
        }
        this.f49202w.put("pageSize", "20");
        CourseGroupClassItem courseGroupClassItem = this.f49196q;
        if (courseGroupClassItem != null) {
            this.f49202w.put("tags", C14531c.m56036i(courseGroupClassItem, 1));
        }
        this.f49201v.m61684d(this.f49185f.getBbsid(), width, this.f49202w).observe(this, this.f49174O);
    }

    /* renamed from: K6 */
    public final void m55099K6(TopicFolder selectFolder) {
        ((InterfaceC41941b) C32535s.m132430b().m135176k(new C14251c()).m135168c(C2989d.m4505b().m4506a(this.f49185f.getBbsid())).m160426g(InterfaceC41941b.class)).m169736A(AccountManager.m97946E().m97969F().getPuid(), this.f49185f.getBbsid(), m55123t6(), selectFolder.getId()).observe(this, new C14250b(selectFolder));
    }

    /* renamed from: Q6 */
    public final void m55104Q6(TopicFolder mFolder) {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "onBatchEditFolderClick...");
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", mFolder);
        bundle.putParcelable("group", this.f49185f);
        bundle.putString("batchEditTitle", "批量编辑");
        bundle.putInt(f49156Z, 1);
        m55035B6(this, bundle);
    }

    /* renamed from: R6 */
    public final void m55105R6() {
        if (m55103P6()) {
            if (this.f49169J == 1) {
                C6784m.m24779o(this.f49172M, true);
            } else {
                C6784m.m24779o(this.f49172M, false);
            }
            C6784m.m24778n(this.f49168I, 8);
            C6784m.m24778n(this.f49181b, 8);
            return;
        }
        C6784m.m24779o(this.f49172M, false);
        C6784m.m24778n(this.f49181b, 0);
    }

    /* renamed from: S6 */
    public final void m55106S6() {
        C6335d.m22919d().m23008u().mo22909i(f49151U, "openBatchEdit...");
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", this.f49184e);
        bundle.putParcelable("group", this.f49185f);
        bundle.putString("batchEditTitle", getString(C8207R.string.folder_management));
        bundle.putInt(f49156Z, 3);
        m55035B6(this, bundle);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: m6 */
    public final void m55116m6() {
        ((InterfaceC41941b) C32535s.m132430b().m135176k(new C14264p()).m135168c(C2989d.m4505b().m4506a(this.f49185f.getBbsid())).m160426g(InterfaceC41941b.class)).m169811u(AccountManager.m97946E().m97969F().getPuid(), this.f49185f.getBbsid(), m55123t6(), 1).observe(this, new C14263o());
    }

    /* renamed from: n6 */
    public final void m55117n6() {
        C14536h.m56046t().m56062w(this.f49184e);
        finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicFolder topicFolder;
        super.onActivityResult(requestCode, resultCode, data);
        if (!isFinishing()) {
            if (requestCode == 240) {
                if (resultCode == -1 && data != null && (topicFolder = (TopicFolder) data.getParcelableExtra("selectFolder")) != null) {
                    m55098H6(topicFolder);
                    return;
                }
                return;
            }
            if (requestCode == 13809) {
                if (resultCode == -1 && data != null && data.getExtras().getInt("folderType") != 2) {
                    this.f49203x = "";
                    m55097G6();
                    C14536h.m56046t().m56063x(this.f49184e);
                    return;
                }
                return;
            }
            if (requestCode == 65448 && resultCode == -1 && data != null && data.getExtras().getInt("folderType") != 2) {
                this.f49203x = "";
                m55097G6();
                C14536h.m56046t().m56063x(this.f49184e);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_batchedit_topicfolder);
        EventBus.getDefault().register(this);
        this.f49201v = (TopicListViewModel) new ViewModelProvider(this).get(TopicListViewModel.class);
        this.f49164E = (GroupModel) new ViewModelProvider(this).get(GroupModel.class);
        if (!m55120q6()) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        initView();
        m55088x6();
        m55090y6();
        m55037D6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe
    public void onRefreshData(C40753p event) {
        if (event.m165598a().equals("topicCheckList")) {
            this.f49161B.postDelayed(new RunnableC14254f(), 2500L);
            return;
        }
        if (event.m165598a().equals("recycleCount")) {
            if (this.f49185f != null) {
                if (event.m165600c() > 0) {
                    this.f49185f.setRecycleCount(event.m165600c());
                } else {
                    this.f49185f.setRecycleCount(0);
                }
                this.f49191l.m55172T(this.f49185f);
                m55102N6();
                return;
            }
            return;
        }
        if (event.m165598a().equals("recycle_recovery_list")) {
            this.f49161B.postDelayed(new RunnableC14255g(), 2500L);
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

    /* renamed from: q6 */
    public final boolean m55120q6() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return false;
        }
        this.f49184e = (TopicFolder) extras.getParcelable("folder");
        this.f49185f = (Group) extras.getParcelable("group");
        this.f49196q = (CourseGroupClassItem) extras.getParcelable("courseGroupClassInfo");
        this.f49165F = extras.getString("batchEditTitle", "");
        this.f49169J = extras.getInt(f49156Z, 0);
        if (this.f49185f == null) {
            return false;
        }
        if (this.f49184e == null) {
            this.f49184e = C14536h.m56046t().m56052j();
            this.f49205z = false;
        } else {
            this.f49205z = true;
        }
        return true;
    }

    @NonNull
    /* renamed from: r6 */
    public final HashMap<String, String> m55121r6(String json) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", puid);
        map.put("folderuuid_sort", json);
        return map;
    }

    /* renamed from: v6 */
    public final void m55125v6(Result result) {
        if (result.getStatus() == 1) {
            List<TopicFolder> folder_list = ((TopicList) result.getData()).getFolder_list();
            if (folder_list != null) {
                this.f49187h.clear();
                this.f49187h.addAll(folder_list);
                m55054U6();
                if (!this.f49187h.isEmpty()) {
                    this.f49191l.m55166M(true);
                }
                m55102N6();
                return;
            }
            return;
        }
        C6518a.m23606k(this, result.getMessage()).m23623s();
        this.f49192m.setVisibility(0);
    }

    /* renamed from: w6 */
    public final void m55126w6(Result data) {
        if (data.getStatus() == 1) {
            finish();
        }
        C14536h.m56046t().m56062w(this.f49184e);
        C14536h.m56046t().m56063x(this.f49184e);
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }
}
