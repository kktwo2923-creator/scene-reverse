// sub_3271a0 at 0x3271a0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3271a0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_327248:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x27 = x0 + 0x10000;
    x4 = *(void*)(x27 + 0x218);
    x27 = *(void*)(x4);
    __asm("lsr x5, x1, #0x1a");
    if (x5 >= 0x400000 /* unsigned */) {
label_32723c:
        sub_36bea0(0x400000);
        goto label_327248;
    }
    x4 = *(void*)(x4 + (x5 << 3));
    x5 = xzr;
    while (true) {
        if (x2 <= x5 /* unsigned */) {
            break;
        } else {
            x6 = x5 + ((uint64_t)x1 >> 13);
            x6 &= 0x1fff;
            if (x6 != 0) {
label_3271e4:
                x27 = *(void*)(x4);
                *(void*)(x4 + (x6 << 3)) = x3;
                x5 += 1;
                continue;
            } else {
                x4 = x1 + (x5 << 13);
                x27 = x0 + 0x10000;
                x7 = *(void*)(x27 + 0x218);
                x27 = *(void*)(x7);
                __asm("lsr x4, x4, #0x1a");
                if (x4 >= 0x400000 /* unsigned */) {
                    goto label_327234;
                } else {
                    x4 = *(void*)(x7 + (x4 << 3));
                    goto label_3271e4;
                }
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_327234:
    sub_36bea0(0x400000);
    goto label_32723c;
}

