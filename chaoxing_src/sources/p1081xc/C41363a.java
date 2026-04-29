package p1081xc;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.imageeditlibrary.C7489R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xc.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41363a extends PopupWindow {

    /* renamed from: a */
    public Context f150343a;

    /* renamed from: b */
    public FrameLayout f150344b;

    /* renamed from: c */
    public TextView f150345c;

    /* renamed from: a */
    public final void m167461a() {
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable(0));
    }

    /* renamed from: b */
    public final void m167462b(View view) {
        this.f150344b = (FrameLayout) view.findViewById(C7489R.id.fl_container);
        this.f150345c = (TextView) view.findViewById(C7489R.id.tv_alpha_percent);
    }

    /* renamed from: c */
    public void m167463c(View view, int i11, int i12, int i13) {
        this.f150345c.setText(String.valueOf(i11));
        this.f150344b.measure(0, 0);
        showAtLocation(view, 51, i12 - (this.f150344b.getMeasuredWidth() / 2), i13 - this.f150345c.getMeasuredHeight());
    }

    /* renamed from: d */
    public void m167464d(int i11, int i12, int i13) {
        this.f150345c.setText(String.valueOf(i11));
        update(i12 - (this.f150344b.getMeasuredWidth() / 2), i13 - this.f150345c.getMeasuredHeight(), getWidth(), getHeight());
    }

    public C41363a(Context context) {
        super(context);
        this.f150343a = context;
        View viewInflate = LayoutInflater.from(context).inflate(C7489R.layout.image_edit_watermark_view_alpha_popup_window, (ViewGroup) null);
        setContentView(viewInflate);
        m167461a();
        m167462b(viewInflate);
    }
}
