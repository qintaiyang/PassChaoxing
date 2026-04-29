package com.chaoxing.mobile.notify.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeSyncHeader extends RelativeLayout {

    /* renamed from: a */
    public View f72212a;

    /* renamed from: b */
    public ImageView f72213b;

    /* renamed from: c */
    public TextView f72214c;

    /* renamed from: d */
    public AnimationDrawable f72215d;

    public NoticeSyncHeader(Context context) {
        this(context, null);
    }

    public void setStatus(int status) {
        if (status == 0) {
            this.f72213b.setVisibility(0);
            this.f72213b.setImageResource(C8207R.drawable.note_update_anim);
            AnimationDrawable animationDrawable = (AnimationDrawable) this.f72213b.getDrawable();
            this.f72215d = animationDrawable;
            animationDrawable.start();
            this.f72214c.setText("正在同步");
        } else if (status == 1) {
            this.f72213b.setVisibility(0);
            AnimationDrawable animationDrawable2 = this.f72215d;
            if (animationDrawable2 != null) {
                animationDrawable2.stop();
            }
            this.f72213b.setImageResource(C8207R.drawable.icon_note_updated);
            this.f72214c.setText("同步完成");
        }
        m77561c();
    }

    public NoticeSyncHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: a */
    public void m77559a() {
        this.f72212a.setVisibility(8);
    }

    /* renamed from: c */
    public void m77561c() {
        this.f72212a.setVisibility(0);
    }

    public NoticeSyncHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m77560b();
    }

    /* renamed from: b */
    public final void m77560b() {
        View.inflate(getContext(), C8207R.layout.layout_notice_sync_header, this);
        this.f72212a = findViewById(C8207R.id.ll_status);
        this.f72213b = (ImageView) findViewById(C8207R.id.iv_status);
        this.f72214c = (TextView) findViewById(C8207R.id.tv_status);
        m77559a();
    }
}
