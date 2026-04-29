package p539e8;

import android.app.Application;
import com.chaoxing.aivoiceui.C5947R;
import p006a5.C0092b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e8.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C32738a {

    /* renamed from: a */
    public static final int f126325a = 100;

    /* renamed from: b */
    public static final int f126326b = 102;

    /* renamed from: c */
    public static final int f126327c = 103;

    /* renamed from: d */
    public static final int f126328d = 104;

    /* renamed from: a */
    public static String m133139a(int i11) {
        Application applicationM385g = C0092b.m378f().m385g();
        switch (i11) {
            case 100:
                return applicationM385g.getString(C5947R.string.cxai_load_agent_list_failed);
            case 101:
            default:
                return "";
            case 102:
                return applicationM385g.getString(C5947R.string.cxai_no_agent_available);
            case 103:
                return applicationM385g.getString(C5947R.string.cxai_create_agent_conversation_failed);
            case 104:
                return applicationM385g.getString(C5947R.string.cxai_load_agent_info_failed);
        }
    }
}
