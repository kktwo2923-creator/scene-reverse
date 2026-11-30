package a;

import android.graphics.RectF;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ol implements zz {

    /* renamed from: a, reason: collision with root package name */
    public final zz f438a;
    public final float b;

    public ol(float f, zz zzVar) {
        while (zzVar instanceof ol) {
            zzVar = ((ol) zzVar).f438a;
            f += ((ol) zzVar).b;
        }
        this.f438a = zzVar;
        this.b = f;
    }

    @Override // a.zz
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f438a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ol)) {
            return false;
        }
        ol olVar = (ol) obj;
        return this.f438a.equals(olVar.f438a) && this.b == olVar.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f438a, Float.valueOf(this.b)});
    }
}
