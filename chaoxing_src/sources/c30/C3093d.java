package c30;

import android.content.Context;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.component.view.CircleProgressView;
import com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b;
import com.toofifi.mobile.p456ui.adapter.utils.C30683c;
import java.util.List;
import t20.C40136g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c30.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3093d extends AbstractC30682b<C40136g> {

    /* renamed from: d */
    public CircleProgressView f3636d;

    /* renamed from: e */
    public a f3637e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c30.d$a */
    public interface a {
    }

    @Override // com.toofifi.mobile.p456ui.adapter.utils.AbstractC30682b
    /* renamed from: a */
    public void mo5010a(C30683c c30683c, C40136g c40136g) {
        int i11;
        int i12;
        C40136g c40136g2 = c40136g;
        if (this.f3636d == null && c30683c.m124412a() == 1) {
            this.f3636d = (CircleProgressView) c30683c.m124414c(C30454R.id.circleProgressbar);
        }
        if (c40136g2.f146288c) {
            i11 = C30454R.id.item_bg_imageView;
            i12 = C30454R.drawable.function_item_bg_focus;
        } else {
            i11 = C30454R.id.item_bg_imageView;
            i12 = C30454R.drawable.function_item_bg;
        }
        c30683c.m124415d(i11, i12);
        c30683c.m124415d(C30454R.id.item_function_imageView, c40136g2.f146287b);
        c30683c.m124418h(C30454R.id.item_function_textView, c40136g2.f146286a);
        c30683c.m124413b().setOnClickListener(new ViewOnClickListenerC3092c(this, c40136g2));
    }

    /* renamed from: c */
    public void m5015c(int i11) {
        CircleProgressView circleProgressView = this.f3636d;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(i11);
        }
    }

    /* renamed from: d */
    public void m5016d(a aVar) {
        this.f3637e = aVar;
    }

    /* renamed from: e */
    public void m5017e(int i11) {
        CircleProgressView circleProgressView = this.f3636d;
        if (circleProgressView != null) {
            circleProgressView.setMaxProgress(i11);
        }
    }

    /* renamed from: f */
    public void m5018f(int i11) {
        CircleProgressView circleProgressView = this.f3636d;
        if (circleProgressView != null) {
            circleProgressView.setProgress(i11);
        }
    }

    public C3093d(Context context, List<C40136g> list, int i11) {
        super(context.getApplicationContext(), list, i11);
    }
}
