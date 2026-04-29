package com.chaoxing.mobile.webapp.p260ui;

import android.content.Context;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.core.C6759c;
import com.chaoxing.library.floatwindow.C8161a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33961g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ReadSubjectFloatView extends FrameLayout {

    /* renamed from: a */
    public WindowManager f85962a;

    /* renamed from: b */
    public View f85963b;

    /* renamed from: c */
    public RoundedImageView f85964c;

    /* renamed from: d */
    public GestureDetector f85965d;

    /* renamed from: e */
    public View f85966e;

    /* renamed from: f */
    public RoundedImageView f85967f;

    /* renamed from: g */
    public View f85968g;

    /* renamed from: h */
    public FrameLayout f85969h;

    /* renamed from: i */
    public GestureDetector f85970i;

    /* renamed from: j */
    public int f85971j;

    /* renamed from: k */
    public int f85972k;

    /* renamed from: l */
    public Handler f85973l;

    /* renamed from: m */
    public C8161a f85974m;

    /* renamed from: n */
    public View.OnTouchListener f85975n;

    /* renamed from: o */
    public Runnable f85976o;

    /* renamed from: p */
    public GestureDetector.OnGestureListener f85977p;

    /* renamed from: q */
    public GestureDetector.OnGestureListener f85978q;

    /* renamed from: r */
    public InterfaceC23314f f85979r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$a */
    public class ViewOnTouchListenerC23309a implements View.OnTouchListener {
        public ViewOnTouchListenerC23309a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            return ReadSubjectFloatView.this.f85970i.onTouchEvent(event);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$b */
    public class ViewOnTouchListenerC23310b implements View.OnTouchListener {
        public ViewOnTouchListenerC23310b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && ReadSubjectFloatView.this.f85966e.getVisibility() == 0) {
                ReadSubjectFloatView.this.f85973l.postDelayed(ReadSubjectFloatView.this.f85976o, 3000L);
            }
            return ReadSubjectFloatView.this.f85965d.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$c */
    public class RunnableC23311c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC23311c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ReadSubjectFloatView.this.isAttachedToWindow()) {
                ReadSubjectFloatView.this.m93421s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$d */
    public class C23312d extends GestureDetector.SimpleOnGestureListener {
        public C23312d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            ReadSubjectFloatView.this.m93421s();
            return super.onDown(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$e */
    public class C23313e extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f85983a;

        /* renamed from: b */
        public int f85984b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            ReadSubjectFloatView.this.f85963b.getLocationOnScreen(iArr);
            this.f85983a = iArr[0];
            this.f85984b = iArr[1];
            return true;
        }

        public C23313e() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            ReadSubjectFloatView.this.f85973l.removeCallbacks(ReadSubjectFloatView.this.f85976o);
            ReadSubjectFloatView.this.f85964c.setVisibility(8);
            ReadSubjectFloatView.this.f85966e.setVisibility(0);
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = e22.getRawY() - e12.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ReadSubjectFloatView.this.f85963b.getLayoutParams();
            layoutParams.x = (int) (this.f85983a + rawX);
            layoutParams.y = (int) (this.f85984b + rawY);
            ReadSubjectFloatView.this.f85962a.updateViewLayout(ReadSubjectFloatView.this.f85963b, layoutParams);
            ReadSubjectFloatView.this.f85974m.m31291c();
            return super.onScroll(e12, e22, distanceX, distanceY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (ReadSubjectFloatView.this.f85964c.getVisibility() == 0) {
                if (ReadSubjectFloatView.this.f85979r == null) {
                    return true;
                }
                ReadSubjectFloatView.this.f85979r.onClick();
                return true;
            }
            RectF ivLogo2Rectf = ReadSubjectFloatView.this.getIvLogo2Rectf();
            RectF ivCloseRectf = ReadSubjectFloatView.this.getIvCloseRectf();
            if (ivLogo2Rectf.contains(e11.getX(), e11.getY())) {
                if (ReadSubjectFloatView.this.f85979r != null) {
                    ReadSubjectFloatView.this.f85979r.onClick();
                }
                ReadSubjectFloatView.this.m93427z();
                ReadSubjectController.m91825h().m91830g();
                return true;
            }
            if (!ivCloseRectf.contains(e11.getX(), e11.getY())) {
                return true;
            }
            ReadSubjectFloatView.this.m93427z();
            ReadSubjectController.m91825h().m91830g();
            ReadSubjectController.m91829n(C6759c.m24570a(), "", "", false);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            super.onLongPress(e11);
            ReadSubjectFloatView.this.f85973l.removeCallbacks(ReadSubjectFloatView.this.f85976o);
            ReadSubjectFloatView.this.m93420r();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.ui.ReadSubjectFloatView$f */
    public interface InterfaceC23314f {
        void onClick();
    }

    public ReadSubjectFloatView(@NonNull Context context) {
        super(context);
        this.f85973l = new Handler();
        this.f85975n = new ViewOnTouchListenerC23310b();
        this.f85976o = new RunnableC23311c();
        this.f85977p = new C23312d();
        this.f85978q = new C23313e();
        m93423v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getIvCloseRectf() {
        int[] iArr = new int[2];
        this.f85968g.getLocationInWindow(iArr);
        int i11 = iArr[1];
        return new RectF(iArr[0], i11, r0 + this.f85968g.getWidth(), i11 + this.f85968g.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getIvLogo2Rectf() {
        int[] iArr = new int[2];
        this.f85967f.getLocationInWindow(iArr);
        int i11 = iArr[1];
        return new RectF(iArr[0], i11, r0 + this.f85967f.getWidth(), i11 + this.f85967f.getHeight());
    }

    /* renamed from: p */
    public final void m93418p() {
        int[] iArr = new int[2];
        this.f85963b.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 40, 1);
        layoutParams.gravity = 51;
        layoutParams.x = i11;
        layoutParams.y = i12 - (this.f85963b.getHeight() / 2);
        this.f85962a.addView(this, layoutParams);
    }

    /* renamed from: B */
    public void m93417B() {
        this.f85963b.setVisibility(0);
    }

    public InterfaceC23314f getOnClickListener() {
        return this.f85979r;
    }

    /* renamed from: q */
    public final void m93419q() {
        this.f85969h = new FrameLayout(C6759c.m24570a());
        this.f85970i = new GestureDetector(getContext(), this.f85977p);
        this.f85969h.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f85969h.setClickable(false);
        this.f85969h.setOnTouchListener(new ViewOnTouchListenerC23309a());
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 40, 1);
        layoutParams.gravity = 51;
        this.f85962a.addView(this.f85969h, layoutParams);
    }

    /* renamed from: r */
    public final void m93420r() {
        this.f85964c.setVisibility(8);
        this.f85966e.setVisibility(0);
        m93426y();
        m93419q();
        m93418p();
    }

    /* renamed from: s */
    public final void m93421s() {
        this.f85964c.setVisibility(0);
        this.f85966e.setVisibility(8);
        m93427z();
    }

    public void setOnClickListener(InterfaceC23314f mOnClickListener) {
        this.f85979r = mOnClickListener;
    }

    /* renamed from: u */
    public void m93422u() {
        this.f85963b.setVisibility(8);
    }

    /* renamed from: w */
    public boolean m93424w() {
        return this.f85963b.getVisibility() == 0;
    }

    /* renamed from: x */
    public boolean m93425x() {
        return this.f85963b.getVisibility() == 0;
    }

    /* renamed from: y */
    public void m93426y() {
        this.f85974m.m31298j();
        this.f85962a.removeView(this);
    }

    /* renamed from: z */
    public final void m93427z() {
        FrameLayout frameLayout = this.f85969h;
        if (frameLayout != null) {
            this.f85962a.removeView(frameLayout);
            this.f85969h = null;
        }
    }

    /* renamed from: t */
    public static int m93415t(Context context, float dp2) {
        return (int) TypedValue.applyDimension(1, dp2, context.getResources().getDisplayMetrics());
    }

    /* renamed from: A */
    public void m93416A() {
        int i11;
        this.f85962a = (WindowManager) getContext().getSystemService("window");
        if (Build.VERSION.SDK_INT < 26) {
            i11 = 2002;
        } else {
            i11 = 2038;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, i11, 40, 1);
        layoutParams.gravity = 51;
        Point point = new Point();
        this.f85962a.getDefaultDisplay().getSize(point);
        int i12 = point.x;
        int i13 = point.y;
        this.f85963b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = this.f85963b.getMeasuredWidth();
        int measuredHeight = this.f85963b.getMeasuredHeight();
        layoutParams.x = (i12 - measuredWidth) - C33961g.m137143a(getContext(), 15.0f);
        layoutParams.y = (i13 - measuredHeight) - C33961g.m137143a(getContext(), 110.0f);
        this.f85962a.addView(this, layoutParams);
        this.f85963b.setVisibility(8);
        C8161a c8161a = new C8161a(this.f85962a, this);
        this.f85974m = c8161a;
        c8161a.m31294f();
    }

    public void setLogo(String url) {
        if (!C26117w.m106867s(url)) {
            C26119y.m106942q(getContext(), url, this.f85964c, C8207R.drawable.img_default_float);
            C26119y.m106942q(getContext(), url, this.f85967f, C8207R.drawable.img_default_float);
        } else {
            this.f85964c.setImageResource(C8207R.drawable.img_default_float);
            this.f85967f.setImageResource(C8207R.drawable.img_default_float);
        }
    }

    /* renamed from: v */
    public final void m93423v() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.view_read_subject_float, (ViewGroup) this, true);
        this.f85963b = viewInflate;
        this.f85964c = (RoundedImageView) viewInflate.findViewById(C8207R.id.ivLogo);
        this.f85966e = this.f85963b.findViewById(C8207R.id.rlLongClickView);
        this.f85967f = (RoundedImageView) this.f85963b.findViewById(C8207R.id.ivLogo2);
        this.f85968g = this.f85963b.findViewById(C8207R.id.ivClose);
        this.f85963b.setOnTouchListener(this.f85975n);
        this.f85966e.setVisibility(8);
        this.f85965d = new GestureDetector(getContext(), this.f85978q);
        this.f85971j = getContext().getResources().getDisplayMetrics().widthPixels;
        this.f85972k = getContext().getResources().getDisplayMetrics().heightPixels;
    }

    public ReadSubjectFloatView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f85973l = new Handler();
        this.f85975n = new ViewOnTouchListenerC23310b();
        this.f85976o = new RunnableC23311c();
        this.f85977p = new C23312d();
        this.f85978q = new C23313e();
        m93423v();
    }

    public ReadSubjectFloatView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f85973l = new Handler();
        this.f85975n = new ViewOnTouchListenerC23310b();
        this.f85976o = new RunnableC23311c();
        this.f85977p = new C23312d();
        this.f85978q = new C23313e();
        m93423v();
    }
}
