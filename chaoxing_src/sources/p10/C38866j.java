package p10;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import c50.C3132g;
import com.rkcloud.common.C29932a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36680l0;
import l00.C37291c;
import m00.C37590a;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.Response;
import p501d1.C32365n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p10.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38866j {

    /* renamed from: d */
    public static Handler f141711d;

    /* renamed from: a */
    public static final C38866j f141708a = new C38866j();

    /* renamed from: b */
    public static final ConcurrentHashMap f141709b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final CopyOnWriteArrayList f141710c = new CopyOnWriteArrayList();

    /* renamed from: e */
    public static String f141712e = "";

    /* renamed from: f */
    public static String f141713f = "";

    /* renamed from: g */
    public static final List f141714g = C35381h0.m142542Q("connectWebRtcTransport", "produce", "consumer");

    /* renamed from: h */
    public static final List f141715h = C35378g0.m142517l("newConsumer");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p10.j$a */
    public static final class a implements Callback {
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(e11, "e");
            C37291c.m153266h("LogReport", "recordLogger: ", e11);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(response, "response");
            if (response.isSuccessful()) {
                C38866j.f141710c.clear();
                return;
            }
            C37291c.m153262d("LogReport", "onResponse: " + response.code());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p10.j$b */
    public static final class b implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Context f141716a;

        /* renamed from: b */
        public final /* synthetic */ C38869m f141717b;

        public b(Context context, C38869m c38869m) {
            this.f141716a = context;
            this.f141717b = c38869m;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(e11, "e");
            C37291c.m153268j("LogReport", "upload onFailure: " + e11.getMessage());
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            C35645f0.m144276p(call, "call");
            C35645f0.m144276p(response, "response");
            if (response.isSuccessful()) {
                SharedPreferences sharedPreferences = this.f141716a.getSharedPreferences("com.rkcloud.Crash", 0);
                C35645f0.m144273m(sharedPreferences);
                C38869m c38869m = this.f141717b;
                SharedPreferences.Editor editor = sharedPreferences.edit();
                C35645f0.m144275o(editor, "editor");
                editor.putBoolean(c38869m.m158692b().getName(), true);
                editor.apply();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p10.j$c */
    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C3132g.m5184l(Long.valueOf(-((File) obj).lastModified()), Long.valueOf(-((File) obj2).lastModified()));
        }
    }

    /* renamed from: m */
    public static final boolean m158678m(SharedPreferences sharedPreferences, File file, String str) {
        return !sharedPreferences.getBoolean(str, false);
    }

    /* renamed from: a */
    public static final Boolean m158669a(final Context context, final File dir) {
        C35645f0.m144276p(context, "context");
        C35645f0.m144276p(dir, "dir");
        Handler handler = f141711d;
        if (handler != null) {
            return Boolean.valueOf(handler.post(new Runnable() { // from class: p10.e
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158679o(context, dir);
                }
            }));
        }
        return null;
    }

    /* renamed from: b */
    public static final Boolean m158670b(final String roomId, final String peerId, final int i11) {
        C35645f0.m144276p(roomId, "roomId");
        C35645f0.m144276p(peerId, "peerId");
        Handler handler = f141711d;
        if (handler != null) {
            return Boolean.valueOf(handler.post(new Runnable() { // from class: p10.f
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158681q(roomId, peerId, i11);
                }
            }));
        }
        return null;
    }

    /* renamed from: c */
    public static final Boolean m158671c(final String roomid, final String peerid, final int i11, final int i12, final int i13) {
        C35645f0.m144276p(roomid, "roomid");
        C35645f0.m144276p(peerid, "peerid");
        Handler handler = f141711d;
        if (handler != null) {
            return Boolean.valueOf(handler.post(new Runnable() { // from class: p10.g
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158682r(roomid, peerid, i11, i12, i13);
                }
            }));
        }
        return null;
    }

    /* renamed from: d */
    public static final Boolean m158672d(final C38858b entity) {
        C35645f0.m144276p(entity, "entity");
        Handler handler = f141711d;
        if (handler != null) {
            return Boolean.valueOf(handler.post(new Runnable() { // from class: p10.d
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158683s(entity);
                }
            }));
        }
        return null;
    }

    /* renamed from: h */
    public static final void m158674h(String str) {
        C35645f0.m144276p(str, "<set-?>");
        f141713f = str;
    }

    /* renamed from: j */
    public static final void m158675j(final String str, final boolean z11) {
        C37291c.m153262d("LogReport", "recordLogger: ");
        Handler handler = f141711d;
        if (handler != null) {
            handler.post(new Runnable() { // from class: p10.h
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158677l(z11, str);
                }
            });
        }
    }

    /* renamed from: k */
    public static /* synthetic */ void m158676k(String str, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        m158675j(str, z11);
    }

    /* renamed from: l */
    public static final void m158677l(boolean z11, String str) {
        if (z11) {
            CopyOnWriteArrayList copyOnWriteArrayList = f141710c;
            ConcurrentHashMap concurrentHashMap = f141709b;
            copyOnWriteArrayList.addAll(concurrentHashMap.values());
            concurrentHashMap.clear();
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = f141710c;
        if (copyOnWriteArrayList2.isEmpty()) {
            return;
        }
        C29932a.f113466a.m121109b("https://" + C36680l0.m150164b6(f141713f).toString() + "/clientlogger/api/recordlogger", "{\"data\":" + f141708a.m158685e(copyOnWriteArrayList2) + ",\"token\":\"" + str + "\"}", new a());
    }

    /* renamed from: o */
    public static final void m158679o(Context context, File file) {
        if (TextUtils.isEmpty(f141713f)) {
            return;
        }
        f141708a.m158687i(f141712e, context, file);
    }

    /* renamed from: p */
    public static final void m158680p(String str) {
        C35645f0.m144276p(str, "<set-?>");
        f141712e = str;
    }

    /* renamed from: q */
    public static final void m158681q(String str, String str2, int i11) {
        C38858b c38858bM158664c;
        String str3 = str + "_" + str2 + "_" + i11;
        ConcurrentHashMap concurrentHashMap = f141709b;
        C38858b c38858b = (C38858b) concurrentHashMap.get(str3);
        if (c38858b == null || (c38858bM158664c = C38858b.m158664c(c38858b, null, null, 0, null, null, 0L, System.currentTimeMillis(), 63, null)) == null) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f141710c;
        copyOnWriteArrayList.add(c38858bM158664c);
        concurrentHashMap.remove(str3);
        if (copyOnWriteArrayList.size() >= 100) {
            m158676k(f141712e, false, 2, null);
        }
    }

    /* renamed from: r */
    public static final void m158682r(String str, String str2, int i11, int i12, int i13) {
        f141710c.add(new C38870n(str, str2, i11, i12, i13, null, null, 0L, 224, null));
    }

    /* renamed from: s */
    public static final void m158683s(C38858b c38858b) {
        f141709b.put(c38858b.m158668f() + "_" + c38858b.m158666d() + "_" + c38858b.m158667e(), c38858b);
    }

    /* renamed from: u */
    public static final void m158684u() {
        Looper looper;
        Handler handler = f141711d;
        if (handler != null && (looper = handler.getLooper()) != null) {
            looper.quitSafely();
        }
        f141711d = null;
    }

    /* renamed from: e */
    public final String m158685e(List list) {
        C35645f0.m144276p(list, "<this>");
        if (list.isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            stringBuffer.append(((InterfaceC38857a) it.next()).mo158663a());
            stringBuffer.append(",");
        }
        if (stringBuffer.charAt(stringBuffer.length() - 1) == ',') {
            stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        }
        stringBuffer.append("]");
        String string = stringBuffer.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final void m158686g(Context context, C38869m c38869m) {
        C37291c.m153262d("LogReport", "upload: uploadBean=" + c38869m);
        C29932a.f113466a.m121110c("https://" + C36680l0.m150164b6(f141713f).toString() + "/clientlogger/api/log/upload", new MultipartBody.Builder(null, 1, 0 == true ? 1 : 0).setType(MultipartBody.FORM).addFormDataPart("token", c38869m.m158697g()).addFormDataPart("type", c38869m.m158698h()).addFormDataPart("os", c38869m.m158694d()).addFormDataPart("osv", c38869m.m158695e()).addFormDataPart(SocializeProtocolConstants.PROTOCOL_KEY_DT, c38869m.m158691a()).addFormDataPart(SocializeProtocolConstants.PROTOCOL_KEY_VERSION, c38869m.m158696f()).addFormDataPart("logtime", String.valueOf(c38869m.m158693c())).addFormDataPart("file", c38869m.m158692b().getName(), RequestBody.Companion.create(c38869m.m158692b(), MediaType.Companion.parse("application/octet-stream"))).build(), new b(context, c38869m));
    }

    /* renamed from: i */
    public final void m158687i(String str, Context context, File file) {
        int i11 = 0;
        final SharedPreferences sharedPreferences = context.getSharedPreferences("com.rkcloud.Crash", 0);
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: p10.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return C38866j.m158678m(sharedPreferences, file2, str2);
            }
        });
        if (fileArrListFiles != null && fileArrListFiles.length > 1) {
            C35407q.m143016h4(fileArrListFiles, new c());
        }
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            int i12 = 0;
            while (i11 < length) {
                File file2 = fileArrListFiles[i11];
                int i13 = i12 + 1;
                if (i12 < 5) {
                    C38866j c38866j = f141708a;
                    C35645f0.m144273m(file2);
                    c38866j.m158686g(context, new C38869m(str, file2, null, null, null, null, null, 0L, C32365n.f125068o, null));
                }
                i11++;
                i12 = i13;
            }
        }
    }

    /* renamed from: n */
    public final void m158688n() {
        HandlerThread handlerThread = new HandlerThread("LogReport");
        handlerThread.start();
        C37590a.m154509b().m154510a(handlerThread);
        Looper looper = handlerThread.getLooper();
        f141711d = looper != null ? new Handler(looper) : null;
        C37291c.m153262d("LogReport", ": init");
    }

    /* renamed from: t */
    public final void m158689t() {
        Handler handler = f141711d;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: p10.i
                @Override // java.lang.Runnable
                public final void run() {
                    C38866j.m158684u();
                }
            }, 30000L);
        }
    }
}
