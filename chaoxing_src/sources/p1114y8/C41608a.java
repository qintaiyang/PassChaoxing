package p1114y8;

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
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicommon.utils.C5660e;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41608a extends FrameLayout {

    /* renamed from: a */
    public View f151043a;

    /* renamed from: b */
    public ImageView f151044b;

    /* renamed from: c */
    public WindowManager f151045c;

    /* renamed from: d */
    public WindowManager.LayoutParams f151046d;

    /* renamed from: e */
    public GestureDetector f151047e;

    /* renamed from: f */
    public c f151048f;

    /* renamed from: g */
    public final View.OnTouchListener f151049g;

    /* renamed from: h */
    public final GestureDetector.OnGestureListener f151050h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$a */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return C41608a.this.f151047e.onTouchEvent(motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$b */
    public class b extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f151052a;

        /* renamed from: b */
        public int f151053b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            int[] iArr = new int[2];
            C41608a.this.f151043a.getLocationOnScreen(iArr);
            this.f151052a = iArr[0];
            this.f151053b = iArr[1];
            return super.onDown(motionEvent);
        }

        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (C41608a.this.f151048f == null) {
                return true;
            }
            C41608a.this.f151048f.onClick();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
            float rawY = motionEvent2.getRawY() - motionEvent.getRawY();
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) C41608a.this.f151043a.getLayoutParams();
            layoutParams.x = (int) (this.f151052a + rawX);
            layoutParams.y = (int) (this.f151053b + rawY);
            C41608a.this.f151045c.updateViewLayout(C41608a.this.f151043a, layoutParams);
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: y8.a$c */
    public interface c {
        void onClick();
    }

    public C41608a(@NonNull Context context) {
        super(context);
        this.f151049g = new a();
        this.f151050h = new b();
        m168481i();
    }

    /* renamed from: e */
    public int[] m168477e() {
        View view = this.f151043a;
        if (view == null) {
            return null;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        return new int[]{layoutParams.x, layoutParams.y};
    }

    /* renamed from: f */
    public Size m168478f() {
        View view = this.f151043a;
        if (view != null) {
            return new Size(view.getMeasuredWidth(), this.f151043a.getMeasuredHeight());
        }
        return null;
    }

    /* renamed from: g */
    public final int[] m168479g(int i11, int i12) {
        Point point = new Point();
        this.f151045c.getDefaultDisplay().getSize(point);
        int i13 = point.x;
        int i14 = point.y;
        return new int[]{i13 - i11, ((i14 - i12) - C5660e.m18816c(getContext())) - ((int) C5659d.m18810a(getContext(), 100.0f))};
    }

    /* renamed from: h */
    public void m168480h() {
        try {
            this.f151046d = (WindowManager.LayoutParams) this.f151043a.getLayoutParams();
            this.f151043a.setVisibility(8);
            if (isAttachedToWindow()) {
                this.f151045c.removeView(this);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j */
    public boolean m168482j() {
        return this.f151043a.getVisibility() == 0;
    }

    /* renamed from: k */
    public void m168483k() {
        try {
            this.f151045c.removeView(this);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: l */
    public void m168484l(c cVar) {
        this.f151048f = cVar;
    }

    /* renamed from: m */
    public void m168485m(int i11) {
        this.f151044b.setImageResource(i11 == 0 ? C5947R.drawable.cxai_ic_profile : C5947R.drawable.cxai_ic_profile2);
    }

    /* renamed from: o */
    public void m168487o() {
        try {
            if (this.f151046d != null && !isAttachedToWindow()) {
                this.f151045c.addView(this, this.f151046d);
            }
            this.f151043a.setVisibility(0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: p */
    public void m168488p(int i11) {
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.f151043a.getLayoutParams();
        layoutParams.y = i11;
        this.f151045c.updateViewLayout(this.f151043a, layoutParams);
    }

    /* renamed from: i */
    public final void m168481i() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C5947R.layout.cxai_view_logo_float_window, (ViewGroup) this, true);
        this.f151043a = viewInflate;
        viewInflate.setOnTouchListener(this.f151049g);
        this.f151044b = (ImageView) this.f151043a.findViewById(C5947R.id.iv_profile);
        this.f151047e = new GestureDetector(getContext(), this.f151050h);
        m168485m(0);
    }

    /* renamed from: n */
    public void m168486n() {
        this.f151045c = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 1000, 40, 1);
        layoutParams.gravity = 51;
        this.f151043a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int[] iArrM168479g = m168479g(this.f151043a.getMeasuredWidth(), this.f151043a.getMeasuredHeight());
        layoutParams.x = iArrM168479g[0];
        layoutParams.y = iArrM168479g[1];
        this.f151045c.addView(this, layoutParams);
    }

    public C41608a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f151049g = new a();
        this.f151050h = new b();
        m168481i();
    }

    public C41608a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f151049g = new a();
        this.f151050h = new b();
        m168481i();
    }
}
