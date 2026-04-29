package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.C14537u;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.bean.ScoreItem;
import com.chaoxing.mobile.group.p230ui.C15890j3;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReplyBatchScoringActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public TopicDetailViewModel f54745a;

    /* renamed from: b */
    public CToolbar f54746b;

    /* renamed from: c */
    public ActionView f54747c;

    /* renamed from: d */
    public AppCompatTextView f54748d;

    /* renamed from: e */
    public ActionView f54749e;

    /* renamed from: f */
    public ListView f54750f;

    /* renamed from: h */
    public C15890j3 f54752h;

    /* renamed from: m */
    public TextView f54757m;

    /* renamed from: n */
    public String f54758n;

    /* renamed from: o */
    public Topic f54759o;

    /* renamed from: p */
    public Group f54760p;

    /* renamed from: q */
    public boolean f54761q;

    /* renamed from: t */
    public int f54764t;

    /* renamed from: u */
    public LiveData<TDataList<TopicReply>> f54765u;

    /* renamed from: w */
    public C14537u f54767w;

    /* renamed from: x */
    public boolean f54768x;

    /* renamed from: y */
    public boolean f54769y;

    /* renamed from: z */
    public boolean f54770z;

    /* renamed from: g */
    public List<TopicReply> f54751g = new ArrayList();

    /* renamed from: i */
    public List<TopicReply> f54753i = new ArrayList();

    /* renamed from: j */
    public List<TopicReply> f54754j = new ArrayList();

    /* renamed from: k */
    public OperationAuth f54755k = new OperationAuth();

    /* renamed from: l */
    public List<TopicReply> f54756l = new ArrayList();

    /* renamed from: r */
    public String f54762r = "";

    /* renamed from: s */
    public String f54763s = "";

    /* renamed from: v */
    public int f54766v = 1080;

    /* renamed from: A */
    public C15890j3.c f54743A = new C15600c();

    /* renamed from: B */
    public CToolbar.InterfaceC8173c f54744B = new C15604g();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$a */
    public class C15598a implements AbsListView.OnScrollListener {
        public C15598a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (totalItemCount <= 0 || visibleItemCount + firstVisibleItem != totalItemCount || TopicReplyBatchScoringActivity.this.f54770z) {
                return;
            }
            TopicReplyBatchScoringActivity.this.m60426w5();
            TopicReplyBatchScoringActivity.this.f54770z = true;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$b */
    public class C15599b implements AdapterView.OnItemClickListener {
        public C15599b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(100L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (((TopicReply) parent.getItemAtPosition(position)) == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            CheckBox checkBox = (CheckBox) view.findViewById(position);
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$c */
    public class C15600c implements C15890j3.c {
        public C15600c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15890j3.c
        /* renamed from: a */
        public boolean mo60429a(TopicReply item) {
            Iterator it = TopicReplyBatchScoringActivity.this.f54756l.iterator();
            while (it.hasNext()) {
                if (item.getId() == ((TopicReply) it.next()).getId()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15890j3.c
        /* renamed from: b */
        public void mo60430b(CompoundButton compoundButton, TopicReply item, boolean checked) {
            if (checked) {
                TopicReplyBatchScoringActivity.this.f54756l.add(item);
            } else {
                Iterator it = TopicReplyBatchScoringActivity.this.f54756l.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((TopicReply) it.next()).getId() == item.getId()) {
                        it.remove();
                        break;
                    }
                }
            }
            TopicReplyBatchScoringActivity.this.m60404A5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$d */
    public class C15601d implements Observer<TDataList<TopicReply>> {
        public C15601d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataList<TopicReply> topicReplyTDataList) {
            TopicReplyBatchScoringActivity.this.f54770z = false;
            if (topicReplyTDataList.getResult() != 1 || topicReplyTDataList.getData() == null) {
                return;
            }
            TList<TopicReply> data = topicReplyTDataList.getData();
            if (C26117w.m106867s(TopicReplyBatchScoringActivity.this.f54763s)) {
                TopicReplyBatchScoringActivity.this.f54753i.clear();
            }
            TopicReplyBatchScoringActivity.this.f54763s = data.getLastValue();
            data.getLastPage();
            List<TopicReply> list = data.getList();
            if (!C26117w.m106867s(data.getLastAuxValue())) {
                TopicReplyBatchScoringActivity.this.f54762r = data.getLastAuxValue();
            }
            for (int i11 = 0; i11 < TopicReplyBatchScoringActivity.this.f54753i.size(); i11++) {
                TopicReply topicReply = (TopicReply) TopicReplyBatchScoringActivity.this.f54753i.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < list.size()) {
                        TopicReply topicReply2 = list.get(i12);
                        if (topicReply.getId() == topicReply2.getId()) {
                            topicReply.setScore(topicReply2.getScore());
                            topicReply.setSecond_data(topicReply2.getSecond_data());
                            list.remove(i12);
                            break;
                        }
                        i12++;
                    }
                }
            }
            if (list.size() > 0) {
                TopicReplyBatchScoringActivity.this.f54753i.addAll(list);
                if (TopicReplyBatchScoringActivity.this.f54761q) {
                    TopicReplyBatchScoringActivity.this.f54756l.addAll(list);
                }
                TopicReplyBatchScoringActivity.this.f54752h.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$e */
    public class C15602e implements C14537u.f {

        /* renamed from: a */
        public final /* synthetic */ double f54775a;

        /* renamed from: b */
        public final /* synthetic */ Context f54776b;

        /* renamed from: c */
        public final /* synthetic */ String f54777c;

        /* renamed from: d */
        public final /* synthetic */ int f54778d;

        /* renamed from: e */
        public final /* synthetic */ String f54779e;

        @Override // com.chaoxing.mobile.group.C14537u.f
        /* renamed from: a */
        public void mo49484a(int score) {
            if (score == this.f54775a) {
                return;
            }
            if (TopicReplyBatchScoringActivity.this.f54768x) {
                C6518a.m23606k(this.f54776b, "正在打分中请稍后...").m23623s();
                return;
            }
            TopicReplyBatchScoringActivity.this.m60428y5(this.f54776b, this.f54777c, this.f54778d, score + "", this.f54779e);
        }

        public C15602e(final double val$beforeScore, final Context val$context, final String val$resid, final int val$puid, final String val$bbsid) {
            this.f54775a = val$beforeScore;
            this.f54776b = val$context;
            this.f54777c = val$resid;
            this.f54778d = val$puid;
            this.f54779e = val$bbsid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$f */
    public class C15603f implements Observer<TData<List<ScoreItem>>> {
        public C15603f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<List<ScoreItem>> topicReplyTDataList) {
            TopicReplyBatchScoringActivity.this.f54768x = false;
            if (topicReplyTDataList == null || topicReplyTDataList.getData() == null || topicReplyTDataList.getResult() != 1) {
                String errorMsg = topicReplyTDataList.getErrorMsg();
                if (C26117w.m106867s(errorMsg)) {
                    C6518a.m23606k(TopicReplyBatchScoringActivity.this, "网络通信出现问题，获取数据失败，稍后再试试吧").m23623s();
                    return;
                } else {
                    C6518a.m23606k(TopicReplyBatchScoringActivity.this, errorMsg).m23623s();
                    return;
                }
            }
            C6518a.m23606k(TopicReplyBatchScoringActivity.this, topicReplyTDataList.getMsg()).m23623s();
            TopicReplyBatchScoringActivity.this.f54769y = true;
            TopicReplyBatchScoringActivity.this.f54753i.clear();
            TopicReplyBatchScoringActivity.this.f54756l.clear();
            TopicReplyBatchScoringActivity.this.m60404A5();
            TopicReplyBatchScoringActivity.this.f54763s = "";
            TopicReplyBatchScoringActivity.this.f54762r = "";
            TopicReplyBatchScoringActivity.this.m60426w5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicReplyBatchScoringActivity$g */
    public class C15604g implements CToolbar.InterfaceC8173c {
        public C15604g() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == TopicReplyBatchScoringActivity.this.f54747c) {
                TopicReplyBatchScoringActivity.this.onBackPressed();
            } else {
                if (view != TopicReplyBatchScoringActivity.this.f54746b.getLeftAction2() || TopicReplyBatchScoringActivity.this.f54753i == null) {
                    return;
                }
                TopicReplyBatchScoringActivity.this.m60424z5();
            }
        }
    }

    /* renamed from: y5 */
    public void m60428y5(Context context, String resid, int puid, final String score, String bbsid) {
        this.f54768x = true;
        this.f54745a.m61677w(puid, resid, Integer.parseInt(score), bbsid).observe(this, new C15603f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A5 */
    public void m60404A5() {
        if (this.f54757m != null) {
            if (this.f54756l.size() == 0) {
                this.f54757m.setBackgroundColor(Color.parseColor("#F5F6F8"));
                this.f54757m.setTextColor(Color.parseColor("#999999"));
                this.f54757m.setEnabled(false);
            } else {
                this.f54757m.setBackgroundColor(Color.parseColor("#0099ff"));
                this.f54757m.setTextColor(Color.parseColor("#FFFFFF"));
                this.f54757m.setEnabled(true);
            }
            if (this.f54746b.getLeftAction2() != null) {
                if (this.f54756l.size() == 0 || this.f54756l.size() != this.f54753i.size() + this.f54754j.size()) {
                    this.f54746b.getLeftAction2().setText(getString(C25727R.string.public_select_all));
                    this.f54761q = false;
                } else {
                    this.f54746b.getLeftAction2().setText(getString(C25727R.string.public_cancel_select_all));
                    this.f54761q = true;
                }
            }
        }
    }

    /* renamed from: u5 */
    private void m60422u5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f54746b = cToolbar;
        cToolbar.setOnActionClickListener(this.f54744B);
        this.f54747c = this.f54746b.getLeftAction();
        this.f54749e = this.f54746b.getRightAction();
        AppCompatTextView titleView = this.f54746b.getTitleView();
        this.f54748d = titleView;
        titleView.setText(getString(C8207R.string.topic_rate_batch));
        this.f54746b.getLeftAction2().setTextColor(Color.parseColor("#0099ff"));
        this.f54746b.getLeftAction2().setText("全选");
        this.f54746b.getLeftAction2().setVisibility(0);
    }

    /* renamed from: v5 */
    private boolean m60423v5() {
        if (this.f54753i.isEmpty()) {
            return false;
        }
        for (TopicReply topicReply : this.f54753i) {
            Iterator<TopicReply> it = this.f54756l.iterator();
            while (it.hasNext()) {
                if (topicReply.getId() == it.next().getId()) {
                    break;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z5 */
    public void m60424z5() {
        if (this.f54761q) {
            this.f54756l.clear();
        } else {
            this.f54756l.clear();
            Iterator<TopicReply> it = this.f54753i.iterator();
            while (it.hasNext()) {
                this.f54756l.add(it.next());
            }
            Iterator<TopicReply> it2 = this.f54754j.iterator();
            while (it2.hasNext()) {
                this.f54756l.add(it2.next());
            }
        }
        this.f54752h.notifyDataSetChanged();
        m60404A5();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.f54769y) {
            super.onBackPressed();
        } else {
            setResult(-1);
            finish();
        }
    }

    /* renamed from: t5 */
    public final String m60425t5(List<TopicReply> mSelectedList) {
        String str = "";
        for (int i11 = 0; i11 < mSelectedList.size(); i11++) {
            if (!C26117w.m106867s(mSelectedList.get(i11).getUuid())) {
                str = i11 == mSelectedList.size() - 1 ? str + mSelectedList.get(i11).getUuid() : str + mSelectedList.get(i11).getUuid() + ",";
            }
        }
        return str;
    }

    /* renamed from: w5 */
    public final void m60426w5() {
        HashMap map = new HashMap();
        map.put(C21091c.f77346c, this.f54764t + "");
        map.put("lastValue", this.f54763s);
        String str = this.f54762r;
        map.put("lastAuxValue", str != null ? str : "");
        LiveData<TDataList<TopicReply>> liveData = this.f54765u;
        if (liveData != null) {
            liveData.removeObservers(this);
        }
        LiveData<TDataList<TopicReply>> liveDataM61639J = this.f54745a.m61639J(this.f54759o, this.f54766v, map, this.f54760p.getBbsid());
        this.f54765u = liveDataM61639J;
        liveDataM61639J.observe(this, new C15601d());
    }

    /* renamed from: x5 */
    public void m60427x5(final Context context, final View parent, final String resid, final int puid, final double beforeScore, float maxScore, float minScore, final String bbsid) {
        C14537u c14537u = new C14537u();
        this.f54767w = c14537u;
        c14537u.m56075j(beforeScore);
        this.f54767w.m56076k(minScore, maxScore);
        this.f54767w.m56077l(new C15602e(beforeScore, context, resid, puid, bbsid));
        this.f54767w.m56081p(parent, context, true);
    }

    private void initView() {
        m60422u5();
        this.f54750f = (ListView) findViewById(C8207R.id.lv_topic);
        C15890j3 c15890j3 = new C15890j3(this, this.f54753i, this.f54754j, this.f54755k);
        this.f54752h = c15890j3;
        c15890j3.m61378r(this.f54743A);
        this.f54752h.m61371k(true);
        this.f54752h.m61359J(this.f54759o);
        this.f54750f.setAdapter((ListAdapter) this.f54752h);
        TextView textView = (TextView) findViewById(C8207R.id.btn_ok);
        this.f54757m = textView;
        textView.setOnClickListener(this);
        this.f54750f.setOnScrollListener(new C15598a());
        this.f54750f.setOnItemClickListener(new C15599b());
        m60404A5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ScoreItem.ScoreRange scoreRange;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f54757m) {
            ScoreItem score = this.f54759o.getScore();
            if (score != null && (scoreRange = score.getScoreRange()) != null) {
                m60427x5(this, this.f54748d, m60425t5(this.f54756l), Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()), 0.0d, scoreRange.getMaxscore(), scoreRange.getMinscore(), this.f54760p.getBbsid());
            } else {
                m60427x5(this, this.f54748d, m60425t5(this.f54756l), Integer.parseInt(AccountManager.m97946E().m97969F().getPuid()), 0.0d, -10.0f, 10.0f, this.f54760p.getBbsid());
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topic_reply_batch_scoring);
        this.f54745a = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f54754j = extras.getParcelableArrayList("mTopTopics");
            this.f54753i = extras.getParcelableArrayList("mTopicReplyList");
            this.f54759o = (Topic) extras.getParcelable("mTopic");
            this.f54760p = (Group) extras.getParcelable("mGroupInfo");
            this.f54764t = extras.getInt(C21091c.f77346c);
            this.f54763s = extras.getString("lastValue");
            this.f54762r = extras.getString("lastAuxValue");
        }
        initView();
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
