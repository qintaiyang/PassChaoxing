package com.umeng.message.proguard;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.message.inapp.InAppMessageManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.umeng.message.proguard.a7 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC30999a7 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f119697a;

    /* renamed from: b */
    public final /* synthetic */ int f119698b;

    /* renamed from: c */
    public final /* synthetic */ int f119699c;

    /* renamed from: d */
    public final /* synthetic */ int f119700d;

    /* renamed from: e */
    public final /* synthetic */ int f119701e;

    /* renamed from: f */
    public final /* synthetic */ int f119702f;

    /* renamed from: g */
    public final /* synthetic */ int f119703g;

    /* renamed from: h */
    public final /* synthetic */ int f119704h;

    /* renamed from: i */
    public final /* synthetic */ int f119705i;

    /* renamed from: j */
    public final /* synthetic */ InAppMessageManager f119706j;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30999a7(InAppMessageManager inAppMessageManager, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f119706j = inAppMessageManager;
        this.f119697a = str;
        this.f119698b = i11;
        this.f119699c = i12;
        this.f119700d = i13;
        this.f119701e = i14;
        this.f119702f = i15;
        this.f119703g = i16;
        this.f119704h = i17;
        this.f119705i = i18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2 = "InAppMessageManager";
        NBSRunnableInstrumentation.preRunMethod(this);
        try {
            InAppMessageManager inAppMessageManager = this.f119706j;
            Cursor cursorQuery = inAppMessageManager.f119624a.getContentResolver().query(AbstractC31303y6.m126905c(inAppMessageManager.f119624a), null, "MsgId=?", new String[]{this.f119697a}, null);
            C31029b0 c31029b0 = cursorQuery != null ? cursorQuery.moveToFirst() : false ? new C31029b0(cursorQuery) : null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            try {
                if (c31029b0 != null) {
                    try {
                        String str3 = this.f119697a;
                        int i11 = this.f119698b;
                        int i12 = this.f119699c + c31029b0.f119773c;
                        int i13 = this.f119700d + c31029b0.f119774d;
                        int i14 = this.f119701e + c31029b0.f119775e;
                        int i15 = this.f119702f + c31029b0.f119776f;
                        int i16 = this.f119703g + c31029b0.f119777g;
                        int i17 = this.f119704h + c31029b0.f119778h;
                        int i18 = c31029b0.f119779i;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String[] strArr = {this.f119697a};
                        ContentResolver contentResolver = this.f119706j.f119624a.getContentResolver();
                        str = "InAppMessageManager";
                        Uri uriM126905c = AbstractC31303y6.m126905c(this.f119706j.f119624a);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("Time", Long.valueOf(jCurrentTimeMillis));
                        contentValues.put("MsgId", str3);
                        contentValues.put("MsgType", Integer.valueOf(i11));
                        contentValues.put("NumDisplay", Integer.valueOf(i12));
                        contentValues.put("NumOpenFull", Integer.valueOf(i13));
                        contentValues.put("NumOpenTop", Integer.valueOf(i14));
                        contentValues.put("NumOpenBottom", Integer.valueOf(i15));
                        contentValues.put("NumClose", Integer.valueOf(i16));
                        contentValues.put("NumDuration", Integer.valueOf(i17));
                        contentValues.put("NumCustom", Integer.valueOf(i18));
                        contentResolver.update(uriM126905c, contentValues, "MsgId=?", strArr);
                    } catch (Exception e11) {
                        e = e11;
                        UMLog.mutlInfo(str2, 0, "store in app cache log fail");
                        e.printStackTrace();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } else {
                    str = "InAppMessageManager";
                    String str4 = this.f119697a;
                    int i19 = this.f119698b;
                    int i21 = this.f119699c;
                    int i22 = this.f119700d;
                    int i23 = this.f119701e;
                    int i24 = this.f119702f;
                    int i25 = this.f119703g;
                    int i26 = this.f119704h;
                    int i27 = this.f119705i;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    ContentResolver contentResolver2 = this.f119706j.f119624a.getContentResolver();
                    Uri uriM126905c2 = AbstractC31303y6.m126905c(this.f119706j.f119624a);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("Time", Long.valueOf(jCurrentTimeMillis2));
                    contentValues2.put("MsgId", str4);
                    contentValues2.put("MsgType", Integer.valueOf(i19));
                    contentValues2.put("NumDisplay", Integer.valueOf(i21));
                    contentValues2.put("NumOpenFull", Integer.valueOf(i22));
                    contentValues2.put("NumOpenTop", Integer.valueOf(i23));
                    contentValues2.put("NumOpenBottom", Integer.valueOf(i24));
                    contentValues2.put("NumClose", Integer.valueOf(i25));
                    contentValues2.put("NumDuration", Integer.valueOf(i26));
                    contentValues2.put("NumCustom", Integer.valueOf(i27));
                    contentResolver2.insert(uriM126905c2, contentValues2);
                }
                str2 = str;
                UMLog.mutlInfo(str2, 2, "store in app cache log success");
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e12) {
                e = e12;
                str2 = str;
            }
        } catch (Exception e13) {
            e = e13;
        }
    }
}
