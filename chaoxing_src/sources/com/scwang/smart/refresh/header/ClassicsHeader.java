package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import k20.InterpolatorC35245b;
import w10.C41105c;
import y10.C41511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements InterfaceC32700d {

    /* renamed from: H */
    public static final int f113982H = C30134R.id.srl_classics_update;

    /* renamed from: I */
    public static String f113983I = null;

    /* renamed from: J */
    public static String f113984J = null;

    /* renamed from: K */
    public static String f113985K = null;

    /* renamed from: L */
    public static String f113986L = null;

    /* renamed from: M */
    public static String f113987M = null;

    /* renamed from: N */
    public static String f113988N = null;

    /* renamed from: O */
    public static String f113989O = null;

    /* renamed from: P */
    public static String f113990P = null;

    /* renamed from: A */
    public String f113991A;

    /* renamed from: B */
    public String f113992B;

    /* renamed from: C */
    public String f113993C;

    /* renamed from: D */
    public String f113994D;

    /* renamed from: E */
    public String f113995E;

    /* renamed from: F */
    public String f113996F;

    /* renamed from: G */
    public String f113997G;

    /* renamed from: t */
    public String f113998t;

    /* renamed from: u */
    public Date f113999u;

    /* renamed from: v */
    public TextView f114000v;

    /* renamed from: w */
    public SharedPreferences f114001w;

    /* renamed from: x */
    public DateFormat f114002x;

    /* renamed from: y */
    public boolean f114003y;

    /* renamed from: z */
    public String f114004z;

    public ClassicsHeader(Context context) {
        this(context, null);
    }

    /* renamed from: J */
    public ClassicsHeader m121693J(CharSequence charSequence) {
        this.f113999u = null;
        this.f114000v.setText(charSequence);
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.ClassicsHeader$a */
    public static /* synthetic */ class C30087a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114005a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114005a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114005a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114005a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114005a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114005a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114005a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f114005a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public ClassicsHeader(Context context, AttributeSet attributeSet) {
        FragmentManager supportFragmentManager;
        super(context, attributeSet, 0);
        this.f113998t = "LAST_UPDATE_TIME";
        this.f114003y = true;
        View.inflate(context, C30134R.layout.srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(C30134R.id.srl_classics_arrow);
        this.f113888e = imageView;
        TextView textView = (TextView) findViewById(C30134R.id.srl_classics_update);
        this.f114000v = textView;
        ImageView imageView2 = (ImageView) findViewById(C30134R.id.srl_classics_progress);
        this.f113889f = imageView2;
        this.f113887d = (TextView) findViewById(C30134R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.ClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsHeader_srlTextTimeMarginTop, InterpolatorC35245b.m140257c(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsHeader_srlDrawableMarginRight, InterpolatorC35245b.m140257c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C30134R.styleable.ClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f113896m = typedArrayObtainStyledAttributes.getInt(C30134R.styleable.ClassicsHeader_srlFinishDuration, this.f113896m);
        this.f114003y = typedArrayObtainStyledAttributes.getBoolean(C30134R.styleable.ClassicsHeader_srlEnableLastTime, this.f114003y);
        this.f114531b = C32953b.f126977i[typedArrayObtainStyledAttributes.getInt(C30134R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.f114531b.f126978a)];
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlDrawableArrow)) {
            this.f113888e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.ClassicsHeader_srlDrawableArrow));
        } else if (this.f113888e.getDrawable() == null) {
            C41511a c41511a = new C41511a();
            this.f113891h = c41511a;
            c41511a.m166189a(-10066330);
            this.f113888e.setImageDrawable(this.f113891h);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlDrawableProgress)) {
            this.f113889f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.ClassicsHeader_srlDrawableProgress));
        } else if (this.f113889f.getDrawable() == null) {
            C41105c c41105c = new C41105c();
            this.f113892i = c41105c;
            c41105c.m166189a(-10066330);
            this.f113889f.setImageDrawable(this.f113892i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextSizeTitle)) {
            this.f113887d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsHeader_srlTextSizeTitle, InterpolatorC35245b.m140257c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextSizeTime)) {
            this.f114000v.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C30134R.styleable.ClassicsHeader_srlTextSizeTime, InterpolatorC35245b.m140257c(12.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlPrimaryColor)) {
            super.m121667z(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.ClassicsHeader_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlAccentColor)) {
            mo121653l(typedArrayObtainStyledAttributes.getColor(C30134R.styleable.ClassicsHeader_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextPulling)) {
            this.f114004z = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextPulling);
        } else {
            String str = f113983I;
            if (str != null) {
                this.f114004z = str;
            } else {
                this.f114004z = context.getString(C30134R.string.srl_header_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextLoading)) {
            this.f113992B = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextLoading);
        } else {
            String str2 = f113985K;
            if (str2 != null) {
                this.f113992B = str2;
            } else {
                this.f113992B = context.getString(C30134R.string.srl_header_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextRelease)) {
            this.f113993C = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextRelease);
        } else {
            String str3 = f113986L;
            if (str3 != null) {
                this.f113993C = str3;
            } else {
                this.f113993C = context.getString(C30134R.string.srl_header_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextFinish)) {
            this.f113994D = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextFinish);
        } else {
            String str4 = f113987M;
            if (str4 != null) {
                this.f113994D = str4;
            } else {
                this.f113994D = context.getString(C30134R.string.srl_header_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextFailed)) {
            this.f113995E = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextFailed);
        } else {
            String str5 = f113988N;
            if (str5 != null) {
                this.f113995E = str5;
            } else {
                this.f113995E = context.getString(C30134R.string.srl_header_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextSecondary)) {
            this.f113997G = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f113990P;
            if (str6 != null) {
                this.f113997G = str6;
            } else {
                this.f113997G = context.getString(C30134R.string.srl_header_secondary);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextRefreshing)) {
            this.f113991A = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f113984J;
            if (str7 != null) {
                this.f113991A = str7;
            } else {
                this.f113991A = context.getString(C30134R.string.srl_header_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.ClassicsHeader_srlTextUpdate)) {
            this.f113996F = typedArrayObtainStyledAttributes.getString(C30134R.styleable.ClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f113989O;
            if (str8 != null) {
                this.f113996F = str8;
            } else {
                this.f113996F = context.getString(C30134R.string.srl_header_update);
            }
        }
        this.f114002x = new SimpleDateFormat(this.f113996F, Locale.getDefault());
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f114003y ? 0 : 8);
        this.f113887d.setText(isInEditMode() ? this.f113991A : this.f114004z);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                m121694K(new Date());
                return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f113998t += context.getClass().getName();
        this.f114001w = context.getSharedPreferences("ClassicsHeader", 0);
        m121694K(new Date(this.f114001w.getLong(this.f113998t, System.currentTimeMillis())));
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public ClassicsHeader mo121653l(@ColorInt int i11) {
        this.f114000v.setTextColor((16777215 & i11) | (-872415232));
        return (ClassicsHeader) super.mo121653l(i11);
    }

    /* renamed from: I */
    public ClassicsHeader m121692I(boolean z11) {
        TextView textView = this.f114000v;
        this.f114003y = z11;
        textView.setVisibility(z11 ? 0 : 8);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: K */
    public ClassicsHeader m121694K(Date date) {
        this.f113999u = date;
        this.f114000v.setText(this.f114002x.format(date));
        if (this.f114001w != null && !isInEditMode()) {
            this.f114001w.edit().putLong(this.f113998t, date.getTime()).apply();
        }
        return this;
    }

    /* renamed from: L */
    public ClassicsHeader m121695L(float f11) {
        this.f114000v.setTextSize(f11);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: M */
    public ClassicsHeader m121696M(int i11, float f11) {
        this.f114000v.setTextSize(i11, f11);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: N */
    public ClassicsHeader m121697N(float f11) {
        TextView textView = this.f114000v;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = InterpolatorC35245b.m140257c(f11);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }

    /* renamed from: O */
    public ClassicsHeader m121698O(int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f114000v.getLayoutParams();
        marginLayoutParams.topMargin = i11;
        this.f114000v.setLayoutParams(marginLayoutParams);
        return this;
    }

    /* renamed from: P */
    public ClassicsHeader m121699P(DateFormat dateFormat) {
        this.f114002x = dateFormat;
        Date date = this.f113999u;
        if (date != null) {
            this.f114000v.setText(dateFormat.format(date));
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        ImageView imageView = this.f113888e;
        TextView textView = this.f114000v;
        switch (C30087a.f114005a[refreshState2.ordinal()]) {
            case 1:
                textView.setVisibility(this.f114003y ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.f113887d.setText(this.f113991A);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f113887d.setText(this.f113993C);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f113887d.setText(this.f113997G);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.f114003y ? 4 : 8);
                this.f113887d.setText(this.f113992B);
                return;
            default:
                return;
        }
        this.f113887d.setText(this.f114004z);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        if (z11) {
            this.f113887d.setText(this.f113994D);
            if (this.f113999u != null) {
                m121694K(new Date());
            }
        } else {
            this.f113887d.setText(this.f113995E);
        }
        return super.mo121651i(interfaceC32703g, z11);
    }
}
