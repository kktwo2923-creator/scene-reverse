package a;

import android.graphics.drawable.Drawable;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityInstaller;

/* loaded from: classes.dex */
public final class ob extends om1 implements as0 {
    public final /* synthetic */ ActivityInstaller g;
    public final /* synthetic */ hm1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(ActivityInstaller activityInstaller, hm1 hm1Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityInstaller;
        this.h = hm1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new ob(this.g, this.h, kzVar);
    }

    @Override // a.nr
    public final Object e(Object obj) {
        xk1.B1(obj);
        ActivityInstaller activityInstaller = this.g;
        if (!activityInstaller.isFinishing()) {
            activityInstaller.getClass();
            hm1 hm1Var = this.h;
            if (((Drawable) hm1Var.c) != null) {
                ((ImageView) activityInstaller.findViewById(R.id.installer_icon)).setImageDrawable((Drawable) hm1Var.c);
            }
            ((TextView) activityInstaller.findViewById(R.id.installer_name)).setText((String) hm1Var.d);
            TextView textView = (TextView) activityInstaller.findViewById(R.id.installer_package);
            String str = (String) hm1Var.e;
            if (str == null || str.length() == 0) {
                textView.setVisibility(8);
            } else {
                textView.setText((String) hm1Var.e);
            }
            ((TextView) activityInstaller.findViewById(R.id.installer_meta)).setText((String) hm1Var.f);
            activityInstaller.g = true;
            ((Button) activityInstaller.findViewById(R.id.btn_confirm)).setAlpha(1.0f);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        ob obVar = (ob) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        obVar.e(ur1Var);
        return ur1Var;
    }
}
