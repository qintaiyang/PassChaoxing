package p406y8;

import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.util.Size;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicommon.utils.C5134e;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7831a extends FrameLayout {

    /* renamed from: a */
    public View f24287a;

    /* renamed from: b */
    public ImageView f24288b;

    /* renamed from: c */
    public WindowManager f24289c;

    /* renamed from: d */
    public WindowManager.LayoutParams f24290d;

    /* renamed from: e */
    public GestureDetector f24291e;

    /* renamed from: f */
    public c f24292f;

    /* renamed from: g */
    public final View.OnTouchListener f24293g;

    /* renamed from: h */
    public final GestureDetector.OnGestureListener f24294h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C7831a.this.f24291e.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$b */
    public class b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f24296a;

        /* renamed from: b */
        public int f24297b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            C7831a.this.f24287a.getLocationOnScreen(iArr);
            this.f24296a = iArr[0];
            this.f24297b = iArr[1];
            return super.onDown(motionEvent);
        }

        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (C7831a.this.f24292f == null) {
                return true;
            }
            C7831a.this.f24292f.onClick();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) C7831a.this.f24287a.getLayoutParams();
            layoutParams.x = (int) (this.f24296a + rawX);
            layoutParams.y = (int) (this.f24297b + rawY);
            C7831a.this.f24289c.updateViewLayout(C7831a.this.f24287a, layoutParams);
            return super.onScroll(motionEvent, motionEvent2, f10, f11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$c */
    public interface c {
        void onClick();
    }

    public C7831a(@NonNull Context context) {
        super(context);
        this.f24293g = new a();
        this.f24294h = new b();
        m25846i();
    }

    /* renamed from: e */
    public int[] m25842e() {
        View view = this.f24287a;
        if (view == null) {
            return null;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        return new int[]{layoutParams.x, layoutParams.y};
    }

    /* renamed from: f */
    public Size m25843f() {
        View view = this.f24287a;
        if (view != null) {
            return new Size(view.getMeasuredWidth(), this.f24287a.getMeasuredHeight());
        }
        return null;
    }

    /* renamed from: g */
    public final int[] m25844g(int i9, int i10) {
        Point point = new Point();
        this.f24289c.getDefaultDisplay().getSize(point);
        int i11 = point.x;
        int i12 = point.y;
        return new int[]{i11 - i9, ((i12 - i10) - C5134e.m15546c(getContext())) - ((int) C5133d.m15540a(getContext(), 100.0f))};
    }

    /* renamed from: h */
    public void m25845h() {
        try {
            this.f24290d = (WindowManager.LayoutParams) this.f24287a.getLayoutParams();
            this.f24287a.setVisibility(8);
            if (isAttachedToWindow()) {
                this.f24289c.removeView(this);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: j */
    public boolean m25847j() {
        return this.f24287a.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m25848k() {
        try {
            this.f24289c.removeView(this);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m25849l(c cVar) {
        this.f24292f = cVar;
    }

    /* renamed from: m */
    public void m25850m(int i9) {
        this.f24288b.setImageResource(i9 == 0 ? C5421R.drawable.cxai_ic_profile : C5421R.drawable.cxai_ic_profile2);
    }

    /* renamed from: o */
    public void m25852o() {
        try {
            if (this.f24290d != null && !isAttachedToWindow()) {
                this.f24289c.addView(this, this.f24290d);
            }
            this.f24287a.setVisibility(0);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* renamed from: p */
    public void m25853p(int i9) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.f24287a.getLayoutParams();
        layoutParams.y = i9;
        this.f24289c.updateViewLayout(this.f24287a, layoutParams);
    }

    /* renamed from: i */
    public final void m25846i() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5421R.layout.cxai_view_logo_float_window, (ViewGroup) this, true);
        this.f24287a = viewInflate;
        viewInflate.setOnTouchListener(this.f24293g);
        this.f24288b = (ImageView) this.f24287a.findViewById(C5421R.id.iv_profile);
        this.f24291e = new GestureDetector(getContext(), this.f24294h);
        m25850m(0);
    }

    /* renamed from: n */
    public void m25851n() {
        this.f24289c = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 1000, 40, 1);
        layoutParams.gravity = 51;
        this.f24287a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int[] iArrM25844g = m25844g(this.f24287a.getMeasuredWidth(), this.f24287a.getMeasuredHeight());
        layoutParams.x = iArrM25844g[0];
        layoutParams.y = iArrM25844g[1];
        this.f24289c.addView(this, layoutParams);
    }

    public C7831a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f24293g = new a();
        this.f24294h = new b();
        m25846i();
    }

    public C7831a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f24293g = new a();
        this.f24294h = new b();
        m25846i();
    }
}
