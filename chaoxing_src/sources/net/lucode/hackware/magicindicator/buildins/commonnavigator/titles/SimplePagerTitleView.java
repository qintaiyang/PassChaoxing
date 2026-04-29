package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import h80.C33605b;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SimplePagerTitleView extends TextView implements InterfaceC33878b {

    /* renamed from: a */
    public int f140175a;

    /* renamed from: b */
    public int f140176b;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        m156274e(context);
    }

    /* renamed from: e */
    private void m156274e(Context context) {
        setGravity(17);
        int iM135900a = C33605b.m135900a(context, 10.0d);
        setPadding(iM135900a, 0, iM135900a, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    /* renamed from: b */
    public void mo79948b(int i11, int i12) {
        setTextColor(this.f140176b);
    }

    /* renamed from: c */
    public void mo79949c(int i11, int i12) {
        setTextColor(this.f140175a);
    }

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
        return this.f140176b;
    }

    public int getSelectedColor() {
        return this.f140175a;
    }

    public void setNormalColor(int i11) {
        this.f140176b = i11;
    }

    public void setSelectedColor(int i11) {
        this.f140175a = i11;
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

    /* renamed from: a */
    public void mo27499a(int i11, int i12, float f11, boolean z11) {
    }

    /* renamed from: d */
    public void mo27500d(int i11, int i12, float f11, boolean z11) {
    }
}
