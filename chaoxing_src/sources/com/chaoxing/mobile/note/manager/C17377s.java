package com.chaoxing.mobile.note.manager;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.fanzhou.p295ui.InterfaceC26090f;
import com.fanzhou.util.C26119y;
import p664iw.C34976l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17377s {

    /* renamed from: a */
    public C34976l f62309a;

    /* renamed from: b */
    public View f62310b;

    /* renamed from: c */
    public View f62311c;

    /* renamed from: d */
    public boolean f62312d;

    /* renamed from: e */
    public Handler f62313e = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.s$a */
    public class a implements InterfaceC26090f {
        public a() {
        }

        @Override // com.fanzhou.p295ui.InterfaceC26090f
        /* renamed from: a */
        public void mo67644a(View view) {
            C17377s.this.m67641d();
        }

        @Override // com.fanzhou.p295ui.InterfaceC26090f
        /* renamed from: b */
        public void mo67645b() {
            C17377s.this.m67639b();
        }
    }

    /* renamed from: b */
    public void m67639b() {
        this.f62312d = false;
        this.f62313e.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.note.manager.r
            @Override // java.lang.Runnable
            public final void run() {
                C17377s.m67638a(this.f62308a);
            }
        }, C23470c.f86893b);
    }

    /* renamed from: a */
    public static /* synthetic */ void m67638a(C17377s c17377s) {
        if (C26119y.m106919e0(c17377s.f62310b.getContext())) {
            return;
        }
        c17377s.f62311c.getLayoutParams().height = -2;
    }

    /* renamed from: c */
    public boolean m67640c() {
        if (!this.f62312d) {
            return true;
        }
        this.f62309a.m138907z();
        return false;
    }

    /* renamed from: d */
    public void m67641d() {
        this.f62311c.getLayoutParams().height = this.f62311c.getHeight();
        this.f62312d = true;
    }

    /* renamed from: e */
    public void m67642e(@NonNull View srollView, @NonNull WebView webView) {
        this.f62310b = srollView;
        this.f62311c = (View) webView.getParent();
    }

    /* renamed from: f */
    public void m67643f(C34976l webChromeClient) {
        this.f62309a = webChromeClient;
        if (webChromeClient != null) {
            webChromeClient.m138873g(new a());
        }
    }
}
