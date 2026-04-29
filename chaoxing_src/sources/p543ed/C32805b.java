package p543ed;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.ime.composition.CompositionView;
import p574fd.C33041a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ed.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C32805b extends PopupWindow {

    /* renamed from: a */
    public CompositionView f126444a;

    /* renamed from: a */
    public void m133384a(String str) {
        this.f126444a.setPinyin(str);
    }

    public C32805b(Context context) {
        super(context);
        setBackgroundDrawable(null);
        setClippingEnabled(false);
        setInputMethodMode(2);
        if (Build.VERSION.SDK_INT >= 23) {
            setWindowLayoutType(1003);
        }
        setWidth(-1);
        setHeight(-2);
        View viewInflate = LayoutInflater.from(context).inflate(C7611R.layout.cinput_popup_view_composition, (ViewGroup) null);
        setContentView(viewInflate);
        CompositionView compositionView = (CompositionView) viewInflate.findViewById(C7611R.id.composition);
        this.f126444a = compositionView;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) compositionView.getLayoutParams();
        layoutParams.height = C33041a.m134259b(context);
        this.f126444a.setLayoutParams(layoutParams);
    }
}
