package p824oq;

import android.graphics.Canvas;
import android.util.Log;
import android.view.View;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.epub.mark.PageMark;
import org.json.JSONException;
import p863pq.C39127c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: oq.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38280k implements InterfaceC38278i {

    /* renamed from: a */
    public C39127c f141207a;

    /* renamed from: b */
    private void m158005b(View view) {
        if (this.f141207a == null) {
            this.f141207a = C39127c.m159293q(view.getContext());
        }
    }

    @Override // p824oq.InterfaceC38278i
    /* renamed from: a */
    public void mo158003a(View view, Canvas canvas, PageMark mark) {
        m158005b(view);
        if (mark.isMarking()) {
            this.f141207a.m159321f(view, canvas, mark);
            this.f141207a.m159324i(canvas);
            this.f141207a.m159319d(canvas);
            return;
        }
        try {
            if (mark.getCount() > 0) {
                if (CReader.get().isShowNote()) {
                    this.f141207a.m159322g(view, canvas, mark);
                    return;
                }
                return;
            }
            this.f141207a.m159320e(view, canvas, mark);
        } catch (JSONException e11) {
            Log.e("EPUB_READER", Log.getStackTraceString(e11));
        }
    }
}
