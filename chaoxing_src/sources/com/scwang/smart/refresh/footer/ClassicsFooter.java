package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32699c;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;
import w10.C41105c;
import y10.C41511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements InterfaceC32699c {

    /* renamed from: B */
    public static String f113909B;

    /* renamed from: C */
    public static String f113910C;

    /* renamed from: D */
    public static String f113911D;

    /* renamed from: E */
    public static String f113912E;

    /* renamed from: F */
    public static String f113913F;

    /* renamed from: G */
    public static String f113914G;

    /* renamed from: H */
    public static String f113915H;

    /* renamed from: A */
    public boolean f113916A;

    /* renamed from: t */
    public String f113917t;

    /* renamed from: u */
    public String f113918u;

    /* renamed from: v */
    public String f113919v;

    /* renamed from: w */
    public String f113920w;

    /* renamed from: x */
    public String f113921x;

    /* renamed from: y */
    public String f113922y;

    /* renamed from: z */
    public String f113923z;

    public ClassicsFooter(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.footer.ClassicsFooter$a */
    public static /* synthetic */ class C30082a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f113924a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f113924a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113924a[RefreshState.PullUpToLoad.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113924a[RefreshState.Loading.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113924a[RefreshState.LoadReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113924a[RefreshState.ReleaseToLoad.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113924a[RefreshState.Refreshing.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ClassicsFooter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f113916A = false;
        View.inflate(context, C30134R.layout.srl_classics_footer, this);
        ImageView imageView = (ImageView) findViewById(C30134R.id.srl_classics_arrow);
        this.f113888e = imageView;
        ImageView imageView2 = (ImageView) findViewById(C30134R.id.srl_classics_progress);
        this.f113889f = imageView2;
        this.f113887d = (TextView) findViewById(C30134R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.ClassicsFooter);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsFooter_srlDrawableMarginRight, InterpolatorC35245b.m140257c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsFooter_srlDrawableSize, layoutParams2.height);
        this.f113896m = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.ClassicsFooter_srlFinishDuration, this.f113896m);
        this.f114531b = C32953b.f126977i[typedArrayObtainStyledAttributes.getInt(C30134R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.f114531b.f126978a)];
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlDrawableArrow)) {
            this.f113888e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.ClassicsFooter_srlDrawableArrow));
        } else if (this.f113888e.getDrawable() == null) {
            C41511a c41511a = new C41511a();
            this.f113891h = c41511a;
            c41511a.m166189a(-10066330);
            this.f113888e.setImageDrawable(this.f113891h);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlDrawableProgress)) {
            this.f113889f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.ClassicsFooter_srlDrawableProgress));
        } else if (this.f113889f.getDrawable() == null) {
            C41105c c41105c = new C41105c();
            this.f113892i = c41105c;
            c41105c.m166189a(-10066330);
            this.f113889f.setImageDrawable(this.f113892i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextSizeTitle)) {
            this.f113887d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsFooter_srlTextSizeTitle, InterpolatorC35245b.m140257c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlPrimaryColor)) {
            super.m121667z(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.ClassicsFooter_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlAccentColor)) {
            super.mo121653l(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.ClassicsFooter_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextPulling)) {
            this.f113917t = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextPulling);
        } else {
            String str = f113909B;
            if (str != null) {
                this.f113917t = str;
            } else {
                this.f113917t = context.getString(C30134R.string.srl_footer_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextRelease)) {
            this.f113918u = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextRelease);
        } else {
            String str2 = f113910C;
            if (str2 != null) {
                this.f113918u = str2;
            } else {
                this.f113918u = context.getString(C30134R.string.srl_footer_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextLoading)) {
            this.f113919v = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextLoading);
        } else {
            String str3 = f113911D;
            if (str3 != null) {
                this.f113919v = str3;
            } else {
                this.f113919v = context.getString(C30134R.string.srl_footer_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextRefreshing)) {
            this.f113920w = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextRefreshing);
        } else {
            String str4 = f113912E;
            if (str4 != null) {
                this.f113920w = str4;
            } else {
                this.f113920w = context.getString(C30134R.string.srl_footer_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextFinish)) {
            this.f113921x = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextFinish);
        } else {
            String str5 = f113913F;
            if (str5 != null) {
                this.f113921x = str5;
            } else {
                this.f113921x = context.getString(C30134R.string.srl_footer_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextFailed)) {
            this.f113922y = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextFailed);
        } else {
            String str6 = f113914G;
            if (str6 != null) {
                this.f113922y = str6;
            } else {
                this.f113922y = context.getString(C30134R.string.srl_footer_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsFooter_srlTextNothing)) {
            this.f113923z = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsFooter_srlTextNothing);
        } else {
            String str7 = f113915H;
            if (str7 != null) {
                this.f113923z = str7;
            } else {
                this.f113923z = context.getString(C30134R.string.srl_footer_nothing);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        this.f113887d.setText(isInEditMode() ? this.f113919v : this.f113917t);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32699c
    /* renamed from: a */
    public boolean mo121671a(boolean z11) {
        if (this.f113916A == z11) {
            return true;
        }
        this.f113916A = z11;
        ImageView imageView = this.f113888e;
        if (z11) {
            this.f113887d.setText(this.f113923z);
            imageView.setVisibility(8);
            return true;
        }
        this.f113887d.setText(this.f113917t);
        imageView.setVisibility(0);
        return true;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f113888e;
        if (this.f113916A) {
            return;
        }
        switch (C30082a.f113924a[refreshState2.ordinal()]) {
            case 1:
                imageView.setVisibility(0);
                break;
            case 2:
                break;
            case 3:
            case 4:
                imageView.setVisibility(8);
                this.f113887d.setText(this.f113919v);
                return;
            case 5:
                this.f113887d.setText(this.f113918u);
                imageView.animate().rotation(0.0f);
                return;
            case 6:
                this.f113887d.setText(this.f113920w);
                imageView.setVisibility(8);
                return;
            default:
                return;
        }
        this.f113887d.setText(this.f113917t);
        imageView.animate().rotation(180.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (this.f114531b == C32953b.f126974f) {
            super.setPrimaryColors(iArr);
        }
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        String str;
        super.mo121651i(interfaceC32703g, z11);
        if (!this.f113916A) {
            TextView textView = this.f113887d;
            if (z11) {
                str = this.f113921x;
            } else {
                str = this.f113922y;
            }
            textView.setText(str);
            return this.f113896m;
        }
        return 0;
    }
}
