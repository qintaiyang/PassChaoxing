package a40;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import com.tencent.open.SocialConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a40.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0079d {

    /* renamed from: a */
    public static final String f249a = "￼";

    /* renamed from: b */
    public static final String f250b = " ";

    @NonNull
    /* renamed from: a */
    public static C0079d m283a() {
        return new C0079d();
    }

    @Nullable
    /* renamed from: b */
    public String m284b(@NonNull InterfaceC0081f interfaceC0081f) {
        String strName = interfaceC0081f.name();
        if (BrightRemindSetting.BRIGHT_REMIND.equals(strName)) {
            return "\n";
        }
        if (SocialConstants.PARAM_IMG_URL.equals(strName)) {
            String str = interfaceC0081f.mo302c().get("alt");
            if (str != null && str.length() != 0) {
                return str;
            }
            return f249a;
        }
        if ("iframe".equals(strName)) {
            return f250b;
        }
        return null;
    }
}
