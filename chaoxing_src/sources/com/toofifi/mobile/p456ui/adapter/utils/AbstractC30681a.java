package com.toofifi.mobile.p456ui.adapter.utils;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.ui.adapter.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC30681a<T> extends PopupWindow {

    /* renamed from: a */
    public View f117316a;

    /* renamed from: b */
    public Context f117317b;

    /* renamed from: c */
    public List<T> f117318c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.a$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 4) {
                AbstractC30681a.this.dismiss();
                return true;
            }
            return false;
        }
    }

    public AbstractC30681a(View view, int i11, int i12, boolean z11, List<T> list) {
        this(view, i11, i12, z11, list, new Object[0]);
    }

    /* renamed from: b */
    public abstract void mo5023b();

    /* renamed from: c */
    public abstract void mo5024c(Object... objArr);

    /* renamed from: d */
    public abstract void mo5025d();

    public AbstractC30681a(View view, int i11, int i12, boolean z11, List<T> list, Object... objArr) {
        super(view, i11, i12, z11);
        this.f117316a = view;
        this.f117317b = view.getContext();
        if (list != null) {
            this.f117318c = list;
        }
        if (objArr.length > 0) {
            mo5024c(objArr);
        }
        setBackgroundDrawable(new BitmapDrawable());
        setTouchable(true);
        setOutsideTouchable(true);
        setTouchInterceptor(new a());
        mo5025d();
        mo5023b();
    }

    /* renamed from: a */
    public View m124410a(int i11) {
        return this.f117316a.findViewById(i11);
    }
}
