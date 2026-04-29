package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.group.bean.SortTopicFolderBean;
import com.chaoxing.mobile.group.branch.TopicList;
import com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback;
import com.chaoxing.mobile.group.p230ui.BatchEditTagFolderAdapter;
import com.chaoxing.mobile.group.topic.C14536h;
import com.chaoxing.mobile.group.viewmodel.TopicListViewModel;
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
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p1063wv.C41243d;
import p1157zh.InterfaceC41941b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class BatchEditTagFolderActivity extends BaseActivity implements DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: C */
    public static final int f50581C = 241;

    /* renamed from: D */
    public static final int f50582D = 240;

    /* renamed from: E */
    public static final int f50583E = 20;

    /* renamed from: F */
    public static final int f50584F = 13809;

    /* renamed from: G */
    public static final int f50585G = 65448;

    /* renamed from: a */
    public Button f50588a;

    /* renamed from: b */
    public Button f50589b;

    /* renamed from: c */
    public Button f50590c;

    /* renamed from: d */
    public RecyclerView f50591d;

    /* renamed from: e */
    public TopicFolder f50592e;

    /* renamed from: f */
    public View f50593f;

    /* renamed from: i */
    public BatchEditTagFolderAdapter f50596i;

    /* renamed from: j */
    public View f50597j;

    /* renamed from: k */
    public TextView f50598k;

    /* renamed from: l */
    public ItemTouchHelper f50599l;

    /* renamed from: m */
    public DefaultItemTouchHelpCallback f50600m;

    /* renamed from: n */
    public Button f50601n;

    /* renamed from: p */
    public TopicListViewModel f50603p;

    /* renamed from: q */
    public HashMap<String, Object> f50604q;

    /* renamed from: s */
    public Observer f50606s;

    /* renamed from: w */
    public ListFooter f50610w;

    /* renamed from: g */
    public List<TopicFolder> f50594g = new ArrayList();

    /* renamed from: h */
    public ArrayList<TopicFolder> f50595h = new ArrayList<>();

    /* renamed from: o */
    public boolean f50602o = false;

    /* renamed from: r */
    public String f50605r = "";

    /* renamed from: t */
    public boolean f50607t = false;

    /* renamed from: u */
    public int f50608u = 0;

    /* renamed from: v */
    public Handler f50609v = new Handler();

    /* renamed from: x */
    public int f50611x = 100;

    /* renamed from: y */
    public boolean f50612y = false;

    /* renamed from: z */
    public Observer f50613z = new Observer() { // from class: com.chaoxing.mobile.group.ui.f
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            BatchEditTagFolderActivity.m56393T4(this.f55854a, (TData) obj);
        }
    };

    /* renamed from: A */
    public BatchEditTagFolderAdapter.InterfaceC14620d f50586A = new C14608d();

    /* renamed from: B */
    public DefaultItemTouchHelpCallback.InterfaceC14186a f50587B = new C14609e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$a */
    public class C14605a extends AbstractC33340c<Result> {
        public C14605a() {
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
            DataParser.parseResultStatus(BatchEditTagFolderActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$b */
    public class C14606b implements ListFooter.InterfaceC26135b {
        public C14606b() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$c */
    public class RunnableC14607c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14607c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BatchEditTagFolderActivity.this.m56415g6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$d */
    public class C14608d implements BatchEditTagFolderAdapter.InterfaceC14620d {
        public C14608d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.BatchEditTagFolderAdapter.InterfaceC14620d
        /* renamed from: a */
        public void mo56440a(TopicFolder topicFolder, boolean select) {
            if (topicFolder == null) {
                return;
            }
            if (!select) {
                BatchEditTagFolderActivity.this.m56421k6(topicFolder);
            } else {
                if (BatchEditTagFolderActivity.this.f50595h.size() >= BatchEditTagFolderActivity.this.f50611x) {
                    BatchEditTagFolderActivity batchEditTagFolderActivity = BatchEditTagFolderActivity.this;
                    C6518a.m23606k(batchEditTagFolderActivity, batchEditTagFolderActivity.getString(C8207R.string.group_choose_max_count, Integer.valueOf(batchEditTagFolderActivity.f50611x))).m23623s();
                    return;
                }
                BatchEditTagFolderActivity.this.f50595h.add(topicFolder);
            }
            BatchEditTagFolderActivity.this.m56418i6();
        }

        @Override // com.chaoxing.mobile.group.p230ui.BatchEditTagFolderAdapter.InterfaceC14620d
        /* renamed from: b */
        public void mo56441b(Topic topic, boolean select) {
            if (topic == null) {
                return;
            }
            if (!select) {
                BatchEditTagFolderActivity.this.m56420j6(topic);
            } else if (BatchEditTagFolderActivity.this.f50595h.size() >= BatchEditTagFolderActivity.this.f50611x) {
                BatchEditTagFolderActivity batchEditTagFolderActivity = BatchEditTagFolderActivity.this;
                C6518a.m23606k(batchEditTagFolderActivity, batchEditTagFolderActivity.getString(C8207R.string.group_choose_max_count, Integer.valueOf(batchEditTagFolderActivity.f50611x))).m23623s();
                return;
            }
            BatchEditTagFolderActivity.this.m56418i6();
        }

        @Override // com.chaoxing.mobile.group.p230ui.BatchEditTagFolderAdapter.InterfaceC14620d
        /* renamed from: c */
        public boolean mo56442c(TopicFolder topicFolder) {
            if (topicFolder == null) {
                return false;
            }
            return BatchEditTagFolderActivity.this.m56385H5(topicFolder);
        }

        @Override // com.chaoxing.mobile.group.p230ui.BatchEditTagFolderAdapter.InterfaceC14620d
        /* renamed from: d */
        public void mo56443d(BatchEditTagFolderAdapter.FolderViewHolder holder) {
            BatchEditTagFolderActivity.this.f50599l.startDrag(holder);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$e */
    public class C14609e implements DefaultItemTouchHelpCallback.InterfaceC14186a {
        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        public boolean onMove(int srcPosition, int targetPosition) {
            if (srcPosition != targetPosition && targetPosition >= 1 && targetPosition <= BatchEditTagFolderActivity.this.f50594g.size()) {
                BatchEditTagFolderActivity.this.f50590c.setVisibility(0);
                BatchEditTagFolderActivity.this.f50590c.setText(C8207R.string.comment_done);
                BatchEditTagFolderActivity.this.f50612y = true;
                BatchEditTagFolderActivity.this.f50596i.notifyItemMoved(srcPosition, targetPosition);
                Collections.swap(BatchEditTagFolderActivity.this.f50594g, srcPosition - 1, targetPosition - 1);
            }
            return true;
        }

        public C14609e() {
        }

        @Override // com.chaoxing.mobile.group.module.DefaultItemTouchHelpCallback.InterfaceC14186a
        /* renamed from: a */
        public void mo54804a(int adapterPosition) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$f */
    public class DialogInterfaceOnClickListenerC14610f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14610f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BatchEditTagFolderActivity.this.m56387J5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$g */
    public class C14611g implements Observer<C32518b<Result>> {
        public C14611g() {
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
                    BatchEditTagFolderActivity.this.f50595h.clear();
                    BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
                    BatchEditTagFolderActivity.this.m56389L5();
                }
                C6518a.m23606k(BatchEditTagFolderActivity.this, result.getMessage()).m23623s();
                return;
            }
            BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$h */
    public class C14612h extends AbstractC33340c<Result> {
        public C14612h() {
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
            DataParser.parseResultStatus(BatchEditTagFolderActivity.this, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$i */
    public class C14613i implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f50621a;

        public C14613i(final TopicFolder val$selectFolder) {
            this.f50621a = val$selectFolder;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
            if (stringTData.getResult() == 1) {
                BatchEditTagFolderActivity.this.m56410d6(this.f50621a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$j */
    public class C14614j implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ TopicFolder f50623a;

        public C14614j(final TopicFolder val$selectFolder) {
            this.f50623a = val$selectFolder;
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
                    BatchEditTagFolderActivity.this.f50595h.clear();
                    BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
                    BatchEditTagFolderActivity.this.m56410d6(this.f50623a);
                }
                C6518a.m23606k(BatchEditTagFolderActivity.this, result.getMessage()).m23623s();
                return;
            }
            BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$k */
    public class ViewOnClickListenerC14615k implements View.OnClickListener {
        public ViewOnClickListenerC14615k() {
        }

        public /* synthetic */ ViewOnClickListenerC14615k(BatchEditTagFolderActivity batchEditTagFolderActivity, C14606b c14606b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft2) {
                BatchEditTagFolderActivity.this.m56423m6();
            } else if (id2 == C8207R.id.btnLeft) {
                BatchEditTagFolderActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                if (BatchEditTagFolderActivity.this.f50612y) {
                    BatchEditTagFolderActivity.this.m56430r6();
                } else if (!BatchEditTagFolderActivity.this.f50607t) {
                    BatchEditTagFolderActivity.this.m56386I5();
                } else {
                    BatchEditTagFolderActivity batchEditTagFolderActivity = BatchEditTagFolderActivity.this;
                    batchEditTagFolderActivity.m56390O5(true, batchEditTagFolderActivity.f50592e);
                }
            } else if (id2 == C8207R.id.viewReload) {
                BatchEditTagFolderActivity.this.m56403Z5();
            } else if (id2 == C8207R.id.btn_move) {
                BatchEditTagFolderActivity.this.m56425n6();
            } else if (id2 == C8207R.id.btn_delete) {
                BatchEditTagFolderActivity.this.m56429q6();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.BatchEditTagFolderActivity$l */
    public class C14616l implements LoaderManager.LoaderCallbacks<Result> {
        public C14616l() {
        }

        public /* synthetic */ C14616l(BatchEditTagFolderActivity batchEditTagFolderActivity, C14606b c14606b) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            BatchEditTagFolderActivity.this.f50593f.setVisibility(8);
            int id2 = loader.getId();
            BatchEditTagFolderActivity.this.getSupportLoaderManager().destroyLoader(id2);
            if (id2 != 241) {
                return;
            }
            BatchEditTagFolderActivity.this.m56396U5(data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 241) {
                return null;
            }
            DataLoader dataLoader = new DataLoader(BatchEditTagFolderActivity.this, args);
            dataLoader.setOnCompleteListener(BatchEditTagFolderActivity.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d6 */
    public void m56410d6(TopicFolder selectFolder) {
        this.f50602o = true;
        this.f50605r = "";
        m56403Z5();
        C14536h.m56046t().m56062w(this.f50592e);
        C14536h.m56046t().m56062w(selectFolder);
        m56418i6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k6 */
    public void m56421k6(TopicFolder topicFolder) {
        TopicFolder topicFolder2;
        for (int i11 = 0; i11 < this.f50595h.size() && (topicFolder2 = this.f50595h.get(i11)) != null; i11++) {
            if (C26117w.m106852d(topicFolder2.getFolder_uuid(), topicFolder.getFolder_uuid())) {
                this.f50595h.remove(i11);
                return;
            }
        }
    }

    /* renamed from: G5 */
    private void m56384G5() {
        if (this.f50602o && this.f50594g.isEmpty()) {
            finish();
        }
        this.f50602o = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H5 */
    public boolean m56385H5(TopicFolder topicFolder) {
        Iterator<TopicFolder> it = this.f50595h.iterator();
        while (it.hasNext()) {
            TopicFolder next = it.next();
            if (!C26117w.m106867s(next.getFolder_uuid()) && C26117w.m106852d(topicFolder.getFolder_uuid(), next.getFolder_uuid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I5 */
    public void m56386I5() {
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", true);
        bundle.putInt("from", 61217);
        bundle.putBoolean("isResFolder", false);
        intent.putExtras(bundle);
        startActivityForResult(intent, 13809);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J5 */
    public void m56387J5() {
        this.f50593f.setVisibility(0);
        ArrayList<TopicFolder> arrayList = this.f50595h;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        m56388K5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L5 */
    public void m56389L5() {
        this.f50605r = "";
        m56403Z5();
        C14536h.m56046t().m56062w(this.f50592e);
        m56418i6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O5 */
    public void m56390O5(boolean isCreate, TopicFolder folder) {
        Intent intent = new Intent(this, (Class<?>) TopicCreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCreate", isCreate);
        bundle.putInt("from", 61217);
        bundle.putBoolean("isResFolder", false);
        if (!isCreate) {
            bundle.putParcelable("folder", folder);
            intent.putExtras(bundle);
            startActivityForResult(intent, 65448);
        } else {
            TopicFolder topicFolder = this.f50592e;
            bundle.putInt("rootFolderId", topicFolder != null ? topicFolder.getId() : 0);
            intent.putExtras(bundle);
            startActivityForResult(intent, 13809);
        }
    }

    @NonNull
    /* renamed from: R5 */
    private String m56392R5() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f50595h.get(0).getId());
        for (int i11 = 1; i11 < this.f50595h.size(); i11++) {
            TopicFolder topicFolder = this.f50595h.get(i11);
            if (topicFolder != null) {
                sb2.append(",");
                sb2.append(topicFolder.getId());
            }
        }
        return sb2.toString();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m56393T4(BatchEditTagFolderActivity batchEditTagFolderActivity, TData tData) {
        batchEditTagFolderActivity.f50593f.setVisibility(8);
        if (tData.getResult() != 1) {
            C6518a.m23606k(batchEditTagFolderActivity, tData.getErrorMsg()).m23623s();
            batchEditTagFolderActivity.f50597j.setVisibility(0);
            batchEditTagFolderActivity.f50610w.m107021g();
            return;
        }
        TopicList topicList = (TopicList) tData.getData();
        C26117w.m106867s(batchEditTagFolderActivity.f50605r);
        topicList.getList();
        batchEditTagFolderActivity.f50608u = topicList.getLastPage();
        batchEditTagFolderActivity.f50605r = topicList.getLastValue();
        List<TopicFolder> folder_list = topicList.getFolder_list();
        if (folder_list != null) {
            batchEditTagFolderActivity.f50594g.clear();
            batchEditTagFolderActivity.f50594g.addAll(folder_list);
            batchEditTagFolderActivity.m56418i6();
            if (!batchEditTagFolderActivity.f50594g.isEmpty()) {
                batchEditTagFolderActivity.f50596i.m56460y(true);
            }
        }
        batchEditTagFolderActivity.f50596i.notifyDataSetChanged();
        if (batchEditTagFolderActivity.f50608u != 1) {
            batchEditTagFolderActivity.f50610w.setLoadEnable(true);
            batchEditTagFolderActivity.f50610w.m107021g();
        } else {
            batchEditTagFolderActivity.f50610w.setLoadEnable(true);
            batchEditTagFolderActivity.f50610w.m107019e();
            batchEditTagFolderActivity.f50609v.postDelayed(batchEditTagFolderActivity.new RunnableC14607c(), 100L);
        }
    }

    @NonNull
    /* renamed from: T5 */
    private String m56394T5() {
        return new StringBuilder().toString();
    }

    /* renamed from: V5 */
    private void m56397V5() {
        C14606b c14606b = null;
        this.f50588a.setOnClickListener(new ViewOnClickListenerC14615k(this, c14606b));
        this.f50589b.setOnClickListener(new ViewOnClickListenerC14615k(this, c14606b));
        this.f50590c.setOnClickListener(new ViewOnClickListenerC14615k(this, c14606b));
        this.f50597j.setOnClickListener(new ViewOnClickListenerC14615k(this, c14606b));
        this.f50601n.setOnClickListener(new ViewOnClickListenerC14615k(this, c14606b));
        DefaultItemTouchHelpCallback defaultItemTouchHelpCallback = new DefaultItemTouchHelpCallback(this.f50587B);
        this.f50600m = defaultItemTouchHelpCallback;
        defaultItemTouchHelpCallback.m54801a(true);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(this.f50600m);
        this.f50599l = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(this.f50591d);
    }

    /* renamed from: X5 */
    private boolean m56401X5() {
        return this.f50595h.size() == this.f50594g.size();
    }

    /* renamed from: Y5 */
    public static void m56402Y5(Activity activity, Bundle data) {
        Intent intent = new Intent(activity, (Class<?>) BatchEditTagFolderActivity.class);
        intent.putExtras(data);
        activity.startActivity(intent);
    }

    /* renamed from: b6 */
    private void m56407b6(TopicFolder selectFolder) {
        this.f50593f.setVisibility(0);
        if (this.f50595h.isEmpty()) {
            m56412e6(selectFolder);
        } else {
            m56409c6(selectFolder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g6 */
    public void m56415g6() {
        if (this.f50610w.getStatus() == 2) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f50591d.getLayoutManager();
            if (this.f50591d.getAdapter().getItemCount() - this.f50596i.m56454s().size() > linearLayoutManager.findLastVisibleItemPosition() - linearLayoutManager.findFirstVisibleItemPosition()) {
                this.f50610w.setLoadEnable(true);
                this.f50610w.m107019e();
                this.f50596i.m56457v(true);
            } else {
                this.f50596i.m56457v(false);
                this.f50610w.setLoadEnable(false);
            }
            this.f50596i.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i6 */
    public void m56418i6() {
        if (this.f50595h.isEmpty()) {
            this.f50601n.setTextColor(Color.parseColor(WheelView.f45511y));
            this.f50601n.setBackgroundColor(0);
            m56427p6();
        } else {
            this.f50601n.setTextColor(-1);
            this.f50601n.setBackgroundColor(getResources().getColor(C8207R.color.color_commen_del));
            m56426o6();
        }
        if (m56401X5()) {
            this.f50589b.setText("取消全选");
        } else {
            this.f50589b.setText("全选");
        }
        m56384G5();
    }

    private void initView() {
        this.f50588a = (Button) findViewById(C8207R.id.btnLeft);
        Button button = (Button) findViewById(C8207R.id.btnLeft2);
        this.f50589b = button;
        button.setVisibility(0);
        this.f50589b.setTextColor(Color.parseColor("#0099ff"));
        this.f50601n = (Button) findViewById(C8207R.id.btn_delete);
        Button button2 = (Button) findViewById(C8207R.id.btnRight);
        this.f50590c = button2;
        button2.setVisibility(8);
        this.f50590c.setText(getString(C8207R.string.menu_group_list_new_folder));
        this.f50590c.setTextColor(Color.parseColor("#0099ff"));
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rvTopicFolder);
        this.f50591d = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f50593f = findViewById(C8207R.id.pbWait);
        View viewFindViewById = findViewById(C8207R.id.viewReload);
        this.f50597j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50598k = textView;
        textView.setText(getString(C8207R.string.common_batch_edit));
        BatchEditTagFolderAdapter batchEditTagFolderAdapter = new BatchEditTagFolderAdapter(this, this.f50594g);
        this.f50596i = batchEditTagFolderAdapter;
        batchEditTagFolderAdapter.m56458w(this.f50586A);
        this.f50596i.m56459x(this.f50595h);
        ListFooter listFooter = new ListFooter(this);
        this.f50610w = listFooter;
        listFooter.setOnLoadMoreListener(new C14606b());
        this.f50610w.setLoadEnable(false);
        this.f50596i.m56453r(this.f50610w);
        this.f50591d.setAdapter(this.f50596i);
        m56418i6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n6 */
    public void m56425n6() {
        if (this.f50595h.isEmpty()) {
            return;
        }
        int size = this.f50595h.size();
        int i11 = this.f50611x;
        if (size >= i11) {
            C6518a.m23606k(this, getString(C8207R.string.group_choose_max_count, Integer.valueOf(i11))).m23623s();
        } else {
            C14536h.m56044o(this, this.f50592e, null, this.f50595h, null, null, 240);
        }
    }

    /* renamed from: o6 */
    private void m56426o6() {
        this.f50601n.setClickable(true);
    }

    /* renamed from: p6 */
    private void m56427p6() {
        this.f50601n.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q6 */
    public void m56429q6() {
        if (this.f50595h.isEmpty()) {
            return;
        }
        new CustomerDialog(this).m24883z(C8207R.string.group_list_delete_folder_message).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC14610f()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public void m56430r6() {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        for (TopicFolder topicFolder : this.f50594g) {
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
        HashMap<String, String> mapM56391P5 = m56391P5(C41243d.m166798a().m107913D(arrayList));
        if (mapM56391P5 == null) {
            return;
        }
        String strM86937X8 = C21883s.m86937X8();
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86937X8);
        bundle.putSerializable("fieldsMap", mapM56391P5);
        getSupportLoaderManager().initLoader(241, bundle, new C14616l(this, null));
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId == 241) {
            DataParser.parseResultStatus(context, result);
        }
    }

    /* renamed from: K5 */
    private void m56388K5() {
        ((InterfaceC41941b) C32535s.m132430b().m135176k(new C14612h()).m135168c(C2986a.f3179e).m160426g(InterfaceC41941b.class)).m169811u(AccountManager.m97946E().m97969F().getPuid(), null, m56392R5(), 1).observe(this, new C14611g());
    }

    @NonNull
    /* renamed from: P5 */
    private HashMap<String, String> m56391P5(String json) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        HashMap<String, String> map = new HashMap<>();
        map.put("puid", puid);
        map.put("folderuuid_sort", json);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U5 */
    public void m56396U5(Result data) {
        if (data.getStatus() == 1) {
            finish();
        }
        C14536h.m56046t().m56062w(this.f50592e);
        C14536h.m56046t().m56063x(this.f50592e);
        C6518a.m23606k(this, data.getMessage()).m23623s();
    }

    /* renamed from: W5 */
    private void m56399W5() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            return;
        }
        ArrayList parcelableArrayList = (ArrayList) C12265d.m47318b().m47321d("folderList");
        if (parcelableArrayList == null) {
            parcelableArrayList = extras.getParcelableArrayList("folderList");
        } else {
            C12265d.m47318b().m47320c("topicList");
        }
        if (parcelableArrayList != null) {
            this.f50594g.clear();
            this.f50594g.addAll(parcelableArrayList);
            m56418i6();
            if (!this.f50594g.isEmpty()) {
                this.f50596i.m56460y(true);
            }
            this.f50596i.notifyDataSetChanged();
            this.f50593f.setVisibility(8);
            this.f50597j.setVisibility(8);
            this.f50610w.m107021g();
            return;
        }
        this.f50597j.setVisibility(0);
        this.f50610w.m107021g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z5 */
    public void m56403Z5() {
        m56405a6();
    }

    /* renamed from: a6 */
    private void m56405a6() {
        TopicFolder topicFolder;
        int width = (int) ((C6515e.m23596a(this).getWidth() - C6514d.m23592a(this, 36.0f)) / 2.0f);
        if (this.f50604q == null) {
            this.f50604q = new HashMap<>();
        }
        this.f50604q.put("lastValue", this.f50605r);
        if (this.f50607t && (topicFolder = this.f50592e) != null && topicFolder.getId() != 0) {
            this.f50604q.put("folderId", this.f50592e.getId() + "");
        } else {
            this.f50604q.put("folderId", "0");
        }
        if (this.f50592e.getId() != 0) {
            this.f50604q.put("folderId", Integer.valueOf(this.f50592e.getId()));
        }
        this.f50604q.put("pageSize", "20");
        this.f50603p.m61684d("", width, this.f50604q).observe(this, this.f50613z);
    }

    /* renamed from: c6 */
    private void m56409c6(TopicFolder selectFolder) {
        ((InterfaceC41941b) C32535s.m132430b().m135176k(new C14605a()).m135168c(C2986a.f3179e).m160426g(InterfaceC41941b.class)).m169736A(AccountManager.m97946E().m97969F().getPuid(), null, m56392R5(), selectFolder.getId()).observe(this, new C14614j(selectFolder));
    }

    /* renamed from: e6 */
    private void m56412e6(TopicFolder selectFolder) {
        String strM56394T5 = m56394T5();
        if (this.f50606s == null) {
            this.f50606s = new C14613i(selectFolder);
        }
        this.f50603p.m61685e(null, strM56394T5, selectFolder.getFolder_uuid()).observe(this, this.f50606s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m6 */
    public void m56423m6() {
        if (m56401X5()) {
            this.f50595h.clear();
        } else if (this.f50594g.size() >= this.f50611x) {
            if (this.f50594g.size() >= this.f50611x) {
                this.f50595h.clear();
                for (int i11 = 0; i11 < this.f50594g.size(); i11++) {
                    if (i11 <= this.f50611x) {
                        this.f50595h.add(this.f50594g.get(i11));
                    }
                }
            } else {
                this.f50595h.clear();
                for (int i12 = 0; i12 < this.f50594g.size(); i12++) {
                    this.f50595h.add(this.f50594g.get(i12));
                }
            }
            C6518a.m23606k(this, getString(C8207R.string.group_choose_max_count, Integer.valueOf(this.f50611x))).m23623s();
        } else {
            this.f50595h.clear();
            this.f50595h.addAll(this.f50594g);
        }
        m56418i6();
        this.f50596i.notifyDataSetChanged();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        TopicFolder topicFolder;
        super.onActivityResult(requestCode, resultCode, data);
        if (!isFinishing()) {
            if (requestCode == 240) {
                if (resultCode == -1 && data != null && (topicFolder = (TopicFolder) data.getParcelableExtra("selectFolder")) != null) {
                    m56407b6(topicFolder);
                    return;
                }
                return;
            }
            if (requestCode == 13809) {
                if (resultCode == -1 && data != null && data.getExtras().getInt("folderType") != 2) {
                    this.f50605r = "";
                    m56405a6();
                    C14536h.m56046t().m56063x(this.f50592e);
                    return;
                }
                return;
            }
            if (requestCode == 65448 && resultCode == -1 && data != null && data.getExtras().getInt("folderType") != 2) {
                this.f50605r = "";
                m56405a6();
                C14536h.m56046t().m56063x(this.f50592e);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_batchedit_tagfolder);
        this.f50603p = (TopicListViewModel) new ViewModelProvider(this).get(TopicListViewModel.class);
        initView();
        m56397V5();
        m56399W5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j6 */
    public void m56420j6(Topic topic) {
    }
}
