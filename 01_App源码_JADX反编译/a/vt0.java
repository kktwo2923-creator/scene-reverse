package a;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* loaded from: classes.dex */
public final class vt0 extends View {
    public vt0(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int i) {
        fy fyVar = (fy) getLayoutParams();
        fyVar.f165a = i;
        setLayoutParams(fyVar);
    }

    public void setGuidelineEnd(int i) {
        fy fyVar = (fy) getLayoutParams();
        fyVar.b = i;
        setLayoutParams(fyVar);
    }

    public void setGuidelinePercent(float f) {
        fy fyVar = (fy) getLayoutParams();
        fyVar.c = f;
        setLayoutParams(fyVar);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
    }
}
