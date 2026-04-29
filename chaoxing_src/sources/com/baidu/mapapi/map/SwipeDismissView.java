package com.baidu.mapapi.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.baidu.mapapi.map.SwipeDismissTouchListener;
import com.baidu.mapapi.map.WearMapView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class SwipeDismissView extends RelativeLayout {

    /* renamed from: a */
    WearMapView.OnDismissCallback f13113a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.SwipeDismissView$a */
    public class C4867a implements SwipeDismissTouchListener.DismissCallbacks {
        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public boolean canDismiss(Object obj) {
            return true;
        }

        public C4867a() {
        }

        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public void onDismiss(View view, Object obj) {
            WearMapView.OnDismissCallback onDismissCallback = SwipeDismissView.this.f13113a;
            if (onDismissCallback == null) {
                return;
            }
            onDismissCallback.onDismiss();
        }

        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public void onNotify() {
            WearMapView.OnDismissCallback onDismissCallback = SwipeDismissView.this.f13113a;
            if (onDismissCallback == null) {
                return;
            }
            onDismissCallback.onNotify();
        }
    }

    public SwipeDismissView(Context context, View view) {
        super(context);
        this.f13113a = null;
        m14483a(context, view);
    }

    /* renamed from: a */
    public void m14483a(Context context, View view) {
        setOnTouchListener(new SwipeDismissTouchListener(view, new Object(), new C4867a()));
    }

    public void setCallback(WearMapView.OnDismissCallback onDismissCallback) {
        this.f13113a = onDismissCallback;
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, View view) {
        super(context, attributeSet);
        this.f13113a = null;
        m14483a(context, view);
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, int i11, View view) {
        super(context, attributeSet, i11);
        this.f13113a = null;
        m14483a(context, view);
    }
}
