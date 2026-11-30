// sub_355190 at 0x355190, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355190()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    x0 += 0x878;
    sub_30b8d0();
    x27 += 0x6d0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    x0 = xzr;
    x3 = 0x7fffffffffffffff;
    while (true) {
        if (x0 >= x2) {
            break;
        } else {
            x4 = *(void*)(x1 + (x0 << 3));
            if (x4 != 0) {
                x5 = 0x35a0;
                x5 += x4;
                x6 = 0x3598;
                x4 = x6 + x4;
                x5 = *(void*)(x5);
                x4 = *(void*)(x4);
                if (x4 != 0) {
                    if (x5 == 0) {
label_355218:
                        x5 = x4;
                    } else {
                        if (x4 <= x5) {
                            goto label_355218;
                        }
                    }
                }
                __asm("csel x4, x5, x3, lt");
                __asm("csel x3, x4, x3, ne");
            }
            x0 += 1;
            continue;
        }
        break;
    }
    x0 += 0x878;
    sub_30bda0(x0, x1, x2, x3);
    x0 = stack_10;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

