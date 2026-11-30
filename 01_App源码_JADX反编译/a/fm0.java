package a;

import android.widget.EditText;

/* loaded from: classes.dex */
public final class fm0 extends om1 implements as0 {
    public final /* synthetic */ EditText g;
    public final /* synthetic */ double h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm0(EditText editText, double d, kz kzVar) {
        super(2, kzVar);
        this.g = editText;
        this.h = d;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new fm0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setText(String.valueOf(this.h));
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        fm0 fm0Var = (fm0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        fm0Var.e(ur1Var);
        return ur1Var;
    }
}
