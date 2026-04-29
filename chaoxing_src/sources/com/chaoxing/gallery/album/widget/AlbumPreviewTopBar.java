package com.chaoxing.gallery.album.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.gallery.C7441R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumPreviewTopBar extends FrameLayout implements View.OnClickListener {

    /* renamed from: a */
    public RelativeLayout f23725a;

    /* renamed from: b */
    public ImageView f23726b;

    /* renamed from: c */
    public View f23727c;

    /* renamed from: d */
    public CheckBox f23728d;

    /* renamed from: e */
    public TextView f23729e;

    /* renamed from: f */
    public InterfaceC7474a f23730f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.album.widget.AlbumPreviewTopBar$a */
    public interface InterfaceC7474a {
        /* renamed from: a */
        void mo27686a();

        /* renamed from: b */
        void mo27687b();
    }

    public AlbumPreviewTopBar(@NonNull Context context) {
        this(context, null);
    }

    public AlbumPreviewTopBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public View getContentView() {
        return this.f23725a;
    }

    public void setAlbumSelectedState(boolean z11) {
        this.f23728d.setChecked(z11);
    }

    public void setTopBarCallback(InterfaceC7474a interfaceC7474a) {
        this.f23730f = interfaceC7474a;
    }

    public AlbumPreviewTopBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m27791a();
    }

    /* renamed from: a */
    public final void m27791a() {
        View.inflate(getContext(), C7441R.layout.cx_gallery_view_album_preview_top_bar, this);
        this.f23725a = (RelativeLayout) findViewById(C7441R.id.rl_content);
        this.f23726b = (ImageView) findViewById(C7441R.id.iv_left);
        this.f23727c = findViewById(C7441R.id.rl_select_container);
        this.f23728d = (CheckBox) findViewById(C7441R.id.cb_select);
        this.f23729e = (TextView) findViewById(C7441R.id.tv_select_num);
        this.f23726b.setOnClickListener(this);
        this.f23728d.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC7474a interfaceC7474a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f23726b) {
            InterfaceC7474a interfaceC7474a2 = this.f23730f;
            if (interfaceC7474a2 != null) {
                interfaceC7474a2.mo27687b();
            }
        } else if (view == this.f23728d && (interfaceC7474a = this.f23730f) != null) {
            interfaceC7474a.mo27686a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
