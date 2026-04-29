package p185d7;

import a5.b;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.utils.C5138i;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.C5421R;
import p363u5.AbstractC7384m;
import p382w4.C7687j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5718p {
    /* renamed from: a */
    public static /* synthetic */ void m19233a(AbstractC7384m abstractC7384m, Uri uri, Context context, Bitmap bitmap) {
        abstractC7384m.m24675S(uri, false);
        MessageCenter.m16064q().m16069E(abstractC7384m, new MessageSetting());
        if (bitmap == null) {
            C5138i.m15596j(context, C5421R.string.cxai_save_failed).m15614s();
        } else {
            C7687j.m25164s(context, bitmap);
            C5138i.m15596j(context, C5421R.string.cxai_save_success).m15614s();
        }
    }

    /* renamed from: b */
    public static void m19234b(final AbstractC7384m abstractC7384m, final Uri uri) {
        if (!abstractC7384m.m24663C(uri)) {
            abstractC7384m.m24675S(uri, true);
            MessageCenter.m16064q().m16069E(abstractC7384m, new MessageSetting());
        }
        final Application applicationG = b.f().g();
        C5723u.m19239e(applicationG, uri).observeForever(new Observer() { // from class: d7.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C5718p.m19233a(abstractC7384m, uri, applicationG, (Bitmap) obj);
            }
        });
    }
}
