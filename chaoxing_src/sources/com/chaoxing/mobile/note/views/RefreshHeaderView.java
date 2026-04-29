package com.chaoxing.mobile.note.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RefreshHeaderView extends FrameLayout {

    /* renamed from: o */
    public static final String f68211o = "RefreshHeaderView";

    /* renamed from: p */
    public static final int f68212p = 3;

    /* renamed from: q */
    public static final int f68213q = 0;

    /* renamed from: r */
    public static final int f68214r = 1;

    /* renamed from: s */
    public static final int f68215s = 2;

    /* renamed from: t */
    public static final int f68216t = 3;

    /* renamed from: u */
    public static final int f68217u = 4;

    /* renamed from: a */
    public View f68218a;

    /* renamed from: b */
    public TextView f68219b;

    /* renamed from: c */
    public TextView f68220c;

    /* renamed from: d */
    public ImageView f68221d;

    /* renamed from: e */
    public ProgressBar f68222e;

    /* renamed from: f */
    public int f68223f;

    /* renamed from: g */
    public int f68224g;

    /* renamed from: h */
    public int f68225h;

    /* renamed from: i */
    public boolean f68226i;

    /* renamed from: j */
    public int f68227j;

    /* renamed from: k */
    public boolean f68228k;

    /* renamed from: l */
    public InterfaceC18738a f68229l;

    /* renamed from: m */
    public RotateAnimation f68230m;

    /* renamed from: n */
    public RotateAnimation f68231n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.RefreshHeaderView$a */
    public interface InterfaceC18738a {
        void onRefresh();
    }

    public RefreshHeaderView(@NonNull Context context) {
        super(context);
        m74008b();
    }

    /* renamed from: a */
    public void m74007a() {
        int i11 = this.f68225h;
        if (i11 == 0) {
            this.f68221d.setVisibility(0);
            this.f68222e.setVisibility(8);
            this.f68219b.setVisibility(0);
            this.f68221d.clearAnimation();
            this.f68221d.startAnimation(this.f68230m);
            this.f68219b.setText(getContext().getString(C25727R.string.pull_to_refresh_release_label2));
            C6335d.m22919d().mo22905d(f68211o, "当前状态，松开刷新");
            return;
        }
        if (i11 == 1) {
            this.f68221d.setImageResource(C25727R.drawable.icon_refresh);
            this.f68222e.setVisibility(8);
            this.f68219b.setVisibility(0);
            this.f68221d.clearAnimation();
            this.f68221d.setVisibility(0);
            if (this.f68228k) {
                this.f68228k = false;
                this.f68221d.clearAnimation();
                this.f68221d.startAnimation(this.f68231n);
                this.f68219b.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            } else {
                this.f68219b.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
            }
            C6335d.m22919d().mo22905d(f68211o, "当前状态，下拉刷新");
            return;
        }
        if (i11 == 2) {
            this.f68224g = this.f68223f;
            this.f68222e.setVisibility(0);
            this.f68221d.clearAnimation();
            this.f68221d.setVisibility(8);
            this.f68219b.setText(getContext().getString(C25727R.string.pull_to_refresh_refreshing_label2));
            C6335d.m22919d().mo22905d(f68211o, "当前状态,正在刷新...");
            return;
        }
        if (i11 != 3) {
            return;
        }
        this.f68224g = 0;
        this.f68222e.setVisibility(8);
        this.f68221d.clearAnimation();
        this.f68221d.setImageResource(C25727R.drawable.refresh_completed);
        this.f68219b.setText(getContext().getString(C25727R.string.pull_to_refresh_pull_label));
        C6335d.m22919d().mo22905d(f68211o, "当前状态，done");
    }

    /* renamed from: c */
    public final void m74009c() {
        this.f68221d = (ImageView) this.f68218a.findViewById(C25727R.id.head_arrowImageView);
        this.f68222e = (ProgressBar) this.f68218a.findViewById(C25727R.id.head_progressBar);
        this.f68219b = (TextView) this.f68218a.findViewById(C25727R.id.head_tipsTextView);
        this.f68220c = (TextView) this.f68218a.findViewById(C25727R.id.head_lastUpdatedTextView);
        m74010d(this.f68218a);
        this.f68223f = this.f68218a.getMeasuredHeight();
        this.f68224g = 0;
        this.f68218a.invalidate();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
        this.f68230m = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f68230m.setDuration(250L);
        this.f68230m.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f68231n = rotateAnimation2;
        rotateAnimation2.setInterpolator(new LinearInterpolator());
        this.f68231n.setDuration(200L);
        this.f68231n.setFillAfter(true);
        this.f68225h = 3;
    }

    /* renamed from: f */
    public final void m74012f() {
        InterfaceC18738a interfaceC18738a = this.f68229l;
        if (interfaceC18738a != null) {
            interfaceC18738a.onRefresh();
        }
    }

    /* renamed from: g */
    public void m74013g() {
        if (this.f68225h != 3) {
            this.f68225h = 3;
            this.f68220c.setText("最近更新:" + new Date().toLocaleString());
            m74007a();
        }
    }

    /* renamed from: h */
    public void m74014h() {
        int i11 = this.f68225h;
        if (i11 != 2 && i11 != 4) {
            if (i11 == 1) {
                this.f68225h = 3;
                m74007a();
                C6335d.m22919d().mo22905d(f68211o, "由下拉刷新状态，到done状态");
            }
            if (this.f68225h == 0) {
                this.f68225h = 2;
                m74007a();
                m74012f();
                C6335d.m22919d().mo22905d(f68211o, "由松开刷新状态，到done状态");
            }
        }
        this.f68226i = false;
        this.f68228k = false;
    }

    public void setRefreshListener(InterfaceC18738a refreshListener) {
        this.f68229l = refreshListener;
    }

    public RefreshHeaderView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        m74008b();
    }

    /* renamed from: b */
    public final void m74008b() {
        this.f68218a = LayoutInflater.from(getContext()).inflate(C25727R.layout.pull_to_refresh_header1, this);
        m74009c();
    }

    /* renamed from: d */
    public void m74010d(View child) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        child.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m74011e(MotionEvent event, boolean onTop) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                    }
                } else {
                    int y11 = (int) event.getY();
                    if (!this.f68226i && onTop) {
                        C6335d.m22919d().mo22905d(f68211o, "在move时候记录下位置");
                        this.f68226i = true;
                        this.f68227j = y11;
                    }
                    int i11 = this.f68225h;
                    if (i11 != 2 && this.f68226i && i11 != 4) {
                        if (i11 == 0) {
                            int i12 = this.f68227j;
                            if ((y11 - i12) / 3 < this.f68223f && y11 - i12 > 0) {
                                this.f68225h = 1;
                                m74007a();
                                C6335d.m22919d().mo22905d(f68211o, "由松开刷新状态转变到下拉刷新状态");
                            } else if (y11 - i12 <= 0) {
                                this.f68225h = 3;
                                m74007a();
                                C6335d.m22919d().mo22905d(f68211o, "由松开刷新状态转变到done状态");
                            }
                        }
                        if (this.f68225h == 1) {
                            int i13 = this.f68227j;
                            if ((y11 - i13) / 3 >= this.f68223f) {
                                this.f68225h = 0;
                                this.f68228k = true;
                                m74007a();
                                C6335d.m22919d().mo22905d(f68211o, "由done或者下拉刷新状态转变到松开刷新");
                            } else if (y11 - i13 <= 0) {
                                this.f68225h = 3;
                                m74007a();
                                C6335d.m22919d().mo22905d(f68211o, "由DOne或者下拉刷新状态转变到done状态");
                            }
                        }
                        if (this.f68225h == 3 && y11 - this.f68227j > 0) {
                            this.f68225h = 1;
                            m74007a();
                        }
                        int i14 = this.f68225h;
                        if (i14 == 1 || i14 == 0) {
                            this.f68224g = (y11 - this.f68227j) / 3;
                        }
                    }
                }
            } else {
                m74014h();
            }
        } else if (onTop && !this.f68226i) {
            this.f68226i = true;
            this.f68227j = (int) event.getY();
            C6335d.m22919d().mo22905d(f68211o, "在down时候记录当前位置‘");
        }
        return false;
    }

    public RefreshHeaderView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m74008b();
    }
}
