package com.chaoxing.mobile.player.course.danmu;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.SpannableStringBuilder;
import android.view.animation.ScaleAnimation;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.live.DanmakuModel;
import com.chaoxing.mobile.live.voicelive.DanmakuTagModel;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.player.course.model.CourseVideo;
import com.chaoxing.mobile.player.danmu.view.DialogC20651a;
import com.chaoxing.mobile.player.danmu.view.VideoReportView;
import com.chaoxing.videoplayer.danmu.C24974a;
import com.chaoxing.videoplayer.danmu.C24975b;
import com.chaoxing.videoplayer.danmu.DanmuSetting;
import com.fanzhou.C25727R;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import j70.InterfaceC35084a;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import k70.C35284c;
import l70.AbstractC37394d;
import l70.InterfaceC37403m;
import master.flame.danmaku.controller.InterfaceC37709f;
import master.flame.danmaku.danmaku.loader.IllegalDataException;
import o70.InterfaceC38111b;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DanmuHelper implements LifecycleOwner {

    /* renamed from: m */
    public static volatile DanmuHelper f75565m;

    /* renamed from: a */
    public final C20552c f75566a;

    /* renamed from: b */
    public LifecycleRegistry f75567b;

    /* renamed from: c */
    public C20553d f75568c;

    /* renamed from: d */
    public DialogC20651a f75569d;

    /* renamed from: f */
    public C24975b f75571f;

    /* renamed from: h */
    public boolean f75573h;

    /* renamed from: i */
    public CourseVideo f75574i;

    /* renamed from: j */
    public VideoReportView f75575j;

    /* renamed from: k */
    public ScaleAnimation f75576k;

    /* renamed from: l */
    public InterfaceC20549h f75577l;

    /* renamed from: e */
    public Handler f75570e = new Handler();

    /* renamed from: g */
    public boolean f75572g = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$a */
    public class C20542a implements DialogC20651a.j {

        /* renamed from: a */
        public final /* synthetic */ String f75578a;

        /* renamed from: b */
        public final /* synthetic */ Context f75579b;

        public C20542a(final String val$personId, final Context val$context) {
            this.f75578a = val$personId;
            this.f75579b = val$context;
        }

        @Override // com.chaoxing.mobile.player.danmu.view.DialogC20651a.j
        /* renamed from: b */
        public void mo81356b() {
            Context context = this.f75579b;
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }

        @Override // com.chaoxing.mobile.player.danmu.view.DialogC20651a.j
        /* renamed from: a */
        public void mo81355a(String message, boolean isBigSmile) {
            long jMo81133b;
            if (!C33960f.m137127c(message)) {
                if (DanmuHelper.this.f75577l != null) {
                    jMo81133b = DanmuHelper.this.f75577l.mo81133b();
                } else {
                    jMo81133b = 0;
                }
                DanmuHelper.this.m81346q(jMo81133b, message, this.f75578a);
                if (DanmuHelper.this.f75577l != null) {
                    DanmuHelper.this.f75577l.mo81134c();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$b */
    public class C20543b implements C16753a.c {

        /* renamed from: a */
        public final /* synthetic */ CharSequence f75581a;

        /* renamed from: b */
        public final /* synthetic */ long f75582b;

        /* renamed from: c */
        public final /* synthetic */ String f75583c;

        public C20543b(final CharSequence val$content, final long val$time, final String val$personId) {
            this.f75581a = val$content;
            this.f75582b = val$time;
            this.f75583c = val$personId;
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            DanmuHelper.this.f75572g = true;
            DanmuHelper.this.m81348s(this.f75581a, this.f75582b, this.f75583c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$c */
    public class C20544c implements Observer<C32518b<SimpleData>> {
        public C20544c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<SimpleData> simpleDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$d */
    public class C20545d implements InterfaceC37709f.a {

        /* renamed from: a */
        public boolean f75586a = false;

        /* renamed from: b */
        public final /* synthetic */ Context f75587b;

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: b */
        public boolean mo63945b(InterfaceC37403m danmakus) {
            this.f75586a = true;
            return DanmuHelper.this.m81341k(this.f75587b, danmakus);
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: c */
        public boolean mo63946c(InterfaceC37403m danmakus) {
            return false;
        }

        public C20545d(final Context val$context) {
            this.f75587b = val$context;
        }

        @Override // master.flame.danmaku.controller.InterfaceC37709f.a
        /* renamed from: a */
        public boolean mo63944a(InterfaceC37709f view) {
            if (this.f75586a) {
                if (DanmuHelper.this.f75575j != null) {
                    DanmuHelper.this.f75575j.setVisibility(8);
                }
                this.f75586a = false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$e */
    public class C20546e implements VideoReportView.InterfaceC20644c {

        /* renamed from: a */
        public final /* synthetic */ AbstractC37394d f75589a;

        public C20546e(final AbstractC37394d val$danmaku) {
            this.f75589a = val$danmaku;
        }

        @Override // com.chaoxing.mobile.player.danmu.view.VideoReportView.InterfaceC20644c
        /* renamed from: a */
        public void mo81358a() {
            if (DanmuHelper.this.f75577l != null) {
                DanmuHelper.this.f75577l.mo81138g(this.f75589a);
            }
            DanmuHelper.this.f75575j.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$f */
    public class C20547f implements InterfaceC40499d<InterfaceC38111b<?>> {
        public C20547f() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(InterfaceC38111b<?> iDataSource) {
            DanmuHelper.this.f75566a.m156863e(iDataSource);
            if (DanmuHelper.this.f75577l == null || !DanmuHelper.this.f75573h) {
                return;
            }
            long jMo81133b = DanmuHelper.this.f75577l.mo81133b();
            C6335d.m22919d().mo22905d("xxxxxx", "sendDamu:" + jMo81133b);
            if (DanmuHelper.this.f75577l.mo81137f()) {
                if (DanmuHelper.this.f75571f.m102409g().mo155015k()) {
                    DanmuHelper.this.f75566a.mo64728f();
                    DanmuHelper.this.f75571f.m102417o(jMo81133b);
                }
                C6335d.m22919d().mo22905d("xxxxxx", "showDamu:" + jMo81133b);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$g */
    public class C20548g implements InterfaceC40498c<InterfaceC38111b<?>> {

        /* renamed from: a */
        public final /* synthetic */ List f75592a;

        public C20548g(final List val$danmuData) {
            this.f75592a = val$danmuData;
        }

        /* renamed from: a */
        public InterfaceC38111b<?> m81360a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (DanmuData danmuData : this.f75592a) {
                DanmakuModel danmakuModel = new DanmakuModel();
                danmakuModel.setTime(danmuData.getTimeline() * 1000);
                danmakuModel.setMessage(danmuData.getContent());
                danmakuModel.setMessageId(danmuData.getId());
                danmakuModel.setSendUid(danmuData.getCreateUserId());
                arrayList.add(danmakuModel);
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(C0133a.m642g(arrayList).getBytes()));
            InterfaceC35084a interfaceC35084aM140435a = C35284c.m140435a(C35284c.f133267b);
            try {
                interfaceC35084aM140435a.mo139149a(bufferedInputStream);
                InterfaceC38111b<?> dataSource = interfaceC35084aM140435a.getDataSource();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return dataSource;
            } catch (IllegalDataException e11) {
                RuntimeException runtimeException = new RuntimeException(e11);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw runtimeException;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ InterfaceC38111b<?> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC38111b<?> interfaceC38111bM81360a = m81360a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return interfaceC38111bM81360a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.danmu.DanmuHelper$h */
    public interface InterfaceC20549h {
        /* renamed from: a */
        void mo81132a(boolean switchState);

        /* renamed from: b */
        long mo81133b();

        /* renamed from: c */
        void mo81134c();

        /* renamed from: d */
        void mo81135d();

        /* renamed from: e */
        void mo81136e(VideoReportView reportView);

        /* renamed from: f */
        boolean mo81137f();

        /* renamed from: g */
        void mo81138g(AbstractC37394d reportView);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return null;
    }

    /* renamed from: s */
    public synchronized void m81348s(CharSequence content, long time, String personId) {
        if (this.f75574i != null) {
            m81338h(content, time, personId);
            this.f75568c.m81379d(this.f75574i.getCourseId(), this.f75574i.getClazzId(), this.f75574i.getMid(), content.toString(), (time / 1000) + "").observeForever(new C20544c());
        }
    }

    /* renamed from: l */
    public static DanmuHelper m81337l(Context context) {
        if (f75565m == null) {
            f75565m = new DanmuHelper(context.getApplicationContext());
        }
        return f75565m;
    }

    /* renamed from: h */
    public final void m81338h(CharSequence content, long time, String personId) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(content);
        AbstractC37394d abstractC37394dM102407c = this.f75571f.m102407c(spannableStringBuilder, -1L);
        DanmakuTagModel danmakuTagModel = new DanmakuTagModel();
        danmakuTagModel.setMessage(spannableStringBuilder);
        danmakuTagModel.setSendUid(personId);
        abstractC37394dM102407c.m153623E(1, danmakuTagModel);
        abstractC37394dM102407c.m153625G(time);
        this.f75571f.m102406b(abstractC37394dM102407c);
    }

    /* renamed from: j */
    public void m81340j() {
        DialogC20651a dialogC20651a = this.f75569d;
        if (dialogC20651a == null || !dialogC20651a.isShowing()) {
            return;
        }
        this.f75569d.dismiss();
        InterfaceC20549h interfaceC20549h = this.f75577l;
        if (interfaceC20549h != null) {
            interfaceC20549h.mo81134c();
        }
    }

    /* renamed from: m */
    public void m81342m(Context context, C24975b danmuManager, C24974a.a listener) {
        this.f75571f = danmuManager;
        DanmuSetting danmuSetting = new DanmuSetting();
        danmuSetting.m102387f(this.f75566a);
        danmuSetting.m102386e(4);
        danmuSetting.m102388g(-1);
        danmuSetting.m102389h(listener);
        this.f75571f.m102412j(context, danmuSetting);
        this.f75571f.m102418p(new C20545d(context));
    }

    /* renamed from: n */
    public boolean m81343n() {
        return this.f75573h;
    }

    /* renamed from: o */
    public void m81344o(List<DanmuData> danmuData) {
        if (danmuData == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new C20548g(danmuData)).mo31205b(new C20547f());
    }

    /* renamed from: p */
    public void m81345p() {
        this.f75567b.markState(Lifecycle.State.DESTROYED);
        C24975b c24975b = this.f75571f;
        if (c24975b != null) {
            c24975b.m102415m();
            this.f75571f = null;
        }
        C20552c c20552c = this.f75566a;
        if (c20552c != null) {
            c20552c.m156864g();
        }
        this.f75569d = null;
    }

    /* renamed from: q */
    public void m81346q(long time, String message, String personId) {
        if (time < 0) {
            time = 0;
        }
        m81347r(message, time, personId);
    }

    /* renamed from: r */
    public void m81347r(CharSequence content, long time, String personId) {
        if (this.f75572g) {
            m81348s(content, time, personId);
        } else {
            m81339i(content, time, personId);
        }
    }

    /* renamed from: t */
    public void m81349t(CourseVideo courseVideo) {
        this.f75574i = courseVideo;
    }

    /* renamed from: u */
    public void m81350u(boolean danmuOpen) {
        this.f75573h = danmuOpen;
    }

    /* renamed from: w */
    public void m81352w(InterfaceC20549h danmuCallBack) {
        this.f75577l = danmuCallBack;
    }

    /* renamed from: x */
    public void m81353x(long time) {
        this.f75571f.m102420r();
        this.f75571f.m102417o(time);
    }

    /* renamed from: y */
    public void m81354y(Context context, String personId) {
        if (this.f75569d == null) {
            DialogC20651a dialogC20651a = new DialogC20651a(context, C25727R.style.myNoteDialogEp);
            this.f75569d = dialogC20651a;
            dialogC20651a.m81708q(new C20542a(personId, context));
        }
        this.f75569d.show();
        InterfaceC20549h interfaceC20549h = this.f75577l;
        if (interfaceC20549h != null) {
            interfaceC20549h.mo81135d();
        }
    }

    public DanmuHelper(Context context) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f75567b = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f75568c = new C20553d();
        this.f75566a = new C20552c(context);
    }

    /* renamed from: i */
    public final void m81339i(CharSequence content, long time, String personId) {
        C16753a.m64942c(C8104e.m30969l().m30979m(), new C20543b(content, time, personId));
    }

    /* renamed from: k */
    public final boolean m81341k(Context context, InterfaceC37403m danmakus) {
        String cpi;
        AbstractC37394d abstractC37394dLast = danmakus.last();
        if (abstractC37394dLast != null) {
            Object objM153638j = abstractC37394dLast.m153638j(1);
            if (objM153638j instanceof DanmakuTagModel) {
                DanmakuTagModel danmakuTagModel = (DanmakuTagModel) objM153638j;
                CourseVideo courseVideo = this.f75574i;
                if (courseVideo != null) {
                    cpi = courseVideo.getCpi();
                } else {
                    cpi = "";
                }
                if (C26117w.m106852d(cpi, String.valueOf(danmakuTagModel.getSendUid()))) {
                    return false;
                }
                if (this.f75575j == null) {
                    this.f75575j = new VideoReportView(context);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(14);
                    layoutParams.setMargins(0, (int) (((int) abstractC37394dLast.mo153641m()) + C6514d.m23592a(context, 50.0f)), 0, 0);
                    this.f75575j.setLayoutParams(layoutParams);
                    this.f75575j.setOnReportListener(new C20546e(abstractC37394dLast));
                    ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.5f);
                    this.f75576k = scaleAnimation;
                    scaleAnimation.setDuration(500L);
                    this.f75575j.setAnimation(this.f75576k);
                }
                this.f75575j.setContent(abstractC37394dLast.f137998c.toString());
                this.f75575j.setVisibility(0);
                this.f75575j.startAnimation(this.f75576k);
                InterfaceC20549h interfaceC20549h = this.f75577l;
                if (interfaceC20549h != null) {
                    interfaceC20549h.mo81136e(this.f75575j);
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public void m81351v(boolean switchState) {
        m81350u(switchState);
        if (switchState) {
            DialogC20651a dialogC20651a = this.f75569d;
            if (dialogC20651a != null && !dialogC20651a.isShowing()) {
                this.f75571f.m102420r();
                return;
            }
            return;
        }
        DialogC20651a dialogC20651a2 = this.f75569d;
        if (dialogC20651a2 != null && dialogC20651a2.isShowing()) {
            this.f75569d.dismiss();
        }
        this.f75571f.m102411i();
    }
}
