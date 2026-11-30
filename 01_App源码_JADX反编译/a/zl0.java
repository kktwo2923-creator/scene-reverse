package a;

import android.widget.EditText;

/* loaded from: classes.dex */
public final class zl0 extends om1 implements as0 {
    public final /* synthetic */ EditText g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl0(EditText editText, String str, kz kzVar) {
        super(2, kzVar);
        this.g = editText;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new zl0(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setText(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        zl0 zl0Var = (zl0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        zl0Var.e(ur1Var);
        return ur1Var;
    }
}
