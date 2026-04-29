package com.chaoxing.fanya.aphone;

import de.C32535s;
import ie.C33960f;
import ie.C33964j;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.net.URLEncoder;
import p746lm.InterfaceC37478d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6929b {

    /* renamed from: a */
    public static C6929b f21815a = null;

    /* renamed from: b */
    public static final String f21816b = "task";

    /* renamed from: c */
    public static final String f21817c = "chapters";

    /* renamed from: d */
    public static final String f21818d = "more";

    /* renamed from: e */
    public static final String f21819e = "任务";

    /* renamed from: f */
    public static final String f21820f = "章节";

    /* renamed from: g */
    public static final String f21821g = "更多";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.b$a */
    public class a implements InterfaceC33958d {

        /* renamed from: a */
        public final /* synthetic */ String f21822a;

        /* renamed from: b */
        public final /* synthetic */ String f21823b;

        /* renamed from: c */
        public final /* synthetic */ String f21824c;

        /* renamed from: d */
        public final /* synthetic */ String f21825d;

        /* renamed from: e */
        public final /* synthetic */ String f21826e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.fanya.aphone.b$a$a, reason: collision with other inner class name */
        public class C42059a implements InterfaceC39534f<String> {
            public C42059a() {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: a */
            public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
            }

            @Override // retrofit2.InterfaceC39534f
            /* renamed from: b */
            public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            }
        }

        public a(final String val$index, final String val$puid, final String val$personId, final String val$classId, final String val$courseId) {
            this.f21822a = val$index;
            this.f21823b = val$puid;
            this.f21824c = val$personId;
            this.f21825d = val$classId;
            this.f21826e = val$courseId;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0038 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        @Override // ie.InterfaceC33958d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            String str;
            String str2;
            String str3 = this.f21822a;
            String str4 = C6929b.f21819e;
            if (C6929b.f21819e.equals(str3)) {
                str2 = C6929b.f21816b;
            } else {
                String str5 = this.f21822a;
                str4 = C6929b.f21820f;
                if (C6929b.f21820f.equals(str5)) {
                    str2 = "chapters";
                } else {
                    String str6 = this.f21822a;
                    str4 = C6929b.f21821g;
                    if (!C6929b.f21821g.equals(str6)) {
                        str4 = "";
                        str = "";
                        if (C33960f.m137129e(str4)) {
                            String strM25604b = C6929b.this.m25604b(this.f21823b, str, URLEncoder.encode(str4, "utf-8"), this.f21824c, this.f21825d, this.f21826e);
                            ((InterfaceC37478d) C32535s.m132431c("https://data-xxt.aichaoxing.com/").m160426g(InterfaceC37478d.class)).m154185u(this.f21823b, str, str4, strM25604b, this.f21824c, this.f21825d, this.f21826e).mo160392i(new C42059a());
                            return;
                        }
                        return;
                    }
                    str2 = C6929b.f21818d;
                }
            }
            str = str2;
            if (C33960f.m137129e(str4)) {
            }
        }
    }

    /* renamed from: c */
    public static C6929b m25603c() {
        if (f21815a == null) {
            synchronized (C6929b.class) {
                try {
                    if (f21815a == null) {
                        f21815a = new C6929b();
                    }
                } finally {
                }
            }
        }
        return f21815a;
    }

    /* renamed from: b */
    public final String m25604b(String puid, String sign, String descirption, String personid, String classid, String courseid) {
        return C33964j.m137169c(classid + courseid + descirption + personid + sign + puid + "qK`b3XjC").toUpperCase();
    }

    /* renamed from: d */
    public void m25605d(String puid, String index, String courseId, String classId, String personId) {
        C33968n.m137221b(new a(index, puid, personId, classId, courseId));
    }
}
