package a;

import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityImg;

/* loaded from: classes.dex */
public final class eb extends om1 implements as0 {
    public final /* synthetic */ ta1 g;
    public final /* synthetic */ String h;
    public final /* synthetic */ ActivityImg i;
    public final /* synthetic */ String j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eb(ta1 ta1Var, String str, ActivityImg activityImg, String str2, kz kzVar) {
        super(2, kzVar);
        this.g = ta1Var;
        this.h = str;
        this.i = activityImg;
        this.j = str2;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new eb(this.g, this.h, this.i, this.j, kzVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a.nr
    public final Object e(Object obj) {
        SpannableString spannableString;
        int j2;
        xk1.B1(obj);
        this.g.a();
        boolean g = xk1.g(this.h, "0");
        ActivityImg activityImg = this.i;
        if (g) {
            String string = activityImg.getString(R.string.img_saved_path);
            xk1.z(string, "getString(R.string.img_saved_path)");
            String str = this.j;
            String m = dl1.m(new Object[]{str}, 1, string, "format(format, *args)");
            int i = activityImg.getThemeMode().f553a ? -10177034 : -14575885;
            int i2 = w80.f674a;
            String string2 = activityImg.getString(R.string.img_succeed);
            xk1.z(string2, "getString(R.string.img_succeed)");
            xk1.A(str, "target");
            if (str.length() != 0 && (j2 = am1.j2((spannableString = new SpannableString(m)), str, 0, false, 6)) >= 0) {
                while (j2 >= 0) {
                    int length = str.length() + j2;
                    spannableString.setSpan(new ForegroundColorSpan(i), j2, length, 33);
                    spannableString.setSpan(new BackgroundColorSpan(872415231 & i), j2, length, 33);
                    spannableString.setSpan(new StyleSpan(1), j2, length, 33);
                    spannableString.setSpan(new TypefaceSpan("monospace"), j2, length, 33);
                    j2 = am1.j2(spannableString, str, length, false, 4);
                }
                m = spannableString;
            }
            nv1.G(activityImg, string2, m, null);
        } else {
            int i3 = w80.f674a;
            String string3 = activityImg.getString(R.string.img_fail);
            xk1.z(string3, "getString(R.string.img_fail)");
            nv1.G(activityImg, string3, "", null);
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        eb ebVar = (eb) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        ebVar.e(ur1Var);
        return ur1Var;
    }
}
