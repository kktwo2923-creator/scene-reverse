// sub_333c00 at 0x333c00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_333c00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_333d68:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_333c38:
    stack_38 = x0;
    while (true) {
label_333c44:
        x2 = *(void*)(x0 + 0x48);
        if (x2 == 0) {
            while (true) {
label_333c8c:
                x1 = stack_18;
                x2 = *(void*)(x1 + 0x28);
                if (x2 == 0) {
                    goto label_333cb4;
                } else {
                    x3 = *(void*)(x2 + 8);
                    x4 = *(void*)(x0 + 0x28);
                    if (x4 != x3) {
                        goto label_333cb4;
                    } else {
                        w3 = *(void*)(x2 + 1);
                        if (((w3 >> 0) & 1) != 0) {
                            sub_3333f0(x2);
                            sub_333740(stack_18);
                            x0 = stack_38;
                            continue;
                        } else {
                            break;
                        }
                    }
                }
            }
            goto label_333cb0;
        } else {
            w3 = *(void*)(x2);
            x4 = x3;
            if (w4 != 0) {
                goto label_333cc0;
            } else {
                w1 = *(uint64_t*)0x6e5aa0;
                if (w1 != 0) {
                    sub_36bbc0(x0, *(void*)(x0 + 0x48));
                    *(void*)(x25) = x1;
                }
                *(void*)(x0 + 0x48) = xzr;
                goto label_333c8c;
            }
        }
    }
    x2 = *(void*)(x2 + 16)[0]; x3 = *(void*)(x2 + 16)[1];
    sub_333740(x1, x1, x2, x3);
    x0 = stack_20;
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_18 = x28;
    w2 = *(void*)(x0 + 0x5b);
    if (((w2 >> 0) & 1) == 0) {
        x2 = *(void*)(x28 + 0x20);
        if (x0 != x2) {
label_333d54:
            sub_365130("", 15);
            goto label_333d68;
        } else {
            w2 = *(void*)(x0 + 0x58);
            if (((w2 >> 0) & 1) != 0) {
                x0 += 0x370;
                sub_369970();
                sub_365130("", 15);
                goto label_333d54;
            }
        }
    }
    goto label_333c38;
label_333c40:
    x0 = stack_38;
    goto label_333c44;
label_333cb4:
    x0 = sub_333d80();
    if (((w0 >> 0) & 1) != 0) {
        goto label_333c40;
    } else {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
label_333cc0:
    x4 = x3;
    __asm("clz x4, x4");
    x4 += 8;
    x5 = 0x47;
    x4 = x5 - x4;
    x5 = 1;
    __asm("lsl x5, x5, x4");
    __asm("bic x3, x3, x5");
    *(void*)(x2) = w3;
    x2 = *(void*)(x0 + 0x50);
    x0 = *(void*)(x2 + (x4 << 3));
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

