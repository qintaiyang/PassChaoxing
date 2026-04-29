package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.view.View;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18971a0 extends AbstractC18973b0 {

    /* renamed from: r */
    public TextView f69401r;

    /* renamed from: s */
    public ImageView f69402s;

    /* renamed from: t */
    public ProgressBar f69403t;

    /* renamed from: u */
    public RotateAnimation f69404u;

    /* renamed from: v */
    public RotateAnimation f69405v;

    /* renamed from: w */
    public String f69406w;

    /* renamed from: x */
    public String f69407x;

    /* renamed from: y */
    public String f69408y;

    /* renamed from: A */
    public void m74639A(String pullDownRefreshText) {
        this.f69406w = pullDownRefreshText;
    }

    /* renamed from: B */
    public void m74640B(String refreshingText) {
        this.f69408y = refreshingText;
    }

    /* renamed from: C */
    public void m74641C(String releaseRefreshText) {
        this.f69407x = releaseRefreshText;
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: d */
    public void mo74643d() {
        this.f69401r.setText(this.f69406w);
        this.f69403t.setVisibility(8);
        this.f69402s.setVisibility(0);
        this.f69405v.setDuration(150L);
        this.f69402s.startAnimation(this.f69405v);
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: e */
    public void mo74644e() {
        this.f69401r.setText(this.f69408y);
        this.f69402s.clearAnimation();
        this.f69402s.setVisibility(8);
        this.f69403t.setVisibility(0);
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: f */
    public void mo74645f() {
        this.f69401r.setText(this.f69407x);
        this.f69403t.setVisibility(8);
        this.f69402s.setVisibility(0);
        this.f69402s.startAnimation(this.f69404u);
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: i */
    public View mo74646i() {
        if (this.f69425e == null) {
            View viewInflate = View.inflate(this.f69423c, C25727R.layout.pull_to_refresh_header1, null);
            this.f69425e = viewInflate;
            viewInflate.setBackgroundColor(0);
            int i11 = this.f69433m;
            if (i11 != -1) {
                this.f69425e.setBackgroundResource(i11);
            }
            int i12 = this.f69434n;
            if (i12 != -1) {
                this.f69425e.setBackgroundResource(i12);
            }
            this.f69401r = (TextView) this.f69425e.findViewById(C25727R.id.head_tipsTextView);
            this.f69402s = (ImageView) this.f69425e.findViewById(C25727R.id.head_arrowImageView);
            this.f69403t = (ProgressBar) this.f69425e.findViewById(C25727R.id.head_progressBar);
            this.f69401r.setText(this.f69406w);
        }
        return this.f69425e;
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: o */
    public void mo74648o() {
        this.f69402s.setVisibility(8);
    }

    /* renamed from: z */
    public final void m74649z() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f69404u = rotateAnimation;
        rotateAnimation.setDuration(150L);
        this.f69404u.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f69405v = rotateAnimation2;
        rotateAnimation2.setFillAfter(true);
    }

    public C18971a0(Context context, boolean isLoadingMoreEnabled) {
        super(context, isLoadingMoreEnabled);
        this.f69406w = "下拉刷新";
        this.f69407x = "释放更新";
        this.f69408y = "加载中...";
        m74649z();
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: b */
    public void mo74642b() {
    }

    @Override // com.chaoxing.mobile.note.widget.AbstractC18973b0
    /* renamed from: m */
    public void mo74647m(float scale, int moveYDistance) {
    }
}
