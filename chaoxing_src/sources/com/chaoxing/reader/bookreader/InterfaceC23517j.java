package com.chaoxing.reader.bookreader;

import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.reader.document.PageInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC23517j {
    /* renamed from: a */
    void m94801a(PageInfo pageInfo);

    /* renamed from: b */
    C23512e m94802b();

    /* renamed from: c */
    void m94803c(String message);

    /* renamed from: d */
    boolean m94804d(boolean showTip);

    /* renamed from: e */
    void m94805e();

    /* renamed from: f */
    boolean m94806f(MotionEvent e11);

    /* renamed from: g */
    void m94807g(int visibility, int type);

    /* renamed from: h */
    void m94808h(C23508a bpi);

    /* renamed from: i */
    void m94809i(PageInfo pageInfo);

    /* renamed from: j */
    void m94810j(EnumReaderButton readerButton, View view, int value);

    /* renamed from: k */
    void m94811k();

    boolean onLongPress(MotionEvent e11);

    boolean onSingleTapUp(MotionEvent e11);
}
