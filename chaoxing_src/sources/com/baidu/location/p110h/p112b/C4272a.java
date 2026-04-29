package com.baidu.location.p110h.p112b;

import com.baidu.location.p110h.C4280i;
import java.io.File;

/* renamed from: com.baidu.location.h.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4272a {

    /* renamed from: com.baidu.location.h.b.a$a */
    public static class a {

        /* renamed from: a */
        public static final String f9977a;

        /* renamed from: b */
        public static final String f9978b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(C4280i.m10618g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("gps_checker");
            sb.append(str);
            sb.append("GPS_Checker_Model.m");
            f9977a = sb.toString();
            f9978b = C4280i.m10618g() + str + "locModel" + str + "gps_checker" + str;
        }
    }

    /* renamed from: com.baidu.location.h.b.a$b */
    public static class b {

        /* renamed from: a */
        public static final String f9979a;

        /* renamed from: b */
        private static final String f9980b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("indoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            f9980b = string;
            f9979a = C4280i.m10618g() + str + "locModel" + str + string + str;
        }
    }

    /* renamed from: com.baidu.location.h.b.a$c */
    public static class c {

        /* renamed from: a */
        public static final String f9981a;

        /* renamed from: b */
        public static final String f9982b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(C4280i.m10618g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("vdrModel");
            sb.append(str);
            sb.append("mobilenet_opt.nb");
            f9981a = sb.toString();
            f9982b = C4280i.m10618g() + str + "locModel" + str + "vdrModel" + str;
        }
    }

    /* renamed from: com.baidu.location.h.b.a$d */
    public static class d {

        /* renamed from: a */
        public static final String f9983a;

        /* renamed from: b */
        private static final String f9984b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append("outdoor");
            String str = File.separator;
            sb.append(str);
            sb.append("poiData");
            String string = sb.toString();
            f9984b = string;
            f9983a = C4280i.m10618g() + str + "locModel" + str + string + str;
        }
    }

    /* renamed from: com.baidu.location.h.b.a$e */
    public static class e {

        /* renamed from: a */
        public static final String f9985a;

        /* renamed from: b */
        public static final String f9986b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(C4280i.m10618g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("subway");
            sb.append(str);
            sb.append("State_Recognition_Model_Static.m");
            f9985a = sb.toString();
            f9986b = C4280i.m10618g() + str + "locModel" + str + "subway" + str;
        }
    }

    /* renamed from: com.baidu.location.h.b.a$f */
    public static class f {

        /* renamed from: a */
        public static final String f9987a;

        /* renamed from: b */
        public static final String f9988b;

        static {
            StringBuilder sb = new StringBuilder();
            sb.append(C4280i.m10618g());
            String str = File.separator;
            sb.append(str);
            sb.append("locModel");
            sb.append(str);
            sb.append("traffic");
            sb.append(str);
            sb.append("Traffic_Recognition_Model.m");
            f9987a = sb.toString();
            f9988b = C4280i.m10618g() + str + "locModel" + str + "traffic" + str;
        }
    }
}
