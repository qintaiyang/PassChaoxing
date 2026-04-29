package androidx.recyclerview.selection;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Selection<K> implements Iterable<K> {
    final Set<K> mProvisionalSelection;
    final Set<K> mSelection;

    public Selection() {
        this.mSelection = new LinkedHashSet();
        this.mProvisionalSelection = new LinkedHashSet();
    }

    private boolean isEqualTo(Selection<?> selection) {
        return this.mSelection.equals(selection.mSelection) && this.mProvisionalSelection.equals(selection.mProvisionalSelection);
    }

    public boolean add(@NonNull K k11) {
        return this.mSelection.add(k11);
    }

    public void clear() {
        this.mSelection.clear();
    }

    public void clearProvisionalSelection() {
        this.mProvisionalSelection.clear();
    }

    public boolean contains(@Nullable K k11) {
        return this.mSelection.contains(k11) || this.mProvisionalSelection.contains(k11);
    }

    public void copyFrom(@NonNull Selection<K> selection) {
        this.mSelection.clear();
        this.mSelection.addAll(selection.mSelection);
        this.mProvisionalSelection.clear();
        this.mProvisionalSelection.addAll(selection.mProvisionalSelection);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof Selection) && isEqualTo((Selection) obj);
        }
        return true;
    }

    public int hashCode() {
        return this.mSelection.hashCode() ^ this.mProvisionalSelection.hashCode();
    }

    public boolean isEmpty() {
        return this.mSelection.isEmpty() && this.mProvisionalSelection.isEmpty();
    }

    @Override // java.lang.Iterable
    @NonNull
    public Iterator<K> iterator() {
        return this.mSelection.iterator();
    }

    public void mergeProvisionalSelection() {
        this.mSelection.addAll(this.mProvisionalSelection);
        this.mProvisionalSelection.clear();
    }

    public boolean remove(@NonNull K k11) {
        return this.mSelection.remove(k11);
    }

    public Map<K, Boolean> setProvisionalSelection(@NonNull Set<K> set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (K k11 : this.mProvisionalSelection) {
            if (!set.contains(k11) && !this.mSelection.contains(k11)) {
                linkedHashMap.put(k11, Boolean.FALSE);
            }
        }
        for (K k12 : this.mSelection) {
            if (!set.contains(k12)) {
                linkedHashMap.put(k12, Boolean.FALSE);
            }
        }
        for (K k13 : set) {
            if (!this.mSelection.contains(k13) && !this.mProvisionalSelection.contains(k13)) {
                linkedHashMap.put(k13, Boolean.TRUE);
            }
        }
        for (Map.Entry<K, Boolean> entry : linkedHashMap.entrySet()) {
            K key = entry.getKey();
            if (entry.getValue().booleanValue()) {
                this.mProvisionalSelection.add(key);
            } else {
                this.mProvisionalSelection.remove(key);
            }
        }
        return linkedHashMap;
    }

    public int size() {
        return this.mSelection.size() + this.mProvisionalSelection.size();
    }

    public String toString() {
        if (size() <= 0) {
            return "size=0, items=[]";
        }
        StringBuilder sb2 = new StringBuilder(size() * 28);
        sb2.append("Selection{");
        sb2.append("primary{size=" + this.mSelection.size());
        sb2.append(", entries=" + this.mSelection);
        sb2.append("}, provisional{size=" + this.mProvisionalSelection.size());
        sb2.append(", entries=" + this.mProvisionalSelection);
        sb2.append("}}");
        return sb2.toString();
    }

    public Selection(@NonNull Set<K> set) {
        this.mSelection = set;
        this.mProvisionalSelection = new LinkedHashSet();
    }
}
