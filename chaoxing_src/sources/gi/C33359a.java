package gi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.imagecompare.model.ImageItem;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33359a {

    /* renamed from: d */
    public static final int f127938d = 9;

    /* renamed from: a */
    public C40279a f127939a;

    /* renamed from: b */
    public int f127940b;

    /* renamed from: c */
    public int f127941c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gi.a$a */
    public class a implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ BaseActivity f127942a;

        /* renamed from: b */
        public final /* synthetic */ int f127943b;

        /* renamed from: c */
        public final /* synthetic */ int f127944c;

        /* renamed from: d */
        public final /* synthetic */ Observer f127945d;

        public a(final BaseActivity val$context, final int val$cameraRequest, final int val$galleryRequest, final Observer val$cloudObserver) {
            this.f127942a = val$context;
            this.f127943b = val$cameraRequest;
            this.f127944c = val$galleryRequest;
            this.f127945d = val$cloudObserver;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, this.f127942a.getString(C8207R.string.take_photo))) {
                C33359a.this.m135199f(this.f127942a, this.f127943b);
                return;
            }
            if (C26117w.m106852d(item, this.f127942a.getString(C8207R.string.local_file_upload))) {
                C33359a.this.m135196b(this.f127942a, this.f127944c);
            } else if (C26117w.m106852d(item, this.f127942a.getString(C8207R.string.choose_from_cloud))) {
                C33359a c33359a = C33359a.this;
                BaseActivity baseActivity = this.f127942a;
                c33359a.m135195a(baseActivity, baseActivity, this.f127945d);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gi.a$b */
    public class b implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f127947a;

        public b(final MutableLiveData val$liveData) {
            this.f127947a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object instanceof List) {
                List<JSONObject> list = (List) object;
                try {
                    ArrayList arrayList = new ArrayList();
                    for (JSONObject jSONObject : list) {
                        ImageItem imageItem = new ImageItem();
                        imageItem.setImageUrl(jSONObject.getString("imgUrl"));
                        arrayList.add(imageItem);
                    }
                    this.f127947a.setValue(arrayList);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: c */
    public static C33359a m135194c() {
        return new C33359a();
    }

    /* renamed from: a */
    public void m135195a(Context context, LifecycleOwner owner, Observer observer) {
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setMaxCount(9);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setFilterType(CloudFragment.Category.image.name());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(context, cloudSelectRules).observe(owner, observer);
    }

    /* renamed from: d */
    public C33359a m135197d(BaseActivity context, int cameraRequest, int galleryRequest, Observer cloudObserver) {
        this.f127940b = cameraRequest;
        this.f127941c = galleryRequest;
        List<String> listAsList = Arrays.asList(context.getResources().getStringArray(C8207R.array.image_compare_menu));
        C40279a c40279a = new C40279a();
        this.f127939a = c40279a;
        c40279a.m163559i(context, listAsList);
        this.f127939a.m163574x(new a(context, cameraRequest, galleryRequest, cloudObserver));
        return this;
    }

    /* renamed from: e */
    public LiveData<List<ImageItem>> m135198e(FragmentActivity context, int requestCode, int resultCode, Intent data) {
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        MutableLiveData<List<ImageItem>> mutableLiveData = new MutableLiveData<>();
        if (requestCode == this.f127940b) {
            if (data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                m135201h(context, mutableLiveData, imageUris);
                return mutableLiveData;
            }
        } else if (requestCode == this.f127941c && resultCode == -1) {
            m135201h(context, mutableLiveData, AlbumSelector.m27595e(data).getSelectedList());
        }
        return mutableLiveData;
    }

    /* renamed from: f */
    public void m135199f(Activity activity, int requestCode) {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(1);
        if (VoiceCallManager.m32820i0()) {
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(activity, c13697b.m52626a(), requestCode);
    }

    /* renamed from: g */
    public void m135200g(View view) {
        this.f127939a.m163576z(view);
    }

    /* renamed from: b */
    public void m135196b(Activity activity, int requestCode) {
        AlbumSelector.m27593c().m27601d(0).m27604g(9).m27605h(true).m27606i(AlbumSelector.UriMode.MEDIA).m27609l((AppCompatActivity) activity, requestCode);
    }

    /* renamed from: h */
    public final void m135201h(LifecycleOwner owner, MutableLiveData<List<ImageItem>> liveData, List<Uri> imageList) {
        C10808c.m41099q().m41108l(owner, imageList, new b(liveData));
    }
}
