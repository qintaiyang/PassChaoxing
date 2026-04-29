package com.chaoxing.imageeditlibrary.watermark.p214ui.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkColor;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import com.chaoxing.imageeditlibrary.watermark.p214ui.sticker.StickerConfig;
import com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkColorView;
import com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkFontView;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1081xc.C41363a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class WatermarkPanel extends FrameLayout implements CompoundButton.OnCheckedChangeListener, View.OnClickListener, WatermarkColorView.InterfaceC7599a, WatermarkFontView.InterfaceC7603c {

    /* renamed from: a */
    public View f24526a;

    /* renamed from: b */
    public WatermarkColorView f24527b;

    /* renamed from: c */
    public View f24528c;

    /* renamed from: d */
    public View f24529d;

    /* renamed from: e */
    public View f24530e;

    /* renamed from: f */
    public ImageView f24531f;

    /* renamed from: g */
    public ImageView f24532g;

    /* renamed from: h */
    public TextView f24533h;

    /* renamed from: i */
    public TextView f24534i;

    /* renamed from: j */
    public SeekBar f24535j;

    /* renamed from: k */
    public SwitchButton f24536k;

    /* renamed from: l */
    public View f24537l;

    /* renamed from: m */
    public ImageView f24538m;

    /* renamed from: n */
    public View f24539n;

    /* renamed from: o */
    public ImageView f24540o;

    /* renamed from: p */
    public View f24541p;

    /* renamed from: q */
    public View f24542q;

    /* renamed from: r */
    public WatermarkFontView f24543r;

    /* renamed from: s */
    public InterfaceC7605b f24544s;

    /* renamed from: t */
    public C41363a f24545t;

    /* renamed from: u */
    public StickerConfig.FormatMode f24546u;

    /* renamed from: v */
    public boolean f24547v;

    /* renamed from: w */
    public int f24548w;

    /* renamed from: x */
    public final SeekBar.OnSeekBarChangeListener f24549x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkPanel$a */
    public class C7604a implements SeekBar.OnSeekBarChangeListener {
        public C7604a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            WatermarkPanel.this.m28610o(i11);
            if (WatermarkPanel.this.f24544s != null) {
                WatermarkPanel.this.f24544s.mo28462t0(i11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            WatermarkPanel.this.m28610o(seekBar.getProgress());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            WatermarkPanel.this.m28603h();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.watermark.ui.view.WatermarkPanel$b */
    public interface InterfaceC7605b {
        /* renamed from: A0 */
        void mo28446A0(boolean z11);

        /* renamed from: g3 */
        void mo28456g3(WatermarkFont watermarkFont);

        /* renamed from: h0 */
        void mo28457h0();

        /* renamed from: m2 */
        void mo28458m2();

        /* renamed from: t0 */
        void mo28462t0(int i11);

        /* renamed from: u3 */
        void mo28464u3(StickerConfig.FormatMode formatMode);

        /* renamed from: z0 */
        void mo28470z0(WatermarkColor watermarkColor);
    }

    public WatermarkPanel(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public final void m28601f(int i11) {
        boolean z11 = i11 == 1;
        this.f24533h.setSelected(!z11);
        this.f24533h.setTextColor(Color.parseColor(!z11 ? "#333333" : "#666666"));
        this.f24542q.setVisibility(!z11 ? 0 : 4);
        this.f24534i.setSelected(z11);
        this.f24534i.setTextColor(Color.parseColor(z11 ? "#333333" : "#666666"));
        this.f24543r.setVisibility(z11 ? 0 : 4);
    }

    public WatermarkPanel(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkFontView.InterfaceC7603c
    /* renamed from: a */
    public void mo28597a(WatermarkFont watermarkFont) {
        InterfaceC7605b interfaceC7605b = this.f24544s;
        if (interfaceC7605b != null) {
            interfaceC7605b.mo28456g3(watermarkFont);
        }
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.p214ui.view.WatermarkColorView.InterfaceC7599a
    /* renamed from: b */
    public void mo28579b(WatermarkColor watermarkColor) {
        InterfaceC7605b interfaceC7605b = this.f24544s;
        if (interfaceC7605b != null) {
            interfaceC7605b.mo28470z0(watermarkColor);
        }
    }

    /* renamed from: g */
    public final GradientDrawable m28602g() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F5F5F5"));
        float fM23592a = (int) C6514d.m23592a(getContext(), 6.0f);
        gradientDrawable.setCornerRadii(new float[]{fM23592a, fM23592a, fM23592a, fM23592a, 0.0f, 0.0f, 0.0f, 0.0f});
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    public View getAlphaView() {
        return this.f24528c;
    }

    public View getColorView() {
        return this.f24527b;
    }

    public View getFormatView() {
        return this.f24530e;
    }

    public View getTiledView() {
        return this.f24529d;
    }

    /* renamed from: h */
    public final void m28603h() {
        C41363a c41363a = this.f24545t;
        if (c41363a != null) {
            c41363a.dismiss();
        }
    }

    /* renamed from: i */
    public final void m28604i() {
        this.f24531f.setOnClickListener(this);
        this.f24532g.setOnClickListener(this);
        this.f24533h.setOnClickListener(this);
        this.f24534i.setOnClickListener(this);
        this.f24535j.setOnSeekBarChangeListener(this.f24549x);
        this.f24536k.setOnCheckedChangeListener(this);
        this.f24537l.setOnClickListener(this);
        this.f24539n.setOnClickListener(this);
        this.f24527b.setOnItemClickListener(this);
        this.f24543r.setOnItemClickListener(this);
    }

    /* renamed from: k */
    public void m28606k(WatermarkFont watermarkFont) {
        this.f24543r.m28589b(watermarkFont);
    }

    /* renamed from: l */
    public void m28607l(boolean z11) {
        if (z11) {
            this.f24539n.setVisibility(0);
            return;
        }
        this.f24539n.setVisibility(8);
        this.f24546u = StickerConfig.FormatMode.horizontal;
        m28609n();
    }

    /* renamed from: m */
    public void m28608m(boolean z11, StickerConfig stickerConfig) {
        this.f24547v = z11;
        this.f24546u = stickerConfig.m28502e();
        this.f24541p.setVisibility(z11 ? 8 : 0);
        this.f24527b.setVisibility(z11 ? 8 : 0);
        this.f24528c.setVisibility(0);
        this.f24529d.setVisibility(stickerConfig.m28513p() ? 0 : 8);
        this.f24530e.setVisibility(stickerConfig.m28512o() ? 0 : 8);
        this.f24527b.setSelectedColor(stickerConfig.m28500c());
        m28601f(0);
        m28609n();
        this.f24539n.setVisibility(stickerConfig.m28508k() == StickerConfig.Position.Center ? 0 : 8);
    }

    /* renamed from: n */
    public void m28609n() {
        StickerConfig.FormatMode formatMode = this.f24546u;
        if (formatMode == StickerConfig.FormatMode.horizontal) {
            this.f24538m.setSelected(true);
            this.f24540o.setSelected(false);
        } else if (formatMode == StickerConfig.FormatMode.oblique) {
            this.f24538m.setSelected(false);
            this.f24540o.setSelected(true);
        }
    }

    /* renamed from: o */
    public final void m28610o(int i11) {
        try {
            if (this.f24545t == null) {
                this.f24545t = new C41363a(getContext());
                this.f24548w = getResources().getDrawable(C7489R.drawable.image_edit_icon_watermark_seekbar_thumb).getIntrinsicWidth();
            }
            int[] iArr = new int[2];
            this.f24535j.getLocationInWindow(iArr);
            float f11 = iArr[0];
            int measuredWidth = this.f24535j.getMeasuredWidth();
            int i12 = this.f24548w;
            int i13 = (int) (f11 + ((((measuredWidth - i12) * i11) * 1.0f) / 100.0f) + (i12 / 2));
            int measuredHeight = (int) ((iArr[1] - this.f24535j.getMeasuredHeight()) + C6514d.m23592a(getContext(), 5.0f));
            if (this.f24545t.isShowing()) {
                this.f24545t.m167464d(i11, i13, measuredHeight);
            } else {
                this.f24545t.m167463c(this, i11, i13, measuredHeight);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        InterfaceC7605b interfaceC7605b = this.f24544s;
        if (interfaceC7605b != null) {
            interfaceC7605b.mo28446A0(z11);
        }
    }

    public void setFontData(List<WatermarkFont> list) {
        this.f24543r.setFonts(list);
    }

    public void setPanelCallback(InterfaceC7605b interfaceC7605b) {
        this.f24544s = interfaceC7605b;
    }

    public WatermarkPanel(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24546u = StickerConfig.FormatMode.horizontal;
        this.f24547v = true;
        this.f24549x = new C7604a();
        m28605j();
        m28604i();
    }

    /* renamed from: j */
    public final void m28605j() {
        View.inflate(getContext(), C7489R.layout.image_edit_watermark_view_panel, this);
        findViewById(C7489R.id.toolbar_panel).setBackground(m28602g());
        this.f24526a = findViewById(C7489R.id.toolbar_panel);
        this.f24531f = (ImageView) findViewById(C7489R.id.iv_close);
        this.f24532g = (ImageView) findViewById(C7489R.id.iv_ok);
        this.f24541p = findViewById(C7489R.id.view_title);
        this.f24533h = (TextView) findViewById(C7489R.id.tv_style);
        this.f24534i = (TextView) findViewById(C7489R.id.tv_font);
        this.f24527b = (WatermarkColorView) findViewById(C7489R.id.layout_color);
        this.f24528c = findViewById(C7489R.id.layout_alpha);
        this.f24535j = (SeekBar) findViewById(C7489R.id.seekbar_alpha);
        this.f24529d = findViewById(C7489R.id.layout_tiled);
        this.f24536k = (SwitchButton) findViewById(C7489R.id.switch_tiled);
        this.f24530e = findViewById(C7489R.id.layout_format);
        this.f24537l = findViewById(C7489R.id.view_format_horizontal);
        this.f24538m = (ImageView) findViewById(C7489R.id.iv_format_horizontal);
        this.f24539n = findViewById(C7489R.id.view_format_oblique);
        this.f24540o = (ImageView) findViewById(C7489R.id.iv_format_oblique);
        this.f24542q = findViewById(C7489R.id.view_style);
        this.f24543r = (WatermarkFontView) findViewById(C7489R.id.view_font);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24531f) {
            InterfaceC7605b interfaceC7605b = this.f24544s;
            if (interfaceC7605b != null) {
                interfaceC7605b.mo28457h0();
            }
        } else if (view == this.f24532g) {
            InterfaceC7605b interfaceC7605b2 = this.f24544s;
            if (interfaceC7605b2 != null) {
                interfaceC7605b2.mo28458m2();
            }
        } else if (view == this.f24537l) {
            this.f24546u = StickerConfig.FormatMode.horizontal;
            m28609n();
            InterfaceC7605b interfaceC7605b3 = this.f24544s;
            if (interfaceC7605b3 != null) {
                interfaceC7605b3.mo28464u3(this.f24546u);
            }
        } else if (view == this.f24539n) {
            this.f24546u = StickerConfig.FormatMode.oblique;
            m28609n();
            InterfaceC7605b interfaceC7605b4 = this.f24544s;
            if (interfaceC7605b4 != null) {
                interfaceC7605b4.mo28464u3(this.f24546u);
            }
        } else if (view == this.f24533h) {
            m28601f(0);
        } else if (view == this.f24534i) {
            m28601f(1);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
