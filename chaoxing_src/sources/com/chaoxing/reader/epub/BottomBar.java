package com.chaoxing.reader.epub;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.ViewFlipper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.epub.animation.PageMode;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.widget.TextZoomLevelView;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.FontUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.util.Locale;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BottomBar extends FrameLayout {

    /* renamed from: A */
    public int f87583A;

    /* renamed from: B */
    public int f87584B;

    /* renamed from: C */
    public final View.OnClickListener f87585C;

    /* renamed from: D */
    public final TextZoomLevelView.InterfaceC23702a f87586D;

    /* renamed from: E */
    public final SeekBar.OnSeekBarChangeListener f87587E;

    /* renamed from: F */
    public final InterfaceC23686u1 f87588F;

    /* renamed from: a */
    public ViewFlipper f87589a;

    /* renamed from: b */
    public AppCompatImageButton f87590b;

    /* renamed from: c */
    public AppCompatImageButton f87591c;

    /* renamed from: d */
    public AppCompatTextView f87592d;

    /* renamed from: e */
    public AppCompatImageButton f87593e;

    /* renamed from: f */
    public AppCompatImageButton f87594f;

    /* renamed from: g */
    public AppCompatSeekBar f87595g;

    /* renamed from: h */
    public AppCompatTextView f87596h;

    /* renamed from: i */
    public AppCompatImageButton f87597i;

    /* renamed from: j */
    public AppCompatImageView f87598j;

    /* renamed from: k */
    public AppCompatImageView f87599k;

    /* renamed from: l */
    public AppCompatSeekBar f87600l;

    /* renamed from: m */
    public AppCompatImageButton f87601m;

    /* renamed from: n */
    public AppCompatImageButton f87602n;

    /* renamed from: o */
    public AppCompatImageButton f87603o;

    /* renamed from: p */
    public AppCompatImageButton f87604p;

    /* renamed from: q */
    public AppCompatImageButton f87605q;

    /* renamed from: r */
    public AppCompatImageView f87606r;

    /* renamed from: s */
    public AppCompatImageView f87607s;

    /* renamed from: t */
    public TextZoomLevelView f87608t;

    /* renamed from: u */
    public SwitchCompat f87609u;

    /* renamed from: v */
    public AppCompatTextView f87610v;

    /* renamed from: w */
    public AppCompatTextView f87611w;

    /* renamed from: x */
    public AppCompatTextView f87612x;

    /* renamed from: y */
    public View f87613y;

    /* renamed from: z */
    public InterfaceC23548e f87614z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.BottomBar$a */
    public class ViewOnClickListenerC23544a implements View.OnClickListener {
        public ViewOnClickListenerC23544a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            PageMode pageMode;
            NBSActionInstrumentation.onClickEventEnter(v11);
            try {
                int id2 = v11.getId();
                if (id2 == C23502R.id.ib_navigation) {
                    BottomBar.this.f87614z.mo94950h();
                } else if (id2 == C23502R.id.ib_paging) {
                    if (BottomBar.this.f87589a != null) {
                        BottomBar.this.f87589a.setDisplayedChild(0);
                        BottomBar bottomBar = BottomBar.this;
                        bottomBar.m94941N(bottomBar.f87589a.getDisplayedChild());
                    }
                } else if (id2 == C23502R.id.ib_page_style) {
                    if (BottomBar.this.f87589a != null) {
                        BottomBar.this.f87589a.setDisplayedChild(1);
                        BottomBar bottomBar2 = BottomBar.this;
                        bottomBar2.m94941N(bottomBar2.f87589a.getDisplayedChild());
                    }
                } else if (id2 == C23502R.id.ib_text_level) {
                    if (BottomBar.this.f87589a != null) {
                        BottomBar.this.f87589a.setDisplayedChild(2);
                        BottomBar bottomBar3 = BottomBar.this;
                        bottomBar3.m94941N(bottomBar3.f87589a.getDisplayedChild());
                    }
                } else if (id2 == C23502R.id.ib_style) {
                    BottomBar.this.f87614z.mo94953k(0);
                } else if (id2 == C23502R.id.ib_style1) {
                    BottomBar.this.f87614z.mo94953k(1);
                } else if (id2 == C23502R.id.ib_style2) {
                    BottomBar.this.f87614z.mo94953k(2);
                } else if (id2 == C23502R.id.ib_style3) {
                    BottomBar.this.f87614z.mo94953k(3);
                } else if (id2 == C23502R.id.ib_prev_page) {
                    BottomBar.this.f87614z.mo94951i();
                } else if (id2 == C23502R.id.ib_next_page) {
                    BottomBar.this.f87614z.mo94956n();
                } else if (id2 == C23502R.id.fontSetNameTv) {
                    BottomBar.this.f87614z.mo94947e(BottomBar.this.getCurrentFontSelectObjectId());
                } else if (id2 == C23502R.id.sc_flip_mode) {
                    InterfaceC23548e interfaceC23548e = BottomBar.this.f87614z;
                    if (BottomBar.this.f87609u.isChecked()) {
                        pageMode = PageMode.SIMULATION;
                    } else {
                        pageMode = PageMode.SLIDE;
                    }
                    interfaceC23548e.mo94955m(pageMode.ordinal());
                }
                BottomBar.this.m94937J();
            } catch (Exception e11) {
                Log.e("BottomBar", Log.getStackTraceString(e11));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BottomBar$b */
    public class C23545b implements TextZoomLevelView.InterfaceC23702a {
        public C23545b() {
        }

        @Override // com.chaoxing.reader.epub.widget.TextZoomLevelView.InterfaceC23702a
        /* renamed from: a */
        public void mo94943a(int level) {
            if (BottomBar.this.f87614z.mo94944a().m95581r()) {
                return;
            }
            BottomBar.this.f87614z.mo94946d(FontUtil.m96841f(level));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BottomBar$c */
    public class C23546c implements SeekBar.OnSeekBarChangeListener {
        public C23546c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (seekBar.equals(BottomBar.this.f87595g)) {
                if (fromUser) {
                    BottomBar.this.m94937J();
                }
                BottomBar.this.m94940M();
            } else if (seekBar.equals(BottomBar.this.f87600l) && fromUser) {
                BottomBar.this.f87614z.mo94948f(BottomBar.this.f87600l.getProgress());
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar.equals(BottomBar.this.f87595g)) {
                BottomBar.this.f87614z.mo94954l(BottomBar.this.f87595g.getProgress());
            } else if (seekBar.equals(BottomBar.this.f87600l)) {
                BottomBar.this.f87614z.mo94952j();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BottomBar$d */
    public class C23547d implements InterfaceC23686u1 {
        public C23547d() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            BottomBar.this.f87608t.setTextZoomLevel(FontUtil.m96843h(newSettings.m95360n()));
            BottomBar.this.f87600l.setProgress(newSettings.m95352e());
            BottomBar.this.m94937J();
            int iM95359m = newSettings.m95359m();
            Context context = BottomBar.this.getContext();
            BottomBar.this.f87601m.setImageResource(C23502R.color.lib_reader_page_background);
            BottomBar.this.f87602n.setImageResource(C23502R.color.lib_reader_page_background_1);
            BottomBar.this.f87603o.setImageResource(C23502R.color.lib_reader_page_background_2);
            BottomBar.this.f87604p.setImageResource(C23502R.color.lib_reader_page_background_night);
            if (iM95359m == 1) {
                BottomBar.this.f87592d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87610v.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87612x.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87611w.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                BottomBar.this.f87596h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87602n.setImageResource(C23502R.drawable.lib_reader_reading_style_selected_1);
                BottomBar.this.setBackgroundResource(C23502R.mipmap.lib_reader_bottom_bar_bg_1);
            } else if (iM95359m == 2) {
                BottomBar.this.f87592d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87610v.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87612x.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87611w.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                BottomBar.this.f87596h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87603o.setImageResource(C23502R.drawable.lib_reader_reading_style_selected_2);
                BottomBar.this.setBackgroundResource(C23502R.mipmap.lib_reader_bottom_bar_bg_2);
            } else if (iM95359m == 3) {
                BottomBar.this.f87592d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
                BottomBar.this.f87610v.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
                BottomBar.this.f87612x.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
                BottomBar.this.f87611w.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
                BottomBar.this.f87596h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text_night));
                BottomBar.this.f87604p.setImageResource(C23502R.drawable.lib_reader_reading_style_selected_night);
                BottomBar.this.setBackgroundResource(C23502R.mipmap.lib_reader_bottom_bar_bg_night);
            } else {
                BottomBar.this.f87592d.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87610v.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87612x.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87611w.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_catalog_page_number));
                BottomBar.this.f87596h.setTextColor(context.getResources().getColor(C23502R.color.lib_reader_toolbar_text));
                BottomBar.this.f87601m.setImageResource(C23502R.drawable.lib_reader_reading_style_selected);
                BottomBar.this.setBackgroundResource(C23502R.mipmap.lib_reader_bottom_bar_bg);
            }
            if (iM95359m == 3) {
                BottomBar.this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page_night);
                BottomBar.this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page_night);
                BottomBar.this.f87598j.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_brightness_low_night);
                BottomBar.this.f87599k.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_brightness_high_night);
                BottomBar.this.f87611w.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, BottomBar.this.getResources().getDrawable(C23502R.mipmap.lib_reader_arrow_right_night), (Drawable) null);
                BottomBar.this.f87606r.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_down_night);
                BottomBar.this.f87607s.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_up_night);
            } else {
                BottomBar.this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page);
                BottomBar.this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page);
                BottomBar.this.f87598j.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_brightness_low);
                BottomBar.this.f87599k.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_brightness_high);
                BottomBar.this.f87606r.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_down);
                BottomBar.this.f87611w.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, BottomBar.this.getResources().getDrawable(C23502R.mipmap.lib_reader_arrow_right), (Drawable) null);
                BottomBar.this.f87607s.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_up);
            }
            if (BottomBar.this.f87589a != null) {
                BottomBar bottomBar = BottomBar.this;
                bottomBar.m94941N(bottomBar.f87589a.getDisplayedChild());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.BottomBar$e */
    public interface InterfaceC23548e {
        /* renamed from: a */
        C23669p mo94944a();

        /* renamed from: c */
        float mo94945c();

        /* renamed from: d */
        void mo94946d(int level);

        /* renamed from: e */
        void mo94947e(String objectId);

        /* renamed from: f */
        void mo94948f(int brightness);

        /* renamed from: g */
        EpubPage mo94949g(int position);

        /* renamed from: h */
        void mo94950h();

        /* renamed from: i */
        void mo94951i();

        /* renamed from: j */
        void mo94952j();

        /* renamed from: k */
        void mo94953k(int style);

        /* renamed from: l */
        void mo94954l(int position);

        /* renamed from: m */
        void mo94955m(int pageStyle);

        /* renamed from: n */
        void mo94956n();
    }

    public BottomBar(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: D */
    public void m94931D() {
        m94941N(-1);
    }

    /* renamed from: F */
    public void m94933F() {
        m94934G(0, 0);
        m94940M();
    }

    /* renamed from: G */
    public void m94934G(int position, int count) {
        if (count <= 0) {
            this.f87595g.setEnabled(false);
            this.f87593e.setEnabled(false);
            this.f87594f.setEnabled(false);
            m94937J();
        } else {
            this.f87595g.setEnabled(true);
            this.f87593e.setEnabled(true);
            this.f87594f.setEnabled(true);
            m94937J();
        }
        if (count > 0) {
            count--;
        }
        this.f87595g.setMax(count);
        if (position > count) {
            position = count;
        }
        this.f87595g.setProgress(position);
        this.f87583A = this.f87595g.getProgress() + 1;
        this.f87584B = this.f87595g.getMax() + 1;
    }

    public BottomBar(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    private String getCurrentFontSelectName() {
        BookFont bookFontM156482e = C37993e.m156477g(getContext()).m156482e(this.f87614z.mo94944a().m95578o().m95355h());
        return (bookFontM156482e == null || C33960f.m137127c(bookFontM156482e.getFontPath())) ? getContext().getResources().getString(C23502R.string.lib_reader_default_font) : new File(bookFontM156482e.getFontPath()).exists() ? bookFontM156482e.getName() : getContext().getResources().getString(C23502R.string.lib_reader_default_font);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getCurrentFontSelectObjectId() {
        String strM95355h = this.f87614z.mo94944a().m95578o().m95355h();
        BookFont bookFontM156482e = C37993e.m156477g(getContext()).m156482e(strM95355h);
        return (bookFontM156482e == null || C33960f.m137127c(bookFontM156482e.getFontPath()) || !new File(bookFontM156482e.getFontPath()).exists()) ? "" : strM95355h;
    }

    private void setLightSeekBarStyle(int resId) {
        Rect bounds = this.f87600l.getProgressDrawable().getBounds();
        this.f87600l.setProgressDrawable(getContext().getResources().getDrawable(resId));
        this.f87600l.getProgressDrawable().setBounds(bounds);
    }

    private void setPageSeekBarStyle(int resId) {
        Rect bounds = this.f87595g.getProgressDrawable().getBounds();
        this.f87595g.setProgressDrawable(getContext().getResources().getDrawable(resId));
        this.f87595g.getProgressDrawable().setBounds(bounds);
    }

    private void setTextZoomLevelTheme(int style) {
        if (style == 0) {
            this.f87608t.setThumbBgColor(getContext().getResources().getColor(C23502R.color.lib_reader_thumb_white_color));
            this.f87608t.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C23502R.mipmap.lib_reader_white_thumb));
            return;
        }
        if (style == 1) {
            this.f87608t.setThumbBgColor(getContext().getResources().getColor(C23502R.color.lib_reader_thumb_yellow_color));
            this.f87608t.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C23502R.mipmap.lib_reader_yellow_thumb));
        } else if (style == 2) {
            this.f87608t.setThumbBgColor(getContext().getResources().getColor(C23502R.color.lib_reader_thumb_green_color));
            this.f87608t.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C23502R.mipmap.lib_reader_green_thumb));
        } else {
            if (style != 3) {
                return;
            }
            this.f87608t.setThumbBgColor(getContext().getResources().getColor(C23502R.color.lib_reader_catalog_page_number_night));
            this.f87608t.setThumbBitmap(NBSBitmapFactoryInstrumentation.decodeResource(getContext().getResources(), C23502R.mipmap.lib_reader_black_thumb));
        }
    }

    /* renamed from: B */
    public final void m94929B() {
        int iM95359m = this.f87614z.mo94944a().m95578o().m95359m();
        if (this.f87595g.getProgress() >= this.f87595g.getMax()) {
            if (iM95359m == 3) {
                this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page_disable_night);
                this.f87594f.setEnabled(false);
                return;
            } else {
                this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page_disable);
                this.f87594f.setEnabled(false);
                return;
            }
        }
        if (iM95359m == 3) {
            this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page_night);
            this.f87594f.setEnabled(true);
        } else {
            this.f87594f.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_next_page);
            this.f87594f.setEnabled(true);
        }
    }

    /* renamed from: C */
    public void m94930C() {
        ViewFlipper viewFlipper = this.f87589a;
        if (viewFlipper != null) {
            m94941N(viewFlipper.getDisplayedChild());
        }
    }

    /* renamed from: E */
    public final void m94932E() {
        int iM95359m = this.f87614z.mo94944a().m95578o().m95359m();
        if (this.f87595g.getProgress() <= 0) {
            if (iM95359m == 3) {
                this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page_disable_night);
                this.f87593e.setEnabled(false);
                return;
            } else {
                this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page_disable);
                this.f87593e.setEnabled(false);
                return;
            }
        }
        if (iM95359m == 3) {
            this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page_night);
            this.f87593e.setEnabled(true);
        } else {
            this.f87593e.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_previous_page);
            this.f87593e.setEnabled(true);
        }
    }

    /* renamed from: I */
    public void m94936I() {
        ViewFlipper viewFlipper = this.f87589a;
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(0);
            m94941N(this.f87589a.getDisplayedChild());
        }
    }

    /* renamed from: J */
    public final void m94937J() {
        if (this.f87614z.mo94944a().m95578o().m95359m() == 3) {
            this.f87596h.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_paging_night));
        } else {
            this.f87596h.setTextColor(getContext().getResources().getColor(C23502R.color.lib_reader_paging));
        }
        m94932E();
        m94929B();
    }

    /* renamed from: K */
    public void m94938K() {
        this.f87611w.setText(getCurrentFontSelectName());
    }

    /* renamed from: L */
    public void m94939L(int pageStyle) {
        SwitchCompat switchCompat = this.f87609u;
        if (switchCompat != null) {
            switchCompat.setChecked(pageStyle == PageMode.SIMULATION.ordinal());
        }
    }

    /* renamed from: M */
    public void m94940M() {
        final String str;
        if (this.f87595g.getMax() > 0) {
            this.f87583A = this.f87595g.getProgress() + 1;
            this.f87584B = this.f87595g.getMax() + 1;
            str = String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(this.f87583A), Integer.valueOf(this.f87584B));
            Catalog catalogM95569f = this.f87614z.mo94944a().m95569f(this.f87614z.mo94949g(this.f87595g.getProgress()));
            String title = catalogM95569f != null ? catalogM95569f.title : null;
            if (title == null) {
                title = this.f87614z.mo94944a().m95567d().getTitle();
            }
            this.f87592d.setText(title);
        } else {
            str = String.format(Locale.getDefault(), "分页中%.0f%s", Float.valueOf(this.f87614z.mo94945c()), C34306j.f129810a);
            this.f87592d.setText((CharSequence) null);
        }
        this.f87596h.post(new Runnable() { // from class: com.chaoxing.reader.epub.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f88018a.f87596h.setText(str);
            }
        });
        m94937J();
    }

    /* renamed from: N */
    public final void m94941N(int focusPosition) {
        int iM95359m = this.f87614z.mo94944a() != null ? this.f87614z.mo94944a().m95578o().m95359m() : 0;
        setTextZoomLevelTheme(iM95359m);
        if (iM95359m == 3) {
            this.f87590b.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_navigation_night);
            this.f87591c.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_paging_night);
            this.f87597i.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_reading_style_night);
            this.f87605q.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_night);
            setPageSeekBarStyle(C23502R.drawable.lib_reader_seekbar_style_night);
            setLightSeekBarStyle(C23502R.drawable.lib_reader_seekbar_style_night);
        } else {
            this.f87590b.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_navigation);
            this.f87591c.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_paging);
            this.f87597i.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_reading_style);
            this.f87605q.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level);
            setPageSeekBarStyle(C23502R.drawable.lib_reader_seekbar_style);
            setLightSeekBarStyle(C23502R.drawable.lib_reader_seekbar_style);
        }
        if (focusPosition == -1) {
            this.f87590b.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_barnavigation_selected);
            return;
        }
        if (focusPosition == 0) {
            this.f87591c.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_paging_selected);
        } else if (focusPosition == 1) {
            this.f87597i.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_reading_style_selected);
        } else {
            if (focusPosition != 2) {
                return;
            }
            this.f87605q.setImageResource(C23502R.mipmap.lib_reader_ic_bottom_bar_text_level_selected);
        }
    }

    public InterfaceC23686u1 getOnSettingsChangedListener() {
        return this.f87588F;
    }

    public int getPageCount() {
        return this.f87584B;
    }

    public int getPageNo() {
        return this.f87583A;
    }

    public void setBottomBarCallback(InterfaceC23548e callback) {
        this.f87614z = callback;
    }

    public void setPagePosition(int position) {
        if (position > this.f87595g.getMax()) {
            position = this.f87595g.getMax();
        }
        if (this.f87595g.getMax() <= 0 || position < 0) {
            return;
        }
        this.f87595g.setProgress(position);
    }

    public BottomBar(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f87585C = new ViewOnClickListenerC23544a();
        this.f87586D = new C23545b();
        this.f87587E = new C23546c();
        this.f87588F = new C23547d();
        m94928A();
    }

    /* renamed from: A */
    public void m94928A() {
        View.inflate(getContext(), C23502R.layout.lib_reader_activity_epub_bottom_bar, this);
        this.f87589a = (ViewFlipper) findViewById(C23502R.id.vf_bottom_panel);
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) findViewById(C23502R.id.ib_navigation);
        this.f87590b = appCompatImageButton;
        appCompatImageButton.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) findViewById(C23502R.id.ib_paging);
        this.f87591c = appCompatImageButton2;
        appCompatImageButton2.setOnClickListener(this.f87585C);
        this.f87592d = (AppCompatTextView) findViewById(C23502R.id.tv_chapter);
        AppCompatImageButton appCompatImageButton3 = (AppCompatImageButton) findViewById(C23502R.id.ib_prev_page);
        this.f87593e = appCompatImageButton3;
        appCompatImageButton3.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton4 = (AppCompatImageButton) findViewById(C23502R.id.ib_next_page);
        this.f87594f = appCompatImageButton4;
        appCompatImageButton4.setOnClickListener(this.f87585C);
        AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) findViewById(C23502R.id.sb_paging);
        this.f87595g = appCompatSeekBar;
        appCompatSeekBar.setOnSeekBarChangeListener(this.f87587E);
        this.f87596h = (AppCompatTextView) findViewById(C23502R.id.tv_paging_percent);
        AppCompatImageButton appCompatImageButton5 = (AppCompatImageButton) findViewById(C23502R.id.ib_page_style);
        this.f87597i = appCompatImageButton5;
        appCompatImageButton5.setOnClickListener(this.f87585C);
        this.f87598j = (AppCompatImageView) findViewById(C23502R.id.iv_brightness_low);
        this.f87599k = (AppCompatImageView) findViewById(C23502R.id.iv_brightness_high);
        this.f87600l = (AppCompatSeekBar) findViewById(C23502R.id.sb_brightness);
        m94942z();
        this.f87600l.setOnSeekBarChangeListener(this.f87587E);
        AppCompatImageButton appCompatImageButton6 = (AppCompatImageButton) findViewById(C23502R.id.ib_style);
        this.f87601m = appCompatImageButton6;
        appCompatImageButton6.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton7 = (AppCompatImageButton) findViewById(C23502R.id.ib_style1);
        this.f87602n = appCompatImageButton7;
        appCompatImageButton7.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton8 = (AppCompatImageButton) findViewById(C23502R.id.ib_style2);
        this.f87603o = appCompatImageButton8;
        appCompatImageButton8.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton9 = (AppCompatImageButton) findViewById(C23502R.id.ib_style3);
        this.f87604p = appCompatImageButton9;
        appCompatImageButton9.setOnClickListener(this.f87585C);
        AppCompatImageButton appCompatImageButton10 = (AppCompatImageButton) findViewById(C23502R.id.ib_text_level);
        this.f87605q = appCompatImageButton10;
        appCompatImageButton10.setOnClickListener(this.f87585C);
        this.f87606r = (AppCompatImageView) findViewById(C23502R.id.iv_text_level_down);
        this.f87607s = (AppCompatImageView) findViewById(C23502R.id.iv_text_level_up);
        TextZoomLevelView textZoomLevelView = (TextZoomLevelView) findViewById(C23502R.id.textZoomLevelView);
        this.f87608t = textZoomLevelView;
        textZoomLevelView.setTextZoomLevel(FontUtil.m96843h(FontUtil.m96836a()));
        this.f87608t.setOnTextZoomLevelChangeListener(this.f87586D);
        this.f87609u = (SwitchCompat) findViewById(C23502R.id.sc_flip_mode);
        this.f87613y = findViewById(C23502R.id.place_holder_view);
        this.f87612x = (AppCompatTextView) findViewById(C23502R.id.flipModeTv);
        this.f87610v = (AppCompatTextView) findViewById(C23502R.id.fontSetTv);
        AppCompatTextView appCompatTextView = (AppCompatTextView) findViewById(C23502R.id.fontSetNameTv);
        this.f87611w = appCompatTextView;
        appCompatTextView.setOnClickListener(this.f87585C);
        this.f87609u.setOnClickListener(this.f87585C);
    }

    /* renamed from: H */
    public void m94935H() {
        if (C23881f.m97042a(getContext())) {
            ViewGroup.LayoutParams layoutParams = this.f87613y.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, C23881f.m97050i(getContext()));
            }
            layoutParams.height = C23881f.m97050i(getContext());
            this.f87613y.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: z */
    public final void m94942z() {
        int i11;
        try {
            i11 = (int) ((Settings.System.getInt(getContext().getContentResolver(), C6774c.f20997b) / 255.0f) * 100.0f);
        } catch (Exception e11) {
            e11.printStackTrace();
            i11 = 60;
        }
        this.f87600l.setMax(100);
        this.f87600l.setProgress(i11);
    }
}
