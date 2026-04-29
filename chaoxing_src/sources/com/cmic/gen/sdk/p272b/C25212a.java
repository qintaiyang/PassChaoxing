package com.cmic.gen.sdk.p272b;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.telephony.SubscriptionManager;
import com.cmic.gen.sdk.p279e.C25244c;
import com.cmic.gen.sdk.p279e.C25255n;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.cmic.gen.sdk.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25212a {

    /* renamed from: a */
    private static C25212a f95756a;

    /* renamed from: b */
    private static long f95757b;

    /* renamed from: c */
    private a f95758c = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.cmic.gen.sdk.b.a$a */
    public static class a {

        /* renamed from: a */
        private int f95761a = -1;

        /* renamed from: b */
        private int f95762b = -1;

        /* renamed from: a */
        public int m103022a() {
            return this.f95762b;
        }
    }

    /* renamed from: a */
    public static C25212a m103013a() {
        if (f95756a == null) {
            f95756a = new C25212a();
        }
        return f95756a;
    }

    /* renamed from: b */
    public a m103017b() {
        a aVar = this.f95758c;
        return aVar == null ? new a() : aVar;
    }

    private C25212a() {
    }

    /* renamed from: b */
    private void m103015b(Context context) {
        C25244c.m103188b("UMCTelephonyManagement", "readSimInfoDbStart");
        Uri uri = Uri.parse("content://telephony/siminfo");
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, new String[]{"_id", "sim_id"}, "sim_id>=?", new String[]{"0"}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("sim_id"));
                        int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                        if (this.f95758c.f95761a == -1 && this.f95758c.f95762b != -1 && this.f95758c.f95762b == i12) {
                            this.f95758c.f95761a = i11;
                            C25244c.m103188b("UMCTelephonyManagement", "通过读取sim db获取数据流量卡的卡槽值：" + i11);
                        }
                        if (this.f95758c.f95761a == i11) {
                            this.f95758c.f95762b = i12;
                        }
                    }
                }
            } catch (Exception unused) {
                C25244c.m103186a("UMCTelephonyManagement", "readSimInfoDb error");
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            C25244c.m103188b("UMCTelephonyManagement", "readSimInfoDbEnd");
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public void m103016a(Context context, boolean z11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        long jCurrentTimeMillis = System.currentTimeMillis() - f95757b;
        if (jCurrentTimeMillis >= 5000 || jCurrentTimeMillis <= 0) {
            this.f95758c = new a();
            if (z11) {
                m103014a(context);
                if (C25255n.m103255e() && C25255n.m103254d()) {
                    C25244c.m103188b("UMCTelephonyManagement", "华为手机兼容性处理");
                    if (this.f95758c.f95762b == 0 || this.f95758c.f95762b == 1) {
                        if (this.f95758c.f95761a == -1) {
                            a aVar = this.f95758c;
                            aVar.f95761a = aVar.f95762b;
                        }
                        this.f95758c.f95762b = -1;
                    }
                    if (this.f95758c.f95761a != -1 || this.f95758c.f95762b != -1) {
                        m103015b(context);
                    }
                }
                f95757b = System.currentTimeMillis();
            }
        }
    }

    /* renamed from: a */
    private void m103014a(Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 22) {
            this.f95758c.f95761a = -1;
            return;
        }
        SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(context.getApplicationContext());
        if (subscriptionManagerFrom != null) {
            try {
                if (this.f95758c.f95761a == -1 && i11 >= 24) {
                    this.f95758c.f95762b = SubscriptionManager.getDefaultDataSubscriptionId();
                    C25244c.m103188b("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配成功: dataSubId = " + this.f95758c.f95762b);
                    return;
                }
            } catch (Exception unused) {
                C25244c.m103186a("UMCTelephonyManagement", "android 7.0及以上手机getDefaultDataSubscriptionId适配失败");
            }
            try {
                Object objInvoke = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubId", null).invoke(subscriptionManagerFrom, null);
                if ((objInvoke instanceof Integer) || (objInvoke instanceof Long)) {
                    this.f95758c.f95762b = ((Integer) objInvoke).intValue();
                    C25244c.m103188b("UMCTelephonyManagement", "android 7.0以下手机getDefaultDataSubId适配成功: dataSubId = " + this.f95758c.f95762b);
                    return;
                }
            } catch (Exception unused2) {
                C25244c.m103186a("UMCTelephonyManagement", "readDefaultDataSubId-->getDefaultDataSubId 反射出错");
            }
            try {
                Object objInvoke2 = subscriptionManagerFrom.getClass().getMethod("getDefaultDataSubscriptionId", null).invoke(subscriptionManagerFrom, null);
                if ((objInvoke2 instanceof Integer) || (objInvoke2 instanceof Long)) {
                    this.f95758c.f95762b = ((Integer) objInvoke2).intValue();
                    C25244c.m103188b("UMCTelephonyManagement", "反射getDefaultDataSubscriptionId适配成功: dataSubId = " + this.f95758c.f95762b);
                }
            } catch (Exception unused3) {
                C25244c.m103186a("UMCTelephonyManagement", "getDefaultDataSubscriptionId-->getDefaultDataSubscriptionId 反射出错");
            }
        }
    }
}
