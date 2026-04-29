package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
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
public class DynamicItemImageAndVideoLayout extends ViewGroup {

    /* renamed from: q */
    public static int f68358q;

    /* renamed from: r */
    public static int f68359r;

    /* renamed from: a */
    public List<AttVideo> f68360a;

    /* renamed from: b */
    public List<TopicImage> f68361b;

    /* renamed from: c */
    public List<TopicImage> f68362c;

    /* renamed from: d */
    public List<Attachment> f68363d;

    /* renamed from: e */
    public List<DynamicItemImageView> f68364e;

    /* renamed from: f */
    public List<DynamicItemVideoView> f68365f;

    /* renamed from: g */
    public ImageView f68366g;

    /* renamed from: h */
    public boolean f68367h;

    /* renamed from: i */
    public int f68368i;

    /* renamed from: j */
    public InterfaceC18775c f68369j;

    /* renamed from: k */
    public InterfaceC18776d f68370k;

    /* renamed from: l */
    public boolean f68371l;

    /* renamed from: m */
    public int f68372m;

    /* renamed from: n */
    public int f68373n;

    /* renamed from: o */
    public int f68374o;

    /* renamed from: p */
    public int f68375p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout$a */
    public class ViewOnLongClickListenerC18773a implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f68376a;

        /* renamed from: b */
        public final /* synthetic */ DynamicItemVideoView f68377b;

