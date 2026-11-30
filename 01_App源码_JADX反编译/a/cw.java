package a;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;

/* loaded from: classes.dex */
public final class cw extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Chip f90a;

    public cw(Chip chip) {
        this.f90a = chip;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        fw fwVar = this.f90a.g;
        if (fwVar != null) {
            fwVar.getOutline(outline);
        } else {
            outline.setAlpha(0.0f);
        }
    }
}
