package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
class RkNoOffLineDownloadLayout extends RelativeLayout {

    /* renamed from: a */
    public TextView f79996a;

    public RkNoOffLineDownloadLayout(Context context) {
        super(context);
        m85815a();
    }

    /* renamed from: b */
    public void m85816b(int resId) {
        this.f79996a.setText(resId);
    }

    /* renamed from: c */
    public void m85817c(CharSequence content) {
        this.f79996a.setText(content);
    }

    public RkNoOffLineDownloadLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m85815a();
    }

    /* renamed from: a */
    public final void m85815a() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_rk_no_offline_download, this);
        this.f79996a = (TextView) findViewById(C8207R.id.tip);
    }

    public RkNoOffLineDownloadLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85815a();
    }
}
