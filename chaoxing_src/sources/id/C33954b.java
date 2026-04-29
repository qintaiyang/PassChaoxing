package id;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.input.C7611R;
import gd.C33337d;
import java.util.List;
import p1067wz.C41252a;
import p1152zc.C41923d;
import p574fd.C33041a;
import p682jd.C35137c;
import p682jd.C35138d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: id.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33954b extends PopupWindow {

    /* renamed from: h */
    public static final int f129414h = 30;

    /* renamed from: i */
    public static final float f129415i = 0.75f;

    /* renamed from: a */
    public LinearLayout f129416a;

    /* renamed from: b */
    public View f129417b;

    /* renamed from: c */
    public int f129418c;

    /* renamed from: d */
    public int f129419d;

    /* renamed from: e */
    public int f129420e;

    /* renamed from: f */
    public int f129421f;

    /* renamed from: g */
    public List<String> f129422g;

    /* renamed from: a */
    public static /* synthetic */ void m137100a(C33954b c33954b, int i11) {
        int[] iArr = new int[2];
        c33954b.f129416a.getLocationOnScreen(iArr);
        c33954b.f129420e = iArr[0];
        c33954b.f129417b.setTranslationX(c33954b.f129416a.getChildAt(i11).getX());
        c33954b.f129417b.setVisibility(0);
    }

    /* renamed from: c */
    public final TextView m137102c(Context context, String str, int i11, int i12) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setMaxLines(1);
        textView.setGravity(17);
        textView.setText(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, -1);
        layoutParams.leftMargin = i12;
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    /* renamed from: d */
    public C41252a m137103d() {
        int i11;
        List<String> list = this.f129422g;
        if (list == null || (i11 = this.f129418c) < 0 || i11 >= list.size()) {
            return null;
        }
        return C33337d.m135135n(this.f129422g.get(this.f129418c));
    }

    /* renamed from: f */
    public final void m137105f() {
        this.f129416a.removeAllViews();
        Context context = this.f129416a.getContext();
        int iM139326a = C35137c.m139326a(context, 30.0f);
        int iM139326a2 = C35137c.m139326a(context, 2.0f);
        int i11 = 0;
        while (i11 < this.f129422g.size()) {
            this.f129416a.addView(m137102c(context, this.f129422g.get(i11), iM139326a, i11 == 0 ? 0 : iM139326a2));
            i11++;
        }
        m137108i(this.f129418c);
    }

    /* renamed from: g */
    public final void m137106g(int i11) {
        int i12 = this.f129420e;
        if ((i11 < i12 && this.f129419d < i12) || (i11 > i12 + this.f129416a.getWidth() && this.f129419d > this.f129420e + this.f129416a.getWidth())) {
            this.f129419d = i11;
            return;
        }
        int i13 = i11 - this.f129419d;
        if (i13 < 0 && Math.abs(i13) > this.f129421f * 0.75f) {
            int iMax = Math.max(this.f129418c - 1, 0);
            m137108i(iMax);
            this.f129418c = iMax;
            this.f129419d = i11;
        }
        if (i13 <= 0 || Math.abs(i13) <= this.f129421f * 0.75f) {
            return;
        }
        int iMin = Math.min(this.f129418c + 1, this.f129416a.getChildCount() - 1);
        m137108i(iMin);
        this.f129418c = iMin;
        this.f129419d = i11;
    }

    /* renamed from: i */
    public final void m137108i(final int i11) {
        int childCount = this.f129416a.getChildCount();
        int i12 = 0;
        while (i12 < childCount) {
            TextView textView = (TextView) this.f129416a.getChildAt(i12);
            textView.setTextColor(i11 == i12 ? -1 : -16777216);
            textView.setSelected(i11 == i12);
            i12++;
        }
        this.f129416a.post(new Runnable() { // from class: id.a
            @Override // java.lang.Runnable
            public final void run() {
                C33954b.m137100a(this.f129412a, i11);
            }
        });
    }

    /* renamed from: j */
    public void m137109j(int i11) {
        if (this.f129419d == -1) {
            this.f129419d = i11;
        }
    }

    /* renamed from: k */
    public void m137110k(View view, C33337d c33337d) {
        if (c33337d == null) {
            return;
        }
        this.f129418c = c33337d.m135140f();
        this.f129422g = c33337d.m135142h();
        try {
            m137105f();
        } catch (Exception e11) {
            e = e11;
        }
        try {
            int[] iArrM137101b = m137101b(view.getContext(), c33337d.m135136b(), c33337d.m135137c(), c33337d.m135138d(), c33337d.m135139e(), c33337d.m135141g());
            showAtLocation(view, 0, iArrM137101b[0], iArrM137101b[1]);
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
        }
    }

    public C33954b(Context context) {
        super(context);
        this.f129419d = -1;
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        setWidth(-2);
        setHeight(-2);
        View viewInflate = LayoutInflater.from(context).inflate(C7611R.layout.cinput_popup_preview, (ViewGroup) null);
        setContentView(viewInflate);
        this.f129416a = (LinearLayout) viewInflate.findViewById(C7611R.id.ll_preview);
        this.f129417b = viewInflate.findViewById(C7611R.id.view_selected_bg);
        viewInflate.setBackground(C41923d.m169614b("bg_pop_preview.9.png"));
        this.f129417b.setBackground(C35138d.m139334e(C35137c.m139326a(context, 5.0f)).m139338b(-15042049));
        this.f129421f = C35137c.m139326a(context, 30.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f129417b.getLayoutParams();
        layoutParams.width = this.f129421f;
        this.f129417b.setLayoutParams(layoutParams);
    }

    /* renamed from: b */
    public final int[] m137101b(Context context, int i11, int i12, int i13, int i14, int i15) {
        int iM139329d = C35137c.m139329d(context);
        int iM139331f = C35137c.m139331f(context);
        int iM134260f = C33041a.m134260f();
        int iM134261g = C33041a.m134261g(context);
        View contentView = getContentView();
        contentView.measure(0, 0);
        int measuredWidth = contentView.getMeasuredWidth();
        int measuredHeight = contentView.getMeasuredHeight();
        int i16 = i14 + i12;
        int i17 = measuredWidth / 2;
        if (i16 - i17 >= 0) {
            i16 = (i16 + (i11 / 2)) - i17;
        }
        return new int[]{i16, ((((((iM139329d - iM134260f) + iM139331f) + iM134261g) + i15) + i13) - measuredHeight) - C35137c.m139326a(context, 9.0f)};
    }

    /* renamed from: e */
    public void m137104e() {
        dismiss();
        this.f129419d = -1;
        this.f129417b.setVisibility(8);
    }

    /* renamed from: h */
    public void m137107h(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return;
                }
            } else {
                m137106g((int) motionEvent.getRawX());
                return;
            }
        }
        m137104e();
    }
}
