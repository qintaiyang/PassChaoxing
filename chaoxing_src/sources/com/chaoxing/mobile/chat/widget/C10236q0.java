package com.chaoxing.mobile.chat.widget;

import android.view.View;
import android.widget.TextView;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.widget.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10236q0 {

    /* renamed from: a */
    public View f34656a;

    /* renamed from: b */
    public TextView f34657b;

    /* renamed from: c */
    public TextView f34658c;

    /* renamed from: d */
    public TextView f34659d;

    /* renamed from: a */
    public void m39065a(String text) {
        C6784m.m24777m(this.f34659d, text);
    }

    public C10236q0(View view) {
        this.f34656a = view;
        this.f34659d = (TextView) view.findViewById(C8207R.id.tv_hint);
        this.f34657b = (TextView) view.findViewById(C8207R.id.tvRiskWarItemClose);
        this.f34658c = (TextView) view.findViewById(C8207R.id.tv_antifraundtips);
    }
}
