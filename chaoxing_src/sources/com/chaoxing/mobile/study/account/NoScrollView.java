package com.chaoxing.mobile.study.account;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoScrollView extends ScrollView {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NoScrollView$a */
    public class ViewOnTouchListenerC22071a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            return true;
        }

        public ViewOnTouchListenerC22071a() {
        }
    }

    public NoScrollView(Context context) {
        super(context);
        m87976a();
    }

    /* renamed from: a */
    public final void m87976a() {
        setOnTouchListener(new ViewOnTouchListenerC22071a());
    }

    public NoScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        m87976a();
    }

    public NoScrollView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m87976a();
    }
}
