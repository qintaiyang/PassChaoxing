package com.chaoxing.gallery.album.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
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
public class AlbumPreviewBottomBar extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public AlbumPreviewBottomGallery f23712a;

    /* renamed from: b */
    public TextView f23713b;

    /* renamed from: c */
    public CheckBox f23714c;

    /* renamed from: d */
    public Button f23715d;

    /* renamed from: e */
    public InterfaceC7470a f23716e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumPreviewBottomBar$a */
    public interface InterfaceC7470a {
        /* renamed from: a */
        void mo27681a();

        /* renamed from: b */
        void mo27682b();

        /* renamed from: c */
        String mo27683c();

        /* renamed from: d */
        void mo27684d();
    }

    public AlbumPreviewBottomBar(@NonNull Context context) {
        this(context, null);
    }

    public AlbumPreviewBottomBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public final Drawable m27781a(Context context, int i11) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i11);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C6514d.m23592a(context, 4.0f));
        return gradientDrawable;
    }

    public AlbumPreviewBottomGallery getBottomGallery() {
        return this.f23712a;
    }

    public void setAlbumEditable(boolean z11) {
        this.f23713b.setClickable(z11);
        this.f23713b.setTextColor(Color.parseColor(z11 ? "#FFFFFF" : "#333333"));
    }

    public void setAlbumOriginalState(boolean z11) {
        this.f23714c.setChecked(z11);
        InterfaceC7470a interfaceC7470a = this.f23716e;
        String strMo27683c = interfaceC7470a != null ? interfaceC7470a.mo27683c() : "";
        if (C33960f.m137137m(strMo27683c) && this.f23714c.isChecked()) {
            this.f23714c.setText(String.format(getResources().getString(C7441R.string.cx_gallery_original_image_with_size), strMo27683c));
        } else {
            this.f23714c.setText(C7441R.string.cx_gallery_original_image);
        }
    }

    public void setBottomBarCallback(InterfaceC7470a interfaceC7470a) {
        this.f23716e = interfaceC7470a;
    }

    public void setBottomGalleryVisibleState(boolean z11) {
        this.f23712a.setVisibility(z11 ? 0 : 8);
    }

    public void setSelectCount(int i11) {
        if (i11 > 0) {
            this.f23715d.setText(String.format(getResources().getString(C7441R.string.cx_gallery_confirm_with_num), Integer.valueOf(i11)));
        } else {
            this.f23715d.setText(C7441R.string.cx_gallery_confirm);
        }
    }

    public void setSupportChooseOriginal(boolean z11) {
        this.f23714c.setVisibility(z11 ? 0 : 8);
    }

    public AlbumPreviewBottomBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m27782b();
    }

    /* renamed from: b */
    public final void m27782b() {
        View.inflate(getContext(), C7441R.layout.cx_gallery_view_album_preview_bottom_bar, this);
        this.f23712a = (AlbumPreviewBottomGallery) findViewById(C7441R.id.preview_gallery);
        this.f23713b = (TextView) findViewById(C7441R.id.tv_edit);
        this.f23714c = (CheckBox) findViewById(C7441R.id.cb_original);
        this.f23715d = (Button) findViewById(C7441R.id.bt_ok);
        this.f23713b.setOnClickListener(this);
        this.f23714c.setOnClickListener(this);
        this.f23715d.setOnClickListener(this);
        this.f23715d.setBackground(m27781a(getContext(), -16737793));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC7470a interfaceC7470a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f23713b) {
            InterfaceC7470a interfaceC7470a2 = this.f23716e;
            if (interfaceC7470a2 != null) {
                interfaceC7470a2.mo27684d();
            }
        } else if (view == this.f23715d) {
            InterfaceC7470a interfaceC7470a3 = this.f23716e;
            if (interfaceC7470a3 != null) {
                interfaceC7470a3.mo27681a();
            }
        } else if (view == this.f23714c && (interfaceC7470a = this.f23716e) != null) {
            interfaceC7470a.mo27682b();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
