package p1097xs;

import com.squareup.moshi.InterfaceC30153g;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import p1133ys.C41761b;
import p1133ys.C41762c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xs.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41472d implements InterfaceC41469a<C41762c, String> {

    /* renamed from: a */
    public static final String f150790a = "UTF-8";

    @Override // p1097xs.InterfaceC41469a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String mo167859b(C41762c c41762c) {
        if (c41762c == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c41762c.m168872b().m168868b());
        sb2.append("\n");
        if (c41762c.m168874d() != null) {
            for (C41761b c41761b : c41762c.m168874d()) {
                sb2.append(c41761b.m168869a());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(c41761b.m168870b());
                sb2.append("\n");
            }
        }
        sb2.append("\n");
        if (c41762c.m168871a() != null) {
            sb2.append(c41762c.m168871a());
        }
        sb2.append(InterfaceC30153g.f114645I);
        return new String(sb2.toString().getBytes(Charset.forName("UTF-8")));
    }
}
