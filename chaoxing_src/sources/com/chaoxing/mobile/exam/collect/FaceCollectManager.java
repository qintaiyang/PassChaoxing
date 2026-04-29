package com.chaoxing.mobile.exam.collect;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionConfig;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.view.View;
import androidx.activity.C0264s;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.course.shot.C11632b;
import com.chaoxing.mobile.course.shot.MediaProjectionService;
import com.chaoxing.mobile.exam.face.C12189a;
import com.chaoxing.mobile.exam.face.ExamFaceImageCapture;
import com.chaoxing.mobile.exam.live.C12202c;
import com.chaoxing.mobile.exam.live.ExamLiveManager;
import com.chaoxing.mobile.exam.upload.C12215a;
import com.chaoxing.mobile.exam.upload.C12218d;
import com.chaoxing.mobile.exam.view.C12222b;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.webapp.C23365x;
import com.chaoxing.mobile.webapp.bean.CollectData;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.fanzhou.loader.Result;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import es.C32885c;
import es.InterfaceC32884b;
import es.InterfaceC32897o;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import kh.C35312a;
import kh.C35313b;
import mg.C37746a;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p517di.C32595c;
import p517di.C32599g;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FaceCollectManager {

    /* renamed from: C */
    public static final int f41854C = 18504;

    /* renamed from: D */
    public static final int f41855D = 1;

    /* renamed from: E */
    public static final int f41856E = 2;

    /* renamed from: F */
    public static InterfaceC32884b f41857F = null;

    /* renamed from: G */
    public static InterfaceC32897o f41858G = null;

    /* renamed from: H */
    public static FaceCollectManager f41859H = null;

    /* renamed from: I */
    public static final String f41860I = "screen_capture_temp";

    /* renamed from: J */
    public static final String f41861J = "screen_capture_";

    /* renamed from: K */
    public static final long f41862K = 300000;

    /* renamed from: f */
    public AppCompatActivity f41870f;

    /* renamed from: g */
    public String f41871g;

    /* renamed from: h */
    public String f41872h;

    /* renamed from: i */
    public String f41873i;

    /* renamed from: j */
    public String f41874j;

    /* renamed from: k */
    public int f41875k;

    /* renamed from: l */
    public int f41876l;

    /* renamed from: m */
    public int f41877m;

    /* renamed from: n */
    public int f41878n;

    /* renamed from: o */
    public int f41879o;

    /* renamed from: p */
    public int f41880p;

    /* renamed from: q */
    public int f41881q;

    /* renamed from: r */
    public int f41882r;

    /* renamed from: s */
    public LiveParams f41883s;

    /* renamed from: t */
    public int f41884t;

    /* renamed from: u */
    public int f41885u;

    /* renamed from: a */
    public int f41865a = 0;

    /* renamed from: b */
    public int f41866b = 0;

    /* renamed from: c */
    public long f41867c = 0;

    /* renamed from: d */
    public String f41868d = "";

    /* renamed from: e */
    public Handler f41869e = new Handler();

    /* renamed from: v */
    public final DefaultLifecycleObserver f41886v = new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.exam.collect.FaceCollectManager.5

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$5$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (FaceCollectManager.this.m46938j0() && !ExamLiveManager.m47084l().m47089m()) {
                    C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "showFaceWindow");
                    ExamFaceImageCapture.m47019g().m47028o(FaceCollectManager.this.f41870f, FaceCollectManager.this.f41882r);
                    FaceCollectManager.this.m46915L();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(@NonNull LifecycleOwner owner) {
            FaceCollectManager.this.f41870f.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(@NonNull LifecycleOwner owner) {
            if (FaceCollectManager.this.f41865a == 1) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "on_resume");
                if (FaceCollectManager.this.m46917N()) {
                    FaceCollectManager.this.f41869e.postDelayed(new a(), 1000L);
                } else {
                    C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "camera_permission_error");
                    FaceCollectManager.this.m46952x0();
                }
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            C1715c.m2023a(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(@NonNull LifecycleOwner owner) {
            ExamFaceImageCapture.m47019g().m47030q();
            ExamFaceImageCapture.m47019g().m47023j();
            FaceCollectManager.this.f41869e.removeCallbacksAndMessages(null);
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "on_pause");
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            C1715c.m2027e(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            C1715c.m2028f(this, lifecycleOwner);
        }
    };

    /* renamed from: w */
    public final DefaultLifecycleObserver f41887w = new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.exam.collect.FaceCollectManager.6
        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(@NonNull LifecycleOwner owner) {
            FaceCollectManager.this.f41870f.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            C1715c.m2023a(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onPause(@NonNull LifecycleOwner owner) {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "pause_live");
            FaceCollectManager.this.m46944p0();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(@NonNull LifecycleOwner owner) {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "resume_live");
            if (FaceCollectManager.this.f41865a == 1) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "live_resume");
                FaceCollectManager.this.m46951w0();
            }
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            C1715c.m2027e(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            C1715c.m2028f(this, lifecycleOwner);
        }
    };

    /* renamed from: x */
    public InterfaceC8103d f41888x = new C12165a();

    /* renamed from: y */
    public C11632b.d f41889y = new C12170f();

    /* renamed from: z */
    public long f41890z = 0;

    /* renamed from: A */
    public boolean f41863A = true;

    /* renamed from: B */
    public boolean f41864B = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$a */
    public class C12165a extends C8115p {
        public C12165a() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppForeground");
            if (ExamLiveManager.m47084l().m47089m()) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppForeground_live");
                ExamLiveManager.m47084l().m47098v();
                if (Build.VERSION.SDK_INT < 24) {
                    ExamLiveManager.m47084l().m47091o(0);
                    return;
                }
                return;
            }
            if (FaceCollectManager.this.f41865a == 1) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppForeground_collect_timer");
                if (FaceCollectManager.this.f41879o == 1) {
                    C12182f.m46979d().m46982f((new Random().nextInt((FaceCollectManager.this.f41881q - FaceCollectManager.this.f41880p) + 1) + FaceCollectManager.this.f41880p) * 60000);
                } else {
                    C12182f.m46979d().m46982f(FaceCollectManager.this.f41867c);
                }
            }
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppBackground");
            if (ExamLiveManager.m47084l().m47089m()) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppBackground_pause_live");
                ExamLiveManager.m47084l().m47096t();
                if (Build.VERSION.SDK_INT < 24) {
                    ExamLiveManager.m47084l().m47091o(8);
                    return;
                }
                return;
            }
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "onAppBackground_stop_timer");
            C12182f.m46979d().m46980c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$b */
    public class RunnableC12166b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C35313b val$event;

        public RunnableC12166b(final C35313b val$event) {
            this.val$event = val$event;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FaceCollectManager.this.f41883s = this.val$event.m140657a();
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "cmd_live");
            FaceCollectManager.this.m46911D0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$c */
    public class RunnableC12167c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12167c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceCollectManager.this.f41865a == 1) {
                ExamFaceImageCapture.m47019g().m47028o(FaceCollectManager.this.f41870f, FaceCollectManager.this.f41882r);
                if (FaceCollectManager.this.f41885u == 1) {
                    Random random = new Random();
                    if (FaceCollectManager.this.f41879o != 1) {
                        FaceCollectManager.this.m46949u0(0L);
                    } else {
                        C12182f.m46979d().m46982f((random.nextInt((FaceCollectManager.this.f41881q - FaceCollectManager.this.f41880p) + 1) + FaceCollectManager.this.f41880p) * 60000);
                    }
                    FaceCollectManager.this.m46916M();
                } else if (FaceCollectManager.this.f41875k == 1) {
                    C12182f.m46979d().m46983g(FaceCollectManager.this.f41867c, 2147483647L);
                } else {
                    C12182f.m46979d().m46983g(FaceCollectManager.this.f41867c, FaceCollectManager.this.f41867c);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$d */
    public class RunnableC12168d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12168d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceCollectManager.this.f41866b == 1) {
                FaceCollectManager.this.m46919P();
                if (C11632b.m44895o()) {
                    if (C11632b.m44894n().m44908q()) {
                        C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "shot_start");
                        FaceCollectManager.this.m46912E0();
                        FaceCollectManager.this.m46909B0();
                    } else {
                        C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "shot_permission");
                        if (Build.VERSION.SDK_INT >= 34) {
                            FaceCollectManager.this.f41870f.startActivityForResult(((MediaProjectionManager) FaceCollectManager.this.f41870f.getSystemService("media_projection")).createScreenCaptureIntent(MediaProjectionConfig.createConfigForDefaultDisplay()), FaceCollectManager.f41854C);
                        } else {
                            FaceCollectManager.this.f41870f.startActivityForResult(((MediaProjectionManager) FaceCollectManager.this.f41870f.getSystemService("media_projection")).createScreenCaptureIntent(), FaceCollectManager.f41854C);
                        }
                    }
                } else {
                    C6518a.m23606k(FaceCollectManager.this.f41870f, "版本过低,无法截屏").m23623s();
                }
            } else {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "no_shot_collect_camera");
                FaceCollectManager.this.m46915L();
                ExamFaceImageCapture.m47019g().m47029p(null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$e */
    public class RunnableC12169e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12169e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C11632b.m44894n().m44899D();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$f */
    public class C12170f implements C11632b.d {

        /* renamed from: a */
        public CollectData f41898a;

        public C12170f() {
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: c */
        public void mo44922c() {
            CollectData collectData = new CollectData();
            this.f41898a = collectData;
            collectData.setCaptureType(CollectData.CaptureType.SCREEN_SHOT.ordinal());
            this.f41898a.setUploadStatus(0);
            this.f41898a.setPicCollectTime(System.currentTimeMillis());
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: e */
        public void mo44924e(String path) {
            if (FaceCollectManager.this.m46937i0()) {
                return;
            }
            this.f41898a.setLocalPath(path);
            this.f41898a.setCollectStatus(1);
            this.f41898a.setUploadStatus(0);
            this.f41898a.setCompleteTime(System.currentTimeMillis());
            FaceCollectManager.this.m46915L();
            FaceCollectManager.this.m46933e0(this.f41898a);
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: a */
        public void mo44920a(String msg) {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "shot_end_error_" + msg);
            this.f41898a.setUploadStatus(2);
            this.f41898a.setCollectStatus(0);
            this.f41898a.setCollectStatusCode(100);
            this.f41898a.setCompleteTime(System.currentTimeMillis());
            this.f41898a.setCaptureType(CollectData.CaptureType.SCREEN_SHOT.ordinal());
            FaceCollectManager.this.m46915L();
            FaceCollectManager.this.m46933e0(this.f41898a);
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: b */
        public void mo44921b(MediaProjectionService mMediaProjectionService) {
            C11632b.m44894n().m44896A(FaceCollectManager.this.m46922S());
            FaceCollectManager.this.m46909B0();
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "shot_mediaProjection");
        }

        @Override // com.chaoxing.mobile.course.shot.C11632b.d
        /* renamed from: d */
        public void mo44923d() {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "shot_occupy");
            FaceCollectManager.this.m46946r0();
            FaceCollectManager.this.m46915L();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$g */
    public class RunnableC12171g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12171g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FaceCollectManager.this.m46915L();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$h */
    public class RunnableC12172h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12172h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ExamLiveManager.m47084l().m47092p(null);
            ExamLiveManager.m47084l().m47101y();
            ExamLiveManager.m47084l().m47097u();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$i */
    public class C12173i implements ExamFaceImageCapture.InterfaceC12188c {
        public C12173i() {
        }

        @Override // com.chaoxing.mobile.exam.face.ExamFaceImageCapture.InterfaceC12188c
        /* renamed from: a */
        public void mo46955a(C12189a result) {
            FaceCollectManager.this.m46934f0(result);
        }

        @Override // com.chaoxing.mobile.exam.face.ExamFaceImageCapture.InterfaceC12188c
        /* renamed from: b */
        public void mo46956b() {
            C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "collect_camera_error");
            FaceCollectManager.this.m46952x0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$j */
    public class C12174j implements C12215a.a {
        public C12174j() {
        }

        @Override // com.chaoxing.mobile.exam.upload.C12215a.a
        /* renamed from: a */
        public void mo46957a(Result<List<CollectData>> data) {
            FaceCollectManager.this.m46945q0(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$k */
    public class RunnableC12175k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC12175k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (FaceCollectManager.this.m46938j0() && ExamLiveManager.m47084l().m47089m()) {
                if (ExamLiveManager.m47084l().m47086i()) {
                    FaceCollectManager.this.m46911D0();
                } else {
                    ExamLiveManager.m47084l().m47098v();
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.exam.collect.FaceCollectManager$l */
    public class C12176l implements ExamLiveManager.InterfaceC12198d {
        public C12176l() {
        }

        @Override // com.chaoxing.mobile.exam.live.ExamLiveManager.InterfaceC12198d
        /* renamed from: a */
        public void mo46958a() {
            if (!ExamLiveManager.m47084l().m47089m()) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "live_stop_collect");
                FaceCollectManager.this.m46913F0();
            }
        }

        @Override // com.chaoxing.mobile.exam.live.ExamLiveManager.InterfaceC12198d
        /* renamed from: b */
        public void mo46959b() {
            if (!ExamLiveManager.m47084l().m47089m()) {
                C12178b.m46969d().m46970a(FaceCollectManager.this.f41871g, "live_re_collect");
                FaceCollectManager.this.m46943o0();
            }
        }
    }

    /* renamed from: O */
    public void m46918O() {
        this.f41871g = null;
    }

    /* renamed from: f0 */
    public final void m46934f0(C12189a result) {
        if (result == null) {
            if (this.f41866b == 1) {
                C12215a.m47163f().m47165b(this.f41872h, this.f41874j, this.f41873i);
                return;
            }
            return;
        }
        CollectData collectData = new CollectData();
        collectData.setLocalPath(result.m47039e());
        collectData.setCollectStatusCode(m46936h0(result.m47039e()) ? 100 : 1);
        collectData.setPicCollectTime(result.m47037c());
        collectData.setCompleteTime(result.m47038d());
        collectData.setCaptureType(CollectData.CaptureType.FRONT_CAMERA.ordinal());
        collectData.setCollectStatus(result.m47040f());
        collectData.setUploadStatus(result.m47040f() == 1 ? 0 : 2);
        CollectData collectData2 = new CollectData();
        collectData2.setLocalPath(result.m47035a());
        collectData2.setCollectStatusCode(m46936h0(result.m47035a()) ? 100 : 1);
        collectData2.setCaptureType(CollectData.CaptureType.BACK_CAMERA.ordinal());
        collectData2.setPicCollectTime(result.m47037c());
        collectData2.setCompleteTime(result.m47038d());
        collectData2.setCollectStatus(result.m47036b());
        collectData2.setUploadStatus(result.m47036b() == 1 ? 0 : 2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(collectData);
        arrayList.add(collectData2);
        C12215a.m47163f().m47166c(result.m47041g(), this.f41874j, this.f41872h, this.f41873i, arrayList);
    }

    /* renamed from: Z */
    public static FaceCollectManager m46881Z() {
        if (f41859H == null) {
            synchronized (FaceCollectManager.class) {
                try {
                    if (f41859H == null) {
                        f41859H = new FaceCollectManager();
                    }
                } finally {
                }
            }
        }
        return f41859H;
    }

    /* renamed from: A0 */
    public void m46908A0(long lastTime) {
        if (this.f41890z == 0) {
            this.f41890z = lastTime;
        }
    }

    /* renamed from: B0 */
    public final void m46909B0() {
        this.f41869e.postDelayed(new RunnableC12169e(), 200L);
    }

    /* renamed from: L */
    public final void m46915L() {
        AppCompatActivity appCompatActivity = this.f41870f;
        if (appCompatActivity == null || appCompatActivity.getWindow() == null) {
            return;
        }
        int i11 = this.f41884t;
        if (i11 == 1) {
            this.f41870f.getWindow().addFlags(8192);
        } else if (i11 == 0) {
            m46919P();
        }
    }

    /* renamed from: M */
    public final void m46916M() {
        if (this.f41884t == 1) {
            m46915L();
        } else {
            m46919P();
        }
    }

    /* renamed from: P */
    public final void m46919P() {
        AppCompatActivity appCompatActivity = this.f41870f;
        if (appCompatActivity == null || appCompatActivity.getWindow() == null) {
            return;
        }
        this.f41870f.getWindow().clearFlags(8192);
        View decorView = this.f41870f.getWindow().getDecorView();
        decorView.requestLayout();
        decorView.invalidate();
    }

    /* renamed from: Q */
    public void m46920Q() {
        if (this.f41878n == 1) {
            C12182f.m46979d().m46980c();
            ExamFaceImageCapture.m47019g().m47029p(null);
        }
    }

    /* renamed from: R */
    public void m46921R() {
        if (this.f41876l == 1) {
            ExamFaceImageCapture.m47019g().m47029p(null);
        }
    }

    /* renamed from: S */
    public final String m46922S() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C39258a.m159704f(C8104e.m30969l().m30979m()).getDirectory().getAbsolutePath());
        String str = File.separator;
        sb2.append(str);
        sb2.append("screen_capture_temp");
        String string = sb2.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdirs();
        }
        return string + str + ("screen_capture_" + System.currentTimeMillis() + C19747o.f72588d);
    }

    /* renamed from: T */
    public final void m46923T() {
        int i11 = this.f41877m;
        if (i11 == 1) {
            m46910C0(0);
            if (this.f41875k == 1) {
                C12182f.m46979d().m46983g(this.f41867c, 2147483647L);
                return;
            }
            C12182f c12182fM46979d = C12182f.m46979d();
            long j11 = this.f41867c;
            c12182fM46979d.m46983g(j11, j11);
            return;
        }
        if (this.f41875k == 1) {
            C12182f.m46979d().m46983g(this.f41867c, 2147483647L);
        } else {
            if (i11 == 1) {
                C12182f.m46979d().m46982f(this.f41867c);
                return;
            }
            C12182f c12182fM46979d2 = C12182f.m46979d();
            long j12 = this.f41867c;
            c12182fM46979d2.m46983g(j12, j12);
        }
    }

    /* renamed from: U */
    public final void m46924U() {
        int iNextInt = new Random().nextInt(5) + 1;
        if (this.f41877m == 1) {
            if (this.f41879o == 1) {
                C12182f.m46979d().m46984h(this.f41880p, this.f41881q);
            } else {
                m46949u0(0L);
            }
        } else if (this.f41879o == 1) {
            C12182f.m46979d().m46985i(iNextInt * 60000, this.f41880p, this.f41881q);
        } else {
            m46949u0(iNextInt * 60000);
        }
        m46916M();
    }

    /* renamed from: W */
    public final void m46926W() {
        this.f41869e.postDelayed(new RunnableC12172h(), 200L);
    }

    /* renamed from: a0 */
    public boolean m46929a0() {
        return this.f41864B;
    }

    /* renamed from: b0 */
    public final String m46930b0() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("liveId", this.f41883s.getLiveId());
            jSONObject.put("liveStatus", C12202c.f41999j);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: c0 */
    public int m46931c0() {
        return this.f41884t;
    }

    /* renamed from: d0 */
    public String m46932d0() {
        return this.f41871g;
    }

    /* renamed from: i0 */
    public final boolean m46937i0() {
        AppCompatActivity appCompatActivity = this.f41870f;
        return appCompatActivity == null || appCompatActivity.isFinishing();
    }

    /* renamed from: j0 */
    public final boolean m46938j0() {
        return C0264s.m968a(this.f41870f) && this.f41870f.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED;
    }

    /* renamed from: k0 */
    public final boolean m46939k0() {
        return C0264s.m968a(this.f41870f) && this.f41870f.getLifecycle().getCurrentState() == Lifecycle.State.STARTED;
    }

    /* renamed from: l0 */
    public boolean m46940l0(long currentTimeMillis) {
        if (currentTimeMillis - this.f41890z > 300000) {
            this.f41863A = true;
            this.f41890z = 0L;
        }
        return this.f41863A;
    }

    /* renamed from: m0 */
    public void m46941m0(int requestCode, int resultCode, Intent data) {
        AppCompatActivity appCompatActivity = this.f41870f;
        if (appCompatActivity == null || appCompatActivity.isFinishing() || requestCode != 18504) {
            return;
        }
        if (data != null && resultCode == -1) {
            C11632b.m44894n().m44917z(resultCode, data);
            m46912E0();
            return;
        }
        CollectData collectData = new CollectData();
        collectData.setUploadStatus(2);
        collectData.setCollectStatus(-1);
        collectData.setCollectStatusCode(-1);
        collectData.setPicCollectTime(System.currentTimeMillis());
        collectData.setCaptureType(CollectData.CaptureType.SCREEN_SHOT.ordinal());
        m46933e0(collectData);
    }

    /* renamed from: o0 */
    public final void m46943o0() {
        this.f41869e.postDelayed(new RunnableC12167c(), 100L);
    }

    /* renamed from: q0 */
    public final void m46945q0(Result<List<CollectData>> data) {
        if (data.getStatus() != 1) {
            m46952x0();
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            List<CollectData> data2 = data.getData();
            if (C33960f.m137141q(data2)) {
                HashMap map = new HashMap();
                for (CollectData collectData : data2) {
                    if (collectData.getCaptureType() == CollectData.CaptureType.SCREEN_SHOT.ordinal()) {
                        jSONObject2.put("captureStatus", collectData.getCollectStatusCode());
                        jSONObject2.put("captureObjectId", collectData.getObjectId());
                        map.put("captureStatus", collectData.getCollectStatusCode() + "");
                        map.put("captureObjectId", collectData.getObjectId());
                        if (this.f41866b == 1) {
                            jSONObject2.put("picCollectTime", collectData.getPicCollectTime());
                        }
                    } else if (collectData.getCaptureType() == CollectData.CaptureType.FRONT_CAMERA.ordinal()) {
                        if (this.f41866b == 0) {
                            jSONObject2.put("picCollectTime", collectData.getPicCollectTime());
                        }
                        jSONObject2.put("frontStatus", collectData.getCollectStatusCode());
                        jSONObject2.put("frontObjectId", collectData.getObjectId());
                        map.put("frontObjectId", collectData.getObjectId());
                    } else if (collectData.getCaptureType() == CollectData.CaptureType.BACK_CAMERA.ordinal()) {
                        jSONObject2.put("backStatus", collectData.getCollectStatusCode());
                        jSONObject2.put("backObjectId", collectData.getObjectId());
                        map.put("backObjectId", collectData.getObjectId());
                    }
                    jSONObject2.put("completeTime", System.currentTimeMillis());
                }
                jSONObject2.put("funconfig", C11632b.m44894n().m44906m());
                jSONObject.put("data", jSONObject2);
                jSONObject.put("captureMode", this.f41866b);
                map.put("captureMode", this.f41866b + "");
                if (!map.containsKey("captureStatus")) {
                    map.put("captureStatus", "0");
                }
                if (!map.containsKey("captureObjectId")) {
                    map.put("captureObjectId", "");
                }
                if (!map.containsKey("frontObjectId")) {
                    map.put("frontObjectId", "");
                }
                if (!map.containsKey("backObjectId")) {
                    map.put("backObjectId", "");
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                jSONObject.put("signToken", C32885c.m133699a().m133700b(f41857F, f41858G, Long.toString(jCurrentTimeMillis), map));
                jSONObject.put("cxcid", f41857F.get());
                jSONObject.put("cxtime", Long.toString(jCurrentTimeMillis));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C12178b.m46969d().m46970a(this.f41871g, "post_web_msg_" + jSONObject.toString());
        m46947s0("CLIENT_FACE_COLLECTION", jSONObject.toString());
        C6335d.m22919d().mo22905d("xxxxx_exam_collect_result", jSONObject.toString());
    }

    /* renamed from: r0 */
    public final void m46946r0() {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("captureStatus", -10);
            jSONObject2.put("funconfig", C11632b.m44894n().m44906m());
            jSONObject.put("data", jSONObject2);
            jSONObject.put("captureMode", this.f41866b);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m46947s0("CLIENT_FACE_COLLECTION", jSONObject.toString());
    }

    /* renamed from: t0 */
    public void m46948t0() {
        if (this.f41870f == null) {
            return;
        }
        m46919P();
        this.f41869e.postDelayed(new RunnableC12171g(), 1000L);
    }

    /* renamed from: u0 */
    public final void m46949u0(long delay) {
        if (this.f41867c < 0) {
            m46910C0(0);
        } else {
            C12182f.m46979d().m46983g(delay, this.f41867c);
        }
    }

    /* renamed from: w0 */
    public final void m46951w0() {
        this.f41869e.postDelayed(new RunnableC12175k(), 200L);
    }

    /* renamed from: x0 */
    public final void m46952x0() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recognizeStatus", 1);
            jSONObject.put("funconfig", C11632b.m44894n().m44906m());
            m46947s0("CLIENT_FACE_COLLECTION", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y0 */
    public void m46953y0(boolean openFaceWeb) {
        this.f41863A = openFaceWeb;
    }

    /* renamed from: z0 */
    public void m46954z0(boolean enableCustomInput) {
        this.f41864B = enableCustomInput;
    }

    public FaceCollectManager() {
        C8104e.m30969l().m30971d(this.f41888x);
    }

    /* renamed from: a */
    public static /* synthetic */ void m46882a(FaceCollectManager faceCollectManager, String str, String str2) {
        if (faceCollectManager.m46928Y() != null) {
            faceCollectManager.m46928Y().m93507Ha(str, str2);
        }
    }

    /* renamed from: C0 */
    public void m46910C0(int type) {
        if (!m46937i0() && !ExamLiveManager.m47084l().m47089m()) {
            if (!m46939k0() && !m46938j0()) {
                return;
            }
            if (type == 0) {
                C11632b.m44894n().m44915x(this.f41868d);
            }
            this.f41869e.post(new RunnableC12168d());
        }
    }

    /* renamed from: D0 */
    public final void m46911D0() {
        ExamLiveManager.m47084l().m47092p(new C12176l());
        ExamLiveManager.m47084l().m47093q(m46928Y(), new ExamLiveManager.InterfaceC12199e() { // from class: com.chaoxing.mobile.exam.collect.c
            @Override // com.chaoxing.mobile.exam.live.ExamLiveManager.InterfaceC12199e
            /* renamed from: a */
            public final void mo46974a(String str, String str2) {
                FaceCollectManager.m46882a(this.f41911a, str, str2);
            }
        });
        ExamLiveManager.m47084l().m47099w(this.f41870f, this.f41883s);
        final AppCompatActivity appCompatActivity = this.f41870f;
        appCompatActivity.getLifecycle().addObserver(this.f41887w);
        ExamLiveManager.m47084l().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.exam.collect.FaceCollectManager.9
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner) {
                ExamLiveManager.m47084l().getLifecycle().removeObserver(this);
                appCompatActivity.getLifecycle().removeObserver(FaceCollectManager.this.f41887w);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                C1715c.m2025c(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                C1715c.m2026d(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                C1715c.m2027e(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                C1715c.m2028f(this, lifecycleOwner);
            }
        });
    }

    /* renamed from: E0 */
    public final void m46912E0() {
        C11632b.m44894n().m44902i(this.f41889y);
        C11632b.m44894n().m44897B(this.f41889y);
    }

    /* renamed from: F0 */
    public final void m46913F0() {
        ExamFaceImageCapture.m47019g().m47030q();
        ExamFaceImageCapture.m47019g().m47023j();
        this.f41869e.removeCallbacksAndMessages(null);
    }

    /* renamed from: K */
    public void m46914K(int delay, int randomMin, int randomMax) {
        C12178b.m46969d().m46970a(this.f41871g, "random=" + delay + "_randomMin=" + randomMin + "_randomMax=" + randomMax);
    }

    /* renamed from: N */
    public final boolean m46917N() {
        if (ContextCompat.checkSelfPermission(C8104e.m30969l().m30979m(), "android.permission.CAMERA") == 0) {
            return true;
        }
        return false;
    }

    /* renamed from: V */
    public void m46925V(int type, String webPageId, int screenOrientation, AppCompatActivity activity, String value) {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("enable");
            this.f41865a = iOptInt;
            if (iOptInt == 0) {
                if (C33960f.m137137m(this.f41871g) && Objects.equals(this.f41871g, webPageId)) {
                    m46950v0();
                    return;
                }
                return;
            }
            if (C33960f.m137137m(this.f41871g) && !Objects.equals(this.f41871g, webPageId)) {
                C6518a.m23606k(activity, "检测到您有正在进行监考的考试，请先关闭当前考试").m23623s();
                activity.finish();
                return;
            }
            this.f41870f = activity;
            this.f41882r = screenOrientation;
            f41857F = C32595c.m132529a();
            f41858G = C32599g.m132533a();
            this.f41871g = webPageId;
            this.f41885u = type;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                this.f41872h = jSONObjectOptJSONObject.optString("uploadParams");
                this.f41873i = jSONObjectOptJSONObject.optString("faceUploadParam");
                this.f41874j = jSONObjectOptJSONObject.optString("uploadConfig");
                this.f41867c = jSONObjectOptJSONObject.optLong("internalTime");
                this.f41879o = jSONObjectOptJSONObject.optInt("controlType", 0);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("random");
                if (jSONObjectOptJSONObject2 != null) {
                    this.f41880p = jSONObjectOptJSONObject2.optInt("randomMin", 1);
                    this.f41881q = jSONObjectOptJSONObject2.optInt("randomMax", 2);
                }
                this.f41866b = jSONObjectOptJSONObject.optInt("captureMode", 0);
                this.f41875k = jSONObjectOptJSONObject.optInt("disableLoopMode", 0);
                this.f41876l = jSONObjectOptJSONObject.optInt("playAgainCapture", 0);
                this.f41878n = jSONObjectOptJSONObject.optInt("endCapture");
                this.f41877m = jSONObjectOptJSONObject.optInt("startCapture", 1);
                this.f41884t = jSONObjectOptJSONObject.optInt("addSafeFlag", -1);
                long j11 = this.f41867c;
                if (j11 > 0 && j11 <= 10000) {
                    this.f41867c = 10000L;
                }
                this.f41868d = jSONObjectOptJSONObject.optString("funconfig");
            }
            if (m46917N()) {
                if (m46938j0()) {
                    ExamFaceImageCapture.m47019g().m47028o(activity, screenOrientation);
                }
                m46935g0();
                if (type == 1) {
                    m46924U();
                } else {
                    m46923T();
                }
                C8104e.m30969l().m30971d(this.f41888x);
                return;
            }
            m46952x0();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X */
    public final void m46927X() {
        ExamLiveManager.m47084l().m47101y();
        ExamLiveManager.m47084l().m47097u();
        ExamLiveManager.m47084l().m47092p(null);
    }

    /* renamed from: Y */
    public final WebAppViewerFragment m46928Y() {
        return C23365x.m93659c().m93662d(this.f41871g);
    }

    @Subscribe
    public void controlExamLive(C35312a event) {
        if (m46937i0()) {
            return;
        }
        ExamLiveManager.m47084l().m47094r(this.f41870f, event.m140656a());
    }

    /* renamed from: e0 */
    public final void m46933e0(CollectData collectData) {
        C12178b.m46969d().m46970a(this.f41871g, "collect_camera_start");
        String strM47179a = C12218d.m47179a(collectData);
        C12215a.m47163f().m47164a(strM47179a, collectData);
        ExamFaceImageCapture.m47019g().m47029p(strM47179a);
    }

    /* renamed from: g0 */
    public final void m46935g0() {
        ExamFaceImageCapture.m47019g().m47027n(new C12173i());
        C12215a.m47163f().m47169g(new C12174j());
        final AppCompatActivity appCompatActivity = this.f41870f;
        if (appCompatActivity != null) {
            appCompatActivity.getLifecycle().addObserver(this.f41886v);
            ExamFaceImageCapture.m47019g().getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.exam.collect.FaceCollectManager.4
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                    C1715c.m2023a(this, lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public void onDestroy(@NonNull LifecycleOwner owner) {
                    ExamFaceImageCapture.m47019g().getLifecycle().removeObserver(this);
                    appCompatActivity.getLifecycle().removeObserver(FaceCollectManager.this.f41886v);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                    C1715c.m2025c(this, lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                    C1715c.m2026d(this, lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                    C1715c.m2027e(this, lifecycleOwner);
                }

                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                    C1715c.m2028f(this, lifecycleOwner);
                }
            });
        }
    }

    /* renamed from: h0 */
    public final boolean m46936h0(String facePath) {
        if (!C33960f.m137127c(facePath) && new File(facePath).exists()) {
            return false;
        }
        return true;
    }

    /* renamed from: n0 */
    public void m46942n0() {
        m46950v0();
        C11632b.m44894n().m44905l();
    }

    @Subscribe
    public void openCollect(C37746a event) {
        if (event.m155278a() != null) {
            if (event.m155278a().getEnable() == 1) {
                if (event.m155278a().getAddSafeFlag() == 0) {
                    m46919P();
                }
                C12178b.m46969d().m46970a(this.f41871g, "cmd_capture");
                m46910C0(1);
                C11632b.m44894n().m44915x(event.m155278a().getFunconfig());
                return;
            }
            m46950v0();
            C12178b.m46969d().m46970a(this.f41871g, "cmd_capture_release");
        }
    }

    @Subscribe
    public void openExamLive(C35313b event) {
        if (m46937i0()) {
            return;
        }
        if (!m46939k0() && !m46938j0()) {
            C12178b.m46969d().m46970a(this.f41871g, "cmd_live_error_msg_" + m46930b0());
            m46947s0("CLIENT_EXAM_LIVE_CONTROL", m46930b0());
            return;
        }
        this.f41869e.postDelayed(new RunnableC12166b(event), 100L);
    }

    /* renamed from: p0 */
    public final void m46944p0() {
        if (ExamLiveManager.m47084l().m47089m()) {
            ExamLiveManager.C12195a c12195a = ExamLiveManager.f41967n;
            if (c12195a.m47106d() && c12195a.m47107e()) {
                m46927X();
            } else {
                ExamLiveManager.m47084l().m47096t();
            }
        }
    }

    /* renamed from: s0 */
    public final void m46947s0(String name, String value) {
        if (m46928Y() != null) {
            m46928Y().m93507Ha(name, value);
        }
    }

    /* renamed from: v0 */
    public final void m46950v0() {
        m46913F0();
        AppCompatActivity appCompatActivity = this.f41870f;
        if (appCompatActivity != null && appCompatActivity != null) {
            appCompatActivity.getLifecycle().removeObserver(this.f41887w);
        }
        C8104e.m30969l().m30988v(this.f41888x);
        ExamFaceImageCapture.m47019g().m47026m();
        C12182f.m46979d().m46980c();
        EventBus.getDefault().unregister(this);
        C12222b.m47199a();
        m46919P();
        this.f41870f = null;
        this.f41868d = null;
        this.f41883s = null;
        m46926W();
        C12215a.m47163f().m47167d();
        C12178b.m46969d().m46970a(this.f41871g, "onDestroy");
        C12178b.m46969d().m46972c();
        this.f41864B = false;
        f41857F = null;
        f41858G = null;
        C11632b.m44894n().m44914w(this.f41889y);
    }
}
