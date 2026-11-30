package a;

import android.graphics.Bitmap;
import com.omarea.ui.charge.ChargeCurveView;

/* loaded from: classes.dex */
public final class zu extends om1 implements as0 {
    public final /* synthetic */ ChargeCurveView g;
    public final /* synthetic */ Bitmap h;
    public final /* synthetic */ ql i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu(ChargeCurveView chargeCurveView, Bitmap bitmap, ql qlVar, kz kzVar) {
        super(2, kzVar);
        this.g = chargeCurveView;
        this.h = bitmap;
        this.i = qlVar;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new zu(this.g, this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Bitmap bitmap = this.g.t;
        if (bitmap != null) {
            bitmap.recycle();
        }
        ChargeCurveView chargeCurveView = this.g;
        chargeCurveView.t = this.h;
        chargeCurveView.h = this.i;
        this.g.invalidate();
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        zu zuVar = (zu) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        zuVar.e(ur1Var);
        return ur1Var;
    }
}
