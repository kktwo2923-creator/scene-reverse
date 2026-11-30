package a;

import android.graphics.Insets;

/* loaded from: classes.dex */
public final class lv0 {
    public static final lv0 e = new lv0(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f361a;
    public final int b;
    public final int c;
    public final int d;

    public lv0(int i, int i2, int i3, int i4) {
        this.f361a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static lv0 a(lv0 lv0Var, lv0 lv0Var2) {
        return b(Math.max(lv0Var.f361a, lv0Var2.f361a), Math.max(lv0Var.b, lv0Var2.b), Math.max(lv0Var.c, lv0Var2.c), Math.max(lv0Var.d, lv0Var2.d));
    }

    public static lv0 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new lv0(i, i2, i3, i4);
    }

    public static lv0 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return kv0.a(this.f361a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lv0.class != obj.getClass()) {
            return false;
        }
        lv0 lv0Var = (lv0) obj;
        return this.d == lv0Var.d && this.f361a == lv0Var.f361a && this.c == lv0Var.c && this.b == lv0Var.b;
    }

    public final int hashCode() {
        return (((((this.f361a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f361a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
