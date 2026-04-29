package com.chaoxing.mobile.exam.live;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.bean.LiveControlConfig;
import com.chaoxing.mobile.exam.live.C12203d;
import com.chaoxing.mobile.exam.view.ExamLiveFloatView;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.record.manager.C23913a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p20.C38875b;
import p20.C38876c;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ExamLiveManager implements LifecycleOwner {

    /* renamed from: n */
    public static final C12195a f41967n = new C12195a();

    /* renamed from: a */
    public String f41968a;

    /* renamed from: b */
    public long f41969b;

    /* renamed from: c */
    public C12204e f41970c;

    /* renamed from: d */
    public ExamLiveFloatView f41971d;

    /* renamed from: e */
    public C12203d f41972e;

    /* renamed from: f */
    public boolean f41973f;

    /* renamed from: g */
    public final LifecycleRegistry f41974g;

    /* renamed from: h */
    public long f41975h;

    /* renamed from: i */
    public final RunnableC12196b f41976i;

    /* renamed from: j */
    public boolean f41977j;

    /* renamed from: k */
    public InterfaceC12198d f41978k;

    /* renamed from: l */
    public InterfaceC12199e f41979l;

    /* renamed from: m */
    public final GenericLifecycleObserver f41980m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.live.ExamLiveManager$a */
    public static final class C12195a {

        /* renamed from: a */
        public static final AtomicBoolean f41982a = new AtomicBoolean();

        /* renamed from: b */
        public static final AtomicBoolean f41983b = new AtomicBoolean();

        /* renamed from: c */
        public final void m47105c() {
            m47109g(true);
            m47110h(false);
        }

        /* renamed from: f */
        public final void m47108f() {
            m47109g(false);
            m47110h(false);
        }

        public C12195a() {
        }

        /* renamed from: d */
        public boolean m47106d() {
            return f41982a.get();
        }

        /* renamed from: e */
        public boolean m47107e() {
            return f41983b.get();
        }

        /* renamed from: g */
        public final void m47109g(boolean isExLive) {
            f41982a.set(isExLive);
        }

        /* renamed from: h */
        public void m47110h(boolean isOpen) {
            f41983b.set(isOpen);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.live.ExamLiveManager$c */
    public static class C12197c {

        /* renamed from: a */
        @SuppressLint({"StaticFieldLeak"})
        public static final ExamLiveManager f41984a = new ExamLiveManager();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.live.ExamLiveManager$d */
    public interface InterfaceC12198d {
        /* renamed from: a */
        void mo46958a();

        /* renamed from: b */
        void mo46959b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.live.ExamLiveManager$e */
    public interface InterfaceC12199e {
        /* renamed from: a */
        void mo46974a(String protocol, String msg);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.live.ExamLiveManager$b */
    public class RunnableC12196b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC12196b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ExamLiveManager.m47079d(ExamLiveManager.this, 1000L);
            if (ExamLiveManager.this.f41975h >= ExamLiveManager.this.f41969b) {
                ExamLiveManager.this.m47102z();
            } else if (ExamLiveManager.this.f41970c != null) {
                ExamLiveManager.this.f41970c.m47131c();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    private ExamLiveManager() {
        this.f41968a = "";
        this.f41973f = false;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f41974g = lifecycleRegistry;
        this.f41975h = 0L;
        this.f41976i = new RunnableC12196b();
        this.f41977j = false;
        this.f41980m = new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.exam.live.ExamLiveManager.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    ExamLiveManager.this.f41979l = null;
                }
            }
        };
        lifecycleRegistry.markState(Lifecycle.State.CREATED);
    }

    /* renamed from: b */
    public static /* synthetic */ void m47077b(ExamLiveManager examLiveManager, int i11) {
        examLiveManager.m47090n(examLiveManager.f41968a, i11);
        if (i11 == 12) {
            examLiveManager.f41973f = true;
            C12204e c12204e = new C12204e();
            examLiveManager.f41970c = c12204e;
            c12204e.m47130b(examLiveManager.f41976i);
            examLiveManager.f41970c.m47131c();
            f41967n.m47105c();
            return;
        }
        if (i11 != 30) {
            if (i11 == 23) {
                examLiveManager.m47102z();
                return;
            }
            return;
        }
        examLiveManager.f41968a = "";
        examLiveManager.f41973f = false;
        C12204e c12204e2 = examLiveManager.f41970c;
        if (c12204e2 != null) {
            c12204e2.m47129a();
        }
        examLiveManager.f41970c = null;
        C12195a c12195a = f41967n;
        if (!c12195a.m47106d() || !c12195a.m47107e()) {
            examLiveManager.f41975h = 0L;
        }
        if (examLiveManager.f41977j) {
            examLiveManager.f41975h = 0L;
            examLiveManager.f41977j = false;
        }
        ExamLiveFloatView examLiveFloatView = examLiveManager.f41971d;
        if (examLiveFloatView != null) {
            examLiveFloatView.m47194b();
            examLiveManager.f41971d = null;
        }
        examLiveManager.f41972e = null;
        if (examLiveManager.f41975h == 0) {
            examLiveManager.f41974g.markState(Lifecycle.State.DESTROYED);
        }
        c12195a.m47108f();
        InterfaceC12198d interfaceC12198d = examLiveManager.f41978k;
        if (interfaceC12198d != null) {
            interfaceC12198d.mo46959b();
        }
    }

    /* renamed from: d */
    public static /* synthetic */ long m47079d(ExamLiveManager examLiveManager, long j11) {
        long j12 = examLiveManager.f41975h + j11;
        examLiveManager.f41975h = j12;
        return j12;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f41974g;
    }

    /* renamed from: i */
    public boolean m47086i() {
        if (this.f41973f) {
            return false;
        }
        long j11 = this.f41975h;
        return j11 > 0 && j11 < this.f41969b;
    }

    /* renamed from: k */
    public final void m47088k(final Activity context, final LiveParams params) {
        final ArrayList arrayList = new ArrayList(2);
        new C38876c((BaseActivity) context).m158744r("android.permission.CAMERA", "android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.exam.live.a
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                ExamLiveManager.m47076a(this.f41985a, arrayList, context, params, (C38875b) obj);
            }
        });
    }

    /* renamed from: m */
    public boolean m47089m() {
        return this.f41973f || m47086i();
    }

    /* renamed from: n */
    public final void m47090n(String liveId, int status) {
        if (this.f41979l != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("liveId", liveId);
                jSONObject.put("liveStatus", status);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            this.f41979l.mo46974a("CLIENT_EXAM_LIVE_CONTROL", jSONObject.toString());
        }
    }

    /* renamed from: o */
    public void m47091o(int visibility) {
        ExamLiveFloatView examLiveFloatView = this.f41971d;
        if (examLiveFloatView != null) {
            examLiveFloatView.setVisibility(visibility);
        }
    }

    /* renamed from: p */
    public void m47092p(InterfaceC12198d onExamLiveListener) {
        this.f41978k = onExamLiveListener;
    }

    /* renamed from: q */
    public void m47093q(LifecycleOwner owner, InterfaceC12199e onExamLiveMessageListener) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(this.f41980m);
        this.f41979l = onExamLiveMessageListener;
    }

    /* renamed from: r */
    public void m47094r(Activity context, LiveControlConfig config) {
        if (config == null) {
            return;
        }
        String liveId = config.getLiveId();
        boolean zIsSwitchCamera = config.isSwitchCamera();
        int enable = config.getEnable();
        if (TextUtils.isEmpty(this.f41968a) || !this.f41968a.equals(liveId)) {
            if (context != null) {
                C6335d.m22919d().mo22954v(context.getResources().getString(C8207R.string.exam_same_live));
            }
        } else {
            if (zIsSwitchCamera) {
                m47085A();
            }
            if (enable == 0) {
                this.f41977j = true;
                m47102z();
            }
        }
    }

    /* renamed from: s */
    public final boolean m47095s() {
        return this.f41972e != null;
    }

    /* renamed from: a */
    public static /* synthetic */ void m47076a(ExamLiveManager examLiveManager, List list, Activity activity, LiveParams liveParams, C38875b c38875b) {
        examLiveManager.getClass();
        list.add(c38875b);
        if (list.size() == 2) {
            if (((C38875b) list.get(0)).f141759b && ((C38875b) list.get(1)).f141759b) {
                InterfaceC12198d interfaceC12198d = examLiveManager.f41978k;
                if (interfaceC12198d != null) {
                    interfaceC12198d.mo46958a();
                }
                examLiveManager.m47100x(activity, liveParams);
            } else {
                int i11 = 22;
                if (((C38875b) list.get(0)).f141759b || ((C38875b) list.get(1)).f141759b) {
                    if (!((C38875b) list.get(0)).f141759b) {
                        if ("android.permission.CAMERA".equals(((C38875b) list.get(0)).f141758a)) {
                            C6518a.m23605j(activity, C8207R.string.public_permission_camera).m23623s();
                            i11 = 2201;
                        }
                    } else if (!((C38875b) list.get(1)).f141759b && "android.permission.RECORD_AUDIO".equals(((C38875b) list.get(1)).f141758a)) {
                        C6518a.m23605j(activity, C8207R.string.public_permission_record_audio).m23623s();
                        i11 = 2202;
                    }
                }
                examLiveManager.m47090n(examLiveManager.f41968a, i11);
            }
            list.clear();
        }
    }

    /* renamed from: l */
    public static ExamLiveManager m47084l() {
        return C12197c.f41984a;
    }

    /* renamed from: A */
    public void m47085A() {
        if (m47095s()) {
            this.f41972e.m47128p();
        }
    }

    /* renamed from: j */
    public final void m47087j(Activity context, LiveParams params) {
        if (C16621d3.m64609c()) {
            C6518a.m23605j(context, C8207R.string.vl_is_living).m23623s();
            m47090n(this.f41968a, 21);
        } else if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            C6518a.m23605j(context, C8207R.string.vl_is_recording).m23623s();
            m47090n(this.f41968a, 21);
        } else {
            m47088k(context, params);
        }
    }

    /* renamed from: t */
    public void m47096t() {
        if (m47095s()) {
            this.f41972e.m47119g();
        }
    }

    /* renamed from: u */
    public void m47097u() {
        if (m47095s()) {
            this.f41972e.m47120h();
        }
        C16621d3.m64611e(false);
    }

    /* renamed from: v */
    public void m47098v() {
        if (m47095s()) {
            this.f41972e.m47121i();
        }
    }

    /* renamed from: w */
    public void m47099w(Activity context, LiveParams params) {
        this.f41968a = params.getLiveId();
        m47087j(context, params);
    }

    /* renamed from: x */
    public final void m47100x(Activity context, LiveParams liveParams) {
        this.f41969b = liveParams.getLiveMaxTime();
        if (this.f41971d == null) {
            this.f41971d = new ExamLiveFloatView(context);
        }
        this.f41971d.m47197e();
        C12203d c12203d = new C12203d();
        this.f41972e = c12203d;
        c12203d.m47123k(new C12203d.d() { // from class: com.chaoxing.mobile.exam.live.b
            @Override // com.chaoxing.mobile.exam.live.C12203d.d
            /* renamed from: a */
            public final void mo47112a(int i11) {
                ExamLiveManager.m47077b(this.f41989a, i11);
            }
        });
        this.f41972e.m47118f(context);
        this.f41972e.m47122j(this.f41971d.m47198f());
        this.f41972e.m47124l(liveParams);
        C16621d3.m64611e(true);
    }

    /* renamed from: y */
    public void m47101y() {
        if (m47095s()) {
            this.f41972e.m47126n();
        }
    }

    /* renamed from: z */
    public final void m47102z() {
        m47101y();
        m47097u();
    }
}
