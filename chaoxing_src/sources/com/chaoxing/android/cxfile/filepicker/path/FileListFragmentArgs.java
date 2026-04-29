package com.chaoxing.android.cxfile.filepicker.path;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import java.util.HashMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListFragmentArgs implements NavArgs {

    /* renamed from: a */
    public final HashMap f19352a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxfile.filepicker.path.FileListFragmentArgs$b */
    public static final class C6286b {

        /* renamed from: a */
        public final HashMap f19353a;

        public C6286b(@NonNull FileListFragmentArgs fileListFragmentArgs) {
            HashMap map = new HashMap();
            this.f19353a = map;
            map.putAll(fileListFragmentArgs.f19352a);
        }

        @NonNull
        /* renamed from: a */
        public FileListFragmentArgs m22748a() {
            return new FileListFragmentArgs(this.f19353a);
        }

        @NonNull
        /* renamed from: b */
        public String m22749b() {
            return (String) this.f19353a.get("path");
        }

        @NonNull
        /* renamed from: c */
        public C6286b m22750c(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"path\" is marked as non-null but was passed a null value.");
            }
            this.f19353a.put("path", str);
            return this;
        }

        public C6286b() {
            this.f19353a = new HashMap();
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
        if (this.f19352a.containsKey("path") != fileListFragmentArgs.f19352a.containsKey("path")) {
            return false;
        }
        return m22745c() == null ? fileListFragmentArgs.m22745c() == null : m22745c().equals(fileListFragmentArgs.m22745c());
    }

    private FileListFragmentArgs() {
        this.f19352a = new HashMap();
    }

    @NonNull
    /* renamed from: b */
    public static FileListFragmentArgs m22744b(@NonNull SavedStateHandle savedStateHandle) {
        FileListFragmentArgs fileListFragmentArgs = new FileListFragmentArgs();
        if (!savedStateHandle.contains("path")) {
            fileListFragmentArgs.f19352a.put("path", "/");
            return fileListFragmentArgs;
        }
        String str = (String) savedStateHandle.get("path");
        if (str == null) {
            throw new IllegalArgumentException("Argument \"path\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19352a.put("path", str);
        return fileListFragmentArgs;
    }

    @NonNull
    public static FileListFragmentArgs fromBundle(@NonNull Bundle bundle) {
        FileListFragmentArgs fileListFragmentArgs = new FileListFragmentArgs();
        bundle.setClassLoader(FileListFragmentArgs.class.getClassLoader());
        if (!bundle.containsKey("path")) {
            fileListFragmentArgs.f19352a.put("path", "/");
            return fileListFragmentArgs;
        }
        String string = bundle.getString("path");
        if (string == null) {
            throw new IllegalArgumentException("Argument \"path\" is marked as non-null but was passed a null value.");
        }
        fileListFragmentArgs.f19352a.put("path", string);
        return fileListFragmentArgs;
    }

    @NonNull
    /* renamed from: c */
    public String m22745c() {
        return (String) this.f19352a.get("path");
    }

    @NonNull
    /* renamed from: d */
    public Bundle m22746d() {
        Bundle bundle = new Bundle();
        if (this.f19352a.containsKey("path")) {
            bundle.putString("path", (String) this.f19352a.get("path"));
            return bundle;
        }
        bundle.putString("path", "/");
        return bundle;
    }

    @NonNull
    /* renamed from: e */
    public SavedStateHandle m22747e() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        if (this.f19352a.containsKey("path")) {
            savedStateHandle.set("path", (String) this.f19352a.get("path"));
            return savedStateHandle;
        }
        savedStateHandle.set("path", "/");
        return savedStateHandle;
    }

    public String toString() {
        return "FileListFragmentArgs{path=" + m22745c() + C37850f.f139769d;
    }

    public int hashCode() {
        int iHashCode;
        if (m22745c() != null) {
            iHashCode = m22745c().hashCode();
        } else {
            iHashCode = 0;
        }
        return 31 + iHashCode;
    }

    public FileListFragmentArgs(HashMap map) {
        HashMap map2 = new HashMap();
        this.f19352a = map2;
        map2.putAll(map);
    }
}
