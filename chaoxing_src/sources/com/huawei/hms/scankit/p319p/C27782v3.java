package com.huawei.hms.scankit.p319p;

import android.os.Bundle;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.p317ml.scan.HmsScan;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import java.util.UUID;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.v3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27782v3 extends AbstractC27773u3 {

    /* renamed from: o */
    private static String f104792o = "AiDetect";

    /* renamed from: p */
    private static String f104793p = "defaultDetect";

    /* renamed from: h */
    private int f104794h;

    /* renamed from: i */
    protected String f104795i;

    /* renamed from: j */
    protected String f104796j;

    /* renamed from: k */
    protected long f104797k;

    /* renamed from: l */
    protected long f104798l;

    /* renamed from: m */
    protected long f104799m;

    /* renamed from: n */
    protected boolean f104800n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.v3$a */
    public class a extends SimpleDateFormat {
        public a(String str) {
            super(str);
            setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.v3$b */
    public class b extends LinkedHashMap<String, String> {
        public b() {
            C27782v3.this.m112143g();
            putAll(C27782v3.this.f104762b);
        }
    }

    /* renamed from: a */
    public void m112179a(long j11) {
        this.f104797k = j11;
    }

    /* renamed from: j */
    private void m112178j() {
        this.f104794h = -1001;
        this.f104795i = AbstractC27773u3.f104757d;
        this.f104796j = AbstractC27773u3.f104758e;
    }

    /* renamed from: a */
    public void m112180a(long j11, long j12, boolean z11) {
        this.f104798l = j11;
        this.f104799m = j12;
        this.f104800n = z11;
    }

    /* renamed from: c */
    public void m112182c(int i11) {
        this.f104794h = i11;
    }

    /* renamed from: i */
    public void m112184i() {
        try {
            if (m112142a()) {
                b bVar = new b();
                bVar.put("result", String.valueOf(this.f104794h));
                bVar.put(WiseOpenHianalyticsData.UNION_COSTTIME, String.valueOf(System.currentTimeMillis() - this.f104763c));
                bVar.put("scanType", this.f104795i);
                bVar.put("sceneType", this.f104796j);
                if (this.f104798l != 0 && this.f104799m != 0) {
                    if (this.f104800n) {
                        bVar.put("recognizeMode", f104792o);
                        bVar.put("defaultDetectTime", String.valueOf(this.f104798l - this.f104797k));
                        bVar.put("aiDetectTime", String.valueOf(this.f104799m - this.f104798l));
                    } else {
                        bVar.put("recognizeMode", f104793p);
                        bVar.put("defaultDetectTime", String.valueOf(this.f104798l - this.f104797k));
                    }
                    bVar.put("recognizeSuccessTime", String.valueOf(this.f104799m - this.f104797k));
                }
                C27578a4.m111023b().m111027b("60000", bVar);
                m112178j();
            }
        } catch (NullPointerException unused) {
            C27718o4.m111792b("HaLog60000", "nullPoint");
        } catch (Exception unused2) {
            C27718o4.m111792b("HaLog60000", "logEnd Exception");
        }
    }

    public C27782v3(Bundle bundle, String str) {
        super(bundle, DynamicModuleInitializer.getContext().getApplicationContext());
        this.f104794h = -1001;
        this.f104795i = AbstractC27773u3.f104757d;
        this.f104796j = AbstractC27773u3.f104758e;
        this.f104762b.put("callTime", new a("yyyyMMddHHmmss.SSS").format(Long.valueOf(System.currentTimeMillis())));
        this.f104762b.put(HiAnalyticsConstant.HaKey.BI_KEY_TRANSID, UUID.randomUUID().toString());
        this.f104762b.put("apiName", str);
    }

    /* renamed from: h */
    public void m112183h() {
        this.f104763c = System.currentTimeMillis();
    }

    /* renamed from: a */
    public void m112181a(HmsScan[] hmsScanArr) {
        if (hmsScanArr != null) {
            this.f104794h = hmsScanArr.length;
            for (HmsScan hmsScan : hmsScanArr) {
                this.f104795i = AbstractC27773u3.m112133a(hmsScan.scanType);
                this.f104796j = AbstractC27773u3.m112136b(hmsScan.scanTypeForm);
            }
        }
    }
}
