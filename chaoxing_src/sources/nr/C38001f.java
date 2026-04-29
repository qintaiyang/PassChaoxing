package nr;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5573e;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.reminder.C23932R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nr.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38001f {
    /* renamed from: a */
    public static void m156516a(Context context, ImageView imageView, String str) {
        if (!(imageView.getTag() instanceof InterfaceC5573e)) {
            imageView.setTag(null);
        }
        try {
            ComponentCallbacks2C5403c.m17354E(context).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16002b).mo18336x0(C23932R.drawable.reminder_default_image).mo18337y(C23932R.drawable.reminder_default_image).mo18332v0(C6515e.m23597b(C6515e.m23600e(context)).getWidth())).load(str).m17547m1(imageView);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
