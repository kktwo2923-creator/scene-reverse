// sub_306f60 at 0x306f60, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_306f60()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30, x4);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_50 = x30;
    stack_8 = x29;
    stack_58 = x0;
    stack_60 = x1;
    stack_70 = x3;
    stack_78 = x4;
    x5 = *(void*)(x0 + 0x60);
    if (x5 != 0) {
        x6 = *(void*)(x28 + 0x188);
        if (x6 != x5) {
            x26 = x3;
            (*x0)(*(void*)(x3), x1, x2);
            sub_334430(" scavenger from another goroutineracy sudog adjustment due to parking on channelattempted to trace a bad status for a go...", 0x2f);
            x0 = stack_58;
            x1 = stack_60;
            x2 = stack_68;
            x3 = stack_70;
            x4 = stack_78;
        }
    }
    x5 = *(void*)(x0 + 8);
    if (x5 != 0) {
        x5 = *(void*)(x0 + 0x38);
        x6 = *(void*)(x0 + 16);
        w7 = *(void*)(x0 + 0x18);
        x5 = x7 * x5;
        if (x2 != 0) {
            stack_20 = x5;
            sub_363680(*(void*)(x0 + 0x28), x2, x5);
            x0 = stack_58;
            x1 = stack_60;
            x5 = stack_20;
        }
        sub_363680(*(void*)(x0 + 0x28), x5, *(void*)(x1 + 0x20));
        x3 = stack_58;
        x4 = *(void*)(x3 + 0x38);
        x4 += 1;
        *(void*)(x3 + 0x38) = x4;
        x5 = *(void*)(x3 + 8);
        if (x5 == x4) {
            *(void*)(x3 + 0x38) = xzr;
        }
        x0 = *(void*)(x3 + 0x38);
        *(void*)(x3 + 0x30) = x0;
        x1 = stack_60;
        x3 = stack_70;
        x4 = stack_78;
    } else {
        if (x2 != 0) {
            sub_3062e0(*(void*)(x0 + 0x28));
            x1 = stack_60;
            x3 = stack_70;
            x4 = stack_78;
        }
    }
    x27 = *(void*)(x1);
    w0 = *(uint64_t*)0x6e6aa0;
    if (w0 != 0) {
        x0 = sub_36bbc0(*(void*)(x1 + 0x18));
        *(void*)(x25) = x0;
    }
    *(void*)(x1 + 0x18) = xzr;
    x0 = xzr;
    *(void*)(x1 + 0x20) = x0;
    x0 = *(void*)(x1);
    stack_28 = x0;
    x26 = x3;
    (*x0)(*(void*)(x3));
    x0 = stack_28;
    x27 = *(void*)(x0);
    w1 = *(uint64_t*)0x6e6aa0;
    if (w1 != 0) {
        sub_36bbd0(x0, *(void*)(x0 + 0x88));
        x2 = stack_60;
        *(void*)(x25)[0] = x2; *(void*)(x25)[1] = x1;
    } else {
        x2 = stack_60;
    }
    *(void*)(x0 + 0x88) = x2;
    x1 = 1;
    *(void*)(x2 + 0x3d) = w1;
    x1 = *(void*)(x2 + 0x30);
    if (x1 != 0) {
        sub_36c7b0();
        x0 = stack_8;
        x1 = stack_60;
        *(void*)(x1 + 0x30) = x0;
        x0 = stack_28;
    }
    x1 = stack_78;
    x1 += 1;
    x2 = &sub_307160;
    stack_38[0] = x0; stack_38[1] = x1;
    x0 = sp + 0x30;
    sub_3699f0(x0, x1, x2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

