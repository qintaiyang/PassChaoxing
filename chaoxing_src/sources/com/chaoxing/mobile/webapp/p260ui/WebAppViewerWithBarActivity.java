package com.chaoxing.mobile.webapp.p260ui;

import android.os.Bundle;
import android.text.TextUtils;
import com.chaoxing.core.DefaultFragmentActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.WebViewerParams;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebAppViewerWithBarActivity extends DefaultFragmentActivity {

    /* renamed from: a */
    public WebViewerParams f86084a;

    /* renamed from: b */
    public WebAppViewerWithBarFragment f86085b;

    /* renamed from: Q4 */
    public WebAppViewerWithBarFragment m93587Q4() {
        return WebAppViewerWithBarFragment.m93588nb(this.f86084a);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebAppViewerWithBarFragment webAppViewerWithBarFragment = this.f86085b;
        if (webAppViewerWithBarFragment == null || !webAppViewerWithBarFragment.hasPrevious()) {
            super.onBackPressed();
        } else {
            this.f86085b.onBackPressed();
        }
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_web_app_viewwe);
        WebViewerParams webViewerParams = (WebViewerParams) getIntent().getParcelableExtra("webViewerParams");
        this.f86084a = webViewerParams;
        if (webViewerParams == null) {
            String stringExtra = getIntent().getStringExtra("url");
            if (!TextUtils.isEmpty(stringExtra)) {
                String stringExtra2 = getIntent().getStringExtra("title");
                WebViewerParams webViewerParams2 = new WebViewerParams();
                this.f86084a = webViewerParams2;
                webViewerParams2.setUrl(stringExtra);
                this.f86084a.setTitle(stringExtra2);
            }
        }
        if (this.f86084a != null) {
            this.f86085b = m93587Q4();
            getSupportFragmentManager().beginTransaction().replace(C8207R.id.flContainer, this.f86085b).commit();
        }
    }
}
