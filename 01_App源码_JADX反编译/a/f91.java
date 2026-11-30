package a;

import android.graphics.Canvas;
import android.graphics.Path;
import com.omarea.ui.power.PowerStatView;

/* loaded from: classes.dex */
public final class f91 extends tx0 implements wr0 {
    public final /* synthetic */ Canvas d;
    public final /* synthetic */ bd1 e;
    public final /* synthetic */ float f;
    public final /* synthetic */ PowerStatView g;
    public final /* synthetic */ Path h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f91(Canvas canvas, bd1 bd1Var, float f, PowerStatView powerStatView, Path path) {
        super(1);
        this.d = canvas;
        this.e = bd1Var;
        this.f = f;
        this.g = powerStatView;
        this.h = path;
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        float floatValue = ((Number) obj).floatValue();
        Canvas canvas = this.d;
        canvas.save();
        PowerStatView powerStatView = this.g;
        float height = powerStatView.getHeight();
        float f = this.f;
        canvas.clipRect(this.e.c, f, floatValue + 2.0f, height - f);
        canvas.drawPath(this.h, powerStatView.g);
        canvas.restore();
        return ur1.f627a;
    }
}
