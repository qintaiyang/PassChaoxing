package com.chaoxing.mobile.user.settings;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.user.settings.FreezeSettingsViewModel;
import com.chaoxing.study.account.AccountManager;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import p1093xo.C41447d;
import p678j9.C35109t;
import p946s9.C40035a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FreezeSettingsViewModel extends AndroidViewModel {

    /* renamed from: g */
    public static final int f83999g = 9;

    /* renamed from: a */
    public FreezeSettingsParams f84000a;

    /* renamed from: b */
    public final MutableLiveData<Integer> f84001b;

    /* renamed from: c */
    public final MutableLiveData<List<Uri>> f84002c;

    /* renamed from: d */
    public final MutableLiveData<String> f84003d;

    /* renamed from: e */
    public final LiveData<Boolean> f84004e;

    /* renamed from: f */
    public final MutableLiveData<Boolean> f84005f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.user.settings.FreezeSettingsViewModel$a */
    public class C22738a extends LiveData<RequestBody> {

        /* renamed from: a */
        public final AtomicBoolean f84006a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ MultipartBody.Builder f84007b;

        /* renamed from: c */
        public final /* synthetic */ List f84008c;

        public C22738a(final MultipartBody.Builder val$builder, final List val$images) {
            this.f84007b = val$builder;
            this.f84008c = val$images;
        }

        /* renamed from: a */
        public static /* synthetic */ void m91131a(C22738a c22738a, MultipartBody.Builder builder, List list) throws IOException {
            FreezeSettingsViewModel.this.m91123f(builder, list);
            c22738a.postValue(builder.build());
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f84006a.compareAndSet(false, true)) {
                final MultipartBody.Builder builder = this.f84007b;
                final List list = this.f84008c;
                new Thread(new Runnable() { // from class: yo.r
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        FreezeSettingsViewModel.C22738a.m91131a(this.f151339a, builder, list);
                    }
                }).start();
            }
        }
    }

    /* renamed from: f */
    public final void m91123f(MultipartBody.Builder builder, List<Uri> images) throws IOException {
        for (int i11 = 0; i11 < images.size(); i11++) {
            Uri uri = images.get(i11);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C40035a.m162731c(getApplication(), uri, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            builder.addFormDataPart("image" + i11, "image" + i11 + C19747o.f72588d, RequestBody.create(byteArray, MediaType.parse("image/jpeg")));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Boolean m91120c(FreezeSettingsViewModel freezeSettingsViewModel, Boolean bool) {
        boolean z11;
        Integer value = freezeSettingsViewModel.f84001b.getValue();
        Objects.requireNonNull(value);
        if (value.intValue() != -1) {
            List<Uri> value2 = freezeSettingsViewModel.f84002c.getValue();
            Objects.requireNonNull(value2);
            z11 = !value2.isEmpty();
        }
        return Boolean.valueOf(z11);
    }

    /* renamed from: e */
    public void m91122e(Uri... uris) {
        List<Uri> value = this.f84002c.getValue();
        Objects.requireNonNull(value);
        List<Uri> list = value;
        int length = uris.length + list.size();
        if (length > 9) {
            uris = (Uri[]) Arrays.copyOf(uris, uris.length - (length - 9));
        }
        list.addAll(Arrays.asList(uris));
        this.f84002c.setValue(list);
    }

    @NonNull
    /* renamed from: g */
    public final LiveData<RequestBody> m91124g() {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        builder.addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid());
        builder.addFormDataPart("fpuid", this.f84000a.puid);
        builder.addFormDataPart("sign_ban", "1");
        String[] strArrM91125h = m91125h(getApplication());
        Integer value = this.f84001b.getValue();
        Objects.requireNonNull(value);
        String str = strArrM91125h[value.intValue()];
        builder.addFormDataPart("type", str);
        String value2 = this.f84003d.getValue();
        if (value2 == null || value2.isEmpty()) {
            String string = getApplication().getString(C8207R.string.user_freeze_type_others);
            if (Objects.equals(str, string)) {
                value2 = string;
            }
        }
        if (value2 != null) {
            builder.addFormDataPart("remark", value2);
        }
        List<Uri> value3 = this.f84002c.getValue();
        Objects.requireNonNull(value3);
        return new C22738a(builder, new ArrayList(value3));
    }

    /* renamed from: i */
    public int m91126i() {
        return 9;
    }

    /* renamed from: j */
    public FreezeSettingsParams m91127j() {
        return this.f84000a;
    }

    /* renamed from: k */
    public void m91128k(Uri uri) {
        List<Uri> value = this.f84002c.getValue();
        Objects.requireNonNull(value);
        ArrayList arrayList = new ArrayList(value);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next(), uri)) {
                it.remove();
                this.f84002c.postValue(arrayList);
                return;
            }
        }
    }

    /* renamed from: l */
    public void m91129l(FreezeSettingsParams params) {
        this.f84000a = params;
    }

    public FreezeSettingsViewModel(@NonNull Application application) {
        super(application);
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>(-1);
        this.f84001b = mutableLiveData;
        MutableLiveData<List<Uri>> mutableLiveData2 = new MutableLiveData<>(new ArrayList());
        this.f84002c = mutableLiveData2;
        this.f84003d = new MutableLiveData<>();
        this.f84005f = new MutableLiveData<>(Boolean.FALSE);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new Observer() { // from class: yo.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FreezeSettingsViewModel.m91119b(mediatorLiveData, (Integer) obj);
            }
        });
        mediatorLiveData.addSource(mutableLiveData2, new Observer() { // from class: yo.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                List list = (List) obj;
                mediatorLiveData.postValue(Boolean.valueOf(!list.isEmpty()));
            }
        });
        this.f84004e = Transformations.map(mediatorLiveData, new InterfaceC39210l() { // from class: yo.q
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return FreezeSettingsViewModel.m91120c(this.f151334a, (Boolean) obj);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ void m91119b(MediatorLiveData mediatorLiveData, Integer num) {
        boolean z11;
        if (num.intValue() != -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        mediatorLiveData.postValue(Boolean.valueOf(z11));
    }

    /* renamed from: h */
    public String[] m91125h(@NonNull Context context) {
        return context.getResources().getStringArray(C8207R.array.user_freeze_types);
    }

    /* renamed from: m */
    public LiveData<C35109t<ResponseData<Void>>> m91130m() {
        return Transformations.switchMap(m91124g(), new InterfaceC39210l() { // from class: yo.n
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C41447d.m167783h((RequestBody) obj);
            }
        });
    }
}
