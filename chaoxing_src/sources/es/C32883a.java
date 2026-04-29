package es;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.alibaba.sdk.android.httpdns.HTTPDNSResult;
import com.alibaba.sdk.android.httpdns.HttpDns;
import com.alibaba.sdk.android.httpdns.InitConfig;
import com.alibaba.sdk.android.httpdns.NotUseHttpDnsFilter;
import com.alibaba.sdk.android.httpdns.RequestIpType;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.chaoxing.camera.JCameraView;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32883a implements Dns {

    /* renamed from: d */
    public static final String f126727d = "AliCloudDNS";

    /* renamed from: e */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f126728e;

    /* renamed from: f */
    public static String f126729f;

    /* renamed from: g */
    public static String f126730g;

    /* renamed from: a */
    public final Context f126731a;

    /* renamed from: b */
    public final String f126732b;

    /* renamed from: c */
    public final String f126733c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.a$a */
    public class a implements NotUseHttpDnsFilter {
        @Override // com.alibaba.sdk.android.httpdns.NotUseHttpDnsFilter
        public boolean notUseHttpDns(String str) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: es.a$b */
    public static final class b {

        /* renamed from: a */
        @SuppressLint({"StaticFieldLeak"})
        public static final C32883a f126734a = new C32883a(C32883a.f126728e, C32883a.f126729f, C32883a.f126730g, null);
    }

    public /* synthetic */ C32883a(Context context, String str, String str2, a aVar) {
        this(context, str, str2);
    }

    public C32883a(Context context, String str, String str2) {
        this.f126731a = context.getApplicationContext();
        this.f126732b = str;
        this.f126733c = str2;
    }

    /* renamed from: d */
    public static C32883a m133697d() {
        return b.f126734a;
    }

    @Override // okhttp3.Dns
    @NonNull
    public List<InetAddress> lookup(@NonNull String str) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        try {
            HTTPDNSResult httpDnsResultForHostSync = HttpDns.getService(this.f126731a, this.f126732b, this.f126733c).getHttpDnsResultForHostSync(str, RequestIpType.auto);
            if (httpDnsResultForHostSync != null) {
                if (httpDnsResultForHostSync.getIpv6s() != null) {
                    for (String str2 : httpDnsResultForHostSync.getIpv6s()) {
                        arrayList.addAll(Arrays.asList(InetAddress.getAllByName(str2)));
                    }
                }
                if (httpDnsResultForHostSync.getIps() != null) {
                    for (String str3 : httpDnsResultForHostSync.getIps()) {
                        arrayList.addAll(Arrays.asList(InetAddress.getAllByName(str3)));
                    }
                }
            }
        } catch (Exception e11) {
            Log.e(f126727d, "lookup: ", e11);
        }
        return !arrayList.isEmpty() ? arrayList : Dns.SYSTEM.lookup(str);
    }

    /* renamed from: e */
    public static void m133698e(@NonNull Context context, @NonNull String str, String str2) {
        f126728e = context.getApplicationContext();
        f126729f = str;
        f126730g = str2;
        HttpDns.init(str, new InitConfig.Builder().setEnableHttps(false).setTimeoutMillis(JCameraView.MEDIA_QUALITY_HIGH).setEnableCacheIp(true).setEnableExpiredIp(true).setIPRankingList(new ArrayList()).configHostWithFixedIp(new ArrayList()).setNotUseHttpDnsFilter(new a()).setEnableDegradationLocalDns(false).build());
        HttpDnsLog.enable(false);
    }
}
