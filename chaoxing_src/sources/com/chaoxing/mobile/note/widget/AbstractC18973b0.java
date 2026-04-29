package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.widget.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public abstract class AbstractC18973b0 {

    /* renamed from: p */
    public static final float f69419p = 1.8f;

    /* renamed from: q */
    public static final float f69420q = 0.4f;

    /* renamed from: c */
    public Context f69423c;

    /* renamed from: d */
    public NoteDetailRefreshLayout f69424d;

    /* renamed from: e */
    public View f69425e;

    /* renamed from: f */
    public View f69426f;

    /* renamed from: g */
    public TextView f69427g;

    /* renamed from: h */
    public ProgressBar f69428h;

    /* renamed from: j */
    public boolean f69430j;

    /* renamed from: a */
    public float f69421a = 1.8f;

    /* renamed from: b */
    public float f69422b = 0.4f;

    /* renamed from: i */
    public String f69429i = "加载中...";

    /* renamed from: k */
    public int f69431k = -1;

    /* renamed from: l */
    public int f69432l = -1;

    /* renamed from: m */
    public int f69433m = -1;

    /* renamed from: n */
    public int f69434n = -1;

    /* renamed from: o */
    public int f69435o = 500;

    /* renamed from: a */
    public boolean m74659a() {
        return false;
    }

    /* renamed from: b */
    public abstract void mo74642b();

    /* renamed from: d */
    public abstract void mo74643d();

    /* renamed from: e */
    public abstract void mo74644e();

    /* renamed from: f */
    public abstract void mo74645f();

    /* renamed from: i */
    public abstract View mo74646i();

    /* renamed from: m */
    public abstract void mo74647m(float scale, int moveYDistance);

    /* renamed from: o */
    public abstract void mo74648o();

    /* renamed from: w */
    public void m74674w(float springDistanceScale) {
        if (springDistanceScale < 0.0f) {
            throw new RuntimeException("下拉刷新控件paddingTop的弹簧距离与下拉刷新控件高度的比值springDistanceScale不能小于0");
        }
        this.f69422b = springDistanceScale;
    }

    /* renamed from: c */
    public void m74660c() {
        ProgressBar progressBar;
        if (!this.f69430j || (progressBar = this.f69428h) == null) {
            return;
        }
        progressBar.setVisibility(0);
    }

    /* renamed from: g */
    public View m74661g() {
        if (!this.f69430j) {
            return null;
        }
        if (this.f69426f == null) {
            View viewInflate = View.inflate(this.f69423c, C25727R.layout.listview_footer_common, null);
            this.f69426f = viewInflate;
            viewInflate.setBackgroundColor(0);
            int i11 = this.f69431k;
            if (i11 != -1) {
                this.f69426f.setBackgroundResource(i11);
            }
            int i12 = this.f69432l;
            if (i12 != -1) {
                this.f69426f.setBackgroundResource(i12);
            }
            this.f69427g = (TextView) this.f69426f.findViewById(C8207R.id.tv_loading);
            this.f69428h = (ProgressBar) this.f69426f.findViewById(C8207R.id.head_progressBar);
            this.f69427g.setText(this.f69429i);
        }
        return this.f69426f;
    }

    /* renamed from: h */
    public float m74662h() {
        return this.f69421a;
    }

    /* renamed from: j */
    public int m74663j() {
        View view = this.f69425e;
        if (view == null) {
            return 0;
        }
        view.measure(0, 0);
        return this.f69425e.getMeasuredHeight();
    }

    /* renamed from: k */
    public float m74664k() {
        return this.f69422b;
    }

    /* renamed from: l */
    public int m74665l() {
        return this.f69435o;
    }

    /* renamed from: n */
    public void m74666n() {
        ProgressBar progressBar;
        if (!this.f69430j || (progressBar = this.f69428h) == null) {
            return;
        }
        progressBar.setVisibility(8);
    }

    /* renamed from: p */
    public void m74667p(@ColorRes int loadMoreBackgroundColorRes) {
        this.f69431k = loadMoreBackgroundColorRes;
    }

    /* renamed from: q */
    public void m74668q(@DrawableRes int loadMoreBackgroundDrawableRes) {
        this.f69432l = loadMoreBackgroundDrawableRes;
    }

    /* renamed from: r */
    public void m74669r(String loadingMoreText) {
        this.f69429i = loadingMoreText;
    }

    /* renamed from: s */
    public void m74670s(float pullDistanceScale) {
        this.f69421a = pullDistanceScale;
    }

    /* renamed from: t */
    public void m74671t(NoteDetailRefreshLayout refreshLayout) {
        this.f69424d = refreshLayout;
    }

    /* renamed from: u */
    public void m74672u(@ColorRes int refreshViewBackgroundColorRes) {
        this.f69433m = refreshViewBackgroundColorRes;
    }

    /* renamed from: v */
    public void m74673v(@DrawableRes int refreshViewBackgroundDrawableRes) {
        this.f69434n = refreshViewBackgroundDrawableRes;
    }

    /* renamed from: x */
    public void m74675x(int topAnimDuration) {
        this.f69435o = topAnimDuration;
    }

    /* renamed from: y */
    public void m74676y(int distance) {
        this.f69424d.m74355M(distance);
    }

    public AbstractC18973b0(Context context, boolean isLoadingMoreEnabled) {
        this.f69423c = context;
        this.f69430j = isLoadingMoreEnabled;
    }
}
