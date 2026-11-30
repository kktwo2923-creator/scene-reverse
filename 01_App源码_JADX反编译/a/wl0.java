package a;

import android.widget.SeekBar;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class wl0 extends om1 implements as0 {
    public final /* synthetic */ TextView g;
    public final /* synthetic */ int h;
    public final /* synthetic */ SeekBar i;
    public final /* synthetic */ wm1 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl0(TextView textView, int i, SeekBar seekBar, wm1 wm1Var, kz kzVar) {
        super(2, kzVar);
        this.g = textView;
        this.h = i;
        this.i = seekBar;
        this.j = wm1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new wl0(this.g, this.h, this.i, this.j, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        int i = this.h;
        TextView textView = this.g;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
        double d = this.j.i;
        if (d != 0.0d) {
            i = (int) (i / d);
        }
        this.i.setProgress(i);
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        wl0 wl0Var = (wl0) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        wl0Var.e(ur1Var);
        return ur1Var;
    }
}
