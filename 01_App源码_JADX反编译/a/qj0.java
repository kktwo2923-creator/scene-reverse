package a;

import com.omarea.common.ui.TickSlider;
import java.util.List;

/* loaded from: classes.dex */
public final class qj0 extends om1 implements as0 {
    public final /* synthetic */ List g;
    public final /* synthetic */ int h;
    public final /* synthetic */ TickSlider i;
    public final /* synthetic */ cd1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj0(List list, int i, TickSlider tickSlider, cd1 cd1Var, kz kzVar) {
        super(2, kzVar);
        this.g = list;
        this.h = i;
        this.i = tickSlider;
        this.j = cd1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new qj0(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = this.h;
        Integer num = new Integer(i);
        int indexOf = this.g.indexOf(num);
        this.i.setSelectedIndex(indexOf >= 0 ? indexOf : r1.size() - 1);
        if (indexOf >= 0) {
            this.j.c = i;
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        qj0 qj0Var = (qj0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        qj0Var.e(ur1Var);
        return ur1Var;
    }
}
