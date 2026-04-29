package com.chaoxing.reader.epub.widget;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.reader.epub.C23618b;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubPagerAdapter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.widget.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23706b {

    /* renamed from: a */
    public final EpubPagerAdapter f88366a;

    /* renamed from: b */
    public final DocumentPager f88367b;

    /* renamed from: c */
    public C23618b f88368c;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0127  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m95779a(EpubPage epubPage) {
        char c11;
        EpubPage epubPageM95812b;
        Bitmap bitmapM95181a = epubPage.m95181a();
        if (bitmapM95181a == null || bitmapM95181a.isRecycled()) {
            return;
        }
        Log.i("EPUB_READER", String.format("recycle page : trigger item : %d/%d", Integer.valueOf(epubPage.m95182b().m95607a()), Integer.valueOf(epubPage.m95184d())));
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f88367b.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindFirstVisibleItemPosition >= this.f88366a.getItemCount() || iFindLastVisibleItemPosition == -1 || iFindLastVisibleItemPosition >= this.f88366a.getItemCount()) {
            c11 = 1;
        } else {
            EpubPage epubPageM95812b2 = this.f88366a.m95201p(iFindFirstVisibleItemPosition).m95812b();
            EpubPage epubPageM95812b3 = this.f88366a.m95201p(iFindLastVisibleItemPosition).m95812b();
            c11 = 1;
            Log.i("EPUB_READER", String.format("recycle page : visible position : %d ~ %d [%d/%d ~ %d/%d]", Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition), Integer.valueOf(epubPageM95812b2.m95182b().m95607a()), Integer.valueOf(epubPageM95812b2.m95184d()), Integer.valueOf(epubPageM95812b3.m95182b().m95607a()), Integer.valueOf(epubPageM95812b3.m95184d())));
        }
        for (int i11 = 0; i11 < this.f88366a.getItemCount(); i11++) {
            if (i11 < iFindFirstVisibleItemPosition - 1) {
                EpubPage epubPageM95812b4 = this.f88366a.m95201p(i11).m95812b();
                if (epubPageM95812b4 != null) {
                    Bitmap bitmapM95181a2 = epubPageM95812b4.m95181a();
                    epubPageM95812b4.m95189i(null);
                    if (bitmapM95181a2 != null && !bitmapM95181a2.isRecycled()) {
                        bitmapM95181a2.recycle();
                        Integer numValueOf = Integer.valueOf(i11);
                        Integer numValueOf2 = Integer.valueOf(epubPageM95812b4.m95182b().m95607a());
                        Integer numValueOf3 = Integer.valueOf(epubPageM95812b4.m95184d());
                        Object[] objArr = new Object[3];
                        objArr[0] = numValueOf;
                        objArr[c11] = numValueOf2;
                        objArr[2] = numValueOf3;
                        Log.i("EPUB_READER", String.format("recycle page : recycle page : position = %d [%d/%d]", objArr));
                    }
                }
            } else if (i11 <= (iFindLastVisibleItemPosition == 0 ? iFindLastVisibleItemPosition + 2 : iFindLastVisibleItemPosition + 1) && (epubPageM95812b = this.f88366a.m95201p(i11).m95812b()) != null) {
                Bitmap bitmapM95181a3 = epubPageM95812b.m95181a();
                if (bitmapM95181a3 != null && !bitmapM95181a3.isRecycled()) {
                    Integer numValueOf4 = Integer.valueOf(i11);
                    Integer numValueOf5 = Integer.valueOf(epubPageM95812b.m95182b().m95607a());
                    Integer numValueOf6 = Integer.valueOf(epubPageM95812b.m95184d());
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = numValueOf4;
                    objArr2[c11] = numValueOf5;
                    objArr2[2] = numValueOf6;
                    Log.i("EPUB_READER", String.format("recycle page : not recycle page : position = %d [%d/%d]", objArr2));
                }
            }
        }
        Log.i("EPUB_READER", "recycle page time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0123  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m95780b(EpubPage epubPage) {
        char c11;
        EpubPage epubPageM95812b;
        Bitmap bitmapM95181a = epubPage.m95181a();
        if (bitmapM95181a == null || bitmapM95181a.isRecycled()) {
            return;
        }
        Log.i("EPUB_READER", String.format("recycle page : trigger item : %d/%d", Integer.valueOf(epubPage.m95182b().m95607a()), Integer.valueOf(epubPage.m95184d())));
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iM95436n = this.f88368c.m95436n();
        int iM95436n2 = this.f88368c.m95436n();
        if (iM95436n == -1 || iM95436n >= this.f88368c.m95439q() || iM95436n2 == -1 || iM95436n2 >= this.f88368c.m95439q()) {
            c11 = 1;
        } else {
            EpubPage epubPageM95812b2 = this.f88368c.m95438p(iM95436n).m95812b();
            EpubPage epubPageM95812b3 = this.f88368c.m95438p(iM95436n2).m95812b();
            c11 = 1;
            Log.i("EPUB_READER", String.format("recycle page : visible position : %d ~ %d [%d/%d ~ %d/%d]", Integer.valueOf(iM95436n), Integer.valueOf(iM95436n2), Integer.valueOf(epubPageM95812b2.m95182b().m95607a()), Integer.valueOf(epubPageM95812b2.m95184d()), Integer.valueOf(epubPageM95812b3.m95182b().m95607a()), Integer.valueOf(epubPageM95812b3.m95184d())));
        }
        for (int i11 = 0; i11 < this.f88368c.m95439q(); i11++) {
            if (i11 < iM95436n - 1) {
                EpubPage epubPageM95812b4 = this.f88368c.m95438p(i11).m95812b();
                if (epubPageM95812b4 != null) {
                    Bitmap bitmapM95181a2 = epubPageM95812b4.m95181a();
                    epubPageM95812b4.m95189i(null);
                    if (bitmapM95181a2 != null && !bitmapM95181a2.isRecycled()) {
                        bitmapM95181a2.recycle();
                        Integer numValueOf = Integer.valueOf(i11);
                        Integer numValueOf2 = Integer.valueOf(epubPageM95812b4.m95182b().m95607a());
                        Integer numValueOf3 = Integer.valueOf(epubPageM95812b4.m95184d());
                        Object[] objArr = new Object[3];
                        objArr[0] = numValueOf;
                        objArr[c11] = numValueOf2;
                        objArr[2] = numValueOf3;
                        Log.i("EPUB_READER", String.format("recycle page : recycle page : position = %d [%d/%d]", objArr));
                    }
                }
            } else if (i11 <= (iM95436n2 == 0 ? iM95436n2 + 2 : iM95436n2 + 1) && (epubPageM95812b = this.f88368c.m95438p(i11).m95812b()) != null) {
                Bitmap bitmapM95181a3 = epubPageM95812b.m95181a();
                if (bitmapM95181a3 != null && !bitmapM95181a3.isRecycled()) {
                    Integer numValueOf4 = Integer.valueOf(i11);
                    Integer numValueOf5 = Integer.valueOf(epubPageM95812b.m95182b().m95607a());
                    Integer numValueOf6 = Integer.valueOf(epubPageM95812b.m95184d());
                    Object[] objArr2 = new Object[3];
                    objArr2[0] = numValueOf4;
                    objArr2[c11] = numValueOf5;
                    objArr2[2] = numValueOf6;
                    Log.i("EPUB_READER", String.format("recycle page : not recycle page : position = %d [%d/%d]", objArr2));
                }
            }
        }
        Log.i("EPUB_READER", "recycle page time : " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* renamed from: c */
    public void m95781c(C23618b pageDataLoader) {
        this.f88368c = pageDataLoader;
    }

    public C23706b(DocumentPager pager, EpubPagerAdapter pagerAdapter) {
        this.f88367b = pager;
        this.f88366a = pagerAdapter;
    }
}
