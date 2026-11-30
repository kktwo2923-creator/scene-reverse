package a;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class g21<S> extends j81 {
    public int X;
    public vt Y;

    @Override // a.tm0
    public final void A(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.X);
        bundle.putParcelable("DATE_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.Y);
    }

    @Override // a.tm0
    public final void s(Bundle bundle) {
        super.s(bundle);
        if (bundle == null) {
            bundle = this.i;
        }
        this.X = bundle.getInt("THEME_RES_ID_KEY");
        dl1.s(bundle.getParcelable("DATE_SELECTOR_KEY"));
        this.Y = (vt) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.cloneInContext(new ContextThemeWrapper(f(), this.X));
        throw null;
    }
}
