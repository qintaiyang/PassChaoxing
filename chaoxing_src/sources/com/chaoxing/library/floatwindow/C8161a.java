package com.chaoxing.library.floatwindow;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.app.C8108i;
import com.chaoxing.library.helper.C8162a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.library.floatwindow.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8161a {

    /* renamed from: a */
    public WindowManager f26536a;

    /* renamed from: b */
    public View f26537b;

    /* renamed from: c */
    public int f26538c;

    /* renamed from: e */
    public int f26540e;

    /* renamed from: f */
    public c f26541f;

    /* renamed from: g */
    public C8162a.d f26542g = new a();

    /* renamed from: h */
    public Runnable f26543h = new b();

    /* renamed from: d */
    public Handler f26539d = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.floatwindow.a$a */
    public class a implements C8162a.d {
        public a() {
        }

        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean isVisible, int diffHeight) {
            C8161a.this.m31293e(activity, isVisible, diffHeight);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.library.floatwindow.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8161a.this.m31295g();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.library.floatwindow.a$c */
    public interface c {
        /* renamed from: a */
        void m31299a(Activity activity, C8161a helper, boolean isVisible, int diffHeight);

        /* renamed from: b */
        void m31300b(Activity activity, C8161a helper, boolean isVisible, int diffHeight);
    }

    /* renamed from: c */
    public void m31291c() {
        this.f26540e = 0;
    }

    /* renamed from: d */
    public final void m31292d(long delayMillis) {
        this.f26539d.removeCallbacks(this.f26543h);
        this.f26539d.postDelayed(this.f26543h, delayMillis);
    }

    /* renamed from: e */
    public final void m31293e(Activity activity, boolean isVisible, int diffHeight) {
        if (!isVisible) {
            m31292d(200L);
            return;
        }
        c cVar = this.f26541f;
        if (cVar != null) {
            cVar.m31300b(activity, this, isVisible, diffHeight);
        }
        int[] iArr = new int[2];
        this.f26537b.getLocationOnScreen(iArr);
        int height = iArr[1] + this.f26537b.getHeight();
        int height2 = C6515e.m23596a(activity).getHeight() - diffHeight;
        if (height > height2) {
            int i11 = (height - height2) + this.f26538c;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.f26537b.getLayoutParams();
            layoutParams.y = iArr[1] - i11;
            this.f26536a.updateViewLayout(this.f26537b, layoutParams);
            this.f26540e = i11;
        }
        c cVar2 = this.f26541f;
        if (cVar2 != null) {
            cVar2.m31299a(activity, this, isVisible, diffHeight);
        }
    }

    /* renamed from: g */
    public final void m31295g() {
        if (this.f26540e > 0) {
            int[] iArr = new int[2];
            this.f26537b.getLocationOnScreen(iArr);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.f26537b.getLayoutParams();
            layoutParams.y = (iArr[1] + this.f26540e) - C6515e.m23599d(this.f26537b.getContext());
            this.f26536a.updateViewLayout(this.f26537b, layoutParams);
            this.f26540e = 0;
        }
    }

    /* renamed from: h */
    public void m31296h(int px2) {
        this.f26538c = px2;
    }

    /* renamed from: i */
    public void m31297i(c listener) {
        this.f26541f = listener;
    }

    /* renamed from: j */
    public void m31298j() {
        this.f26539d.removeCallbacksAndMessages(null);
        C8108i.m31053c().m31059h(this.f26542g);
    }

    public C8161a(WindowManager windowManager, View floatView) {
        this.f26536a = windowManager;
        this.f26537b = floatView;
        this.f26538c = (int) C6514d.m23592a(floatView.getContext(), 20.0f);
    }

    /* renamed from: f */
    public void m31294f() {
        C8108i.m31053c().m31054b(this.f26542g);
    }
}
