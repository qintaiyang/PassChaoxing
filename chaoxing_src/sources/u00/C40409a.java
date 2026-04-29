package u00;

import android.os.Build;
import android.text.TextUtils;
import com.rkcloud.common.C29932a;
import com.rkcloud.conferenceengine.constants.RKConfErrorCode;
import com.rkcloud.conferenceengine.device.action.ActionRequest;
import com.rkcloud.conferenceengine.device.action.Device;
import com.rkcloud.conferenceengine.device.action.Telephony;
import com.squareup.moshi.C30166t;
import f10.C32941a;
import i10.C33794r;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36680l0;
import l00.C37291c;
import v00.AbstractC40608h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C40409a {

    /* renamed from: j */
    public static boolean f147341j;

    /* renamed from: k */
    public static boolean f147342k;

    /* renamed from: l */
    public static volatile boolean f147343l;

    /* renamed from: m */
    public static volatile boolean f147344m;

    /* renamed from: a */
    public static final C40409a f147332a = new C40409a();

    /* renamed from: b */
    public static final List f147333b = new ArrayList();

    /* renamed from: c */
    public static final List f147334c = new ArrayList();

    /* renamed from: d */
    public static String f147335d = "";

    /* renamed from: e */
    public static String f147336e = "";

    /* renamed from: f */
    public static String f147337f = "";

    /* renamed from: g */
    public static String f147338g = "";

    /* renamed from: h */
    public static String f147339h = "";

    /* renamed from: i */
    public static String f147340i = "";

    /* renamed from: n */
    public static String f147345n = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: u00.a$a */
    public static final class a extends AbstractC40608h {
        @Override // v00.AbstractC40608h
        /* renamed from: c */
        public void mo164264c() {
            C40409a.m164256k(false);
            C40409a.f147332a.m164258a();
        }

        @Override // v00.AbstractC40601a
        /* renamed from: b */
        public void mo164263b(RKConfErrorCode code) {
            C35645f0.m144276p(code, "code");
            C40409a.m164256k(false);
        }
    }

    /* renamed from: b */
    public static final void m164249b(Device device) {
        C35645f0.m144276p(device, "device");
        if (f147332a.m164262m()) {
            f147333b.add(device);
        }
    }

    /* renamed from: g */
    public static final void m164253g(boolean z11) {
        f147342k = z11;
    }

    /* renamed from: h */
    public static final void m164254h() {
        if (!f147343l) {
            C37291c.m153268j("ActiveRepository", "end  enablePublish is false");
            return;
        }
        C37291c.m153262d("ActiveRepository", "end uid: " + f147338g + ", roomId: " + f147339h + ", meetingId: " + f147340i);
        f147343l = false;
        m164255j(f147338g, f147339h, f147340i);
    }

    /* renamed from: k */
    public static final void m164256k(boolean z11) {
        f147344m = z11;
    }

    /* renamed from: n */
    public static final void m164257n(String str) {
        C35645f0.m144276p(str, "<set-?>");
        f147345n = str;
    }

    /* renamed from: a */
    public final void m164258a() {
        f147333b.clear();
        f147334c.clear();
    }

    /* renamed from: i */
    public final void m164260i(String str) {
        C35645f0.m144276p(str, "<set-?>");
        f147336e = str;
    }

    /* renamed from: l */
    public final void m164261l(String str) {
        C35645f0.m144276p(str, "<set-?>");
        f147337f = str;
    }

    /* renamed from: m */
    public final boolean m164262m() {
        return f147342k && f147343l;
    }

    /* renamed from: c */
    public static final void m164250c(Telephony telephony) {
        C35645f0.m144276p(telephony, "telephony");
        if (f147332a.m164262m()) {
            f147334c.add(telephony);
            f147341j = C35645f0.m144267g(telephony.m121148a(), "incall");
        }
        if (f147341j && C35645f0.m144267g(telephony.m121148a(), "endcall")) {
            f147334c.add(telephony);
            f147341j = false;
        }
    }

    /* renamed from: e */
    public static final void m164251e(String uid, String roomId, String meetingId) {
        C32941a c32941aM136790b;
        C35645f0.m144276p(uid, "uid");
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(meetingId, "meetingId");
        C37291c.m153262d("ActiveRepository", "start");
        f147338g = uid;
        f147339h = roomId;
        f147340i = meetingId;
        f147343l = true;
        if (C35645f0.m144267g(f147337f, "incall")) {
            m164250c(new Telephony(f147337f, null, 0L, 6, null));
        }
        if (Build.VERSION.SDK_INT >= 23) {
            c32941aM136790b = C33794r.f129166a.m136790b(f147335d);
        } else {
            c32941aM136790b = null;
        }
        if (c32941aM136790b == null) {
            String str = f147335d;
            m164249b(new Device(str, str, "default", null, null, 0L, 56, null));
        } else {
            m164249b(new Device(c32941aM136790b.m133974a(), c32941aM136790b.m133975b(), "default", null, null, 0L, 56, null));
        }
    }

    /* renamed from: j */
    public static final void m164255j(String str, String str2, String str3) {
        C37291c.m153262d("ActiveRepository", "upload start");
        if (TextUtils.isEmpty(f147345n)) {
            C37291c.m153268j("ActiveRepository", "logHost isEmpty return ");
            return;
        }
        if (f147344m) {
            C37291c.m153268j("ActiveRepository", "in uploading");
            return;
        }
        f147344m = true;
        ArrayList arrayList = new ArrayList();
        List list = f147333b;
        if (!list.isEmpty()) {
            arrayList.addAll(list);
        }
        List list2 = f147334c;
        if (!list2.isEmpty()) {
            arrayList.addAll(list2);
        }
        if (arrayList.isEmpty()) {
            C37291c.m153262d("ActiveRepository", "upload ,list is empty , return");
            f147344m = false;
            return;
        }
        ActionRequest actionRequest = new ActionRequest(arrayList, str3, str2, str, null, 16, null);
        C30166t c30166tM122137i = new C30166t.c().m122137i();
        C35645f0.m144275o(c30166tM122137i, "build(...)");
        String strM122046l = c30166tM122137i.m122120c(ActionRequest.class).m122046l(actionRequest);
        String str4 = "https://" + C36680l0.m150164b6(f147345n).toString() + "/clientlogger/api/devActionLogger";
        C29932a c29932a = C29932a.f113466a;
        C35645f0.m144273m(strM122046l);
        c29932a.m121109b(str4, strM122046l, new a());
    }

    /* renamed from: d */
    public final void m164259d(String type) {
        C32941a c32941aM136790b;
        C35645f0.m144276p(type, "type");
        f147335d = type;
        if (Build.VERSION.SDK_INT >= 23) {
            c32941aM136790b = C33794r.f129166a.m136790b(type);
        } else {
            c32941aM136790b = null;
        }
        if (c32941aM136790b == null) {
            m164249b(new Device(type, type, "change", null, null, 0L, 56, null));
        } else {
            m164249b(new Device(c32941aM136790b.m133974a(), c32941aM136790b.m133975b(), "change", null, null, 0L, 56, null));
        }
    }
}
