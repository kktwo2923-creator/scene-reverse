package com.omarea.scene_mode;

import a.f30;
import a.fq;
import a.nv1;
import a.rs;
import a.wf1;
import a.xk1;
import a.ym1;
import android.graphics.drawable.Icon;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class BypassTileService extends TileService {
    public final rs c = new rs();
    public final ym1 d = new ym1(new wf1(3, this));

    public final void a() {
        int i;
        Tile qsTile = getQsTile();
        if (((Boolean) this.d.a()).booleanValue()) {
            if (rs.i == null) {
                f30 f30Var = f30.f142a;
                String M = f30.M("charge-control", "status", null);
                rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
            }
            i = xk1.g(rs.i, Boolean.TRUE) ? 2 : 1;
        } else {
            i = 0;
        }
        qsTile.setState(i);
        qsTile.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.ic_menu_charge));
        qsTile.setLabel(getString(R.string.schedule_bypass_power));
        qsTile.updateTile();
    }

    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        f30 f30Var = f30.f142a;
        if (!xk1.g(f30.u(), "root")) {
            fq fqVar = Scene.e;
            String string = getString(R.string.error_root);
            xk1.z(string, "getString(R.string.error_root)");
            nv1.Y(string, 0);
            return;
        }
        if (!((Boolean) this.d.a()).booleanValue()) {
            fq fqVar2 = Scene.e;
            String string2 = getString(R.string.device_unsupport);
            xk1.z(string2, "getString(R.string.device_unsupport)");
            nv1.Y(string2, 0);
            return;
        }
        if (rs.i == null) {
            String M = f30.M("charge-control", "status", null);
            rs.i = xk1.g(M, "error") ? null : Boolean.valueOf(xk1.g(M, "true"));
        }
        boolean g = xk1.g(rs.i, Boolean.TRUE);
        rs rsVar = this.c;
        if (g) {
            rsVar.getClass();
            rs.i();
        } else {
            rsVar.getClass();
            rs.h();
        }
        a();
        f30.k("cmd statusbar collapse");
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        a();
    }
}
