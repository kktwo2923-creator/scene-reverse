package a;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class yt implements yw0, Serializable {
    public transient yw0 c;
    public final Object d;
    public final Class e;
    public final String f;
    public final String g;
    public final boolean h;

    public yt(Object obj, Class cls, String str, String str2, boolean z) {
        this.d = obj;
        this.e = cls;
        this.f = str;
        this.g = str2;
        this.h = z;
    }

    public abstract yw0 a();

    public final gw c() {
        gw hwVar;
        Class cls = this.e;
        if (cls == null) {
            return null;
        }
        if (this.h) {
            fd1.f150a.getClass();
            hwVar = new o61(cls);
        } else {
            fd1.f150a.getClass();
            hwVar = new hw(cls);
        }
        return hwVar;
    }
}
