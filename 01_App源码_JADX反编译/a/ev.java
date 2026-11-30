package a;

import android.database.Cursor;
import com.omarea.model.ChargeStatSession;

/* loaded from: classes.dex */
public final class ev extends ChargeStatSession {
    public ev(int i, Cursor cursor) {
        this.session = i;
        this.beginTime = cursor.getLong(0);
        this.endTime = cursor.getLong(1);
        this.capacityWh = ((int) (cursor.getDouble(2) / 10.0d)) / 100.0d;
    }

    public ev(Cursor cursor) {
        this.session = cursor.getInt(0);
        this.beginTime = cursor.getLong(1);
        this.endTime = cursor.getLong(2);
        this.capacityRatio = cursor.getInt(3);
    }
}
