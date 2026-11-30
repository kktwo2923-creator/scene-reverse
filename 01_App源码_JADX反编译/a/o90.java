package a;

import android.widget.Button;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class o90 extends om1 implements as0 {
    public final /* synthetic */ Boolean g;
    public final /* synthetic */ Button h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o90(Boolean bool, Button button, kz kzVar) {
        super(2, kzVar);
        this.g = bool;
        this.h = button;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new o90(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        Boolean bool = this.g;
        xk1.z(bool, "result");
        boolean booleanValue = bool.booleanValue();
        Button button = this.h;
        if (booleanValue) {
            button.setText(R.string.user_action_signin);
        } else {
            button.setText(R.string.user_action_signup);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        o90 o90Var = (o90) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        o90Var.e(ur1Var);
        return ur1Var;
    }
}
