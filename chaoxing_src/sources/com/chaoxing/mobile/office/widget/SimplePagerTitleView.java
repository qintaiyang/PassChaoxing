package com.chaoxing.mobile.office.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatTextView;
import h80.C33605b;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SimplePagerTitleView extends AppCompatTextView implements InterfaceC33878b {

    /* renamed from: a */
    public int f74326a;

    /* renamed from: b */
    public int f74327b;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        m79947e(context);
    }

    /* renamed from: e */
    private void m79947e(Context context) {
        setGravity(17);
        int iM135900a = C33605b.m135900a(context, 10.0d);
        setPadding(iM135900a, 0, iM135900a, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int index, int totalCount) {
        setTextColor(this.f74327b);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int index, int totalCount) {
        setTextColor(this.f74326a);
    }

    @Override // i80.InterfaceC33878b
    public int getContentLeft() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // i80.InterfaceC33878b
    public int getContentRight() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    public int getNormalColor() {
        return this.f74327b;
    }

    public int getSelectedColor() {
        return this.f74326a;
    }

    public void setNormalColor(int normalColor) {
        this.f74327b = normalColor;
    }

    public void setSelectedColor(int selectedColor) {
        this.f74326a = selectedColor;
    }

    @Override // i80.InterfaceC33878b
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // i80.InterfaceC33878b
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int index, int totalCount, float enterPercent, boolean leftToRight) {
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int index, int totalCount, float leavePercent, boolean leftToRight) {
    }
}
