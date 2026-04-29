package p043b7;

import android.content.Context;
import android.net.Uri;
import android.util.Size;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import p599g7.C33265d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2890a implements C33265d.a {
    @Override // p599g7.C33265d.a
    /* renamed from: a */
    public void mo4007a(String str, Uri uri, Size size) {
        MessageImageInfo messageImageInfo = new MessageImageInfo();
        messageImageInfo.setUri(uri.toString());
        messageImageInfo.setWidth(size.getWidth());
        messageImageInfo.setHeight(size.getHeight());
        MessageCenter.m19324q().m19338v(AiAssistMessage.m19413w0(str, messageImageInfo));
    }

    @Override // p599g7.C33265d.a
    /* renamed from: b */
    public void mo4008b(Context context, Uri uri) {
        C5993c.m20588a().mo4019k(context, uri);
    }
}
