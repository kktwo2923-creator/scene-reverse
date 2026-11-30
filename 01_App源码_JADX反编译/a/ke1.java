package a;

import android.content.res.Resources;

/* loaded from: classes.dex */
public final class ke1 {

    /* renamed from: a, reason: collision with root package name */
    public final Resources f311a;
    public final Resources.Theme b;

    public ke1(Resources resources, Resources.Theme theme) {
        this.f311a = resources;
        this.b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ke1.class != obj.getClass()) {
            return false;
        }
        ke1 ke1Var = (ke1) obj;
        return this.f311a.equals(ke1Var.f311a) && x51.a(this.b, ke1Var.b);
    }

    public final int hashCode() {
        return x51.b(this.f311a, this.b);
    }
}
