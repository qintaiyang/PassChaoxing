package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import i80.InterfaceC33878b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CommonPagerTitleView extends FrameLayout implements InterfaceC33878b {

    /* renamed from: a */
    public InterfaceC37943b f140173a;

    /* renamed from: b */
    public InterfaceC37942a f140174b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$a */
    public interface InterfaceC37942a {
        int getContentBottom();

        int getContentLeft();

        int getContentRight();

        int getContentTop();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView$b */
    public interface InterfaceC37943b {
        /* renamed from: a */
        void mo88863a(int i11, int i12, float f11, boolean z11);

        /* renamed from: b */
        void mo88864b(int i11, int i12);

        /* renamed from: c */
        void mo88865c(int i11, int i12);

        /* renamed from: d */
        void mo88866d(int i11, int i12, float f11, boolean z11);
    }

    public void setContentView(View view) {
        m156273e(view, null);
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: a */
    public void mo27499a(int i11, int i12, float f11, boolean z11) {
        InterfaceC37943b interfaceC37943b = this.f140173a;
        if (interfaceC37943b != null) {
            interfaceC37943b.mo88863a(i11, i12, f11, z11);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: b */
    public void mo79948b(int i11, int i12) {
        InterfaceC37943b interfaceC37943b = this.f140173a;
        if (interfaceC37943b != null) {
            interfaceC37943b.mo88864b(i11, i12);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: c */
    public void mo79949c(int i11, int i12) {
        InterfaceC37943b interfaceC37943b = this.f140173a;
        if (interfaceC37943b != null) {
            interfaceC37943b.mo88865c(i11, i12);
        }
    }

    @Override // i80.InterfaceC33880d
    /* renamed from: d */
    public void mo27500d(int i11, int i12, float f11, boolean z11) {
        InterfaceC37943b interfaceC37943b = this.f140173a;
        if (interfaceC37943b != null) {
            interfaceC37943b.mo88866d(i11, i12, f11, z11);
        }
    }

    @Override // i80.InterfaceC33878b
    public int getContentBottom() {
        InterfaceC37942a interfaceC37942a = this.f140174b;
        return interfaceC37942a != null ? interfaceC37942a.getContentBottom() : getBottom();
    }

    @Override // i80.InterfaceC33878b
    public int getContentLeft() {
        InterfaceC37942a interfaceC37942a = this.f140174b;
        return interfaceC37942a != null ? interfaceC37942a.getContentLeft() : getLeft();
    }

    public InterfaceC37942a getContentPositionDataProvider() {
        return this.f140174b;
    }

    @Override // i80.InterfaceC33878b
    public int getContentRight() {
        InterfaceC37942a interfaceC37942a = this.f140174b;
        return interfaceC37942a != null ? interfaceC37942a.getContentRight() : getRight();
    }

    @Override // i80.InterfaceC33878b
    public int getContentTop() {
        InterfaceC37942a interfaceC37942a = this.f140174b;
        return interfaceC37942a != null ? interfaceC37942a.getContentTop() : getTop();
    }

    public InterfaceC37943b getOnPagerTitleChangeListener() {
        return this.f140173a;
    }

    public void setContentPositionDataProvider(InterfaceC37942a interfaceC37942a) {
        this.f140174b = interfaceC37942a;
    }

    public void setContentView(int i11) {
        m156273e(LayoutInflater.from(getContext()).inflate(i11, (ViewGroup) null), null);
    }

    public void setOnPagerTitleChangeListener(InterfaceC37943b interfaceC37943b) {
        this.f140173a = interfaceC37943b;
    }

    public CommonPagerTitleView(Context context) {
        super(context);
    }

    /* renamed from: e */
    public void m156273e(View view, FrameLayout.LayoutParams layoutParams) {
        removeAllViews();
        if (view != null) {
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -1);
            }
            addView(view, layoutParams);
        }
    }
}
