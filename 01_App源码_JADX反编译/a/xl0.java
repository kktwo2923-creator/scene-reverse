package a;

import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class xl0 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ vl0 h;
    public final /* synthetic */ TextView i;
    public final /* synthetic */ SeekBar j;
    public final /* synthetic */ wm1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(vl0 vl0Var, TextView textView, SeekBar seekBar, wm1 wm1Var, kz kzVar) {
        super(2, kzVar);
        this.h = vl0Var;
        this.i = textView;
        this.j = seekBar;
        this.k = wm1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new xl0(this.h, this.i, this.j, this.k, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        m00 m00Var = m00.c;
        int i = this.g;
        try {
            if (i == 0) {
                xk1.B1(obj);
                int intValue = ((Number) this.h.getValue()).intValue();
                j40 j40Var = za0.f763a;
                y01 y01Var = a11.f10a;
                wl0 wl0Var = new wl0(this.i, intValue, this.j, this.k, null);
                this.g = 1;
                if (q30.L1(y01Var, wl0Var, this) == m00Var) {
                    return m00Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xk1.B1(obj);
            }
        } catch (Exception unused) {
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((xl0) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
