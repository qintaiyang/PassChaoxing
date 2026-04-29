package p875q6;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import p1101xw.InterfaceC41491c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q6.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39224b {

    /* renamed from: a */
    @InterfaceC41491c("product")
    public String f142521a;

    /* renamed from: b */
    @InterfaceC41491c("rebot_id")
    public String f142522b;

    /* renamed from: c */
    @InterfaceC41491c("app_infos")
    public List<a> f142523c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: q6.b$a */
    public static class a {

        /* renamed from: a */
        @InterfaceC41491c("app_name")
        public String f142524a;

        /* renamed from: b */
        @InterfaceC41491c("app_description")
        public String f142525b;

        /* renamed from: c */
        @InterfaceC41491c("intentions")
        public List<C42280a> f142526c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: q6.b$a$a, reason: collision with other inner class name */
        public static class C42280a {

            /* renamed from: a */
            @InterfaceC41491c("intent_description")
            public String f142527a;

            /* renamed from: b */
            @InterfaceC41491c("intent_name")
            public String f142528b;

            /* renamed from: c */
            @InterfaceC41491c("url")
            public String f142529c;

            /* renamed from: d */
            @InterfaceC41491c("slots")
            public List<b> f142530d;

            /* renamed from: e */
            @InterfaceC41491c("params")
            public List<C42281a> f142531e;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: q6.b$a$a$a, reason: collision with other inner class name */
            public static class C42281a {

                /* renamed from: a */
                @InterfaceC41491c(RemoteMessageConst.MessageBody.PARAM)
                public String f142532a;

                /* renamed from: b */
                @InterfaceC41491c("param_default")
                public String f142533b;

                /* renamed from: c */
                @InterfaceC41491c("param_required")
                public String f142534c;

                /* renamed from: d */
                public String f142535d;
            }

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: q6.b$a$a$b */
            public static class b {

                /* renamed from: a */
                @InterfaceC41491c("slot_name")
                public String f142536a;

                /* renamed from: b */
                @InterfaceC41491c("slot_description")
                public String f142537b;

                /* renamed from: c */
                @InterfaceC41491c("weight")
                public Integer f142538c;

                /* renamed from: d */
                @InterfaceC41491c("interface_param")
                public String f142539d;
            }
        }
    }
}
