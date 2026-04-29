package com.chaoxing.android.cxfile.filepicker;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.io.Serializable;
import java.util.HashMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListFragmentArgs implements NavArgs {

    /* renamed from: a */
    public final HashMap f19238a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.FileListFragmentArgs$b */
    public static final class C6257b {

        /* renamed from: a */
        public final HashMap f19239a;

        public C6257b(@NonNull FileListFragmentArgs fileListFragmentArgs) {
            HashMap map = new HashMap();
            this.f19239a = map;
            map.putAll(fileListFragmentArgs.f19238a);
        }

        @NonNull
        /* renamed from: a */
        public FileListFragmentArgs m22620a() {
            return new FileListFragmentArgs(this.f19239a);
        }

        @NonNull
        /* renamed from: b */
        public Category m22621b() {
            return (Category) this.f19239a.get("category");
        }

        @NonNull
        /* renamed from: c */
        public String m22622c() {
            return (String) this.f19239a.get("title");
        }

        @NonNull
        /* renamed from: d */
        public C6257b m22623d(@NonNull Category category) {
            if (category == null) {
                throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
            }
            this.f19239a.put("category", category);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public C6257b m22624e(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.f19239a.put("title", str);
            return this;
        }

        public C6257b(@NonNull String str, @NonNull Category category) {
            HashMap map = new HashMap();
            this.f19239a = map;
            if (str != null) {
                map.put("title", str);
                if (category != null) {
                    map.put("category", category);
                    return;
                }
                throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
            }
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        FileListFragmentArgs fileListFragmentArgs = (FileListFragmentArgs) obj;
        if (this.f19238a.containsKey("title") != fileListFragmentArgs.f19238a.containsKey("title")) {
            return false;
        }
        if (m22617d() == null ? fileListFragmentArgs.m22617d() != null : !m22617d().equals(fileListFragmentArgs.m22617d())) {
            return false;
        }
        if (this.f19238a.containsKey("category") != fileListFragmentArgs.f19238a.containsKey("category")) {
            return false;
        }
        return m22616c() == null ? fileListFragmentArgs.m22616c() == null : m22616c().equals(fileListFragmentArgs.m22616c());
    }

    private FileListFragmentArgs() {
        this.f19238a = new HashMap();
    }

    @NonNull
    /* renamed from: b */
    public static FileListFragmentArgs m22615b(@NonNull SavedStateHandle savedStateHandle) {
        FileListFragmentArgs fileListFragmentArgs = new FileListFragmentArgs();
        if (!savedStateHandle.contains("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String str = (String) savedStateHandle.get("title");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19238a.put("title", str);
        if (!savedStateHandle.contains("category")) {
            throw new IllegalArgumentException("Required argument \"category\" is missing and does not have an android:defaultValue");
        }
        Category category = (Category) savedStateHandle.get("category");
        if (category == null) {
            throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19238a.put("category", category);
        return fileListFragmentArgs;
    }

    @NonNull
    public static FileListFragmentArgs fromBundle(@NonNull Bundle bundle) {
        FileListFragmentArgs fileListFragmentArgs = new FileListFragmentArgs();
        bundle.setClassLoader(FileListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("title")) {
            throw new IllegalArgumentException("Required argument \"title\" is missing and does not have an android:defaultValue");
        }
        String string = bundle.getString("title");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19238a.put("title", string);
        if (!bundle.containsKey("category")) {
            throw new IllegalArgumentException("Required argument \"category\" is missing and does not have an android:defaultValue");
        }
        if (!Parcelable.class.isAssignableFrom(Category.class) && !Serializable.class.isAssignableFrom(Category.class)) {
            throw new UnsupportedOperationException(Category.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
        }
        Category category = (Category) bundle.get("category");
        if (category == null) {
            throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19238a.put("category", category);
        return fileListFragmentArgs;
    }

    @NonNull
    /* renamed from: c */
    public Category m22616c() {
        return (Category) this.f19238a.get("category");
    }

    @NonNull
    /* renamed from: d */
    public String m22617d() {
        return (String) this.f19238a.get("title");
    }

    @NonNull
    /* renamed from: e */
    public Bundle m22618e() {
        Bundle bundle = new Bundle();
        if (this.f19238a.containsKey("title")) {
            bundle.putString("title", (String) this.f19238a.get("title"));
        }
        if (this.f19238a.containsKey("category")) {
            Category category = (Category) this.f19238a.get("category");
            if (!Parcelable.class.isAssignableFrom(Category.class) && category != null) {
                if (Serializable.class.isAssignableFrom(Category.class)) {
                    bundle.putSerializable("category", (Serializable) Serializable.class.cast(category));
                    return bundle;
                }
                throw new UnsupportedOperationException(Category.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            bundle.putParcelable("category", (Parcelable) Parcelable.class.cast(category));
        }
        return bundle;
    }

    @NonNull
    /* renamed from: f */
    public SavedStateHandle m22619f() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.f19238a.containsKey("title")) {
            savedStateHandle.set("title", (String) this.f19238a.get("title"));
        }
        if (this.f19238a.containsKey("category")) {
            Category category = (Category) this.f19238a.get("category");
            if (!Parcelable.class.isAssignableFrom(Category.class) && category != null) {
                if (Serializable.class.isAssignableFrom(Category.class)) {
                    savedStateHandle.set("category", (Serializable) Serializable.class.cast(category));
                    return savedStateHandle;
                }
                throw new UnsupportedOperationException(Category.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
            }
            savedStateHandle.set("category", (Parcelable) Parcelable.class.cast(category));
        }
        return savedStateHandle;
    }

    public String toString() {
        return "FileListFragmentArgs{title=" + m22617d() + ", category=" + m22616c() + C37850f.f139769d;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = 0;
        if (m22617d() != null) {
            iHashCode = m22617d().hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = (iHashCode + 31) * 31;
        if (m22616c() != null) {
            iHashCode2 = m22616c().hashCode();
        }
        return i11 + iHashCode2;
    }

    public FileListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.f19238a = map2;
        map2.putAll(map);
    }
}
