package com.chaoxing.gallery.album.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.gallery.C7441R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumBottomBar extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public Button f23701a;

    /* renamed from: b */
    public CheckBox f23702b;

    /* renamed from: c */
    public Button f23703c;

    /* renamed from: d */
    public InterfaceC7469a f23704d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumBottomBar$a */
    public interface InterfaceC7469a {
        /* renamed from: a */
        void mo27661a();

        /* renamed from: b */
        void mo27662b();

        /* renamed from: c */
        void mo27663c();

        /* renamed from: d */
        String mo27664d();
    }

    public AlbumBottomBar(@NonNull Context context) {
        this(context, null);
    }

    public void setSelectCount(int i11) {
        if (i11 > 0) {
            this.f23701a.setClickable(true);
            this.f23701a.setTextColor(-13421773);
            this.f23703c.setClickable(true);
            this.f23703c.setText(String.format(getResources().getString(C7441R.string.cx_gallery_complete_with_num), Integer.valueOf(i11)));
            this.f23703c.setTextColor(-1);
            this.f23703c.setBackground(m27772a(getContext(), -16737793));
            this.f23702b.setTextColor(-13421773);
            return;
        }
        this.f23701a.setClickable(false);
        this.f23701a.setTextColor(-3355444);
        this.f23703c.setClickable(false);
        this.f23703c.setText(C7441R.string.cx_gallery_complete);
        this.f23703c.setTextColor(-3355444);
        this.f23703c.setBackground(m27772a(getContext(), -1446932));
        this.f23702b.setTextColor(-13421773);
        this.f23702b.setText(C7441R.string.cx_gallery_original_image);
    }

    public AlbumBottomBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final Drawable m27772a(Context context, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i11);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(context, 4.0f));
        return gradientDrawable;
    }

    public void setAlbumBottomBarCallback(InterfaceC7469a interfaceC7469a) {
        this.f23704d = interfaceC7469a;
    }

    public void setOriginalState(boolean z11) {
        this.f23702b.setChecked(z11);
        InterfaceC7469a interfaceC7469a = this.f23704d;
        String strMo27664d = interfaceC7469a != null ? interfaceC7469a.mo27664d() : "";
        if (C33960f.m137137m(strMo27664d) && this.f23702b.isChecked()) {
            this.f23702b.setText(String.format(getResources().getString(C7441R.string.cx_gallery_original_image_with_size), strMo27664d));
        } else {
            this.f23702b.setText(C7441R.string.cx_gallery_original_image);
        }
    }

    public void setSupportChooseOriginal(boolean z11) {
        this.f23702b.setVisibility(z11 ? 0 : 8);
    }

    public AlbumBottomBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m27773b();
    }

    /* renamed from: b */
    public final void m27773b() {
        View.inflate(getContext(), C7441R.layout.cx_gallery_view_album_bottom_bar, this);
        this.f23701a = (Button) findViewById(C7441R.id.bt_preview);
        this.f23702b = (CheckBox) findViewById(C7441R.id.cb_original);
        this.f23703c = (Button) findViewById(C7441R.id.bt_ok);
        this.f23701a.setOnClickListener(this);
        this.f23703c.setOnClickListener(this);
        this.f23702b.setOnClickListener(this);
        setSelectCount(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC7469a interfaceC7469a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f23701a) {
            InterfaceC7469a interfaceC7469a2 = this.f23704d;
            if (interfaceC7469a2 != null) {
                interfaceC7469a2.mo27663c();
            }
        } else if (view == this.f23703c) {
            InterfaceC7469a interfaceC7469a3 = this.f23704d;
            if (interfaceC7469a3 != null) {
                interfaceC7469a3.mo27661a();
            }
        } else if (view == this.f23702b && (interfaceC7469a = this.f23704d) != null) {
            interfaceC7469a.mo27662b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
