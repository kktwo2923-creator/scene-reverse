// sub_32fa90 at 0x32fa90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32fa90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32fb64:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x0 = x6 + 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_10 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
    x0 = x3;
    x4 = xzr;
    while (true) {
        x5 = x3 - x4;
        if (x5 <= 8) {
            goto label_32fb18;
        } else {
            x5 = x4 + x3;
            __asm("lsr x6, x5, #0x1");
            if (x0 <= ((uint64_t)x5 >> 1) /* unsigned */) {
                goto label_32fb5c;
            } else {
                x5 = x2 + (x6 << 4);
                x5 = *(void*)(x5)[0]; x7 = *(void*)(x5)[1];
                if (x1 < x5 /* unsigned */) {
label_32faf4:
                    if (!(/* Below */ flags)) {
                        x4 = x6 + 1;
                        x6 = x3;
                    }
                    x3 = x6;
                    continue;
                } else {
                    if (x1 < x7 /* unsigned */) {
                        break;
                    } else {
                        goto label_32faf4;
                    }
                }
            }
        }
    }
    x0 = x6 + 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32fb14:
    x4 += 1;
    while (true) {
label_32fb18:
        if (x4 >= x3) {
            goto label_32fb48;
        } else {
            if (x4 >= x0 /* unsigned */) {
                goto label_32fb58;
            } else {
                x5 = x2 + (x4 << 4);
                x5 = *(void*)(x5);
                if (x1 >= x5 /* unsigned */) {
                    goto label_32fb14;
                } else {
                    break;
                }
            }
        }
    }
    x0 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32fb48:
    x0 = x3;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32fb58:
    sub_36bea0();
label_32fb5c:
    sub_36bea0();
    goto label_32fb64;
}

