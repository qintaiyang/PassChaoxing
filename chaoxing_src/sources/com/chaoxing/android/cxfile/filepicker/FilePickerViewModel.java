package com.chaoxing.android.cxfile.filepicker;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import ba.C2934b;
import com.chaoxing.android.cxfile.C6238b;
import com.chaoxing.android.cxfile.C6289h;
import com.chaoxing.android.cxfile.CxFile;
import com.chaoxing.android.cxfile.MimeTypes;
import com.chaoxing.android.cxfile.StorageUnit;
import com.chaoxing.android.cxfile.filepicker.FilePickerViewModel;
import com.chaoxing.android.cxfile.filepicker.PickOptions;
import com.chaoxing.android.cxfile.mediastore.Audio;
import com.chaoxing.android.cxfile.mediastore.Image;
import com.chaoxing.android.cxfile.mediastore.MFile;
import com.chaoxing.android.cxfile.mediastore.Media;
import com.chaoxing.android.cxfile.mediastore.Video;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import p650i9.C33906l;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FilePickerViewModel extends AndroidViewModel {

    /* renamed from: q */
    public static final String f19258q = "FilePickerViewModel";

    /* renamed from: a */
    public final MutableLiveData<List<Image>> f19259a;

    /* renamed from: b */
    public final LiveData<List<CxFile>> f19260b;

    /* renamed from: c */
    public final MutableLiveData<List<Video>> f19261c;

    /* renamed from: d */
    public final LiveData<List<CxFile>> f19262d;

    /* renamed from: e */
    public final MutableLiveData<List<Audio>> f19263e;

    /* renamed from: f */
    public final LiveData<List<CxFile>> f19264f;

    /* renamed from: g */
    public final MutableLiveData<List<MFile>> f19265g;

    /* renamed from: h */
    public final LiveData<List<CxFile>> f19266h;

    /* renamed from: i */
    public final MutableLiveData<List<MFile>> f19267i;

    /* renamed from: j */
    public final LiveData<List<CxFile>> f19268j;

    /* renamed from: k */
    public final MutableLiveData<List<MFile>> f19269k;

    /* renamed from: l */
    public final LiveData<List<CxFile>> f19270l;

    /* renamed from: m */
    public final LiveData<List<CxFile>> f19271m;

    /* renamed from: n */
    public PickOptions f19272n;

    /* renamed from: o */
    public final List<Pattern> f19273o;

    /* renamed from: p */
    public final MutableLiveData<List<CxFile>> f19274p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerViewModel$a */
    public class C6262a extends LiveData<List<CxFile>> {
        public C6262a(List list) {
            super(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerViewModel$b */
    public class C6263b extends LiveData<List<MFile>> {

        /* renamed from: a */
        public final AtomicBoolean f19276a = new AtomicBoolean(false);

        /* renamed from: b */
        public final /* synthetic */ String[] f19277b;

        public C6263b(String[] strArr) {
            this.f19277b = strArr;
        }

        /* renamed from: a */
        public static /* synthetic */ void m22678a(C6263b c6263b, String[] strArr) {
            String str;
            c6263b.getClass();
            if (strArr != null && strArr.length != 0) {
                String string = "";
                for (int i11 = 0; i11 < strArr.length; i11++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append("?");
                    if (i11 >= strArr.length - 1) {
                        str = "";
                    } else {
                        str = ", ";
                    }
                    sb2.append(str);
                    string = sb2.toString();
                }
                c6263b.postValue(C33906l.m136994h(FilePickerViewModel.this.getApplication()).m136999e().m137019e("mime_type IN(" + string + ")", strArr).m137020f("date_modified DESC").m137017c().execute());
                return;
            }
            c6263b.postValue(new ArrayList());
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f19276a.compareAndSet(false, true)) {
                final String[] strArr = this.f19277b;
                new Thread(new Runnable() { // from class: g9.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        FilePickerViewModel.C6263b.m22678a(this.f127794a, strArr);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerViewModel$c */
    public class C6264c extends LiveData<List<CxFile>> {
        public C6264c(List list) {
            super(list);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FilePickerViewModel$d */
    public class C6265d extends LiveData<List<CxFile>> {

        /* renamed from: a */
        public final AtomicBoolean f19280a = new AtomicBoolean(false);

        public C6265d() {
        }

        /* JADX WARN: Removed duplicated region for block: B:57:0x0085 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:68:0x000c A[SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static /* synthetic */ void m22679a(C6265d c6265d, List list, List list2) {
            c6265d.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CxFile cxFile = (CxFile) it.next();
                try {
                    Uri uri = cxFile.uri();
                    if (C6289h.m22766h(uri)) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (Objects.equals(cxFile.uri(), ((CxFile) it2.next()).uri())) {
                                    break;
                                }
                            } else {
                                arrayList.add(cxFile);
                                break;
                            }
                        }
                    } else if (C6289h.m22761c(FilePickerViewModel.this.getApplication(), uri)) {
                        FilePickerViewModel.this.getApplication().getContentResolver().takePersistableUriPermission(uri, 1);
                        Cursor cursorQuery = FilePickerViewModel.this.getApplication().getContentResolver().query(uri, null, null, null, null);
                        if (cursorQuery != null) {
                            try {
                                if (!cursorQuery.moveToNext()) {
                                }
                                if (cursorQuery == null) {
                                    cursorQuery.close();
                                }
                            } catch (Throwable th2) {
                                if (cursorQuery != null) {
                                    try {
                                        cursorQuery.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        }
                        arrayList.add(cxFile);
                        if (cursorQuery == null) {
                        }
                    } else if (C6289h.m22764f(uri) && !new File(uri.getPath()).exists()) {
                        arrayList.add(cxFile);
                    }
                } catch (Exception e11) {
                    C2934b.m4126j().m4162i(FilePickerViewModel.f19258q).m4157d("syncPickedList: ", e11);
                }
            }
            c6265d.postValue(arrayList);
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            Collection arrayList;
            Collection arrayList2;
            super.onActive();
            if (this.f19280a.compareAndSet(false, true)) {
                if (FilePickerViewModel.this.f19274p.getValue() != 0) {
                    arrayList = (Collection) FilePickerViewModel.this.f19274p.getValue();
                } else {
                    arrayList = new ArrayList();
                }
                final ArrayList arrayList3 = new ArrayList(arrayList);
                if (FilePickerViewModel.this.f19271m.getValue() != null) {
                    arrayList2 = (Collection) FilePickerViewModel.this.f19271m.getValue();
                } else {
                    arrayList2 = new ArrayList();
                }
                final ArrayList arrayList4 = new ArrayList(arrayList2);
                new Thread(new Runnable() { // from class: g9.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        FilePickerViewModel.C6265d.m22679a(this.f127744a, arrayList3, arrayList4);
                    }
                }).start();
            }
        }
    }

    /* renamed from: D */
    public void m22657D(@NonNull Activity activity) {
        activity.setResult(0);
        activity.finish();
    }

    /* renamed from: b */
    public static /* synthetic */ void m22645b(FilePickerViewModel filePickerViewModel, List list) {
        List<CxFile> value = filePickerViewModel.f19274p.getValue() != null ? filePickerViewModel.f19274p.getValue() : new ArrayList<>();
        Iterator<CxFile> it = value.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            CxFile next = it.next();
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (Objects.equals(next.uri(), ((CxFile) it2.next()).uri())) {
                        it.remove();
                        z11 = true;
                        break;
                    }
                }
            }
        }
        if (z11) {
            filePickerViewModel.f19274p.setValue(value);
        }
    }

    /* renamed from: A */
    public void m22654A(@NonNull List<CxFile> list) {
        ArrayList arrayList = new ArrayList(list);
        List<CxFile> value = this.f19274p.getValue() != null ? this.f19274p.getValue() : new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CxFile cxFile = (CxFile) it.next();
            Iterator<CxFile> it2 = value.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (Objects.equals(it2.next().uri(), cxFile.uri())) {
                    it.remove();
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        value.addAll(arrayList);
        this.f19274p.setValue(value);
    }

    /* renamed from: B */
    public final LiveData<List<MFile>> m22655B(String[] strArr) {
        return new C6263b(strArr);
    }

    /* renamed from: C */
    public void m22656C(PickOptions pickOptions) {
        if (pickOptions == null) {
            pickOptions = new PickOptions.C6268b().m22691d();
        }
        this.f19272n = pickOptions;
        this.f19273o.clear();
        String[] strArr = pickOptions.mimeTypes;
        if (strArr != null) {
            for (String str : strArr) {
                String[] strArrSplit = str.split("/");
                if (strArrSplit.length > 1) {
                    String str2 = strArrSplit[0].equals("*") ? ".*\\/" : "^" + strArrSplit[0] + "\\/";
                    this.f19273o.add(Pattern.compile(strArrSplit[1].equals("*") ? str2 + ".*" : str2 + strArrSplit[1]));
                }
            }
        }
    }

    /* renamed from: G */
    public void m22660G() {
        new C6265d().observeForever(new Observer() { // from class: g9.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FilePickerViewModel.m22645b(this.f127779a, (List) obj);
            }
        });
    }

    /* renamed from: H */
    public void m22661H(@NonNull CxFile cxFile) {
        List<CxFile> value = this.f19274p.getValue();
        if (value != null) {
            Iterator<CxFile> it = value.iterator();
            while (it.hasNext()) {
                if (Objects.equals(it.next().uri(), cxFile.uri())) {
                    it.remove();
                    this.f19274p.setValue(value);
                    return;
                }
            }
        }
    }

    /* renamed from: k */
    public int m22662k(@NonNull Category category) {
        if (category == Category.IMAGE) {
            if (this.f19260b.getValue() != null) {
                return this.f19260b.getValue().size();
            }
            return 0;
        }
        if (category == Category.VIDEO) {
            if (this.f19262d.getValue() != null) {
                return this.f19262d.getValue().size();
            }
            return 0;
        }
        if (category == Category.AUDIO) {
            if (this.f19264f.getValue() != null) {
                return this.f19264f.getValue().size();
            }
            return 0;
        }
        if (category == Category.DOCUMENT) {
            if (this.f19266h.getValue() != null) {
                return this.f19266h.getValue().size();
            }
            return 0;
        }
        if (category == Category.ZIP) {
            if (this.f19268j.getValue() != null) {
                return this.f19268j.getValue().size();
            }
            return 0;
        }
        if (category != Category.APK || this.f19270l.getValue() == null) {
            return 0;
        }
        return this.f19270l.getValue().size();
    }

    /* renamed from: l */
    public LiveData<List<CxFile>> m22663l(@NonNull Category category) {
        return category == Category.IMAGE ? this.f19260b : category == Category.VIDEO ? this.f19262d : category == Category.AUDIO ? this.f19264f : category == Category.DOCUMENT ? this.f19266h : category == Category.ZIP ? this.f19268j : category == Category.APK ? this.f19270l : new C6264c(new ArrayList());
    }

    /* renamed from: m */
    public Pair<Boolean, String> m22664m(@NonNull CxFile cxFile) {
        long j11 = this.f19272n.fileSizeLimit;
        if (j11 > 0 && cxFile.length() > j11) {
            return new Pair<>(Boolean.TRUE, getApplication().getString(C6273R.string.cxfile_picker_prompt_file_size_exceeds_limit, StorageUnit.BYTE.size(this.f19272n.fileSizeLimit)));
        }
        if (!this.f19273o.isEmpty() && cxFile.mimeType() != null) {
            Iterator<Pattern> it = this.f19273o.iterator();
            while (it.hasNext()) {
                if (it.next().matcher(cxFile.mimeType()).matches()) {
                    return new Pair<>(Boolean.TRUE, getApplication().getString(C6273R.string.cxfile_picker_prompt_unsupported_file_format));
                }
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    /* renamed from: n */
    public Pair<Boolean, String> m22665n(CxFile cxFile) {
        List<CxFile> value = this.f19274p.getValue();
        if (value == null) {
            return new Pair<>(Boolean.FALSE, null);
        }
        int i11 = this.f19272n.quantityLimit;
        return (i11 <= 0 || value.size() < i11) ? new Pair<>(Boolean.FALSE, null) : new Pair<>(Boolean.TRUE, getApplication().getString(C6273R.string.cxfile_picker_prompt_maximum_number_picked));
    }

    /* renamed from: o */
    public final LiveData<List<CxFile>> m22666o() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(this.f19260b, new Observer() { // from class: g9.r
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127780a.m22675x());
            }
        });
        mediatorLiveData.addSource(this.f19262d, new Observer() { // from class: g9.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127782a.m22675x());
            }
        });
        mediatorLiveData.addSource(this.f19264f, new Observer() { // from class: g9.t
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127784a.m22675x());
            }
        });
        mediatorLiveData.addSource(this.f19266h, new Observer() { // from class: g9.u
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127786a.m22675x());
            }
        });
        mediatorLiveData.addSource(this.f19268j, new Observer() { // from class: g9.v
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127788a.m22675x());
            }
        });
        mediatorLiveData.addSource(this.f19270l, new Observer() { // from class: g9.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mediatorLiveData.setValue(this.f127790a.m22675x());
            }
        });
        return Transformations.distinctUntilChanged(mediatorLiveData);
    }

    @NonNull
    /* renamed from: p */
    public PickOptions m22667p() {
        return this.f19272n;
    }

    /* renamed from: q */
    public File m22668q(@NonNull String str) {
        return "/".equals(str) ? Environment.getExternalStoragePublicDirectory(str) : new File(str);
    }

    /* renamed from: r */
    public LiveData<List<CxFile>> m22669r() {
        return this.f19274p;
    }

    /* renamed from: s */
    public List<CxFile> m22670s() {
        ArrayList arrayList = new ArrayList();
        List<CxFile> value = this.f19274p.getValue();
        if (value != null) {
            for (CxFile cxFile : value) {
                if (!((Boolean) m22664m(cxFile).first).booleanValue()) {
                    arrayList.add(cxFile);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: t */
    public boolean m22671t(CxFile cxFile) {
        List<CxFile> value = this.f19274p.getValue();
        if (value == null) {
            return false;
        }
        Iterator<CxFile> it = value.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().uri(), cxFile.uri())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public boolean m22672u(File file) {
        List<CxFile> value = this.f19274p.getValue();
        if (value == null) {
            return false;
        }
        Iterator<CxFile> it = value.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().uri().getPath(), file.getAbsolutePath())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public final LiveData<List<CxFile>> m22673v(LiveData<? extends List<? extends Media>> liveData) {
        return Transformations.distinctUntilChanged(Transformations.switchMap(liveData, new InterfaceC39210l() { // from class: g9.y
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return FilePickerViewModel.m22647d(this.f127793a, (List) obj);
            }
        }));
    }

    /* renamed from: w */
    public LiveData<List<CxFile>> m22674w() {
        return this.f19271m;
    }

    /* renamed from: x */
    public final List<CxFile> m22675x() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f19260b.getValue() != null ? this.f19260b.getValue() : new ArrayList());
        arrayList.addAll(this.f19262d.getValue() != null ? this.f19262d.getValue() : new ArrayList());
        arrayList.addAll(this.f19264f.getValue() != null ? this.f19264f.getValue() : new ArrayList());
        arrayList.addAll(this.f19266h.getValue() != null ? this.f19266h.getValue() : new ArrayList());
        arrayList.addAll(this.f19268j.getValue() != null ? this.f19268j.getValue() : new ArrayList());
        arrayList.addAll(this.f19270l.getValue() != null ? this.f19270l.getValue() : new ArrayList());
        return arrayList;
    }

    /* renamed from: z */
    public void m22677z(@NonNull CxFile cxFile) {
        List<CxFile> value = this.f19274p.getValue() != null ? this.f19274p.getValue() : new ArrayList<>();
        Iterator<CxFile> it = value.iterator();
        while (it.hasNext()) {
            if (Objects.equals(it.next().uri(), cxFile.uri())) {
                return;
            }
        }
        value.add(cxFile);
        this.f19274p.setValue(value);
    }

    public FilePickerViewModel(@NonNull Application application) {
        super(application);
        MutableLiveData<List<Image>> mutableLiveData = new MutableLiveData<>(new ArrayList());
        this.f19259a = mutableLiveData;
        MutableLiveData<List<Video>> mutableLiveData2 = new MutableLiveData<>(new ArrayList());
        this.f19261c = mutableLiveData2;
        MutableLiveData<List<Audio>> mutableLiveData3 = new MutableLiveData<>(new ArrayList());
        this.f19263e = mutableLiveData3;
        MutableLiveData<List<MFile>> mutableLiveData4 = new MutableLiveData<>(new ArrayList());
        this.f19265g = mutableLiveData4;
        MutableLiveData<List<MFile>> mutableLiveData5 = new MutableLiveData<>(new ArrayList());
        this.f19267i = mutableLiveData5;
        MutableLiveData<List<MFile>> mutableLiveData6 = new MutableLiveData<>(new ArrayList());
        this.f19269k = mutableLiveData6;
        this.f19272n = new PickOptions.C6268b().m22691d();
        this.f19273o = new ArrayList();
        this.f19274p = new MutableLiveData<>(new ArrayList());
        this.f19260b = m22673v(mutableLiveData);
        this.f19262d = m22673v(mutableLiveData2);
        this.f19264f = m22673v(mutableLiveData3);
        this.f19266h = m22673v(mutableLiveData4);
        this.f19268j = m22673v(mutableLiveData5);
        this.f19270l = m22673v(mutableLiveData6);
        this.f19271m = m22666o();
    }

    /* renamed from: d */
    public static /* synthetic */ LiveData m22647d(FilePickerViewModel filePickerViewModel, List list) {
        filePickerViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CxFile.fromMedia((Media) it.next()));
        }
        return filePickerViewModel.new C6262a(arrayList);
    }

    /* renamed from: E */
    public void m22658E(@NonNull Activity activity) {
        List<CxFile> listM22670s = m22670s();
        if (listM22670s.isEmpty()) {
            m22657D(activity);
            return;
        }
        Intent intent = new Intent();
        CxFile[] cxFileArr = new CxFile[listM22670s.size()];
        listM22670s.toArray(cxFileArr);
        intent.putExtra("files", cxFileArr);
        activity.setResult(-1, intent);
        activity.finish();
    }

    /* renamed from: F */
    public void m22659F() {
        LiveData<List<Image>> liveDataExecute = C33906l.m136994h(getApplication()).m136999e().m137020f("date_modified DESC").m137018d().m136962b().execute();
        final MutableLiveData<List<Image>> mutableLiveData = this.f19259a;
        Objects.requireNonNull(mutableLiveData);
        liveDataExecute.observeForever(new Observer() { // from class: g9.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mutableLiveData.postValue((List) obj);
            }
        });
        LiveData<List<Video>> liveDataExecute2 = C33906l.m136994h(getApplication()).m136999e().m137020f("date_modified DESC").m137021g().m136947b().execute();
        final MutableLiveData<List<Video>> mutableLiveData2 = this.f19261c;
        Objects.requireNonNull(mutableLiveData2);
        liveDataExecute2.observeForever(new Observer() { // from class: g9.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mutableLiveData2.postValue((List) obj);
            }
        });
        LiveData<List<Audio>> liveDataExecute3 = C33906l.m136994h(getApplication()).m136999e().m137020f("date_modified DESC").m137015a().m136968b().execute();
        final MutableLiveData<List<Audio>> mutableLiveData3 = this.f19263e;
        Objects.requireNonNull(mutableLiveData3);
        liveDataExecute3.observeForever(new Observer() { // from class: g9.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                mutableLiveData3.postValue((List) obj);
            }
        });
        if (Build.VERSION.SDK_INT < 29) {
            LiveData<List<MFile>> liveDataM22655B = m22655B(MimeTypes.m22556d(MimeTypes.Category.DOCUMENT));
            final MutableLiveData<List<MFile>> mutableLiveData4 = this.f19265g;
            Objects.requireNonNull(mutableLiveData4);
            liveDataM22655B.observeForever(new Observer() { // from class: g9.x
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mutableLiveData4.postValue((List) obj);
                }
            });
            LiveData<List<MFile>> liveDataM22655B2 = m22655B(MimeTypes.m22556d(MimeTypes.Category.ZIP));
            final MutableLiveData<List<MFile>> mutableLiveData5 = this.f19267i;
            Objects.requireNonNull(mutableLiveData5);
            liveDataM22655B2.observeForever(new Observer() { // from class: g9.x
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mutableLiveData5.postValue((List) obj);
                }
            });
            LiveData<List<MFile>> liveDataM22655B3 = m22655B(MimeTypes.m22556d(MimeTypes.Category.INSTALLATION_PACKAGE));
            final MutableLiveData<List<MFile>> mutableLiveData6 = this.f19269k;
            Objects.requireNonNull(mutableLiveData6);
            liveDataM22655B3.observeForever(new Observer() { // from class: g9.x
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mutableLiveData6.postValue((List) obj);
                }
            });
        }
    }

    @Nullable
    /* renamed from: y */
    public Intent m22676y(@NonNull Context context, @NonNull Uri uri, @Nullable String str) {
        if (C6289h.m22764f(uri)) {
            String path = uri.getPath();
            if (path == null) {
                return null;
            }
            uri = FileProvider.getUriForFile(context, context.getPackageName() + ".filePickerFileProvider", new File(path));
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(1);
        if (".apk".equalsIgnoreCase(C6238b.m22557a(str))) {
            intent.addFlags(268435456);
        }
        Intent intentCreateChooser = Intent.createChooser(intent, getApplication().getString(C6273R.string.cxfile_picker_title_open_file));
        if (intentCreateChooser.resolveActivity(context.getPackageManager()) == null) {
            return null;
        }
        return intentCreateChooser;
    }
}
