package p928rp;

import android.view.View;
import android.widget.LinearLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.toolbar.WebToolbar;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: rp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39592b {

    /* renamed from: a */
    public WebToolbar f143678a;

    /* renamed from: b */
    public WebViewerParams f143679b;

    /* renamed from: b */
    public void m160613b(int up2) {
        if (up2 == -1) {
            this.f143678a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        } else if (up2 == 0) {
            this.f143678a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            this.f143678a.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(C8104e.m30969l().m30979m(), 8.0f));
        } else {
            this.f143678a.getTitleView().setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_up, 0);
            this.f143678a.getTitleView().setCompoundDrawablePadding((int) C6514d.m23592a(C8104e.m30969l().m30979m(), 8.0f));
        }
    }

    /* renamed from: e */
    public void m160616e(boolean isShow) {
        if (isShow) {
            this.f143678a.setVisibility(0);
            this.f143679b.setUseClientTool(1);
            return;
        }
        this.f143678a.setVisibility(8);
        if (C16970h.m65784f() == 0) {
            this.f143678a.setBackgroundResource(C8207R.color.titleBackground);
        } else {
            this.f143678a.setBackgroundResource(C8207R.color.titleBackground_n);
        }
        this.f143679b.setUseClientTool(0);
    }

    /* renamed from: c */
    public void m160614c(View view, LinearLayout.LayoutParams lp2) {
        this.f143678a.m93645i(view, lp2);
    }

    /* renamed from: d */
    public void m160615d(int status) {
        WebViewerParams webViewerParams = this.f143679b;
        if (webViewerParams != null) {
            webViewerParams.setUseClientTool(status);
        }
        m160616e(status == 1);
    }

    /* renamed from: f */
    public void m160617f(boolean isShow) {
        this.f143678a.getTitleView().setVisibility(isShow ? 0 : 8);
        this.f143679b.setUseClientTool(1);
    }

    public C39592b(WebToolbar webToolbar, WebViewerParams webViewerParams) {
        this.f143678a = webToolbar;
        this.f143679b = webViewerParams;
    }

    /* renamed from: a */
    public void m160612a(String title) {
        if (C33960f.m137137m(title)) {
            this.f143678a.setTitle(title);
        }
    }
}
