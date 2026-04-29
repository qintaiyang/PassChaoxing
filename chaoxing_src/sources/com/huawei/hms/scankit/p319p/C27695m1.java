package com.huawei.hms.scankit.p319p;

import android.graphics.Bitmap;
import android.util.Log;
import com.huawei.hms.feature.DynamicModuleInitializer;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.m1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27695m1 {

    /* renamed from: a */
    private static boolean f104430a = true;

    /* renamed from: b */
    private static boolean f104431b;

    /* renamed from: c */
    private static boolean f104432c;

    /* renamed from: d */
    private static int f104433d;

    /* renamed from: e */
    private static LinkedList<C27656i2> f104434e = new LinkedList<>();

    /* renamed from: f */
    private static LinkedList<C27600c6> f104435f = new LinkedList<>();

    /* renamed from: g */
    private static LinkedList<C27600c6> f104436g = new LinkedList<>();

    /* renamed from: h */
    private static boolean f104437h;

    /* renamed from: i */
    private static boolean f104438i;

    /* renamed from: j */
    private static long f104439j;

    /* renamed from: k */
    private static boolean f104440k;

    /* renamed from: a */
    public static C27758s6 m111654a(List<BarcodeFormat> list, C27705n1 c27705n1) {
        if (list.size() > 0) {
            return c27705n1.m111743e(list, null);
        }
        return null;
    }

    /* renamed from: b */
    public static C27758s6[] m111666b(Bitmap bitmap, C27803x6 c27803x6) {
        byte[] bArrMo111305b = null;
        try {
            c27803x6.f104907a = bitmap.getWidth();
            c27803x6.f104908b = bitmap.getHeight();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.flip();
            bArrMo111305b = new C27700m6(c27803x6.f104907a, c27803x6.f104908b, byteBufferAllocate).mo111305b();
            byteBufferAllocate.clear();
        } catch (IllegalArgumentException unused) {
            C27718o4.m111792b("exception", "IllegalArgumentException");
        } catch (Exception unused2) {
            C27718o4.m111792b("exception", "Exception");
        } catch (OutOfMemoryError unused3) {
            C27718o4.m111792b("exception", "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused4) {
            C27718o4.m111792b("exception", "UnsatisfiedLinkError");
        } catch (UnsupportedOperationException unused5) {
            C27718o4.m111792b("exception", "UnsupportedArgumentException");
        }
        return m111669c(bArrMo111305b, c27803x6);
    }

    static {
        f104437h = !C27746r3.f104631a || C27746r3.f104633c;
        f104438i = false;
        f104440k = false;
        if (DynamicModuleInitializer.getContext() == null) {
            Log.e("ScankitDecode", "static initializer: context null");
            return;
        }
        Log.i("ScankitDecode", "static initializer: InitModuleBegin");
        C27810y4.m112424c(DynamicModuleInitializer.getContext(), "detect.ms");
        C27810y4.m112420a(DynamicModuleInitializer.getContext(), "angle.ms");
        C27810y4.m112422b(DynamicModuleInitializer.getContext(), "corner.ms");
        Log.i("ScankitDecode", "static initializer: InitModuleEnd");
    }

    /* renamed from: c */
    public static C27758s6[] m111669c(byte[] bArr, C27803x6 c27803x6) {
        C27758s6[] c27758s6Arr = new C27758s6[0];
        try {
            return m111664a(bArr, c27803x6, true);
        } catch (IllegalArgumentException unused) {
            C27718o4.m111792b("exception", "IllegalArgumentException");
            return c27758s6Arr;
        } catch (UnsupportedOperationException unused2) {
            C27718o4.m111792b("exception", "UnsupportedArgumentException");
            return c27758s6Arr;
        } catch (Exception unused3) {
            C27718o4.m111792b("exception", "Exception");
            return c27758s6Arr;
        } catch (OutOfMemoryError unused4) {
            C27718o4.m111792b("exception", "OutOfMemoryError");
            return c27758s6Arr;
        } catch (UnsatisfiedLinkError unused5) {
            C27718o4.m111792b("exception", "UnsatisfiedLinkError");
            return c27758s6Arr;
        }
    }

    /* renamed from: a */
    public static C27758s6[] m111661a(Bitmap bitmap, C27803x6 c27803x6) {
        C27718o4.m111792b("scankit mul", "start decodeMultiCode pre");
        byte[] bArrMo111305b = null;
        try {
            c27803x6.f104907a = bitmap.getWidth();
            c27803x6.f104908b = bitmap.getHeight();
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.flip();
            bArrMo111305b = new C27700m6(c27803x6.f104907a, c27803x6.f104908b, byteBufferAllocate).mo111305b();
            byteBufferAllocate.clear();
        } catch (IllegalArgumentException unused) {
            C27718o4.m111792b("exception", "IllegalArgumentException");
        } catch (Exception unused2) {
            C27718o4.m111792b("exception", "Exception");
        } catch (OutOfMemoryError unused3) {
            C27718o4.m111792b("exception", "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused4) {
            C27718o4.m111792b("exception", "UnsatisfiedLinkError");
        } catch (UnsupportedOperationException unused5) {
            C27718o4.m111792b("exception", "UnsupportedArgumentException");
        }
        C27718o4.m111792b("scankit mul", "end decodeMultiCode pre");
        return m111668b(bArrMo111305b, c27803x6);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C27758s6[] m111667b(AbstractC27728p4 abstractC27728p4, C27803x6 c27803x6) {
        C27758s6 c27758s6M111654a;
        ?? r17;
        C27758s6 c27758s6;
        boolean zM111734b;
        float fMax;
        boolean zM111723a;
        C27718o4.m111794d("ScankitDecode", "scankit mode:FULLSDK21200301 VERSION_NAME: 2.12.0.301");
        C27746r3.m111951a(c27803x6);
        List<C27656i2> arrayList = new ArrayList<>();
        if (c27803x6.f104907a >= 30 && c27803x6.f104908b >= 30 && abstractC27728p4 != null) {
            List<List<BarcodeFormat>> listM111748a = C27707n3.m111748a(c27803x6.f104909c);
            List<BarcodeFormat> list = listM111748a.get(0);
            List<BarcodeFormat> list2 = listM111748a.get(1);
            List<BarcodeFormat> list3 = listM111748a.get(2);
            List<BarcodeFormat> list4 = listM111748a.get(3);
            List<BarcodeFormat> list5 = listM111748a.get(4);
            C27705n1 c27705n1 = new C27705n1(abstractC27728p4);
            C27718o4.m111794d("Scankit", "Start decoding the full image");
            C27758s6 c27758s62 = null;
            if (!f104430a || f104432c) {
                c27758s6M111654a = null;
            } else {
                c27758s6M111654a = m111654a(list, c27705n1);
                f104438i = false;
                f104439j = System.currentTimeMillis();
            }
            if (m111660a(c27758s6M111654a)) {
                C27718o4.m111794d("Scankit", "detection start.");
                arrayList = c27705n1.m111731a(0, C27746r3.f104647q);
                r17 = 0;
                r17 = 0;
                r17 = 0;
                r17 = 0;
                r17 = 0;
                C27718o4.m111794d("Scankit", "detection results size: " + arrayList.size());
                if (arrayList.size() > 0) {
                    C27718o4.m111794d("Scankit", "Start decoding  with detection");
                    c27758s6M111654a = m111665b(arrayList, c27705n1, listM111748a);
                    f104438i = true;
                } else {
                    C27718o4.m111794d("Scankit", "Start decoding  without detection");
                    if (C27746r3.f104633c || !C27746r3.f104631a || C27746r3.f104632b) {
                        if (m111660a(c27758s6M111654a) && list3.size() > 0) {
                            c27758s6M111654a = c27705n1.m111741d(list3, null);
                        }
                        if (m111660a(c27758s6M111654a) && list2.size() > 0 && f104437h) {
                            c27758s6M111654a = c27705n1.m111728a(list2, (C27656i2) null);
                        }
                        if (m111660a(c27758s6M111654a) && list5.size() > 0) {
                            c27758s6M111654a = c27705n1.m111732b(list5, (C27656i2) null);
                        }
                        if (m111660a(c27758s6M111654a) && list4.size() > 0) {
                            c27758s6M111654a = c27705n1.m111732b(list4, (C27656i2) null);
                        }
                    }
                }
            } else {
                r17 = 0;
            }
            C27718o4.m111794d("Scankit", "Decoding completed");
            boolean z11 = (f104430a || !f104431b || f104432c) ? false : true;
            if (c27803x6.f104911e && m111660a(c27758s6M111654a) && z11) {
                c27758s6M111654a = m111654a(list, c27705n1);
                f104431b = r17;
            }
            if (C27746r3.f104633c) {
                c27758s6 = null;
                zM111734b = false;
                fMax = 1.0f;
            } else {
                zM111734b = c27705n1.m111734b();
                int i11 = C27746r3.f104641k - 1;
                if (i11 <= 0) {
                    i11 = 0;
                }
                C27746r3.f104641k = i11;
                if (arrayList.size() > 0) {
                    zM111734b = zM111734b || c27705n1.m111735b(arrayList);
                }
                if (zM111734b && c27705n1.m111737c(c27705n1.m111727a()) < 20.0f) {
                    zM111734b = false;
                }
                if (c27705n1.m111742e() > 0.0f) {
                    fMax = Math.max(1.0f, c27705n1.m111742e());
                } else {
                    fMax = Math.max(1.0f, Math.max(c27705n1.m111736c(), c27705n1.m111740d()));
                }
                C27758s6 c27758s6M111719a = C27705n1.m111719a(arrayList, c27705n1);
                C27758s6 c27758s6M111714a = C27705n1.m111714a(c27705n1);
                if (arrayList.size() > 0) {
                    zM111723a = C27705n1.m111723a(arrayList, zM111734b);
                    c27758s62 = c27758s6M111714a;
                    c27758s6 = c27758s6M111719a;
                    if (c27758s62 == null && c27758s62.m112042h() == -2) {
                        f104433d++;
                    } else {
                        f104433d = r17;
                    }
                    C27718o4.m111794d("Scankit", "end zoom and expose cal");
                    if (c27758s6M111654a == null && c27758s6M111654a.m112045k() != null) {
                        C27718o4.m111794d("ScankitDecode", "ScanCode successful");
                        f104433d = r17;
                        c27758s6M111654a.m112032b(f104439j);
                        c27758s6M111654a.m112026a(System.currentTimeMillis());
                        c27758s6M111654a.m112028a(f104438i);
                        C27758s6[] c27758s6Arr = new C27758s6[1];
                        c27758s6Arr[r17] = c27758s6M111654a;
                        return c27758s6Arr;
                    }
                    if (!zM111734b) {
                        C27718o4.m111794d("ScankitDecode", "ScanCode need zoom");
                        C27758s6 c27758s63 = new C27758s6(fMax);
                        c27758s63.m112037c(true);
                        f104433d = r17;
                        C27758s6[] c27758s6Arr2 = new C27758s6[1];
                        c27758s6Arr2[r17] = c27758s63;
                        return c27758s6Arr2;
                    }
                    if (arrayList.size() > 0 && c27758s6 != null) {
                        C27718o4.m111794d("ScankitDecode", "ScanCode need exposure");
                        f104433d = r17;
                        C27758s6[] c27758s6Arr3 = new C27758s6[1];
                        c27758s6Arr3[r17] = c27758s6;
                        return c27758s6Arr3;
                    }
                    if (c27758s62 != null && f104433d == 3) {
                        c27758s62.m112034b(true);
                        c27758s62.m112025a(-1);
                        C27718o4.m111794d("ScankitDecode", "ScanCode need globalexposure");
                        f104433d = r17;
                        C27758s6[] c27758s6Arr4 = new C27758s6[1];
                        c27758s6Arr4[r17] = c27758s62;
                        return c27758s6Arr4;
                    }
                    if (zM111723a) {
                        C27758s6 c27758s64 = new C27758s6(1.0f, true);
                        float[] fArr = C27746r3.f104655y;
                        float f11 = fArr[r17];
                        float f12 = fArr[1];
                        c27758s64.m112027a(new C27656i2(false, f11, f12, fArr[2] - f11, fArr[3] - f12, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f));
                        C27758s6[] c27758s6Arr5 = new C27758s6[1];
                        c27758s6Arr5[r17] = c27758s64;
                        return c27758s6Arr5;
                    }
                    C27718o4.m111794d("ScankitDecode", "ScanCode null");
                    return new C27758s6[0];
                }
                c27758s62 = c27758s6M111714a;
                c27758s6 = c27758s6M111719a;
            }
            zM111723a = false;
            if (c27758s62 == null) {
                f104433d = r17;
            }
            C27718o4.m111794d("Scankit", "end zoom and expose cal");
            if (c27758s6M111654a == null) {
            }
            if (!zM111734b) {
            }
        } else {
            throw new IllegalArgumentException("widthOrHeight is Illeagle");
        }
    }

    /* renamed from: a */
    public static C27758s6[] m111663a(ByteBuffer byteBuffer, C27803x6 c27803x6) {
        return m111668b(byteBuffer.array(), c27803x6);
    }

    /* renamed from: a */
    public static C27758s6[] m111662a(AbstractC27728p4 abstractC27728p4, C27803x6 c27803x6) {
        C27758s6 c27758s6M111652a;
        boolean zM112050p;
        List arrayList = new ArrayList();
        C27746r3.m111951a(c27803x6);
        C27746r3.m111950a(1);
        if (c27803x6.f104907a >= 30 && c27803x6.f104908b >= 30 && abstractC27728p4 != null) {
            List<List<BarcodeFormat>> listM111748a = C27707n3.m111748a(c27803x6.f104909c);
            List<BarcodeFormat> list = listM111748a.get(0);
            List<BarcodeFormat> list2 = listM111748a.get(1);
            List<BarcodeFormat> list3 = listM111748a.get(2);
            List<BarcodeFormat> list4 = listM111748a.get(3);
            C27705n1 c27705n1 = new C27705n1(abstractC27728p4);
            C27718o4.m111792b("scankit mul", "start detectCodes");
            List<C27656i2> listM111731a = c27705n1.m111731a(1, C27746r3.f104647q);
            C27718o4.m111792b("scankit mul", "end detectCodes");
            if (listM111731a.size() > 0) {
                arrayList = m111655a(listM111731a, c27705n1, listM111748a);
            } else if ((C27746r3.f104633c || !C27746r3.f104631a) && (c27758s6M111652a = m111652a(c27705n1, list, list2, list3, list4)) != null && c27758s6M111652a.m112045k() != null) {
                arrayList.add(c27758s6M111652a);
            }
            List<C27758s6> listM112189a = C27786v7.m112189a(arrayList);
            if (C27746r3.f104637g && listM112189a.size() > 0 && listM112189a.get(0).m112045k() != null) {
                return (C27758s6[]) listM112189a.toArray(new C27758s6[0]);
            }
            float fMax = 1.0f;
            if (C27746r3.f104633c || !C27746r3.f104637g) {
                zM112050p = false;
            } else {
                if (listM112189a.size() > 0) {
                    zM112050p = listM112189a.get(0).m112050p();
                    fMax = Math.max(1.0f, listM112189a.get(0).m112046l());
                } else {
                    zM112050p = false;
                }
                int i11 = C27746r3.f104641k - 1;
                if (i11 <= 0) {
                    i11 = 0;
                }
                C27746r3.f104641k = i11;
                if (listM111731a.size() > 0) {
                    zM112050p = zM112050p || c27705n1.m111739c(listM111731a);
                }
                if (zM112050p && c27705n1.m111737c(c27705n1.m111727a()) < 20.0f) {
                    zM112050p = false;
                }
                if (zM112050p) {
                    fMax = Math.max(fMax, c27705n1.m111742e());
                }
            }
            if (C27746r3.f104637g && zM112050p) {
                C27758s6 c27758s6 = new C27758s6(fMax);
                c27758s6.m112037c(true);
                listM112189a.clear();
                listM112189a.add(c27758s6);
                return (C27758s6[]) listM112189a.toArray(new C27758s6[0]);
            }
            if (listM112189a.size() > 0) {
                return (C27758s6[]) listM112189a.toArray(new C27758s6[0]);
            }
            return new C27758s6[0];
        }
        throw new IllegalArgumentException("width or Height is Illeagle");
    }

    /* renamed from: a */
    private static C27758s6 m111652a(C27705n1 c27705n1, List<BarcodeFormat> list, List<BarcodeFormat> list2, List<BarcodeFormat> list3, List<BarcodeFormat> list4) {
        C27758s6 c27758s6M111744f = list.size() > 0 ? c27705n1.m111744f(list, null) : null;
        if (m111660a(c27758s6M111744f) && list3.size() > 0) {
            c27758s6M111744f = c27705n1.m111741d(list3, null);
        }
        if (m111660a(c27758s6M111744f) && list2.size() > 0 && f104437h) {
            c27758s6M111744f = c27705n1.m111728a(list2, (C27656i2) null);
        }
        return (!m111660a(c27758s6M111744f) || list4.size() <= 0) ? c27758s6M111744f : c27705n1.m111732b(list4, (C27656i2) null);
    }

    /* renamed from: a */
    public static List<C27758s6> m111655a(List<C27656i2> list, C27705n1 c27705n1, List<List<BarcodeFormat>> list2) {
        C27758s6 c27758s6M111745g;
        C27758s6 c27758s6;
        List<BarcodeFormat> list3;
        float fMax;
        List<BarcodeFormat> list4 = list2.get(0);
        List<BarcodeFormat> list5 = list2.get(1);
        List<BarcodeFormat> list6 = list2.get(2);
        List<BarcodeFormat> list7 = list2.get(3);
        List<BarcodeFormat> list8 = list2.get(4);
        List<BarcodeFormat> list9 = list2.get(5);
        List<BarcodeFormat> list10 = list2.get(6);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < list.size()) {
            c27705n1.f104481i.m111682a();
            C27656i2 c27656i2 = list.get(i11);
            boolean z11 = c27656i2.m111444g() == 5.0f;
            boolean z12 = c27656i2.m111444g() == 1.0f;
            boolean z13 = c27656i2.m111444g() == 3.0f;
            boolean z14 = c27656i2.m111444g() == 2.0f;
            boolean z15 = c27656i2.m111444g() == 4.0f;
            boolean z16 = c27656i2.m111444g() == 6.0f;
            boolean z17 = c27656i2.m111444g() == 7.0f;
            if (C27746r3.f104632b) {
                z11 = c27656i2.m111444g() == 1.0f;
                z12 = c27656i2.m111444g() == 2.0f;
                z13 = c27656i2.m111444g() == 2.0f;
                z15 = c27656i2.m111444g() == 1.0f;
                c27758s6 = null;
                z14 = c27656i2.m111444g() == 2.0f;
            } else {
                c27758s6 = null;
            }
            C27718o4.m111794d("scankit mul", "start cropAndRotate");
            c27705n1.m111733b(c27656i2);
            C27718o4.m111794d("scankit mul", "end cropAndRotate");
            C27718o4.m111794d("scankit mul", "start decode");
            C27758s6 c27758s6M111743e = (m111660a(c27758s6) && list4.size() > 0 && z12) ? c27705n1.m111743e(list4, c27656i2) : c27758s6;
            if (m111660a(c27758s6M111743e) && list7.size() > 0 && z13) {
                c27758s6M111743e = c27705n1.m111732b(list7, c27656i2);
            }
            if (m111660a(c27758s6M111743e) && list6.size() > 0 && z15) {
                c27758s6M111743e = c27705n1.m111741d(list6, c27656i2);
            }
            if (m111660a(c27758s6M111743e) && list8.size() > 0 && z14) {
                c27758s6M111743e = c27705n1.m111732b(list8, c27656i2);
            }
            if (m111660a(c27758s6M111743e) && list5.size() > 0 && z11) {
                c27758s6M111743e = c27705n1.m111728a(list5, c27656i2);
            }
            if (m111660a(c27758s6M111743e) && list9.size() > 0 && z17) {
                c27758s6M111743e = c27705n1.m111738c(list9, c27656i2);
            }
            if (m111660a(c27758s6M111743e) && list10.size() > 0 && z16) {
                list3 = list5;
                if (c27656i2.m111445h() > 0.6d || C27746r3.f104633c) {
                    C27758s6 c27758s6M111746h = c27705n1.m111746h(list10, c27656i2);
                    c27758s6M111743e = (c27758s6M111746h == null || C27705n1.m111726b(c27705n1.m111727a(), c27656i2)) ? c27758s6M111746h : c27758s6;
                }
            } else {
                list3 = list5;
            }
            if (C27746r3.f104637g && c27758s6M111743e != null && c27705n1.m111734b()) {
                if (c27705n1.m111742e() > 0.0f) {
                    fMax = Math.max(1.0f, c27705n1.m111742e());
                } else {
                    fMax = Math.max(1.0f, Math.max(c27705n1.m111736c(), c27705n1.m111740d()));
                }
                C27758s6 c27758s62 = new C27758s6(fMax);
                c27758s62.m112037c(true);
                arrayList.add(c27758s62);
            } else if (c27758s6M111743e != null && c27758s6M111743e.m112045k() != null) {
                arrayList.add(c27758s6M111743e);
            }
            i11++;
            list5 = list3;
        }
        if (arrayList.size() == 0 && list4.size() > 0 && !C27746r3.f104637g && (c27758s6M111745g = c27705n1.m111745g(list4, null)) != null && c27758s6M111745g.m112045k() != null) {
            arrayList.add(c27758s6M111745g);
        }
        C27718o4.m111794d("scankit mul", "end decode");
        return arrayList;
    }

    /* renamed from: b */
    public static C27758s6 m111665b(List<C27656i2> list, C27705n1 c27705n1, List<List<BarcodeFormat>> list2) {
        List<BarcodeFormat> list3;
        List<BarcodeFormat> list4 = list2.get(0);
        List<BarcodeFormat> list5 = list2.get(1);
        List<BarcodeFormat> list6 = list2.get(2);
        List<BarcodeFormat> list7 = list2.get(3);
        List<BarcodeFormat> list8 = list2.get(4);
        List<BarcodeFormat> list9 = list2.get(5);
        List<BarcodeFormat> list10 = list2.get(6);
        C27758s6 c27758s6M111738c = null;
        int i11 = 0;
        while (i11 < list.size()) {
            if (i11 > 0) {
                c27705n1.f104481i.m111682a();
            }
            C27656i2 c27656i2 = list.get(i11);
            boolean z11 = c27656i2.m111444g() == 5.0f;
            boolean z12 = c27656i2.m111444g() == 1.0f;
            boolean z13 = c27656i2.m111444g() == 2.0f;
            boolean z14 = c27656i2.m111444g() == 3.0f;
            boolean z15 = c27656i2.m111444g() == 4.0f;
            boolean z16 = c27656i2.m111444g() == 6.0f;
            boolean z17 = c27656i2.m111444g() == 7.0f;
            if (C27746r3.f104632b) {
                z11 = c27656i2.m111444g() == 1.0f;
                z12 = c27656i2.m111444g() == 2.0f;
                z13 = c27656i2.m111444g() == 2.0f;
                z14 = c27656i2.m111444g() == 2.0f;
                z15 = c27656i2.m111444g() == 1.0f;
            }
            c27705n1.m111733b(c27656i2);
            if (m111660a(c27758s6M111738c) && list4.size() > 0 && z12) {
                f104431b = true;
                c27758s6M111738c = c27705n1.m111743e(list4, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list7.size() > 0 && z14) {
                c27758s6M111738c = c27705n1.m111732b(list7, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list8.size() > 0 && z13) {
                c27758s6M111738c = c27705n1.m111732b(list8, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list6.size() > 0 && z15) {
                c27758s6M111738c = c27705n1.m111741d(list6, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list5.size() > 0 && z11) {
                c27758s6M111738c = c27705n1.m111728a(list5, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list9.size() > 0 && z17) {
                c27758s6M111738c = c27705n1.m111738c(list9, c27656i2);
            }
            if (m111660a(c27758s6M111738c) && list10.size() > 0 && z16) {
                list3 = list4;
                if (c27656i2.m111445h() > 0.6d || C27746r3.f104633c) {
                    C27758s6 c27758s6M111746h = c27705n1.m111746h(list10, c27656i2);
                    c27758s6M111738c = (c27758s6M111746h == null || C27705n1.m111726b(c27705n1.m111727a(), c27656i2)) ? c27758s6M111746h : null;
                }
            } else {
                list3 = list4;
            }
            if (c27758s6M111738c != null && c27758s6M111738c.m112045k() != null) {
                return c27758s6M111738c;
            }
            i11++;
            list4 = list3;
        }
        return c27758s6M111738c;
    }

    /* renamed from: a */
    private static AbstractC27728p4 m111651a(byte[] bArr, C27803x6 c27803x6) {
        int i11 = c27803x6.f104907a;
        int i12 = c27803x6.f104908b;
        if (c27803x6.f104910d) {
            int i13 = i11 * i12;
            byte[] bArr2 = new byte[i13];
            float f11 = 0.0f;
            for (int i14 = 0; i14 < i12; i14++) {
                for (int i15 = 0; i15 < i11; i15++) {
                    f11 += r9 & 255;
                    bArr2[(((i15 * i12) + i12) - i14) - 1] = bArr[(i14 * i11) + i15];
                }
            }
            float f12 = f11 / i13;
            if (f12 < 25.0f) {
                C27746r3.f104635e = true;
            } else if (f12 > 215.0f) {
                C27746r3.f104634d = true;
            }
            c27803x6.f104907a = i12;
            c27803x6.f104908b = i11;
            return new C27620e6(bArr2, i12, i11, 0, 0, i12, i11, false);
        }
        return new C27620e6(bArr, i11, i12, 0, 0, i11, i12, false);
    }

    /* renamed from: a */
    public static void m111659a(boolean z11) {
        C27746r3.f104631a = z11;
    }

    /* renamed from: a */
    private static void m111656a() {
        f104432c = false;
        f104434e = new LinkedList<>();
        f104435f = new LinkedList<>();
        f104436g = new LinkedList<>();
        C27746r3.f104634d = false;
        C27746r3.f104635e = false;
    }

    /* renamed from: b */
    public static C27758s6[] m111668b(byte[] bArr, C27803x6 c27803x6) {
        C27758s6[] c27758s6ArrM111664a;
        C27718o4.m111792b("scankit mul", "start decodeMultiCode");
        C27758s6[] c27758s6Arr = new C27758s6[0];
        try {
            c27758s6ArrM111664a = m111664a(bArr, c27803x6, false);
        } catch (IllegalArgumentException unused) {
            C27718o4.m111792b("exception", "IllegalArgumentException");
        } catch (Exception unused2) {
            C27718o4.m111792b("exception", "Exception");
        } catch (OutOfMemoryError unused3) {
            C27718o4.m111792b("exception", "OutOfMemoryError");
        } catch (UnsatisfiedLinkError unused4) {
            C27718o4.m111792b("exception", "UnsatisfiedLinkError");
        } catch (UnsupportedOperationException unused5) {
            C27718o4.m111792b("exception", "UnsupportedArgumentException");
        }
        if (C27746r3.f104637g && c27758s6ArrM111664a.length > 0 && c27758s6ArrM111664a[0].m112050p()) {
            return c27758s6ArrM111664a;
        }
        int length = c27758s6ArrM111664a.length;
        int[] iArr = new int[length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < c27758s6ArrM111664a.length) {
            int i13 = i11 + 1;
            for (int i14 = i13; i14 < c27758s6ArrM111664a.length; i14++) {
                if (C27786v7.m112188a(c27758s6ArrM111664a[i11].m112044j(), c27758s6ArrM111664a[i14].m112044j()) > 0.7d) {
                    iArr[i14] = 1;
                    i12++;
                }
            }
            i11 = i13;
        }
        int length2 = c27758s6ArrM111664a.length - i12;
        c27758s6Arr = new C27758s6[length2];
        for (int i15 = 0; i15 < length2; i15++) {
            int i16 = i15;
            while (i16 < length) {
                if (iArr[i16] != 1) {
                    break;
                }
                i16++;
            }
            c27758s6Arr[i15] = c27758s6ArrM111664a[i16];
        }
        C27718o4.m111792b("scankit mul", "end decodeMultiCode");
        return c27758s6Arr;
    }

    /* renamed from: a */
    public static C27758s6[] m111664a(byte[] bArr, C27803x6 c27803x6, boolean z11) {
        int i11;
        int i12;
        C27718o4.m111794d("scankit mul", "start pre");
        LinkedList linkedList = new LinkedList();
        m111656a();
        int iMin = Math.min(c27803x6.f104907a, c27803x6.f104908b);
        float f11 = iMin;
        float fMax = Math.max(c27803x6.f104907a, c27803x6.f104908b) / f11;
        int i13 = (int) (f11 * 1.78f);
        AbstractC27728p4 abstractC27728p4M111651a = m111651a(bArr, c27803x6);
        C27718o4.m111794d("Scankit", "init " + f104440k);
        if ((C27746r3.f104634d || C27746r3.f104635e) && f104440k) {
            return new C27758s6[0];
        }
        f104440k = true;
        C27803x6 c27803x62 = new C27803x6(c27803x6);
        C27718o4.m111794d("scankit mul", "end pre");
        if (iMin > 500 && c27803x6.f104907a >= c27803x6.f104908b && c27803x6.f104911e && fMax > 3.0f) {
            f104432c = true;
            c27803x62.f104907a = i13;
            int i14 = c27803x6.f104907a - 1;
            while (i14 >= 0) {
                i14 -= i13;
                int i15 = i14 >= 0 ? i14 : 0;
                c27803x62.f104914h = i15;
                c27803x62.f104915i = 0;
                m111657a(abstractC27728p4M111651a, i15, 0, c27803x62);
            }
            Collections.sort(f104434e);
            C27758s6 c27758s6M111653a = m111653a(abstractC27728p4M111651a, c27803x62, linkedList, z11, true, i13);
            if (c27758s6M111653a != null) {
                return new C27758s6[]{c27758s6M111653a};
            }
            f104434e = new LinkedList<>();
            Collections.sort(f104435f);
            HashSet hashSet = new HashSet();
            Iterator<C27600c6> it = f104435f.iterator();
            while (it.hasNext()) {
                C27600c6 next = it.next();
                if (hashSet.add(Integer.valueOf(next.f103982b)) && (i12 = next.f103982b) >= i13 && i12 <= (c27803x6.f104907a - 1) - i13) {
                    c27803x62.f104907a = i13;
                    c27803x62.f104916j = true;
                    int i16 = i12 - (i13 / 2);
                    c27803x62.f104914h = i16;
                    c27803x62.f104915i = 0;
                    m111657a(abstractC27728p4M111651a, i16, 0, c27803x62);
                }
            }
            Collections.sort(f104434e);
            C27758s6 c27758s6M111653a2 = m111653a(abstractC27728p4M111651a, c27803x62, linkedList, z11, true, i13);
            if (c27758s6M111653a2 != null) {
                return new C27758s6[]{c27758s6M111653a2};
            }
        } else if (iMin > 500 && c27803x6.f104911e && fMax > 3.0f) {
            f104432c = true;
            c27803x62.f104908b = i13;
            int i17 = c27803x6.f104908b - 1;
            while (i17 >= 0) {
                i17 -= i13;
                int i18 = i17 >= 0 ? i17 : 0;
                c27803x62.f104914h = 0;
                c27803x62.f104915i = i18;
                m111657a(abstractC27728p4M111651a, 0, i18, c27803x62);
            }
            Collections.sort(f104434e);
            C27758s6 c27758s6M111653a3 = m111653a(abstractC27728p4M111651a, c27803x6, linkedList, z11, false, i13);
            if (c27758s6M111653a3 != null) {
                return new C27758s6[]{c27758s6M111653a3};
            }
            f104434e = new LinkedList<>();
            Collections.sort(f104436g);
            HashSet hashSet2 = new HashSet();
            Iterator<C27600c6> it2 = f104436g.iterator();
            while (it2.hasNext()) {
                C27600c6 next2 = it2.next();
                if (hashSet2.add(Integer.valueOf(next2.f103982b)) && (i11 = next2.f103982b) >= i13 && i11 <= (c27803x6.f104908b - 1) - i13) {
                    int i19 = i11 - (i13 / 2);
                    c27803x62.f104908b = i13;
                    c27803x62.f104916j = true;
                    c27803x62.f104914h = 0;
                    c27803x62.f104915i = i19;
                    m111657a(abstractC27728p4M111651a, 0, i19, c27803x62);
                }
            }
            Collections.sort(f104434e);
            C27758s6 c27758s6M111653a4 = m111653a(abstractC27728p4M111651a, c27803x6, linkedList, z11, false, i13);
            if (c27758s6M111653a4 != null) {
                return new C27758s6[]{c27758s6M111653a4};
            }
        } else {
            f104432c = false;
            if (z11) {
                return m111667b(abstractC27728p4M111651a, c27803x6);
            }
            return m111662a(abstractC27728p4M111651a, c27803x6);
        }
        C27758s6[] c27758s6Arr = new C27758s6[linkedList.size()];
        linkedList.toArray(c27758s6Arr);
        return c27758s6Arr;
    }

    /* renamed from: a */
    private static void m111657a(AbstractC27728p4 abstractC27728p4, int i11, int i12, C27803x6 c27803x6) {
        C27746r3.m111951a(c27803x6);
        byte[] bArrMo111305b = abstractC27728p4.mo111303a(i11, i12, c27803x6.f104907a, c27803x6.f104908b).mo111305b();
        int i13 = c27803x6.f104907a;
        int i14 = c27803x6.f104908b;
        List<C27656i2> listM111731a = new C27705n1(new C27620e6(bArrMo111305b, i13, i14, 0, 0, i13, i14, false)).m111731a(0, C27746r3.f104647q);
        if (!c27803x6.f104916j) {
            m111658a(listM111731a, c27803x6);
        }
        for (C27656i2 c27656i2 : listM111731a) {
            c27656i2.m111436a(c27803x6.f104914h, c27803x6.f104915i);
            f104434e.offer(c27656i2);
        }
    }

    /* renamed from: a */
    private static C27758s6 m111653a(AbstractC27728p4 abstractC27728p4, C27803x6 c27803x6, LinkedList<C27758s6> linkedList, boolean z11, boolean z12, int i11) {
        C27705n1 c27705n1 = new C27705n1(abstractC27728p4);
        List<List<BarcodeFormat>> listM111748a = C27707n3.m111748a(c27803x6.f104909c);
        if (z11) {
            C27758s6 c27758s6M111665b = m111665b(f104434e, c27705n1, listM111748a);
            if (c27758s6M111665b == null || c27758s6M111665b.m112045k() == null) {
                return null;
            }
            return c27758s6M111665b;
        }
        Iterator<C27758s6> it = m111655a(f104434e, c27705n1, listM111748a).iterator();
        while (it.hasNext()) {
            linkedList.offer(it.next());
        }
        return null;
    }

    /* renamed from: a */
    private static void m111658a(List<C27656i2> list, C27803x6 c27803x6) {
        for (C27656i2 c27656i2 : list) {
            if (c27656i2.m111441d() < c27803x6.f104907a * 0.1f) {
                f104435f.offer(new C27600c6(c27656i2, c27803x6.f104914h));
            } else {
                float fM111441d = c27656i2.m111441d() + c27656i2.m111443f();
                int i11 = c27803x6.f104907a;
                if (fM111441d > i11 * 0.9f) {
                    f104435f.offer(new C27600c6(c27656i2, c27803x6.f104914h + i11));
                }
            }
            if (c27656i2.m111442e() < c27803x6.f104908b * 0.1f) {
                f104436g.offer(new C27600c6(c27656i2, c27803x6.f104915i));
            } else {
                float fM111442e = c27656i2.m111442e() + c27656i2.m111440c();
                int i12 = c27803x6.f104908b;
                if (fM111442e > i12 * 0.9f) {
                    f104436g.offer(new C27600c6(c27656i2, c27803x6.f104915i + i12));
                }
            }
        }
    }

    /* renamed from: a */
    private static boolean m111660a(C27758s6 c27758s6) {
        return c27758s6 == null || c27758s6.m112045k() == null;
    }
}
