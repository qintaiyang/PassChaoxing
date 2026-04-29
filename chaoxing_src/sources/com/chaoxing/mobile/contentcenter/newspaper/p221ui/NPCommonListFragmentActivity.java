package com.chaoxing.mobile.contentcenter.newspaper.p221ui;

import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.ListFragment;
import bw.C3030c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.p248ui.RssChannelContentActivity;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.util.GestureDetectorOnGestureListenerC26105k;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41663s;
import p1135yv.InterfaceC41779f;
import p1161zl.C41951d;
import p626hg.C33635c;
import sj.C40060a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NPCommonListFragmentActivity extends DefaultFragmentActivity {

    /* renamed from: b */
    public static final String f39082b = "isTitleBarShow";

    /* renamed from: a */
    public GestureDetector f39083a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class NPCommonListFragment extends ListFragment implements C11458a.d, ServiceConnection, AbsListView.OnScrollListener {

        /* renamed from: o */
        public static final int f39084o = 16711681;

        /* renamed from: p */
        public static final int f39085p = 16711682;

        /* renamed from: q */
        public static final int f39086q = 16711683;

        /* renamed from: r */
        public static final int f39087r = 0;

        /* renamed from: s */
        public static final String f39088s = "NPCommonListFragment";

        /* renamed from: t */
        public static final int f39089t = 0;

        /* renamed from: u */
        public static final String f39090u = "footerViewRemoved";

        /* renamed from: v */
        public static final int f39091v = 30;

        /* renamed from: w */
        public static final int f39092w = -10;

        /* renamed from: e */
        public C11458a f39094e;

        /* renamed from: f */
        public String f39095f;

        /* renamed from: g */
        public C41951d f39096g;

        /* renamed from: h */
        public ResourceCloudService.BinderC20952c f39097h;

        /* renamed from: i */
        public int f39098i;

        /* renamed from: k */
        public View f39100k;

        /* renamed from: l */
        public int f39101l;

        /* renamed from: m */
        public ArrayList<RssChannelInfo> f39102m;

        /* renamed from: d */
        public C25836a f39093d = C25836a.m105597h();

        /* renamed from: j */
        public boolean f39099j = true;

        /* renamed from: n */
        public Handler f39103n = new HandlerC11453d();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$NPCommonListFragment$a */
        public class C11450a extends C26058b {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$NPCommonListFragment$a$a */
            public class a implements InterfaceC41779f {

                /* renamed from: a */
                public final /* synthetic */ String f39105a;

                public a(final String val$path) {
                    this.f39105a = val$path;
                }

                @Override // p1135yv.InterfaceC41779f
                public void onComplete(String imageUri, View view, Bitmap loadedImage) {
                    if (loadedImage != null) {
                        C26119y.m106935m0(loadedImage, this.f39105a);
                        NPCommonListFragment.this.f39094e.notifyDataSetChanged();
                    }
                }

                @Override // p1135yv.InterfaceC41779f
                public void onCancelled(String imageUri, View view) {
                }

                @Override // p1135yv.InterfaceC41779f
                public void onStarted(String imageUri, View view) {
                }

                @Override // p1135yv.InterfaceC41779f
                public void onFailed(String imageUri, View view, LoadingException loadingException) {
                }
            }

            public C11450a() {
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPostExecute(Object obj) {
                super.onPostExecute(obj);
                if (obj != null) {
                    NPCommonListFragment.this.f39102m.addAll((List) obj);
                    NPCommonListFragment.this.f39094e.notifyDataSetChanged();
                }
                if (NPCommonListFragment.this.isVisible()) {
                    NPCommonListFragment.this.setListShownNoAnimation(true);
                }
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onPreExecute() {
                super.onPreExecute();
            }

            @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
            public void onUpdateProgress(Object obj) {
                super.onUpdateProgress(obj);
                if (obj != null) {
                    RssChannelInfo rssChannelInfo = (RssChannelInfo) obj;
                    if (rssChannelInfo.getImgUrl() != null && !rssChannelInfo.getImgUrl().equals("") && rssChannelInfo.getUuid() != null && !rssChannelInfo.getUuid().equals("")) {
                        String strM4697f = C3030c.m4697f(rssChannelInfo.getImgUrl());
                        if (!C26117w.m106865q(strM4697f) && !new File(strM4697f).exists()) {
                            NPCommonListFragment.this.f39093d.m105607l(rssChannelInfo.getImgUrl(), new a(strM4697f));
                        }
                    }
                }
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$NPCommonListFragment$b */
        public class ViewOnClickListenerC11451b implements View.OnClickListener {
            public ViewOnClickListenerC11451b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                if (C33960f.m137136l(NPCommonListFragment.this.getActivity())) {
                    NPCommonListFragment.this.m43972p9();
                } else {
                    C6518a.m23605j(NPCommonListFragment.this.getActivity(), C25727R.string.message_no_network).m23623s();
                }
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$NPCommonListFragment$c */
        public class ViewOnClickListenerC11452c implements View.OnClickListener {
            public ViewOnClickListenerC11452c() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v11) {
                NBSActionInstrumentation.onClickEventEnter(v11);
                NPCommonListFragment.this.getActivity().onBackPressed();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$NPCommonListFragment$d */
        public class HandlerC11453d extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public HandlerC11453d() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Object obj;
                NBSRunnableInstrumentation.preRunMethod(this);
                super.handleMessage(msg);
                int i11 = msg.what;
                if (i11 != 0) {
                    if (i11 == 1 && (obj = msg.obj) != null) {
                        C41663s c41663s = (C41663s) obj;
                        if (c41663s.m168784e() > NPCommonListFragment.this.f39098i) {
                            NPCommonListFragment.this.f39099j = false;
                        } else if (c41663s.m168784e() > 0 && c41663s.m168784e() == NPCommonListFragment.this.f39098i) {
                            NPCommonListFragment.this.getArguments().putBoolean(NPCommonListFragment.f39090u, true);
                            if (NPCommonListFragment.this.isVisible()) {
                                NPCommonListFragment.this.getListView().removeFooterView(NPCommonListFragment.this.f39100k);
                            }
                        }
                        NPCommonListFragment.this.f39101l = c41663s.m168782c();
                    }
                } else {
                    NPCommonListFragment.this.f39094e.notifyDataSetChanged();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (totalItemCount > 1) {
                if ((firstVisibleItem > 0 || totalItemCount - 1 == this.f39101l) && visibleItemCount + firstVisibleItem == totalItemCount && !this.f39099j) {
                    if (!C33960f.m137136l(getActivity())) {
                        C6518a.m23605j(getActivity(), C25727R.string.message_no_network).m23623s();
                        return;
                    }
                    this.f39099j = true;
                    this.f39098i++;
                    m43972p9();
                }
            }
        }

        @Override // com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a.d
        /* renamed from: B0 */
        public void mo43973B0(final RssChannelInfo channelInfo, long folderId) throws Throwable {
            ResourceCloudService.BinderC20952c binderC20952c = this.f39097h;
            if (binderC20952c != null) {
                binderC20952c.m82737c(channelInfo, folderId);
            }
            C40060a.m162805a().m162807c(channelInfo);
            C26112r.m106749c(getActivity());
        }

        @Override // com.chaoxing.mobile.contentcenter.newspaper.p221ui.C11458a.d
        /* renamed from: d0 */
        public void mo43974d0(RssChannelInfo channelInfo) {
            ResourceCloudService.BinderC20952c binderC20952c = this.f39097h;
            if (binderC20952c == null || channelInfo == null) {
                return;
            }
            binderC20952c.m82740f(channelInfo);
            String strM4697f = C3030c.m4697f(channelInfo.getImgUrl());
            if (!C26117w.m106867s(strM4697f)) {
                File file = new File(strM4697f);
                if (file.exists()) {
                    file.delete();
                }
            }
            C40060a.m162805a().m162807c(channelInfo);
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityResult(int requestCode, int resultCode, Intent data) {
            if (requestCode != 0 || data == null) {
                return;
            }
            boolean booleanExtra = data.getBooleanExtra("isAdded", false);
            int intExtra = data.getIntExtra("position", -1);
            RssChannelInfo rssChannelInfo = (RssChannelInfo) data.getParcelableExtra("channelInfo");
            if (booleanExtra) {
                if (intExtra > -1) {
                    this.f39102m.get(intExtra).setAddState(2);
                } else if (rssChannelInfo != null) {
                    String uuid = rssChannelInfo.getUuid();
                    for (int i11 = 0; i11 < this.f39102m.size(); i11++) {
                        RssChannelInfo rssChannelInfo2 = this.f39102m.get(i11);
                        if (rssChannelInfo2.getUuid() == uuid || rssChannelInfo2.getUuid().equals(uuid)) {
                            rssChannelInfo2.setAddState(2);
                            break;
                        }
                    }
                }
                this.f39094e.m43998i(true);
                this.f39094e.notifyDataSetChanged();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            this.f39097h = (ResourceCloudService.BinderC20952c) service;
        }

        /* renamed from: q9 */
        public final void m43976q9(RelativeLayout root) {
            root.findViewById(C8207R.id.titleLayout).setVisibility(0);
            if (getArguments().getBoolean("isSearch", false)) {
                ((TextView) root.findViewById(C8207R.id.tvTitle)).setText("搜索结果");
            } else {
                ((TextView) root.findViewById(C8207R.id.tvTitle)).setText(getArguments().getString(NPExpandableListFragmentActivity.f39114e));
            }
            ((ImageView) root.findViewById(C8207R.id.btnBack)).setOnClickListener(new ViewOnClickListenerC11452c());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: p9 */
        public void m43972p9() {
            if (C26117w.m106867s(m43975o9())) {
                return;
            }
            C33635c c33635c = new C33635c(getActivity(), new C11450a());
            c33635c.m135993D(this.f39096g);
            c33635c.m135994E(this.f39103n);
            int i11 = this.f39098i;
            if (i11 <= 1) {
                i11 = 1;
            }
            this.f39098i = i11;
            C6335d.m22919d().mo22909i(f39088s, "curPage: " + this.f39098i);
            c33635c.m106456f(m43975o9());
        }

        /* renamed from: o9 */
        public final String m43975o9() {
            int i11 = getArguments().getInt(NPExpandableListFragmentActivity.f39113d, -10);
            if (getArguments().getBoolean("isSearch", false)) {
                return C21883s.m86768L7(getArguments().getString("keyWord"), this.f39098i);
            }
            if (i11 != -10) {
                return C21883s.m86796N7(i11 + "", 2, this.f39098i);
            }
            return null;
        }

        @Override // androidx.fragment.app.Fragment
        public void onActivityCreated(Bundle savedInstanceState) {
            super.onActivityCreated(savedInstanceState);
            setEmptyText(getActivity().getString(C8207R.string.no_data));
            setHasOptionsMenu(true);
            getListView().setScrollBarStyle(33554432);
            ArrayList<RssChannelInfo> arrayList = this.f39102m;
            if (arrayList == null) {
                this.f39102m = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            if (this.f39094e == null) {
                this.f39094e = new C11458a(getActivity(), this.f39102m);
                C41951d c41951dM169865o = C41951d.m169865o(getActivity().getApplicationContext());
                this.f39096g = c41951dM169865o;
                this.f39094e.m44000k(c41951dM169865o);
                this.f39094e.m43999j(2);
                this.f39094e.m44001l(this);
                setListAdapter(this.f39094e);
            }
            setListShownNoAnimation(false);
            m43972p9();
            getActivity().bindService(new Intent(getActivity(), (Class<?>) ResourceCloudService.class), this, 0);
        }

        @Override // androidx.fragment.app.Fragment
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
        }

        @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
            RelativeLayout relativeLayout = (RelativeLayout) inflater.inflate(C8207R.layout.fragment_list_np_common, (ViewGroup) null);
            relativeLayout.findViewById(C8207R.id.progressContainer).setId(16711682);
            relativeLayout.findViewById(C8207R.id.listContainer).setId(16711683);
            View viewFindViewById = relativeLayout.findViewById(C8207R.id.empty);
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC11451b());
            viewFindViewById.setId(16711681);
            ListView listView = (ListView) relativeLayout.findViewById(R.id.list);
            if (!getArguments().getBoolean(f39090u)) {
                View viewInflate = inflater.inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
                this.f39100k = viewInflate;
                listView.addFooterView(viewInflate);
            }
            listView.setFooterDividersEnabled(true);
            listView.setOnScrollListener(this);
            if (getArguments().getBoolean(NPCommonListFragmentActivity.f39082b)) {
                m43976q9(relativeLayout);
            }
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return relativeLayout;
        }

        @Override // androidx.fragment.app.Fragment
        public void onDestroy() {
            super.onDestroy();
            C6335d.m22919d().mo22909i(f39088s, "onDestroy");
            getActivity().unbindService(this);
        }

        @Override // androidx.fragment.app.Fragment
        @NBSInstrumented
        public void onHiddenChanged(boolean z11) {
            super.onHiddenChanged(z11);
            FragmentTrackHelper.trackOnHiddenChanged(this, z11);
        }

        @Override // androidx.fragment.app.ListFragment
        public void onListItemClick(ListView l11, View v11, int position, long id2) {
            C6335d.m22919d().mo22909i("LoaderCustom", "Item clicked: " + id2);
            if (position >= this.f39102m.size()) {
                return;
            }
            RssChannelInfo rssChannelInfo = this.f39102m.get(position);
            Intent intent = new Intent(getActivity(), (Class<?>) RssChannelContentActivity.class);
            intent.putExtra("channelInfo", rssChannelInfo);
            intent.putExtra("from", "contentCenter");
            intent.putExtra("position", position);
            intent.putExtra("cataId", "-2");
            getActivity().startActivityForResult(intent, 0);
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
            NBSFragmentSession.fragmentResumeEnd(this);
        }

        @Override // androidx.fragment.app.Fragment
        public void onStart() {
            NBSFragmentSession.fragmentStartBegin(this);
            super.onStart();
            NBSFragmentSession.fragmentStartEnd(this);
        }

        @Override // androidx.fragment.app.ListFragment, androidx.fragment.app.Fragment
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

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.newspaper.ui.NPCommonListFragmentActivity$a */
    public class C11454a extends GestureDetectorOnGestureListenerC26105k {
        public C11454a(Context context) {
            super(context);
        }

        @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
        /* renamed from: g */
        public void mo43977g() {
            NPCommonListFragmentActivity.this.m43965T4();
        }
    }

    /* renamed from: U4 */
    private void m43964U4() {
        this.f39083a = new GestureDetector(this, new C11454a(this));
    }

    /* renamed from: T4 */
    public final void m43965T4() {
        Intent intent = new Intent();
        intent.putExtra(NPExpandableListFragmentActivity.f39112c, getIntent().getBundleExtra(NPExpandableListFragmentActivity.f39116g).getInt(NPExpandableListFragmentActivity.f39112c));
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        if (this.f39083a.onTouchEvent(ev2)) {
            return true;
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m43965T4();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C25727R.layout.activity_fragment_container);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        NPCommonListFragment nPCommonListFragment = new NPCommonListFragment();
        Bundle bundleExtra = getIntent().getBundleExtra(NPExpandableListFragmentActivity.f39116g);
        bundleExtra.putBoolean(f39082b, true);
        nPCommonListFragment.setArguments(bundleExtra);
        supportFragmentManager.beginTransaction().add(C8207R.id.fl_container, nPCommonListFragment).commit();
        m43964U4();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
