package com.chaoxing.reader.epub;

import android.graphics.Bitmap;
import com.chaoxing.reader.epub.nativeapi.PageInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubPage {

    /* renamed from: h */
    public static final int f87752h = -1;

    /* renamed from: a */
    public PageType f87753a;

    /* renamed from: b */
    public C23682t0 f87754b;

    /* renamed from: c */
    public int f87755c;

    /* renamed from: d */
    public PageInfo f87756d;

    /* renamed from: e */
    public boolean f87757e;

    /* renamed from: f */
    public Bitmap f87758f;

    /* renamed from: g */
    public int f87759g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PageType {
        PAGE,
        FILE
    }

    /* renamed from: a */
    public Bitmap m95181a() {
        return this.f87758f;
    }

    /* renamed from: b */
    public C23682t0 m95182b() {
        return this.f87754b;
    }

    /* renamed from: c */
    public PageInfo m95183c() {
        return this.f87756d;
    }

    /* renamed from: d */
    public int m95184d() {
        return this.f87755c;
    }

    /* renamed from: e */
    public PageType m95185e() {
        return this.f87753a;
    }

    /* renamed from: f */
    public int m95186f() {
        return this.f87759g;
    }

    /* renamed from: g */
    public boolean m95187g() {
        return this.f87757e;
    }

    /* renamed from: h */
    public void m95188h(boolean addBookMark) {
        this.f87757e = addBookMark;
    }

    /* renamed from: i */
    public void m95189i(Bitmap bitmap) {
        this.f87758f = bitmap;
    }

    /* renamed from: j */
    public void m95190j(C23682t0 file) {
        this.f87754b = file;
    }

    /* renamed from: k */
    public void m95191k(PageInfo pageInfo) {
        this.f87756d = pageInfo;
    }

    /* renamed from: l */
    public void m95192l(int pageNumber) {
        this.f87755c = pageNumber;
    }

    /* renamed from: m */
    public void m95193m(PageType pageType) {
        this.f87753a = pageType;
    }

    /* renamed from: n */
    public void m95194n(int status) {
        this.f87759g = status;
    }
}
