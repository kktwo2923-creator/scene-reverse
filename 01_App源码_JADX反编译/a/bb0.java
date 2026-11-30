package a;

import android.view.DisplayCutout;

/* loaded from: classes.dex */
public final class bb0 {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f42a;

    public bb0(DisplayCutout displayCutout) {
        this.f42a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bb0.class != obj.getClass()) {
            return false;
        }
        return x51.a(this.f42a, ((bb0) obj).f42a);
    }

    public final int hashCode() {
        int hashCode;
        DisplayCutout displayCutout = this.f42a;
        if (displayCutout == null) {
            return 0;
        }
        hashCode = displayCutout.hashCode();
        return hashCode;
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f42a + "}";
    }
}
