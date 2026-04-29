package com.fanzhou.scholarship.p293ui;

import com.fanzhou.scholarship.document.JourCatalogInfo;
import com.fanzhou.scholarship.widget.InterfaceC26051h;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.scholarship.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26010a implements InterfaceC26051h {

    /* renamed from: c */
    public static final int f99751c = -1;

    /* renamed from: a */
    public ArrayList<JourCatalogInfo> f99752a;

    /* renamed from: b */
    public int f99753b;

    public C26010a(ArrayList<JourCatalogInfo> items, int length) {
        this.f99752a = items;
        this.f99753b = length;
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    /* renamed from: a */
    public int mo106226a() {
        return this.f99752a.size();
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    /* renamed from: b */
    public int mo106227b() {
        return this.f99753b;
    }

    @Override // com.fanzhou.scholarship.widget.InterfaceC26051h
    public String getItem(int index) {
        if (index < 0 || index >= this.f99752a.size()) {
            return null;
        }
        return this.f99752a.get(index).getName().toString();
    }

    public C26010a(ArrayList<JourCatalogInfo> items) {
        this(items, -1);
    }
}
