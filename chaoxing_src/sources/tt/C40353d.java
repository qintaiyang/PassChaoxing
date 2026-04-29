package tt;

import android.text.TextUtils;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.model.ClarityItem;
import com.chaoxing.videoplayer.model.SpeedItem;
import com.chaoxing.videoplayer.model.VideoAddress;
import com.chaoxing.videoplayer.model.VideoItem;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tt.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40353d {

    /* renamed from: b */
    public VideoItem f147101b;

    /* renamed from: c */
    public ClarityItem f147102c;

    /* renamed from: d */
    public ClarityItem f147103d;

    /* renamed from: f */
    public SpeedItem f147105f;

    /* renamed from: g */
    public Object f147106g;

    /* renamed from: a */
    public String f147100a = ClarityItem.f95263HD;

    /* renamed from: e */
    public List<SpeedItem> f147104e = new ArrayList();

    public C40353d() {
    }

    /* renamed from: a */
    public String m163930a() {
        ClarityItem clarityItem = this.f147103d;
        return clarityItem == null ? "" : clarityItem.getClarityString();
    }

    /* renamed from: b */
    public ClarityItem m163931b() {
        return this.f147103d;
    }

    /* renamed from: c */
    public ClarityItem m163932c() {
        return this.f147102c;
    }

    /* renamed from: d */
    public Object m163933d() {
        return this.f147106g;
    }

    /* renamed from: e */
    public String m163934e() {
        VideoItem videoItem = this.f147101b;
        return videoItem == null ? "" : videoItem.getObjectId();
    }

    /* renamed from: g */
    public String m163936g() {
        VideoAddress address;
        List<ClarityItem> carityList;
        VideoItem videoItem = this.f147101b;
        if (videoItem == null || (address = videoItem.getAddress()) == null || (carityList = address.getCarityList()) == null || carityList.isEmpty()) {
            return "";
        }
        ClarityItem clarityItemM163935f = m163935f(this.f147100a, carityList);
        this.f147103d = clarityItemM163935f;
        if (clarityItemM163935f == null) {
            this.f147103d = carityList.get(0);
        }
        ClarityItem clarityItem = this.f147103d;
        if (clarityItem != null) {
            this.f147102c = clarityItem;
        }
        return clarityItem == null ? "" : clarityItem.getUrl();
    }

    /* renamed from: h */
    public SpeedItem m163937h() {
        if (this.f147105f == null) {
            this.f147105f = new SpeedItem(C8104e.m30969l().m30979m().getString(C24946R.string.speed_1), 1.0f);
        }
        return this.f147105f;
    }

    /* renamed from: i */
    public List<SpeedItem> m163938i() {
        return this.f147104e;
    }

    /* renamed from: j */
    public VideoItem m163939j() {
        return this.f147101b;
    }

    /* renamed from: k */
    public void m163940k(ClarityItem selectedClarity) {
        ClarityItem clarityItem = this.f147103d;
        if (clarityItem == null) {
            clarityItem = selectedClarity;
        }
        this.f147102c = clarityItem;
        this.f147103d = selectedClarity;
        this.f147100a = selectedClarity.getType();
    }

    /* renamed from: l */
    public void m163941l(SpeedItem speed) {
        this.f147105f = speed;
    }

    /* renamed from: m */
    public void m163942m(String defaultClarity) {
        this.f147100a = defaultClarity;
    }

    /* renamed from: n */
    public void m163943n(Object lineObject) {
        this.f147106g = lineObject;
    }

    /* renamed from: o */
    public void m163944o(List<SpeedItem> speedItems) {
        this.f147104e.clear();
        if (speedItems == null || speedItems.isEmpty()) {
            return;
        }
        this.f147104e.addAll(speedItems);
    }

    /* renamed from: p */
    public void m163945p(VideoItem videoItem) {
        this.f147101b = videoItem;
    }

    /* renamed from: f */
    public final ClarityItem m163935f(String type, List<ClarityItem> clarityItems) {
        for (ClarityItem clarityItem : clarityItems) {
            if (TextUtils.equals(type, clarityItem.getType())) {
                return clarityItem;
            }
        }
        return null;
    }

    public C40353d(VideoItem videoItem) {
        this.f147101b = videoItem;
    }
}
