package com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu;

import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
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
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MediaBrowserActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.activityfeitu.MusicPlayActivity;
import com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.C16267d;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import ni.C37960a;
import p859pi.C38993a;
import p886qi.C39289a;
import p886qi.C39290b;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.InterfaceC40426f;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MusicFragment extends com.toofifi.mobile.base.BaseFragment {

    /* renamed from: L */
    public static final String f58224L = "MusicFragment";

    /* renamed from: M */
    public static String f58225M;

    /* renamed from: C */
    public boolean f58228C;

    /* renamed from: D */
    public boolean f58229D;

    /* renamed from: q */
    public InterfaceC16277f f58237q;

    /* renamed from: r */
    public ListView f58238r;

    /* renamed from: s */
    public C37960a f58239s;

    /* renamed from: u */
    public RelativeLayout f58241u;

    /* renamed from: v */
    public ImageView f58242v;

    /* renamed from: w */
    public ImageView f58243w;

    /* renamed from: x */
    public ProgressDialog f58244x;

    /* renamed from: y */
    public TextView f58245y;

    /* renamed from: z */
    public TextView f58246z;

    /* renamed from: t */
    public List<C38993a> f58240t = new ArrayList();

    /* renamed from: A */
    public int f58226A = -1;

    /* renamed from: B */
    public int f58227B = 0;

    /* renamed from: E */
    public long f58230E = 0;

    /* renamed from: F */
    public long f58231F = 0;

    /* renamed from: G */
    public IntentFilter f58232G = new IntentFilter();

    /* renamed from: H */
    public Handler f58233H = new HandlerC16273b();

    /* renamed from: I */
    public AdapterView.OnItemClickListener f58234I = new C16274c();

    /* renamed from: J */
    public View.OnClickListener f58235J = new ViewOnClickListenerC16275d();

    /* renamed from: K */
    public BroadcastReceiver f58236K = new C16276e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$a */
    public class RunnableC16272a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16272a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MusicFragment.this.f58238r.smoothScrollToPosition(MusicFragment.this.f58226A);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$b */
    public class HandlerC16273b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$b$a */
        public class a extends Thread {
            public a() {
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                C16267d.m62937b(MusicFragment.this.getContext());
                MusicFragment.this.f58233H.sendEmptyMessage(10011);
            }
        }

        public HandlerC16273b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 10010) {
                if (i11 == 10011) {
                    if (MusicFragment.this.f58244x != null) {
                        MusicFragment.this.f58244x.dismiss();
                        MusicFragment.this.f58244x = null;
                    }
                    MusicFragment.this.f58239s.m156396c(C39289a.f142838i);
                    MusicFragment.this.f58239s.notifyDataSetChanged();
                    MusicFragment.this.m63012fa();
                }
            } else {
                MusicFragment musicFragment = MusicFragment.this;
                musicFragment.f58244x = ProgressDialog.show(musicFragment.getActivity(), "请稍等", "正在加载....");
                new a().start();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$c */
    public class C16274c implements AdapterView.OnItemClickListener {
        public C16274c() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onItemClickEnter(view, i11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM158992f = C39289a.f142838i.get(i11).m158992f();
            boolean zM167979q = C41515b.m167933g().m167979q(MusicFragment.f58225M);
            Log.e("play-stop", MusicFragment.f58224L + " onItemClickListener(), isDeviceExist=" + (!zM167979q ? 1 : 0) + "; devIp=" + MusicFragment.f58225M + "; devName=" + MediaBrowserActivity.f57956n);
            if (!zM167979q) {
                MusicFragment.this.mo63010D9("设备已断开，请重新连接设备");
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            int iM167970h = C41515b.m167933g().m167970h();
            if (1 == iM167970h || 10 == iM167970h) {
                C41515b.m167933g().m167956W();
                C41515b.m167933g().m167957X();
                SystemClock.sleep(50L);
            }
            if (strM158992f != null && strM158992f.length() >= 1 && strM158992f.lastIndexOf(C3734b.f7400h) >= 0 && strM158992f.toLowerCase().endsWith("mp3")) {
                if (jCurrentTimeMillis - MusicFragment.this.f58230E >= C23470c.f86893b) {
                    MusicFragment.this.f58230E = jCurrentTimeMillis;
                    if (MusicFragment.this.f58226A != i11) {
                        MusicFragment.this.m63008ca(i11);
                        MusicFragment.this.f58226A = i11;
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                MusicFragment.this.mo63010D9("点击过快");
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            MusicFragment.this.mo63010D9("格式不支持");
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$d */
    public class ViewOnClickListenerC16275d implements View.OnClickListener {
        public ViewOnClickListenerC16275d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Log.e(MusicFragment.f58224L, "mOnClickListener. clicked_position=" + MusicFragment.this.f58226A);
            if (MusicFragment.this.f58226A == -1) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (v11 == MusicFragment.this.f58241u) {
                Intent intent = new Intent(MusicFragment.this.getActivity(), (Class<?>) MusicPlayActivity.class);
                String strM158992f = C39289a.f142838i.get(MusicFragment.this.f58226A).m158992f();
                String strM158989c = C39289a.f142838i.get(MusicFragment.this.f58226A).m158989c();
                String strM158988b = C39289a.f142838i.get(MusicFragment.this.f58226A).m158988b();
                int iM158990d = C39289a.f142838i.get(MusicFragment.this.f58226A).m158990d();
                if (strM158992f == null) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                intent.putExtra("music_path", strM158992f);
                intent.putExtra("music_name", strM158989c);
                intent.putExtra("music_artist", strM158988b);
                intent.putExtra("music_duration", iM158990d);
                intent.putExtra("music_cur_pos", MusicFragment.this.f58227B);
                intent.putExtra("clicked_position", MusicFragment.this.f58226A);
                intent.putExtra("isPlaying", MusicFragment.this.f58228C);
                intent.putExtra("devIp", MusicFragment.f58225M);
                MusicFragment.this.startActivity(intent);
            } else if (v11 == MusicFragment.this.f58242v) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - MusicFragment.this.f58230E >= C23470c.f86893b) {
                    MusicFragment.this.f58230E = jCurrentTimeMillis;
                    int i11 = MusicFragment.this.f58226A + 1;
                    if (i11 <= C39289a.f142838i.size() - 1) {
                        MusicFragment.this.f58226A = i11;
                        MusicFragment.this.m63008ca(i11);
                    } else {
                        C6518a.m23605j(MusicFragment.this.getActivity(), C8207R.string.the_last_one).m23623s();
                        NBSActionInstrumentation.onClickEventExit();
                        return;
                    }
                } else {
                    C6518a.m23605j(MusicFragment.this.getActivity(), C8207R.string.click_too_fast).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (v11 == MusicFragment.this.f58243w) {
                Log.e(MusicFragment.f58224L, "music_bottom_play_stop_img, isPlaying=" + MusicFragment.this.f58228C);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 - MusicFragment.this.f58231F >= C23470c.f86893b) {
                    MusicFragment.this.f58231F = jCurrentTimeMillis2;
                    if (MusicFragment.this.f58228C) {
                        C41515b.m167933g().m167980r();
                    } else if (!MusicFragment.this.f58229D) {
                        C41515b.m167933g().m167985w();
                    } else {
                        MusicFragment musicFragment = MusicFragment.this;
                        musicFragment.m63008ca(musicFragment.f58226A);
                    }
                } else {
                    C6518a.m23605j(MusicFragment.this.getActivity(), C8207R.string.click_too_fast).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$e */
    public class C16276e extends BroadcastReceiver {
        public C16276e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            boolean booleanExtra = intent.getBooleanExtra("b_isStoped", false);
            Log.e(MusicFragment.f58224L, "mReceiver, action=" + action + "; isPlaying=" + MusicFragment.this.f58228C + ",isStoped=" + booleanExtra);
            if (C39290b.f142855P.equals(action) && !booleanExtra) {
                int intExtra = intent.getIntExtra("cur_index", 0);
                String strM158989c = C39289a.f142838i.get(intExtra).m158989c();
                String strM158988b = C39289a.f142838i.get(intExtra).m158988b();
                MusicFragment.this.f58241u.setVisibility(0);
                MusicFragment.this.f58245y.setText(strM158989c);
                MusicFragment.this.f58246z.setText(strM158988b);
                MusicFragment.this.m63013ga();
                MusicFragment.this.f58226A = intExtra;
                MusicFragment.this.f58239s.m156395b(MusicFragment.this.f58226A);
                MusicFragment.this.f58239s.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.fragmentfeitu.MusicFragment$f */
    public interface InterfaceC16277f {
        /* renamed from: o */
        void mo62693o(Uri uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m63008ca(int temp_pos) throws Resources.NotFoundException {
        String str = f58224L;
        Log.e(str, "callMusicPlay() enter. temp_pos=" + temp_pos);
        if (temp_pos < 0 || temp_pos >= C39289a.f142838i.size()) {
            return;
        }
        String strM158992f = C39289a.f142838i.get(temp_pos).m158992f();
        String strM158989c = C39289a.f142838i.get(temp_pos).m158989c();
        String strM158988b = C39289a.f142838i.get(temp_pos).m158988b();
        if (strM158992f == null) {
            return;
        }
        int iM167970h = C41515b.m167933g().m167970h();
        if (1 == iM167970h || 10 == iM167970h) {
            C41515b.m167933g().m167956W();
            C41515b.m167933g().m167957X();
            C39289a.m159897b(0, "STOP_MIRROR");
        }
        int iM167949P = C41515b.m167933g().m167949P(2, strM158992f);
        if (iM167949P == 0) {
            this.f58239s.m156395b(temp_pos);
            this.f58239s.notifyDataSetChanged();
            this.f58245y.setText(strM158989c);
            this.f58246z.setText(strM158988b);
        } else {
            this.f58241u.setVisibility(8);
            Log.e(str, "callMusicPlay() failed. callCode=" + iM167949P);
            m123597C9(C8207R.string.music_play_failed);
        }
        m63013ga();
    }

    /* renamed from: da */
    public static MusicFragment m63009da(String ip2) {
        f58225M = ip2;
        return new MusicFragment();
    }

    private void initView(View v11) {
        this.f58238r = (ListView) v11.findViewById(C8207R.id.music_listview);
        C37960a c37960a = new C37960a(getContext(), this.f58240t);
        this.f58239s = c37960a;
        this.f58238r.setAdapter((ListAdapter) c37960a);
        this.f58238r.setOnItemClickListener(this.f58234I);
        this.f58241u = (RelativeLayout) v11.findViewById(C8207R.id.music_bottom_ctl_layout);
        this.f58242v = (ImageView) v11.findViewById(C8207R.id.music_bottom_next_img);
        this.f58243w = (ImageView) v11.findViewById(C8207R.id.music_bottom_play_stop_img);
        this.f58241u.setOnClickListener(this.f58235J);
        this.f58242v.setOnClickListener(this.f58235J);
        this.f58243w.setOnClickListener(this.f58235J);
        this.f58245y = (TextView) v11.findViewById(C8207R.id.music_name_focus_text);
        this.f58246z = (TextView) v11.findViewById(C8207R.id.music_artist_focus_text);
    }

    /* renamed from: ea */
    public void m63011ea(Uri uri) {
        InterfaceC16277f interfaceC16277f = this.f58237q;
        if (interfaceC16277f != null) {
            interfaceC16277f.mo62693o(uri);
        }
    }

    /* renamed from: fa */
    public final void m63012fa() {
        if (C39289a.f142838i.size() > 1) {
            this.f58242v.setBackgroundResource(C8207R.drawable.music_bottom_next_selector);
            this.f58242v.setEnabled(true);
        } else {
            this.f58242v.setBackgroundResource(C8207R.drawable.bottombar_next_disable);
            this.f58242v.setEnabled(false);
        }
    }

    /* renamed from: ga */
    public final void m63013ga() {
        if (this.f58228C) {
            this.f58243w.setBackgroundResource(C8207R.drawable.music_bottom_stop_selector);
        } else {
            this.f58243w.setBackgroundResource(C8207R.drawable.music_bottom_play_selector);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        String str = f58224L;
        Log.e(str, "onAttach() enter.");
        super.onAttach(context);
        if (context instanceof InterfaceC16277f) {
            this.f58237q = (InterfaceC16277f) context;
            Log.e(str, "onAttach() exit.");
        } else {
            throw new RuntimeException(context.toString() + " must implement OnFragmentInteractionListener");
        }
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) throws IOException {
        String str = f58224L;
        Log.e(str, "onCreate() enter. savedInstanceState=" + savedInstanceState);
        super.onCreate(savedInstanceState);
        this.f58232G.addAction(C39290b.f142855P);
        getActivity().registerReceiver(this.f58236K, this.f58232G);
        Log.e(str, "onCreate() exit. savedInstanceState=" + savedInstanceState);
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() throws IOException {
        String str = f58224L;
        Log.e(str, "onDestroy() enter.");
        super.onDestroy();
        getActivity().unregisterReceiver(this.f58236K);
        f58225M = null;
        Log.e(str, "onDestroy() exit.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        String str = f58224L;
        Log.e(str, "onDetach() enter.");
        super.onDetach();
        this.f58237q = null;
        Log.e(str, "onDetach() exit.");
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() throws IOException {
        String str = f58224L;
        Log.e(str, "onPause() enter.");
        super.onPause();
        Log.e(str, "onPause() exit.");
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        String str = f58224L;
        Log.e(str, "onSaveInstanceState() enter.outState=" + outState);
        super.onSaveInstanceState(outState);
        Log.e(str, "onSaveInstanceState() exit.outState=" + outState);
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        String str = f58224L;
        Log.e(str, "onStop() enter.");
        super.onStop();
        Log.e(str, "onStop() exit.");
    }

    public MusicFragment() {
        Log.e(f58224L, "MusicFragment() constructor.");
    }

    @Override // com.toofifi.mobile.base.BaseFragment
    /* renamed from: D9 */
    public void mo63010D9(String msg) {
        C6518a.m23606k(getActivity(), msg).m23623s();
    }

    @Override // com.toofifi.mobile.base.BaseFragment
    /* renamed from: m9 */
    public void mo63014m9(Message message, int what) throws IOException {
        String str;
        super.mo63014m9(message, what);
        if (what != 4098) {
            if (what != 4107) {
                switch (what) {
                    case InterfaceC40426f.f147465Q /* 4297 */:
                        this.f58228C = true;
                        this.f58229D = false;
                        this.f58241u.setVisibility(0);
                        this.f58243w.setImageResource(C8207R.drawable.music_bottom_stop_selector);
                        String str2 = f58224L;
                        Log.e(str2, "START_MOVIE");
                        synchronized (C40421a.m164298a()) {
                            Log.e(str2, str2 + " handleMessages() case What.START_MOVIE");
                            C40421a.m164298a().m164299b(1);
                            C40421a.m164298a().notify();
                        }
                        return;
                    case InterfaceC40426f.f147467R /* 4298 */:
                        this.f58226A = -1;
                        this.f58228C = false;
                        this.f58229D = true;
                        this.f58243w.setImageResource(C8207R.drawable.music_bottom_play_selector);
                        this.f58241u.setVisibility(8);
                        this.f58239s.m156395b(-1);
                        this.f58239s.notifyDataSetChanged();
                        synchronized (C40423c.m164300a()) {
                            str = f58224L;
                            Log.e(str, str + " handleMessages() case What.STOP_MOVIE");
                            C40423c.m164300a().m164301b(1);
                            C40423c.m164300a().notify();
                        }
                        Log.e(str, "STOP_MOVIE, clicked_position=" + this.f58226A);
                        return;
                    case InterfaceC40426f.f147469S /* 4299 */:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        Log.e(f58224L, "RESUME_MOVIE, isResumeOk=" + zBooleanValue);
                        this.f58228C = true;
                        this.f58229D = false;
                        this.f58243w.setImageResource(C8207R.drawable.music_bottom_stop_selector);
                        return;
                    case InterfaceC40426f.f147471T /* 4300 */:
                        boolean zBooleanValue2 = ((Boolean) message.obj).booleanValue();
                        Log.e(f58224L, "PAUSE_MOVIE, isPauseOk=" + zBooleanValue2);
                        this.f58228C = false;
                        this.f58229D = false;
                        this.f58243w.setImageResource(C8207R.drawable.music_bottom_play_selector);
                        return;
                    case InterfaceC40426f.f147473U /* 4301 */:
                        Log.e(f58224L, "VIDEONAME_TOO_LONG");
                        this.f58229D = true;
                        return;
                    default:
                        return;
                }
            }
            this.f58227B = ((Integer) message.obj).intValue();
            return;
        }
        String str3 = f58224L;
        Log.e(str3, "REQUEST_TIMEOUT");
        this.f58229D = true;
        synchronized (C40425e.m164302a()) {
            Log.e(str3, str3 + " handleMessages() case What.STOP_MOVIE");
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // com.toofifi.mobile.base.BaseFragment
    /* renamed from: n9 */
    public void mo63015n9() throws IOException {
        m123600k9();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_feitu_music, container, false);
        initView(viewInflate);
        this.f58233H.sendEmptyMessage(10010);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() throws IOException {
        int i11;
        NBSFragmentSession.fragmentResumeBegin(this);
        String str = f58224L;
        Log.e(str, "onResume() enter. isPlaying=" + this.f58228C + ",clicked_position=" + this.f58226A);
        super.onResume();
        if (this.f58226A != -1) {
            this.f58241u.setVisibility(0);
            m63012fa();
            int i12 = this.f58226A;
            if (i12 != -1 && C39289a.f142838i.get(i12) != null) {
                String strM158989c = C39289a.f142838i.get(this.f58226A).m158989c();
                String strM158988b = C39289a.f142838i.get(this.f58226A).m158988b();
                if (strM158989c != null) {
                    this.f58245y.setText(strM158989c);
                }
                if (strM158988b != null) {
                    this.f58246z.setText(strM158988b);
                }
            }
            C37960a c37960a = this.f58239s;
            if (c37960a != null && (i11 = this.f58226A) != -1) {
                c37960a.m156395b(i11);
                this.f58239s.notifyDataSetChanged();
                ListView listView = this.f58238r;
                if (listView != null) {
                    listView.post(new RunnableC16272a());
                }
            }
            if (this.f58228C) {
                this.f58243w.setBackgroundResource(C8207R.drawable.music_bottom_stop_selector);
            } else {
                this.f58243w.setBackgroundResource(C8207R.drawable.music_bottom_play_selector);
            }
        } else {
            this.f58241u.setVisibility(8);
            this.f58243w.setBackgroundResource(C8207R.drawable.music_bottom_play_selector);
        }
        Log.e(str, "onResume() exit. isPlaying=" + this.f58228C);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.toofifi.mobile.base.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
