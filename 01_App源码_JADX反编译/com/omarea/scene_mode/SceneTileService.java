package com.omarea.scene_mode;

import a.a41;
import a.ga1;
import a.ql;
import a.xk1;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPowerModeTile;

/* loaded from: classes.dex */
public final class SceneTileService extends TileService {
    @Override // android.service.quicksettings.TileService
    public final void onClick() {
        Intent addFlags = new Intent(this, (Class<?>) ActivityPowerModeTile.class).addFlags(268435456).addFlags(65536).addFlags(1073741824);
        xk1.z(addFlags, "Intent(this, ActivityPow…FLAG_ACTIVITY_NO_HISTORY)");
        if (Build.VERSION.SDK_INT >= 34) {
            startActivityAndCollapse(PendingIntent.getActivity(this, 0, addFlags, 67108864));
        } else {
            startActivityAndCollapse(addFlags);
        }
        super.onClick();
    }

    @Override // android.service.quicksettings.TileService
    public final void onStartListening() {
        super.onStartListening();
        ql qlVar = a41.c;
        String k = ga1.k();
        if (xk1.g(k, a41.i)) {
            Tile qsTile = getQsTile();
            qsTile.setState(2);
            qsTile.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.p1));
            qsTile.setLabel(getString(R.string.powersave));
        } else if (xk1.g(k, a41.l)) {
            Tile qsTile2 = getQsTile();
            qsTile2.setState(2);
            qsTile2.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.p2));
            qsTile2.setLabel(getString(R.string.balance));
        } else if (xk1.g(k, a41.j)) {
            Tile qsTile3 = getQsTile();
            qsTile3.setState(2);
            qsTile3.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.p3));
            qsTile3.setLabel(getString(R.string.performance));
        } else if (xk1.g(k, a41.k)) {
            Tile qsTile4 = getQsTile();
            qsTile4.setState(2);
            qsTile4.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.p4));
            qsTile4.setLabel(getString(R.string.fast));
        } else {
            Tile qsTile5 = getQsTile();
            qsTile5.setState(1);
            qsTile5.setIcon(Icon.createWithResource(getApplicationContext(), R.drawable.p2));
            qsTile5.setLabel(getString(R.string.app_name));
        }
        getQsTile().updateTile();
    }
}
