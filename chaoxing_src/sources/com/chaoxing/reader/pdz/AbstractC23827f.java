package com.chaoxing.reader.pdz;

import android.graphics.Rect;
import android.view.MotionEvent;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC23827f implements InterfaceC23799a {

    /* renamed from: a */
    public static final int f89263a = 0;

    /* renamed from: b */
    public static final int f89264b = 1;

    /* renamed from: c */
    public static final int f89265c = 2;

    /* renamed from: l */
    public abstract void mo96423l(int position, int clickType);

    @Override // com.chaoxing.reader.pdz.InterfaceC23799a
    /* renamed from: d */
    public Rect mo96449d() {
        return new Rect((C39601i.m160753b().m160763j() / 5) * 4, 0, C39601i.m160753b().m160763j(), C39601i.m160753b().m160762h());
    }

    @Override // com.chaoxing.reader.pdz.InterfaceC23799a
    /* renamed from: k */
    public Rect mo96451k() {
        return new Rect(0, 0, C39601i.m160753b().m160763j() / 5, C39601i.m160753b().m160762h());
    }

    @Override // com.chaoxing.reader.pdz.InterfaceC23799a
    /* renamed from: e */
    public void mo96450e(MotionEvent e11, int position) {
        if (mo96451k().contains((int) e11.getX(), (int) e11.getY())) {
            mo96423l(position, 1);
        } else if (mo96449d().contains((int) e11.getX(), (int) e11.getY())) {
            mo96423l(position, 2);
        } else {
            mo96423l(position, 0);
        }
    }
}
