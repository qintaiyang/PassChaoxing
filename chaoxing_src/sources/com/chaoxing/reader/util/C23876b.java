package com.chaoxing.reader.util;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import ar.C2795a;
import com.artifex.mupdf.MuPDFCore;
import com.artifex.mupdf.PageWordInfo;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.pathserver.PathResponse;
import com.chaoxing.reader.bookreader.C23510c;
import com.chaoxing.reader.bookreader.C23512e;
import com.chaoxing.reader.document.BitmapData;
import com.chaoxing.reader.document.BitmapInfoBak;
import com.chaoxing.reader.document.BookPagesInfo;
import com.chaoxing.reader.document.CurBookNotes;
import com.chaoxing.reader.document.CurPageNotes;
import com.chaoxing.reader.document.NoteInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageOutDataInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.util.EpubParser;
import com.chaoxing.util.PdgParserEx;
import com.chaoxing.util.pdzParser;
import com.fanzhou.util.C26104j;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Locale;
import okhttp3.Response;
import p584ft.AbstractC33148h;
import p637hx.C33715o;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@SuppressLint({"NewApi"})
/* renamed from: com.chaoxing.reader.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23876b {

    /* renamed from: M */
    public static final float f89543M = 0.6f;

    /* renamed from: N */
    public static final String f89544N = "http://readsvr.chaoxing.com/qk2png/";

    /* renamed from: D */
    public String f89548D;

    /* renamed from: E */
    public String f89549E;

    /* renamed from: G */
    public String f89551G;

    /* renamed from: H */
    public MuPDFCore f89552H;

    /* renamed from: K */
    public String f89555K;

    /* renamed from: L */
    public C23512e f89556L;

    /* renamed from: c */
    public Context f89559c;

    /* renamed from: d */
    public int f89560d;

    /* renamed from: e */
    public boolean f89561e;

    /* renamed from: g */
    public String f89563g;

    /* renamed from: h */
    public String f89564h;

    /* renamed from: j */
    public PdgParserEx f89566j;

    /* renamed from: k */
    public pdzParser f89567k;

    /* renamed from: l */
    public EpubParser f89568l;

    /* renamed from: m */
    public MuPDFCore f89569m;

    /* renamed from: o */
    public String f89571o;

    /* renamed from: s */
    public File f89575s;

    /* renamed from: t */
    public File f89576t;

    /* renamed from: w */
    public int[] f89579w;

    /* renamed from: x */
    public int[] f89580x;

    /* renamed from: a */
    public final String f89557a = "BitmapManager";

    /* renamed from: b */
    public final String f89558b = C2795a.f2746f;

    /* renamed from: f */
    public int f89562f = 0;

    /* renamed from: i */
    public String f89565i = "";

    /* renamed from: p */
    public PathResponse f89572p = null;

    /* renamed from: q */
    public int f89573q = 0;

    /* renamed from: r */
    public int f89574r = 0;

    /* renamed from: u */
    public int f89577u = 0;

    /* renamed from: v */
    public int f89578v = 0;

    /* renamed from: y */
    public int f89581y = 0;

    /* renamed from: A */
    public int f89545A = 0;

    /* renamed from: B */
    public volatile boolean f89546B = false;

    /* renamed from: C */
    public boolean f89547C = false;

    /* renamed from: I */
    public boolean f89553I = true;

    /* renamed from: J */
    public int f89554J = 0;

    /* renamed from: n */
    public HashMap<Integer, Integer> f89570n = new HashMap<>();

    /* renamed from: z */
    public HashMap<Integer, PageInfo> f89582z = new HashMap<>();

    /* renamed from: F */
    public Object f89550F = new Object();

    /* renamed from: G0 */
    public final boolean m96905G0(byte[] imgData) {
        return imgData[0] == 66 && imgData[1] == 77;
    }

    /* renamed from: I */
    public bookCatelog m96910I(int pageNo) {
        int i11 = 1;
        bookCatelog bookcatelog = null;
        while (true) {
            bookCatelog bookcatelogM96913J = m96913J(pageNo, i11);
            if (bookcatelogM96913J == null || (bookcatelog != null && bookcatelog.index == bookcatelogM96913J.index)) {
                break;
            }
            i11++;
            bookcatelog = bookcatelogM96913J;
        }
        return bookcatelog;
    }

    /* renamed from: V0 */
    public final BitmapData m96948V0(Response response, PageInfo pi2, File saveFile) {
        BitmapData bitmapData = new BitmapData();
        this.f89545A = response.code();
        if (!response.isSuccessful() || response.body() == null) {
            this.f89570n.put(Integer.valueOf(pi2.pageNo), 0);
            return null;
        }
        if (((int) response.body().contentLength()) < 0) {
            this.f89570n.put(Integer.valueOf(pi2.pageNo), 0);
            return null;
        }
        try {
            byte[] bArrBytes = response.body().bytes();
            int i11 = this.f89573q;
            if (i11 == 50) {
                bitmapData.setBitmap(m96979i(this.f89566j.parsePdg1BufferEx(bArrBytes, pi2.pageType, pi2.pageNo, "")));
                System.gc();
            } else if (i11 == 51) {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                fileOutputStream.write(bArrBytes);
                fileOutputStream.close();
                this.f89567k.StartPdf(saveFile.getAbsolutePath(), "", "", new int[]{0}, new int[]{0}, this.f89548D);
                bitmapData = m96932P0(pi2);
            }
            if (!saveFile.exists()) {
                FileOutputStream fileOutputStream2 = new FileOutputStream(saveFile);
                fileOutputStream2.write(bArrBytes);
                fileOutputStream2.close();
            }
            this.f89570n.put(Integer.valueOf(pi2.pageNo), 0);
            return bitmapData;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public synchronized RectF[] m96955a(int page, float x02, float y02, float x12, float y12, int width, int height, PageInfo pi2) {
        int i11 = this.f89573q;
        if (i11 == 100) {
            return this.f89569m.CalcSelRect(page, x02, y02, x12, y12, width, height);
        }
        if (i11 == 51 || i11 == 2) {
            synchronized (this.f89550F) {
                int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                MuPDFCore muPDFCore = this.f89552H;
                if (muPDFCore != null) {
                    muPDFCore.setReadMode(this.f89554J, 0.6f);
                    this.f89552H.countPages();
                    return this.f89552H.CalcSelRect(numberInFile - 1, x02, y02, x12, y12, width, height);
                }
            }
        }
        return null;
    }

    /* renamed from: a1 */
    public synchronized RectF[] m96957a1(int page, String key, PageInfo pi2) {
        RectF[] rectFArr;
        int i11 = this.f89573q;
        if (i11 == 100) {
            return new RectF[0];
        }
        if (i11 == 51 || i11 == 2) {
            synchronized (this.f89550F) {
                this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf");
                    muPDFCore.setReadMode(this.f89554J, 0.6f);
                    muPDFCore.countPages();
                    rectFArr = new RectF[0];
                    muPDFCore.onDestroy();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return rectFArr;
        }
        return null;
    }

    /* renamed from: b */
    public synchronized RectF[] m96958b(int page, float x02, float y02, float x12, float y12, int width, int height, PageInfo pi2) {
        RectF[] rectFArrCalcSelRect;
        int i11 = this.f89573q;
        if (i11 == 100) {
            return this.f89569m.CalcSelRect(page, x02, y02, x12, y12, width, height);
        }
        if (i11 == 51 || i11 == 2) {
            synchronized (this.f89550F) {
                int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf");
                    muPDFCore.setReadMode(this.f89554J, 0.6f);
                    muPDFCore.countPages();
                    rectFArrCalcSelRect = muPDFCore.CalcSelRect(numberInFile + (-1), x02, y02, x12, y12, width, height);
                    muPDFCore.onDestroy();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return rectFArrCalcSelRect;
        }
        return null;
    }

    /* renamed from: c */
    public synchronized String m96961c(int page, float x02, float y02, float x12, float y12, int pageW, int pageH, PageInfo pi2) {
        String strGetSelText;
        int i11 = this.f89573q;
        if (i11 == 100) {
            return this.f89569m.GetSelText(page, x02, y02, x12, y12, pageW, pageH);
        }
        if (i11 == 51 || i11 == 2) {
            synchronized (this.f89550F) {
                int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf");
                    muPDFCore.setReadMode(this.f89554J, 0.6f);
                    muPDFCore.countPages();
                    strGetSelText = muPDFCore.GetSelText(numberInFile + (-1), x02, y02, x12, y12, pageW, pageH);
                    muPDFCore.onDestroy();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return strGetSelText;
        }
        return null;
    }

    /* renamed from: d */
    public final BitmapData m96964d(String url, int httpMethod, PageInfo pi2, File saveFile) {
        String str;
        this.f89546B = false;
        this.f89547C = true;
        this.f89570n.put(Integer.valueOf(pi2.pageNo), 1);
        String path = URI.create(url).getPath();
        int iM24278q = C6660m.m24253m().m24278q();
        String str2 = this.f89551G;
        String sSAuth = this.f89566j.getSSAuth(path, this.f89572p.getUserAccount(), iM24278q);
        String strReplaceAll = AbstractC33148h.f127434e.replaceAll(" ", "");
        try {
            str = new String(str2.getBytes(C33715o.f129071g), "ISO-8859-1");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            str = "";
        }
        String str3 = strReplaceAll + " " + str;
        try {
            Response responseExecute = C35095f.m139230l(url).m139274k(PathResponse.HTTP_HREAD_BOOKAUTH, this.f89572p.getBookAuth()).m139274k(PathResponse.HTTP_HREAD_SERVERAUTH, this.f89572p.getServerAuth()).m139274k(PathResponse.HTTP_HREAD_HDDINFO, iM24278q + "").m139274k(PathResponse.HTTP_HREAD_SSAUTH, sSAuth).m139274k(PathResponse.HTTP_HREAD_SSRANDOM, this.f89572p.getSSRand()).m139274k(PathResponse.HTTP_HREAD_SSCT, this.f89572p.getSSCT()).m139274k("SSOIAC", this.f89555K).m139274k("User-Agent", str3).m139277n().execute();
            try {
                this.f89547C = false;
                BitmapData bitmapDataM96948V0 = m96948V0(responseExecute, pi2, saveFile);
                if (responseExecute != null) {
                    responseExecute.close();
                }
                return bitmapDataM96948V0;
            } finally {
            }
        } catch (Exception e12) {
            e12.printStackTrace();
            this.f89547C = false;
            return null;
        }
    }

    /* renamed from: e */
    public final byte[] m96967e(Bitmap bitmap) {
        byte[] byteArray;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        try {
            System.gc();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
            bitmap.recycle();
            byteArray = byteArrayOutputStream.toByteArray();
            try {
                byteArrayOutputStream.close();
                System.gc();
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                C6335d.m22919d().mo22908e("BitmapManager", (String) null, th);
                return byteArray;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArray = null;
        }
    }

    /* renamed from: g */
    public void m96973g() {
        this.f89546B = true;
    }

    /* renamed from: h0 */
    public PageOutDataInfo m96977h0() {
        return m96980i0(false);
    }

    /* renamed from: h1 */
    public void m96978h1(int count) {
        for (int i11 = 1; i11 <= count; i11++) {
            this.f89570n.put(Integer.valueOf(i11), 0);
        }
        this.f89562f = count;
    }

    /* renamed from: i */
    public final Bitmap m96979i(byte[] data) {
        if (data != null && data.length != 0) {
            try {
                System.gc();
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = false;
                options.inDither = false;
                options.inPurgeable = true;
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                return NBSBitmapFactoryInstrumentation.decodeByteArray(data, 0, data.length, options);
            } catch (Throwable th2) {
                C6335d.m22919d().mo22908e("BitmapManager", (String) null, th2);
            }
        }
        return null;
    }

    /* renamed from: r0 */
    public synchronized PointF m97007r0(int page, PageInfo pi2) {
        PointF pageSize;
        int i11 = this.f89573q;
        if (i11 == 100) {
            return this.f89569m.getPageSize(page);
        }
        if (i11 == 51 || i11 == 2) {
            if (this.f89564h == null) {
                return null;
            }
            synchronized (this.f89550F) {
                try {
                    int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                    try {
                        String str = this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf";
                        File file = new File(str);
                        if (!file.exists()) {
                            this.f89567k.StartPdf(this.f89564h, "", "", new int[]{0}, new int[]{0}, this.f89548D);
                            this.f89567k.preparePage(pi2.pageType, pi2.pageNo);
                            if (!file.exists()) {
                                this.f89567k.SetBookAuth(C2795a.f2746f);
                                this.f89567k.preparePage(pi2.pageType, pi2.pageNo);
                                if (file.exists()) {
                                    m96963c1(C2795a.f2746f);
                                } else {
                                    m96963c1(this.f89563g);
                                }
                            }
                        }
                        MuPDFCore muPDFCore = new MuPDFCore(str);
                        muPDFCore.setReadMode(this.f89554J, 0.6f);
                        muPDFCore.countPages();
                        pageSize = muPDFCore.getPageSize(numberInFile - 1);
                        muPDFCore.onDestroy();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return pageSize;
        }
        return null;
    }

    /* renamed from: s0 */
    public synchronized PageWordInfo m97010s0(int page, int width, int height, PageInfo pi2) {
        PageWordInfo pageWordInfo;
        int i11 = this.f89573q;
        if (i11 == 100) {
            return this.f89569m.getPageWordInfo(page, width, height);
        }
        if (i11 == 51 || i11 == 2) {
            synchronized (this.f89550F) {
                int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
                try {
                    MuPDFCore muPDFCore = new MuPDFCore(this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf");
                    muPDFCore.setReadMode(this.f89554J, 0.6f);
                    muPDFCore.countPages();
                    pageWordInfo = muPDFCore.getPageWordInfo(numberInFile + (-1), width, height);
                    muPDFCore.onDestroy();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return pageWordInfo;
        }
        return null;
    }

    /* renamed from: t0 */
    public PageOutDataInfo m97013t0() {
        return m97016u0(false);
    }

    /* renamed from: w */
    public boolean m97021w() {
        return true;
    }

    /* renamed from: A */
    public String m96886A() {
        return "";
    }

    /* renamed from: A0 */
    public int m96887A0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if ((i11 == 101 || i11 == 102) && this.f89568l.getStatus() == 1) {
            return this.f89568l.getAllPageNum();
        }
        return 0;
    }

    /* renamed from: A1 */
    public void m96888A1(MuPDFCore core) {
        this.f89569m = core;
    }

    /* renamed from: B */
    public String m96889B() {
        return this.f89565i;
    }

    /* renamed from: B0 */
    public float m96890B0() {
        if (this.f89574r != 0) {
            return -100.0f;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getVertSpace();
        }
        return -100.0f;
    }

    /* renamed from: B1 */
    public int m96891B1(BookPagesInfo bpi) {
        return m96894C1(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: C */
    public C23512e m96892C() {
        return this.f89556L;
    }

    /* renamed from: C0 */
    public int m96893C0() {
        return this.f89568l.getZoomRatio();
    }

    /* renamed from: C1 */
    public int m96894C1(BookPagesInfo bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setPageEndRecord(bpi, bookPagesInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: D */
    public int m96895D() {
        return this.f89573q;
    }

    /* renamed from: D0 */
    public int m96896D0(int index) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.gotoCatalog(index);
        }
        return -100;
    }

    /* renamed from: D1 */
    public void m96897D1(PdgParserEx parser) {
        this.f89566j = parser;
    }

    /* renamed from: E */
    public byte[] m96898E(String urlPath) {
        if (!this.f89553I) {
            return null;
        }
        try {
            return C35095f.m139230l(urlPath).m139277n().m139174d();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: E0 */
    public PageOutDataInfo m96899E0(String url) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.gotoInterPage(url);
        }
        return null;
    }

    /* renamed from: E1 */
    public void m96900E1(PathResponse resData) {
        this.f89572p = resData;
    }

    /* renamed from: F */
    public bookCatelog[] m96901F() {
        return m96904G("com/chaoxing/reader/document/bookCatelog");
    }

    /* renamed from: F0 */
    public PageOutDataInfo m96902F0(int pageNum) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.gotoPage(pageNum);
        }
        return null;
    }

    /* renamed from: F1 */
    public void m96903F1(String cacheFile) {
        this.f89548D = cacheFile;
    }

    /* renamed from: G */
    public bookCatelog[] m96904G(String bookCatelogClassFilePath) {
        bookCatelog[] catalog;
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if ((i11 != 101 && i11 != 102) || (catalog = this.f89568l.getCatalog(bookCatelogClassFilePath)) == null || catalog.length == 0) {
            return null;
        }
        return catalog;
    }

    /* renamed from: G1 */
    public void m96906G1(pdzParser parser) {
        this.f89567k = parser;
    }

    /* renamed from: H */
    public boolean m96907H() {
        return this.f89561e;
    }

    /* renamed from: H0 */
    public boolean m96908H0() {
        return this.f89546B;
    }

    /* renamed from: H1 */
    public void m96909H1(int readMode) {
        PdgParserEx pdgParserEx = this.f89566j;
        if (pdgParserEx != null) {
            pdgParserEx.setReadMode(readMode);
        }
        MuPDFCore muPDFCore = this.f89569m;
        if (muPDFCore != null) {
            muPDFCore.setReadMode(readMode, 0.6f);
        }
        this.f89554J = readMode;
    }

    /* renamed from: I0 */
    public boolean m96911I0() {
        return this.f89553I;
    }

    /* renamed from: I1 */
    public void m96912I1(int readType) {
        this.f89574r = readType;
    }

    /* renamed from: J */
    public bookCatelog m96913J(int pageNo, int level) {
        return m96916K(pageNo, level, "com/chaoxing/reader/document/bookCatelog");
    }

    /* renamed from: J0 */
    public boolean m96914J0() {
        return this.f89547C;
    }

    /* renamed from: J1 */
    public void m96915J1(String ssoiac) {
        this.f89555K = ssoiac;
    }

    /* renamed from: K */
    public bookCatelog m96916K(int pageNo, int level, String bookCatelogClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getChapterInfoByPageNumber(pageNo, level, bookCatelogClassFilePath);
        }
        return null;
    }

    /* renamed from: K0 */
    public final String m96917K0(String ssid, String picName) throws NoSuchAlgorithmException {
        String str = ssid + "_" + picName;
        return f89544N + C26104j.m106658d(str + "Lp=Bzyy=OK-/DssOld") + "/" + str;
    }

    /* renamed from: K1 */
    public void m96918K1(int page) {
        this.f89560d = page;
    }

    /* renamed from: L */
    public int m96919L() {
        return this.f89562f;
    }

    /* renamed from: L0 */
    public Bitmap m96920L0(NoteInfo pn2) {
        return m96923M0(pn2, "com/chaoxing/reader/document/NoteInfo");
    }

    /* renamed from: L1 */
    public void m96921L1(String did) {
        this.f89571o = did;
    }

    /* renamed from: M */
    public CurBookNotes m96922M() {
        return m96925N("com/chaoxing/reader/document/CurBookNotes", "com/chaoxing/reader/document/NoteInfo");
    }

    /* renamed from: M0 */
    public Bitmap m96923M0(NoteInfo pn2, String noteInfoClassFilePath) {
        byte[] bArrModifyCurPageNoteById;
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if ((i11 == 101 || i11 == 102) && (bArrModifyCurPageNoteById = this.f89568l.modifyCurPageNoteById(pn2, noteInfoClassFilePath)) != null) {
            return m96982j(bArrModifyCurPageNoteById, Bitmap.Config.RGB_565);
        }
        return null;
    }

    /* renamed from: M1 */
    public void m96924M1(String userName) {
        this.f89551G = userName;
    }

    /* renamed from: N */
    public CurBookNotes m96925N(String curBookNotesClassFilePath, String noteInfoClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getBookNotes(curBookNotesClassFilePath, noteInfoClassFilePath);
        }
        return null;
    }

    /* renamed from: N1 */
    public void m96927N1(int screenWidth, int screenHeight) {
        if (screenWidth < screenHeight) {
            int i11 = this.f89573q;
            if (i11 == 50 || i11 == 1 || i11 == 3) {
                this.f89566j.setOutputWidth(screenWidth);
                this.f89566j.setOutputHeight(screenHeight);
                this.f89566j.setZoomType(2);
                return;
            } else {
                if (i11 == 51 || i11 == 2 || i11 == 4 || i11 == 100) {
                    MuPDFCore.setOutputWidth(screenWidth);
                    MuPDFCore.setOutputHeight(screenHeight);
                    return;
                }
                return;
            }
        }
        int i12 = this.f89573q;
        if (i12 == 50 || i12 == 1 || i12 == 3) {
            this.f89566j.setOutputWidth(screenWidth);
            this.f89566j.setOutputHeight(screenHeight);
            this.f89566j.setZoomType(1);
        } else if (i12 == 51 || i12 == 2 || i12 == 4 || i12 == 100) {
            MuPDFCore.setOutputWidth(screenWidth);
            MuPDFCore.setOutputHeight(screenHeight);
        }
    }

    /* renamed from: O */
    public CurPageNotes m96928O() {
        return m96931P("com/chaoxing/reader/document/CurPageNotes", "com/chaoxing/reader/document/NoteInfo");
    }

    /* renamed from: O0 */
    public int m96929O0(BookPagesInfo bpi) {
        if (this.f89574r != 0) {
            return 1;
        }
        int i11 = this.f89573q;
        if (i11 != 101 && i11 != 102) {
            return 1;
        }
        this.f89568l.movePageToRecord(bpi, "com/chaoxing/reader/document/BookPagesInfo");
        return m96937R();
    }

    /* renamed from: O1 */
    public void m96930O1(int ratio) {
        this.f89568l.setZoomRatio(ratio);
    }

    /* renamed from: P */
    public CurPageNotes m96931P(String curPageNotesClassFilePath, String noteInfoClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getCurPageNotes(curPageNotesClassFilePath, noteInfoClassFilePath);
        }
        return null;
    }

    /* renamed from: P0 */
    public final BitmapData m96932P0(PageInfo pi2) {
        int i11;
        if (pi2.pageNo <= 0 || pi2.pageType <= 0) {
            return null;
        }
        BitmapData bitmapData = new BitmapData();
        int numberInFile = this.f89567k.getNumberInFile(pi2.pageType, pi2.pageNo);
        int i12 = numberInFile - 1;
        try {
            String str = this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + BookFormat.FORMAT_PDF;
            File file = new File(str);
            if (!file.exists()) {
                this.f89567k.preparePage(pi2.pageType, pi2.pageNo);
            }
            if (!file.exists()) {
                this.f89567k.SetBookAuth(C2795a.f2746f);
                this.f89567k.preparePage(pi2.pageType, pi2.pageNo);
                if (file.exists()) {
                    m96963c1(C2795a.f2746f);
                } else {
                    m96963c1(this.f89563g);
                }
            }
            MuPDFCore muPDFCore = new MuPDFCore(str);
            muPDFCore.setReadMode(this.f89554J, 0.6f);
            muPDFCore.countPages();
            bitmapData.maxSize = new PointF(this.f89577u * 2, this.f89578v * 2);
            PointF pageSize = muPDFCore.getPageSize(i12);
            int outputWidth = (int) MuPDFCore.getOutputWidth();
            float fMin = this.f89577u > this.f89578v ? outputWidth / pageSize.x : Math.min(outputWidth / pageSize.x, ((int) MuPDFCore.getOutputHeight()) / pageSize.y);
            Point point = new Point((int) (pageSize.x * fMin), (int) (pageSize.y * fMin));
            int i13 = point.x;
            if (i13 > 0 && (i11 = point.y) > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i11, Bitmap.Config.ARGB_8888);
                int i14 = point.x;
                int i15 = point.y;
                muPDFCore.drawPage(i12, bitmapCreateBitmap, i14, i15, 0, 0, i14, i15);
                bitmapData.setBitmap(bitmapCreateBitmap);
            }
            muPDFCore.onDestroy();
            return bitmapData;
        } catch (Exception e11) {
            e11.printStackTrace();
            return bitmapData;
        } catch (OutOfMemoryError e12) {
            e12.printStackTrace();
            C23510c.m94648l(this.f89559c).m94650b();
            return bitmapData;
        }
    }

    /* renamed from: P1 */
    public void m96933P1(int screenWidth, int screenHeight) {
        this.f89577u = screenWidth;
        this.f89578v = screenHeight;
    }

    /* renamed from: Q */
    public PageOutDataInfo m96934Q() {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getCurrentPage();
        }
        return null;
    }

    /* renamed from: Q0 */
    public void m96935Q0() {
        if (this.f89574r == 0) {
            int i11 = this.f89573q;
            if (i11 == 101 || i11 == 102) {
                this.f89568l.getNextPage(false);
            }
        }
    }

    /* renamed from: Q1 */
    public int m96936Q1() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.zoomDefault();
        }
        return -100;
    }

    /* renamed from: R */
    public int m96937R() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getCurrentPageNum();
        }
        return 0;
    }

    /* renamed from: R0 */
    public int m96938R0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.openBook(this.f89564h);
        }
        return 0;
    }

    /* renamed from: R1 */
    public int m96939R1() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.zoomIn();
        }
        return -100;
    }

    /* renamed from: S */
    public BookPagesInfo m96940S(BookPagesInfo bpi) {
        return m96943T(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: S0 */
    public int m96941S0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.openBookNew(this.f89564h);
        }
        return 0;
    }

    /* renamed from: S1 */
    public int m96942S1() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.zoomOut();
        }
        return -100;
    }

    /* renamed from: T */
    public BookPagesInfo m96943T(BookPagesInfo bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getCurrentRecord(bookPagesInfoClassFilePath);
        }
        return null;
    }

    /* renamed from: T0 */
    public int m96944T0() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.popRecordBuffer();
        }
        return -100;
    }

    /* renamed from: U */
    public Bitmap m96945U() {
        return NBSBitmapFactoryInstrumentation.decodeResource(this.f89559c.getResources(), R.drawable.arrow_down_float);
    }

    /* renamed from: U0 */
    public void m96946U0() {
        if (this.f89574r == 0) {
            int i11 = this.f89573q;
            if (i11 == 101 || i11 == 102) {
                this.f89568l.getPrevPage(false);
            }
        }
    }

    /* renamed from: V */
    public int m96947V(PageInfo pi2) {
        HashMap<Integer, Integer> map = this.f89570n;
        if (map == null || map.size() <= 0) {
            return 0;
        }
        return this.f89570n.get(Integer.valueOf(pi2.pageNo)).intValue();
    }

    /* renamed from: W */
    public BookPagesInfo[] m96949W() {
        return m96951X("com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: W0 */
    public int m96950W0(BookPagesInfo bpi) {
        return m96952X0(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: X */
    public BookPagesInfo[] m96951X(String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getEbookPagesInfo(bookPagesInfoClassFilePath);
        }
        return null;
    }

    /* renamed from: X0 */
    public int m96952X0(BookPagesInfo bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.pushRecordIntoBuffer(bpi, bookPagesInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: Y */
    public String m96953Y() {
        return this.f89564h;
    }

    /* renamed from: Z */
    public PageInfo m96954Z(int pageType, int pageNo) throws NumberFormatException {
        PageInfo pageInfo = this.f89582z.get(Integer.valueOf(pageNo));
        if (pageInfo != null) {
            if (pageType == pageInfo.pageType && pageNo == pageInfo.pageNo) {
                return pageInfo;
            }
            return null;
        }
        String imgInfo = this.f89566j.getImgInfo(pageType, pageNo);
        if (imgInfo == null) {
            return null;
        }
        PageInfo pageInfo2 = new PageInfo();
        String[] strArrM24721M = C6782k.m24721M(imgInfo, "*");
        if (strArrM24721M.length < 2) {
            return null;
        }
        int i11 = Integer.parseInt(strArrM24721M[0]);
        int i12 = Integer.parseInt(strArrM24721M[1]);
        if (i11 <= 0 || i11 >= 5000 || i12 <= 0 || i12 >= 5000) {
            return null;
        }
        pageInfo2.pageType = pageType;
        pageInfo2.pageNo = pageNo;
        this.f89582z.put(Integer.valueOf(pageNo), pageInfo2);
        return pageInfo2;
    }

    /* renamed from: a0 */
    public int m96956a0() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getLastError();
        }
        return -100;
    }

    /* renamed from: b0 */
    public float m96959b0() {
        if (this.f89574r != 0) {
            return -100.0f;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getVertSpace();
        }
        return -100.0f;
    }

    /* renamed from: b1 */
    public void m96960b1(int type) {
        this.f89581y = type;
    }

    /* renamed from: c0 */
    public int m96962c0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getMarginBottom();
        }
        return 0;
    }

    /* renamed from: c1 */
    public void m96963c1(String bookKey) {
        this.f89563g = bookKey;
        pdzParser pdzparser = this.f89567k;
        if (pdzparser != null) {
            pdzparser.SetBookAuth(bookKey);
        }
    }

    /* renamed from: d0 */
    public Rect m96965d0() {
        int i11;
        return (this.f89574r == 0 && ((i11 = this.f89573q) == 101 || i11 == 102)) ? new Rect(this.f89568l.getMarginLeft(), this.f89568l.getMarginTop(), this.f89568l.getMarginRight(), this.f89568l.getMarginBottom()) : new Rect(0, 0, 0, 0);
    }

    /* renamed from: d1 */
    public void m96966d1(String name) {
        this.f89565i = name;
    }

    /* renamed from: e0 */
    public int m96968e0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getMarginLeft();
        }
        return 0;
    }

    /* renamed from: e1 */
    public void m96969e1(C23512e bookReaderInfo) {
        this.f89556L = bookReaderInfo;
    }

    /* renamed from: f */
    public final int m96970f(byte b11) {
        return b11 >= 0 ? b11 : b11 + 256;
    }

    /* renamed from: f0 */
    public int m96971f0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getMarginRight();
        }
        return 0;
    }

    /* renamed from: f1 */
    public void m96972f1(int bookType) {
        this.f89573q = bookType;
    }

    /* renamed from: g0 */
    public int m96974g0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getMarginTop();
        }
        return 0;
    }

    /* renamed from: g1 */
    public void m96975g1(boolean mode) {
        this.f89561e = mode;
    }

    /* renamed from: h */
    public void m96976h(PageInfo pi2) {
        int i11 = this.f89573q;
        if (i11 == 51 || i11 == 2) {
            try {
                this.f89552H = new MuPDFCore(this.f89548D + "/" + this.f89567k.getInFileName(pi2.pageType, pi2.pageNo) + ".pdf.pdf");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: i0 */
    public PageOutDataInfo m96980i0(boolean isCache) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getNextPage(isCache);
        }
        return null;
    }

    /* renamed from: i1 */
    public int m96981i1(CurBookNotes cbn) {
        return m96984j1(cbn, "com/chaoxing/reader/document/CurBookNotes", "com/chaoxing/reader/document/NoteInfo");
    }

    /* renamed from: j */
    public final Bitmap m96982j(byte[] imgData, Bitmap.Config cfg) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        int length = imgData.length;
        options.inJustDecodeBounds = false;
        options.inDither = false;
        options.inPurgeable = true;
        options.inMutable = true;
        options.inPreferredConfig = cfg;
        try {
            bitmapDecodeByteArray = NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
            if (bitmapDecodeByteArray == null) {
                try {
                    if (m96905G0(imgData)) {
                        return m96985k(imgData, cfg);
                    }
                } catch (OutOfMemoryError e11) {
                    e = e11;
                    e.printStackTrace();
                    try {
                        C23510c.m94648l(this.f89559c).m94650b();
                        Bitmap bitmapDecodeByteArray2 = NBSBitmapFactoryInstrumentation.decodeByteArray(imgData, 0, length, options);
                        return (bitmapDecodeByteArray2 == null && m96905G0(imgData)) ? m96985k(imgData, cfg) : bitmapDecodeByteArray2;
                    } catch (OutOfMemoryError unused) {
                        return bitmapDecodeByteArray;
                    }
                }
            }
            return bitmapDecodeByteArray;
        } catch (OutOfMemoryError e12) {
            e = e12;
            bitmapDecodeByteArray = null;
        }
    }

    /* renamed from: j0 */
    public int m96983j0(int pageType, int pageNo) {
        return this.f89567k.getNumberInFile(pageType, pageNo);
    }

    /* renamed from: j1 */
    public int m96984j1(CurBookNotes cbn, String curBookNotesClassFilePath, String noteInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setBookNotes(cbn, curBookNotesClassFilePath, noteInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: k */
    public final Bitmap m96985k(byte[] imgData, Bitmap.Config cfg) {
        Bitmap bitmapCreateBitmap;
        int iM96970f = m96970f(imgData[18]) | (m96970f(imgData[19]) << 8) | (m96970f(imgData[20]) << 16) | (m96970f(imgData[21]) << 24);
        int iM96970f2 = m96970f(imgData[22]) | (m96970f(imgData[23]) << 8) | (m96970f(imgData[24]) << 16) | (m96970f(imgData[25]) << 24);
        int iM96970f3 = (m96970f(imgData[13]) << 24) | m96970f(imgData[10]) | (m96970f(imgData[11]) << 8) | (m96970f(imgData[12]) << 16);
        int iM96970f4 = (m96970f(imgData[28]) | (m96970f(imgData[29]) << 8)) / 8;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(iM96970f, iM96970f2, cfg);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            try {
                C23510c.m94648l(this.f89559c).m94650b();
                bitmapCreateBitmap = Bitmap.createBitmap(iM96970f, iM96970f2, cfg);
            } catch (OutOfMemoryError unused) {
                bitmapCreateBitmap = null;
            }
        }
        if (bitmapCreateBitmap == null) {
            return bitmapCreateBitmap;
        }
        for (int i11 = 0; i11 < iM96970f2; i11++) {
            for (int i12 = 0; i12 < iM96970f; i12++) {
                int i13 = (((i11 * iM96970f) + i12) * iM96970f4) + iM96970f3;
                int iM96970f5 = -16777216;
                for (int i14 = 0; i14 < iM96970f4; i14++) {
                    iM96970f5 += m96970f(imgData[i13 + i14]) << (i14 * 8);
                }
                bitmapCreateBitmap.setPixel(i12, (iM96970f2 - i11) - 1, iM96970f5);
            }
        }
        return bitmapCreateBitmap;
    }

    /* renamed from: k0 */
    public final String m96986k0(String ssid, String pdgFileName) {
        File file = new File(this.f89576t, "online_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, ssid);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return String.format("%s/%s/%s", file.getAbsolutePath(), ssid, pdgFileName);
    }

    /* renamed from: k1 */
    public int m96987k1(com.chaoxing.reader.document.PageWordInfo pwi) {
        return m96990l1(pwi, "com/chaoxing/reader/document/PageWordInfo", "com/chaoxing/reader/document/LineInfo", "com/chaoxing/reader/document/WordInfo");
    }

    /* renamed from: l */
    public Bitmap m96988l(int id2) {
        byte[] bArrDeleteCurPageNoteById;
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if ((i11 == 101 || i11 == 102) && (bArrDeleteCurPageNoteById = this.f89568l.deleteCurPageNoteById(id2)) != null) {
            return m96982j(bArrDeleteCurPageNoteById, Bitmap.Config.RGB_565);
        }
        return null;
    }

    /* renamed from: l0 */
    public PageOutDataInfo m96989l0(BookPagesInfo bpi) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getPageByRecord(bpi, "com/chaoxing/reader/document/BookPagesInfo");
        }
        return null;
    }

    /* renamed from: l1 */
    public int m96990l1(com.chaoxing.reader.document.PageWordInfo pwi, String pageWordInfoClassFilePath, String lineInfoClassFilePath, String wordInfoClassFilePath) {
        EpubParser epubParser;
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if ((i11 == 101 || i11 == 102) && (epubParser = this.f89568l) != null) {
            return epubParser.setCurPageWordInfo(pwi, pageWordInfoClassFilePath, lineInfoClassFilePath, wordInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: m0 */
    public BookPagesInfo m96992m0() {
        return m96995n0("com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: m1 */
    public int m96993m1(int pageNo) {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setCurrentPageNum(pageNo);
        }
        return 0;
    }

    /* renamed from: n0 */
    public BookPagesInfo m96995n0(String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getPageEndRecord(bookPagesInfoClassFilePath);
        }
        return null;
    }

    /* renamed from: n1 */
    public int m96996n1(BookPagesInfo bpi) {
        return this.f89568l.setCurrentRecord(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: o */
    public void m96997o() {
        MuPDFCore muPDFCore = this.f89552H;
        if (muPDFCore != null) {
            muPDFCore.onDestroy();
            this.f89552H = null;
        }
    }

    /* renamed from: o0 */
    public String m96998o0() {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getPageInfoFileName();
        }
        return null;
    }

    /* renamed from: o1 */
    public int m96999o1(BookPagesInfo bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setCurrentRecord(bpi, bookPagesInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: p */
    public Bitmap m97000p(NoteInfo pn2) {
        return m97015u(pn2, "com/chaoxing/reader/document/NoteInfo", "com/chaoxing/reader/document/BitmapInfo");
    }

    /* renamed from: p0 */
    public int m97001p0(BookPagesInfo bpi) {
        return m97004q0(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: p1 */
    public void m97002p1(PageInfo pi2, int status) {
        HashMap<Integer, Integer> map = this.f89570n;
        if (map == null || map.size() <= 0) {
            return;
        }
        this.f89570n.put(Integer.valueOf(pi2.pageNo), Integer.valueOf(status));
    }

    /* renamed from: q */
    public Bitmap m97003q(NoteInfo pn2, String noteInfoClassFilePath) {
        byte[] bArrDrawCurPageHighLight;
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if ((i11 == 101 || i11 == 102) && (bArrDrawCurPageHighLight = this.f89568l.drawCurPageHighLight(pn2, noteInfoClassFilePath)) != null) {
            return m96982j(bArrDrawCurPageHighLight, Bitmap.Config.RGB_565);
        }
        return null;
    }

    /* renamed from: q0 */
    public int m97004q0(BookPagesInfo bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getPageNumberByRecord(bpi, bookPagesInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: q1 */
    public void m97005q1(boolean bDownloadingPic) {
        this.f89553I = bDownloadingPic;
    }

    /* renamed from: r1 */
    public int m97008r1(BookPagesInfo[] bpi) {
        return m97011s1(bpi, "com/chaoxing/reader/document/BookPagesInfo");
    }

    /* renamed from: s1 */
    public int m97011s1(BookPagesInfo[] bpi, String bookPagesInfoClassFilePath) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setEbookPagesInfo(bpi, bookPagesInfoClassFilePath);
        }
        return -100;
    }

    /* renamed from: t */
    public Bitmap m97012t(NoteInfo pn2) {
        return m97015u(pn2, "com/chaoxing/reader/document/NoteInfo", "com/chaoxing/reader/document/BitmapInfo");
    }

    /* renamed from: t1 */
    public void m97014t1(EpubParser parser) {
        this.f89568l = parser;
    }

    /* renamed from: u */
    public Bitmap m97015u(NoteInfo pn2, String noteInfoClassFilePath, String bitmapInfoClassFilePath) {
        BitmapInfoBak bitmapInfoBakDrawCurPageHighLightObj;
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if ((i11 != 101 && i11 != 102) || (bitmapInfoBakDrawCurPageHighLightObj = this.f89568l.drawCurPageHighLightObj(pn2, noteInfoClassFilePath, bitmapInfoClassFilePath)) == null) {
            return null;
        }
        pn2.setNoteID(bitmapInfoBakDrawCurPageHighLightObj.getIndex());
        pn2.setFileID(bitmapInfoBakDrawCurPageHighLightObj.getFileId());
        return m96982j(bitmapInfoBakDrawCurPageHighLightObj.getByteArray(), Bitmap.Config.RGB_565);
    }

    /* renamed from: u0 */
    public PageOutDataInfo m97016u0(boolean isCache) {
        if (this.f89574r != 0) {
            return null;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getPrevPage(isCache);
        }
        return null;
    }

    /* renamed from: u1 */
    public void m97017u1(String filePath) {
        this.f89564h = filePath;
    }

    /* renamed from: v */
    public int m97018v(int width, int height) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.outputSizeChaged(width, height);
        }
        return -100;
    }

    /* renamed from: v0 */
    public int m97019v0() {
        return this.f89554J;
    }

    /* renamed from: v1 */
    public void m97020v1(String file) {
        this.f89549E = file;
    }

    /* renamed from: w0 */
    public int m97022w0() {
        return this.f89560d;
    }

    /* renamed from: w1 */
    public int m97023w1(int type) {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.setHighLightColorTypeAutoChange(type);
        }
        return -100;
    }

    /* renamed from: x */
    public int m97024x() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getAllPageNum();
        }
        return 0;
    }

    /* renamed from: x0 */
    public int m97025x0() {
        if (this.f89574r != 0) {
            return 0;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getStatus();
        }
        return 0;
    }

    /* renamed from: x1 */
    public void m97026x1(File homeFolder) {
        this.f89576t = homeFolder;
    }

    /* renamed from: y */
    public PageOutDataInfo m97027y(int pageNo) {
        PageInfo pageInfo = new PageInfo();
        pageInfo.pageNo = pageNo;
        pageInfo.pageType = 6;
        return m97030z(pageInfo);
    }

    /* renamed from: y0 */
    public int m97028y0() {
        return this.f89545A;
    }

    /* renamed from: y1 */
    public void m97029y1(File infoRuleFile) {
        this.f89575s = infoRuleFile;
    }

    /* renamed from: z */
    public PageOutDataInfo m97030z(PageInfo pi2) throws Throwable {
        String pdgFileName;
        pdzParser pdzparser;
        PageOutDataInfo pageOutDataInfo = new PageOutDataInfo();
        pageOutDataInfo.bitmapData = new BitmapData();
        int i11 = this.f89574r;
        if (i11 == 0) {
            int i12 = this.f89573q;
            if (i12 == 1) {
                byte[] pdzBuffer = this.f89566j.parsePdzBuffer(this.f89564h, this.f89563g, pi2.pageType, pi2.pageNo, 0, 0);
                if (pdzBuffer == null && (pdzBuffer = this.f89566j.parsePdzBuffer(this.f89564h, C2795a.f2746f, pi2.pageType, pi2.pageNo, 0, 0)) != null) {
                    m96963c1(C2795a.f2746f);
                }
                pageOutDataInfo.bitmapData.setBitmap(m96979i(pdzBuffer));
                System.gc();
                return pageOutDataInfo;
            }
            if (i12 == 2) {
                synchronized (this.f89550F) {
                    this.f89567k.StartPdf(this.f89564h, "", "", new int[]{0}, new int[]{0}, this.f89548D);
                    pageOutDataInfo.bitmapData = m96932P0(pi2);
                }
                return pageOutDataInfo;
            }
            if (i12 == 101 || i12 == 102) {
                return this.f89568l.gotoPage(pi2.pageNo);
            }
            if (i12 != 100) {
                if (i12 == 50) {
                    String str = this.f89564h + "/" + C23895t.m97237b(pi2.pageType, pi2.pageNo, 0);
                    pageOutDataInfo.bitmapData.setBitmap(m96979i(this.f89581y == 1 ? this.f89566j.parsePdg1Buffer(str, pi2.pageType, pi2.pageNo, this.f89579w, this.f89580x) : this.f89566j.parsePdg1Buffer(str, pi2.pageType, pi2.pageNo, new int[]{0}, new int[]{0})));
                    System.gc();
                    return pageOutDataInfo;
                }
                if (i12 != 51) {
                    return null;
                }
                String str2 = this.f89564h + "/" + this.f89567k.getPdgFileName(this.f89575s.getAbsolutePath(), pi2.pageType, pi2.pageNo);
                int[] iArr = {0};
                int[] iArr2 = {0};
                synchronized (this.f89550F) {
                    try {
                        if (this.f89581y == 1) {
                            this.f89567k.StartPdf(str2, "", "", this.f89579w, this.f89580x, this.f89548D);
                        } else {
                            this.f89567k.StartPdf(str2, "", "", iArr, iArr2, this.f89548D);
                        }
                        pageOutDataInfo.bitmapData = m96932P0(pi2);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return pageOutDataInfo;
            }
            PointF pageSize = this.f89569m.getPageSize(pi2.pageNo - 1);
            float outputWidth = MuPDFCore.getOutputWidth() > MuPDFCore.getOutputHeight() ? (MuPDFCore.getOutputWidth() - 50.0f) / pageSize.x : Math.min(MuPDFCore.getOutputWidth() / pageSize.x, MuPDFCore.getOutputHeight() / pageSize.y);
            Point point = new Point((int) (pageSize.x * outputWidth), (int) (pageSize.y * outputWidth));
            if (point.x > 0 && point.y > 0) {
                System.gc();
                int i13 = point.x;
                int i14 = point.y;
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, config);
                MuPDFCore muPDFCore = this.f89569m;
                int i15 = pi2.pageNo - 1;
                int i16 = point.x;
                int i17 = point.y;
                muPDFCore.drawPage(i15, bitmapCreateBitmap, i16, i17, 0, 0, i16, i17);
                byte[] bArrM96967e = m96967e(bitmapCreateBitmap);
                if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                    System.gc();
                }
                if (bArrM96967e != null && bArrM96967e.length > 0) {
                    System.gc();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = false;
                    options.inDither = false;
                    options.inPurgeable = true;
                    options.inPreferredConfig = config;
                    pageOutDataInfo.bitmapData.setBitmap(NBSBitmapFactoryInstrumentation.decodeByteArray(bArrM96967e, 0, bArrM96967e.length, options));
                    System.gc();
                    return pageOutDataInfo;
                }
            }
        } else {
            if (i11 != 1) {
                if (i11 == 2) {
                    String sSId = this.f89572p.getSSId();
                    String str3 = String.format(Locale.getDefault(), "%06d", Integer.valueOf(pi2.pageNo));
                    String strM96917K0 = m96917K0(sSId, str3);
                    File file = new File(m96986k0(sSId, str3 + ".png"));
                    if (file.exists()) {
                        try {
                            byte[] bArrM97099a = C23885j.m97099a(file);
                            if (bArrM97099a != null) {
                                pageOutDataInfo.bitmapData.setBitmap(m96979i(bArrM97099a));
                                System.gc();
                                return pageOutDataInfo;
                            }
                            file.delete();
                        } catch (OutOfMemoryError e11) {
                            e11.printStackTrace();
                            try {
                                C23510c.m94648l(this.f89559c).m94650b();
                                C23885j.m97099a(file);
                            } catch (OutOfMemoryError unused) {
                            }
                            return null;
                        }
                    } else {
                        byte[] bArrM96898E = m96898E(strM96917K0);
                        if (bArrM96898E != null) {
                            C23885j.m97100b(file, bArrM96898E);
                            pageOutDataInfo.bitmapData.setBitmap(m96979i(bArrM96898E));
                            System.gc();
                            return pageOutDataInfo;
                        }
                    }
                }
                return null;
            }
            String bookUrl = this.f89572p.getBookUrl();
            String sSId2 = this.f89572p.getSSId();
            String strSubstring = bookUrl.substring(0, bookUrl.lastIndexOf("/") + 1);
            int i18 = this.f89573q;
            if (i18 == 50) {
                pdgFileName = C23895t.m97237b(pi2.pageType, pi2.pageNo, 0);
            } else if (i18 == 51) {
                File file2 = this.f89575s;
                if (file2 == null || (pdzparser = this.f89567k) == null) {
                    return null;
                }
                pdgFileName = pdzparser.getPdgFileName(file2.getAbsolutePath(), pi2.pageType, pi2.pageNo);
            } else {
                pdgFileName = null;
            }
            String str4 = String.format("%s%s", strSubstring, pdgFileName);
            String strM96986k0 = m96986k0(sSId2, pdgFileName);
            File file3 = new File(strM96986k0);
            if (file3.exists()) {
                int[] iArr3 = {0};
                int[] iArr4 = {0};
                int i19 = this.f89573q;
                if (i19 == 50) {
                    pageOutDataInfo.bitmapData.setBitmap(m96979i(this.f89566j.parsePdg1Buffer(strM96986k0, pi2.pageType, pi2.pageNo, iArr3, iArr4)));
                    System.gc();
                    return pageOutDataInfo;
                }
                if (i19 != 51) {
                    return null;
                }
                synchronized (this.f89550F) {
                    this.f89567k.StartPdf(strM96986k0, "", "", iArr3, iArr4, this.f89548D);
                    pageOutDataInfo.bitmapData = m96932P0(pi2);
                }
                return pageOutDataInfo;
            }
            BitmapData bitmapDataM96964d = m96964d(str4, 0, pi2, file3);
            pageOutDataInfo.bitmapData = bitmapDataM96964d;
            if ((bitmapDataM96964d == null || bitmapDataM96964d.isEmpty()) && this.f89570n.get(Integer.valueOf(pi2.pageNo)).intValue() != 2) {
                for (int i21 = 0; i21 < 3; i21++) {
                    BitmapData bitmapDataM96964d2 = m96964d(str4, 0, pi2, file3);
                    pageOutDataInfo.bitmapData = bitmapDataM96964d2;
                    if (bitmapDataM96964d2 != null && !bitmapDataM96964d2.isEmpty()) {
                        break;
                    }
                }
            }
        }
        return pageOutDataInfo;
    }

    /* renamed from: z0 */
    public int m97031z0() {
        if (this.f89574r != 0) {
            return -100;
        }
        int i11 = this.f89573q;
        if (i11 == 101 || i11 == 102) {
            return this.f89568l.getTabSize();
        }
        return -100;
    }

    /* renamed from: z1 */
    public void m97032z1(int[] id2, int[] bindingnum) {
        this.f89579w = id2;
        this.f89580x = bindingnum;
    }

    public C23876b(Context context) {
        this.f89560d = 1;
        this.f89561e = false;
        this.f89559c = context;
        this.f89560d = 1;
        this.f89561e = false;
    }

    /* renamed from: Y0 */
    public static final Bitmap m96884Y0(Bitmap bitmap, int maxSize) {
        int i11;
        boolean z11;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            if (width > maxSize) {
                i11 = (height * maxSize) / width;
                z11 = true;
            }
            z11 = false;
            i11 = maxSize;
        } else {
            if (height > maxSize) {
                int i12 = (width * maxSize) / height;
                i11 = maxSize;
                maxSize = i12;
                z11 = true;
            }
            z11 = false;
            i11 = maxSize;
        }
        if (z11) {
            return Bitmap.createScaledBitmap(bitmap, maxSize, i11, true);
        }
        return bitmap;
    }

    /* renamed from: Z0 */
    public static final Bitmap m96885Z0(Bitmap bitmap, int width, int height) {
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        if (width2 == width && height2 == height) {
            return bitmap;
        }
        return Bitmap.createScaledBitmap(bitmap, width, height, true);
    }

    /* renamed from: N0 */
    public Bitmap m96926N0(com.chaoxing.reader.document.PageWordInfo pwi, NoteInfo pn2) {
        if (m96987k1(pwi) != 0) {
            C6335d.m22919d().mo22907e("BitmapManager", "modifyCurPageNoteById: set PageWordInfo error.");
            return null;
        }
        return m96920L0(pn2);
    }

    /* renamed from: m */
    public Bitmap m96991m(com.chaoxing.reader.document.PageWordInfo pwi, int id2) {
        if (m96987k1(pwi) != 0) {
            C6335d.m22919d().mo22907e("BitmapManager", "deleteCurPageNoteById: set PageWordInfo error.");
            return null;
        }
        return m96988l(id2);
    }

    /* renamed from: n */
    public void m96994n() {
        m96997o();
    }

    /* renamed from: r */
    public Bitmap m97006r(com.chaoxing.reader.document.PageWordInfo pwi, NoteInfo pn2) {
        if (m96987k1(pwi) != 0) {
            C6335d.m22919d().mo22907e("BitmapManager", "drawCurPageHighLight: set PageWordInfo error.");
            return null;
        }
        return m97015u(pn2, "com/chaoxing/reader/document/NoteInfo", "com/chaoxing/reader/document/BitmapInfo");
    }

    /* renamed from: s */
    public Bitmap m97009s(com.chaoxing.reader.document.PageWordInfo pwi, NoteInfo pn2, int type) {
        if (m96987k1(pwi) != 0) {
            C6335d.m22919d().mo22907e("BitmapManager", "drawCurPageHighLight: set PageWordInfo error.");
            return null;
        }
        m97023w1(type);
        return m97015u(pn2, "com/chaoxing/reader/document/NoteInfo", "com/chaoxing/reader/document/BitmapInfo");
    }
}
