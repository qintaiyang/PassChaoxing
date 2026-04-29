package p1165zq;

import android.graphics.RectF;
import java.util.List;
import p1095xq.AbstractC41454a;
import p1131yq.C41755b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zq.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41972e {
    /* renamed from: a */
    void mo96557a(AbstractC41454a note);

    /* renamed from: b */
    void mo96558b(AbstractC41454a note);

    /* renamed from: c */
    void mo96559c(AbstractC41454a note);

    /* renamed from: d */
    void mo96560d(int position, List<AbstractC41454a> notes);

    /* renamed from: e */
    void mo96561e(float pivotX, float pivotY);

    /* renamed from: f */
    void mo96562f();

    /* renamed from: g */
    float mo96563g(float touchX);

    RectF getLimitRectF();

    /* renamed from: h */
    float mo96564h(float touchY);

    /* renamed from: i */
    void mo96565i(float transX, float transY);

    void reset();

    void setConfig(C41755b config);

    void setNoteScale(float scale);
}
