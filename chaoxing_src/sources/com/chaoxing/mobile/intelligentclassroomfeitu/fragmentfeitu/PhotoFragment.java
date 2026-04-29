package com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu;

import android.app.ProgressDialog;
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
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.PhotoPlayActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16267d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import ni.C37963d;
import p886qi.C39289a;
import u20.C40423c;
import u20.C40425e;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PhotoFragment extends com.toofifi.mobile.base.BaseFragment {

    /* renamed from: y */
    public static final String f58250y = "PhotoFragment";

    /* renamed from: z */
    public static String f58251z;

    /* renamed from: q */
    public InterfaceC16281d f58252q;

    /* renamed from: r */
    public GridView f58253r;

    /* renamed from: s */
    public C37963d f58254s;

    /* renamed from: t */
    public ProgressDialog f58255t;

    /* renamed from: u */
    public int f58256u = 0;

    /* renamed from: v */
    public long f58257v = 0;

    /* renamed from: w */
    public Handler f58258w = new HandlerC16279b();

    /* renamed from: x */
    public AdapterView.OnItemClickListener f58259x = new C16280c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment$a */
    public class RunnableC16278a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16278a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C39289a.f142833d) {
                Log.e("photo_debug", "PhotoFragment.onResume() call stopTffMovie() after 0.5s");
                C41515b.m167933g().m167956W();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment$b */
    public class HandlerC16279b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment$b$a */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C16267d.m62939d(PhotoFragment.this.getContext());
                PhotoFragment.this.f58258w.sendEmptyMessage(10006);
            }
        }

        public HandlerC16279b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 10006) {
                if (i11 == 10007) {
                    PhotoFragment photoFragment = PhotoFragment.this;
                    photoFragment.f58255t = ProgressDialog.show(photoFragment.getActivity(), PhotoFragment.this.getString(C8207R.string.wait), PhotoFragment.this.getString(C8207R.string.loading));
                    new a().start();
                }
            } else {
                if (PhotoFragment.this.f58255t != null) {
                    PhotoFragment.this.f58255t.dismiss();
                    PhotoFragment.this.f58255t = null;
                }
                PhotoFragment.this.f58254s.m156410a(C39289a.f142836g);
                PhotoFragment.this.f58254s.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment$c */
    public class C16280c implements AdapterView.OnItemClickListener {
        public C16280c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iM167970h = C41515b.m167933g().m167970h();
            boolean zM167979q = C41515b.m167933g().m167979q(PhotoFragment.f58251z);
            Log.e("play-stop", PhotoFragment.f58250y + " onItemClickListener(), isDeviceExist=" + (!zM167979q ? 1 : 0) + "; devIp=" + PhotoFragment.f58251z + "; devName=" + MediaBrowserActivity.f57956n);
            if (!zM167979q) {
                PhotoFragment.this.m123597C9(C8207R.string.dev_not_exist);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (jCurrentTimeMillis - PhotoFragment.this.f58257v >= C23470c.f86893b) {
                PhotoFragment.this.f58257v = jCurrentTimeMillis;
                if (1 == iM167970h || 10 == iM167970h) {
                    C41515b.m167933g().m167956W();
                    C41515b.m167933g().m167957X();
                    SystemClock.sleep(50L);
                }
                PhotoFragment.this.f58256u = i11;
                PhotoFragment photoFragment = PhotoFragment.this;
                photoFragment.m63030R9(photoFragment.f58256u);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            PhotoFragment photoFragment2 = PhotoFragment.this;
            photoFragment2.mo63010D9(photoFragment2.getString(C8207R.string.click_too_fast));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.PhotoFragment$d */
    public interface InterfaceC16281d {
        /* renamed from: o */
        void mo62693o(Uri uri);
    }

    /* renamed from: S9 */
    public static PhotoFragment m63029S9(String ip2) {
        f58251z = ip2;
        return new PhotoFragment();
    }

    /* renamed from: R9 */
    public final void m63030R9(int temp_pos) {
        String strM159004d = C39289a.f142836g.get(temp_pos).m159004d();
        String str = f58251z;
        if (str == null || str.length() < 1) {
            return;
        }
        int iM167970h = C41515b.m167933g().m167970h();
        if (1 == iM167970h || 10 == iM167970h) {
            C41515b.m167933g().m167956W();
            C41515b.m167933g().m167957X();
            C39289a.m159897b(0, "STOP_MIRROR");
        }
        Intent intent = new Intent(getActivity(), (Class<?>) PhotoPlayActivity.class);
        intent.putExtra("path", strM159004d);
        intent.putExtra("clicked_position", temp_pos);
        intent.putExtra("devIp", f58251z);
        intent.putExtra("name", C39289a.f142836g.get(temp_pos).m159003c());
        startActivity(intent);
    }

    /* renamed from: T9 */
    public void m63031T9(Uri uri) {
        InterfaceC16281d interfaceC16281d = this.f58252q;
        if (interfaceC16281d != null) {
            interfaceC16281d.mo62693o(uri);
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
                String str = f58250y;
                Log.e(str, str + " handleMessages() case What.STOP_MOVIE");
                C40423c.m164300a().m164301b(1);
                C40423c.m164300a().notify();
            }
            return;
        }
        synchronized (C40425e.m164302a()) {
            String str2 = f58250y;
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
        if (context instanceof InterfaceC16281d) {
            this.f58252q = (InterfaceC16281d) context;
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
        View viewInflate = inflater.inflate(C8207R.layout.fragment_feitu_photo, container, false);
        this.f58253r = (GridView) viewInflate.findViewById(C8207R.id.photo_gridview);
        C37963d c37963d = new C37963d(getContext(), C39289a.f142836g);
        this.f58254s = c37963d;
        this.f58253r.setAdapter((ListAdapter) c37963d);
        this.f58253r.setOnItemClickListener(this.f58259x);
        this.f58258w.sendEmptyMessage(10007);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() throws IOException {
        super.onDestroy();
        f58251z = null;
        Log.e(f58250y, "onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f58252q = null;
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() throws IOException {
        super.onPause();
        Log.e(f58250y, "onPause");
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IOException {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (C39289a.f142833d) {
            C39289a.f142833d = false;
            m123600k9().postDelayed(new RunnableC16278a(), 500L);
        }
        Log.e(f58250y, "onResume()");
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
        Log.e(f58250y, "onStop");
    }
}
