package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.AtMe;
import com.chaoxing.mobile.group.C13670a;
import com.chaoxing.mobile.group.C13672b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.User4AtMe;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.p230ui.C15915p2;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AtMeActivity extends BaseActivity {

    /* renamed from: j */
    public static final int f50472j = 1;

    /* renamed from: k */
    public static final int f50473k = 20;

    /* renamed from: l */
    public static final String f50474l = "AtMeActivity";

    /* renamed from: a */
    public Button f50475a;

    /* renamed from: b */
    public TextView f50476b;

    /* renamed from: c */
    public ListView f50477c;

    /* renamed from: d */
    public View f50478d;

    /* renamed from: e */
    public View f50479e;

    /* renamed from: f */
    public List<AtMe> f50480f = new ArrayList();

    /* renamed from: g */
    public C13670a f50481g;

    /* renamed from: h */
    public ViewTopicListFooter f50482h;

    /* renamed from: i */
    public int f50483i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$a */
    public class ViewOnClickListenerC14577a implements View.OnClickListener {
        public ViewOnClickListenerC14577a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AtMeActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$b */
    public class C14578b implements AdapterView.OnItemClickListener {
        public C14578b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            if (CommonUtils.isFastClick()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(AtMeActivity.f50474l, "ItemClick...mLvAtMe....");
            AtMeActivity.this.m56272h5((AtMe) adapterView.getItemAtPosition(i11));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$c */
    public class C14579c implements ViewTopicListFooter.InterfaceC15833c {
        public C14579c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            AtMeActivity.this.m56271g5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$d */
    public class C14580d implements AbsListView.OnScrollListener {
        public C14580d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && AtMeActivity.this.f50482h.getState() == 0 && AtMeActivity.this.f50482h.m61057f()) {
                AtMeActivity.this.f50482h.m61060i();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$e */
    public class ViewOnClickListenerC14581e implements View.OnClickListener {
        public ViewOnClickListenerC14581e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AtMeActivity.this.m56271g5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$f */
    public class C14582f implements C15915p2.b {

        /* renamed from: a */
        public final /* synthetic */ AtMe f50489a;

        public C14582f(final AtMe val$item) {
            this.f50489a = val$item;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15915p2.b
        /* renamed from: a */
        public void mo52239a(int msgId) {
            if (AtMeActivity.this.isFinishing()) {
                return;
            }
            this.f50489a.setIsRead(1);
            AtMeActivity.this.f50481g.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.AtMeActivity$g */
    public final class C14583g implements LoaderManager.LoaderCallbacks<TDataList<AtMe>> {
        public C14583g() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<AtMe>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new DataListLoader(AtMeActivity.this, args, AtMe.class, false);
            }
            return null;
        }

        public /* synthetic */ C14583g(AtMeActivity atMeActivity, ViewOnClickListenerC14577a viewOnClickListenerC14577a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<AtMe>> loader, TDataList<AtMe> data) {
            AtMeActivity.this.getSupportLoaderManager().destroyLoader(1);
            AtMeActivity.this.f50478d.setVisibility(8);
            AtMeActivity.this.f50482h.m61058g();
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                C6518a.m23606k(AtMeActivity.this, errorMsg).m23623s();
                if (AtMeActivity.this.f50480f.isEmpty()) {
                    AtMeActivity.this.f50479e.setVisibility(0);
                    return;
                }
                return;
            }
            C13672b.m52568d().m52574i(0);
            AtMeActivity.this.f50483i = data.getData().getAllCount();
            for (AtMe atMe : data.getData().getList()) {
                if (atMe.getUsers() != null) {
                    for (User4AtMe user4AtMe : atMe.getUsers()) {
                        user4AtMe.setName("@" + user4AtMe.getName());
                    }
                }
            }
            AtMeActivity.this.f50480f.addAll(data.getData().getList());
            AtMeActivity.this.f50481g.notifyDataSetChanged();
            if (AtMeActivity.this.f50480f.size() < AtMeActivity.this.f50483i) {
                AtMeActivity.this.f50482h.m61059h(true, false);
            } else if (AtMeActivity.this.f50480f.isEmpty()) {
                AtMeActivity.this.f50482h.m61059h(false, false);
            } else {
                AtMeActivity.this.f50482h.m61059h(false, true);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<AtMe>> loader) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g5 */
    public void m56271g5() {
        this.f50479e.setVisibility(8);
        int size = (this.f50480f.size() / 20) + 1;
        if (size == 1) {
            this.f50478d.setVisibility(0);
        }
        String strM87222qb = C21883s.m87222qb(AccountManager.m97946E().m97969F().getPuid(), 5, "", (int) C6514d.m23592a(this, 64.0f), size, 20);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87222qb);
        getSupportLoaderManager().initLoader(1, bundle, new C14583g(this, null));
    }

    private void initView() {
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f50475a = button;
        button.setOnClickListener(new ViewOnClickListenerC14577a());
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50476b = textView;
        textView.setText("@我的");
        this.f50477c = (ListView) findViewById(C8207R.id.lvAtMe);
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this);
        this.f50482h = viewTopicListFooter;
        viewTopicListFooter.m61055d("没有更多内容了");
        this.f50477c.addFooterView(this.f50482h);
        C13670a c13670a = new C13670a(this, this.f50480f);
        this.f50481g = c13670a;
        this.f50477c.setAdapter((ListAdapter) c13670a);
        this.f50477c.setOnItemClickListener(new C14578b());
        this.f50482h.setTopicListFooterListener(new C14579c());
        this.f50477c.setOnScrollListener(new C14580d());
        this.f50478d = findViewById(C8207R.id.viewLoading);
        View viewFindViewById = findViewById(C8207R.id.viewReload);
        this.f50479e = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC14581e());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m56272h5(final AtMe item) {
        if (item.getIsRead() == 0) {
            new C15915p2().m61434d(new C14582f(item));
        }
        int atType = item.getAtType();
        if (atType == 0) {
            atType = 1;
        }
        C6335d.m22919d().m23008u().mo22909i(f50474l, "locationReply...type-" + atType);
        if (atType == 1) {
            if (item.getCircle() != null) {
                Group group = new Group();
                group.setId(item.getCircle().getId() + "");
                Topic topic = new Topic();
                topic.setId(item.getTopic_id());
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 3);
                topicArgsBean.setPosition(item.getReplyCurNum());
                topicArgsBean.setReplyId(item.getId());
                topicArgsBean.setShowFrom(true);
                C14108f0.m54197h().m54217p(this, topicArgsBean);
                Intent intent = new Intent(this, (Class<?>) TopicBodyActivity.class);
                Bundle bundle = new Bundle();
                bundle.putInt("from", 3);
                bundle.putInt("position", item.getReplyCurNum());
                bundle.putString("groupId", item.getCircle().getId() + "");
                bundle.putLong("topicId", item.getTopic_id());
                bundle.putLong(C33668q.f128739i, (long) item.getId());
                bundle.putBoolean("showFrom", true);
                intent.putExtra("args", bundle);
                startActivity(intent);
                return;
            }
            return;
        }
        if (atType == 2) {
            if (item.getNote() != null) {
                Intent intent2 = new Intent(this, (Class<?>) ShowNoteActivity.class);
                intent2.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
                intent2.putExtra("noteId", item.getNoteCid());
                startActivity(intent2);
                return;
            }
            return;
        }
        if (atType == 3 && item.getNotice() != null) {
            Intent intent3 = new Intent(this, (Class<?>) NoticeBodyActivity.class);
            intent3.addFlags(268435456);
            intent3.putExtra(C33668q.f128738h, item.getNoticeId());
            startActivity(intent3);
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_at_me);
        initView();
        m56271g5();
        NBSAppInstrumentation.activityCreateEndIns();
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
}
