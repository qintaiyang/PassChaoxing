package com.networkbench.agent.impl.floatbtnmanager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.Shape;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import anet.channel.util.ErrorConstant;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class FloatingViewItem extends FrameLayout {

    /* renamed from: b */
    private static final float f110812b = 46.0f;

    /* renamed from: n */
    protected static int f110813n;

    /* renamed from: o */
    protected static int f110814o;

    /* renamed from: a */
    private final InterfaceC29242e f110815a;

    /* renamed from: e */
    protected Activity f110816e;

    /* renamed from: f */
    protected C29359g f110817f;

    /* renamed from: g */
    protected WindowManager.LayoutParams f110818g;

    /* renamed from: h */
    protected Button f110819h;

    /* renamed from: i */
    protected C29363k f110820i;

    /* renamed from: j */
    protected boolean f110821j;

    /* renamed from: k */
    protected String f110822k;

    /* renamed from: l */
    protected boolean f110823l;

    /* renamed from: m */
    protected String f110824m;

    /* renamed from: a */
    public abstract void mo118074a();

    /* renamed from: a */
    public abstract void mo118075a(MotionEvent motionEvent, int i11, int i12);

    /* renamed from: a */
    public boolean mo118080a(FloatingViewItem floatingViewItem) {
        return false;
    }

    /* renamed from: b */
    public void mo118081b() {
        for (FloatingViewItem floatingViewItem : this.f110820i.m118183b()) {
            if (!mo118080a(floatingViewItem)) {
                floatingViewItem.setVisible(0);
            }
        }
    }

    /* renamed from: k */
    public boolean mo118092k() {
        return true;
    }

    /* renamed from: a */
    public LayerDrawable m118086a(int i11, Shape shape) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{m118085b(i11, shape)});
        layerDrawable.setLayerInset(0, 0, 0, 0, 0);
        return layerDrawable;
    }

    /* renamed from: f */
    public void m118087f() {
        if (this.f110823l) {
            this.f110823l = false;
        } else {
            this.f110823l = true;
        }
    }

    /* renamed from: g */
    public void m118088g() {
        for (FloatingViewItem floatingViewItem : this.f110820i.m118183b()) {
            if (!mo118080a(floatingViewItem)) {
                floatingViewItem.setVisible(4);
            }
        }
    }

    public float getBtnRadius() {
        return f110812b;
    }

    public DisplayMetrics getDisplayMetrics() {
        return this.f110816e.getResources().getDisplayMetrics();
    }

    public int getPosBeginX() {
        return f110813n;
    }

    public int getPosBeginY() {
        return f110814o;
    }

    public String getViewImageBmpPath() {
        return this.f110822k;
    }

    /* renamed from: i */
    public void m118090i() {
        this.f110817f.m118174a(this.f110819h);
    }

    /* renamed from: j */
    public WindowManager.LayoutParams m118091j() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 51;
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.format = 1;
        layoutParams.flags = 327976;
        float f11 = getDisplayMetrics().density;
        layoutParams.width = (int) (getBtnRadius() * f11);
        layoutParams.height = (int) (getBtnRadius() * f11);
        return layoutParams;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f110819h.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f110819h.setOnTouchListener(onTouchListener);
    }

    @TargetApi(16)
    public void setViewImage() {
        if (TextUtils.isEmpty(this.f110822k)) {
            return;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.f110822k);
            if (bitmapDecodeFile != null) {
                this.f110819h.setText("");
                this.f110819h.setBackground(new BitmapDrawable(this.f110816e.getResources(), bitmapDecodeFile));
            } else {
                this.f110819h.setText(this.f110824m);
            }
            this.f110819h.invalidate();
        } catch (Throwable th2) {
            this.f110815a.mo117455a("set view image error", th2);
        }
    }

    public void setViewXY(int i11, int i12) {
        WindowManager.LayoutParams layoutParams = this.f110818g;
        layoutParams.x = i11;
        layoutParams.y = i12;
    }

    public void setVisible(int i11) {
        this.f110819h.setVisibility(i11);
    }

    public void setmContext(Activity activity) {
        this.f110816e = activity;
    }

    @TargetApi(16)
    public FloatingViewItem(Activity activity, C29363k c29363k) {
        super(activity);
        this.f110815a = C29243f.m117462a();
        this.f110816e = activity;
        f110813n = getDisplayMetrics().widthPixels + ErrorConstant.ERROR_NO_NETWORK;
        f110814o = getDisplayMetrics().heightPixels + ErrorConstant.ERROR_TNET_EXCEPTION;
        Button button = new Button(activity);
        this.f110819h = button;
        button.setBackground(m118086a(-11440145, new OvalShape()));
        this.f110817f = C29359g.m118173a(this.f110816e);
        this.f110818g = m118091j();
        this.f110823l = false;
        this.f110820i = c29363k;
        this.f110821j = false;
        this.f110824m = "";
    }

    /* renamed from: h */
    public void m118089h() {
        setViewImage();
        setViewXY(getPosBeginX(), getPosBeginY());
        this.f110817f.m118175a(this.f110819h, this.f110818g);
        if (!this.f110821j) {
            setVisible(4);
        }
        this.f110821j = true;
    }

    /* renamed from: l */
    public void m118093l() {
        setViewXY(getPosBeginX(), getPosBeginY());
        this.f110817f.m118176b(this.f110819h, this.f110818g);
    }

    /* renamed from: b */
    private ShapeDrawable m118085b(int i11, Shape shape) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(shape);
        shapeDrawable.getPaint().setColor(i11);
        return shapeDrawable;
    }

    /* renamed from: c */
    public void mo118082c() {
    }
}
