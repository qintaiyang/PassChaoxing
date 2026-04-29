package p1165zq;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import com.chaoxing.reader.pdz.booknote.widget.NoteSubView;
import java.util.List;
import p1131yq.C41757d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zq.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41968a {
    /* renamed from: a */
    InterfaceC41969b mo167794a();

    /* renamed from: b */
    void mo167795b();

    /* renamed from: c */
    void mo167796c();

    /* renamed from: d */
    void mo167797d(NoteSubView view);

    void draw(Canvas canvas);

    /* renamed from: e */
    C41757d mo167798e();

    /* renamed from: f */
    List<PointF> mo167799f();

    /* renamed from: g */
    void mo167800g(float size);

    Bitmap getBitmap();

    String getContent();

    Path getPath();

    float getSize();

    /* renamed from: i */
    void mo167802i(InterfaceC41969b color);

    /* renamed from: j */
    void mo167803j();

    /* renamed from: k */
    void mo167804k(String time);

    /* renamed from: l */
    void mo167805l(InterfaceC41970c pen);

    /* renamed from: n */
    void mo167819n(float dx2, float dy2);

    /* renamed from: o */
    void mo167807o(Path path);

    /* renamed from: p */
    Rect mo167808p();

    /* renamed from: q */
    float mo167809q(float y11);

    /* renamed from: r */
    String mo167810r();

    void refresh();

    /* renamed from: s */
    float mo167811s(float x11);

    void setContent(String str);

    /* renamed from: t */
    InterfaceC41970c mo167812t();

    /* renamed from: u */
    void mo167813u(float dx2, float dy2);

    /* renamed from: v */
    void mo167814v(Bitmap bitmap);
}