        public ViewOnLongClickListenerC18773a(final Attachment val$attachment, final DynamicItemVideoView val$itemVideoView) {
            this.f68376a = val$attachment;
            this.f68377b = val$itemVideoView;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (DynamicItemImageAndVideoLayout.this.f68369j != null) {
                DynamicItemImageAndVideoLayout.this.f68369j.mo52798a(this.f68376a, this.f68377b);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout$b */
    public class ViewOnClickListenerC18774b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f68379a;

        public ViewOnClickListenerC18774b(final int val$finalI) {
            this.f68379a = val$finalI;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (DynamicItemImageAndVideoLayout.this.f68370k != null && this.f68379a < DynamicItemImageAndVideoLayout.this.f68362c.size()) {
                DynamicItemImageAndVideoLayout.this.f68370k.mo53971a(DynamicItemImageAndVideoLayout.this.f68362c, this.f68379a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout$c */
    public interface InterfaceC18775c {
        /* renamed from: a */
        boolean mo52798a(Attachment attachment, View view);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.DynamicItemImageAndVideoLayout$d */
    public interface InterfaceC18776d {
        /* renamed from: a */
        void mo53971a(List<TopicImage> list, int offset);
    }

    public DynamicItemImageAndVideoLayout(Context context) {
        this(context, null);
    }

    /* renamed from: l */
    public void m74131l(final List<? extends TopicImage> imageList, int imageSize, final List<Attachment> attachmentList) {
        m74132m(imageList, imageSize, attachmentList, false);
    }

    /* renamed from: n */
    public void m74133n(final List<? extends TopicImage> imageList, final List<Attachment> attachmentList) {
        m74131l(imageList, 0, attachmentList);
    }

    public DynamicItemImageAndVideoLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68360a = new ArrayList();
        this.f68361b = new ArrayList();
        this.f68362c = new ArrayList();
        this.f68363d = new ArrayList();
        this.f68364e = new ArrayList();
        this.f68365f = new ArrayList();
        m74126g();
    }

    /* renamed from: d */
    public final Size m74123d(int width, int height, int contentWidth) {
        int i11;
        int iMax;
        if (width == height || width == 0 || height == 0) {
            i11 = (int) (contentWidth * 0.6d);
            iMax = i11;
        } else if (width > height) {
            i11 = (int) (contentWidth * 0.5d);
            iMax = Math.min((width * i11) / height, contentWidth - f68359r);
        } else {
            i11 = (int) (contentWidth * 0.65d);
            iMax = Math.max((width * i11) / height, contentWidth / 2);
        }
        if (height * 4 < i11) {
            i11 /= 2;
        }
        return new Size(iMax, i11);
    }

    /* renamed from: h */
    public boolean m74127h() {
        return this.f68361b.isEmpty() && this.f68360a.isEmpty();
    }

    /* renamed from: i */
    public final void m74128i(int contentWidth) {
        Iterator<TopicImage> it = this.f68361b.iterator();
        while (it.hasNext()) {
            m74135p(it.next());
        }
        m74129j(contentWidth);
        if (this.f68362c.isEmpty()) {
            this.f68362c.addAll(this.f68361b);
        }
        if (this.f68361b.size() + this.f68360a.size() > 6) {
            this.f68367h = true;
            int iMin = !this.f68360a.isEmpty() ? Math.min(5, this.f68361b.size()) : 6;
            while (iMin < this.f68361b.size()) {
                this.f68361b.remove(iMin);
            }
            int i11 = 6 - iMin;
            while (i11 < this.f68360a.size()) {
                this.f68360a.remove(i11);
                this.f68363d.remove(i11);
            }
        } else if (this.f68361b.size() + this.f68360a.size() == 6 && this.f68368i + this.f68360a.size() > 6) {
            this.f68367h = true;
        }
        if (m74127h()) {
            setVisibility(8);
        } else {
            setVisibility(0);
            m74134o();
        }
    }

    /* renamed from: j */
    public final void m74129j(int contentWidth) {
        int i11;
        if (!this.f68371l || this.f68361b.isEmpty()) {
            return;
        }
        int i12 = 0;
        while (i12 < this.f68361b.size()) {
            if (this.f68361b.size() + this.f68360a.size() >= 3 && !this.f68361b.isEmpty()) {
                int i13 = (contentWidth - (f68358q * 2)) / 3;
                TopicImage topicImage = this.f68361b.get(i12);
                if (topicImage.getWidth() != 0 && topicImage.getHeight() != 0 && (topicImage.getHeight() * 5 < i13 || topicImage.getWidth() * 5 < i13)) {
                    int i14 = i12 - 1;
                    this.f68361b.remove(i12);
                    if (this.f68361b.size() + this.f68360a.size() < 3 && !this.f68361b.isEmpty()) {
                        m74129j(contentWidth);
                        return;
                    }
                    i12 = i14;
                }
            } else if (this.f68361b.size() + this.f68360a.size() == 2 && !this.f68361b.isEmpty()) {
                int i15 = (contentWidth - f68358q) / 2;
                TopicImage topicImage2 = this.f68361b.get(i12);
                if (topicImage2.getWidth() != 0 && topicImage2.getHeight() != 0 && (topicImage2.getHeight() * 5 < i15 || topicImage2.getWidth() * 5 < i15)) {
                    i11 = i12 - 1;
                    this.f68361b.remove(i12);
                    if (this.f68361b.size() + this.f68360a.size() < 2 && !this.f68361b.isEmpty()) {
                        m74129j(contentWidth);
                        return;
                    }
                    i12 = i11;
                }
            } else if (this.f68361b.size() + this.f68360a.size() == 1 && !this.f68361b.isEmpty()) {
                Size sizeM74125f = m74125f(this.f68361b.get(0), contentWidth);
                TopicImage topicImage3 = this.f68361b.get(i12);
                if (topicImage3.getWidth() != 0 && topicImage3.getHeight() != 0 && (topicImage3.getHeight() * 5 < sizeM74125f.getHeight() || topicImage3.getWidth() * 5 < sizeM74125f.getWidth())) {
                    i11 = i12 - 1;
                    this.f68361b.remove(i12);
                    i12 = i11;
                }
            }
            i12++;
        }
    }

    /* renamed from: k */
    public void m74130k() {
        this.f68361b.clear();
        this.f68360a.clear();
        this.f68363d.clear();
        this.f68362c.clear();
        this.f68367h = false;
        this.f68368i = 0;
        this.f68371l = false;
    }

    public void setOnOperateItemCallbacks(InterfaceC18775c pOnOperateItemCallbacks) {
        this.f68369j = pOnOperateItemCallbacks;
    }

    public void setOnOperateItemImageCallbacks(InterfaceC18776d pOnOperateItemImageCallbacks) {
        this.f68370k = pOnOperateItemImageCallbacks;
    }

    public void setTagType(int tagType) {
        this.f68374o = tagType;
    }

    public void setType(int type) {
        this.f68372m = type;
    }

    public void setTypeReply(int typeValue) {
        this.f68373n = typeValue;
    }

    /* renamed from: e */
    public final Size m74124e(AttVideo attVideo, int contentWidth) {
        return m74123d(attVideo.getVideoWidth(), attVideo.getVideoHeight(), contentWidth);
    }

    /* renamed from: f */
    public final Size m74125f(TopicImage topicImage, int contentWidth) {
        return m74123d(topicImage.getWidth(), topicImage.getHeight(), contentWidth);
    }

    /* renamed from: g */
    public final void m74126g() {
        this.f68375p = (int) C6514d.m23592a(getContext(), 2.0f);
        f68358q = (int) C6514d.m23592a(getContext(), 5.0f);
        f68359r = (int) C6514d.m23592a(getContext(), 30.0f);
        ImageView imageView = new ImageView(getContext());
        this.f68366g = imageView;
        imageView.setImageResource(C8207R.drawable.pic_more);
        setClickable(false);
        setLongClickable(false);
    }

    /* renamed from: m */
    public void m74132m(final List<? extends TopicImage> imageList, int imageSize, final List<Attachment> attachmentList, boolean isRemoveSmall) {
        m74130k();
        this.f68371l = isRemoveSmall;
        this.f68368i = imageSize;
        if (imageList != null) {
            if (imageSize <= 0) {
                this.f68368i = imageList.size();
            }
            Iterator<? extends TopicImage> it = imageList.iterator();
            while (it.hasNext()) {
                this.f68361b.add(it.next());
            }
        }
        if (attachmentList != null) {
            int i11 = 0;
            while (i11 < attachmentList.size()) {
                Attachment attachment = attachmentList.get(i11);
                if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null) {
                    this.f68360a.add(attachment.getAtt_video());
                    this.f68363d.add(attachment);
                    attachmentList.remove(i11);
                    i11--;
                }
                i11++;
            }
        }
        removeAllViews();
        setVisibility(0);
    }

    /* renamed from: o */
    public final void m74134o() {
        int i11;
        DynamicItemImageView dynamicItemImageView;
        int i12;
        int i13;
        DynamicItemVideoView dynamicItemVideoView;
        removeAllViews();
        int size = this.f68360a.size() + this.f68361b.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i15 < this.f68360a.size()) {
            if (i16 < this.f68365f.size()) {
                i13 = i16 + 1;
                dynamicItemVideoView = this.f68365f.get(i16);
            } else {
                DynamicItemVideoView dynamicItemVideoView2 = new DynamicItemVideoView(getContext());
                this.f68365f.add(dynamicItemVideoView2);
                i13 = i16 + 1;
                dynamicItemVideoView = dynamicItemVideoView2;
            }
            Attachment attachment = this.f68363d.get(i15);
            dynamicItemVideoView.setAttVideo(this.f68360a.get(i15));
            dynamicItemVideoView.setAttachment(attachment);
            dynamicItemVideoView.setType(this.f68372m);
            dynamicItemVideoView.setOnLongClickListener(new ViewOnLongClickListenerC18773a(attachment, dynamicItemVideoView));
            addView(dynamicItemVideoView);
            i15++;
            i16 = i13;
        }
        int i17 = 0;
        while (i14 < this.f68361b.size()) {
            if (i17 < this.f68364e.size()) {
                i11 = i17 + 1;
                dynamicItemImageView = this.f68364e.get(i17);
            } else {
                DynamicItemImageView dynamicItemImageView2 = new DynamicItemImageView(getContext());
                this.f68364e.add(dynamicItemImageView2);
                i11 = i17 + 1;
                dynamicItemImageView = dynamicItemImageView2;
            }
            TopicImage topicImage = this.f68361b.get(i14);
            if (size == 1) {
                i12 = 720;
            } else {
                i12 = 320;
            }
            dynamicItemImageView.m74142u(topicImage, i12);
            if (this.f68373n == 1) {
                dynamicItemImageView.setOnClickListener(new ViewOnClickListenerC18774b(i14));
            }
            addView(dynamicItemImageView);
            i14++;
            i17 = i11;
        }
        if (this.f68367h) {
            addView(this.f68366g);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        int childCount;
        if (!m74127h() && (childCount = getChildCount()) > 0) {
            Point point = new Point(0, 0);
            View childAt = getChildAt(0);
            int i11 = point.x;
            childAt.layout(i11, point.y, childAt.getMeasuredWidth() + i11, point.y + childAt.getMeasuredHeight());
            if (childCount != 1) {
                point.x += childAt.getMeasuredWidth() + f68358q;
                View childAt2 = getChildAt(1);
                int i12 = point.x;
                childAt2.layout(i12, point.y, childAt2.getMeasuredWidth() + i12, point.y + childAt2.getMeasuredHeight());
                if (childCount != 2) {
                    if (childCount == 4) {
                        point.x += childAt2.getMeasuredWidth() + f68358q;
                    }
                    for (int i13 = 2; i13 < childCount; i13++) {
                        if (i13 < 6) {
                            int measuredWidth = point.x + childAt2.getMeasuredWidth() + f68358q;
                            point.x = measuredWidth;
                            if (measuredWidth >= getMeasuredWidth()) {
                                point.x = 0;
                                point.y += childAt2.getMeasuredHeight() + f68358q;
                            }
                            childAt2 = getChildAt(i13);
                            int i14 = point.x;
                            childAt2.layout(i14, point.y, childAt2.getMeasuredWidth() + i14, point.y + childAt2.getMeasuredHeight());
                        } else {
                            childAt2 = getChildAt(i13);
                            childAt2.layout((getMeasuredWidth() - childAt2.getMeasuredWidth()) - this.f68375p, (getMeasuredHeight() - childAt2.getMeasuredHeight()) - this.f68375p, getMeasuredWidth() - this.f68375p, getMeasuredHeight() - this.f68375p);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i11;
        Size sizeM74125f;
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        m74128i(size);
        int height = 0;
        if (m74127h()) {
            setMeasuredDimension(size, 0);
            return;
        }
        if (getChildCount() == 1) {
            if (!this.f68360a.isEmpty()) {
                if (this.f68374o == 20) {
                    sizeM74125f = new Size(size, (int) (size / 1.77d));
                } else {
                    sizeM74125f = m74124e(this.f68360a.get(0), size);
                }
            } else {
                sizeM74125f = m74125f(this.f68361b.get(0), size);
            }
            getChildAt(0).measure(View.MeasureSpec.makeMeasureSpec(sizeM74125f.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(sizeM74125f.getHeight(), 1073741824));
            height = sizeM74125f.getHeight();
        } else {
            if (getChildCount() == 2) {
                i11 = (size - f68358q) / 2;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                while (height < getChildCount()) {
                    getChildAt(height).measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    height++;
                }
            } else if (getChildCount() > 2) {
                i11 = (size - (f68358q * 2)) / 3;
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    if (i12 < 6) {
                        getChildAt(i12).measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                    } else {
                        this.f68366g.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    }
                }
                if (getChildCount() > 3) {
                    height = f68358q + (i11 * 2);
                }
            }
            height = i11;
        }
        setMeasuredDimension(size, height);
    }

    /* renamed from: p */
    public final void m74135p(TopicImage image) {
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

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }
}
