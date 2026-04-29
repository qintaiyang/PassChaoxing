package com.chaoxing.reader.pdz.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.chaoxing.reader.pdz.InterfaceC23799a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookPageLayout extends RelativeLayout {

    /* renamed from: a */
    public long f89380a;

    /* renamed from: b */
    public int f89381b;

    /* renamed from: c */
    public InterfaceC23799a f89382c;

    public BookPageLayout(Context context) {
        this(context, null);
    }

    public BookPageLayout(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public void setPdgBookListListener(InterfaceC23799a pdgBookListener) {
        this.f89382c = pdgBookListener;
    }

    public void setPosition(int position) {
        this.f89381b = position;
    }

    public BookPageLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        if (ev2.getAction() == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = jCurrentTimeMillis - this.f89380a;
            this.f89380a = jCurrentTimeMillis;
            if (j11 > 0 && j11 <= 500) {
                InterfaceC23799a interfaceC23799a = this.f89382c;
                if (interfaceC23799a != null) {
                    interfaceC23799a.mo96450e(ev2, this.f89381b);
                    return true;
                }
                return true;
            }
        }
        return super.dispatchTouchEvent(ev2);
    }
}
