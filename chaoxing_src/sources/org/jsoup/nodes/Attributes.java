package org.jsoup.nodes;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document;
import org.jsoup.parser.ParseSettings;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Attributes implements Iterable<Attribute>, Cloneable {
    private static final String EmptyString = "";
    private static final int GrowthFactor = 2;
    private static final int InitialCapacity = 3;
    static final char InternalPrefix = '/';
    static final int NotFound = -1;
    protected static final String dataPrefix = "data-";
    private int size = 0;
    String[] keys = new String[3];
    Object[] vals = new Object[3];

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Dataset extends AbstractMap<String, String> {
        private final Attributes attributes;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class DatasetIterator implements Iterator<Map.Entry<String, String>> {
            private Attribute attr;
            private Iterator<Attribute> attrIter;

            private DatasetIterator() {
                this.attrIter = Dataset.this.attributes.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.attrIter.hasNext()) {
                    Attribute next = this.attrIter.next();
                    this.attr = next;
                    if (next.isDataAttribute()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // java.util.Iterator
            public Map.Entry<String, String> next() {
                return new Attribute(this.attr.getKey().substring(5), this.attr.getValue());
            }

            @Override // java.util.Iterator
            public void remove() {
                Dataset.this.attributes.remove(this.attr.getKey());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public class EntrySet extends AbstractSet<Map.Entry<String, String>> {
            private EntrySet() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<String, String>> iterator() {
                return new DatasetIterator();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                int i11 = 0;
                while (new DatasetIterator().hasNext()) {
                    i11++;
                }
                return i11;
            }
        }

        private Dataset(Attributes attributes) {
            this.attributes = attributes;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<String, String>> entrySet() {
            return new EntrySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public String put(String str, String str2) {
            String strDataKey = Attributes.dataKey(str);
            String str3 = this.attributes.hasKey(strDataKey) ? this.attributes.get(strDataKey) : null;
            this.attributes.put(strDataKey, str2);
            return str3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isInternalKey(String str) {
        return str != null && str.length() > 1 && str.charAt(0) == '/';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void remove(int i11) {
        Validate.isFalse(i11 >= this.size);
        int i12 = (this.size - i11) - 1;
        if (i12 > 0) {
            String[] strArr = this.keys;
            int i13 = i11 + 1;
            System.arraycopy(strArr, i13, strArr, i11, i12);
            Object[] objArr = this.vals;
            System.arraycopy(objArr, i13, objArr, i11, i12);
        }
        int i14 = this.size - 1;
        this.size = i14;
        this.keys[i14] = null;
        this.vals[i14] = null;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Attributes attributes = (Attributes) obj;
        if (this.size != attributes.size) {
            return false;
        }
        for (int i11 = 0; i11 < this.size; i11++) {
            int iIndexOfKey = attributes.indexOfKey(this.keys[i11]);
            if (iIndexOfKey == -1) {
                return false;
            }
            Object obj2 = this.vals[i11];
            Object obj3 = attributes.vals[iIndexOfKey];
            if (obj2 == null) {
                if (obj3 != null) {
                    return false;
                }
            } else if (!obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public String html() {
        StringBuilder sbBorrowBuilder = StringUtil.borrowBuilder();
        try {
            html(sbBorrowBuilder, new Document("").outputSettings());
            return StringUtil.releaseBuilder(sbBorrowBuilder);
        } catch (IOException e11) {
            throw new SerializationException(e11);
        }
    }

    public void normalize() {
        for (int i11 = 0; i11 < this.size; i11++) {
            String[] strArr = this.keys;
            strArr[i11] = Normalizer.lowerCase(strArr[i11]);
        }
    }

    public Attributes put(String str, @Nullable String str2) {
        Validate.notNull(str);
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1) {
            this.vals[iIndexOfKey] = str2;
            return this;
        }
        add(str, str2);
        return this;
    }

    private void addObject(String str, @Nullable Object obj) {
        checkCapacity(this.size + 1);
        String[] strArr = this.keys;
        int i11 = this.size;
        strArr[i11] = str;
        this.vals[i11] = obj;
        this.size = i11 + 1;
    }

    private void checkCapacity(int i11) {
        Validate.isTrue(i11 >= this.size);
        String[] strArr = this.keys;
        int length = strArr.length;
        if (length >= i11) {
            return;
        }
        int i12 = length >= 3 ? this.size * 2 : 3;
        if (i11 <= i12) {
            i11 = i12;
        }
        this.keys = (String[]) Arrays.copyOf(strArr, i11);
        this.vals = Arrays.copyOf(this.vals, i11);
    }

    public static String checkNotNull(@Nullable Object obj) {
        return obj == null ? "" : (String) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String dataKey(String str) {
        return dataPrefix + str;
    }

    public static String internalKey(String str) {
        return InternalPrefix + str;
    }

    public List<Attribute> asList() {
        ArrayList arrayList = new ArrayList(this.size);
        for (int i11 = 0; i11 < this.size; i11++) {
            if (!isInternalKey(this.keys[i11])) {
                arrayList.add(new Attribute(this.keys[i11], (String) this.vals[i11], this));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Attributes clone() {
        try {
            Attributes attributes = (Attributes) super.clone();
            attributes.size = this.size;
            attributes.keys = (String[]) Arrays.copyOf(this.keys, this.size);
            attributes.vals = Arrays.copyOf(this.vals, this.size);
            return attributes;
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public Map<String, String> dataset() {
        return new Dataset();
    }

    public int hashCode() {
        return (((this.size * 31) + Arrays.hashCode(this.keys)) * 31) + Arrays.hashCode(this.vals);
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.lang.Iterable
    public Iterator<Attribute> iterator() {
        return new Iterator<Attribute>() { // from class: org.jsoup.nodes.Attributes.1

            /* renamed from: i */
            int f141339i = 0;

            @Override // java.util.Iterator
            public boolean hasNext() {
                while (this.f141339i < Attributes.this.size) {
                    Attributes attributes = Attributes.this;
                    if (!attributes.isInternalKey(attributes.keys[this.f141339i])) {
                        break;
                    }
                    this.f141339i++;
                }
                return this.f141339i < Attributes.this.size;
            }

            @Override // java.util.Iterator
            public Attribute next() {
                Attributes attributes = Attributes.this;
                String[] strArr = attributes.keys;
                int i11 = this.f141339i;
                Attribute attribute = new Attribute(strArr[i11], (String) attributes.vals[i11], attributes);
                this.f141339i++;
                return attribute;
            }

            @Override // java.util.Iterator
            public void remove() {
                Attributes attributes = Attributes.this;
                int i11 = this.f141339i - 1;
                this.f141339i = i11;
                attributes.remove(i11);
            }
        };
    }

    public int size() {
        return this.size;
    }

    private int indexOfKeyIgnoreCase(String str) {
        Validate.notNull(str);
        for (int i11 = 0; i11 < this.size; i11++) {
            if (str.equalsIgnoreCase(this.keys[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public Attributes add(String str, @Nullable String str2) {
        addObject(str, str2);
        return this;
    }

    public void addAll(Attributes attributes) {
        boolean z11;
        if (attributes.size() != 0) {
            checkCapacity(this.size + attributes.size);
            if (this.size != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            Iterator<Attribute> it = attributes.iterator();
            while (it.hasNext()) {
                Attribute next = it.next();
                if (z11) {
                    put(next);
                } else {
                    add(next.getKey(), next.getValue());
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int deduplicate(ParseSettings parseSettings) {
        String str;
        int i11 = 0;
        if (isEmpty()) {
            return 0;
        }
        boolean zPreserveAttributeCase = parseSettings.preserveAttributeCase();
        int i12 = 0;
        while (i11 < this.keys.length) {
            int i13 = i11 + 1;
            int i14 = i13;
            while (true) {
                String[] strArr = this.keys;
                if (i14 >= strArr.length || (str = strArr[i14]) == null) {
                    break;
                }
                if (!zPreserveAttributeCase || !strArr[i11].equals(str)) {
                    if (!zPreserveAttributeCase) {
                        String[] strArr2 = this.keys;
                        if (strArr2[i11].equalsIgnoreCase(strArr2[i14])) {
                            i12++;
                            remove(i14);
                            i14--;
                        }
                    }
                }
                i14++;
            }
            i11 = i13;
        }
        return i12;
    }

    public String get(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey == -1) {
            return "";
        }
        return checkNotNull(this.vals[iIndexOfKey]);
    }

    public String getIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase == -1) {
            return "";
        }
        return checkNotNull(this.vals[iIndexOfKeyIgnoreCase]);
    }

    @Nullable
    public Object getUserData(String str) {
        Validate.notNull(str);
        if (!isInternalKey(str)) {
            str = internalKey(str);
        }
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase == -1) {
            return null;
        }
        return this.vals[iIndexOfKeyIgnoreCase];
    }

    public boolean hasDeclaredValueForKey(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1 && this.vals[iIndexOfKey] != null) {
            return true;
        }
        return false;
    }

    public boolean hasDeclaredValueForKeyIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase != -1 && this.vals[iIndexOfKeyIgnoreCase] != null) {
            return true;
        }
        return false;
    }

    public boolean hasKey(String str) {
        if (indexOfKey(str) != -1) {
            return true;
        }
        return false;
    }

    public boolean hasKeyIgnoreCase(String str) {
        if (indexOfKeyIgnoreCase(str) != -1) {
            return true;
        }
        return false;
    }

    public int indexOfKey(String str) {
        Validate.notNull(str);
        for (int i11 = 0; i11 < this.size; i11++) {
            if (str.equals(this.keys[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public void putIgnoreCase(String str, @Nullable String str2) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase != -1) {
            this.vals[iIndexOfKeyIgnoreCase] = str2;
            if (!this.keys[iIndexOfKeyIgnoreCase].equals(str)) {
                this.keys[iIndexOfKeyIgnoreCase] = str;
                return;
            }
            return;
        }
        add(str, str2);
    }

    public Attributes putUserData(String str, Object obj) {
        Validate.notNull(str);
        if (!isInternalKey(str)) {
            str = internalKey(str);
        }
        Validate.notNull(obj);
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1) {
            this.vals[iIndexOfKey] = obj;
            return this;
        }
        addObject(str, obj);
        return this;
    }

    public void removeIgnoreCase(String str) {
        int iIndexOfKeyIgnoreCase = indexOfKeyIgnoreCase(str);
        if (iIndexOfKeyIgnoreCase != -1) {
            remove(iIndexOfKeyIgnoreCase);
        }
    }

    public String toString() {
        return html();
    }

    public final void html(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        String validKey;
        int i11 = this.size;
        for (int i12 = 0; i12 < i11; i12++) {
            if (!isInternalKey(this.keys[i12]) && (validKey = Attribute.getValidKey(this.keys[i12], outputSettings.syntax())) != null) {
                Attribute.htmlNoValidate(validKey, (String) this.vals[i12], appendable.append(C34207e.f129636e), outputSettings);
            }
        }
    }

    public Attributes put(String str, boolean z11) {
        if (z11) {
            putIgnoreCase(str, null);
            return this;
        }
        remove(str);
        return this;
    }

    public Attributes put(Attribute attribute) {
        Validate.notNull(attribute);
        put(attribute.getKey(), attribute.getValue());
        attribute.parent = this;
        return this;
    }

    public void remove(String str) {
        int iIndexOfKey = indexOfKey(str);
        if (iIndexOfKey != -1) {
            remove(iIndexOfKey);
        }
    }
}
