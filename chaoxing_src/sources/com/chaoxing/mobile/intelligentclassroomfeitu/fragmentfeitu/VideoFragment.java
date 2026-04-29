package com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.VideoPlayActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16267d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ht.C33688c;
import java.io.IOException;
import ni.C37964e;
import p886qi.C39289a;
import u20.C40423c;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VideoFragment extends com.toofifi.mobile.base.BaseFragment {

    /* renamed from: x */
    public static final String f58261x = "VideoFragment";

    /* renamed from: y */
    public static String f58262y;

    /* renamed from: q */
    public InterfaceC16284c f58263q;

    /* renamed from: r */
    public GridView f58264r;

    /* renamed from: s */
    public C37964e f58265s;

    /* renamed from: t */
    public int f58266t = 0;

    /* renamed from: u */
    public long f58267u = 0;

    /* renamed from: v */
    public Handler f58268v = new HandlerC16282a();

    /* renamed from: w */
    public AdapterView.OnItemClickListener f58269w = new C16283b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment$a */
    public class HandlerC16282a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment$a$a */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C16267d.m62940e(VideoFragment.this.getContext());
                VideoFragment.this.f58268v.sendEmptyMessage(10009);
            }
        }

        public HandlerC16282a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 10008) {
                if (i11 == 10009) {
                    VideoFragment.this.f58265s.m156413a(C39289a.f142837h);
                    VideoFragment.this.f58265s.notifyDataSetChanged();
                }
            } else {
                new a().start();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment$b */
    public class C16283b implements AdapterView.OnItemClickListener {
        public C16283b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            VideoFragment.this.f58266t = i11;
            int iM167970h = C41515b.m167933g().m167970h();
            boolean zM167979q = C41515b.m167933g().m167979q(VideoFragment.f58262y);
            Log.e("play-stop", VideoFragment.f58261x + " onItemClickListener(), isDeviceExist=" + (!zM167979q ? 1 : 0) + "; devIp=" + VideoFragment.f58262y + "; devName=" + MediaBrowserActivity.f57956n);
            if (!zM167979q) {
                VideoFragment.this.m123597C9(C8207R.string.dev_not_exist);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (jCurrentTimeMillis - VideoFragment.this.f58267u >= C23470c.f86893b) {
                VideoFragment.this.f58267u = jCurrentTimeMillis;
                if (1 == iM167970h || 10 == iM167970h) {
                    C41515b.m167933g().m167956W();
                    C41515b.m167933g().m167957X();
                    SystemClock.sleep(50L);
                }
                VideoFragment videoFragment = VideoFragment.this;
                videoFragment.m63044P9(videoFragment.f58266t);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            VideoFragment videoFragment2 = VideoFragment.this;
            videoFragment2.mo63010D9(videoFragment2.getString(C8207R.string.click_too_fast));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.VideoFragment$c */
    public interface InterfaceC16284c {
        /* renamed from: o */
        void mo62693o(Uri uri);
    }

    /* renamed from: Q9 */
    public static VideoFragment m63043Q9(String ip2) {
        f58262y = ip2;
        return new VideoFragment();
    }

    /* renamed from: P9 */
    public final void m63044P9(int temp_pos) {
        Intent intent = new Intent(getActivity(), (Class<?>) VideoPlayActivity.class);
        String strM159011a = C39289a.f142837h.get(temp_pos).m159011a();
        String strM159014d = C39289a.f142837h.get(temp_pos).m159014d();
        int iM159012b = C39289a.f142837h.get(temp_pos).m159012b();
        if (strM159014d == null) {
            return;
        }
        int iM167970h = C41515b.m167933g().m167970h();
        if (1 == iM167970h || 10 == iM167970h) {
            C41515b.m167933g().m167956W();
            C41515b.m167933g().m167957X();
            C39289a.m159897b(0, "STOP_MIRROR");
        }
        intent.putExtra("video_path", strM159014d);
        intent.putExtra(C33688c.d.f128910c, strM159011a);
        intent.putExtra("video_duration", iM159012b);
        startActivity(intent);
        C41515b.m167933g().m167949P(1, strM159014d);
    }

    /* renamed from: R9 */
    public void m63045R9(Uri uri) {
        InterfaceC16284c interfaceC16284c = this.f58263q;
        if (interfaceC16284c != null) {
            interfaceC16284c.mo62693o(uri);
        }
    }

    @Override // com.toofifi.mobile.base.BaseFragment
    /* renamed from: m9 */
    public void mo63014m9(Message message, int what) throws IOException {
        super.mo63014m9(message, what);
        if (what != 4098) {
            if (what != 4298) {
                return;
            }
            synchronized (C40423c.m164300a()) {
                String str = f58261x;
                Log.e(str, str + " handleMessages() case What.STOP_MOVIE");
                C40423c.m164300a().m164301b(1);
                C40423c.m164300a().notify();
            }
            return;
        }
        synchronized (C40425e.m164302a()) {
            String str2 = f58261x;
            Log.e(str2, str2 + " handleMessages() case What.REQUEST_TIMEOUT");
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // com.toofifi.mobile.base.BaseFragment
    /* renamed from: n9 */
    public void mo63015n9() throws IOException {
        m123600k9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof InterfaceC16284c) {
            this.f58263q = (InterfaceC16284c) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) throws IOException {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.feitu_fragment_video, container, false);
        this.f58264r = (GridView) viewInflate.findViewById(C8207R.id.video_gridview);
        C37964e c37964e = new C37964e(getContext(), C39289a.f142837h);
        this.f58265s = c37964e;
        this.f58264r.setAdapter((ListAdapter) c37964e);
        this.f58264r.setOnItemClickListener(this.f58269w);
        Log.e(f58261x, "onCreateView() ClientConfig.videoBeanList.size()=" + C39289a.f142837h.size());
        if (C39289a.f142837h.size() < 1) {
            this.f58268v.sendEmptyMessage(10008);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() throws IOException {
        super.onDestroy();
        f58262y = null;
        Log.e(f58261x, "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f58263q = null;
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() throws IOException {
        super.onPause();
        Log.e(f58261x, "onPause");
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IOException {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        Log.e(f58261x, "onResume()");
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Log.e(f58261x, "onStop");
    }
}
