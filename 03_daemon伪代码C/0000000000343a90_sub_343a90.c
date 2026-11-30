// sub_343a90 at 0x343a90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_343a90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_343b44:
            sub_369af0(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_343ae4:
    if (w1 == 4) {
label_343af4:
        x0 = stack_20;
        x1 = *(void*)(x0);
        x1 += 1;
        *(void*)(x0) = x1;
    } else {
        if (w1 == 9) {
            goto label_343af4;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8);
    x0 = sub_357870(x0, xzr, x2);
    if (((w0 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = stack_38;
        x27 = *(void*)(x1);
        x1 += 0x90;
        w1 = *(void*)(x1);
        x1 &= -0x1001;
        if (w1 == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            if (w1 <= 3 /* unsigned */) {
                x0 += 0x5a0;
                sub_30bda0();
                sub_365130("", 0x15);
                goto label_343b44;
            } else {
                goto label_343ae4;
            }
        }
    }
}

