package a;

import android.graphics.Canvas;

/* loaded from: classes.dex */
public final class p10 extends q10 {
    @Override // a.f21
    public final void g(Canvas canvas) {
        if (this.z.v.isEmpty()) {
            super.g(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.z.v);
        super.g(canvas);
        canvas.restore();
    }
}
