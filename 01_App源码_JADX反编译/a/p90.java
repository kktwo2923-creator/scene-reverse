package a;

import android.widget.Button;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class p90 extends om1 implements as0 {
    public final /* synthetic */ Button g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p90(Button button, kz kzVar) {
        super(2, kzVar);
        this.g = button;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new p90(this.g, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setText(R.string.btn_confirm);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        p90 p90Var = (p90) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        p90Var.e(ur1Var);
        return ur1Var;
    }
}
