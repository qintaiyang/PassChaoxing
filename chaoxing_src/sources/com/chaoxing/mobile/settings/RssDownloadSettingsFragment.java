package com.chaoxing.mobile.settings;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.mobile.rss.RssDownloadCollectionsInfo;
import com.chaoxing.mobile.rss.RssDownloadService;
import com.chaoxing.mobile.settings.C22005r;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.widget.Switch;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41666v;
import p1161zl.C41950c;
import p1161zl.C41951d;
import p1161zl.C41955h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class RssDownloadSettingsFragment extends Fragment implements AdapterView.OnItemClickListener, CompoundButton.OnCheckedChangeListener, ServiceConnection {

    /* renamed from: d */
    public ListView f81031d;

    /* renamed from: e */
    public Switch f81032e;

    /* renamed from: f */
    public Switch f81033f;

    /* renamed from: g */
    public List<RssCollectionsInfo> f81034g;

    /* renamed from: h */
    public C22005r f81035h;

    /* renamed from: i */
    public C41951d f81036i;

    /* renamed from: j */
    public C41955h f81037j;

    /* renamed from: k */
    public C41666v f81038k;

    /* renamed from: l */
    public Context f81039l;

    /* renamed from: m */
    public long f81040m = 0;

    /* renamed from: n */
    public int f81041n = 0;

    /* renamed from: o */
    public RssDownloadService.BinderC21841b f81042o;

    /* renamed from: p */
    public RssDownloadService.C21840a f81043p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.RssDownloadSettingsFragment$a */
    public class C21937a implements C22005r.b {
        public C21937a() {
        }

        @Override // com.chaoxing.mobile.settings.C22005r.b
        /* renamed from: a */
        public void mo87583a(RssCollectionsInfo collectionInfo, boolean checked) {
            RssDownloadSettingsFragment.this.m87587l9(collectionInfo, checked);
        }
    }

    /* renamed from: i9 */
    public void m87586i9() {
        List<RssCollectionsInfo> listM169872g = this.f81036i.m169872g(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid());
        this.f81034g.clear();
        if (listM169872g != null) {
            for (RssCollectionsInfo rssCollectionsInfo : listM169872g) {
                if (!rssCollectionsInfo.getSiteId().startsWith(getString(C8207R.string.fixed_site_id_header)) && (rssCollectionsInfo.getResourceType() == 5 || rssCollectionsInfo.getResourceType() == 2)) {
                    this.f81034g.add(rssCollectionsInfo);
                    if (rssCollectionsInfo.getReadOffline() == 1) {
                        this.f81041n++;
                    }
                }
            }
        }
        if (this.f81041n == this.f81034g.size()) {
            this.f81033f.setChecked(true);
        }
    }

    /* renamed from: l9 */
    public void m87587l9(RssCollectionsInfo collectionInfo, boolean checked) {
        RssDownloadCollectionsInfo rssDownloadCollectionsInfo = new RssDownloadCollectionsInfo(collectionInfo);
        if (!checked) {
            this.f81036i.m169884t(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), collectionInfo.getSiteId());
            this.f81041n--;
            this.f81033f.setChecked(false);
            RssDownloadService.BinderC21841b binderC21841b = this.f81042o;
            if (binderC21841b != null) {
                binderC21841b.m86406h(rssDownloadCollectionsInfo);
                return;
            }
            return;
        }
        RssDownloadService.BinderC21841b binderC21841b2 = this.f81042o;
        if (binderC21841b2 != null) {
            binderC21841b2.m86399a(rssDownloadCollectionsInfo);
        }
        this.f81036i.m169890z(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), collectionInfo.getSiteId());
        int i11 = this.f81041n + 1;
        this.f81041n = i11;
        if (i11 == this.f81034g.size()) {
            this.f81033f.setChecked(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f81039l.unbindService(this);
        super.onDestroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        RssDownloadService.BinderC21841b binderC21841b = (RssDownloadService.BinderC21841b) service;
        this.f81042o = binderC21841b;
        if (binderC21841b != null) {
            binderC21841b.m86408j(this.f81038k);
            this.f81043p = this.f81042o.m86401c();
        }
    }

    /* renamed from: j9 */
    private void m87584j9() {
        this.f81036i = C41951d.m169865o(getActivity().getApplicationContext());
        this.f81034g = new ArrayList();
        m87586i9();
        C22005r c22005r = new C22005r(this.f81039l, this.f81034g);
        this.f81035h = c22005r;
        c22005r.m87802d(new C21937a());
        this.f81031d.setAdapter((ListAdapter) this.f81035h);
        this.f81031d.setOnItemClickListener(this);
        String uid = AccountManager.m97946E().m97969F().getUid();
        C41955h c41955hM169929d = C41955h.m169929d(getActivity().getApplicationContext());
        this.f81037j = c41955hM169929d;
        C41666v c41666vM169932c = c41955hM169929d.m169932c(uid);
        this.f81038k = c41666vM169932c;
        boolean z11 = false;
        if (c41666vM169932c == null) {
            C41666v c41666v = new C41666v();
            this.f81038k = c41666v;
            c41666v.m168814g(uid);
            this.f81038k.m168815h(0);
        }
        Switch r02 = this.f81032e;
        if (this.f81038k.m168811d() == 1) {
            z11 = true;
        }
        r02.setChecked(z11);
        this.f81032e.setOnCheckedChangeListener(this);
        this.f81033f.setOnCheckedChangeListener(this);
        this.f81040m = C41950c.m169852f(this.f81039l);
    }

    /* renamed from: k9 */
    private void m87585k9() {
        this.f81031d = (ListView) getActivity().findViewById(C8207R.id.lv_downLoadSettingList);
        this.f81032e = (Switch) getActivity().findViewById(C8207R.id.swh_OnlyWifi);
        this.f81033f = (Switch) getActivity().findViewById(C8207R.id.swh_AllOnline);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f81039l = getActivity();
        m87585k9();
        m87584j9();
        this.f81039l.bindService(new Intent(this.f81039l, (Class<?>) RssDownloadService.class), this, 0);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        RssDownloadService.C21840a c21840a;
        if (compoundButton.getId() == C8207R.id.swh_OnlyWifi) {
            this.f81038k.m168815h(z11 ? 1 : 0);
            this.f81037j.m169934f(this.f81038k);
            if (!z11 && (c21840a = this.f81043p) != null && !c21840a.m86395w() && !this.f81043p.m86394v()) {
                this.f81043p.m86380A(true);
                this.f81043p.m86381B();
                return;
            }
            return;
        }
        if (compoundButton.getId() == C8207R.id.swh_AllOnline) {
            if (z11) {
                for (RssCollectionsInfo rssCollectionsInfo : this.f81034g) {
                    if (rssCollectionsInfo.getReadOffline() == 0) {
                        rssCollectionsInfo.setReadOffline(1);
                        RssDownloadCollectionsInfo rssDownloadCollectionsInfo = new RssDownloadCollectionsInfo(rssCollectionsInfo);
                        RssDownloadService.BinderC21841b binderC21841b = this.f81042o;
                        if (binderC21841b != null) {
                            binderC21841b.m86399a(rssDownloadCollectionsInfo);
                        }
                        this.f81036i.m169890z(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), rssCollectionsInfo.getSiteId());
                    }
                }
                this.f81041n = this.f81034g.size();
                this.f81035h.notifyDataSetChanged();
                return;
            }
            if (this.f81041n >= this.f81034g.size()) {
                for (RssCollectionsInfo rssCollectionsInfo2 : this.f81034g) {
                    rssCollectionsInfo2.setReadOffline(0);
                    this.f81036i.m169884t(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getUid(), rssCollectionsInfo2.getSiteId());
                }
                RssDownloadService.BinderC21841b binderC21841b2 = this.f81042o;
                if (binderC21841b2 != null) {
                    binderC21841b2.m86405g();
                }
                this.f81041n = 0;
                this.f81035h.notifyDataSetChanged();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.rss_download_settings, (ViewGroup) null);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (position >= 0 && position < this.f81034g.size()) {
            RssCollectionsInfo rssCollectionsInfo = this.f81034g.get(position);
            if (rssCollectionsInfo.getReadOffline() == 1) {
                rssCollectionsInfo.setReadOffline(0);
                m87587l9(rssCollectionsInfo, false);
            } else {
                rssCollectionsInfo.setReadOffline(1);
                m87587l9(rssCollectionsInfo, true);
            }
            this.f81035h.notifyDataSetChanged();
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        NBSActionInstrumentation.onItemClickExit();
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
        long jM169852f = C41950c.m169852f(this.f81039l);
        if (jM169852f != this.f81040m) {
            this.f81040m = jM169852f;
            m87586i9();
            this.f81035h.notifyDataSetChanged();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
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

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }
}
