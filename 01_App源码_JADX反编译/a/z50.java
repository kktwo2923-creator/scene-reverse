package a;

import com.omarea.ui.SwitchOptionItemView;

/* loaded from: classes.dex */
public final class z50 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ e60 h;
    public final /* synthetic */ SwitchOptionItemView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z50(e60 e60Var, SwitchOptionItemView switchOptionItemView, kz kzVar) {
        super(2, kzVar);
        this.h = e60Var;
        this.i = switchOptionItemView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new z50(this.h, this.i, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        if (i == 0) {
            xk1.B1(obj);
            boolean z = this.i.i;
            this.g = 1;
            if (e60.d(this.h, z, this) == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((z50) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
