package com.chaoxing.reader.epub.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DocumentPager extends RecyclerView {

    /* renamed from: a */
    public InterfaceC23697a f88225a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.DocumentPager$a */
    public interface InterfaceC23697a {
        /* renamed from: a */
        void mo95149a(View view);
    }

    public DocumentPager(Context context) {
        super(context);
    }

    public DocumentPager(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public void setOnSizeChangedListener(InterfaceC23697a onSizeChangedListener) {
        this.f88225a = onSizeChangedListener;
    }

    public DocumentPager(Context context, @Nullable AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        InterfaceC23697a interfaceC23697a = this.f88225a;
        if (interfaceC23697a != null) {
            interfaceC23697a.mo95149a(this);
        }
    }
}
