// sub_3344d0 at 0x3344d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3344d0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x26 + 8)[0]; x0 = *(void*)(x26 + 8)[1];
    x1 = *(void*)(x26 + 0x18);
    while (true) {
        if (x2 == 0) {
            break;
        } else {
            x3 = *(void*)(x2 + 16);
            if (x3 == 0) {
label_334534:
                x4 = 1;
            } else {
                x4 = *(void*)(x3);
                x5 = *(void*)(x2);
                if (x5 != x4) {
                    goto label_334534;
                } else {
                    x4 = *(void*)(x3 + 8);
                    x5 = *(void*)(x2 + 8);
                    if (x5 != x4) {
                        goto label_334534;
                    } else {
                        x4 = 1;
                        *(void*)(x3 + 0x59) = w4;
                    }
                }
            }
            x2 = *(void*)(x2 + 16);
            continue;
        }
        break;
    }
    sub_308ef0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

