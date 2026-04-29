package com.chaoxing.gallery.internal;

import com.chaoxing.gallery.album.bean.Album;
import java.util.ArrayList;
import java.util.List;
import p1045wb.InterfaceC41182j;
import p602gc.InterfaceC33332b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.gallery.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7483b {

    /* renamed from: a */
    public List<Album> f23793a;

    /* renamed from: b */
    public int f23794b;

    /* renamed from: c */
    public boolean f23795c;

    /* renamed from: d */
    public List<Album> f23796d;

    /* renamed from: e */
    public InterfaceC33332b f23797e;

    /* renamed from: f */
    public InterfaceC41182j f23798f;

    /* renamed from: a */
    public static C7483b m27844a(List<Album> list) {
        C7483b c7483b = new C7483b();
        if (list != null) {
            c7483b.f23793a = new ArrayList(list);
        }
        return c7483b;
    }

    /* renamed from: b */
    public List<Album> m27845b() {
        return this.f23793a;
    }

    /* renamed from: c */
    public int m27846c() {
        return this.f23794b;
    }

    /* renamed from: d */
    public List<Album> m27847d() {
        return this.f23796d;
    }

    /* renamed from: e */
    public boolean m27848e() {
        return this.f23795c;
    }

    /* renamed from: f */
    public void m27849f(boolean z11) {
        this.f23795c = z11;
    }

    /* renamed from: g */
    public void m27850g(int i11) {
        this.f23794b = i11;
    }

    /* renamed from: h */
    public void m27851h(List<Album> list) {
        this.f23796d = list;
    }
}
