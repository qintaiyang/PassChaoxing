package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeFloatingWindowView extends LinearLayout {

    /* renamed from: a */
    public View f72182a;

    /* renamed from: b */
    public TextView f72183b;

    /* renamed from: c */
    public TextView f72184c;

    /* renamed from: d */
    public ImageView f72185d;

    /* renamed from: e */
    public RoundedImageView f72186e;

    /* renamed from: f */
    public View.OnClickListener f72187f;

    /* renamed from: g */
    public int f72188g;

    /* renamed from: h */
    public int f72189h;

    /* renamed from: i */
    public int f72190i;

    /* renamed from: j */
    public int f72191j;

    /* renamed from: a */
    public void m77536a() {
        this.f72182a.setVisibility(8);
    }

    /* renamed from: c */
    public void m77538c(String wt2, String wst) {
        this.f72183b.setText(wt2);
        this.f72184c.setText(wst);
    }

    /* renamed from: d */
    public void m77539d() {
        this.f72182a.setVisibility(0);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f72187f = l11;
    }

    public NoticeFloatingWindowView(Context context) {
        super(context);
        m77537b(context);
    }

    /* renamed from: b */
    public final void m77537b(Context context) {
        this.f72182a = LayoutInflater.from(context).inflate(C8207R.layout.header_notice_toast, this);
        this.f72183b = (TextView) findViewById(C8207R.id.header_toast_name);
        this.f72184c = (TextView) findViewById(C8207R.id.header_toast_content);
        this.f72185d = (ImageView) findViewById(C8207R.id.header_toast_bigimg);
        this.f72186e = (RoundedImageView) findViewById(C8207R.id.header_toast_smallimg);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        View.OnClickListener onClickListener;
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.f72190i = (int) event.getX();
                    this.f72191j = (int) event.getY();
                }
            } else {
                int i11 = this.f72191j;
                int i12 = this.f72189h;
                if (i11 - i12 > 0 && Math.abs(i11 - i12) > 25) {
                    C19726b.m77693f(getContext()).m77696g();
                } else {
                    int i13 = this.f72191j;
                    int i14 = this.f72189h;
                    if (i13 - i14 < 0 && Math.abs(i13 - i14) > 25) {
                        C19726b.m77693f(getContext()).m77696g();
                    }
                }
                if (this.f72190i - this.f72188g < 5 && this.f72191j - this.f72189h < 5 && (onClickListener = this.f72187f) != null) {
                    onClickListener.onClick(this);
                }
            }
        } else {
            this.f72188g = (int) event.getX();
            this.f72189h = (int) event.getY();
        }
        return true;
    }

    public void setIcon(String logo) {
        C26119y.m106942q(getContext(), logo, this.f72186e, C8207R.drawable.ic_launcher);
    }
}
