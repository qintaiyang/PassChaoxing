package com.yanzhenjie.recyclerview;

import android.view.View;
import android.widget.OverScroller;
import com.yanzhenjie.recyclerview.AbstractC32258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.yanzhenjie.recyclerview.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32260c extends AbstractC32258a {
    public C32260c(View view) {
        super(-1, view);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: d */
    public AbstractC32258a.a mo131461d(int i11, int i12) {
        AbstractC32258a.a aVar = this.f124470c;
        aVar.f124471a = i11;
        aVar.f124472b = i12;
        aVar.f124473c = false;
        if (i11 == 0) {
            aVar.f124473c = true;
        }
        if (i11 < 0) {
            aVar.f124471a = 0;
        }
        if (aVar.f124471a > m131463f().getWidth()) {
            this.f124470c.f124471a = m131463f().getWidth();
        }
        return this.f124470c;
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: a */
    public void mo131458a(OverScroller overScroller, int i11, int i12) {
        overScroller.startScroll(-Math.abs(i11), 0, Math.abs(i11), 0, i12);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: b */
    public void mo131459b(OverScroller overScroller, int i11, int i12) {
        overScroller.startScroll(Math.abs(i11), 0, m131463f().getWidth() - Math.abs(i11), 0, i12);
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: h */
    public boolean mo131465h(int i11, float f11) {
        if (f11 < i11 - m131463f().getWidth()) {
            return true;
        }
        return false;
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: j */
    public boolean mo131467j(int i11) {
        int iM131462e = (-m131463f().getWidth()) * m131462e();
        if (i11 >= iM131462e && iM131462e != 0) {
            return true;
        }
        return false;
    }

    @Override // com.yanzhenjie.recyclerview.AbstractC32258a
    /* renamed from: k */
    public boolean mo131468k(int i11) {
        if (i11 > (-m131463f().getWidth()) * m131462e()) {
            return true;
        }
        return false;
    }
}
