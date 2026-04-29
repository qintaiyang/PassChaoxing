package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MonthlyLateEarlyListHeader extends LinearLayout {

    /* renamed from: a */
    public boolean f74196a;

    /* renamed from: b */
    public TextView f74197b;

    /* renamed from: c */
    public TextView f74198c;

    /* renamed from: d */
    public ASErrorLayout f74199d;

    public MonthlyLateEarlyListHeader(Context context) {
        this(context, null);
    }

    public MonthlyLateEarlyListHeader(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public MonthlyLateEarlyListHeader m79769b(int count) {
        String str;
        if (this.f74196a) {
            str = getContext().getResources().getString(C8207R.string.wf_late_count) + " " + count;
        } else {
            str = getContext().getResources().getString(C8207R.string.wf_early_count) + " " + count;
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(getContext().getResources().getColor(C8207R.color.chaoxing_blue)), (str.length() - String.valueOf(count).length()) - 1, str.length(), 17);
        this.f74198c.setText(spannableString);
        return this;
    }

    /* renamed from: c */
    public MonthlyLateEarlyListHeader m79770c(String date) {
        this.f74197b.setText(date);
        return this;
    }

    /* renamed from: d */
    public void m79771d(boolean wrap, boolean show, boolean error) {
        if (!show) {
            this.f74199d.setVisibility(8);
        } else if (error) {
            this.f74199d.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_data_error).setVisibility(0);
        } else {
            this.f74199d.m79613b(C8207R.drawable.as_nodata_icon).m79614c(C8207R.string.wf_no_data).setVisibility(0);
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = wrap ? -2 : -1;
        setLayoutParams(layoutParams);
    }

    public void setLateEntry(boolean lateEntry) {
        this.f74196a = lateEntry;
    }

    public MonthlyLateEarlyListHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m79768a();
    }

    /* renamed from: a */
    public final void m79768a() {
        View.inflate(getContext(), C8207R.layout.view_late_early_monthly_list_header, this);
        setOrientation(1);
        setBackgroundColor(getContext().getResources().getColor(C8207R.color.out_bg));
        setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        this.f74197b = (TextView) findViewById(C8207R.id.dateTv);
        this.f74198c = (TextView) findViewById(C8207R.id.countTv);
        this.f74199d = (ASErrorLayout) findViewById(C8207R.id.errorLayout);
    }
}
