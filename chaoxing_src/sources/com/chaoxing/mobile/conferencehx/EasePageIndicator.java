package com.chaoxing.mobile.conferencehx;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EasePageIndicator extends LinearLayout {

    /* renamed from: a */
    public ArrayList<View> f36930a;

    /* renamed from: b */
    public int f36931b;

    public EasePageIndicator(Context context) {
        super(context);
        this.f36930a = new ArrayList<>();
        this.f36931b = 0;
    }

    public void setup(int num) {
        if (num < 0) {
            num = 0;
        }
        int size = num - this.f36930a.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                this.f36930a.add(m41530a());
            }
        } else {
            int size2 = this.f36930a.size();
            while (true) {
                size2--;
                if (size2 < this.f36930a.size() + size) {
                    return;
                }
                this.f36930a.remove(size2);
                removeViewAt(size2);
            }
        }
    }

    /* renamed from: a */
    public final View m41530a() {
        View view = new View(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) C6514d.m23592a(getContext(), 16.0f), (int) C6514d.m23592a(getContext(), 4.0f));
        view.setLayoutParams(marginLayoutParams);
        view.setBackground(getContext().getResources().getDrawable(C8207R.drawable.em_indicator_selector));
        addView(view);
        int iM23592a = (int) C6514d.m23592a(getContext(), 5.0f);
        marginLayoutParams.setMargins(iM23592a, 0, iM23592a, 0);
        view.requestLayout();
        return view;
    }

    public int getCheckedPosition() {
        return this.f36931b;
    }

    public void setItemChecked(int position) {
        if (position >= this.f36930a.size() || position < 0) {
            return;
        }
        int i11 = this.f36931b;
        if (i11 > -1 && i11 < this.f36930a.size()) {
            this.f36930a.get(this.f36931b).setSelected(false);
        }
        this.f36931b = position;
        this.f36930a.get(position).setSelected(true);
    }

    public EasePageIndicator(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.f36930a = new ArrayList<>();
        this.f36931b = 0;
    }

    public EasePageIndicator(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f36930a = new ArrayList<>();
        this.f36931b = 0;
    }
}
