package a;

import java.util.Locale;

/* loaded from: classes.dex */
public final class g01 {
    public static final g01 b = new g01(new i01(f01.a(new Locale[0])));

    /* renamed from: a, reason: collision with root package name */
    public final h01 f168a;

    public g01(i01 i01Var) {
        this.f168a = i01Var;
    }

    public static g01 a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = e01.a(split[i]);
        }
        return new g01(new i01(f01.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g01) {
            if (this.f168a.equals(((g01) obj).f168a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f168a.hashCode();
    }

    public final String toString() {
        return this.f168a.toString();
    }
}
