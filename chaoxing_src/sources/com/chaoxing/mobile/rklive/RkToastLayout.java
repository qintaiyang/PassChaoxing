package com.chaoxing.mobile.rklive;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RkToastLayout extends RelativeLayout {

    /* renamed from: e */
    public static final Map<String, Integer> f80115e;

    /* renamed from: a */
    public TextView f80116a;

    /* renamed from: b */
    public TextView f80117b;

    /* renamed from: c */
    public TextView f80118c;

    /* renamed from: d */
    public InterfaceC21691a f80119d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkToastLayout$a */
    public interface InterfaceC21691a {
        /* renamed from: K3 */
        void mo85440K3();

        /* renamed from: S2 */
        void mo85445S2(int operationAction);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.rklive.RkToastLayout$b */
    public static final class C21692b {

        /* renamed from: a */
        public static final int f80120a = 1;

        /* renamed from: b */
        public static final int f80121b = 2;

        /* renamed from: c */
        public static final int f80122c = 3;
    }

    public RkToastLayout(Context context) {
        super(context);
        m85970a();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        return true;
    }

    static {
        HashMap map = new HashMap(3);
        f80115e = map;
        map.put("继续观看", 2);
        map.put("重新加载", 1);
        map.put("关闭", 3);
    }

    /* renamed from: b */
    public RkToastLayout m85971b(int resId) {
        this.f80117b.setText(resId);
        return this;
    }

    /* renamed from: c */
    public RkToastLayout m85972c(CharSequence content) {
        this.f80117b.setText(content);
        return this;
    }

    /* renamed from: d */
    public RkToastLayout m85973d(int resId) {
        this.f80118c.setText(resId);
        return this;
    }

    /* renamed from: e */
    public RkToastLayout m85974e(CharSequence name) {
        this.f80118c.setText(name);
        return this;
    }

    public void setOnRkToastListener(InterfaceC21691a onRkToastListener) {
        this.f80119d = onRkToastListener;
    }

    public RkToastLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        m85970a();
    }

    /* renamed from: a */
    public final void m85970a() {
        setBackgroundColor(getContext().getResources().getColor(C8207R.color.color_cc_bg_toolbar));
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_rk_toast_layout, this);
        this.f80116a = (TextView) findViewById(C8207R.id.back);
        this.f80117b = (TextView) findViewById(C8207R.id.content);
        this.f80118c = (TextView) findViewById(C8207R.id.operate);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        InterfaceC21691a interfaceC21691a;
        if (event.getAction() == 1) {
            float x11 = event.getX();
            float y11 = event.getY();
            if (x11 >= this.f80116a.getLeft() && x11 <= this.f80116a.getRight() && y11 >= this.f80116a.getTop() && y11 <= this.f80116a.getBottom() && (interfaceC21691a = this.f80119d) != null) {
                interfaceC21691a.mo85440K3();
            }
            if (x11 >= this.f80118c.getLeft() && x11 <= this.f80118c.getRight() && y11 >= this.f80118c.getTop() && y11 <= this.f80118c.getBottom() && this.f80119d != null) {
                String string = this.f80118c.getText().toString();
                Map<String, Integer> map = f80115e;
                if (map.containsKey(string)) {
                    this.f80119d.mo85445S2(map.get(string).intValue());
                }
            }
        }
        return true;
    }

    public RkToastLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m85970a();
    }
}
