package com.fanzhou.scholarship.p293ui;

import com.fanzhou.scholarship.widget.InterfaceC26051h;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26017h implements InterfaceC26051h {

    /* renamed from: d */
    public static final int f99781d = -1;

    /* renamed from: a */
    public ArrayList<Integer> f99782a;

    /* renamed from: b */
    public int f99783b;

    /* renamed from: c */
    public int f99784c;

    public C26017h(ArrayList<Integer> items, int length) {
        this.f99782a = items;
        this.f99783b = length;
        this.f99784c = 0;
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    /* renamed from: a */
    public int mo106226a() {
        return this.f99782a.size();
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    /* renamed from: b */
    public int mo106227b() {
        return this.f99783b;
    }

    /* renamed from: c */
    public ArrayList<Integer> m106239c() {
        return this.f99782a;
    }

    /* renamed from: d */
    public void m106240d(int offset) {
        this.f99784c = offset;
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    public String getItem(int index) {
        if (index < 0 || index >= this.f99782a.size()) {
            return null;
        }
        return Integer.valueOf(this.f99782a.get((r0.size() - index) - 1).intValue() + this.f99784c).toString();
    }

    public C26017h(ArrayList<Integer> items) {
        this(items, -1);
    }
}
