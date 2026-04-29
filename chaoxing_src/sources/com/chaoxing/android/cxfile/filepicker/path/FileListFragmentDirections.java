package com.chaoxing.android.cxfile.filepicker.path;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.navigation.ActionOnlyNavDirections;
import androidx.navigation.NavDirections;
import com.chaoxing.android.cxfile.filepicker.C6273R;
import java.util.HashMap;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FileListFragmentDirections {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PathFragmentFileListToPathFragmentFileList implements NavDirections {

        /* renamed from: a */
        public final HashMap f19354a;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PathFragmentFileListToPathFragmentFileList pathFragmentFileListToPathFragmentFileList = (PathFragmentFileListToPathFragmentFileList) obj;
            if (this.f19354a.containsKey("path") != pathFragmentFileListToPathFragmentFileList.f19354a.containsKey("path")) {
                return false;
            }
            if (m22753a() == null ? pathFragmentFileListToPathFragmentFileList.m22753a() == null : m22753a().equals(pathFragmentFileListToPathFragmentFileList.m22753a())) {
                return getActionId() == pathFragmentFileListToPathFragmentFileList.getActionId();
            }
            return false;
        }

        private PathFragmentFileListToPathFragmentFileList() {
            this.f19354a = new HashMap();
        }

        @NonNull
        /* renamed from: a */
        public String m22753a() {
            return (String) this.f19354a.get("path");
        }

        @NonNull
        /* renamed from: b */
        public PathFragmentFileListToPathFragmentFileList m22754b(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Argument \"path\" is marked as non-null but was passed a null value.");
            }
            this.f19354a.put("path", str);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return C6273R.id.pathFragmentFileListToPathFragmentFileList;
        }

        @Override // androidx.navigation.NavDirections
        @NonNull
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.f19354a.containsKey("path")) {
                bundle.putString("path", (String) this.f19354a.get("path"));
                return bundle;
            }
            bundle.putString("path", "/");
            return bundle;
        }

        public String toString() {
            return "PathFragmentFileListToPathFragmentFileList(actionId=" + getActionId() + "){path=" + m22753a() + C37850f.f139769d;
        }

        public int hashCode() {
            int iHashCode;
            if (m22753a() != null) {
                iHashCode = m22753a().hashCode();
            } else {
                iHashCode = 0;
            }
            return ((iHashCode + 31) * 31) + getActionId();
        }
    }

    @NonNull
    /* renamed from: a */
    public static NavDirections m22751a() {
        return new ActionOnlyNavDirections(C6273R.id.pathFragmentFileListToFragmentCategoryList);
    }

    @NonNull
    /* renamed from: b */
    public static PathFragmentFileListToPathFragmentFileList m22752b() {
        return new PathFragmentFileListToPathFragmentFileList();
    }
}
