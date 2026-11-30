// sub_34c540 at 0x34c540, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34c540()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34c674:
            stack_10[0] = x1; stack_10[1] = x2;
            stack_20 = x3;
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            x1 = stack_10[0]; x2 = stack_10[1];
            x3 = stack_20;
            continue;
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
    stack_20 = x30;
    stack_8 = x29;
    w4 = *(uint64_t*)0x6e65b6;
    if (((w4 >> 0) & 1) != 0) {
        stack_28 = w0;
        x0 = 2;
        sub_36c4a0(w0, x1, x2, x3);
        w0 = stack_28;
        x1 = stack_30;
        x2 = stack_38;
        x3 = stack_40;
    }
    x27 = *(void*)(x3);
    x4 = *(void*)(x1)[0]; x5 = *(void*)(x1)[1];
    x27 = *(void*)(x4);
    x27 = *(void*)(x5);
    if (w0 == 11) {
label_34c5c0:
        x4 = *(void*)(x1 + 8);
        x27 = *(void*)(x4);
    } else {
        if (w0 == 7) {
            goto label_34c5c0;
        }
    }
    w4 = *(void*)(x3 + 0x118);
    if (((w4 >> 0) & 1) == 0) {
label_34c5ec:
        x3 = x2;
    } else {
        x4 = *(void*)(x3);
        if (x2 != x4) {
            goto label_34c5ec;
        } else {
            x3 = *(void*)(x3 + 0xb8);
            if (x3 == 0) {
                goto label_34c5ec;
            }
        }
    }
    if (w0 == 4) {
label_34c600:
        x1 = *(void*)(x1 + 8);
        x27 = *(void*)(x1);
        x2 = *(uint64_t*)0x6e6748;
        if (x2 == 0) {
label_34c66c:
            sub_333200();
            goto label_34c674;
        } else {
            x1 = *(void*)(x1 + 0x1b8);
            __asm("udiv x27, x1, x2");
            x4 = x27 * x2;
            x2 -= x4;
            if (x2 >= 16 /* unsigned */) {
                x2 = 16;
            }
            x0 = xzr;
            while (true) {
                if (x0 >= x2 /* unsigned */) {
                    break;
                } else {
                    x27 = *(void*)(x1);
                    if (x0 < 16 /* unsigned */) {
                        x0 += 1;
                        continue;
                    } else {
                        goto label_34c668;
                    }
                    break;
                }
                break;
            }
        }
    } else {
        if (w0 == 8) {
            goto label_34c600;
        }
    }
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return w0;
label_34c668:
    sub_36bea0();
    goto label_34c66c;
}

