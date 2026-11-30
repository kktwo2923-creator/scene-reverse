package a;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

/* loaded from: classes.dex */
public final class vy implements wy {
    public final ContentInfo.Builder c;

    public vy(ClipData clipData, int i) {
        this.c = uy.d(clipData, i);
    }

    @Override // a.wy
    public final zy a() {
        ContentInfo build;
        build = this.c.build();
        return new zy(new ux0(build));
    }

    @Override // a.wy
    public final void b(Bundle bundle) {
        this.c.setExtras(bundle);
    }

    @Override // a.wy
    public final void d(Uri uri) {
        this.c.setLinkUri(uri);
    }

    @Override // a.wy
    public final void e(int i) {
        this.c.setFlags(i);
    }
}
