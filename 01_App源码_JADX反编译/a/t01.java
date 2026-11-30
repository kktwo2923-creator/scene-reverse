package a;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class t01 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f569a;
    public int b;
    public final int c;
    public int d;
    public int e;

    public t01(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i;
        this.f569a = new LinkedHashMap(0, 0.75f, true);
    }

    public final Object a(Object obj) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f569a.get(obj);
                if (obj2 != null) {
                    this.d++;
                    return obj2;
                }
                this.e++;
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(Object obj, Object obj2) {
        Object put;
        if (obj == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.b++;
                put = this.f569a.put(obj, obj2);
                if (put != null) {
                    this.b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c(this.c);
        return put;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0065, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.b < 0 || (this.f569a.isEmpty() && this.b != 0)) {
                        break;
                    }
                    if (this.b <= i || this.f569a.isEmpty()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) this.f569a.entrySet().iterator().next();
                    Object key = entry.getKey();
                    entry.getValue();
                    this.f569a.remove(key);
                    this.b--;
                } finally {
                }
            }
        }
    }

    public final synchronized String toString() {
        int i;
        int i2;
        try {
            i = this.d;
            i2 = this.e + i;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(i2 != 0 ? (i * 100) / i2 : 0));
    }
}
