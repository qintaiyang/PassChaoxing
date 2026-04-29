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
import com.fanzhou.C25727R;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import k20.InterpolatorC35245b;
import w10.C41105c;
import y10.C41511a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class CxClassicsHeader extends ClassicsAbstract<CxClassicsHeader> implements InterfaceC32700d {

    /* renamed from: H */
    public static final int f114006H = C25727R.id.cx_srl_classics_update;

    /* renamed from: I */
    public static String f114007I = null;

    /* renamed from: J */
    public static String f114008J = null;

    /* renamed from: K */
    public static String f114009K = null;

    /* renamed from: L */
    public static String f114010L = null;

    /* renamed from: M */
    public static String f114011M = null;

    /* renamed from: N */
    public static String f114012N = null;

    /* renamed from: O */
    public static String f114013O = null;

    /* renamed from: P */
    public static String f114014P = null;

    /* renamed from: A */
    public String f114015A;

    /* renamed from: B */
    public String f114016B;

    /* renamed from: C */
    public String f114017C;

    /* renamed from: D */
    public String f114018D;

    /* renamed from: E */
    public String f114019E;

    /* renamed from: F */
    public String f114020F;

    /* renamed from: G */
    public String f114021G;

    /* renamed from: t */
    public String f114022t;

    /* renamed from: u */
    public Date f114023u;

    /* renamed from: v */
    public TextView f114024v;

    /* renamed from: w */
    public SharedPreferences f114025w;

    /* renamed from: x */
    public DateFormat f114026x;

    /* renamed from: y */
    public boolean f114027y;

    /* renamed from: z */
    public String f114028z;

    public CxClassicsHeader(Context context) {
        this(context, null);
    }

    /* renamed from: J */
    public CxClassicsHeader m121702J(CharSequence text) {
        this.f114023u = null;
        this.f114024v.setText(text);
        return this;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.CxClassicsHeader$a */
    public static /* synthetic */ class C30088a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f114029a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            f114029a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114029a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114029a[RefreshState.Refreshing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114029a[RefreshState.RefreshReleased.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114029a[RefreshState.ReleaseToRefresh.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114029a[RefreshState.ReleaseToTwoLevel.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f114029a[RefreshState.Loading.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public CxClassicsHeader(Context context, AttributeSet attrs) {
        FragmentManager supportFragmentManager;
        super(context, attrs, 0);
        this.f114022t = "LAST_UPDATE_TIME";
        this.f114027y = true;
        View.inflate(context, C25727R.layout.cx_srl_classics_header, this);
        ImageView imageView = (ImageView) findViewById(C25727R.id.cx_srl_classics_arrow);
        this.f113888e = imageView;
        TextView textView = (TextView) findViewById(C25727R.id.cx_srl_classics_update);
        this.f114024v = textView;
        ImageView imageView2 = (ImageView) findViewById(C25727R.id.cx_srl_classics_progress);
        this.f113889f = imageView2;
        this.f113887d = (TextView) findViewById(C25727R.id.srl_classics_title);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.CxClassicsHeader);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
        new LinearLayout.LayoutParams(-2, -2).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CxClassicsHeader_srlTextTimeMarginTop, InterpolatorC35245b.m140257c(0.0f));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CxClassicsHeader_srlDrawableMarginRight, InterpolatorC35245b.m140257c(20.0f));
        layoutParams2.rightMargin = dimensionPixelSize;
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableArrowSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableArrowSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableProgressSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableProgressSize, layoutParams2.height);
        layoutParams.width = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableSize, layoutParams.width);
        layoutParams.height = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableSize, layoutParams.height);
        layoutParams2.width = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableSize, layoutParams2.width);
        layoutParams2.height = typedArrayObtainStyledAttributes.getLayoutDimension(C25727R.styleable.CxClassicsHeader_srlDrawableSize, layoutParams2.height);
        this.f113896m = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CxClassicsHeader_srlFinishDuration, this.f113896m);
        this.f114027y = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.CxClassicsHeader_srlEnableLastTime, this.f114027y);
        this.f114531b = C32953b.f126977i[typedArrayObtainStyledAttributes.getInt(C25727R.styleable.CxClassicsHeader_srlClassicsSpinnerStyle, this.f114531b.f126978a)];
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlDrawableArrow)) {
            this.f113888e.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.CxClassicsHeader_srlDrawableArrow));
        } else if (this.f113888e.getDrawable() == null) {
            C41511a c41511a = new C41511a();
            this.f113891h = c41511a;
            c41511a.m166189a(-10066330);
            this.f113888e.setImageDrawable(this.f113891h);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlDrawableProgress)) {
            this.f113889f.setImageDrawable(typedArrayObtainStyledAttributes.getDrawable(C25727R.styleable.CxClassicsHeader_srlDrawableProgress));
        } else if (this.f113889f.getDrawable() == null) {
            C41105c c41105c = new C41105c();
            this.f113892i = c41105c;
            c41105c.m166189a(-10066330);
            this.f113889f.setImageDrawable(this.f113892i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextSizeTitle)) {
            this.f113887d.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CxClassicsHeader_srlTextSizeTitle, InterpolatorC35245b.m140257c(16.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextSizeTime)) {
            this.f114024v.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.CxClassicsHeader_srlTextSizeTime, InterpolatorC35245b.m140257c(12.0f)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlPrimaryColor)) {
            super.m121667z(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CxClassicsHeader_srlPrimaryColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlAccentColor)) {
            mo121653l(typedArrayObtainStyledAttributes.getColor(C25727R.styleable.CxClassicsHeader_srlAccentColor, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextPulling)) {
            this.f114028z = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextPulling);
        } else {
            String str = f114007I;
            if (str != null) {
                this.f114028z = str;
            } else {
                this.f114028z = context.getString(C25727R.string.srl_header_pulling);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextLoading)) {
            this.f114016B = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextLoading);
        } else {
            String str2 = f114009K;
            if (str2 != null) {
                this.f114016B = str2;
            } else {
                this.f114016B = context.getString(C25727R.string.srl_header_loading);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextRelease)) {
            this.f114017C = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextRelease);
        } else {
            String str3 = f114010L;
            if (str3 != null) {
                this.f114017C = str3;
            } else {
                this.f114017C = context.getString(C25727R.string.srl_header_release);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextFinish)) {
            this.f114018D = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextFinish);
        } else {
            String str4 = f114011M;
            if (str4 != null) {
                this.f114018D = str4;
            } else {
                this.f114018D = context.getString(C25727R.string.srl_header_finish);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextFailed)) {
            this.f114019E = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextFailed);
        } else {
            String str5 = f114012N;
            if (str5 != null) {
                this.f114019E = str5;
            } else {
                this.f114019E = context.getString(C25727R.string.srl_header_failed);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextSecondary)) {
            this.f114021G = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextSecondary);
        } else {
            String str6 = f114014P;
            if (str6 != null) {
                this.f114021G = str6;
            } else {
                this.f114021G = context.getString(C25727R.string.srl_header_secondary);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextRefreshing)) {
            this.f114015A = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextRefreshing);
        } else {
            String str7 = f114008J;
            if (str7 != null) {
                this.f114015A = str7;
            } else {
                this.f114015A = context.getString(C25727R.string.srl_header_refreshing);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C25727R.styleable.CxClassicsHeader_srlTextUpdate)) {
            this.f114020F = typedArrayObtainStyledAttributes.getString(C25727R.styleable.CxClassicsHeader_srlTextUpdate);
        } else {
            String str8 = f114013O;
            if (str8 != null) {
                this.f114020F = str8;
            } else {
                this.f114020F = context.getString(C25727R.string.srl_header_update);
            }
        }
        this.f114026x = new SimpleDateFormat(this.f114020F, Locale.getDefault());
        typedArrayObtainStyledAttributes.recycle();
        imageView2.animate().setInterpolator(null);
        textView.setVisibility(this.f114027y ? 0 : 8);
        this.f113887d.setText(isInEditMode() ? this.f114015A : this.f114028z);
        if (isInEditMode()) {
            imageView.setVisibility(8);
        } else {
            imageView2.setVisibility(8);
        }
        try {
            if ((context instanceof FragmentActivity) && (supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager()) != null && supportFragmentManager.getFragments().size() > 0) {
                m121703K(new Date());
                return;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f114022t += context.getClass().getName();
        this.f114025w = context.getSharedPreferences("ClassicsHeader", 0);
        m121703K(new Date(this.f114025w.getLong(this.f114022t, System.currentTimeMillis())));
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract
    /* renamed from: H, reason: merged with bridge method [inline-methods] */
    public CxClassicsHeader mo121653l(@ColorInt int accentColor) {
        this.f114024v.setTextColor((16777215 & accentColor) | (-872415232));
        return (CxClassicsHeader) super.mo121653l(accentColor);
    }

    /* renamed from: I */
    public CxClassicsHeader m121701I(boolean enable) {
        TextView textView = this.f114024v;
        this.f114027y = enable;
        textView.setVisibility(enable ? 0 : 8);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: K */
    public CxClassicsHeader m121703K(Date time) {
        this.f114023u = time;
        this.f114026x.setCalendar(Calendar.getInstance(TimeZone.getDefault(), Locale.getDefault()));
        this.f114024v.setText(this.f114026x.format(time));
        if (this.f114025w != null && !isInEditMode()) {
            this.f114025w.edit().putLong(this.f114022t, time.getTime()).apply();
        }
        return this;
    }

    /* renamed from: L */
    public CxClassicsHeader m121704L(float size) {
        this.f114024v.setTextSize(size);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: M */
    public CxClassicsHeader m121705M(int unit, float size) {
        this.f114024v.setTextSize(unit, size);
        InterfaceC32702f interfaceC32702f = this.f113890g;
        if (interfaceC32702f != null) {
            interfaceC32702f.mo121904e(this);
        }
        return this;
    }

    /* renamed from: N */
    public CxClassicsHeader m121706N(float dp2) {
        TextView textView = this.f114024v;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        marginLayoutParams.topMargin = InterpolatorC35245b.m140257c(dp2);
        textView.setLayoutParams(marginLayoutParams);
        return this;
    }

    /* renamed from: O */
    public CxClassicsHeader m121707O(int px2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f114024v.getLayoutParams();
        marginLayoutParams.topMargin = px2;
        this.f114024v.setLayoutParams(marginLayoutParams);
        return this;
    }

    /* renamed from: P */
    public CxClassicsHeader m121708P(DateFormat format) {
        this.f114026x = format;
        Date date = this.f114023u;
        if (date != null) {
            this.f114024v.setText(format.format(date));
        }
        return this;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g refreshLayout, @NonNull RefreshState oldState, @NonNull RefreshState newState) {
        ImageView imageView = this.f113888e;
        TextView textView = this.f114024v;
        switch (C30088a.f114029a[newState.ordinal()]) {
            case 1:
                textView.setVisibility(this.f114027y ? 0 : 8);
                break;
            case 2:
                break;
            case 3:
            case 4:
                this.f113887d.setText(this.f114015A);
                imageView.setVisibility(8);
                return;
            case 5:
                this.f113887d.setText(this.f114017C);
                imageView.animate().rotation(180.0f);
                return;
            case 6:
                this.f113887d.setText(this.f114021G);
                imageView.animate().rotation(0.0f);
                return;
            case 7:
                imageView.setVisibility(8);
                textView.setVisibility(this.f114027y ? 4 : 8);
                this.f113887d.setText(this.f114016B);
                return;
            default:
                return;
        }
        this.f113887d.setText(this.f114028z);
        imageView.setVisibility(0);
        imageView.animate().rotation(0.0f);
    }

    @Override // com.scwang.smart.refresh.classics.ClassicsAbstract, com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g layout, boolean success) {
        if (success) {
            this.f113887d.setText(this.f114018D);
            if (this.f114023u != null) {
                m121703K(new Date());
            }
        } else {
            this.f113887d.setText(this.f114019E);
        }
        return super.mo121651i(layout, success);
    }
}
