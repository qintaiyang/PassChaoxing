package p1170zv;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import com.fanzhou.refresh.PullToRefreshBase;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41993b<V extends View> implements PullToRefreshBase.InterfaceC25856f<V> {

    /* renamed from: a */
    public final Context f152568a;

    /* renamed from: b */
    public final HashMap<PullToRefreshBase.State, Integer> f152569b = new HashMap<>();

    /* renamed from: c */
    public MediaPlayer f152570c;

    @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25856f
    /* renamed from: a */
    public final void mo105674a(PullToRefreshBase<V> refreshView, PullToRefreshBase.State event, PullToRefreshBase.Mode direction) throws IllegalStateException {
        Integer num = this.f152569b.get(event);
        if (num != null) {
            m170044e(num.intValue());
        }
    }

    /* renamed from: b */
    public void m170041b(PullToRefreshBase.State event, int resId) {
        this.f152569b.put(event, Integer.valueOf(resId));
    }

    /* renamed from: c */
    public void m170042c() {
        this.f152569b.clear();
    }

    /* renamed from: d */
    public MediaPlayer m170043d() {
        return this.f152570c;
    }

    /* renamed from: e */
    public final void m170044e(int resId) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.f152570c;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.f152570c.release();
        }
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.f152568a, resId);
        this.f152570c = mediaPlayerCreate;
        if (mediaPlayerCreate != null) {
            mediaPlayerCreate.start();
        }
    }

    public C41993b(Context context) {
        this.f152568a = context;
    }
}
