package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HeaderMyDownload extends RelativeLayout {

    /* renamed from: a */
    public Context f78687a;

    /* renamed from: b */
    public View f78688b;

    public HeaderMyDownload(Context context) {
        this(context, null);
    }

    public HeaderMyDownload(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public final void m84470a() {
        this.f78688b = LayoutInflater.from(this.f78687a).inflate(C8207R.layout.header_my_download, (ViewGroup) null);
        addView(this.f78688b, new RelativeLayout.LayoutParams(-1, -2));
    }

    public HeaderMyDownload(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f78687a = context;
        m84470a();
    }
}
