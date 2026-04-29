package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.util.C5980a;
import io.noties.markwon.image.C34308l;
import org.commonmark.ext.gfm.tables.TableCell;
import p599g7.C33265d;
import p617h7.AbstractC33592e;
import p617h7.C33590c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMarkdownTable extends FrameLayout implements InterfaceC5983a {

    /* renamed from: a */
    public TableLayout f17700a;

    /* renamed from: b */
    public final int f17701b;

    /* renamed from: c */
    public final int f17702c;

    /* renamed from: d */
    public final float f17703d;

    public AiMarkdownTable(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final float[] m20525a(int i11, int i12, int i13, int i14) {
        if (i11 == 0 && i12 == 0) {
            float f11 = this.f17703d;
            return new float[]{f11, f11, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        if (i11 == 0 && i12 == i14 - 1) {
            float f12 = this.f17703d;
            return new float[]{0.0f, 0.0f, f12, f12, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        int i15 = i13 - 1;
        if (i11 == i15 && i12 == 0) {
            float f13 = this.f17703d;
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f13, f13};
        }
        if (i11 != i15 || i12 != i14 - 1) {
            return null;
        }
        float f14 = this.f17703d;
        return new float[]{0.0f, 0.0f, 0.0f, 0.0f, f14, f14, 0.0f, 0.0f};
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    /* renamed from: b */
    public void mo20516b(@NonNull AbstractC33592e abstractC33592e, @NonNull C34308l c34308l) {
        C33590c c33590c = (C33590c) abstractC33592e;
        this.f17700a.removeAllViews();
        int i11 = 0;
        for (C33590c.a aVar : c33590c.f128382e) {
            TableRow tableRow = new TableRow(getContext());
            int i12 = 0;
            for (TableCell tableCell : aVar.f128385c) {
                TextView textViewM20526d = m20526d(tableCell.isHeader(), m20525a(i11, i12, c33590c.f128382e.size(), aVar.f128385c.size()));
                tableRow.addView(textViewM20526d);
                Spanned spannedM135036h = C33265d.m135036h(tableCell, abstractC33592e.m135889b());
                c34308l.m137749d((SpannableStringBuilder) spannedM135036h);
                C33265d.m135038j(textViewM20526d, spannedM135036h);
                c34308l.m137751f(textViewM20526d);
                i12++;
            }
            this.f17700a.addView(tableRow);
            i11++;
        }
    }

    public AiMarkdownTable(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    private Drawable m20523c() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke((int) C5980a.m20511a(getContext(), 0.5f), -1512981);
        gradientDrawable.setCornerRadius(this.f17703d);
        return gradientDrawable;
    }

    /* renamed from: d */
    public final TextView m20526d(boolean z11, float[] fArr) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(z11 ? -7696231 : -14999770);
        int i11 = this.f17701b;
        textView.setPadding(i11, i11, i11, i11);
        textView.setMaxWidth(this.f17702c);
        textView.setBackground(m20527e(z11 ? -657671 : -1, fArr));
        return textView;
    }

    /* renamed from: e */
    public final Drawable m20527e(@ColorInt int i11, @Nullable float[] fArr) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke((int) C5980a.m20511a(getContext(), 0.5f), -1512981);
        gradientDrawable.setColor(i11);
        if (fArr != null) {
            gradientDrawable.setCornerRadii(fArr);
        }
        return gradientDrawable;
    }

    @Override // com.chaoxing.aivoiceui.markdown.view.InterfaceC5983a
    public String getCopyText() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f17700a.getChildCount(); i11++) {
            try {
                TableRow tableRow = (TableRow) this.f17700a.getChildAt(i11);
                for (int i12 = 0; i12 < tableRow.getChildCount(); i12++) {
                    sb2.append(((TextView) tableRow.getChildAt(i12)).getText().toString());
                    sb2.append("\t");
                }
                sb2.append("\n");
            } catch (Exception unused) {
            }
        }
        String string = sb2.toString();
        return string.endsWith("\n") ? string.substring(0, string.length() - 1) : string;
    }

    public AiMarkdownTable(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17701b = (int) C5980a.m20511a(context, 10.0f);
        this.f17702c = (int) C5980a.m20511a(context, 300.0f);
        this.f17703d = C5980a.m20511a(context, 6.0f);
        m20524f();
    }

    /* renamed from: f */
    private void m20524f() {
        TableLayout tableLayout = (TableLayout) View.inflate(getContext(), C5947R.layout.cxai_view_markdown_table, this).findViewById(C5947R.id.table);
        this.f17700a = tableLayout;
        tableLayout.setBackground(m20523c());
    }
}
