package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeOutsidersReadHeader extends RelativeLayout {

    /* renamed from: a */
    public TextView f72199a;

    /* renamed from: b */
    public View f72200b;

    public NoticeOutsidersReadHeader(Context context) {
        super(context);
        m77551b();
    }

    /* renamed from: a */
    public void m77550a() {
        this.f72200b.setVisibility(8);
    }

    /* renamed from: c */
    public void m77552c() {
        this.f72200b.setVisibility(0);
    }

    public void setReaderCount(String count) {
        this.f72199a.setText(count);
    }

    public NoticeOutsidersReadHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m77551b();
    }

    /* renamed from: b */
    public final void m77551b() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.notice_outsiders_read_label, (ViewGroup) null);
        this.f72200b = viewInflate;
        this.f72199a = (TextView) viewInflate.findViewById(C8207R.id.tv_reader_count);
        addView(this.f72200b);
    }

    public NoticeOutsidersReadHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77551b();
    }
}
