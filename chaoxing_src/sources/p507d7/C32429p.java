package p507d7;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.utils.C5664i;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aivoiceui.C5947R;
import p006a5.C0092b;
import p1038w4.C41127j;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d7.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32429p {
    /* renamed from: a */
    public static /* synthetic */ void m132068a(AbstractC40454m abstractC40454m, Uri uri, Context context, Bitmap bitmap) {
        abstractC40454m.m164453S(uri, false);
        MessageCenter.m19324q().m19329E(abstractC40454m, new MessageSetting());
        if (bitmap == null) {
            C5664i.m18856j(context, C5947R.string.cxai_save_failed).m18874s();
        } else {
            C41127j.m166307s(context, bitmap);
            C5664i.m18856j(context, C5947R.string.cxai_save_success).m18874s();
        }
    }

    /* renamed from: b */
    public static void m132069b(final AbstractC40454m abstractC40454m, final Uri uri) {
        if (!abstractC40454m.m164441C(uri)) {
            abstractC40454m.m164453S(uri, true);
            MessageCenter.m19324q().m19329E(abstractC40454m, new MessageSetting());
        }
        final Application applicationM385g = C0092b.m378f().m385g();
        C32434u.m132074e(applicationM385g, uri).observeForever(new Observer() { // from class: d7.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C32429p.m132068a(abstractC40454m, uri, applicationM385g, (Bitmap) obj);
            }
        });
    }
}
