package com.chaoxing.gallery;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.chaoxing.gallery.album.AlbumActivity;
import com.chaoxing.gallery.internal.AlbumOptions;
import com.chaoxing.gallery.internal.C7482a;
import com.chaoxing.gallery.internal.TransferData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import p602gc.C33331a;
import p602gc.InterfaceC33332b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AlbumSelector {

    /* renamed from: c */
    public static final String f23588c = "selected_result";

    /* renamed from: d */
    public static final int f23589d = 0;

    /* renamed from: e */
    public static final int f23590e = 1;

    /* renamed from: f */
    public static final int f23591f = 2;

    /* renamed from: a */
    public final AlbumOptions f23592a;

    /* renamed from: b */
    public final C7482a f23593b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UriMode {
        MEDIA,
        FILE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.gallery.AlbumSelector$b */
    public static class C7438b {

        /* renamed from: a */
        public int f23594a;

        /* renamed from: b */
        public boolean f23595b;

        /* renamed from: c */
        public int f23596c;

        /* renamed from: d */
        public int f23597d;

        /* renamed from: e */
        public boolean f23598e;

        /* renamed from: f */
        public ImageType[] f23599f;

        /* renamed from: g */
        public CropConfig f23600g;

        /* renamed from: h */
        public VideoConfig f23601h;

        /* renamed from: i */
        public List<Uri> f23602i;

        /* renamed from: j */
        public InterfaceC33332b f23603j;

        /* renamed from: k */
        public UriMode f23604k;

        public C7438b() {
            this.f23594a = 0;
            this.f23597d = -1;
        }

        /* renamed from: a */
        public C7438b m27598a(CropConfig cropConfig) {
            this.f23600g = cropConfig;
            return this;
        }

        /* renamed from: b */
        public C7438b m27599b(ImageType... imageTypeArr) {
            this.f23599f = imageTypeArr;
            return this;
        }

        /* renamed from: c */
        public C7438b m27600c(InterfaceC33332b interfaceC33332b) {
            this.f23603j = interfaceC33332b;
            return this;
        }

        /* renamed from: d */
        public C7438b m27601d(int i11) {
            this.f23594a = i11;
            return this;
        }

        /* renamed from: e */
        public C7438b m27602e(int i11) {
            this.f23597d = i11;
            return this;
        }

        /* renamed from: f */
        public C7438b m27603f(List<Uri> list) {
            this.f23602i = list;
            return this;
        }

        /* renamed from: g */
        public C7438b m27604g(int i11) {
            this.f23596c = i11;
            return this;
        }

        /* renamed from: h */
        public C7438b m27605h(boolean z11) {
            this.f23598e = z11;
            return this;
        }

        /* renamed from: i */
        public C7438b m27606i(UriMode uriMode) {
            this.f23604k = uriMode;
            return this;
        }

        /* renamed from: j */
        public C7438b m27607j(boolean z11) {
            this.f23595b = z11;
            return this;
        }

        /* renamed from: k */
        public C7438b m27608k(VideoConfig videoConfig) {
            this.f23601h = videoConfig;
            return this;
        }

        /* renamed from: l */
        public void m27609l(AppCompatActivity appCompatActivity, int i11) {
            new AlbumSelector(this).m27596f(appCompatActivity, i11);
        }

        /* renamed from: m */
        public void m27610m(Fragment fragment, int i11) {
            new AlbumSelector(this).m27597g(fragment, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.gallery.AlbumSelector$c */
    public @interface InterfaceC7439c {
    }

    public AlbumSelector(C7438b c7438b) {
        AlbumOptions albumOptions = new AlbumOptions();
        this.f23592a = albumOptions;
        C7482a c7482a = new C7482a();
        this.f23593b = c7482a;
        albumOptions.selectMode = c7438b.f23594a;
        albumOptions.useCamera = c7438b.f23595b;
        albumOptions.selectedMaxCount = c7438b.f23596c;
        albumOptions.selectedImageMaxCount = c7438b.f23597d;
        albumOptions.supportChooseOriginal = c7438b.f23598e;
        albumOptions.cropConfig = c7438b.f23600g;
        VideoConfig videoConfig = c7438b.f23601h;
        albumOptions.videoConfig = videoConfig == null ? VideoConfig.create(true) : videoConfig;
        albumOptions.uriMode = c7438b.f23604k != UriMode.MEDIA ? 0 : 1;
        ImageType[] imageTypeArr = c7438b.f23599f;
        if (imageTypeArr != null) {
            albumOptions.imageTypes = m27594d(imageTypeArr);
        }
        c7482a.m27843b(c7438b.f23602i);
        InterfaceC33332b interfaceC33332b = c7438b.f23603j;
        c7482a.f23792b = interfaceC33332b == null ? new C33331a() : interfaceC33332b;
    }

    /* renamed from: c */
    public static C7438b m27593c() {
        return new C7438b();
    }

    /* renamed from: d */
    public static List<String> m27594d(ImageType[] imageTypeArr) {
        ArrayList arrayList = new ArrayList();
        for (ImageType imageType : imageTypeArr) {
            if (imageType == ImageType.jpeg) {
                arrayList.add("jpg");
            }
            arrayList.add(imageType.value);
        }
        return arrayList;
    }

    @NonNull
    /* renamed from: e */
    public static AlbumResult m27595e(Intent intent) {
        if (intent != null) {
            Parcelable parcelableExtra = intent.getParcelableExtra(f23588c);
            if (parcelableExtra instanceof AlbumResult) {
                return (AlbumResult) parcelableExtra;
            }
        }
        AlbumResult albumResult = new AlbumResult();
        albumResult.setSelectedList(new ArrayList());
        return albumResult;
    }

    /* renamed from: f */
    public final void m27596f(AppCompatActivity appCompatActivity, int i11) {
        AlbumActivity.m27620O5(appCompatActivity, this.f23592a, TransferData.m27837c(appCompatActivity, this.f23593b).m27841g(), i11);
    }

    /* renamed from: g */
    public final void m27597g(Fragment fragment, int i11) {
        AlbumActivity.m27621P5(fragment, this.f23592a, TransferData.m27837c(fragment, this.f23593b).m27841g(), i11);
    }
}
