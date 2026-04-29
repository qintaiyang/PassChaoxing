package com.chaoxing.mobile.opencourse.p241ui;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.opencourse.p241ui.C20275c;
import com.chaoxing.video.database.SSVideoLocalVideoBean;
import com.chaoxing.video.database.SSVideoPlayListBean;
import com.chaoxing.video.document.VideoSeriesInfo;
import com.chaoxing.video.download.C24893f;
import com.chaoxing.video.download.FileDownloadService;
import com.chaoxing.video.download.InterfaceC24892e;
import com.chaoxing.video.player.SsvideoPlayerActivity;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ht.C33691f;
import ht.C33692g;
import ht.C33695j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class OpenCourseDownloadDetailFragment extends Fragment implements ServiceConnection {

    /* renamed from: q */
    public static final int f74673q = 0;

    /* renamed from: r */
    public static final int f74674r = 1;

    /* renamed from: s */
    public static final String f74675s = "downloadSatae";

    /* renamed from: t */
    public static final String f74676t = "module";

    /* renamed from: d */
    public LinearLayout f74677d;

    /* renamed from: e */
    public LayoutInflater f74678e;

    /* renamed from: f */
    public FileDownloadService.BinderC24884b f74679f;

    /* renamed from: g */
    public FragmentActivity f74680g;

    /* renamed from: h */
    public C33692g f74681h;

    /* renamed from: i */
    public C33691f f74682i;

    /* renamed from: j */
    public C33695j f74683j;

    /* renamed from: k */
    public Map<String, C20267d> f74684k;

    /* renamed from: l */
    public boolean f74685l = false;

    /* renamed from: m */
    public List<InterfaceC24892e> f74686m = new ArrayList();

    /* renamed from: n */
    public InterfaceC20268e f74687n;

    /* renamed from: o */
    public Map<SSVideoLocalVideoBean, C20269f> f74688o;

    /* renamed from: p */
    public C20275c.c f74689p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$a */
    public class ViewOnClickListenerC20264a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SSVideoLocalVideoBean f74690a;

        /* renamed from: b */
        public final /* synthetic */ C20269f f74691b;

        public ViewOnClickListenerC20264a(final SSVideoLocalVideoBean val$localVideo, final C20269f val$downloadView) {
            this.f74690a = val$localVideo;
            this.f74691b = val$downloadView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!OpenCourseDownloadDetailFragment.this.f74685l) {
                OpenCourseDownloadDetailFragment.this.m80205A9(this.f74690a, this.f74691b);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$b */
    public class ViewOnClickListenerC20265b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SSVideoLocalVideoBean f74693a;

        /* renamed from: b */
        public final /* synthetic */ C20269f f74694b;

        public ViewOnClickListenerC20265b(final SSVideoLocalVideoBean val$localVideo, final C20269f val$downloadView) {
            this.f74693a = val$localVideo;
            this.f74694b = val$downloadView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (OpenCourseDownloadDetailFragment.this.f74685l) {
                OpenCourseDownloadDetailFragment.this.m80216v9(this.f74693a, this.f74694b);
            } else {
                OpenCourseDownloadDetailFragment.this.m80205A9(this.f74693a, this.f74694b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$c */
    public class C20266c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ SSVideoLocalVideoBean f74696a;

        /* renamed from: b */
        public final /* synthetic */ C20269f f74697b;

        public C20266c(final SSVideoLocalVideoBean val$localVideo, final C20269f val$downloadView) {
            this.f74696a = val$localVideo;
            this.f74697b = val$downloadView;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                OpenCourseDownloadDetailFragment.this.f74688o.put(this.f74696a, this.f74697b);
            } else {
                OpenCourseDownloadDetailFragment.this.f74688o.remove(this.f74696a);
            }
            if (OpenCourseDownloadDetailFragment.this.f74689p != null) {
                OpenCourseDownloadDetailFragment.this.f74689p.mo80191a(OpenCourseDownloadDetailFragment.this.f74688o.size());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$d */
    public class C20267d {

        /* renamed from: a */
        public View f74699a;

        /* renamed from: b */
        public ViewGroup f74700b;

        /* renamed from: c */
        public TextView f74701c;

        /* renamed from: d */
        public String f74702d;

        /* renamed from: e */
        public Map<String, C20269f> f74703e = new HashMap();

        public C20267d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$e */
    public interface InterfaceC20268e {
        void onDataChanged();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.opencourse.ui.OpenCourseDownloadDetailFragment$f */
    public class C20269f extends C24893f {

        /* renamed from: t */
        public View f74705t;

        /* renamed from: u */
        public CheckBox f74706u;

        /* renamed from: v */
        public ImageView f74707v;

        public C20269f(String seriesId, String videoId) {
            super(seriesId, videoId);
        }

        @Override // com.chaoxing.video.download.C24893f, com.chaoxing.video.download.InterfaceC24892e
        /* renamed from: f */
        public void mo26084f(String videoId) {
            super.mo26084f(videoId);
            this.f94624d.setImageResource(C8207R.drawable.state_waiting);
            this.f94623c.setText(C25727R.string.waiting);
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: l */
        public void mo80219l() {
            super.mo80219l();
            OpenCourseDownloadDetailFragment.this.f74681h.m136385v(this.f94626f, 0);
            this.f94623c.setText(this.f94632l);
            if (OpenCourseDownloadDetailFragment.this.f74687n != null) {
                OpenCourseDownloadDetailFragment.this.f74687n.onDataChanged();
            }
            OpenCourseDownloadDetailFragment.this.m80210F9();
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: m */
        public void mo80220m() {
            super.mo80220m();
            OpenCourseDownloadDetailFragment.this.f74681h.m136387x(this.f94626f, this.f94627g);
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: n */
        public void mo80221n() {
            super.mo80221n();
        }

        @Override // com.chaoxing.video.download.C24893f
        /* renamed from: p */
        public void mo80222p() {
            super.mo80222p();
            m101741o(2);
            this.f94624d.setImageResource(C8207R.drawable.state_pause);
            OpenCourseDownloadDetailFragment.this.f74681h.m136385v(this.f94626f, 2);
            SSVideoLocalVideoBean sSVideoLocalVideoBeanM136374j = OpenCourseDownloadDetailFragment.this.f74681h.m136374j(this.f94626f);
            if (OpenCourseDownloadDetailFragment.this.f74679f != null) {
                OpenCourseDownloadDetailFragment.this.f74679f.m101724s(sSVideoLocalVideoBeanM136374j);
            }
        }
    }

    /* renamed from: z9 */
    public static Fragment m80204z9(int downloadStatus, int module) {
        OpenCourseDownloadDetailFragment openCourseDownloadDetailFragment = new OpenCourseDownloadDetailFragment();
        Bundle arguments = openCourseDownloadDetailFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt(f74675s, downloadStatus);
        arguments.putInt("module", module);
        openCourseDownloadDetailFragment.setArguments(arguments);
        return openCourseDownloadDetailFragment;
    }

    /* renamed from: B9 */
    public void m80206B9(boolean editMode) {
        if (editMode) {
            Map<SSVideoLocalVideoBean, C20269f> map = this.f74688o;
            if (map == null) {
                this.f74688o = new HashMap();
            } else {
                map.clear();
            }
        }
        C20275c.c cVar = this.f74689p;
        if (cVar != null) {
            cVar.mo80191a(this.f74688o.size());
        }
        this.f74685l = editMode;
        m80209E9();
    }

    /* renamed from: C9 */
    public void m80207C9(InterfaceC20268e onDataChangedListener) {
        this.f74687n = onDataChangedListener;
    }

    /* renamed from: D9 */
    public void m80208D9(C20275c.c selectedCallBack) {
        this.f74689p = selectedCallBack;
    }

    /* renamed from: E9 */
    public void m80209E9() {
        this.f74677d.removeAllViews();
        String seriesId = null;
        LinkedList<SSVideoLocalVideoBean> linkedListM136376l = m80217w9() == 1 ? this.f74681h.m136376l(m80203x9()) : m80217w9() == 0 ? this.f74681h.m136375k(m80203x9()) : null;
        if (linkedListM136376l == null) {
            return;
        }
        Iterator<SSVideoLocalVideoBean> it = linkedListM136376l.iterator();
        while (it.hasNext()) {
            SSVideoLocalVideoBean next = it.next();
            if (seriesId == null || !seriesId.equals(next.getSeriesId())) {
                seriesId = next.getSeriesId();
                this.f74684k.put(seriesId, m80213s9(next.getVideoName(), seriesId));
            }
            C20267d c20267d = this.f74684k.get(seriesId);
            C20269f c20269fM80212r9 = m80212r9(next, c20267d.f74700b);
            c20267d.f74703e.put(c20269fM80212r9.m101739j(), c20269fM80212r9);
        }
    }

    /* renamed from: F9 */
    public final void m80210F9() {
        Iterator<String> it = this.f74684k.keySet().iterator();
        while (it.hasNext()) {
            for (C20269f c20269f : this.f74684k.get(it.next()).f74703e.values()) {
                if (c20269f.m101737h() == 3) {
                    SSVideoLocalVideoBean sSVideoLocalVideoBeanM136374j = this.f74681h.m136374j(c20269f.m101739j());
                    c20269f.m101741o(1);
                    c20269f.mo80221n();
                    c20269f.f94624d.setImageResource(C8207R.drawable.state_download);
                    this.f74679f.m101726u(sSVideoLocalVideoBeanM136374j, c20269f);
                    return;
                }
            }
        }
    }

    /* renamed from: G9 */
    public final void m80211G9() {
        Map<String, C20267d> map = this.f74684k;
        if (map != null) {
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                C20267d c20267d = this.f74684k.get(it.next());
                for (String str : c20267d.f74703e.keySet()) {
                    C20269f c20269f = c20267d.f74703e.get(str);
                    Iterator<SSVideoLocalVideoBean> it2 = this.f74688o.keySet().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getVideoId().equals(str)) {
                            c20269f.f74706u.setChecked(true);
                        } else {
                            c20269f.f74706u.setChecked(false);
                        }
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        this.f74679f = (FileDownloadService.BinderC24884b) service;
        m80209E9();
    }

    /* renamed from: r9 */
    public final C20269f m80212r9(final SSVideoLocalVideoBean localVideo, ViewGroup childContainer) {
        View viewInflate = this.f74678e.inflate(C8207R.layout.opencourse_download_detail_child, childContainer, false);
        C20269f c20269f = new C20269f(localVideo.getSeriesId(), localVideo.getVideoId());
        this.f74686m.add(c20269f);
        c20269f.f94621a = (TextView) viewInflate.findViewById(C8207R.id.tvItemTitle);
        c20269f.f94622b = (ProgressBar) viewInflate.findViewById(C8207R.id.pbDownload);
        c20269f.f94623c = (TextView) viewInflate.findViewById(C8207R.id.tvItemState);
        c20269f.f94624d = (ImageView) viewInflate.findViewById(C8207R.id.ivDownloadState);
        c20269f.f74706u = (CheckBox) viewInflate.findViewById(C8207R.id.cbSelector);
        c20269f.f74707v = (ImageView) viewInflate.findViewById(C8207R.id.middle_line);
        c20269f.f74705t = viewInflate;
        c20269f.f94621a.setText(localVideo.getFileName());
        c20269f.m101741o(localVideo.getDownloadStatus().intValue());
        if (localVideo.getDownloadStatus().intValue() > -1) {
            int iM136360d = this.f74682i.m136360d(localVideo.getVideoId());
            int iIntValue = localVideo.getFileLength().intValue();
            c20269f.mo26083e(localVideo.getVideoId(), iM136360d, iIntValue);
            if (c20269f.m101737h() == 1) {
                c20269f.f94624d.setImageResource(C8207R.drawable.state_download);
                FileDownloadService.BinderC24884b binderC24884b = this.f74679f;
                if (binderC24884b != null) {
                    binderC24884b.m101726u(localVideo, c20269f);
                }
            } else if (c20269f.m101737h() == 2) {
                c20269f.f94624d.setImageResource(C8207R.drawable.state_pause);
            } else if (c20269f.m101737h() == 0) {
                c20269f.f94624d.setImageResource(C8207R.drawable.state_play);
                c20269f.f94623c.setVisibility(8);
                c20269f.f94622b.setVisibility(8);
                c20269f.f94623c.setText(C24893f.m101736g(iIntValue));
            }
            if (childContainer.getChildCount() > 1) {
                c20269f.f74707v.setVisibility(8);
            }
            c20269f.f94624d.setVisibility(this.f74685l ? 8 : 0);
            c20269f.f74706u.setVisibility(this.f74685l ? 0 : 8);
            Map<SSVideoLocalVideoBean, C20269f> map = this.f74688o;
            if (map == null || !map.containsKey(localVideo)) {
                c20269f.f74706u.setSelected(false);
            } else {
                c20269f.f74706u.setSelected(true);
            }
        }
        viewInflate.setOnClickListener(new ViewOnClickListenerC20264a(localVideo, c20269f));
        c20269f.f94624d.setOnClickListener(new ViewOnClickListenerC20265b(localVideo, c20269f));
        c20269f.f74706u.setOnCheckedChangeListener(new C20266c(localVideo, c20269f));
        childContainer.addView(viewInflate);
        return c20269f;
    }

    /* renamed from: s9 */
    public final C20267d m80213s9(String groupTitle, String seriesId) {
        LinearLayout linearLayout = (LinearLayout) this.f74678e.inflate(C8207R.layout.opencourse_download_detail_group, (ViewGroup) this.f74677d, false);
        TextView textView = (TextView) linearLayout.findViewById(C8207R.id.tvGroupTitle);
        textView.setText(groupTitle);
        C20267d c20267d = new C20267d();
        c20267d.f74699a = linearLayout;
        c20267d.f74700b = linearLayout;
        c20267d.f74701c = textView;
        c20267d.f74702d = seriesId;
        this.f74677d.addView(linearLayout);
        return c20267d;
    }

    /* renamed from: t9 */
    public boolean m80214t9() {
        return !this.f74684k.isEmpty();
    }

    /* renamed from: u9 */
    public void m80215u9() {
        for (Map.Entry<SSVideoLocalVideoBean, C20269f> entry : this.f74688o.entrySet()) {
            m80216v9(entry.getKey(), entry.getValue());
        }
        this.f74688o.clear();
        C20275c.c cVar = this.f74689p;
        if (cVar != null) {
            cVar.mo80191a(this.f74688o.size());
        }
    }

    /* renamed from: y9 */
    public InterfaceC20268e m80218y9() {
        return this.f74687n;
    }

    /* renamed from: x9 */
    private int m80203x9() {
        return getArguments().getInt("module");
    }

    /* renamed from: A9 */
    public final void m80205A9(final SSVideoLocalVideoBean localVideo, final C20269f downloadView) {
        if (downloadView.m101737h() == 0) {
            VideoSeriesInfo videoSeriesInfoM136426d = this.f74683j.m136426d(localVideo.getSeriesId());
            SSVideoPlayListBean sSVideoPlayListBean = new SSVideoPlayListBean(localVideo);
            Intent intent = new Intent(getActivity(), (Class<?>) SsvideoPlayerActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("videoType", 0);
            bundle.putBoolean("canTraceAfter", true);
            bundle.putInt("moduleId", m80203x9());
            bundle.putString("from", "opencource");
            bundle.putSerializable("SeriesInfo", videoSeriesInfoM136426d);
            bundle.putSerializable("playListBean", sSVideoPlayListBean);
            intent.putExtras(bundle);
            startActivity(intent);
            return;
        }
        if (downloadView.m101737h() == 1) {
            downloadView.m101741o(2);
            downloadView.mo80221n();
            downloadView.f94624d.setImageResource(C8207R.drawable.state_pause);
            this.f74681h.m136385v(downloadView.m101739j(), 2);
            FileDownloadService.BinderC24884b binderC24884b = this.f74679f;
            if (binderC24884b != null) {
                binderC24884b.m101724s(localVideo);
            }
            m80210F9();
            return;
        }
        if (downloadView.m101737h() == 2) {
            downloadView.m101741o(1);
            downloadView.mo80221n();
            downloadView.f94624d.setImageResource(C8207R.drawable.state_download);
            this.f74681h.m136385v(downloadView.m101739j(), 1);
            FileDownloadService.BinderC24884b binderC24884b2 = this.f74679f;
            if (binderC24884b2 != null) {
                binderC24884b2.m101726u(localVideo, downloadView);
                return;
            }
            return;
        }
        downloadView.m101737h();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f74680g = getActivity();
        this.f74684k = new HashMap();
        this.f74681h = C33692g.m136364m(this.f74680g);
        this.f74682i = C33691f.m136356e(this.f74680g);
        this.f74683j = C33695j.m136422f(this.f74680g);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f74678e = inflater;
        View viewInflate = inflater.inflate(C8207R.layout.opencourse_download_detail, container, false);
        this.f74677d = (LinearLayout) viewInflate.findViewById(C8207R.id.downloadContainer);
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
        Intent intent = new Intent(getActivity(), (Class<?>) FileDownloadService.class);
        getActivity().startService(intent);
        getActivity().bindService(intent, this, 0);
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        for (InterfaceC24892e interfaceC24892e : this.f74686m) {
            this.f74679f.m101725t(((C20269f) interfaceC24892e).m101739j(), interfaceC24892e);
        }
        getActivity().unbindService(this);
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

    /* renamed from: v9 */
    public final void m80216v9(final SSVideoLocalVideoBean localVideo, final C20269f downloadView) {
        if (downloadView.m101737h() > 0) {
            FileDownloadService.BinderC24884b binderC24884b = this.f74679f;
            if (binderC24884b != null) {
                binderC24884b.m101722n(localVideo);
                this.f74681h.m136367c(downloadView.m101739j());
            }
        } else {
            File file = new File(localVideo.getLocalPath());
            this.f74681h.m136367c(localVideo.getVideoId());
            file.delete();
        }
        C20267d c20267d = this.f74684k.get(downloadView.m101738i());
        c20267d.f74700b.removeView(downloadView.f74705t);
        c20267d.f74703e.remove(downloadView.m101739j());
        if (c20267d.f74703e.isEmpty()) {
            this.f74684k.remove(downloadView.m101739j());
            this.f74677d.removeView(c20267d.f74699a);
        }
    }

    /* renamed from: w9 */
    public int m80217w9() {
        return getArguments().getInt(f74675s);
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
    }
}
