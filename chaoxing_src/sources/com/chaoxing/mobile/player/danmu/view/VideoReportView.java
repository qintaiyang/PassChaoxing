package com.chaoxing.mobile.player.danmu.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class VideoReportView extends LinearLayout {

    /* renamed from: a */
    public TextView f75871a;

    /* renamed from: b */
    public TextView f75872b;

    /* renamed from: c */
    public InterfaceC20644c f75873c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoReportView$a */
    public class ViewOnTouchListenerC20642a implements View.OnTouchListener {
        public ViewOnTouchListenerC20642a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 1 && VideoReportView.this.f75873c != null) {
                VideoReportView.this.f75873c.mo81358a();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoReportView$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC20643b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC20643b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (VideoReportView.this.getViewTreeObserver().isAlive() && VideoReportView.this.f75872b.getWidth() > 0) {
                VideoReportView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            Size sizeM23597b = C6515e.m23597b(C6515e.m23600e(VideoReportView.this.getContext()));
            if (sizeM23597b.getWidth() > sizeM23597b.getHeight()) {
                VideoReportView.this.f75871a.setMaxWidth((int) (((((sizeM23597b.getWidth() - C6514d.m23592a(VideoReportView.this.getContext(), 80.0f)) - VideoReportView.this.getPaddingLeft()) - VideoReportView.this.getPaddingRight()) - C6514d.m23592a(VideoReportView.this.getContext(), 15.0f)) - VideoReportView.this.f75872b.getWidth()));
            } else {
                VideoReportView.this.f75871a.setMaxWidth((int) (((((sizeM23597b.getWidth() - C6514d.m23592a(VideoReportView.this.getContext(), 60.0f)) - VideoReportView.this.getPaddingLeft()) - VideoReportView.this.getPaddingRight()) - C6514d.m23592a(VideoReportView.this.getContext(), 15.0f)) - VideoReportView.this.f75872b.getWidth()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.danmu.view.VideoReportView$c */
    public interface InterfaceC20644c {
        /* renamed from: a */
        void mo81358a();
    }

    public VideoReportView(Context context) throws Resources.NotFoundException {
        super(context);
        m81670d();
    }

    /* renamed from: d */
    public final void m81670d() throws Resources.NotFoundException {
        setOrientation(0);
        setBackgroundResource(C8207R.drawable.bg_live_report);
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        setPadding((int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 10.0f), (int) C6514d.m23592a(getContext(), 6.0f));
        View.inflate(getContext(), C8207R.layout.view_video_report, this);
        TextView textView = (TextView) findViewById(C8207R.id.content);
        this.f75871a = textView;
        textView.setTextColor(getResources().getColor(C8207R.color.white));
        this.f75871a.setTextSize(16.0f);
        this.f75871a.setSingleLine();
        this.f75871a.setEllipsize(TextUtils.TruncateAt.END);
        TextView textView2 = (TextView) findViewById(C8207R.id.report);
        this.f75872b = textView2;
        textView2.setText(C8207R.string.topic_Report);
        this.f75872b.setTextColor(getResources().getColor(C8207R.color.white));
        this.f75872b.setTextSize(16.0f);
        Drawable drawable = getResources().getDrawable(C8207R.drawable.live_more_report);
        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
        this.f75872b.setCompoundDrawables(drawable, null, null, null);
        this.f75872b.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 6.0f));
        this.f75872b.setOnTouchListener(new ViewOnTouchListenerC20642a());
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC20643b());
    }

    public void setContent(int resId) {
        this.f75871a.setText(resId);
    }

    public void setContent(String content) {
        this.f75871a.setText(content);
    }

    public void setOnReportListener(InterfaceC20644c onReportListener) {
        this.f75873c = onReportListener;
    }

    public VideoReportView(Context context, @Nullable AttributeSet attrs) throws Resources.NotFoundException {
        super(context, attrs);
        m81670d();
    }

    public VideoReportView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        m81670d();
    }
}
