package com.tencent.open.log;

import android.text.TextUtils;
import com.tencent.open.log.C30407d;
import com.tencent.open.utils.C30426n;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.log.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30405b {

    /* renamed from: a */
    private static SimpleDateFormat f115750a = C30407d.b.m123165a("yy.MM.dd.HH");

    /* renamed from: b */
    private String f115751b;

    /* renamed from: c */
    private int f115752c;

    /* renamed from: d */
    private int f115753d;

    /* renamed from: e */
    private int f115754e;

    /* renamed from: f */
    private long f115755f;

    /* renamed from: g */
    private int f115756g;

    /* renamed from: h */
    private String f115757h;

    /* renamed from: i */
    private long f115758i;

    public C30405b() {
        this(Integer.MAX_VALUE, Integer.MAX_VALUE, 4096, "Tracer.File", 10000L, 10, ".log", Long.MAX_VALUE);
    }

    /* renamed from: c */
    private String m123147c(String str) {
        return "com.tencent.mobileqq_connectSdk." + str + ".log";
    }

    /* renamed from: d */
    private File m123148d(long j11) {
        String strM123147c = m123147c(m123146a(j11));
        String strM123294b = C30426n.m123294b();
        if (TextUtils.isEmpty(strM123294b) && strM123294b == null) {
            return null;
        }
        try {
            File file = new File(strM123294b, C30406c.f115773o);
            if (!file.exists()) {
                file.mkdirs();
            }
            return new File(file, strM123147c);
        } catch (Exception e11) {
            SLog.m123117e(SLog.TAG, "getWorkFile,get app specific file exception:", e11);
            return null;
        }
    }

    /* renamed from: a */
    public File m123149a() {
        return m123148d(System.currentTimeMillis());
    }

    /* renamed from: b */
    public String m123152b() {
        return this.f115751b;
    }

    public C30405b(int i11, int i12, int i13, String str, long j11, int i14, String str2, long j12) {
        this.f115751b = "Tracer.File";
        this.f115752c = Integer.MAX_VALUE;
        this.f115753d = Integer.MAX_VALUE;
        this.f115754e = 4096;
        this.f115755f = 10000L;
        this.f115756g = 10;
        this.f115757h = ".log";
        this.f115758i = Long.MAX_VALUE;
        m123153b(i11);
        m123150a(i12);
        m123157c(i13);
        m123151a(str);
        m123154b(j11);
        m123160d(i14);
        m123155b(str2);
        m123158c(j12);
    }

    /* renamed from: a */
    public static String m123146a(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        return new SimpleDateFormat("yy.MM.dd.HH").format(calendar.getTime());
    }

    /* renamed from: b */
    public void m123153b(int i11) {
        this.f115753d = i11;
    }

    /* renamed from: c */
    public int m123156c() {
        return this.f115754e;
    }

    /* renamed from: b */
    public void m123154b(long j11) {
        this.f115755f = j11;
    }

    /* renamed from: c */
    public void m123157c(int i11) {
        this.f115754e = i11;
    }

    /* renamed from: b */
    public void m123155b(String str) {
        this.f115757h = str;
    }

    /* renamed from: c */
    public void m123158c(long j11) {
        this.f115758i = j11;
    }

    /* renamed from: a */
    public void m123151a(String str) {
        this.f115751b = str;
    }

    /* renamed from: a */
    public void m123150a(int i11) {
        this.f115752c = i11;
    }

    /* renamed from: d */
    public int m123159d() {
        return this.f115756g;
    }

    /* renamed from: d */
    public void m123160d(int i11) {
        this.f115756g = i11;
    }
}
