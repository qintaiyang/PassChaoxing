package com.networkbench.agent.impl.floatbtnmanager;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29362j {

    /* renamed from: b */
    private static final int f110939b = -591618;

    /* renamed from: a */
    private Context f110940a;

    /* renamed from: a */
    public RelativeLayout m118182a() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f110940a);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setPadding(0, 0, 0, 0);
        relativeLayout.setBackgroundColor(f110939b);
        relativeLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.networkbench.agent.impl.floatbtnmanager.j.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        return relativeLayout;
    }

    public C29362j(Context context) {
        this.f110940a = context;
    }
}
