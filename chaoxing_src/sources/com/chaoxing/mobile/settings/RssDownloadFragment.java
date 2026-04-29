package com.chaoxing.mobile.settings;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssDownloadCollectionsInfo;
import com.chaoxing.mobile.rss.RssDownloadService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1126yl.C41666v;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RssDownloadFragment extends Fragment implements ServiceConnection {

    /* renamed from: w */
    public static final String f80988w = "RssDownloadFragment";

    /* renamed from: d */
    public Button f80989d;

    /* renamed from: e */
    public ProgressBar f80990e;

    /* renamed from: f */
    public TextView f80991f;

    /* renamed from: g */
    public LinearLayout f80992g;

    /* renamed from: h */
    public LinearLayout f80993h;

    /* renamed from: i */
    public ImageView f80994i;

    /* renamed from: j */
    public TextView f80995j;

    /* renamed from: k */
    public TextView f80996k;

    /* renamed from: l */
    public Button f80997l;

    /* renamed from: m */
    public TextView f80998m;

    /* renamed from: n */
    public ListView f80999n;

    /* renamed from: o */
    public RelativeLayout f81000o;

    /* renamed from: p */
    public List<RssDownloadCollectionsInfo> f81001p;

    /* renamed from: q */
    public C22003p f81002q;

    /* renamed from: r */
    public RssDownloadService.C21840a f81003r;

    /* renamed from: s */
    public Context f81004s;

    /* renamed from: t */
    public RssDownloadService.BinderC21841b f81005t;

    /* renamed from: u */
    public C41955h f81006u;

    /* renamed from: v */
    public C41666v f81007v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssDownloadFragment$c */
    public class C21934c implements RssDownloadService.InterfaceC21842c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.settings.RssDownloadFragment$c$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                RssDownloadFragment.this.m87578q9();
            }
        }

        public C21934c() {
        }

        @Override // com.chaoxing.mobile.rss.RssDownloadService.InterfaceC21842c
        /* renamed from: b */
        public void mo86410b() {
            if (RssDownloadFragment.this.f81002q != null) {
                RssDownloadFragment.this.f81002q.notifyDataSetChanged();
            }
            RssDownloadFragment rssDownloadFragment = RssDownloadFragment.this;
            rssDownloadFragment.f80990e.setMax(rssDownloadFragment.f81001p.size() * 100);
            RssDownloadFragment rssDownloadFragment2 = RssDownloadFragment.this;
            rssDownloadFragment2.f80998m.setText(String.format("%d/%d", Integer.valueOf(rssDownloadFragment2.f81003r.m86389q() + 1), Integer.valueOf(RssDownloadFragment.this.f81001p.size())));
            if (RssDownloadFragment.this.f81003r.m86389q() + 1 != RssDownloadFragment.this.f81001p.size() || RssDownloadFragment.this.f81003r.m86389q() == -1) {
                return;
            }
            m87579e();
        }

        @Override // com.chaoxing.mobile.rss.RssDownloadService.InterfaceC21842c
        /* renamed from: c */
        public void mo86411c(int index, String name, int progress) {
            if (RssDownloadFragment.this.f81002q != null) {
                RssDownloadFragment.this.f81002q.notifyDataSetChanged();
            }
            RssDownloadFragment.this.f80990e.setProgress(progress);
            if (progress != 100) {
                RssDownloadFragment.this.f80991f.setText("正在离线 " + name + String.format("(%d/%d)", Integer.valueOf(index + 1), Integer.valueOf(RssDownloadFragment.this.f81001p.size())));
            } else if (index + 1 == RssDownloadFragment.this.f81001p.size()) {
                RssDownloadFragment.this.f80991f.setText("");
            }
            RssDownloadFragment.this.f80998m.setText(String.format("%d/%d", Integer.valueOf(index + 1), Integer.valueOf(RssDownloadFragment.this.f81001p.size())));
        }

        @Override // com.chaoxing.mobile.rss.RssDownloadService.InterfaceC21842c
        /* renamed from: d */
        public void mo86412d() {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(RssDownloadFragment.this.f81004s).setTitle(C8207R.string.title_error).setMessage(C8207R.string.current_wifi_only_go_setting).setPositiveButton(C8207R.string.yes, new a()).setNegativeButton(C8207R.string.f26860no, (DialogInterface.OnClickListener) null).create();
            alertDialogCreate.show();
            C6778g.m24682d().m24683a(alertDialogCreate);
        }

        /* renamed from: e */
        public void m87579e() {
            if (RssDownloadFragment.this.f81003r.m86388p() <= 0 || RssDownloadFragment.this.getActivity() == null) {
                return;
            }
            ((Activity) RssDownloadFragment.this.f81004s).finish();
        }

        @Override // com.chaoxing.mobile.rss.RssDownloadService.InterfaceC21842c
        /* renamed from: a */
        public void mo86409a() {
            m87579e();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.settings.RssDownloadFragment$b */
    public class ViewOnClickListenerC21933b implements View.OnClickListener {
        public ViewOnClickListenerC21933b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.equals(RssDownloadFragment.this.f80997l)) {
                RssDownloadFragment.this.m87578q9();
            } else if (v11.equals(RssDownloadFragment.this.f80989d)) {
                if (RssDownloadFragment.this.f81003r != null) {
                    RssDownloadFragment.this.f81003r.m86383D();
                }
                ((Activity) RssDownloadFragment.this.f81004s).finish();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: o9 */
    private void m87576o9() {
        this.f81004s.startService(new Intent(this.f81004s, (Class<?>) RssDownloadService.class));
        C8104e.m30969l().m30972e(RssDownloadService.class);
        C41955h c41955hM169929d = C41955h.m169929d(this.f81004s.getApplicationContext());
        this.f81006u = c41955hM169929d;
        C41666v c41666vM169932c = c41955hM169929d.m169932c(AccountManager.m97946E().m97969F().getUid());
        this.f81007v = c41666vM169932c;
        if (c41666vM169932c == null) {
            C41666v c41666v = new C41666v();
            this.f81007v = c41666v;
            c41666v.m168814g(AccountManager.m97946E().m97969F().getUid());
            this.f81007v.m168815h(0);
        }
        this.f81004s.bindService(new Intent(this.f81004s, (Class<?>) RssDownloadService.class), this, 0);
        ViewOnClickListenerC21933b viewOnClickListenerC21933b = new ViewOnClickListenerC21933b();
        this.f80997l.setOnClickListener(viewOnClickListenerC21933b);
        this.f80989d.setOnClickListener(viewOnClickListenerC21933b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (this.f81003r.m86393u()) {
            this.f81004s.stopService(new Intent(this.f81004s, (Class<?>) RssDownloadService.class));
        }
        C6335d.m22919d().mo22909i(f80988w, "onDestroy");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        this.f81004s.unbindService(this);
        C6335d.m22919d().mo22909i(f80988w, "onPause");
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    /* renamed from: q9 */
    public final void m87578q9() {
        startActivity(new Intent(this.f81004s, (Class<?>) RssDownloadSettingsActivity.class));
        getActivity().overridePendingTransition(C8207R.anim.slide_in_right, C25727R.anim.scale_out_left);
    }

    /* renamed from: p9 */
    private void m87577p9() {
        this.f80992g = (LinearLayout) getActivity().findViewById(C8207R.id.layout_downLoadContent);
        this.f80993h = (LinearLayout) getActivity().findViewById(C8207R.id.view_no_content);
        this.f80997l = (Button) getActivity().findViewById(C8207R.id.btnAction);
        this.f80995j = (TextView) getActivity().findViewById(C8207R.id.tvText);
        this.f80996k = (TextView) getActivity().findViewById(C8207R.id.tvTips);
        this.f80994i = (ImageView) getActivity().findViewById(C8207R.id.iv_item);
        this.f80989d = (Button) getActivity().findViewById(C8207R.id.btn_cancleDownLoad);
        this.f80990e = (ProgressBar) getActivity().findViewById(C8207R.id.pb_downingProgress);
        this.f80991f = (TextView) getActivity().findViewById(C8207R.id.tvDowningName);
        this.f80998m = (TextView) getActivity().findViewById(C8207R.id.tv_downingProcess);
        this.f80999n = (ListView) getActivity().findViewById(C8207R.id.lv_downLoadList);
        this.f81000o = (RelativeLayout) getActivity().findViewById(C8207R.id.layout_downLoad);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        C6335d.m22919d().mo22909i(f80988w, "onActivityCreated");
        super.onActivityCreated(savedInstanceState);
        this.f81004s = getActivity();
        m87577p9();
        m87576o9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        C6335d.m22919d().mo22909i(f80988w, "onCreate");
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.rss_download_fragment, (ViewGroup) null);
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
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        C6335d.m22919d().mo22909i(f80988w, "onResume");
        super.onResume();
        this.f81004s.bindService(new Intent(this.f81004s, (Class<?>) RssDownloadService.class), this, 0);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        C6335d.m22919d().mo22909i(f80988w, "onServiceConnected");
        RssDownloadService.BinderC21841b binderC21841b = (RssDownloadService.BinderC21841b) service;
        this.f81005t = binderC21841b;
        if (binderC21841b == null) {
            return;
        }
        binderC21841b.m86404f();
        this.f81001p = this.f81005t.m86402d();
        C22003p c22003p = new C22003p(this.f81004s, this.f81001p);
        this.f81002q = c22003p;
        this.f80999n.setAdapter((ListAdapter) c22003p);
        this.f81003r = this.f81005t.m86401c();
        this.f81005t.m86408j(this.f81007v);
        this.f81005t.m86407i(new C21934c());
        RssDownloadService.C21840a c21840a = this.f81003r;
        if (c21840a != null && !c21840a.m86395w()) {
            this.f81003r.m86392t();
            this.f81003r.m86397y();
            this.f81003r.m86381B();
        }
        if (this.f81001p.size() <= 0) {
            this.f80992g.setVisibility(8);
            this.f80993h.setVisibility(0);
            this.f80994i.setImageResource(C8207R.drawable.iv_no_download_task);
            this.f80995j.setText(C8207R.string.no_download_task);
            this.f80996k.setText(C8207R.string.no_download_task_tips);
            this.f80997l.setText(C8207R.string.off_line_setting);
            this.f80997l.setVisibility(0);
            return;
        }
        this.f80992g.setVisibility(0);
        this.f80993h.setVisibility(8);
        this.f80990e.setMax(this.f81001p.size() * 100);
        this.f80990e.setProgress(this.f81003r.m86391s());
        this.f80998m.setText(String.format("%d/%d", Integer.valueOf(this.f81003r.m86389q() + 1), Integer.valueOf(this.f81001p.size())));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        C6335d.m22919d().mo22909i(f80988w, "onServiceConnected");
        RssDownloadService.BinderC21841b binderC21841b = this.f81005t;
        if (binderC21841b != null) {
            binderC21841b.m86407i(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        C6335d.m22919d().mo22909i(f80988w, "onStart");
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
