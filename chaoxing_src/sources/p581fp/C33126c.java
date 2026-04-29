package p581fp;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a;
import com.chaoxing.imageeditlibrary.watermark.bean.WaterMarkUploadResult;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkData;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33126c implements InterfaceC7576a {
    @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a
    /* renamed from: d */
    public LiveData<DataModel> mo28411d(LifecycleOwner owner, WatermarkData watermarkData) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C33128e.m134511c().m134512b(m134509g(watermarkData)), new Observer() { // from class: fp.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C33126c.m134508f(mediatorLiveData, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: g */
    public final Map<String, Object> m134509g(WatermarkData data) {
        HashMap map = new HashMap();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("resId", data.getResId());
        map.put("objectId", data.getObjectId());
        map.put("tiled", Integer.valueOf(data.getTiled()));
        map.put("opacity", Float.valueOf(data.getOpacity()));
        if (data.isImageMark()) {
            map.put("imgObjectId", data.getMarkObjectId());
            map.put("scale", Float.valueOf(data.getScale()));
        } else {
            map.put("content", data.getContent());
            map.put("fontsize", Integer.valueOf(data.getFontsize()));
            map.put("fontColor", data.getFontColor());
            if (C33960f.m137137m(data.getFontfamily())) {
                map.put("fontfamily", data.getFontfamily());
            }
        }
        map.put("rotation", Integer.valueOf(data.getRotation()));
        map.put("pos", data.getPos());
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static /* synthetic */ void m134508f(MediatorLiveData mediatorLiveData, C32518b c32518b) {
        if (c32518b.m132375f()) {
            return;
        }
        mediatorLiveData.postValue((DataModel) c32518b.f125855c);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a
    /* renamed from: a */
    public void mo28408a(Activity activity, int requestCode) {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27606i(AlbumSelector.UriMode.MEDIA).m27609l((AppCompatActivity) activity, requestCode);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a
    /* renamed from: b */
    public LiveData<WaterMarkUploadResult> mo28409b(LifecycleOwner owner, File file) {
        return C33128e.m134511c().m134514e(owner, file);
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a
    /* renamed from: c */
    public LiveData<C32518b<DataModel<WatermarkFontData>>> mo28410c() {
        return C33128e.m134511c().m134513d(AccountManager.m97946E().m97969F().getPuid());
    }

    @Override // com.chaoxing.imageeditlibrary.watermark.InterfaceC7576a
    /* renamed from: e */
    public Uri mo28412e(Intent data) {
        AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
        if (!albumResultM27595e.getSelectedList().isEmpty()) {
            return albumResultM27595e.getSelectedList().get(0);
        }
        return null;
    }
}
