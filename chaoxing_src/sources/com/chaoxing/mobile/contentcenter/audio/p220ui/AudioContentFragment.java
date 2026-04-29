package com.chaoxing.mobile.contentcenter.audio.p220ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.contentcenter.p222ui.C11485b;
import com.chaoxing.mobile.resource.ResourceCloudService;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.video.document.AudioChannelInfo;
import com.chaoxing.video.player.AudioPlayerActivity3;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26112r;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gg.C33355a;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41663s;
import p1161zl.C41951d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AudioContentFragment extends Fragment implements AbsListView.OnScrollListener, ServiceConnection, C11485b.e, AdapterView.OnItemClickListener {

    /* renamed from: d */
    public View f39047d;

    /* renamed from: e */
    public ListView f39048e;

    /* renamed from: f */
    public View f39049f;

    /* renamed from: g */
    public RelativeLayout f39050g;

    /* renamed from: h */
    public View f39051h;

    /* renamed from: i */
    public C11485b f39052i;

    /* renamed from: j */
    public List<RssChannelInfo> f39053j;

    /* renamed from: m */
    public String f39056m;

    /* renamed from: o */
    public C33355a f39058o;

    /* renamed from: p */
    public ResourceCloudService.BinderC20952c f39059p;

    /* renamed from: q */
    public boolean f39060q;

    /* renamed from: r */
    public String f39061r;

    /* renamed from: k */
    public int f39054k = 1;

    /* renamed from: l */
    public int f39055l = 1;

    /* renamed from: n */
    public boolean f39057n = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.contentcenter.audio.ui.AudioContentFragment$a */
    public class C11447a extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ boolean f39062a;

        public C11447a(final boolean val$more) {
            this.f39062a = val$more;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AudioContentFragment.this.f39049f.setVisibility(8);
            AudioContentFragment.this.f39048e.setFooterDividersEnabled(true);
            AudioContentFragment.this.f39050g.setVisibility(8);
            AudioContentFragment.this.f39052i.notifyDataSetChanged();
            AudioContentFragment.this.f39057n = false;
            C41663s c41663s = (C41663s) obj;
            AudioContentFragment.this.f39054k = c41663s.m168781b();
            AudioContentFragment.this.f39055l = c41663s.m168784e();
            if (AudioContentFragment.this.f39060q && !this.f39062a && AudioContentFragment.this.f39052i.getCount() == 0) {
                C6518a.m23605j(AudioContentFragment.this.getActivity(), C25727R.string.no_search_result_try_other_keyword).m23623s();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (this.f39062a) {
                AudioContentFragment.this.f39048e.setFooterDividersEnabled(true);
                AudioContentFragment.this.f39050g.setVisibility(0);
            } else {
                AudioContentFragment.this.f39048e.setFooterDividersEnabled(false);
                AudioContentFragment.this.f39049f.setVisibility(0);
                AudioContentFragment.this.f39050g.setVisibility(8);
                AudioContentFragment.this.f39052i.m44114s();
            }
            AudioContentFragment.this.f39057n = true;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            AudioContentFragment.this.f39052i.m44113r((RssChannelInfo) obj);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        int i11;
        if (totalItemCount != firstVisibleItem + visibleItemCount || totalItemCount <= 2 || this.f39057n || (i11 = this.f39054k) >= this.f39055l) {
            return;
        }
        this.f39054k = i11 + 1;
        m43950r9(true);
    }

    /* renamed from: r9 */
    public void m43950r9(final boolean more) {
        if (!more) {
            this.f39054k = 1;
            this.f39055l = 1;
        }
        C33355a c33355a = this.f39058o;
        if (c33355a != null && !c33355a.m106461l()) {
            this.f39058o.m106455d(true);
        }
        C33355a c33355a2 = new C33355a(getActivity());
        this.f39058o = c33355a2;
        c33355a2.mo890t(new C11447a(more));
        this.f39058o.m135187y(C41951d.m169865o(getActivity()));
        if (this.f39060q) {
            this.f39058o.m106456f(C21883s.m86973a2(this.f39061r, this.f39054k));
        } else {
            this.f39058o.m106456f(C21883s.m86796N7(this.f39056m, 4, this.f39054k));
        }
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: B0 */
    public void mo43947B0(final RssChannelInfo channelInfo, long folderId) throws Throwable {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39059p;
        if (binderC20952c != null) {
            binderC20952c.m82737c(channelInfo, folderId);
        }
        C26112r.m106749c(getActivity());
    }

    @Override // com.chaoxing.mobile.contentcenter.p222ui.C11485b.e
    /* renamed from: d0 */
    public void mo43948d0(RssChannelInfo channelInfo) {
        ResourceCloudService.BinderC20952c binderC20952c = this.f39059p;
        if (binderC20952c != null) {
            binderC20952c.m82740f(channelInfo);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C33355a c33355a = this.f39058o;
        if (c33355a != null && !c33355a.m106461l()) {
            this.f39058o.m106455d(true);
        }
        getActivity().unbindService(this);
        super.onDestroy();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f39059p = (ResourceCloudService.BinderC20952c) service;
    }

    /* renamed from: q9 */
    public void m43949q9() {
        this.f39049f.setVisibility(8);
    }

    /* renamed from: s9 */
    public void m43951s9(String cataId) {
        this.f39056m = cataId;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f39053j = new ArrayList();
        C11485b c11485b = new C11485b(getActivity(), this.f39053j, C8207R.layout.rss_channel_list_item);
        this.f39052i = c11485b;
        c11485b.m44108B(4);
        this.f39052i.m44109C(C41951d.m169865o(getActivity()));
        this.f39052i.m44112F(this);
        this.f39048e.setAdapter((ListAdapter) this.f39052i);
        this.f39048e.setScrollBarStyle(50331648);
        this.f39048e.setOnScrollListener(this);
        this.f39048e.setOnItemClickListener(this);
        this.f39048e.setFooterDividersEnabled(false);
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.listview_footer_more, (ViewGroup) null);
        this.f39051h = viewInflate;
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(C8207R.id.rlWaitMore);
        this.f39050g = relativeLayout;
        relativeLayout.setVisibility(8);
        this.f39048e.addFooterView(this.f39051h);
        getActivity().bindService(new Intent(getActivity(), (Class<?>) ResourceCloudService.class), this, 0);
        if (getArguments() != null) {
            this.f39060q = getArguments().getBoolean("isSearch", false);
            String string = getArguments().getString("keyWord");
            this.f39061r = string;
            if (this.f39060q && string != null) {
                m43950r9(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_audio_content, (ViewGroup) null);
        this.f39047d = viewInflate;
        this.f39048e = (ListView) viewInflate.findViewById(C8207R.id.contentLv);
        this.f39049f = this.f39047d.findViewById(C8207R.id.waitPressBar);
        View view = this.f39047d;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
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
        if (position >= this.f39053j.size()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        RssChannelInfo rssChannelInfo = this.f39053j.get(position);
        AudioChannelInfo audioChannelInfo = new AudioChannelInfo();
        audioChannelInfo.setDxid(rssChannelInfo.getUuid());
        audioChannelInfo.setName(rssChannelInfo.getChannel());
        Intent intent = new Intent(getActivity(), (Class<?>) AudioPlayerActivity3.class);
        intent.putExtra("audioInfo", audioChannelInfo);
        startActivity(intent);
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

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int scrollState) {
    }
}
