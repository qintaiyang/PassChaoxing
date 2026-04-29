package com.chaoxing.mobile.settings;

import android.os.Bundle;
import android.widget.ImageView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;
import p010a9.C0112b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ShowAppQRCodeActivity extends BaseActivity {

    /* renamed from: a */
    public ImageView f81084a;

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_show_app_qrcode);
        C8121c.m31110c(this).m31129n(false);
        getIntent().getStringExtra("appDownloadUrl");
        this.f81084a = (ImageView) findViewById(C8207R.id.ivQRCode);
        if (C0112b.m561b()) {
            this.f81084a.setImageResource(C25727R.drawable.qrcode_app_chaoxing_com_t);
        } else {
            this.f81084a.setImageResource(C25727R.drawable.qrcode_app_chaoxing_com);
        }
    }
}
