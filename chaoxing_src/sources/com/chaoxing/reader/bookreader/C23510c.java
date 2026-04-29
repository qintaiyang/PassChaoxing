package com.chaoxing.reader.bookreader;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import com.chaoxing.reader.document.BitmapData;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageOutDataInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23510c {

    /* renamed from: h */
    public static long f87354h = 20971520;

    /* renamed from: i */
    public static C23510c f87355i;

    /* renamed from: j */
    public static Context f87356j;

    /* renamed from: e */
    public HashMap<Integer, Integer> f87361e;

    /* renamed from: f */
    public C23512e f87362f;

    /* renamed from: a */
    public HashMap<PageInfo, C23508a> f87357a = new HashMap<>(5);

    /* renamed from: b */
    public PageInfo f87358b = new PageInfo(6, 1);

    /* renamed from: c */
    public int f87359c = 0;

    /* renamed from: d */
    public int f87360d = 0;

    /* renamed from: g */
    public boolean f87363g = false;

    /* renamed from: r */
    public void m94665r(C23508a bookPageInfo) {
        m94667t(0, bookPageInfo);
    }

    /* renamed from: s */
    public void m94666s(C23508a bookPageInfo) {
        m94667t(1, bookPageInfo);
    }

    /* renamed from: u */
    public void m94668u(C23508a bookPageInfo) {
        m94667t(-1, bookPageInfo);
    }

    /* renamed from: l */
    public static C23510c m94648l(Context context) {
        synchronized (C23510c.class) {
            try {
                if (f87355i == null) {
                    f87355i = new C23510c(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f87355i;
    }

    /* renamed from: a */
    public void m94649a() {
        BitmapData bitmapData;
        PageOutDataInfo pageOutDataInfo;
        BitmapData bitmapData2;
        Bitmap bitmap;
        Bitmap bitmap2;
        synchronized (this.f87357a) {
            try {
                ArrayList<PageInfo> arrayList = new ArrayList();
                long j11 = 0;
                for (PageInfo pageInfo : this.f87357a.keySet()) {
                    int iM94662o = m94662o(pageInfo);
                    if (iM94662o > this.f87360d || iM94662o < (-this.f87359c)) {
                        arrayList.add(pageInfo);
                    }
                    C23508a c23508a = this.f87357a.get(pageInfo);
                    if (c23508a != null && (bitmap2 = c23508a.f87323d) != null && bitmap2.getRowBytes() > 0 && c23508a.f87323d.getHeight() > 0) {
                        long rowBytes = c23508a.f87323d.getRowBytes() * c23508a.f87323d.getHeight();
                        if (rowBytes > j11) {
                            j11 = rowBytes;
                        }
                    }
                    if (j11 == 0 && c23508a != null && (pageOutDataInfo = c23508a.f87321b) != null && (bitmapData2 = pageOutDataInfo.bitmapData) != null && (bitmap = bitmapData2.getBitmap()) != null && !bitmap.isRecycled()) {
                        long rowBytes2 = bitmap.getRowBytes() * bitmap.getHeight();
                        if (rowBytes2 > j11) {
                            j11 = rowBytes2;
                        }
                    }
                }
                for (PageInfo pageInfo2 : arrayList) {
                    C23508a c23508a2 = this.f87357a.get(pageInfo2);
                    if (c23508a2 != null) {
                        c23508a2.m94594i(true);
                        while (c23508a2.m94590e()) {
                            try {
                                Thread.sleep(5L);
                            } catch (InterruptedException e11) {
                                e11.printStackTrace();
                            }
                        }
                        c23508a2.m94592g();
                        PageOutDataInfo pageOutDataInfo2 = c23508a2.f87321b;
                        if (pageOutDataInfo2 != null && (bitmapData = pageOutDataInfo2.bitmapData) != null) {
                            bitmapData.clearData();
                        }
                        this.f87357a.remove(pageInfo2);
                    }
                }
                arrayList.clear();
                System.gc();
                if (j11 > 0) {
                    m94670w(j11);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public void m94650b() {
        BitmapData bitmapData;
        Iterator<PageInfo> it = this.f87357a.keySet().iterator();
        while (it.hasNext()) {
            C23508a c23508a = this.f87357a.get(it.next());
            if (c23508a != null) {
                c23508a.m94594i(true);
                while (c23508a.m94590e()) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                c23508a.m94592g();
                PageOutDataInfo pageOutDataInfo = c23508a.f87321b;
                if (pageOutDataInfo != null && (bitmapData = pageOutDataInfo.bitmapData) != null) {
                    bitmapData.clearData();
                }
            }
        }
        this.f87357a.clear();
        System.gc();
    }

    /* renamed from: c */
    public void m94651c() throws InterruptedException {
        BitmapData bitmapData;
        ArrayList arrayList = new ArrayList();
        for (PageInfo pageInfo : this.f87357a.keySet()) {
            C23508a c23508a = this.f87357a.get(pageInfo);
            if (c23508a != null && !c23508a.m94589d()) {
                c23508a.m94594i(true);
                while (c23508a.m94590e()) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                c23508a.m94592g();
                PageOutDataInfo pageOutDataInfo = c23508a.f87321b;
                if (pageOutDataInfo != null && (bitmapData = pageOutDataInfo.bitmapData) != null) {
                    bitmapData.clearData();
                }
                arrayList.add(pageInfo);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f87357a.remove((PageInfo) it.next());
        }
        arrayList.clear();
        System.gc();
    }

    /* renamed from: d */
    public final void m94652d() throws InterruptedException {
        BitmapData bitmapData;
        ArrayList<PageInfo> arrayList = new ArrayList();
        for (PageInfo pageInfo : this.f87357a.keySet()) {
            int iM94662o = m94662o(pageInfo);
            if (iM94662o > this.f87360d || iM94662o < (-this.f87359c)) {
                arrayList.add(pageInfo);
            }
        }
        for (PageInfo pageInfo2 : arrayList) {
            C23508a c23508a = this.f87357a.get(pageInfo2);
            if (c23508a != null) {
                c23508a.m94594i(true);
                while (c23508a.m94590e()) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                c23508a.m94592g();
                PageOutDataInfo pageOutDataInfo = c23508a.f87321b;
                if (pageOutDataInfo != null && (bitmapData = pageOutDataInfo.bitmapData) != null) {
                    bitmapData.clearData();
                }
                this.f87357a.remove(pageInfo2);
            }
        }
        System.gc();
    }

    /* renamed from: e */
    public void m94653e() {
        ActivityManager activityManager = (ActivityManager) f87356j.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        long j11 = memoryInfo.availMem;
        long jMaxMemory = Runtime.getRuntime().maxMemory();
        long j12 = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        long j13 = jMaxMemory - j12;
        long j14 = j11 < j13 ? jFreeMemory + j11 : jFreeMemory + j13;
        long j15 = f87354h;
        if (j14 >= 8 * j15) {
            this.f87359c = 1;
            this.f87360d = 1;
            return;
        }
        if (j14 >= 7 * j15) {
            this.f87359c = 1;
            this.f87360d = 1;
            return;
        }
        if (j14 >= 6 * j15) {
            this.f87359c = 1;
            this.f87360d = 1;
            return;
        }
        if (j14 >= 5 * j15) {
            this.f87359c = 0;
            this.f87360d = 1;
            return;
        }
        if (j14 >= 4 * j15) {
            this.f87359c = 0;
            this.f87360d = 0;
            return;
        }
        if (j14 >= 3 * j15) {
            this.f87359c = 0;
            this.f87360d = 0;
        } else if (j14 >= 2 * j15) {
            this.f87359c = 0;
            this.f87360d = 0;
        } else if (j14 >= j15) {
            this.f87359c = 0;
            this.f87360d = 0;
        } else {
            this.f87359c = 0;
            this.f87360d = 0;
        }
    }

    /* renamed from: g */
    public C23508a m94655g(PageInfo pageInfo) {
        return this.f87357a.get(pageInfo);
    }

    /* renamed from: h */
    public C23508a m94656h(int pageNo) {
        return m94655g(new PageInfo(6, pageNo));
    }

    /* renamed from: i */
    public int m94657i() {
        return this.f87360d;
    }

    /* renamed from: j */
    public int m94658j() {
        return this.f87359c;
    }

    /* renamed from: k */
    public PageInfo m94659k() {
        return this.f87358b;
    }

    /* renamed from: m */
    public long m94660m() {
        return f87354h;
    }

    /* renamed from: o */
    public int m94662o(PageInfo pi2) {
        PageInfo pageInfo;
        int i11;
        PageInfo pageInfo2;
        if (this.f87361e == null) {
            return pi2.pageNo - this.f87358b.pageNo;
        }
        int i12 = pi2.pageNo;
        int i13 = pi2.pageType;
        if (i13 < this.f87358b.pageType) {
            while (true) {
                pageInfo2 = this.f87358b;
                if (i13 >= pageInfo2.pageType) {
                    break;
                }
                int iIntValue = (this.f87361e.get(Integer.valueOf(i13)).intValue() + (i13 == 6 ? this.f87362f.f87426x : 1)) - 1;
                if (iIntValue > 0) {
                    i12 -= iIntValue;
                }
                i13++;
            }
            i11 = pageInfo2.pageNo;
        } else {
            int i14 = i13 - 1;
            while (true) {
                pageInfo = this.f87358b;
                if (i14 <= pageInfo.pageType) {
                    break;
                }
                int iIntValue2 = (this.f87361e.get(Integer.valueOf(i14)).intValue() + (i14 == 6 ? this.f87362f.f87426x : 1)) - 1;
                if (iIntValue2 > 0) {
                    i12 += iIntValue2;
                }
                i14--;
            }
            i11 = pageInfo.pageNo;
        }
        return i12 - i11;
    }

    /* renamed from: p */
    public PageInfo m94663p(int offset) {
        PageInfo pageInfo = this.f87358b;
        PageInfo pageInfo2 = new PageInfo(pageInfo.pageType, pageInfo.pageNo + offset);
        int i11 = this.f87358b.pageType == 6 ? this.f87362f.f87426x : 1;
        HashMap<Integer, Integer> map = this.f87361e;
        if (map == null || map.size() < 1) {
            int i12 = pageInfo2.pageNo;
            if (i12 < i11) {
                return null;
            }
            int i13 = this.f87362f.f87422t;
            if (i13 > 0 && i12 > i13) {
                return null;
            }
        } else {
            int i14 = pageInfo2.pageNo;
            if (i14 < i11) {
                for (int i15 = pageInfo2.pageType - 1; i15 > 0; i15--) {
                    Integer num = this.f87361e.get(Integer.valueOf(i15));
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iIntValue > 0) {
                            pageInfo2.pageNo = (pageInfo2.pageNo - i11) + 1 + iIntValue;
                        }
                        if (pageInfo2.pageNo > 0) {
                            pageInfo2.pageType = i15;
                            return pageInfo2;
                        }
                    }
                }
                return null;
            }
            if (i14 > this.f87361e.get(Integer.valueOf(pageInfo2.pageType)).intValue()) {
                int i16 = pageInfo2.pageType + 1;
                while (i16 <= this.f87361e.size()) {
                    Integer num2 = this.f87361e.get(Integer.valueOf(i16 - 1));
                    int i17 = i16 == 6 ? this.f87362f.f87426x : 1;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        if (iIntValue2 > 0) {
                            pageInfo2.pageNo = ((pageInfo2.pageNo + i17) - 1) - iIntValue2;
                        }
                        if (pageInfo2.pageNo <= (this.f87361e.get(Integer.valueOf(i16)).intValue() + i17) - 1) {
                            pageInfo2.pageType = i16;
                            return pageInfo2;
                        }
                    }
                    i16++;
                }
                return null;
            }
        }
        return pageInfo2;
    }

    /* renamed from: q */
    public void m94664q(PageInfo pageInfo, C23508a bookPageInfo) {
        this.f87357a.put(pageInfo, bookPageInfo);
        m94649a();
    }

    /* renamed from: t */
    public void m94667t(int offset, C23508a bookPageInfo) {
        PageInfo pageInfoM94663p;
        if (bookPageInfo == null || (pageInfoM94663p = m94663p(offset)) == null) {
            return;
        }
        ArrayList<PageInfo> arrayList = new ArrayList();
        for (PageInfo pageInfo : this.f87357a.keySet()) {
            if (pageInfo.pageNo == pageInfoM94663p.pageNo) {
                arrayList.add(pageInfo);
            }
        }
        for (PageInfo pageInfo2 : arrayList) {
            C23508a c23508a = this.f87357a.get(pageInfo2);
            if (c23508a != null) {
                c23508a.m94592g();
            }
            this.f87357a.remove(pageInfo2);
        }
        System.gc();
        this.f87357a.put(pageInfoM94663p, bookPageInfo);
        m94649a();
    }

    /* renamed from: v */
    public void m94669v(long version) {
        Iterator<PageInfo> it = this.f87357a.keySet().iterator();
        while (it.hasNext()) {
            C23508a c23508a = this.f87357a.get(it.next());
            if (c23508a != null) {
                c23508a.m94593h(version);
            }
        }
    }

    /* renamed from: w */
    public void m94670w(long size) throws InterruptedException {
        if (!this.f87363g) {
            this.f87363g = true;
            m94673z(size);
        } else if (size != f87354h) {
            m94673z(size);
        }
    }

    /* renamed from: x */
    public void m94671x(C23512e mBookReaderInfo) {
        this.f87362f = mBookReaderInfo;
        this.f87361e = mBookReaderInfo.f87413k;
    }

    /* renamed from: y */
    public void m94672y(PageInfo curPageInfo) {
        this.f87358b = curPageInfo;
    }

    /* renamed from: z */
    public final void m94673z(long size) throws InterruptedException {
        f87354h = size;
        m94653e();
        m94652d();
    }

    public C23510c(Context context) {
        f87356j = context.getApplicationContext();
        m94653e();
    }

    /* renamed from: f */
    public C23508a m94654f(int offset) {
        PageInfo pageInfoM94663p = m94663p(offset);
        if (pageInfoM94663p == null) {
            return null;
        }
        return this.f87357a.get(pageInfoM94663p);
    }

    /* renamed from: n */
    public PageInfo m94661n(int offset) {
        PageInfo pageInfoM94663p = m94663p(offset);
        if (pageInfoM94663p != null) {
            this.f87358b = pageInfoM94663p;
        }
        return pageInfoM94663p;
    }
}
