package com.huawei.hms.scankit.p319p;

import android.util.Log;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import com.huawei.hms.scankit.util.LoadOpencvJNIUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27705n1 {

    /* renamed from: a */
    private AbstractC27728p4 f104473a;

    /* renamed from: b */
    private C27723p f104474b;

    /* renamed from: c */
    private C27723p f104475c;

    /* renamed from: d */
    private C27723p f104476d;

    /* renamed from: e */
    private boolean f104477e;

    /* renamed from: g */
    private float f104479g;

    /* renamed from: f */
    private float f104478f = 0.0f;

    /* renamed from: h */
    private float f104480h = 0.0f;

    /* renamed from: j */
    private float f104482j = 1.778f;

    /* renamed from: k */
    private int f104483k = 0;

    /* renamed from: l */
    private int f104484l = 0;

    /* renamed from: i */
    public C27698m4 f104481i = new C27698m4();

    /* renamed from: a */
    public static C27758s6 m111719a(List<C27656i2> list, C27705n1 c27705n1) {
        for (C27656i2 c27656i2 : list) {
            if (C27746r3.f104632b || c27656i2.m111445h() > 0.4d) {
                int iM111447j = (int) c27656i2.m111447j();
                int iM111448k = (int) c27656i2.m111448k();
                if (iM111447j > c27705n1.f104473a.m111850c() / 3 && iM111447j < (c27705n1.f104473a.m111850c() * 2) / 3 && iM111448k > c27705n1.f104473a.m111849a() / 3 && iM111448k < (c27705n1.f104473a.m111849a() * 2) / 3) {
                    float fM111737c = c27705n1.m111737c(c27705n1.f104476d);
                    C27758s6 c27758s6 = new C27758s6(1.0f);
                    c27758s6.m112024a(fM111737c);
                    c27758s6.m112027a(c27656i2);
                    return c27758s6;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public C27758s6 m111732b(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27758s6 c27758s6M111043b;
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        try {
            c27758s6M111043b = c27656i2 != null ? c27579a5.m111043b(this.f104474b, this.f104475c, this.f104476d, map, this.f104481i, c27656i2) : c27579a5.m111043b(this.f104474b, this.f104475c, null, map, this.f104481i, null);
        } catch (C27573a unused) {
            c27758s6M111043b = null;
        }
        try {
            if (!C27746r3.f104633c && c27758s6M111043b != null && c27758s6M111043b.m112045k() == null && c27758s6M111043b.m112044j() != null && c27758s6M111043b.m112044j().length >= 3) {
                float fM111804b = C27722o8.m111804b(this.f104473a.m111850c(), this.f104473a.m111849a(), c27758s6M111043b.m112044j());
                if (Math.abs(1.0f - fM111804b) > 0.001d) {
                    this.f104480h = fM111804b;
                    this.f104477e = true;
                }
            }
            return c27758s6M111043b;
        } catch (C27573a unused2) {
            Log.e("DecodeProcessor", "decode2d AIScanException");
            return c27758s6M111043b;
        }
    }

    /* renamed from: c */
    public C27758s6 m111738c(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27656i2 c27656i22;
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        C27758s6 c27758s6M111038a = null;
        if (c27656i2 != null) {
            try {
                Log.i("DecodeProcessor", "decodeHarm start.");
                c27656i22 = c27656i2;
                c27758s6M111038a = c27579a5.m111038a(this.f104474b, this.f104475c, this.f104476d, map, this.f104481i, c27656i22);
            } catch (C27573a unused) {
                Log.e("DecodeProcessor", "decodeHarm AIScanException");
                return c27758s6M111038a;
            }
        } else {
            c27656i22 = c27656i2;
        }
        if (!C27746r3.f104633c && c27758s6M111038a != null && c27758s6M111038a.m112045k() == null && c27758s6M111038a.m112044j() != null && c27758s6M111038a.m112044j().length >= 3) {
            float fM111804b = C27722o8.m111804b(this.f104473a.m111850c(), this.f104473a.m111849a(), new C27776u6[]{new C27776u6(c27656i22.m111441d(), c27656i22.m111442e()), new C27776u6(c27656i22.m111441d() + c27656i22.m111443f(), c27656i22.m111442e()), new C27776u6(c27656i22.m111441d(), c27656i22.m111442e() + c27656i22.m111440c())});
            if (Math.abs(1.0f - fM111804b) > 0.001d) {
                this.f104480h = fM111804b;
                this.f104477e = true;
            }
            if (this.f104477e) {
                Log.i("DecodeProcessor", "decodeHarm need zoom");
            }
        }
        return c27758s6M111038a;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0092 A[Catch: a -> 0x00ea, TryCatch #2 {a -> 0x00ea, blocks: (B:10:0x003b, B:41:0x00f7, B:18:0x0060, B:20:0x006e, B:26:0x0088, B:28:0x0092, B:34:0x00a4, B:32:0x009c, B:17:0x005a, B:13:0x0049, B:15:0x004d), top: B:62:0x003b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7 A[Catch: a -> 0x00ea, TRY_ENTER, TRY_LEAVE, TryCatch #2 {a -> 0x00ea, blocks: (B:10:0x003b, B:41:0x00f7, B:18:0x0060, B:20:0x006e, B:26:0x0088, B:28:0x0092, B:34:0x00a4, B:32:0x009c, B:17:0x005a, B:13:0x0049, B:15:0x004d), top: B:62:0x003b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27758s6 m111741d(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27758s6 c27758s6Mo111040a;
        C27758s6 c27758s6Mo111040a2;
        float fMin;
        float fM111446i;
        float f11;
        float f12;
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        C27758s6 c27758s6Mo111040a3 = null;
        float f13 = 1.0f;
        try {
            if (c27656i2 != null) {
                if (this.f104476d != null) {
                    fMin = Math.min(r8.m111814e(), this.f104476d.m111812c()) / 800.0f;
                    if (fMin < 1.25f) {
                        fMin = 1.0f;
                    }
                    try {
                        C27723p c27723pM111695h = this.f104481i.m111695h(this.f104476d, fMin);
                        try {
                            try {
                                c27758s6Mo111040a2 = c27579a5.mo111040a(c27723pM111695h, map);
                            } catch (C27573a unused) {
                                if (C27746r3.f104647q) {
                                    c27758s6Mo111040a3 = c27579a5.mo111040a(this.f104481i.m111694g(this.f104476d, fMin), map);
                                }
                                fM111446i = (c27656i2.m111446i() + 180.0f) % 90.0f;
                                if (C27746r3.f104633c && c27656i2.m111445h() > 0.8d && (fM111446i < 3.0f || fM111446i > 87.0f)) {
                                    AbstractC27728p4 abstractC27728p4M111757c = c27723pM111695h.m111806a().m111757c();
                                    if (fM111446i >= 3.0f) {
                                        f12 = fM111446i * (-2.0f);
                                    } else if (fM111446i > 87.0f) {
                                        f12 = 2.0f * (90.0f - fM111446i);
                                    } else {
                                        f11 = 0.0f;
                                        c27758s6Mo111040a2 = c27579a5.mo111040a(new C27723p(new C27618e4(new C27620e6(LoadOpencvJNIUtil.imageRotate(abstractC27728p4M111757c.mo111305b(), abstractC27728p4M111757c.m111849a(), abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), abstractC27728p4M111757c.m111850c(), f11, 1.0d), abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), 0, 0, abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), false))), map);
                                        c27758s6Mo111040a3 = c27758s6Mo111040a2;
                                    }
                                    f11 = f12;
                                    c27758s6Mo111040a2 = c27579a5.mo111040a(new C27723p(new C27618e4(new C27620e6(LoadOpencvJNIUtil.imageRotate(abstractC27728p4M111757c.mo111305b(), abstractC27728p4M111757c.m111849a(), abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), abstractC27728p4M111757c.m111850c(), f11, 1.0d), abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), 0, 0, abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), false))), map);
                                    c27758s6Mo111040a3 = c27758s6Mo111040a2;
                                }
                                if (c27758s6Mo111040a3 != null) {
                                }
                                return m111718a(c27758s6Mo111040a3, f13, 0, 0);
                            }
                        } catch (C27573a unused2) {
                            Log.e("DecodeProcessor", "decodePdf417  AIScanException");
                            fM111446i = (c27656i2.m111446i() + 180.0f) % 90.0f;
                            if (C27746r3.f104633c) {
                                AbstractC27728p4 abstractC27728p4M111757c2 = c27723pM111695h.m111806a().m111757c();
                                if (fM111446i >= 3.0f) {
                                }
                                f11 = f12;
                                c27758s6Mo111040a2 = c27579a5.mo111040a(new C27723p(new C27618e4(new C27620e6(LoadOpencvJNIUtil.imageRotate(abstractC27728p4M111757c2.mo111305b(), abstractC27728p4M111757c2.m111849a(), abstractC27728p4M111757c2.m111850c(), abstractC27728p4M111757c2.m111849a(), abstractC27728p4M111757c2.m111850c(), f11, 1.0d), abstractC27728p4M111757c2.m111850c(), abstractC27728p4M111757c2.m111849a(), 0, 0, abstractC27728p4M111757c2.m111850c(), abstractC27728p4M111757c2.m111849a(), false))), map);
                                c27758s6Mo111040a3 = c27758s6Mo111040a2;
                            }
                            if (c27758s6Mo111040a3 != null) {
                            }
                            return m111718a(c27758s6Mo111040a3, f13, 0, 0);
                        }
                    } catch (C27573a unused3) {
                        f13 = fMin;
                        Log.e("DecodeProcessor", "decodePdf417 AIScanException");
                        return m111718a(c27758s6Mo111040a3, f13, 0, 0);
                    }
                } else {
                    c27758s6Mo111040a2 = c27579a5.mo111040a(this.f104474b, map);
                    fMin = 1.0f;
                }
                c27758s6Mo111040a3 = c27758s6Mo111040a2;
                if (c27758s6Mo111040a3 != null) {
                    C27676k2.m111596a(c27758s6Mo111040a3.m112044j(), fMin, c27656i2);
                } else {
                    f13 = fMin;
                }
            } else {
                int iMin = Math.min(this.f104474b.m111814e(), this.f104474b.m111812c());
                if (iMin > 1080) {
                    float f14 = iMin / 1080.0f;
                    if (f14 >= 1.25f) {
                        f13 = f14;
                    }
                }
                try {
                    c27758s6Mo111040a = c27579a5.mo111040a(this.f104481i.m111681a(this.f104474b, f13), map);
                } catch (C27573a unused4) {
                    c27758s6Mo111040a = c27579a5.mo111040a(this.f104481i.m111684b(this.f104475c, f13), map);
                }
                c27758s6Mo111040a3 = c27758s6Mo111040a;
            }
        } catch (C27573a unused5) {
        }
        return m111718a(c27758s6Mo111040a3, f13, 0, 0);
    }

    /* renamed from: e */
    public C27758s6 m111743e(List<BarcodeFormat> list, C27656i2 c27656i2) {
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        if (c27656i2 == null) {
            C27758s6 c27758s6M111729a = m111729a(map);
            if (c27758s6M111729a != null && c27758s6M111729a.m112045k() == null && C27746r3.f104647q) {
                C27746r3.f104643m = true;
                c27758s6M111729a = m111729a(map);
                C27746r3.f104643m = false;
            }
            if (c27758s6M111729a == null || c27758s6M111729a.m112045k() != null || !C27746r3.f104648r) {
                return c27758s6M111729a;
            }
            C27746r3.f104644n = true;
            C27758s6 c27758s6M111729a2 = m111729a(map);
            C27746r3.f104644n = false;
            return c27758s6M111729a2;
        }
        C27746r3.f104642l = true;
        C27758s6 c27758s6M111730a = m111730a(map, c27656i2);
        C27746r3.f104642l = false;
        if (c27758s6M111730a != null && c27758s6M111730a.m112045k() == null && C27746r3.f104646p) {
            C27746r3.f104643m = true;
            c27758s6M111730a = m111745g(list, c27656i2);
            C27746r3.f104643m = false;
        }
        if (c27758s6M111730a != null && c27758s6M111730a.m112045k() == null && C27746r3.f104647q) {
            C27746r3.f104644n = true;
            c27758s6M111730a = m111730a(map, c27656i2);
            C27746r3.f104644n = false;
        }
        if ((c27758s6M111730a != null && c27758s6M111730a.m112045k() != null) || !C27746r3.f104648r) {
            return c27758s6M111730a;
        }
        C27746r3.f104645o = true;
        C27758s6 c27758s6M111730a2 = m111730a(map, c27656i2);
        C27746r3.f104645o = false;
        return c27758s6M111730a2;
    }

    /* renamed from: f */
    public C27758s6 m111744f(List<BarcodeFormat> list, C27656i2 c27656i2) throws C27573a {
        float f11;
        C27723p c27723p;
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        try {
            AbstractC27728p4 abstractC27728p4M111757c = c27656i2 != null ? this.f104476d.m111806a().m111757c() : this.f104473a;
            if (!C27746r3.f104631a || (this.f104474b.m111814e() <= 800 && this.f104474b.m111812c() <= 800)) {
                f11 = 1.0f;
            } else {
                float fM111814e = (this.f104474b.m111814e() > this.f104474b.m111812c() ? this.f104474b.m111814e() : this.f104474b.m111812c()) / 800.0f;
                abstractC27728p4M111757c = this.f104481i.m111695h(new C27723p(new C27737q3(abstractC27728p4M111757c)), fM111814e).m111806a().m111757c();
                f11 = fM111814e;
            }
            AbstractC27728p4 abstractC27728p4 = abstractC27728p4M111757c;
            if (abstractC27728p4 == null) {
                throw C27573a.m110993a();
            }
            if (!C27746r3.f104631a || C27746r3.f104632b) {
                c27723p = new C27723p(new C27737q3(abstractC27728p4));
            } else {
                C27751s c27751sM111720a = m111720a(abstractC27728p4.mo111305b(), abstractC27728p4.m111850c(), abstractC27728p4.m111849a(), false);
                c27723p = new C27723p(new C27737q3(abstractC27728p4));
                c27723p.m111810a(c27751sM111720a);
            }
            C27579a5 c27579a5 = new C27579a5();
            try {
                C27758s6 c27758s6Mo111040a = c27579a5.mo111040a(c27723p, map);
                if (c27758s6Mo111040a == null || c27758s6Mo111040a.m112045k() == null) {
                    throw C27573a.m110993a();
                }
                C27676k2.m111596a(c27758s6Mo111040a.m112044j(), f11, c27656i2);
                return c27758s6Mo111040a;
            } catch (C27573a unused) {
                return m111712a(c27579a5, abstractC27728p4, c27723p, map, f11, c27656i2);
            }
        } catch (C27573a unused2) {
            Log.e("DecodeProcessor", "decodeQRMulti AIScanException");
            return null;
        }
    }

    /* renamed from: g */
    public C27758s6 m111745g(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27723p c27723pM111694g;
        C27723p c27723p;
        C27758s6 c27758s6Mo111040a;
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        float fM111814e = 1.0f;
        if (c27656i2 == null) {
            if (!C27746r3.f104631a || (this.f104474b.m111814e() <= 500 && this.f104474b.m111812c() <= 500)) {
                c27723pM111694g = this.f104474b;
            } else {
                fM111814e = (this.f104474b.m111814e() > this.f104474b.m111812c() ? this.f104474b.m111814e() : this.f104474b.m111812c()) / 500.0f;
                c27723pM111694g = this.f104481i.m111686c(this.f104474b, fM111814e);
            }
        } else if (!C27746r3.f104631a || (c27723p = this.f104476d) == null || (c27723p.m111814e() <= 500 && this.f104476d.m111812c() <= 500)) {
            c27723pM111694g = this.f104476d;
        } else {
            fM111814e = (this.f104476d.m111814e() > this.f104476d.m111812c() ? this.f104476d.m111814e() : this.f104476d.m111812c()) / 500.0f;
            c27723pM111694g = this.f104481i.m111694g(this.f104476d, fM111814e);
        }
        try {
            c27758s6Mo111040a = c27579a5.mo111040a(c27723pM111694g, map);
            if (c27758s6Mo111040a != null) {
                try {
                    if (c27758s6Mo111040a.m112045k() != null) {
                        C27676k2.m111596a(c27758s6Mo111040a.m112044j(), fM111814e, c27656i2);
                    }
                } catch (C27573a unused) {
                    Log.e("DecodeProcessor", "decodeQRSimple AIScanException");
                    return c27758s6Mo111040a;
                }
            }
            return c27758s6Mo111040a;
        } catch (C27573a unused2) {
            c27758s6Mo111040a = null;
        }
    }

    /* renamed from: h */
    public C27758s6 m111746h(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        C27758s6 c27758s6M111044c = null;
        if (c27656i2 != null) {
            try {
                c27758s6M111044c = c27579a5.m111044c(this.f104476d, this.f104481i, map, c27656i2);
            } catch (C27573a unused) {
                Log.e("DecodeProcessor", "decode2d AIScanException");
                return c27758s6M111044c;
            }
        }
        if (!C27746r3.f104633c && c27758s6M111044c != null && c27758s6M111044c.m112045k() == null && c27758s6M111044c.m112044j() != null && c27758s6M111044c.m112044j().length >= 3) {
            float fM111804b = C27722o8.m111804b(this.f104473a.m111850c(), this.f104473a.m111849a(), c27758s6M111044c.m112044j());
            if (Math.abs(1.0f - fM111804b) > 0.001d) {
                this.f104480h = fM111804b;
                this.f104477e = true;
            }
        }
        return c27758s6M111044c;
    }

    public C27705n1(AbstractC27728p4 abstractC27728p4) {
        this.f104477e = false;
        this.f104479g = 0.0f;
        this.f104473a = abstractC27728p4;
        this.f104474b = new C27723p(new C27737q3(this.f104473a));
        this.f104475c = new C27723p(new C27618e4(this.f104473a));
        this.f104477e = false;
        this.f104479g = 0.0f;
    }

    /* renamed from: b */
    private C27723p m111725b(C27723p c27723p) {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        if (iM111814e < iM111812c) {
            if (iM111812c / iM111814e <= 1.2d) {
                return c27723p;
            }
            int i11 = (int) (iM111814e * 1.2d);
            int i12 = (iM111812c - i11) / 2;
            this.f104484l = i12;
            return c27723p.m111807a(0, i12, iM111814e, i11);
        }
        if (iM111814e / iM111812c <= 1.2d) {
            return c27723p;
        }
        int i13 = (int) (iM111812c * 1.2d);
        int i14 = (iM111814e - i13) / 2;
        this.f104483k = i14;
        return c27723p.m111807a(i14, 0, i13, iM111812c);
    }

    /* renamed from: a */
    public C27723p m111727a() {
        return this.f104474b;
    }

    /* renamed from: a */
    public static C27758s6 m111714a(C27705n1 c27705n1) {
        float fM111737c = c27705n1.m111737c(c27705n1.f104474b);
        C27758s6 c27758s6 = new C27758s6(1.0f);
        c27758s6.m112031b(fM111737c);
        c27758s6.m112033b(new C27656i2(false, 0.0f, 0.0f, c27705n1.f104474b.m111814e(), c27705n1.f104474b.m111814e(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
        return c27758s6;
    }

    /* renamed from: b */
    public void m111733b(C27656i2 c27656i2) {
        try {
            if (C27746r3.f104631a) {
                C27676k2.m111597a(C27746r3.f104632b, this.f104474b, c27656i2);
                this.f104476d = c27656i2.f104279l;
            }
        } catch (C27573a unused) {
            Log.e("DecodeProcessor", "cropAndRotate AIScanException");
        }
    }

    /* renamed from: c */
    public float m111737c(C27723p c27723p) {
        if (((c27723p == null || (c27723p.m111806a() == null && c27723p.m111806a().m111757c() == null)) ? null : c27723p.m111806a().m111757c().mo111305b()) == null) {
            return 1.0f;
        }
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        long j11 = 0;
        for (int i11 = iM111812c / 4; i11 < (iM111812c * 3) / 4; i11++) {
            for (int i12 = iM111814e / 4; i12 < (iM111814e * 3) / 4; i12++) {
                j11 += r0[(i11 * iM111814e) + i12] & 255;
            }
        }
        return (j11 / r0.length) * 4;
    }

    /* renamed from: a */
    public static boolean m111723a(List<C27656i2> list, boolean z11) {
        if (!z11 && !C27746r3.f104632b) {
            float[] fArrM111724a = m111724a(list.get(0));
            float fM111709a = m111709a(fArrM111724a);
            C27746r3.f104655y = fArrM111724a;
            if (fM111709a >= 0.6f) {
                C27746r3.f104656z++;
            } else {
                C27746r3.f104656z = 1;
            }
            C27718o4.m111794d("DecodeProcessor", "iou: " + fM111709a + " focusAreaFrameCount: " + C27746r3.f104656z);
            if (C27746r3.f104656z < 8) {
                return false;
            }
            C27718o4.m111794d("DecodeProcessor", "need area focus");
            C27746r3.f104656z = 1;
            return true;
        }
        C27746r3.f104655y = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        C27746r3.f104656z = 0;
        return false;
    }

    /* renamed from: b */
    public boolean m111734b() {
        return this.f104477e;
    }

    /* renamed from: b */
    public boolean m111735b(List<C27656i2> list) {
        int i11;
        for (C27656i2 c27656i2 : list) {
            boolean z11 = c27656i2.m111444g() == 1.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z12 = c27656i2.m111444g() == 1.0f && ((double) c27656i2.m111445h()) > 0.4d;
            boolean z13 = c27656i2.m111444g() == 2.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z14 = c27656i2.m111444g() == 3.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z15 = c27656i2.m111444g() == 6.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z16 = c27656i2.m111444g() == 7.0f && ((double) c27656i2.m111445h()) > 0.7d;
            if (z12 || z13 || z14 || z15 || z16) {
                if (!z11 && !m111722a(this.f104474b, c27656i2) && (i11 = C27746r3.f104641k) <= 4) {
                    C27746r3.f104641k = i11 + 2;
                } else {
                    C27746r3.f104641k = 0;
                    float fM111804b = C27722o8.m111804b(this.f104473a.m111850c(), this.f104473a.m111849a(), new C27776u6[]{new C27776u6(c27656i2.m111441d(), c27656i2.m111442e()), new C27776u6(c27656i2.m111441d() + c27656i2.m111443f(), c27656i2.m111442e()), new C27776u6(c27656i2.m111441d(), c27656i2.m111442e() + c27656i2.m111440c())});
                    if (fM111804b > 1.001f) {
                        this.f104479g = fM111804b;
                        this.f104477e = true;
                    }
                }
            }
        }
        return this.f104477e;
    }

    /* renamed from: c */
    public float m111736c() {
        return this.f104478f;
    }

    /* renamed from: c */
    public boolean m111739c(List<C27656i2> list) {
        int i11;
        for (C27656i2 c27656i2 : list) {
            boolean z11 = c27656i2.m111444g() == 1.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z12 = c27656i2.m111444g() == 1.0f && ((double) c27656i2.m111445h()) > 0.4d;
            boolean z13 = c27656i2.m111444g() == 2.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z14 = c27656i2.m111444g() == 3.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z15 = c27656i2.m111444g() == 4.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z16 = c27656i2.m111444g() == 5.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z17 = c27656i2.m111444g() == 6.0f && ((double) c27656i2.m111445h()) > 0.7d;
            boolean z18 = c27656i2.m111444g() == 7.0f && ((double) c27656i2.m111445h()) > 0.7d;
            if (z12 || z13 || z14 || z17 || z18 || z15 || z16) {
                if (!z11 && !m111722a(this.f104474b, c27656i2) && (i11 = C27746r3.f104641k) <= 4) {
                    C27746r3.f104641k = i11 + 2;
                } else {
                    C27746r3.f104641k = 0;
                    float fM111804b = C27722o8.m111804b(this.f104473a.m111850c(), this.f104473a.m111849a(), new C27776u6[]{new C27776u6(c27656i2.m111441d(), c27656i2.m111442e()), new C27776u6(c27656i2.m111441d() + c27656i2.m111443f(), c27656i2.m111442e()), new C27776u6(c27656i2.m111441d(), c27656i2.m111442e() + c27656i2.m111440c())});
                    if (fM111804b > 1.001f) {
                        this.f104479g = fM111804b;
                        return true;
                    }
                }
            }
        }
        return this.f104477e;
    }

    /* renamed from: e */
    public float m111742e() {
        return this.f104479g;
    }

    /* renamed from: d */
    public float m111740d() {
        return this.f104480h;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27758s6 m111730a(Map<EnumC27685l1, Object> map, C27656i2 c27656i2) throws C27573a {
        C27723p c27723p;
        float f11;
        C27758s6 c27758s6;
        C27656i2 c27656i22;
        Map<EnumC27685l1, Object> map2;
        C27758s6 c27758s62;
        C27723p c27723p2;
        C27705n1 c27705n1;
        C27758s6 c27758s6M111716a;
        float fM111802a;
        C27579a5 c27579a5 = new C27579a5();
        C27723p c27723p3 = this.f104476d;
        C27758s6 c27758s63 = null;
        if (c27723p3 == null) {
            return null;
        }
        C27746r3.f104638h = true;
        int iM111814e = c27723p3.m111814e() > this.f104476d.m111812c() ? this.f104476d.m111814e() : this.f104476d.m111812c();
        if (C27746r3.f104631a && iM111814e > 500) {
            float f12 = iM111814e / 500.0f;
            if (f12 < 1.0f) {
                f12 = 1.0f;
            }
            c27723p = this.f104481i.m111694g(this.f104476d, f12);
            f11 = f12;
        } else {
            c27723p = this.f104476d;
            f11 = 1.0f;
        }
        try {
            if (C27746r3.f104645o) {
                c27723p = new C27723p(new C27737q3(C27671j7.m111575b(c27723p.m111806a().m111757c())));
            }
            C27758s6 c27758s6Mo111040a = c27579a5.mo111040a(c27723p, map);
            if (c27758s6Mo111040a != null) {
                try {
                    if (c27758s6Mo111040a.m112045k() != null || c27758s6Mo111040a.m112044j() == null || c27758s6Mo111040a.m112044j().length < 3) {
                        c27758s6 = null;
                    } else {
                        c27758s6 = new C27758s6(null, null, c27758s6Mo111040a.m112044j(), BarcodeFormat.QR_CODE);
                        try {
                            c27758s6Mo111040a = m111717a(c27723p, map, c27758s6Mo111040a, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                        } catch (C27573a unused) {
                            c27723p2 = c27723p;
                            c27758s62 = c27758s6Mo111040a;
                            map2 = map;
                            c27656i22 = c27656i2;
                            c27705n1 = this;
                        }
                    }
                    c27758s63 = c27758s6Mo111040a;
                    if (c27758s63 != null) {
                        try {
                            if (c27758s63.m112045k() != null) {
                                C27676k2.m111596a(c27758s63.m112044j(), f11, c27656i2);
                                return c27758s63;
                            }
                        } catch (C27573a unused2) {
                            C27723p c27723p4 = c27723p;
                            c27758s62 = c27758s63;
                            c27723p2 = c27723p4;
                            c27705n1 = this;
                            map2 = map;
                            c27656i22 = c27656i2;
                            c27758s6M111716a = c27705n1.m111716a(c27723p2, c27758s62, c27758s6, c27579a5, map2, f11, c27656i22);
                            if (c27758s6M111716a != null) {
                            }
                            C27676k2.m111596a(c27758s6M111716a.m112044j(), f11, c27656i22);
                            fM111802a = C27722o8.m111802a(c27705n1.f104473a.m111850c(), c27705n1.f104473a.m111849a(), c27758s6M111716a.m112044j());
                            if (Math.abs(1.0f - fM111802a) > 0.001d) {
                            }
                            return c27758s6M111716a;
                        }
                    }
                    throw C27573a.m110993a();
                } catch (C27573a unused3) {
                    c27758s6 = null;
                    c27758s63 = c27758s6Mo111040a;
                    C27723p c27723p42 = c27723p;
                    c27758s62 = c27758s63;
                    c27723p2 = c27723p42;
                    c27705n1 = this;
                    map2 = map;
                    c27656i22 = c27656i2;
                    c27758s6M111716a = c27705n1.m111716a(c27723p2, c27758s62, c27758s6, c27579a5, map2, f11, c27656i22);
                    if (c27758s6M111716a != null) {
                    }
                    C27676k2.m111596a(c27758s6M111716a.m112044j(), f11, c27656i22);
                    fM111802a = C27722o8.m111802a(c27705n1.f104473a.m111850c(), c27705n1.f104473a.m111849a(), c27758s6M111716a.m112044j());
                    if (Math.abs(1.0f - fM111802a) > 0.001d) {
                    }
                    return c27758s6M111716a;
                }
            }
        } catch (C27573a unused4) {
            c27758s6 = null;
        }
        c27758s6M111716a = c27705n1.m111716a(c27723p2, c27758s62, c27758s6, c27579a5, map2, f11, c27656i22);
        if ((c27758s6M111716a != null || c27758s6M111716a.m112045k() == null) && !C27746r3.f104633c && c27758s6M111716a != null && c27758s6M111716a.m112044j() != null && c27758s6M111716a.m112044j().length >= 3) {
            C27676k2.m111596a(c27758s6M111716a.m112044j(), f11, c27656i22);
            fM111802a = C27722o8.m111802a(c27705n1.f104473a.m111850c(), c27705n1.f104473a.m111849a(), c27758s6M111716a.m112044j());
            if (Math.abs(1.0f - fM111802a) > 0.001d) {
                c27705n1.f104478f = fM111802a;
                c27705n1.f104477e = true;
            }
        }
        return c27758s6M111716a;
    }

    /* renamed from: b */
    public static boolean m111726b(C27723p c27723p, C27656i2 c27656i2) {
        if (C27746r3.f104631a && !C27746r3.f104632b) {
            float fM111441d = c27656i2.m111441d();
            float fM111442e = c27656i2.m111442e();
            float fM111443f = c27656i2.m111443f();
            float fM111440c = c27656i2.m111440c();
            float f11 = fM111441d - ((fM111443f * 0.2f) / 2.0f);
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            float f12 = fM111442e - ((0.2f * fM111440c) / 2.0f);
            float f13 = f12 >= 0.0f ? f12 : 0.0f;
            float fM111814e = (fM111443f * 1.2f) + f11;
            if (fM111814e > c27723p.m111814e()) {
                fM111814e = c27723p.m111814e();
            }
            float fM111812c = (fM111440c * 1.2f) + f13;
            if (fM111812c > c27723p.m111812c()) {
                fM111812c = c27723p.m111812c();
            }
            List<C27656i2> listM111593a = C27676k2.m111593a(C27746r3.f104632b, c27723p.m111807a((int) f11, (int) f13, (int) (fM111814e - f11), (int) (fM111812c - f13)), 0, true);
            if (!listM111593a.isEmpty() && listM111593a.get(0).m111444g() == 6.0f) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static float m111709a(float[] fArr) {
        float[] fArr2 = C27746r3.f104655y;
        float f11 = fArr2[2] - fArr2[0];
        float f12 = fArr2[3];
        float f13 = fArr2[1];
        float f14 = f11 * (f12 - f13);
        if (f14 == 0.0d) {
            return 0.0f;
        }
        float f15 = fArr[2] - fArr[0];
        float f16 = fArr[3];
        float f17 = fArr[1];
        float f18 = f14 + (f15 * (f16 - f17));
        float fMax = Math.max(f13, f17);
        float fMin = Math.min(C27746r3.f104655y[3], fArr[3]);
        float fMax2 = Math.max(C27746r3.f104655y[0], fArr[0]);
        float fMin2 = Math.min(C27746r3.f104655y[2], fArr[2]);
        if (fMax >= fMin || fMax2 >= fMin2) {
            return 0.0f;
        }
        float f19 = (fMin - fMax) * (fMin2 - fMax2);
        return (f19 / (f18 - f19)) * 1.0f;
    }

    /* renamed from: a */
    public static float[] m111724a(C27656i2 c27656i2) {
        return new float[]{c27656i2.f104286s, c27656i2.f104285r, r0 + c27656i2.f104284q, r2 + c27656i2.f104283p};
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4 A[Catch: a -> 0x00b7, TryCatch #0 {a -> 0x00b7, blocks: (B:38:0x008e, B:40:0x00a4, B:42:0x00aa, B:44:0x00b2, B:45:0x00b6), top: B:101:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4 A[Catch: a -> 0x0107, TryCatch #1 {a -> 0x0107, blocks: (B:56:0x00d1, B:58:0x00f4, B:60:0x00fa, B:62:0x0102, B:63:0x0106), top: B:102:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167 A[Catch: a -> 0x01f3, TRY_LEAVE, TryCatch #4 {a -> 0x01f3, blocks: (B:72:0x011d, B:74:0x0167, B:88:0x01bc, B:90:0x01c9, B:92:0x01cf, B:94:0x01d4, B:95:0x01ea, B:97:0x01ee, B:98:0x01f2, B:76:0x0185, B:78:0x018b, B:80:0x0191, B:82:0x0196, B:83:0x01b0, B:85:0x01b4, B:86:0x01b8), top: B:106:0x011d, inners: #3 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111716a(C27723p c27723p, C27758s6 c27758s6, C27758s6 c27758s62, C27579a5 c27579a5, Map<EnumC27685l1, Object> map, float f11, C27656i2 c27656i2) throws C27573a {
        C27758s6 c27758s6Mo111040a;
        C27758s6 c27758s63;
        C27758s6 c27758s6Mo111040a2;
        C27758s6 c27758s6Mo111040a3;
        byte[] bArrQRCornerDetect;
        try {
            if (C27746r3.f104631a) {
                c27723p.m111810a(m111720a(c27723p.m111813d(), c27723p.m111814e(), c27723p.m111812c(), false));
                c27758s6Mo111040a = c27579a5.mo111040a(c27723p, map);
                if (c27758s6Mo111040a != null) {
                    try {
                        if (c27758s6Mo111040a.m112045k() == null && c27758s6Mo111040a.m112044j() != null && c27758s6Mo111040a.m112044j().length >= 3) {
                            c27758s63 = new C27758s6(null, null, c27758s6Mo111040a.m112044j(), BarcodeFormat.QR_CODE);
                            try {
                                c27758s6Mo111040a = m111717a(c27723p, map, c27758s6Mo111040a, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                            } catch (C27573a unused) {
                                if (c27758s6Mo111040a != null) {
                                    try {
                                        c27758s6Mo111040a2 = c27579a5.mo111040a(m111711a(c27723p.m111813d(), c27723p.m111814e(), c27723p.m111812c()), map);
                                        if (c27758s6Mo111040a2 == null) {
                                        }
                                        throw C27573a.m110993a();
                                    } catch (C27573a unused2) {
                                        Log.e("DecodeProcessor", "decodeQRUseDetResHard sharpenMethod AIScanException");
                                        if ((c27758s6Mo111040a == null || c27758s6Mo111040a.m112045k() == null) && (C27746r3.f104654x || (!C27746r3.f104633c && C27746r3.f104647q))) {
                                            try {
                                                C27723p c27723p2 = new C27723p(new C27618e4(c27723p.m111806a().m111757c()));
                                                c27723p2.m111810a(c27723p.m111811b().m111983d());
                                                c27758s6Mo111040a3 = c27579a5.mo111040a(c27723p2, map);
                                                if (c27758s6Mo111040a3 == null && c27758s6Mo111040a3.m112045k() != null) {
                                                    C27676k2.m111596a(c27758s6Mo111040a3.m112044j(), f11, c27656i2);
                                                    return c27758s6Mo111040a3;
                                                }
                                                throw C27573a.m110993a();
                                            } catch (C27573a unused3) {
                                                Log.e("DecodeProcessor", "decodeQRUseDetResHard InvMethod AIScanException");
                                                if (c27758s6Mo111040a != null) {
                                                    try {
                                                        int iMax = (int) Math.max(c27656i2.m111441d(), 0.0f);
                                                        int iMax2 = (int) Math.max(c27656i2.m111442e(), 0.0f);
                                                        int iMin = (int) Math.min(c27656i2.m111443f(), this.f104473a.m111850c() - iMax);
                                                        int iMin2 = (int) Math.min(c27656i2.m111440c(), this.f104473a.m111849a() - iMax2);
                                                        float[] fArr = new float[8];
                                                        bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f104473a.mo111303a(iMax, iMax2, iMin, iMin2).mo111305b(), iMin, iMin2, fArr);
                                                        if (bArrQRCornerDetect.length != 0) {
                                                        }
                                                    } catch (C27573a unused4) {
                                                        Log.e("DecodeProcessor", "decodeQRUseDetResHard CornerMethod AIScanException");
                                                        return c27758s63;
                                                    }
                                                } else {
                                                    int iMax3 = (int) Math.max(c27656i2.m111441d(), 0.0f);
                                                    int iMax22 = (int) Math.max(c27656i2.m111442e(), 0.0f);
                                                    int iMin3 = (int) Math.min(c27656i2.m111443f(), this.f104473a.m111850c() - iMax3);
                                                    int iMin22 = (int) Math.min(c27656i2.m111440c(), this.f104473a.m111849a() - iMax22);
                                                    float[] fArr2 = new float[8];
                                                    bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f104473a.mo111303a(iMax3, iMax22, iMin3, iMin22).mo111305b(), iMin3, iMin22, fArr2);
                                                    if (bArrQRCornerDetect.length != 0) {
                                                    }
                                                }
                                                return c27758s63;
                                            }
                                        }
                                        if ((c27758s6Mo111040a != null || c27758s6Mo111040a.m112045k() == null) && C27746r3.f104642l && !C27746r3.f104632b) {
                                            int iMax32 = (int) Math.max(c27656i2.m111441d(), 0.0f);
                                            int iMax222 = (int) Math.max(c27656i2.m111442e(), 0.0f);
                                            int iMin32 = (int) Math.min(c27656i2.m111443f(), this.f104473a.m111850c() - iMax32);
                                            int iMin222 = (int) Math.min(c27656i2.m111440c(), this.f104473a.m111849a() - iMax222);
                                            float[] fArr22 = new float[8];
                                            bArrQRCornerDetect = LoadOpencvJNIUtil.QRCornerDetect(this.f104473a.mo111303a(iMax32, iMax222, iMin32, iMin222).mo111305b(), iMin32, iMin222, fArr22);
                                            if (bArrQRCornerDetect.length != 0) {
                                                C27723p c27723p3 = new C27723p(new C27679k5(new C27620e6(bArrQRCornerDetect, 256, 256, 0, 0, 256, 256, false)));
                                                try {
                                                    C27758s6 c27758s6Mo111040a4 = c27579a5.mo111040a(c27723p3, map);
                                                    if (c27758s6Mo111040a4 != null && c27758s6Mo111040a4.m112045k() != null) {
                                                        C27776u6[] c27776u6Arr = new C27776u6[4];
                                                        int i11 = 0;
                                                        for (int i12 = 4; i11 < i12; i12 = 4) {
                                                            int i13 = i11 * 2;
                                                            c27776u6Arr[i11] = new C27776u6(fArr22[i13] + iMax32, fArr22[i13 + 1] + iMax222);
                                                            i11++;
                                                        }
                                                        c27758s6Mo111040a4.m112035b(c27776u6Arr);
                                                        return c27758s6Mo111040a4;
                                                    }
                                                    throw C27573a.m110993a();
                                                } catch (C27573a unused5) {
                                                    c27723p3.m111810a(m111720a(bArrQRCornerDetect, 256, 256, false));
                                                    C27758s6 c27758s6Mo111040a5 = c27579a5.mo111040a(c27723p3, map);
                                                    if (c27758s6Mo111040a5 != null && c27758s6Mo111040a5.m112045k() != null) {
                                                        C27776u6[] c27776u6Arr2 = new C27776u6[4];
                                                        for (int i14 = 0; i14 < 4; i14++) {
                                                            int i15 = i14 * 2;
                                                            c27776u6Arr2[i14] = new C27776u6(fArr22[i15] + iMax32, fArr22[i15 + 1] + iMax222);
                                                        }
                                                        c27758s6Mo111040a5.m112035b(c27776u6Arr2);
                                                        return c27758s6Mo111040a5;
                                                    }
                                                    throw C27573a.m110993a();
                                                }
                                            }
                                        }
                                        return c27758s63;
                                    }
                                }
                                c27758s6Mo111040a2 = c27579a5.mo111040a(m111711a(c27723p.m111813d(), c27723p.m111814e(), c27723p.m111812c()), map);
                                if (c27758s6Mo111040a2 == null) {
                                }
                                throw C27573a.m110993a();
                                if (c27758s6Mo111040a == null) {
                                }
                                if (c27758s6Mo111040a != null) {
                                }
                                return c27758s63;
                            }
                        }
                        if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112045k() != null) {
                            C27676k2.m111596a(c27758s6Mo111040a.m112044j(), f11, c27656i2);
                            return c27758s6Mo111040a;
                        }
                    } catch (C27573a unused6) {
                        c27758s63 = c27758s62;
                        if ((c27758s6Mo111040a != null || c27758s6Mo111040a.m112045k() == null) && C27746r3.f104633c && !C27746r3.f104632b) {
                            c27758s6Mo111040a2 = c27579a5.mo111040a(m111711a(c27723p.m111813d(), c27723p.m111814e(), c27723p.m111812c()), map);
                            if (c27758s6Mo111040a2 == null && c27758s6Mo111040a2.m112045k() != null) {
                                C27676k2.m111596a(c27758s6Mo111040a2.m112044j(), f11, c27656i2);
                                return c27758s6Mo111040a2;
                            }
                            throw C27573a.m110993a();
                        }
                        if (c27758s6Mo111040a == null) {
                            C27723p c27723p22 = new C27723p(new C27618e4(c27723p.m111806a().m111757c()));
                            c27723p22.m111810a(c27723p.m111811b().m111983d());
                            c27758s6Mo111040a3 = c27579a5.mo111040a(c27723p22, map);
                            if (c27758s6Mo111040a3 == null) {
                            }
                            throw C27573a.m110993a();
                        }
                        C27723p c27723p222 = new C27723p(new C27618e4(c27723p.m111806a().m111757c()));
                        c27723p222.m111810a(c27723p.m111811b().m111983d());
                        c27758s6Mo111040a3 = c27579a5.mo111040a(c27723p222, map);
                        if (c27758s6Mo111040a3 == null) {
                        }
                        throw C27573a.m110993a();
                        if (c27758s6Mo111040a != null) {
                        }
                        return c27758s63;
                    }
                }
            }
            throw C27573a.m110993a();
        } catch (C27573a unused7) {
            c27758s6Mo111040a = c27758s6;
        }
    }

    /* renamed from: a */
    public C27758s6 m111729a(Map<EnumC27685l1, Object> map) {
        AbstractC27728p4 abstractC27728p4M111757c;
        float f11;
        C27705n1 c27705n1;
        C27758s6 c27758s6Mo111040a;
        C27579a5 c27579a5 = new C27579a5();
        AbstractC27728p4 abstractC27728p4 = this.f104473a;
        if (!C27746r3.f104631a || (this.f104474b.m111814e() <= 800 && this.f104474b.m111812c() <= 800)) {
            abstractC27728p4M111757c = abstractC27728p4;
            f11 = 1.0f;
        } else {
            float fMax = Math.max(this.f104474b.m111814e(), this.f104474b.m111812c()) / 800.0f;
            if (C27746r3.f104633c && (this.f104474b.m111814e() > this.f104474b.m111812c() * this.f104482j || this.f104474b.m111812c() > this.f104474b.m111814e() * this.f104482j)) {
                fMax = Math.min(this.f104474b.m111814e(), this.f104474b.m111812c()) / 860.0f;
            }
            abstractC27728p4M111757c = this.f104481i.m111688d(this.f104474b, fMax).m111806a().m111757c();
            f11 = fMax;
        }
        if (abstractC27728p4M111757c == null) {
            return null;
        }
        C27723p c27723p = new C27723p(new C27737q3(abstractC27728p4M111757c));
        C27670j6.m111570a(this.f104473a);
        try {
            if (C27746r3.f104631a) {
                c27723p.m111810a(m111720a(abstractC27728p4M111757c.mo111305b(), abstractC27728p4M111757c.m111850c(), abstractC27728p4M111757c.m111849a(), false));
            }
            c27758s6Mo111040a = c27579a5.mo111040a(c27723p, map);
        } catch (C27573a unused) {
            Log.e("DecodeProcessor", "decodeQRUseFullImg AIScanException");
        }
        if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112045k() != null) {
            return m111718a(c27758s6Mo111040a, f11, 0, 0);
        }
        C27758s6 c27758s6 = (c27758s6Mo111040a == null || c27758s6Mo111040a.m112044j() == null || c27758s6Mo111040a.m112044j().length < 3) ? null : new C27758s6(null, null, c27758s6Mo111040a.m112044j(), BarcodeFormat.QR_CODE);
        C27758s6 c27758s62 = c27758s6 == null ? new C27758s6(null, null, null, BarcodeFormat.QR_CODE) : c27758s6;
        if (C27746r3.f104633c) {
            c27705n1 = this;
            c27758s62 = c27705n1.m111713a(c27579a5, abstractC27728p4M111757c, c27758s62, map, f11, 0, 0);
        } else {
            c27705n1 = this;
        }
        if (c27758s62 != null && c27758s62.m112045k() != null) {
            return c27758s62;
        }
        if (c27758s62 != null && c27758s62.m112044j() != null) {
            c27758s6 = c27758s62;
        }
        if (!C27746r3.f104633c && c27758s6 != null && c27758s6.m112044j() != null && c27758s6.m112044j().length >= 3) {
            m111718a(c27758s6, f11, 0, 0);
            float fM111802a = C27722o8.m111802a(c27705n1.f104473a.m111850c(), c27705n1.f104473a.m111849a(), c27758s6.m112044j());
            if (Math.abs(1.0f - fM111802a) > 0.001d) {
                c27705n1.f104478f = fM111802a;
                c27705n1.f104477e = true;
            }
        }
        return c27758s6;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C27758s6 m111713a(C27579a5 c27579a5, AbstractC27728p4 abstractC27728p4, C27758s6 c27758s6, Map<EnumC27685l1, Object> map, float f11, int i11, int i12) {
        C27723p c27723p;
        C27758s6 c27758s6M111717a;
        C27758s6 c27758s6Mo111040a;
        C27723p c27723p2 = null;
        if (!C27746r3.f104631a) {
            return null;
        }
        try {
            c27723p = new C27723p(new C27737q3(abstractC27728p4));
            try {
                c27758s6Mo111040a = c27579a5.mo111040a(c27723p, map);
            } catch (C27573a unused) {
                c27723p2 = c27723p;
                Log.e("DecodeProcessor", "decodeQRUseFullImgTryHard AIScanException");
                c27723p = c27723p2;
                if (c27758s6 != null) {
                }
                return m111715a(c27723p, c27579a5, abstractC27728p4, c27758s6, map, f11);
            }
        } catch (C27573a unused2) {
        }
        if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112045k() != null) {
            return m111718a(c27758s6Mo111040a, f11, i11, i12);
        }
        if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112044j() != null && c27758s6Mo111040a.m112044j().length >= 3) {
            c27758s6.m112035b(c27758s6Mo111040a.m112044j());
        }
        if (c27758s6 != null) {
            try {
                if (c27758s6.m112044j() != null && c27758s6.m112044j().length >= 3 && !C27746r3.f104643m && (c27758s6M111717a = m111717a(c27723p, map, c27758s6, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d})) != null && c27758s6M111717a.m112045k() != null) {
                    return m111718a(c27758s6M111717a, f11, i11, i12);
                }
            } catch (C27573a unused3) {
                Log.e("DecodeProcessor", "decodeQRUseFullImgTryHard AIScanException");
            }
        }
        return m111715a(c27723p, c27579a5, abstractC27728p4, c27758s6, map, f11);
    }

    /* renamed from: a */
    private C27758s6 m111715a(C27723p c27723p, C27579a5 c27579a5, AbstractC27728p4 abstractC27728p4, C27758s6 c27758s6, Map<EnumC27685l1, Object> map, float f11) {
        C27758s6 c27758s6Mo111040a = null;
        try {
            C27670j6.m111571a(this.f104473a, c27758s6);
            if (C27746r3.f104633c && C27746r3.f104652v[1]) {
                C27746r3.f104649s = true;
                c27758s6Mo111040a = c27579a5.mo111040a(this.f104474b, map);
                C27746r3.f104649s = false;
                if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112045k() != null) {
                    return m111718a(c27758s6Mo111040a, f11, 0, 0);
                }
            }
        } catch (C27573a unused) {
            C27746r3.f104649s = false;
        }
        float fM111814e = c27723p.m111814e() / c27723p.m111812c();
        if (fM111814e < 1.0f) {
            fM111814e = 1.0f / fM111814e;
        }
        if (!C27746r3.f104643m && !C27746r3.f104644n) {
            double d11 = fM111814e;
            if (d11 > 1.27d && d11 < 1.272d) {
                C27746r3.f104651u = true;
                try {
                    c27758s6Mo111040a = c27579a5.mo111040a(new C27723p(new C27618e4(abstractC27728p4)), map);
                    if (c27758s6Mo111040a != null && c27758s6Mo111040a.m112045k() != null) {
                        return m111718a(c27758s6Mo111040a, f11, 0, 0);
                    }
                } catch (C27573a unused2) {
                    Log.e("DecodeProcessor", "decodeQRUseFullImgTryHardSpecialCase AIScanException");
                }
                C27746r3.f104651u = false;
            }
        }
        return c27758s6Mo111040a;
    }

    /* renamed from: a */
    private C27758s6 m111712a(C27579a5 c27579a5, AbstractC27728p4 abstractC27728p4, C27723p c27723p, Map<EnumC27685l1, Object> map, float f11, C27656i2 c27656i2) throws C27573a {
        C27723p c27723p2;
        C27758s6 c27758s6Mo111040a;
        C27723p c27723p3;
        C27758s6 c27758s6M111717a = null;
        if (C27746r3.f104631a && !C27746r3.f104632b) {
            try {
                c27723p3 = new C27723p(new C27737q3(abstractC27728p4));
                try {
                    c27758s6M111717a = c27579a5.mo111040a(c27723p3, map);
                    if (c27758s6M111717a != null && c27758s6M111717a.m112045k() != null) {
                        C27676k2.m111596a(c27758s6M111717a.m112044j(), f11, c27656i2);
                        return c27758s6M111717a;
                    }
                } catch (C27573a unused) {
                    c27723p = c27723p3;
                    Log.e("DecodeProcessor", "decodeQRMultiHard AIScanException");
                    c27723p3 = c27723p;
                    if (c27758s6M111717a != null) {
                        try {
                            c27758s6M111717a = m111717a(c27723p3, map, c27758s6M111717a, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                            if (c27758s6M111717a != null) {
                                C27676k2.m111596a(c27758s6M111717a.m112044j(), f11, c27656i2);
                                return c27758s6M111717a;
                            }
                        } catch (C27573a unused2) {
                            Log.e("DecodeProcessor", "decodeQRMultiHard AIScanException");
                        }
                    }
                    c27723p2 = new C27723p(new C27618e4(abstractC27728p4));
                    c27758s6Mo111040a = c27579a5.mo111040a(c27723p2, map);
                    if (c27758s6Mo111040a == null) {
                    }
                    throw C27573a.m110993a();
                }
            } catch (C27573a unused3) {
            }
            if (c27758s6M111717a != null && c27758s6M111717a.m112044j() != null && c27758s6M111717a.m112044j().length >= 3) {
                c27758s6M111717a = m111717a(c27723p3, map, c27758s6M111717a, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d});
                if (c27758s6M111717a != null && c27758s6M111717a.m112045k() != null) {
                    C27676k2.m111596a(c27758s6M111717a.m112044j(), f11, c27656i2);
                    return c27758s6M111717a;
                }
            }
        }
        c27723p2 = new C27723p(new C27618e4(abstractC27728p4));
        try {
            c27758s6Mo111040a = c27579a5.mo111040a(c27723p2, map);
            if (c27758s6Mo111040a == null && c27758s6Mo111040a.m112045k() != null) {
                C27676k2.m111596a(c27758s6Mo111040a.m112044j(), f11, c27656i2);
                return c27758s6Mo111040a;
            }
            throw C27573a.m110993a();
        } catch (C27573a unused4) {
            if (C27746r3.f104631a && !C27746r3.f104632b && c27758s6M111717a != null && c27758s6M111717a.m112044j() != null && c27758s6M111717a.m112044j().length >= 3 && (c27758s6M111717a = m111717a(c27723p2, map, c27758s6M111717a, new double[]{0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 1.0d})) != null && c27758s6M111717a.m112045k() != null) {
                C27676k2.m111596a(c27758s6M111717a.m112044j(), f11, c27656i2);
            }
            return c27758s6M111717a;
        }
    }

    /* renamed from: a */
    public C27758s6 m111728a(List<BarcodeFormat> list, C27656i2 c27656i2) {
        C27758s6 c27758s6M111039a;
        C27579a5 c27579a5 = new C27579a5();
        HashMap map = new HashMap();
        map.put(EnumC27685l1.f104399c, list);
        if (C27746r3.f104633c) {
            map.put(EnumC27685l1.f104400d, Boolean.valueOf(C27746r3.f104633c));
        }
        try {
            if (c27656i2 != null) {
                c27758s6M111039a = c27579a5.m111039a(this.f104474b, this.f104476d, map, this.f104481i, c27656i2);
            } else {
                c27758s6M111039a = c27579a5.m111039a(this.f104474b, (C27723p) null, map, this.f104481i, (C27656i2) null);
            }
        } catch (C27573a unused) {
            Log.e("DecodeProcessor", "decode1d AIScanException");
            c27758s6M111039a = null;
        }
        C27758s6 c27758s6 = c27758s6M111039a;
        if (c27758s6 != null || C27746r3.f104632b || c27656i2 == null || !C27746r3.f104633c || c27656i2.m111445h() >= 0.8d) {
            return c27758s6;
        }
        float fM111446i = c27656i2.m111446i() % 180.0f;
        boolean z11 = ((double) c27656i2.m111440c()) > ((double) this.f104474b.m111812c()) * 0.97d && ((fM111446i < 5.0f && fM111446i > -5.0f) || fM111446i < -175.0f || fM111446i > 175.0f);
        boolean z12 = ((double) c27656i2.m111438b()) > ((double) this.f104474b.m111814e()) * 0.97d && ((fM111446i < 95.0f && fM111446i > 85.0f) || (fM111446i < -85.0f && fM111446i > -95.0f));
        if (!z11 && !z12) {
            return c27758s6;
        }
        this.f104481i.m111682a();
        try {
            return c27579a5.m111039a(this.f104474b, (C27723p) null, map, this.f104481i, (C27656i2) null);
        } catch (C27573a unused2) {
            Log.e("DecodeProcessor", "decode1d AIScanException");
            return c27758s6;
        }
    }

    /* renamed from: a */
    public List<C27656i2> m111731a(int i11, boolean z11) {
        List<C27656i2> listM111593a;
        ArrayList arrayList = new ArrayList();
        if (!C27746r3.f104631a) {
            return arrayList;
        }
        boolean z12 = C27746r3.f104632b;
        if (!z12) {
            byte[] bArrM112425c = C27810y4.m112425c();
            byte[] bArrM112421a = C27810y4.m112421a();
            byte[] bArrM112423b = C27810y4.m112423b();
            LoadOpencvJNIUtil.setModel(bArrM112425c, bArrM112425c.length, bArrM112421a, bArrM112421a.length, bArrM112423b, bArrM112423b.length);
            C27723p c27723pM111710a = this.f104474b;
            long jCurrentTimeMillis = System.currentTimeMillis() % 10;
            boolean z13 = jCurrentTimeMillis % 2 == 0;
            boolean z14 = jCurrentTimeMillis % 3 == 0;
            if (i11 == 0 && !C27746r3.f104633c && z13) {
                c27723pM111710a = m111725b(this.f104474b);
            } else if (i11 == 0 && !C27746r3.f104633c && z14) {
                c27723pM111710a = m111710a(m111725b(this.f104474b));
            }
            listM111593a = C27676k2.m111593a(C27746r3.f104632b, c27723pM111710a, i11, z11);
        } else {
            listM111593a = C27676k2.m111593a(z12, this.f104474b, i11, z11);
        }
        m111721a(listM111593a);
        return listM111593a;
    }

    /* renamed from: a */
    private C27723p m111710a(C27723p c27723p) {
        int iM111814e = c27723p.m111814e();
        int iM111812c = c27723p.m111812c();
        int i11 = (int) (iM111814e * 0.75d);
        int i12 = (int) (iM111812c * 0.75d);
        int i13 = (iM111814e - i11) / 2;
        this.f104483k += i13;
        int i14 = (iM111812c - i12) / 2;
        this.f104484l += i14;
        return c27723p.m111807a(i13, i14, i11, i12);
    }

    /* renamed from: a */
    private void m111721a(List<C27656i2> list) {
        for (C27656i2 c27656i2 : list) {
            c27656i2.m111437a(this.f104473a.m111850c(), this.f104473a.m111849a(), this.f104483k, this.f104484l);
            float fMin = Math.min(Math.abs(c27656i2.m111446i() % 90.0f), 90.0f - Math.abs(c27656i2.m111446i() % 90.0f));
            if (c27656i2.m111440c() * c27656i2.m111443f() > this.f104473a.m111849a() * 0.9f * this.f104473a.m111850c() && fMin < 5.0f) {
                c27656i2.m111439b(this.f104473a.m111850c(), this.f104473a.m111849a());
            }
        }
    }

    /* renamed from: a */
    private C27758s6 m111717a(C27723p c27723p, Map<EnumC27685l1, Object> map, C27758s6 c27758s6, double[] dArr) throws C27573a {
        C27758s6 c27758s6Mo111040a;
        if (c27723p == null) {
            return null;
        }
        C27579a5 c27579a5 = new C27579a5();
        int[] iArr = {0, 0};
        byte[] bArrM111604a = C27681k7.m111604a(c27723p, map, c27758s6, iArr, dArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        C27620e6 c27620e6 = new C27620e6(bArrM111604a, i11, i12, 0, 0, i11, i12, false);
        try {
            c27758s6Mo111040a = c27579a5.mo111040a(new C27723p(new C27737q3(c27620e6)), map);
            if (c27758s6Mo111040a != null) {
                try {
                    if (c27758s6Mo111040a.m112045k() != null) {
                        C27776u6[] c27776u6ArrM111607a = C27681k7.m111607a(c27758s6Mo111040a.m112044j(), c27723p.m111814e(), c27723p.m111812c(), dArr);
                        c27758s6Mo111040a.m112023a();
                        c27758s6Mo111040a.m112035b(c27776u6ArrM111607a);
                        return c27758s6Mo111040a;
                    }
                } catch (C27573a unused) {
                    C27723p c27723p2 = new C27723p(new C27618e4(c27620e6));
                    try {
                        C27758s6 c27758s6Mo111040a2 = c27579a5.mo111040a(c27723p2, map);
                        if (c27758s6Mo111040a2 != null && c27758s6Mo111040a2.m112045k() != null) {
                            C27776u6[] c27776u6ArrM111607a2 = C27681k7.m111607a(c27758s6Mo111040a2.m112044j(), c27723p.m111814e(), c27723p.m111812c(), dArr);
                            c27758s6Mo111040a2.m112023a();
                            c27758s6Mo111040a2.m112035b(c27776u6ArrM111607a2);
                            return c27758s6Mo111040a2;
                        }
                        throw C27573a.m110993a();
                    } catch (C27573a unused2) {
                        c27723p2.m111810a(m111720a(c27620e6.mo111305b(), c27620e6.m111850c(), c27620e6.m111849a(), false));
                        try {
                            C27758s6 c27758s6Mo111040a3 = c27579a5.mo111040a(c27723p2, map);
                            if (c27758s6Mo111040a3 != null && c27758s6Mo111040a3.m112045k() != null) {
                                C27776u6[] c27776u6ArrM111607a3 = C27681k7.m111607a(c27758s6Mo111040a3.m112044j(), c27723p.m111814e(), c27723p.m111812c(), dArr);
                                c27758s6Mo111040a3.m112023a();
                                c27758s6Mo111040a3.m112035b(c27776u6ArrM111607a3);
                                return c27758s6Mo111040a3;
                            }
                            throw C27573a.m110993a();
                        } catch (C27573a unused3) {
                            Log.e("DecodeProcessor", "rotatedQRBinarizer  AIScanException");
                            return c27758s6Mo111040a;
                        }
                    }
                }
            }
            throw C27573a.m110993a();
        } catch (C27573a unused4) {
            c27758s6Mo111040a = c27758s6;
        }
    }

    /* renamed from: a */
    private C27758s6 m111718a(C27758s6 c27758s6, float f11, int i11, int i12) {
        if (c27758s6 != null && c27758s6.m112044j().length == 4 && (Math.abs(f11 - 1.0f) >= 1.0E-6f || i11 != 0 || i12 != 0)) {
            C27776u6[] c27776u6Arr = new C27776u6[4];
            for (int i13 = 0; i13 < 4; i13++) {
                c27776u6Arr[i13] = new C27776u6((c27758s6.m112044j()[i13].m112153b() * f11) + i11, (c27758s6.m112044j()[i13].m112154c() * f11) + i12);
            }
            c27758s6.m112023a();
            c27758s6.m112029a(c27776u6Arr);
        }
        return c27758s6;
    }

    /* renamed from: a */
    public static C27751s m111720a(byte[] bArr, int i11, int i12, boolean z11) throws C27573a {
        int i13 = i11 / 11;
        byte[] bArrAdaptivebinary = LoadOpencvJNIUtil.adaptivebinary(bArr, i12, i11, (i13 + (i13 % 2)) - 1, z11);
        if (bArrAdaptivebinary != null) {
            C27751s c27751s = new C27751s(i11, i12);
            for (int i14 = 0; i14 < i12; i14++) {
                for (int i15 = 0; i15 < i11; i15++) {
                    if (bArrAdaptivebinary[(i14 * i11) + i15] == 0) {
                        c27751s.m111982c(i15, i14);
                    }
                }
            }
            return c27751s;
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    public static C27723p m111711a(byte[] bArr, int i11, int i12) throws C27573a {
        byte[] bArrSharpen = LoadOpencvJNIUtil.sharpen(bArr, i12, i11);
        if (bArrSharpen != null) {
            return new C27723p(new C27618e4(new C27620e6(bArrSharpen, i11, i12, 0, 0, i11, i12, false)));
        }
        throw C27573a.m110993a();
    }

    /* renamed from: a */
    private static boolean m111722a(C27723p c27723p, C27656i2 c27656i2) {
        if (C27746r3.f104631a && !C27746r3.f104632b) {
            float fM111441d = c27656i2.m111441d();
            float fM111442e = c27656i2.m111442e();
            float fM111443f = c27656i2.m111443f();
            float fM111440c = c27656i2.m111440c();
            float f11 = fM111441d - ((fM111443f * 0.2f) / 2.0f);
            if (f11 < 0.0f) {
                f11 = 0.0f;
            }
            float f12 = fM111442e - ((0.2f * fM111440c) / 2.0f);
            float f13 = f12 >= 0.0f ? f12 : 0.0f;
            float fM111814e = (fM111443f * 1.2f) + f11;
            if (fM111814e > c27723p.m111814e()) {
                fM111814e = c27723p.m111814e();
            }
            float fM111812c = (fM111440c * 1.2f) + f13;
            if (fM111812c > c27723p.m111812c()) {
                fM111812c = c27723p.m111812c();
            }
            float f14 = fM111814e - f11;
            float f15 = fM111812c - f13;
            if (f14 < c27723p.m111814e() / 2.0f && f15 < c27723p.m111812c() / 2.0f) {
                for (C27656i2 c27656i22 : C27676k2.m111593a(C27746r3.f104632b, c27723p.m111807a((int) f11, (int) f13, (int) f14, (int) f15), 0, true)) {
                    boolean z11 = c27656i22.m111444g() == 1.0f && ((double) c27656i22.m111445h()) > 0.5d;
                    boolean z12 = c27656i2.m111444g() == 2.0f && c27656i22.m111444g() == 2.0f && ((double) c27656i22.m111445h()) > 0.7d;
                    boolean z13 = c27656i2.m111444g() == 3.0f && c27656i22.m111444g() == 3.0f && ((double) c27656i22.m111445h()) > 0.7d;
                    boolean z14 = c27656i2.m111444g() == 7.0f && c27656i22.m111444g() == 7.0f && ((double) c27656i22.m111445h()) > 0.7d;
                    boolean z15 = c27656i2.m111444g() == 6.0f && c27656i22.m111444g() == 6.0f && ((double) c27656i22.m111445h()) > 0.7d;
                    if (z11 || z12 || z13 || z14 || z15) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }
}
