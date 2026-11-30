package a;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d implements zz {

    /* renamed from: a, reason: collision with root package name */
    public final float f94a;

    public d(float f) {
        this.f94a = f;
    }

    @Override // a.zz
    public final float a(RectF rectF) {
        return this.f94a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f94a == ((d) obj).f94a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f94a)});
    }
}
