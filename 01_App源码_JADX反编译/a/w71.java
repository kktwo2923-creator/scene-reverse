package a;

import com.omarea.common.ui.SelectView;

/* loaded from: classes.dex */
public final class w71 extends om1 implements as0 {
    public final /* synthetic */ SelectView g;
    public final /* synthetic */ String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w71(SelectView selectView, String str, kz kzVar) {
        super(2, kzVar);
        this.g = selectView;
        this.h = str;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new w71(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        this.g.setValue(this.h);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        w71 w71Var = (w71) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        w71Var.e(ur1Var);
        return ur1Var;
    }
}
