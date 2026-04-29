package com.ksyun.media.streamer.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.ksyun.media.streamer.util.https.HttpResponseListener;
import com.ksyun.media.streamer.util.https.KsyHttpClient;
import com.ksyun.media.streamer.util.https.KsyHttpResponse;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class TimeDeltaUtil {
    public static final int NTP_QUIT = 4;
    public static final int NTP_SERVER_REQUEST = 2;
    public static final int NTP_SERVER_RETRY = 3;
    public static final int URL_PARSE = 1;

    /* renamed from: a */
    private static final String f108070a = "TimeDeltaUtil";

    /* renamed from: b */
    private static final String f108071b = "http://centertime.ksyun.com/time";

    /* renamed from: c */
    private static final String f108072c = "http://";

    /* renamed from: m */
    private static final int f108073m = 64;

    /* renamed from: u */
    private static TimeDeltaUtil f108074u;

    /* renamed from: d */
    private final int f108075d = 100;

    /* renamed from: e */
    private final int f108076e = -1;

    /* renamed from: f */
    private final int f108077f = 5000;

    /* renamed from: g */
    private final int f108078g = 100;

    /* renamed from: h */
    private final int f108079h = 3;

    /* renamed from: i */
    private long f108080i = Long.MAX_VALUE;

    /* renamed from: j */
    private volatile int f108081j = 0;

    /* renamed from: k */
    private HandlerThread f108082k;

    /* renamed from: l */
    private Handler f108083l;

    /* renamed from: n */
    private String f108084n;

    /* renamed from: o */
    private String f108085o;

    /* renamed from: p */
    private long f108086p;

    /* renamed from: q */
    private String f108087q;

    /* renamed from: r */
    private String f108088r;

    /* renamed from: s */
    private long f108089s;

    /* renamed from: t */
    private long f108090t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.ksyun.media.streamer.util.TimeDeltaUtil$a */
    public class C28419a implements HttpResponseListener {
        public C28419a() {
        }

        @Override // com.ksyun.media.streamer.util.https.HttpResponseListener
        public void onHttpResponse(KsyHttpResponse ksyHttpResponse) {
            String data = ksyHttpResponse.getData();
            if (ksyHttpResponse.getData() != null && ksyHttpResponse.getData().length() != 0 && -1 != ksyHttpResponse.getResponseCode()) {
                TimeDeltaUtil.this.f108090t = System.currentTimeMillis();
                if (TimeDeltaUtil.this.f108090t - TimeDeltaUtil.this.f108089s <= 100) {
                    try {
                        long jDoubleValue = (long) (Double.valueOf(data.trim()).doubleValue() * 1000.0d);
                        TimeDeltaUtil timeDeltaUtil = TimeDeltaUtil.this;
                        timeDeltaUtil.f108080i = jDoubleValue - ((timeDeltaUtil.f108089s + TimeDeltaUtil.this.f108090t) / 2);
                        return;
                    } catch (NumberFormatException e11) {
                        e11.printStackTrace();
                        Log.e(TimeDeltaUtil.f108070a, "server data error:" + data);
                        TimeDeltaUtil.this.f108083l.removeMessages(3);
                        TimeDeltaUtil.this.f108083l.sendEmptyMessage(3);
                        return;
                    }
                }
                TimeDeltaUtil.this.f108083l.removeMessages(3);
                TimeDeltaUtil.this.f108083l.sendEmptyMessage(3);
                return;
            }
            TimeDeltaUtil.this.f108083l.removeMessages(3);
            TimeDeltaUtil.this.f108083l.sendEmptyMessage(3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m114511c() {
        m114517e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m114515d() throws InterruptedException {
        this.f108081j++;
        if (this.f108081j >= 3) {
            this.f108083l.removeMessages(4);
            this.f108083l.sendEmptyMessage(4);
            return;
        }
        int i11 = 0;
        while (i11 < 5000) {
            try {
                Thread.sleep(100L);
                i11 += 100;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        Log.e(f108070a, "doRetry:" + this.f108081j);
        this.f108083l.removeMessages(2);
        this.f108083l.sendEmptyMessage(2);
    }

    /* renamed from: e */
    private void m114517e() {
        KsyHttpClient ksyHttpClient = new KsyHttpClient();
        ksyHttpClient.setTimeout(3000);
        ksyHttpClient.setConnectTimetout(3000);
        ksyHttpClient.setRequestProperty("Host", this.f108088r);
        ksyHttpClient.setListener(new C28419a());
        this.f108089s = System.currentTimeMillis();
        ksyHttpClient.performHttpRequest(this.f108087q);
    }

    public static TimeDeltaUtil getInstance() {
        synchronized (TimeDeltaUtil.class) {
            try {
                if (f108074u == null) {
                    synchronized (TimeDeltaUtil.class) {
                        try {
                            if (f108074u == null) {
                                f108074u = new TimeDeltaUtil();
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f108074u;
    }

    public long getTimeDelta() {
        if (this.f108080i == Long.MAX_VALUE) {
            m114505a();
        }
        return this.f108080i;
    }

    /* renamed from: a */
    private void m114505a() {
        if (this.f108082k == null) {
            HandlerThread handlerThread = new HandlerThread("ksy_sync_time_thread", 5);
            this.f108082k = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.f108082k.getLooper()) { // from class: com.ksyun.media.streamer.util.TimeDeltaUtil.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // android.os.Handler
                public void handleMessage(Message message) throws InterruptedException {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int i11 = message.what;
                    if (i11 == 1) {
                        TimeDeltaUtil.this.m114509b();
                    } else if (i11 == 2) {
                        TimeDeltaUtil.this.m114511c();
                    } else if (i11 == 3) {
                        TimeDeltaUtil.this.m114515d();
                    } else if (i11 == 4) {
                        Log.e(TimeDeltaUtil.f108070a, "quit");
                        TimeDeltaUtil.this.f108082k.quit();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            };
            this.f108083l = handler;
            handler.removeMessages(1);
            this.f108083l.sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m114509b() {
        if (m114503a(f108071b) != 0) {
            Log.e(f108070a, "url parse failed");
            return;
        }
        if (!m114513c(this.f108084n)) {
            int iIndexOf = f108071b.substring(7).indexOf(47);
            StringBuilder sb2 = new StringBuilder(f108072c);
            String str = this.f108085o;
            if (str != null) {
                sb2.append(str);
            }
            if (iIndexOf != -1 && iIndexOf < 32) {
                sb2.append(f108071b.substring(iIndexOf + 7));
            }
            this.f108087q = new String(sb2.toString());
            if (this.f108086p != 0) {
                this.f108088r = new String(this.f108084n + Constants.COLON_SEPARATOR + String.valueOf(this.f108086p));
            } else {
                this.f108088r = new String(this.f108084n);
            }
        } else {
            this.f108087q = new String(f108071b);
        }
        this.f108083l.removeMessages(2);
        this.f108083l.sendEmptyMessage(2);
    }

    /* renamed from: c */
    private boolean m114513c(String str) {
        if (str != null && str.length() != 0) {
            if (str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']' && str.contains(Constants.COLON_SEPARATOR)) {
                return true;
            }
            int i11 = 0;
            int i12 = 0;
            while (i11 < 4) {
                int i13 = i12;
                int iCharAt = 0;
                while (str.charAt(i13) != '.' && str.charAt(i13) != 0) {
                    if (i13 - i12 > 2 || str.charAt(i13) < '0' || str.charAt(i13) > '9') {
                        return false;
                    }
                    iCharAt = ((iCharAt * 10) + str.charAt(i13)) - 48;
                    i13++;
                }
                if (i13 == i12 || iCharAt > 255) {
                    return false;
                }
                i12 = i13 + 1;
                i11++;
            }
            if (i11 == 4 && str.charAt(i12 - 1) == 0 && str.charAt(i12 - 2) != '.') {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private int m114503a(String str) {
        if (str != null && str.substring(0, 7).compareToIgnoreCase(f108072c) == 0) {
            if (m114507b(str) != 0) {
                Log.w(f108070a, "host or port parse failed");
                return -1;
            }
            String str2 = this.f108084n;
            if (str2 != null) {
                if (!m114513c(str2)) {
                    try {
                        this.f108085o = InetAddress.getByName(this.f108084n).getHostAddress().toString();
                        return 0;
                    } catch (UnknownHostException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    this.f108085o = new String(this.f108084n);
                    return 0;
                }
            }
        }
        return -1;
    }

    /* renamed from: b */
    private int m114507b(String str) {
        char cCharAt;
        int length = str.length();
        if (7 >= str.length()) {
            return -1;
        }
        String strSubstring = str.substring(7);
        if (strSubstring.charAt(7) == '[' && strSubstring.contains("]")) {
            int iIndexOf = strSubstring.indexOf(93);
            if (iIndexOf <= 7 || iIndexOf - 6 >= 64) {
                return -1;
            }
            int i11 = iIndexOf + 1;
            this.f108084n = str.substring(7, i11);
            if (strSubstring.charAt(i11) == ':') {
                this.f108086p = Long.valueOf(strSubstring.substring(iIndexOf + 2)).longValue();
            }
        } else {
            int i12 = 7;
            loop0: while (true) {
                int i13 = 0;
                while (i12 < length) {
                    cCharAt = str.charAt(i12);
                    if (cCharAt == ':' || cCharAt == '/') {
                        break loop0;
                    }
                    if (i13 < 64) {
                        i13++;
                        i12++;
                    }
                }
            }
            if (cCharAt == ':') {
                i12++;
                this.f108086p = Long.valueOf(str.substring(i12)).longValue();
            }
            this.f108084n = str.substring(7, i12);
        }
        return 0;
    }
}
