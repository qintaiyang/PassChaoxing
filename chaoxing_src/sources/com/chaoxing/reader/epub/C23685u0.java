package com.chaoxing.reader.epub;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.widget.EpubColorSelectorView;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.router.reader.bean.CBook;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.reader.epub.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23685u0 extends PopupWindow {

    /* renamed from: a */
    public final Context f88158a;

    /* renamed from: b */
    public LinearLayout f88159b;

    /* renamed from: c */
    public TextView f88160c;

    /* renamed from: d */
    public TextView f88161d;

    /* renamed from: e */
    public TextView f88162e;

    /* renamed from: f */
    public TextView f88163f;

    /* renamed from: g */
    public ImageView f88164g;

    /* renamed from: h */
    public ImageView f88165h;

    /* renamed from: i */
    public boolean f88166i;

    /* renamed from: j */
    public EpubColorSelectorView f88167j;

    /* renamed from: k */
    public Bitmap f88168k;

    /* renamed from: l */
    public int f88169l;

    /* renamed from: m */
    public TextView f88170m;

    /* renamed from: m */
    public void m95625m(boolean isDeleteLine) {
        if (isDeleteLine) {
            this.f88161d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, this.f88158a.getResources().getDrawable(C23502R.mipmap.lib_reader_epub_delete_line_white), (Drawable) null, (Drawable) null);
            this.f88161d.setText(this.f88158a.getResources().getString(C23502R.string.lib_reader_delete_dash));
        } else {
            this.f88161d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, this.f88158a.getResources().getDrawable(C23502R.mipmap.lib_reader_epub_draw_line_white), (Drawable) null, (Drawable) null);
            this.f88161d.setText(this.f88158a.getResources().getString(C23502R.string.lib_reader_dash));
        }
    }

    /* renamed from: a */
    public EpubColorSelectorView m95613a() {
        return this.f88167j;
    }

    /* renamed from: b */
    public int m95614b() {
        return C23881f.m97044c(this.f88158a, 75);
    }

    /* renamed from: c */
    public int m95615c() {
        if (this.f88167j.getVisibility() == 0) {
            return C23881f.m97044c(this.f88158a, 280);
        }
        this.f88159b.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return this.f88159b.getMeasuredWidth();
    }

    /* renamed from: d */
    public final void m95616d(View view) {
        this.f88167j = (EpubColorSelectorView) view.findViewById(C23502R.id.colorSelectorView);
        this.f88163f = (TextView) view.findViewById(C23502R.id.shareTv);
        this.f88161d = (TextView) view.findViewById(C23502R.id.drawLineTv);
        this.f88160c = (TextView) view.findViewById(C23502R.id.copyTv);
        this.f88162e = (TextView) view.findViewById(C23502R.id.writeNoteTv);
        this.f88159b = (LinearLayout) view.findViewById(C23502R.id.read_progress_bg_layout);
        this.f88170m = (TextView) view.findViewById(C23502R.id.editNoteTv);
        this.f88164g = (ImageView) view.findViewById(C23502R.id.arrowDownIv);
        this.f88165h = (ImageView) view.findViewById(C23502R.id.arrowUpIv);
        this.f88168k = NBSBitmapFactoryInstrumentation.decodeResource(this.f88158a.getResources(), C23502R.mipmap.lib_reader_popup_window_arrow_up);
        this.f88169l = this.f88158a.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: e */
    public void m95617e(int[] point) {
        if (this.f88166i) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f88165h.getLayoutParams();
            marginLayoutParams.leftMargin = point[0] - (this.f88168k.getWidth() / 2);
            this.f88165h.setLayoutParams(marginLayoutParams);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f88159b.getLayoutParams();
            if (point[0] - (m95615c() / 2) > 0) {
                int iM95615c = point[0] - (m95615c() / 2);
                marginLayoutParams2.leftMargin = iM95615c;
                int iM95615c2 = iM95615c + m95615c();
                int i11 = this.f88169l;
                if (iM95615c2 >= i11) {
                    marginLayoutParams2.leftMargin = (i11 - m95615c()) - 20;
                }
            } else {
                marginLayoutParams2.leftMargin = 20;
            }
            this.f88159b.setLayoutParams(marginLayoutParams2);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f88164g.getLayoutParams();
        marginLayoutParams3.leftMargin = point[0] - (this.f88168k.getWidth() / 2);
        this.f88164g.setLayoutParams(marginLayoutParams3);
        ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.f88159b.getLayoutParams();
        if (point[0] - (m95615c() / 2) > 0) {
            int iM95615c3 = point[0] - (m95615c() / 2);
            marginLayoutParams4.leftMargin = iM95615c3;
            int iM95615c4 = iM95615c3 + m95615c();
            int i12 = this.f88169l;
            if (iM95615c4 >= i12) {
                marginLayoutParams4.leftMargin = (i12 - m95615c()) - 20;
            }
        } else {
            marginLayoutParams4.leftMargin = 20;
        }
        this.f88159b.setLayoutParams(marginLayoutParams4);
    }

    /* renamed from: f */
    public void m95618f(boolean up2) {
        this.f88166i = up2;
        this.f88165h.setVisibility(up2 ? 0 : 8);
        this.f88164g.setVisibility(up2 ? 8 : 0);
    }

    /* renamed from: g */
    public void m95619g(boolean haveNoteId) {
        this.f88162e.setText(this.f88158a.getResources().getString(haveNoteId ? C23502R.string.lib_reader_open_note : C23502R.string.lib_reader_write_note));
        this.f88170m.setVisibility(haveNoteId ? 0 : 8);
    }

    @Override // android.widget.PopupWindow
    public int getWidth() {
        return this.f88159b.getWidth();
    }

    /* renamed from: h */
    public void m95620h(View.OnClickListener onClickListener) {
        this.f88163f.setOnClickListener(onClickListener);
        this.f88161d.setOnClickListener(onClickListener);
        this.f88160c.setOnClickListener(onClickListener);
        this.f88162e.setOnClickListener(onClickListener);
        this.f88170m.setOnClickListener(onClickListener);
    }

    /* renamed from: j */
    public void m95622j(boolean show) {
        this.f88163f.setVisibility(show ? 0 : 8);
    }

    /* renamed from: k */
    public void m95623k(boolean isDeleteLine) {
        this.f88167j.setVisibility(isDeleteLine ? 0 : 8);
        this.f88161d.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.f88159b.getLayoutParams();
        if (this.f88167j.getVisibility() == 0) {
            layoutParams.width = C23881f.m97044c(this.f88158a, 280);
        } else {
            layoutParams.width = -2;
        }
    }

    /* renamed from: l */
    public void m95624l(boolean show) {
        this.f88162e.setVisibility(show ? 0 : 8);
    }

    public C23685u0(Context context) {
        this.f88158a = context;
        if (((LayoutInflater) context.getSystemService("layout_inflater")) != null) {
            View viewInflate = View.inflate(context, C23502R.layout.lib_reader_epub_line_operation_popup, null);
            setContentView(viewInflate);
            m95616d(viewInflate);
            setWidth(-1);
            setHeight(-2);
            setAnimationStyle(C23502R.style.lib_reader_AnimationScaleFade);
        }
    }

    /* renamed from: i */
    public void m95621i(String content, CBook cBook) {
        CReader.get().share((Activity) this.f88158a, cBook, content, 0);
    }

    /* renamed from: n */
    public void m95626n(CBook cBook, PageMark pageMark) {
        CReader.get().takeNotes((Activity) this.f88158a, cBook, pageMark, 0);
    }
}
