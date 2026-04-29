package com.chaoxing.study.screencast.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.study.screencast.C24748c;
import com.chaoxing.study.screencast.C24781d;
import com.chaoxing.study.screencast.C24782e;
import com.chaoxing.study.screencast.view.RockerView;
import com.chaoxing.study.screencast.view.ScreenCastImageDragView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ScreenCastImageController extends FrameLayout {

    /* renamed from: a */
    public ScreenCastImageDragView f94291a;

    /* renamed from: b */
    public RockerView f94292b;

    /* renamed from: c */
    public InterfaceC24796b f94293c;

    /* renamed from: d */
    public RockerView.InterfaceC24786d f94294d;

    /* renamed from: e */
    public int f94295e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastImageController$a */
    public class C24795a implements ScreenCastImageDragView.InterfaceC24798b {

        /* renamed from: a */
        public final /* synthetic */ boolean f94296a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.study.screencast.view.ScreenCastImageController$a$a */
        public class a implements C24748c.b {

            /* renamed from: a */
            public final /* synthetic */ int f94298a;

            public a(int i11) {
                this.f94298a = i11;
            }

            @Override // com.chaoxing.study.screencast.C24748c.b
            /* renamed from: a */
            public void mo101157a(int i11) {
                int i12 = this.f94298a;
                if (i12 == 1) {
                    if (ScreenCastImageController.this.f94293c != null) {
                        ScreenCastImageController.this.f94293c.mo60177a(2);
                        return;
                    }
                    return;
                }
                if (i12 == 2) {
                    if (ScreenCastImageController.this.f94293c != null) {
                        ScreenCastImageController.this.f94293c.mo60179c(2);
                        return;
                    }
                    return;
                }
                if (i12 == 3) {
                    if (ScreenCastImageController.this.f94293c != null) {
                        ScreenCastImageController.this.f94293c.mo60180d();
                    }
                    if (ScreenCastImageController.this.f94292b.getVisibility() == 8) {
                        ScreenCastImageController.this.f94292b.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (i12 == 4) {
                    if (ScreenCastImageController.this.f94293c != null) {
                        ScreenCastImageController.this.f94293c.mo60182f();
                    }
                    if (ScreenCastImageController.this.f94292b.getVisibility() == 8) {
                        ScreenCastImageController.this.f94292b.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (i12 == 5) {
                    if (ScreenCastImageController.this.f94293c != null) {
                        ScreenCastImageController.this.f94293c.mo60181e();
                    }
                } else {
                    if (i12 != 6 || ScreenCastImageController.this.f94293c == null) {
                        return;
                    }
                    ScreenCastImageController.this.f94293c.mo60178b();
                }
            }
        }

        public C24795a(boolean z11) {
            this.f94296a = z11;
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageDragView.InterfaceC24798b
        /* renamed from: a */
        public void mo101392a(int i11) {
            if (i11 == 1) {
                if (this.f94296a) {
                    C24782e.m101318c(ScreenCastImageController.this.getContext(), 50L);
                }
                if (ScreenCastImageController.this.f94293c != null) {
                    ScreenCastImageController.this.f94293c.mo60177a(1);
                    C6518a.m23606k(ScreenCastImageController.this.getContext(), "长按启用激光笔").m23623s();
                    return;
                }
                return;
            }
            if (i11 == 2) {
                if (this.f94296a) {
                    C24782e.m101318c(ScreenCastImageController.this.getContext(), 50L);
                }
                if (ScreenCastImageController.this.f94293c != null) {
                    ScreenCastImageController.this.f94293c.mo60179c(1);
                    C6518a.m23606k(ScreenCastImageController.this.getContext(), "长按启用聚光灯").m23623s();
                    return;
                }
                return;
            }
            if (i11 == 3) {
                if (ScreenCastImageController.this.f94293c != null) {
                    ScreenCastImageController.m101384c(ScreenCastImageController.this);
                    ScreenCastImageController.this.f94293c.mo60180d();
                }
                if (ScreenCastImageController.this.f94292b.getVisibility() != 8 || ScreenCastImageController.this.f94295e <= 0) {
                    return;
                }
                ScreenCastImageController.this.f94292b.setVisibility(0);
                return;
            }
            if (i11 == 4) {
                if (ScreenCastImageController.this.f94293c != null) {
                    ScreenCastImageController.m101385d(ScreenCastImageController.this);
                    ScreenCastImageController.this.f94293c.mo60182f();
                }
                if (ScreenCastImageController.this.f94295e <= 0) {
                    ScreenCastImageController.this.f94292b.setVisibility(8);
                    return;
                }
                return;
            }
            if (i11 == 5) {
                if (ScreenCastImageController.this.f94293c != null) {
                    ScreenCastImageController.this.f94293c.mo60181e();
                }
            } else {
                if (i11 != 6 || ScreenCastImageController.this.f94293c == null) {
                    return;
                }
                ScreenCastImageController.this.f94293c.mo60178b();
            }
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageDragView.InterfaceC24798b
        /* renamed from: b */
        public void mo101393b(int i11) {
            if (this.f94296a) {
                C24782e.m101318c(ScreenCastImageController.this.getContext(), 50L);
            }
            C24748c.m101152e().m101154g(new a(i11));
            C24748c.m101152e().m101155h();
        }

        @Override // com.chaoxing.study.screencast.view.ScreenCastImageDragView.InterfaceC24798b
        public void onRelease() {
            C24748c.m101152e().m101156i();
            if (ScreenCastImageController.this.f94293c != null) {
                ScreenCastImageController.this.f94293c.mo60183t();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.view.ScreenCastImageController$b */
    public interface InterfaceC24796b {
        /* renamed from: a */
        void mo60177a(int i11);

        /* renamed from: b */
        void mo60178b();

        /* renamed from: c */
        void mo60179c(int i11);

        /* renamed from: d */
        void mo60180d();

        /* renamed from: e */
        void mo60181e();

        /* renamed from: f */
        void mo60182f();

        /* renamed from: t */
        void mo60183t();
    }

    public ScreenCastImageController(@NonNull Context context) {
        this(context, null);
    }

    public ScreenCastImageController(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static /* synthetic */ int m101384c(ScreenCastImageController screenCastImageController) {
        int i11 = screenCastImageController.f94295e;
        screenCastImageController.f94295e = i11 + 1;
        return i11;
    }

    /* renamed from: d */
    public static /* synthetic */ int m101385d(ScreenCastImageController screenCastImageController) {
        int i11 = screenCastImageController.f94295e;
        screenCastImageController.f94295e = i11 - 1;
        return i11;
    }

    public RockerView getRockerView() {
        return this.f94292b;
    }

    /* renamed from: h */
    public void m101389h() {
        this.f94291a.m101412s();
    }

    /* renamed from: i */
    public void m101390i(int i11) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f94291a.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.bottomMargin = i11;
            this.f94291a.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: j */
    public void m101391j() {
        this.f94291a.m101413t();
    }

    public void setCompare(boolean z11) {
        this.f94291a.setCompare(z11);
    }

    public void setOnOptionListener(InterfaceC24796b interfaceC24796b) {
        this.f94293c = interfaceC24796b;
    }

    public void setOnShakeListener(RockerView.InterfaceC24786d interfaceC24786d) {
        this.f94294d = interfaceC24786d;
        RockerView rockerView = this.f94292b;
        if (rockerView != null) {
            rockerView.m101333l(RockerView.DirectionMode.DIRECTION_8, interfaceC24786d);
        }
    }

    public void setPreview(boolean z11) {
        this.f94291a.setPreview(z11);
    }

    public ScreenCastImageController(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m101387f(context);
    }

    /* renamed from: f */
    public final void m101387f(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(C8175R.layout.study_screencast_image_controller, (ViewGroup) this, true);
        this.f94291a = (ScreenCastImageDragView) viewInflate.findViewById(C8175R.id.screen_cast_image_control);
        this.f94292b = (RockerView) viewInflate.findViewById(C8175R.id.rocker_view);
        m101388g();
    }

    /* renamed from: g */
    public final void m101388g() {
        this.f94291a.setOnTouchListener(new C24795a(C24781d.m101314a(getContext())));
    }
}
