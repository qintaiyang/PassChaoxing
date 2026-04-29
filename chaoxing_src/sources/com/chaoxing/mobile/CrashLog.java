package com.chaoxing.mobile;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CrashLog extends Log {
    public static final String ANR = "anr";
    public static final String JAVA = "java";
    public static final String NATIVE = "native";
    public final String applicationInformation;
    public final String crashTime;
    public final String crashType;
    public final String deviceInformation;
    public final String display;
    public final String ground;
    public final String logcat;
    public final String meminfo;
    public final String memoryInfo;
    public final String network;
    public final String processName;
    public final boolean root;
    public final String stackTrace;
    public final String status;
    public final String thread;
    public final Map<String, String> tombstoneAnr;
    public final Map<String, String> tombstoneNative;
    public final String userAgent;
    public final String userId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.CrashLog$b */
    public static class C8205b {

        /* renamed from: a */
        public Context f26713a;

        /* renamed from: b */
        public String f26714b;

        /* renamed from: d */
        public String f26716d;

        /* renamed from: f */
        public String f26718f;

        /* renamed from: h */
        public String f26720h;

        /* renamed from: i */
        public String f26721i;

        /* renamed from: j */
        public String f26722j;

        /* renamed from: k */
        public String f26723k;

        /* renamed from: l */
        public String f26724l;

        /* renamed from: m */
        public String f26725m;

        /* renamed from: n */
        public String f26726n;

        /* renamed from: o */
        public String f26727o;

        /* renamed from: p */
        public String f26728p;

        /* renamed from: s */
        public Map<String, String> f26731s;

        /* renamed from: t */
        public Map<String, String> f26732t;

        /* renamed from: c */
        public String f26715c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "/" + System.currentTimeMillis() + "/" + SystemClock.elapsedRealtime();

        /* renamed from: e */
        public String f26717e = C20276p.m80291c();

        /* renamed from: g */
        public boolean f26719g = C20276p.m80293e();

        /* renamed from: q */
        public String f26729q = C20276p.m80297i();

        /* renamed from: r */
        public String f26730r = CrashLog.printLogcat();

        /* renamed from: a */
        public CrashLog m31484a() {
            return new CrashLog(this);
        }

        /* renamed from: b */
        public C8205b m31485b(String applicationInformation) {
            this.f26716d = applicationInformation;
            return this;
        }

        /* renamed from: c */
        public C8205b m31486c(String crashTime) {
            this.f26715c = crashTime;
            return this;
        }

        /* renamed from: d */
        public C8205b m31487d(String crashType) {
            this.f26714b = crashType;
            return this;
        }

        /* renamed from: e */
        public C8205b m31488e(String deviceInformation) {
            this.f26717e = deviceInformation;
            return this;
        }

        /* renamed from: f */
        public C8205b m31489f(String display) {
            this.f26720h = display;
            return this;
        }

        /* renamed from: g */
        public C8205b m31490g(String ground) {
            this.f26722j = ground;
            return this;
        }

        /* renamed from: h */
        public C8205b m31491h(String logcat) {
            this.f26730r = logcat;
            return this;
        }

        /* renamed from: i */
        public C8205b m31492i(String meminfo) {
            this.f26728p = meminfo;
            return this;
        }

        /* renamed from: j */
        public C8205b m31493j(String memoryInfo) {
            this.f26727o = memoryInfo;
            return this;
        }

        /* renamed from: k */
        public C8205b m31494k(String network) {
            this.f26721i = network;
            return this;
        }

        /* renamed from: l */
        public C8205b m31495l(String processName) {
            this.f26724l = processName;
            return this;
        }

        /* renamed from: m */
        public C8205b m31496m(boolean root) {
            this.f26719g = root;
            return this;
        }

        /* renamed from: n */
        public C8205b m31497n(String stackTrace) {
            this.f26726n = stackTrace;
            return this;
        }

        /* renamed from: o */
        public C8205b m31498o(String thread) {
            this.f26725m = thread;
            return this;
        }

        /* renamed from: p */
        public C8205b m31499p(Thread thread) {
            if (thread != null) {
                this.f26725m = thread.getName();
            }
            return this;
        }

        /* renamed from: q */
        public C8205b m31500q(Throwable throwable) {
            if (throwable != null) {
                this.f26726n = CrashLog.printStackTrace(throwable);
            }
            return this;
        }

        /* renamed from: r */
        public C8205b m31501r(Map<String, String> tombstoneAnr) {
            this.f26732t = tombstoneAnr;
            return this;
        }

        /* renamed from: s */
        public C8205b m31502s(Map<String, String> tombstoneNative) {
            this.f26731s = tombstoneNative;
            return this;
        }

        /* renamed from: t */
        public C8205b m31503t(String userAgent) {
            this.f26718f = userAgent;
            return this;
        }

        /* renamed from: u */
        public C8205b m31504u(String userId) {
            this.f26723k = userId;
            return this;
        }

        public C8205b(@NonNull Context context) {
            this.f26713a = context.getApplicationContext();
            this.f26716d = C20276p.m80290b(context);
            this.f26720h = C20276p.m80292d(context);
            this.f26721i = C20276p.m80289a(context);
            this.f26724l = C20276p.m80296h(context);
            this.f26727o = C20276p.m80295g(context);
            this.f26728p = C20276p.m80294f(context);
        }
    }

    private CrashLog(C8205b builder) {
        this.crashType = builder.f26714b;
        this.crashTime = builder.f26715c;
        this.applicationInformation = builder.f26716d;
        this.deviceInformation = builder.f26717e;
        this.userAgent = builder.f26718f;
        this.root = builder.f26719g;
        this.display = builder.f26720h;
        this.network = builder.f26721i;
        this.ground = builder.f26722j;
        this.userId = builder.f26723k;
        this.processName = builder.f26724l;
        this.thread = builder.f26725m;
        this.stackTrace = builder.f26726n;
        this.meminfo = builder.f26728p;
        this.memoryInfo = builder.f26727o;
        this.status = builder.f26729q;
        this.logcat = builder.f26730r;
        this.tombstoneNative = builder.f26731s;
        this.tombstoneAnr = builder.f26732t;
    }

    @Nullable
    public static String printLogcat() throws IOException {
        try {
            InputStream inputStream = Runtime.getRuntime().exec(new String[]{"logcat", "-d", "--pid", Process.myPid() + ""}).getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[524288];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    public static String printStackTrace(@NonNull Throwable throwable) {
        if (throwable == null) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            throwable.printStackTrace(new PrintWriter((Writer) new OutputStreamWriter(byteArrayOutputStream), true));
            return new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Override // com.chaoxing.android.log.Log
    @Nullable
    public String string() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("crashType: ");
        sb2.append(this.crashType);
        sb2.append("\n");
        sb2.append("crashTime: ");
        sb2.append(this.crashTime);
        sb2.append("\n");
        sb2.append("applicationInformation: ");
        sb2.append(this.applicationInformation);
        sb2.append("\n");
        sb2.append("deviceInformation: ");
        sb2.append(this.deviceInformation);
        sb2.append("\n");
        sb2.append("userAgent: ");
        sb2.append(this.userAgent);
        sb2.append("\n");
        sb2.append("root: ");
        sb2.append(this.root);
        sb2.append("\n");
        sb2.append("display: ");
        sb2.append(this.display);
        sb2.append("\n");
        sb2.append("network: ");
        sb2.append(this.network);
        sb2.append("\n");
        sb2.append("ground: ");
        sb2.append(this.ground);
        sb2.append("\n");
        sb2.append("userId: ");
        sb2.append(this.userId);
        sb2.append("\n");
        sb2.append("thread: ");
        sb2.append(this.thread);
        sb2.append("\n");
        if (this.tombstoneNative == null && this.tombstoneAnr == null) {
            if (this.stackTrace != null) {
                sb2.append("stackTrace: \n");
                sb2.append(this.stackTrace);
                sb2.append("\n");
            }
            sb2.append("memoryInfo: ");
            sb2.append(this.memoryInfo);
            sb2.append("\n");
            if (this.meminfo != null) {
                sb2.append("meminfo: \n");
                sb2.append(this.meminfo);
                sb2.append("\n");
            }
            if (this.status != null) {
                sb2.append("status: \n");
                sb2.append(this.status);
                sb2.append("\n");
            }
            if (this.logcat != null) {
                sb2.append("logcat: \n");
                sb2.append(this.logcat);
            }
        }
        if (this.tombstoneNative != null) {
            sb2.append("tombstoneNative: \n");
            for (Map.Entry<String, String> entry : this.tombstoneNative.entrySet()) {
                sb2.append("    ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                String[] strArrSplit = entry.getValue() != null ? entry.getValue().split("\n") : null;
                if (strArrSplit == null) {
                    sb2.append("\n");
                } else if (strArrSplit.length == 1) {
                    sb2.append(strArrSplit[0]);
                    sb2.append("\n");
                } else {
                    sb2.append("\n");
                    for (String str : strArrSplit) {
                        sb2.append("    ");
                        sb2.append("    ");
                        sb2.append(str);
                        sb2.append("\n");
                    }
                }
            }
            sb2.append("tombstoneNative end");
        }
        if (this.tombstoneAnr != null) {
            sb2.append("tombstoneAnr: \n");
            for (Map.Entry<String, String> entry2 : this.tombstoneAnr.entrySet()) {
                sb2.append("    ");
                sb2.append(entry2.getKey());
                sb2.append(": ");
                String[] strArrSplit2 = entry2.getValue() != null ? entry2.getValue().split("\n") : null;
                if (strArrSplit2 == null) {
                    sb2.append("\n");
                } else if (strArrSplit2.length == 1) {
                    sb2.append(strArrSplit2[0]);
                    sb2.append("\n");
                } else {
                    sb2.append("\n");
                    for (String str2 : strArrSplit2) {
                        sb2.append("    ");
                        sb2.append("    ");
                        sb2.append(str2);
                        sb2.append("\n");
                    }
                }
            }
            sb2.append("tombstoneAnr end");
        }
        return sb2.toString();
    }
}
