package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SearchChatPersonMessageHeader extends RelativeLayout {

    /* renamed from: a */
    public View f72221a;

    /* renamed from: b */
    public TextView f72222b;

    /* renamed from: c */
    public View f72223c;

    /* renamed from: d */
    public ImageView f72224d;

    public SearchChatPersonMessageHeader(Context context) {
        this(context, null);
    }

    public SearchChatPersonMessageHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m77567a() {
        this.f72223c.setVisibility(8);
    }

    /* renamed from: c */
    public boolean m77569c() {
        View view = this.f72223c;
        return view != null && view.getVisibility() == 0;
    }

    /* renamed from: d */
    public void m77570d() {
        this.f72223c.setVisibility(0);
    }

    public void setDate(String label) {
        this.f72222b.setText(label);
    }

    public void setOnCloseClick(View.OnClickListener listener) {
        this.f72224d.setOnClickListener(listener);
    }

    public SearchChatPersonMessageHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77568b();
    }

    /* renamed from: b */
    public final void m77568b() {
        this.f72221a = View.inflate(getContext(), C8207R.layout.item_chat_search_person, this);
        View viewFindViewById = findViewById(C8207R.id.root);
        this.f72223c = viewFindViewById;
        viewFindViewById.setClickable(false);
        this.f72222b = (TextView) findViewById(C8207R.id.tvDate);
        this.f72224d = (ImageView) findViewById(C8207R.id.ivClose);
    }
}
