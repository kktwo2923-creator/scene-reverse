package a;

import android.content.Context;
import android.widget.Switch;
import com.omarea.krscript.model.SwitchNode;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ez0 extends cz0 {
    public final Context i;
    public final SwitchNode j;
    public final Switch k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez0(Context context, SwitchNode switchNode) {
        super(context, R.layout.kr_switch_list_item, switchNode);
        xk1.A(context, "context");
        this.i = context;
        this.j = switchNode;
        this.k = (Switch) this.c.findViewById(R.id.kr_switch);
        boolean checked = switchNode.getChecked();
        Switch r3 = this.k;
        if (r3 == null) {
            return;
        }
        r3.setChecked(checked);
    }

    @Override // a.kz0
    public final void d() {
        boolean z;
        super.d();
        SwitchNode switchNode = this.j;
        if (switchNode.getGetState().length() > 0) {
            String N = q30.N(this.i, switchNode.getGetState(), switchNode);
            if (!xk1.g(N, "1")) {
                xk1.z(N, "shellResult");
                String lowerCase = N.toLowerCase(Locale.ROOT);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                if (!xk1.g(lowerCase, "true")) {
                    z = false;
                    switchNode.setChecked(z);
                }
            }
            z = true;
            switchNode.setChecked(z);
        }
        boolean checked = switchNode.getChecked();
        Switch r1 = this.k;
        if (r1 == null) {
            return;
        }
        r1.setChecked(checked);
    }
}
