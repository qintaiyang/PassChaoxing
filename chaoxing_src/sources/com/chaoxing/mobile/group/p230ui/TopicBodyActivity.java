package com.chaoxing.mobile.group.p230ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ReplyPosition;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.bean.GroupInTopicCache;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.chaoxing.mobile.group.dao.C14153o;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.viewmodel.TopicRecycleViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import hk.C33668q;
import java.util.HashMap;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicBodyActivity extends BaseActivity {

    /* renamed from: A */
    public static final String f53784A = "TopicBodyActivity";

    /* renamed from: B */
    public static final int f53785B = 65280;

    /* renamed from: C */
    public static final int f53786C = 12;

    /* renamed from: z */
    public static final String f53787z = "args";

    /* renamed from: a */
    public LoaderManager f53788a;

    /* renamed from: b */
    public Fragment f53789b;

    /* renamed from: c */
    public TopicDetailViewModel f53790c;

    /* renamed from: d */
    public Bundle f53791d;

    /* renamed from: e */
    public int f53792e;

    /* renamed from: f */
    public LiveData<TData<TopicBody>> f53793f;

    /* renamed from: g */
    public long f53794g;

    /* renamed from: h */
    public String f53795h;

    /* renamed from: i */
    public String f53796i;

    /* renamed from: j */
    public long f53797j;

    /* renamed from: k */
    public int f53798k;

    /* renamed from: l */
    public String f53799l;

    /* renamed from: m */
    public int f53800m;

    /* renamed from: n */
    public Group f53801n;

    /* renamed from: o */
    public C14153o f53802o;

    /* renamed from: p */
    public int f53803p;

    /* renamed from: q */
    public int f53804q;

    /* renamed from: r */
    public long f53805r;

    /* renamed from: s */
    public View f53806s;

    /* renamed from: t */
    public TopicRecycleViewModel f53807t;

    /* renamed from: u */
    public LiveData<TData<TopicRecycleList>> f53808u;

    /* renamed from: v */
    public LiveData<TData<TopicBody>> f53809v;

    /* renamed from: w */
    public long f53810w;

    /* renamed from: x */
    public int f53811x = 0;

    /* renamed from: y */
    public Observer f53812y = new C15347a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyActivity$a */
    public class C15347a implements Observer<TData<TopicBody>> {
        public C15347a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicBody> topicBodyTData) {
            if (topicBodyTData.getResult() == 1) {
                if (topicBodyTData.getData() != null) {
                    if (!TextUtils.isEmpty(topicBodyTData.getData().getRtf_content()) || topicBodyTData.getData().getIsRtf() == 1) {
                        TopicBodyActivity.this.f53792e = 1;
                    } else {
                        TopicBodyActivity.this.f53792e = 0;
                    }
                }
                C12265d.m47318b().m47322e("topicBody", topicBodyTData.getData());
                if (topicBodyTData.getData() != null && TopicBodyActivity.this.f53801n != null) {
                    TopicBodyActivity.this.f53802o.m54538v(TopicBodyActivity.this.f53801n.getId(), TopicBodyActivity.this.f53801n.getId(), 1, AccountManager.m97946E().m97969F().getPuid(), C41243d.m166798a().m107913D(topicBodyTData.getData()), String.valueOf(TopicBodyActivity.this.f53797j));
                }
                if (TopicBodyActivity.this.f53800m == 3) {
                    TopicBodyActivity.this.f53791d.putInt("allCount", TopicBodyActivity.this.f53804q);
                    TopicBodyActivity.this.f53791d.putInt("record", TopicBodyActivity.this.f53803p);
                    TopicBodyActivity.this.f53791d.putLong("root_id", TopicBodyActivity.this.f53805r);
                }
                TopicBodyActivity.this.m59298z5();
                return;
            }
            C6518a.m23606k(TopicBodyActivity.this, topicBodyTData.getErrorMsg() + "").m23623s();
            TopicBodyActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyActivity$b */
    public class C15348b implements Observer<TData<TopicBody>> {
        public C15348b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicBody> topicBodyTData) {
            if (topicBodyTData.getResult() == 1) {
                TopicBodyActivity.this.f53806s.setVisibility(8);
                if (topicBodyTData.getData() != null) {
                    if (!TextUtils.isEmpty(topicBodyTData.getData().getRtf_content()) || topicBodyTData.getData().getIsRtf() == 1) {
                        TopicBodyActivity.this.f53792e = 1;
                    } else {
                        TopicBodyActivity.this.f53792e = 0;
                    }
                }
                C12265d.m47318b().m47322e("topicBody", topicBodyTData.getData());
                if (TopicBodyActivity.this.f53800m == 3) {
                    TopicBodyActivity.this.f53791d.putInt("allCount", TopicBodyActivity.this.f53804q);
                    TopicBodyActivity.this.f53791d.putInt("record", TopicBodyActivity.this.f53803p);
                    TopicBodyActivity.this.f53791d.putLong("root_id", TopicBodyActivity.this.f53805r);
                }
                TopicBodyActivity.this.m59298z5();
                return;
            }
            TopicBodyActivity.this.f53806s.setVisibility(8);
            C6518a.m23606k(TopicBodyActivity.this, topicBodyTData.getErrorMsg()).m23623s();
            TopicBodyActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyActivity$c */
    public final class C15349c implements LoaderManager.LoaderCallbacks<TData<ReplyPosition>> {
        public C15349c() {
        }

        public /* synthetic */ C15349c(TopicBodyActivity topicBodyActivity, C15347a c15347a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<ReplyPosition>> loader, TData<ReplyPosition> data) {
            TopicBodyActivity.this.f53788a.destroyLoader(12);
            if (data.getResult() == 1) {
                C6335d.m22919d().m23008u().mo22909i(TopicBodyActivity.f53784A, "LoadReplyPositionCallback 1...");
                TopicBodyActivity.this.f53803p = data.getData().getRecord();
                TopicBodyActivity.this.f53804q = data.getData().getAllCount();
                TopicBodyActivity.this.f53805r = data.getData().getRoot_id();
                TopicBodyActivity.this.m59296x5();
                return;
            }
            if (data.getResult() != -1) {
                C6335d.m22919d().m23008u().mo22911w(TopicBodyActivity.f53784A, "LoadReplyPositionCallback error..." + data.getErrorMsg());
                TopicBodyActivity.this.f53806s.setVisibility(8);
                TopicBodyActivity.this.finish();
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(TopicBodyActivity.f53784A, "LoadReplyPositionCallback -1...");
            TopicBodyActivity.this.f53806s.setVisibility(8);
            Bundle bundle = new Bundle();
            bundle.putBoolean("isDelete", true);
            bundle.putLong(C33668q.f128739i, TopicBodyActivity.this.f53794g);
            bundle.putString(RemoteMessageConst.MSGID, TopicBodyActivity.this.f53795h);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            String errorMsg = data.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "加载失败";
            }
            C6518a.m23606k(TopicBodyActivity.this, errorMsg + "").m23623s();
            TopicBodyActivity.this.setResult(-1, intent);
            TopicBodyActivity.this.finish();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<ReplyPosition>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 12) {
                return new DepDataLoader(TopicBodyActivity.this, args, ReplyPosition.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<ReplyPosition>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicBodyActivity$d */
    public final class C15350d implements LoaderManager.LoaderCallbacks<TData<TopicBody>> {
        public C15350d() {
        }

        public /* synthetic */ C15350d(TopicBodyActivity topicBodyActivity, C15347a c15347a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<TopicBody>> loader, TData<TopicBody> data) {
            TopicBodyActivity.this.f53788a.destroyLoader(65280);
            if (data.getResult() != 1) {
                if (!TextUtils.isEmpty(data.getErrorMsg())) {
                    C6518a.m23606k(TopicBodyActivity.this, data.getErrorMsg()).m23623s();
                }
                TopicBodyActivity.this.f53806s.setVisibility(8);
                TopicBodyActivity.this.finish();
                return;
            }
            TopicBodyActivity.this.f53806s.setVisibility(8);
            if (data.getData() != null) {
                if (!TextUtils.isEmpty(data.getData().getRtf_content()) || data.getData().getIsRtf() == 1) {
                    TopicBodyActivity.this.f53792e = 1;
                } else {
                    TopicBodyActivity.this.f53792e = 0;
                }
            }
            C12265d.m47318b().m47322e("topicBody", data.getData());
            TopicBodyActivity.this.m59298z5();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<TopicBody>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65280) {
                return new DepDataLoader(TopicBodyActivity.this, args, TopicBody.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<TopicBody>> loader) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        try {
            C12265d.m47318b().m47320c("topicBody");
            C12265d.m47318b().m47320c("topic");
            if (this.f53792e == 1) {
                TopicBodyFragmentNew topicBodyFragmentNew = (TopicBodyFragmentNew) this.f53789b;
                if (topicBodyFragmentNew != null && topicBodyFragmentNew.isAdded()) {
                    if (topicBodyFragmentNew.hasPrevious() && topicBodyFragmentNew.onBackPressed()) {
                        if (topicBodyFragmentNew.m59927yd()) {
                            setResult(-1, topicBodyFragmentNew.m59856Oc());
                        } else if (topicBodyFragmentNew.m59827Ad()) {
                            setResult(-1, topicBodyFragmentNew.m59879Zc());
                        } else if (topicBodyFragmentNew.m59928zd()) {
                            setResult(-1, topicBodyFragmentNew.m59861Qc());
                        } else {
                            Bundle bundle = new Bundle();
                            if (topicBodyFragmentNew.m59881ad() != null) {
                                Topic topic = new Topic();
                                topic.setId(topicBodyFragmentNew.m59881ad().getId());
                                bundle.putParcelable("topic", topic);
                            }
                            bundle.putBoolean("isDeleted", topicBodyFragmentNew.m59922wd());
                            bundle.putBoolean("isUpdate", topicBodyFragmentNew.m59846Id());
                            bundle.putBoolean("isStrik", topicBodyFragmentNew.m59843Hd());
                            bundle.putParcelableArrayList("moveList", topicBodyFragmentNew.m59874Wc());
                            bundle.putBoolean("isFulash", topicBodyFragmentNew.m59829Bd());
                            bundle.putBoolean("isReload", topicBodyFragmentNew.m59834Ed());
                            bundle.putParcelableArrayList("folderList", topicBodyFragmentNew.m59864Sc());
                            Intent intent = new Intent();
                            intent.putExtra("args", bundle);
                            setResult(-1, intent);
                        }
                    }
                    return;
                }
                super.onBackPressed();
            } else {
                TopicBodyFragment topicBodyFragment = (TopicBodyFragment) this.f53789b;
                if (topicBodyFragment == null || !topicBodyFragment.isAdded()) {
                    super.onBackPressed();
                } else {
                    if (!topicBodyFragment.hasPrevious() || !topicBodyFragment.onBackPressed()) {
                        return;
                    }
                    if (topicBodyFragment.m59492Oc()) {
                        setResult(-1, topicBodyFragment.m59549oc());
                    } else if (topicBodyFragment.m59496Qc()) {
                        setResult(-1, topicBodyFragment.m59560vc());
                    } else if (topicBodyFragment.m59494Pc()) {
                        setResult(-1, topicBodyFragment.m59551pc());
                    } else {
                        Bundle bundle2 = new Bundle();
                        if (topicBodyFragment.m59561wc() != null) {
                            Topic topic2 = new Topic();
                            topic2.setId(topicBodyFragment.m59561wc().getId());
                            bundle2.putParcelable("topic", topic2);
                        }
                        bundle2.putBoolean("isDeleted", topicBodyFragment.m59490Nc());
                        bundle2.putBoolean("isUpdate", topicBodyFragment.m59512Yc());
                        bundle2.putBoolean("isStrik", topicBodyFragment.m59509Xc());
                        bundle2.putParcelableArrayList("moveList", topicBodyFragment.m59557tc());
                        bundle2.putBoolean("isFulash", topicBodyFragment.m59498Rc());
                        bundle2.putParcelableArrayList("folderList", topicBodyFragment.m59553qc());
                        Intent intent2 = new Intent();
                        intent2.putExtra("args", bundle2);
                        setResult(-1, intent2);
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        finish();
    }

    /* renamed from: u5 */
    public final void m59293u5() {
        if (TextUtils.isEmpty(this.f53810w + "")) {
            return;
        }
        Group group = this.f53801n;
        String bbsid = group != null ? group.getBbsid() : this.f53796i;
        LiveData<TData<TopicBody>> liveDataM61700k = this.f53807t.m61700k(this.f53810w + "", bbsid);
        this.f53809v = liveDataM61700k;
        liveDataM61700k.observe(this, new C15348b());
    }

    /* renamed from: v5 */
    public final void m59294v5() {
        this.f53788a.destroyLoader(65280);
        String strM86619B8 = C21883s.m86619B8(AccountManager.m97946E().m97969F().getPuid(), this.f53799l, this.f53798k, this.f53800m == C10883e.f36892y0 ? 1 : 0, this.f53801n.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86619B8);
        this.f53788a.initLoader(65280, bundle, new C15350d(this, null));
    }

    /* renamed from: x5 */
    public final void m59296x5() {
        HashMap map = new HashMap();
        Group group = this.f53801n;
        LiveData<TData<TopicBody>> liveDataM61638I = this.f53790c.m61638I(String.valueOf(this.f53797j), this.f53799l, this.f53798k, map, group != null ? group.getBbsid() : this.f53796i);
        this.f53793f = liveDataM61638I;
        liveDataM61638I.observe(this, this.f53812y);
    }

    /* renamed from: z5 */
    public final void m59298z5() {
        this.f53806s.setVisibility(8);
        if (this.f53792e == 1) {
            this.f53789b = TopicBodyFragmentNew.m59720be(this.f53791d);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f53789b).commitAllowingStateLoss();
        } else {
            this.f53789b = TopicBodyFragment.m59441sd(this.f53791d);
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f53789b).commitAllowingStateLoss();
        }
        LiveData<TData<TopicBody>> liveData = this.f53793f;
        if (liveData != null) {
            liveData.removeObserver(this.f53812y);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Topic topic;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_common_topicfragment);
        View viewFindViewById = findViewById(C8207R.id.viewLoading);
        this.f53806s = viewFindViewById;
        viewFindViewById.setVisibility(0);
        this.f53802o = C14153o.m54524n(this);
        this.f53790c = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        this.f53807t = (TopicRecycleViewModel) new ViewModelProvider(this).get(TopicRecycleViewModel.class);
        Bundle bundleExtra = getIntent().getBundleExtra("args");
        this.f53791d = bundleExtra;
        if (bundleExtra == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f53788a = getSupportLoaderManager();
        this.f53798k = 1080;
        Object objM47321d = C12265d.m47318b().m47321d("topic");
        if (objM47321d != null) {
            topic = (Topic) objM47321d;
        } else {
            topic = null;
        }
        this.f53797j = this.f53791d.getLong("topicId");
        this.f53799l = this.f53791d.getString("uuid");
        this.f53800m = this.f53791d.getInt("from");
        this.f53794g = this.f53791d.getLong(C33668q.f128739i);
        this.f53795h = this.f53791d.getString(RemoteMessageConst.MSGID);
        this.f53796i = this.f53791d.getString("groupBBSId");
        this.f53801n = (Group) this.f53791d.getParcelable(CreateTopicActivityNew.f51311b1);
        this.f53811x = this.f53791d.getInt("enterMarkType");
        if (topic != null) {
            this.f53797j = topic.getId();
            this.f53799l = topic.getUuid();
            this.f53810w = topic.getdId();
        }
        int i11 = this.f53800m;
        if (i11 == C10883e.f36888w0) {
            m59293u5();
        } else if (i11 != C10883e.f36890x0 && i11 != C10883e.f36894z0 && i11 != C10883e.f36892y0) {
            if (i11 == 3) {
                m59295w5();
            } else if (!NetworkUtils.isNetworkAvailable(this) && this.f53801n != null && !TextUtils.isEmpty(String.valueOf(this.f53797j))) {
                GroupInTopicCache groupInTopicCacheM54534o = this.f53802o.m54534o(AccountManager.m97946E().m97969F().getPuid(), this.f53801n.getId(), String.valueOf(this.f53797j));
                if (groupInTopicCacheM54534o != null) {
                    m59297y5(groupInTopicCacheM54534o.getCacheContent());
                } else {
                    this.f53806s.setVisibility(8);
                    C6518a.m23606k(this, "当前网络不可用，暂无缓存数据").m23623s();
                    finish();
                }
            } else {
                m59296x5();
            }
        } else {
            m59294v5();
        }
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

    /* renamed from: w5 */
    public final void m59295w5() {
        String bbsid;
        C6335d.m22919d().m23008u().mo22909i(f53784A, "loadReplyMePosition...");
        Group group = this.f53801n;
        if (group != null) {
            bbsid = group.getBbsid();
        } else {
            bbsid = this.f53796i;
        }
        this.f53788a.destroyLoader(12);
        String strM87237rb = C21883s.m87237rb(AccountManager.m97946E().m97969F().getPuid(), this.f53794g, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87237rb);
        this.f53788a.initLoader(12, bundle, new C15349c(this, null));
    }

    /* renamed from: y5 */
    public final void m59297y5(String pStr_json) {
        TopicBody topicBody = (TopicBody) C41243d.m166798a().m107935r(pStr_json, TopicBody.class);
        if (topicBody != null) {
            if (TextUtils.isEmpty(topicBody.getRtf_content()) && topicBody.getIsRtf() != 1) {
                this.f53792e = 0;
            } else {
                this.f53792e = 1;
            }
        }
        C12265d.m47318b().m47322e("topicBody", topicBody);
        m59298z5();
    }
}
