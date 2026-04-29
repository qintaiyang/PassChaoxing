package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.TopicImage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ReplyItemImageLayout extends ViewGroup {

    /* renamed from: g */
    public static int f68887g;

    /* renamed from: a */
    public List<TopicImage> f68888a;

    /* renamed from: b */
    public List<ReplyItemImageView> f68889b;

    /* renamed from: c */
    public ImageView f68890c;

    /* renamed from: d */
    public TextView f68891d;

    /* renamed from: e */
    public int f68892e;

    /* renamed from: f */
    public InterfaceC18880c f68893f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ReplyItemImageLayout$a */
    public class ViewOnClickListenerC18878a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f68894a;

        public ViewOnClickListenerC18878a(final int val$position) {
            this.f68894a = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ReplyItemImageLayout.this.f68893f != null) {
                ReplyItemImageLayout.this.f68893f.mo54697a(this.f68894a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ReplyItemImageLayout$b */
    public class ViewOnLongClickListenerC18879b implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ ReplyItemImageView f68896a;

        /* renamed from: b */
        public final /* synthetic */ TopicImage f68897b;

        public ViewOnLongClickListenerC18879b(final ReplyItemImageView val$itemImageView, final TopicImage val$topicImage) {
            this.f68896a = val$itemImageView;
            this.f68897b = val$topicImage;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ReplyItemImageLayout.this.f68893f != null) {
                ReplyItemImageLayout.this.f68893f.mo54698b(this.f68896a, this.f68897b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ReplyItemImageLayout$c */
    public interface InterfaceC18880c {
        /* renamed from: a */
        void mo54697a(int offset);

        /* renamed from: b */
        void mo54698b(View view, TopicImage topicImage);
    }

    public ReplyItemImageLayout(Context context) {
        this(context, null);
    }

    public ReplyItemImageLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68888a = new ArrayList();
        this.f68889b = new ArrayList();
        m74444b();
    }

    /* renamed from: c */
    public boolean m74445c() {
        return this.f68888a.isEmpty();
    }

    /* renamed from: d */
    public void m74446d() {
        this.f68888a.clear();
        this.f68889b.clear();
        this.f68892e = 0;
    }

    public void setOnClickAndLongClickListener(InterfaceC18880c onClickAndLongClickListener) {
        this.f68893f = onClickAndLongClickListener;
    }

    /* renamed from: b */
    public final void m74444b() {
        f68887g = (int) C6514d.m23592a(getContext(), 10.0f);
        ImageView imageView = new ImageView(getContext());
        this.f68890c = imageView;
        imageView.setImageResource(C8207R.drawable.pic_more);
        setClickable(false);
        setLongClickable(false);
    }

    /* renamed from: e */
    public final void m74447e(int size) {
        int i11;
        ReplyItemImageView replyItemImageView;
        removeAllViews();
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.f68888a.size()) {
            TopicImage topicImage = this.f68888a.get(i12);
            if (i13 < this.f68889b.size()) {
                i11 = i13 + 1;
                replyItemImageView = this.f68889b.get(i13);
            } else {
                ReplyItemImageView replyItemImageView2 = new ReplyItemImageView(getContext());
                this.f68889b.add(replyItemImageView2);
                i11 = i13 + 1;
                replyItemImageView = replyItemImageView2;
            }
            replyItemImageView.setCornerRadius(C6514d.m23592a(getContext(), 4.0f));
            replyItemImageView.setBorderWidth(C6514d.m23592a(getContext(), 1.0f));
            replyItemImageView.setBorderColor(-1315861);
            replyItemImageView.m74454t(topicImage, 320);
            replyItemImageView.setOnClickListener(new ViewOnClickListenerC18878a(i12));
            replyItemImageView.setOnLongClickListener(new ViewOnLongClickListenerC18879b(replyItemImageView, topicImage));
            addView(replyItemImageView);
            i12++;
            i13 = i11;
        }
        if (size > 3) {
            addView(this.f68890c);
        }
    }

    /* renamed from: f */
    public final void m74448f(TopicImage image) {
        if ((image.getWidth() == 0 || image.getHeight() == 0) && !TextUtils.isEmpty(image.getLocalPath()) && new File(image.getLocalPath()).isFile()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeFile(image.getLocalPath(), options);
            options.inSampleSize = 1;
            options.inJustDecodeBounds = false;
            image.setWidth(options.outWidth);
            image.setHeight(options.outHeight);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        if (!m74445c()) {
            int childCount = getChildCount();
            Point point = new Point(0, 0);
            View childAt = getChildAt(0);
            int i11 = point.x;
            childAt.layout(i11, point.y, childAt.getMeasuredWidth() + i11, point.y + childAt.getMeasuredHeight());
            if (childCount != 1) {
                point.x += childAt.getMeasuredWidth() + f68887g;
                View childAt2 = getChildAt(1);
                int i12 = point.x;
                childAt2.layout(i12, point.y, childAt2.getMeasuredWidth() + i12, point.y + childAt2.getMeasuredHeight());
                if (childCount != 2) {
                    for (int i13 = 2; i13 < childCount; i13++) {
                        if (i13 < 3) {
                            int measuredWidth = point.x + childAt2.getMeasuredWidth() + f68887g;
                            point.x = measuredWidth;
                            if (measuredWidth >= getMeasuredWidth()) {
                                point.x = 0;
                                point.y += childAt2.getMeasuredHeight() + f68887g;
                            }
                            childAt2 = getChildAt(i13);
                            int i14 = point.x;
                            childAt2.layout(i14, point.y, childAt2.getMeasuredWidth() + i14, point.y + childAt2.getMeasuredHeight());
                        } else {
                            childAt2 = getChildAt(i13);
                            childAt2.layout(getMeasuredWidth() - childAt2.getMeasuredWidth(), getMeasuredHeight() - childAt2.getMeasuredHeight(), (int) (getMeasuredWidth() - C6514d.m23592a(getContext(), 1.0f)), (int) (getMeasuredHeight() - C6514d.m23592a(getContext(), 1.0f)));
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        if (m74445c()) {
            setMeasuredDimension(size, 0);
            return;
        }
        int i11 = (size - (f68887g * 2)) / 3;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (i12 < 3) {
                getChildAt(i12).measure(iMakeMeasureSpec, iMakeMeasureSpec);
            } else {
                this.f68890c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
        }
        setMeasuredDimension(size, i11);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public void setData(final List<? extends TopicImage> imageList) {
        m74446d();
        if (imageList == null && imageList.isEmpty()) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f68892e = imageList.size();
        Iterator<? extends TopicImage> it = imageList.iterator();
        while (it.hasNext()) {
            this.f68888a.add(it.next());
        }
        if (this.f68892e > 3) {
            while (3 < this.f68888a.size()) {
                this.f68888a.remove(3);
            }
        }
        Iterator<TopicImage> it2 = this.f68888a.iterator();
        while (it2.hasNext()) {
            m74448f(it2.next());
        }
        if (m74445c()) {
            setVisibility(8);
        } else {
            setVisibility(0);
            m74447e(this.f68892e);
        }
    }
}
