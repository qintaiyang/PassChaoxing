package androidx.recyclerview.selection;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class StorageStrategy<K> {

    @VisibleForTesting
    static final String SELECTION_ENTRIES = "androidx.recyclerview.selection.entries";

    @VisibleForTesting
    static final String SELECTION_KEY_TYPE = "androidx.recyclerview.selection.type";
    private final Class<K> mType;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class LongStorageStrategy extends StorageStrategy<Long> {
        public LongStorageStrategy() {
            super(Long.class);
        }

        @Override // androidx.recyclerview.selection.StorageStrategy
        @NonNull
        public Bundle asBundle(@NonNull Selection<Long> selection) {
            Bundle bundle = new Bundle();
            bundle.putString(StorageStrategy.SELECTION_KEY_TYPE, getKeyTypeName());
            long[] jArr = new long[selection.size()];
            Iterator<Long> it = selection.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                jArr[i11] = it.next().longValue();
                i11++;
            }
            bundle.putLongArray(StorageStrategy.SELECTION_ENTRIES, jArr);
            return bundle;
        }

        @Override // androidx.recyclerview.selection.StorageStrategy
        @Nullable
        public Selection<Long> asSelection(@NonNull Bundle bundle) {
            long[] longArray;
            String string = bundle.getString(StorageStrategy.SELECTION_KEY_TYPE, null);
            if (string == null || !string.equals(getKeyTypeName()) || (longArray = bundle.getLongArray(StorageStrategy.SELECTION_ENTRIES)) == null) {
                return null;
            }
            Selection<Long> selection = new Selection<>();
            for (long j11 : longArray) {
                selection.mSelection.add(Long.valueOf(j11));
            }
            return selection;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ParcelableStorageStrategy<K extends Parcelable> extends StorageStrategy<K> {
        @Override // androidx.recyclerview.selection.StorageStrategy
        @NonNull
        public Bundle asBundle(@NonNull Selection<K> selection) {
            Bundle bundle = new Bundle();
            bundle.putString(StorageStrategy.SELECTION_KEY_TYPE, getKeyTypeName());
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(selection.size());
            arrayList.addAll(selection.mSelection);
            bundle.putParcelableArrayList(StorageStrategy.SELECTION_ENTRIES, arrayList);
            return bundle;
        }

        @Override // androidx.recyclerview.selection.StorageStrategy
        @Nullable
        public Selection<K> asSelection(@NonNull Bundle bundle) {
            ArrayList parcelableArrayList;
            String string = bundle.getString(StorageStrategy.SELECTION_KEY_TYPE, null);
            if (string == null || !string.equals(getKeyTypeName()) || (parcelableArrayList = bundle.getParcelableArrayList(StorageStrategy.SELECTION_ENTRIES)) == null) {
                return null;
            }
            Selection<K> selection = new Selection<>();
            selection.mSelection.addAll(parcelableArrayList);
            return selection;
        }

        public ParcelableStorageStrategy(@NonNull Class<K> cls) {
            super(cls);
            Preconditions.checkArgument(Parcelable.class.isAssignableFrom(cls));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class StringStorageStrategy extends StorageStrategy<String> {
        public StringStorageStrategy() {
            super(String.class);
        }

        @Override // androidx.recyclerview.selection.StorageStrategy
        @NonNull
        public Bundle asBundle(@NonNull Selection<String> selection) {
            Bundle bundle = new Bundle();
            bundle.putString(StorageStrategy.SELECTION_KEY_TYPE, getKeyTypeName());
            ArrayList<String> arrayList = new ArrayList<>(selection.size());
            arrayList.addAll(selection.mSelection);
            bundle.putStringArrayList(StorageStrategy.SELECTION_ENTRIES, arrayList);
            return bundle;
        }

        @Override // androidx.recyclerview.selection.StorageStrategy
        @Nullable
        public Selection<String> asSelection(@NonNull Bundle bundle) {
            ArrayList<String> stringArrayList;
            String string = bundle.getString(StorageStrategy.SELECTION_KEY_TYPE, null);
            if (string == null || !string.equals(getKeyTypeName()) || (stringArrayList = bundle.getStringArrayList(StorageStrategy.SELECTION_ENTRIES)) == null) {
                return null;
            }
            Selection<String> selection = new Selection<>();
            selection.mSelection.addAll(stringArrayList);
            return selection;
        }
    }

    @NonNull
    public abstract Bundle asBundle(@NonNull Selection<K> selection);

    @Nullable
    public abstract Selection<K> asSelection(@NonNull Bundle bundle);

    @NonNull
    public static StorageStrategy<Long> createLongStorage() {
        return new LongStorageStrategy();
    }

    @NonNull
    public static <K extends Parcelable> StorageStrategy<K> createParcelableStorage(@NonNull Class<K> cls) {
        return new ParcelableStorageStrategy(cls);
    }

    @NonNull
    public static StorageStrategy<String> createStringStorage() {
        return new StringStorageStrategy();
    }

    public String getKeyTypeName() {
        return this.mType.getCanonicalName();
    }

    public StorageStrategy(@NonNull Class<K> cls) {
        boolean z11;
        if (cls != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        this.mType = cls;
    }
}
