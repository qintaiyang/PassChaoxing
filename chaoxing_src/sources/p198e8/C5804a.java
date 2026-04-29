package p198e8;

import a5.b;
import android.app.Application;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5804a {

    /* renamed from: a */
    public static final int f18219a = 100;

    /* renamed from: b */
    public static final int f18220b = 102;

    /* renamed from: c */
    public static final int f18221c = 103;

    /* renamed from: d */
    public static final int f18222d = 104;

    /* renamed from: a */
    public static String m19555a(int i9) {
        Application applicationG = b.f().g();
        switch (i9) {
            case 100:
                return applicationG.getString(C5421R.string.cxai_load_agent_list_failed);
            case 101:
            default:
                return "";
            case 102:
                return applicationG.getString(C5421R.string.cxai_no_agent_available);
            case 103:
                return applicationG.getString(C5421R.string.cxai_create_agent_conversation_failed);
            case 104:
                return applicationG.getString(C5421R.string.cxai_load_agent_info_failed);
        }
    }
}
