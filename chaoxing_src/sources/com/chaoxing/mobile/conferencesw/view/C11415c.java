package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.conferencesw.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11415c extends PopupWindow {

    /* renamed from: a */
    public View f38900a;

    /* renamed from: b */
    public Context f38901b;

    /* renamed from: c */
    public TextView f38902c;

    /* renamed from: d */
    public TextView f38903d;

    /* renamed from: e */
    public ImageView f38904e;

    /* renamed from: f */
    public ImageView f38905f;

    /* renamed from: f */
    public final void m43842f() {
        setWidth(-2);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(null);
        setOutsideTouchable(true);
    }

    /* renamed from: g */
    public void m43843g(View v11) {
        int[] iArr = new int[2];
        v11.getLocationOnScreen(iArr);
        this.f38900a.measure(0, 0);
        int measuredWidth = this.f38900a.getMeasuredWidth();
        showAsDropDown(v11, (-iArr[0]) + ((C6515e.m23597b(C6515e.m23600e(this.f38901b)).getWidth() - measuredWidth) / 2), (int) C6514d.m23592a(this.f38901b, 35.0f));
    }

    /* renamed from: a */
    public final void m43837a() {
        View viewInflate = View.inflate(this.f38901b, C8207R.layout.popup_lesson_title_share, null);
        this.f38900a = viewInflate;
        setContentView(viewInflate);
        this.f38902c = (TextView) this.f38900a.findViewById(C8207R.id.tv_lesson_code);
        this.f38903d = (TextView) this.f38900a.findViewById(C8207R.id.tv_live_code);
        this.f38904e = (ImageView) this.f38900a.findViewById(C8207R.id.iv_copy_lesson);
        this.f38905f = (ImageView) this.f38900a.findViewById(C8207R.id.iv_copy_live);
    }

    /* renamed from: b */
    public void m43838b(String qrCode, View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f38902c, onClickListener);
        C6784m.m24777m(this.f38902c, qrCode);
    }

    /* renamed from: c */
    public void m43839c(View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f38904e, onClickListener);
    }

    /* renamed from: d */
    public void m43840d(String qrCode, View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f38903d, onClickListener);
        C6784m.m24777m(this.f38903d, qrCode);
    }

    /* renamed from: e */
    public void m43841e(View.OnClickListener onClickListener) {
        C6784m.m24774j(this.f38905f, onClickListener);
    }

    public C11415c(Context context) {
        super(context);
        this.f38901b = context;
        m43837a();
        m43842f();
    }
}
