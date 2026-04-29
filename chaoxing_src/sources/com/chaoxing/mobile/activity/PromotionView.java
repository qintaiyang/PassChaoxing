package com.chaoxing.mobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PromotionView;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.p434rd.PageIndicatorView;
import java.util.ArrayList;
import java.util.List;
import jm.C35165e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PromotionView extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public ViewPager f26928a;

    /* renamed from: b */
    public C8241b f26929b;

    /* renamed from: c */
    public PageIndicatorView f26930c;

    /* renamed from: d */
    public View f26931d;

    /* renamed from: e */
    public TextView f26932e;

    /* renamed from: f */
    public List<String> f26933f;

    /* renamed from: g */
    public List<ImageView> f26934g;

    /* renamed from: h */
    public GestureDetector f26935h;

    /* renamed from: i */
    public InterfaceC8242c f26936i;

    /* renamed from: j */
    public C8214Ad f26937j;

    /* renamed from: k */
    public Handler f26938k;

    /* renamed from: l */
    public GestureDetector.OnGestureListener f26939l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionView$a */
    public class C8240a extends GestureDetector.SimpleOnGestureListener {
        public C8240a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            if (PromotionView.this.f26928a.getCurrentItem() == PromotionView.this.f26934g.size() - 1) {
                int iM23592a = (int) C6514d.m23592a(PromotionView.this.getContext(), 20.0f);
                if (Math.abs(e12.getX() - e22.getX()) > Math.abs(e12.getY() - e22.getY()) && ((e12.getX() - e22.getX() <= (-iM23592a) || e12.getX() - e22.getX() >= iM23592a) && e12.getX() - e22.getX() >= iM23592a)) {
                    PromotionView.this.m31594j();
                    return true;
                }
            }
            return super.onFling(e12, e22, velocityX, velocityY);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.activity.PromotionView$b */
    public class C8241b extends PagerAdapter {

        /* renamed from: a */
        public Context f26941a;

        /* renamed from: b */
        public List<ImageView> f26942b;

        /* renamed from: c */
        public List<String> f26943c;

        public /* synthetic */ C8241b(PromotionView promotionView, Context context, List list, List list2, C8240a c8240a) {
            this(context, list, list2);
        }

        public C8241b(Context context, List<ImageView> imageViewList, List<String> imageList) {
            this.f26941a = context;
            this.f26942b = imageViewList;
            this.f26943c = imageList;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
            container.removeView(this.f26942b.get(position));
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<ImageView> list = this.f26942b;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup container, int position) {
            final ImageView imageView = this.f26942b.get(position);
            container.addView(imageView);
            C26119y.m106940p(this.f26941a, this.f26943c.get(position), imageView);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.activity.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PromotionView.C8241b.m31597c(this.f26975a, imageView, view);
                }
            });
            return imageView;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object object) {
            return view == object;
        }

        /* renamed from: c */
        public static /* synthetic */ void m31597c(C8241b c8241b, ImageView imageView, View view) {
            c8241b.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (!CommonUtils.isFastClick()) {
                PromotionView.this.m31595k(imageView);
                NBSActionInstrumentation.onClickEventExit();
            } else {
                NBSActionInstrumentation.onClickEventExit();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.activity.PromotionView$c */
    public interface InterfaceC8242c {
        /* renamed from: s3 */
        void mo31598s3(ImageView iv2, C8214Ad promotion);

        /* renamed from: x2 */
        void mo31599x2();
    }

    public PromotionView(@NonNull Context context) {
        this(context, null);
    }

    public PromotionView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setJumpOverButton(int duration) {
        this.f26932e.setText("跳过" + duration + "s");
        if (duration <= 0) {
            m31594j();
        } else {
            final int i11 = duration - 1;
            this.f26938k.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.activity.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26972a.setJumpOverButton(i11);
                }
            }, 1000L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (this.f26935h.onTouchEvent(ev2)) {
            ev2.setAction(3);
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: g */
    public final void m31591g() {
        C8214Ad c8214Ad = this.f26937j;
        if (c8214Ad == null) {
            return;
        }
        try {
            C35165e.m139687x(SplashActivity.m31612t5(c8214Ad.getAdType()), SplashActivity.m31613u5(this.f26937j));
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    public final void m31592h() {
        this.f26933f = new ArrayList();
        this.f26934g = new ArrayList();
        this.f26935h = new GestureDetector(getContext(), this.f26939l);
    }

    /* renamed from: j */
    public final void m31594j() {
        this.f26938k.removeCallbacksAndMessages(null);
        InterfaceC8242c interfaceC8242c = this.f26936i;
        if (interfaceC8242c != null) {
            interfaceC8242c.mo31599x2();
        }
    }

    /* renamed from: k */
    public final void m31595k(ImageView imageView) {
        this.f26938k.removeCallbacksAndMessages(null);
        InterfaceC8242c interfaceC8242c = this.f26936i;
        if (interfaceC8242c != null) {
            interfaceC8242c.mo31598s3(imageView, this.f26937j);
        }
    }

    /* renamed from: l */
    public final void m31596l() {
        this.f26932e.setText("跳过");
    }

    public void setData(C8214Ad promotion) throws Resources.NotFoundException {
        this.f26937j = promotion;
        if (promotion == null || promotion.getSplashImageList((Activity) getContext()).isEmpty()) {
            m31594j();
            return;
        }
        this.f26938k.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.activity.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f26974a.f26931d.setVisibility(0);
            }
        }, 300L);
        this.f26933f.clear();
        this.f26933f.addAll(promotion.getSplashImageList((Activity) getContext()));
        this.f26934g.clear();
        for (int i11 = 0; i11 < this.f26933f.size(); i11++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f26934g.add(imageView);
        }
        this.f26929b.notifyDataSetChanged();
        this.f26928a.setOffscreenPageLimit(this.f26933f.size());
        this.f26930c.setViewPager(this.f26928a);
        if (this.f26933f.size() > 1) {
            this.f26930c.setVisibility(0);
            m31596l();
        } else {
            this.f26930c.setVisibility(8);
            setJumpOverButton((promotion.getExpire() <= System.currentTimeMillis() || promotion.getDuration() <= 0) ? 3 : (int) (promotion.getDuration() / 1000));
        }
    }

    public void setPromotionCallback(InterfaceC8242c callback) {
        this.f26936i = callback;
    }

    public PromotionView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) throws Resources.NotFoundException {
        super(context, attrs, defStyleAttr);
        this.f26938k = new Handler();
        this.f26939l = new C8240a();
        m31592h();
        m31593i();
    }

    /* renamed from: i */
    public final void m31593i() throws Resources.NotFoundException {
        View viewInflate = View.inflate(getContext(), C8207R.layout.activity_promotion, this);
        this.f26928a = (ViewPager) viewInflate.findViewById(C8207R.id.vp_promotion);
        this.f26930c = (PageIndicatorView) viewInflate.findViewById(C8207R.id.page_indicator);
        this.f26931d = viewInflate.findViewById(C8207R.id.jump_view);
        this.f26932e = (TextView) viewInflate.findViewById(C8207R.id.btn_jump);
        this.f26931d.setOnClickListener(this);
        C8241b c8241b = new C8241b(this, getContext(), this.f26934g, this.f26933f, null);
        this.f26929b = c8241b;
        this.f26928a.setAdapter(c8241b);
        this.f26930c.setVisibility(8);
        this.f26931d.setVisibility(4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f26931d) {
            m31594j();
            m31591g();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
