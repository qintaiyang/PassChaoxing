package p020b7;

import android.content.Context;
import android.net.Uri;
import android.util.Size;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAssistMessage;
import com.chaoxing.aicore.persistent.message.model.MessageImageInfo;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import p219g7.C5915d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b7.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2608a implements C5915d.a {
    @Override // p219g7.C5915d.a
    /* renamed from: a */
    public void mo1970a(String str, Uri uri, Size size) {
        MessageImageInfo messageImageInfo = new MessageImageInfo();
        messageImageInfo.setUri(uri.toString());
        messageImageInfo.setWidth(size.getWidth());
        messageImageInfo.setHeight(size.getHeight());
        MessageCenter.m16064q().m16078v(AiAssistMessage.m16153w0(str, messageImageInfo));
    }

    @Override // p219g7.C5915d.a
    /* renamed from: b */
    public void mo1971b(Context context, Uri uri) {
        C5467c.m17329a().mo1982k(context, uri);
    }
}
