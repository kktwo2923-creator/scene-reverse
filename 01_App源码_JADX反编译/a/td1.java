package a;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class td1 implements zz {

    /* renamed from: a, reason: collision with root package name */
    public final float f582a;

    public td1(float f) {
        this.f582a = f;
    }

    @Override // a.zz
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f582a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof td1) && this.f582a == ((td1) obj).f582a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f582a)});
    }
}
