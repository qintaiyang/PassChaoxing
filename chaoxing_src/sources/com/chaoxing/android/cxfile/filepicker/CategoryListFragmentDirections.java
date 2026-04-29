package com.chaoxing.android.cxfile.filepicker;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.navigation.NavDirections;
import java.io.Serializable;
import java.util.HashMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryListFragmentDirections {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FragmentCategoryListToFragmentFileList implements NavDirections {

        /* renamed from: a */
        public final HashMap f19212a;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            FragmentCategoryListToFragmentFileList fragmentCategoryListToFragmentFileList = (FragmentCategoryListToFragmentFileList) obj;
            if (this.f19212a.containsKey("title") != fragmentCategoryListToFragmentFileList.f19212a.containsKey("title")) {
                return false;
            }
            if (m22585b() == null ? fragmentCategoryListToFragmentFileList.m22585b() != null : !m22585b().equals(fragmentCategoryListToFragmentFileList.m22585b())) {
                return false;
            }
            if (this.f19212a.containsKey("category") != fragmentCategoryListToFragmentFileList.f19212a.containsKey("category")) {
                return false;
            }
            if (m22584a() == null ? fragmentCategoryListToFragmentFileList.m22584a() == null : m22584a().equals(fragmentCategoryListToFragmentFileList.m22584a())) {
                return getActionId() == fragmentCategoryListToFragmentFileList.getActionId();
            }
            return false;
        }

        public FragmentCategoryListToFragmentFileList(@NonNull String str, @NonNull Category category) {
            HashMap map = new HashMap();
            this.f19212a = map;
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            map.put("title", str);
            if (category == null) {
                throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
            }
            map.put("category", category);
        }

        @NonNull
        /* renamed from: a */
        public Category m22584a() {
            return (Category) this.f19212a.get("category");
        }

        @NonNull
        /* renamed from: b */
        public String m22585b() {
            return (String) this.f19212a.get("title");
        }

        @NonNull
        /* renamed from: c */
        public FragmentCategoryListToFragmentFileList m22586c(@NonNull Category category) {
            if (category == null) {
                throw new IllegalArgumentException("Argument \"category\" is marked as non-null but was passed a null value.");
            }
            this.f19212a.put("category", category);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public FragmentCategoryListToFragmentFileList m22587d(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"title\" is marked as non-null but was passed a null value.");
            }
            this.f19212a.put("title", str);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return C6273R.id.fragmentCategoryListToFragmentFileList;
        }

        @Override // androidx.navigation.NavDirections
        @NonNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.f19212a.containsKey("title")) {
                bundle.putString("title", (String) this.f19212a.get("title"));
            }
            if (this.f19212a.containsKey("category")) {
                Category category = (Category) this.f19212a.get("category");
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

        public String toString() {
            return "FragmentCategoryListToFragmentFileList(actionId=" + getActionId() + "){title=" + m22585b() + ", category=" + m22584a() + C37850f.f139769d;
        }

        public int hashCode() {
            int iHashCode;
            int iHashCode2 = 0;
            if (m22585b() != null) {
                iHashCode = m22585b().hashCode();
            } else {
                iHashCode = 0;
            }
            int i11 = (iHashCode + 31) * 31;
            if (m22584a() != null) {
                iHashCode2 = m22584a().hashCode();
            }
            return ((i11 + iHashCode2) * 31) + getActionId();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class FragmentCategoryListToPathFragmentFileList implements NavDirections {

        /* renamed from: a */
        public final HashMap f19213a;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            FragmentCategoryListToPathFragmentFileList fragmentCategoryListToPathFragmentFileList = (FragmentCategoryListToPathFragmentFileList) obj;
            if (this.f19213a.containsKey("path") != fragmentCategoryListToPathFragmentFileList.f19213a.containsKey("path")) {
                return false;
            }
            if (m22588a() == null ? fragmentCategoryListToPathFragmentFileList.m22588a() == null : m22588a().equals(fragmentCategoryListToPathFragmentFileList.m22588a())) {
                return getActionId() == fragmentCategoryListToPathFragmentFileList.getActionId();
            }
            return false;
        }

        private FragmentCategoryListToPathFragmentFileList() {
            this.f19213a = new HashMap();
        }

        @NonNull
        /* renamed from: a */
        public String m22588a() {
            return (String) this.f19213a.get("path");
        }

        @NonNull
        /* renamed from: b */
        public FragmentCategoryListToPathFragmentFileList m22589b(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"path\" is marked as non-null but was passed a null value.");
            }
            this.f19213a.put("path", str);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return C6273R.id.fragmentCategoryListToPathFragmentFileList;
        }

        @Override // androidx.navigation.NavDirections
        @NonNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.f19213a.containsKey("path")) {
                bundle.putString("path", (String) this.f19213a.get("path"));
                return bundle;
            }
            bundle.putString("path", "/");
            return bundle;
        }

        public String toString() {
            return "FragmentCategoryListToPathFragmentFileList(actionId=" + getActionId() + "){path=" + m22588a() + C37850f.f139769d;
        }

        public int hashCode() {
            int iHashCode;
            if (m22588a() != null) {
                iHashCode = m22588a().hashCode();
            } else {
                iHashCode = 0;
            }
            return ((iHashCode + 31) * 31) + getActionId();
        }
    }

    @NonNull
    /* renamed from: a */
    public static FragmentCategoryListToFragmentFileList m22582a(@NonNull String str, @NonNull Category category) {
        return new FragmentCategoryListToFragmentFileList(str, category);
    }

    @NonNull
    /* renamed from: b */
    public static FragmentCategoryListToPathFragmentFileList m22583b() {
        return new FragmentCategoryListToPathFragmentFileList();
    }
}
