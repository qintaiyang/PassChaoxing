package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MainTabFlagRoomView extends RelativeLayout {

    /* renamed from: a */
    public ImageView f60822a;

    /* renamed from: b */
    public ImageView f60823b;

    public MainTabFlagRoomView(Context context) {
        super(context);
        m66118c();
    }

    /* renamed from: a */
    public void m66116a(Context context, boolean reverse, int logId, int arrowId, View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i11 = iArr[0];
        int i12 = iArr[1];
        int width = view.getWidth();
        this.f60822a.setBackgroundResource(logId);
        this.f60823b.setBackgroundResource(arrowId);
        int[] iArrM66117b = m66117b(arrowId);
        int i13 = m66117b(logId)[0];
        int i14 = (width / 2) + i11;
        int iM23592a = i14 - (i13 / 2);
        int i15 = getResources().getDisplayMetrics().widthPixels;
        if (C6514d.m23592a(context, 20.0f) > iM23592a) {
            iM23592a = (int) C6514d.m23592a(context, 20.0f);
        }
        if (iM23592a + i13 > i15) {
            iM23592a = (int) ((i15 - i13) - C6514d.m23592a(context, 20.0f));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f60822a.getLayoutParams();
        marginLayoutParams.topMargin = (int) (((i12 - iArrM66117b[1]) - r12[1]) - C6514d.m23592a(context, 30.0f));
        marginLayoutParams.leftMargin = iM23592a;
        this.f60822a.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f60823b.getLayoutParams();
        if (reverse) {
            marginLayoutParams2.leftMargin = (int) (i11 + C6514d.m23592a(context, 5.0f));
        } else {
            marginLayoutParams2.leftMargin = (int) (i14 - C6514d.m23592a(context, 5.0f));
        }
        this.f60823b.setLayoutParams(marginLayoutParams2);
    }

    /* renamed from: b */
    public final int[] m66117b(int id2) {
        int[] iArr = new int[2];
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), id2);
        if (bitmapDecodeResource != null) {
            iArr[0] = bitmapDecodeResource.getWidth();
            iArr[1] = bitmapDecodeResource.getHeight();
            bitmapDecodeResource.recycle();
        }
        return iArr;
    }

    public MainTabFlagRoomView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m66118c();
    }

    /* renamed from: c */
    public void m66118c() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.activity_main_tab_flagroomview, this);
        this.f60822a = (ImageView) findViewById(C8207R.id.ivShowLog);
        this.f60823b = (ImageView) findViewById(C8207R.id.ivShowInstruct);
    }
}
